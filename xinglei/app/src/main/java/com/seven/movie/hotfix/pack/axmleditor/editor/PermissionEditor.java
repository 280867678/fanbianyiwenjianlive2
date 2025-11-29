package com.seven.movie.hotfix.pack.axmleditor.editor;

import com.seven.movie.hotfix.pack.axmleditor.decode.AXMLDoc;
import com.seven.movie.hotfix.pack.axmleditor.decode.BTagNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.BXMLNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.StringBlock;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class PermissionEditor extends BaseEditor<EditorInfo> {
    private int user_permission;

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    public String getEditorName() {
        return XEditor.NODE_USER_PREMISSION;
    }

    public PermissionEditor(AXMLDoc aXMLDoc) {
        super(aXMLDoc);
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected void editor() {
        List<BXMLNode> children = findNode().getChildren();
        for (PermissionOpera permissionOpera : ((EditorInfo) this.editorInfo).editors) {
            if (permissionOpera.isRemove()) {
                Iterator<BXMLNode> it2 = children.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        BTagNode bTagNode = (BTagNode) it2.next();
                        if (this.user_permission == bTagNode.getName() && bTagNode.getAttrStringForKey(this.attr_name) == permissionOpera.permissionValue_Index) {
                            PrintStream printStream = System.out;
                            printStream.println("删除  -->>> " + permissionOpera.permission);
                            it2.remove();
                            break;
                        }
                    }
                }
            } else if (permissionOpera.isAdd()) {
                BTagNode.Attribute attribute = new BTagNode.Attribute(this.namespace, this.attr_name, 3);
                attribute.setString(permissionOpera.permissionValue_Index);
                BTagNode bTagNode2 = new BTagNode(-1, this.user_permission);
                bTagNode2.setAttribute(attribute);
                children.add(bTagNode2);
                PrintStream printStream2 = System.out;
                printStream2.println("添加 -->>  " + permissionOpera.permission);
                this.doc.getStringBlock().setString(permissionOpera.permissionValue_Index, permissionOpera.permission);
            }
        }
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected BXMLNode findNode() {
        return this.doc.getManifestNode();
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected void registStringBlock(StringBlock stringBlock) {
        this.namespace = stringBlock.putString(XEditor.NAME_SPACE);
        this.user_permission = stringBlock.putString(XEditor.NODE_USER_PREMISSION);
        this.attr_name = stringBlock.putString("name");
        Iterator it2 = ((EditorInfo) this.editorInfo).editors.iterator();
        while (it2.hasNext()) {
            PermissionOpera permissionOpera = (PermissionOpera) it2.next();
            if (permissionOpera.isAdd()) {
                if (stringBlock.containsString(permissionOpera.permission)) {
                    it2.remove();
                } else {
                    permissionOpera.permissionValue_Index = stringBlock.addString(permissionOpera.permission);
                }
            } else if (permissionOpera.isRemove()) {
                if (!stringBlock.containsString(permissionOpera.permission)) {
                    it2.remove();
                } else {
                    permissionOpera.permissionValue_Index = stringBlock.getStringMapping(permissionOpera.permission);
                }
            }
        }
    }

    /* loaded from: classes12.dex */
    public static class EditorInfo {
        private List<PermissionOpera> editors = new ArrayList();

        public final EditorInfo with(PermissionOpera permissionOpera) {
            this.editors.add(permissionOpera);
            return this;
        }
    }

    /* loaded from: classes12.dex */
    public static class PermissionOpera {
        private static final int ADD = 1;
        private static final int REMOVE = 2;
        private int opera = 0;
        private String permission;
        private int permissionValue_Index;

        public PermissionOpera(String str) {
            this.permission = str;
        }

        public final PermissionOpera add() {
            this.opera &= -3;
            this.opera |= 1;
            return this;
        }

        public final PermissionOpera remove() {
            this.opera &= -2;
            this.opera |= 2;
            return this;
        }

        final boolean isAdd() {
            return (this.opera & 1) == 1;
        }

        final boolean isRemove() {
            return (this.opera & 2) == 2;
        }
    }
}
