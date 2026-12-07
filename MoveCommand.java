import java.util.*;


class MoveCommand extends Command {
    private Vector itemList;
    private int x;
    private int y;

    public MoveCommand(int x, int y) {
        this.x = x;
        this.y = y;
        itemList = new Vector();
        Enumeration enumeration = model.getSelectedItems();
        while (enumeration.hasMoreElements()) {
            Item item = (Item)(enumeration.nextElement());
            itemList.add(item);
        }
    }

    public boolean undo() {
        Enumeration enumeration = itemList.elements();
        while (enumeration.hasMoreElements()) {
            Item item = (Item)(enumeration.nextElement());
            item.translate(-x, -y);
        }
        model.setChanged();
        return true;
    }

    public boolean redo() {
        execute();
        return true;
    }

    public void execute() {
        Enumeration enumeration = itemList.elements();
        while (enumeration.hasMoreElements()) {
            Item item = (Item)(enumeration.nextElement());
            item.translate(x, y);
        }
        model.setChanged();
    }
}
