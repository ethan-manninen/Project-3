import javax.swing.*;
import java.awt.event.*;
import java.awt.*;


public class MoveButton extends JButton implements ActionListener {
    protected JPanel drawingPanel;
    protected View view;
    private MouseHandler mouseHandler;
    private MoveCommand moveCommand;
    private UndoManager undoManager;

    public MoveButton(UndoManager undoManager, View jFrame, JPanel jPanel) {
        super("Move");
        this.undoManager = undoManager;
        addActionListener(this);
        view = jFrame;
        drawingPanel = jPanel;
        mouseHandler = new MouseHandler();
    }

    public void actionPerformed(ActionEvent event) {
        view.setCursor(new Cursor(Cursor.CROSSHAIR_CURSOR));
        drawingPanel.addMouseListener(mouseHandler);
    }

    private class MouseHandler extends MouseAdapter {
        private Point startPoint;
        
	public void mousePressed(MouseEvent event) {
            startPoint = View.mapPoint(event.getPoint());
        }

        public void mouseReleased(MouseEvent event) {
            Point endPoint = View.mapPoint(event.getPoint());
            int x = endPoint.x - startPoint.x;
            int y = endPoint.y - startPoint.y;
            moveCommand = new MoveCommand(x, y);
            drawingPanel.removeMouseListener(this);
            view.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            undoManager.beginCommand(moveCommand);
            undoManager.endCommand(moveCommand);
        }
    }
}
