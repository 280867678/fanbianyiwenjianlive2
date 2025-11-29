package org.fourthline.cling.support.contentdirectory.ui;

import java.awt.Component;
import javax.swing.Icon;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeCellRenderer;
import org.fourthline.cling.support.model.container.Container;
import org.fourthline.cling.support.model.item.Item;

public class ContentTreeCellRenderer extends DefaultTreeCellRenderer {
    protected Icon getContainerClosedIcon() {
        return null;
    }

    protected Icon getContainerOpenIcon() {
        return null;
    }

    protected Icon getInfoIcon() {
        return null;
    }

    protected Icon getItemIcon(Item item, String str) {
        return null;
    }

    protected void onCreate() {
    }

    public Component getTreeCellRendererComponent(JTree jTree, Object obj, boolean z, boolean z2, boolean z3, int i, boolean z4) {
        super.getTreeCellRendererComponent(jTree, obj, z, z2, z3, i, z4);
        DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode) obj;
        if ((defaultMutableTreeNode.getUserObject() instanceof Container) != null) {
            setText(((Container) defaultMutableTreeNode.getUserObject()).getTitle());
            setIcon(z2 ? getContainerOpenIcon() : getContainerClosedIcon());
        } else if ((defaultMutableTreeNode.getUserObject() instanceof Item) != null) {
            Item item = (Item) defaultMutableTreeNode.getUserObject();
            setText(item.getTitle());
            obj = item.getClazz();
            setIcon(getItemIcon(item, obj != null ? obj.getValue() : null));
        } else if ((defaultMutableTreeNode.getUserObject() instanceof String) != null) {
            setIcon(getInfoIcon());
        }
        onCreate();
        return this;
    }
}
