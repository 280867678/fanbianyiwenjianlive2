package com.seven.movie.hotfix.pack.axmleditor.editor;

import com.seven.movie.hotfix.pack.axmleditor.decode.AXMLDoc;
import com.seven.movie.hotfix.pack.axmleditor.decode.BTagNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.BXMLNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.StringBlock;
import java.util.Iterator;

/* loaded from: classes12.dex */
public class UsesPermissionEditor extends BaseEditor<EditorInfo> {
    private int permissionId;

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    public String getEditorName() {
        return XEditor.NODE_USER_PREMISSION;
    }

    public UsesPermissionEditor(AXMLDoc aXMLDoc) {
        super(aXMLDoc);
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected void editor() {
        BTagNode bTagNode = (BTagNode) findNode();
        if (bTagNode != null) {
            bTagNode.setAttrStringForKey(this.attr_value, ((EditorInfo) this.editorInfo).permissionValueIndex);
            this.doc.getStringBlock().setString(((EditorInfo) this.editorInfo).permissionValueIndex, ((EditorInfo) this.editorInfo).putPermissionValue);
        }
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected BXMLNode findNode() {
        Iterator<BXMLNode> it2 = this.doc.getApplicationNode().getChildren().iterator();
        while (it2.hasNext()) {
            BTagNode bTagNode = (BTagNode) it2.next();
            if (this.permissionId == bTagNode.getName() && bTagNode.getAttrStringForKey(this.attr_name) == ((EditorInfo) this.editorInfo).permissionValueIndex) {
                return bTagNode;
            }
        }
        return null;
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected void registStringBlock(StringBlock stringBlock) {
        this.namespace = stringBlock.putString(XEditor.NAME_SPACE);
        this.permissionId = stringBlock.putString(XEditor.NODE_USER_PREMISSION);
        this.attr_name = stringBlock.putString("name");
        T t = this.editorInfo;
        ((EditorInfo) t).permissionValueIndex = stringBlock.putString(((EditorInfo) t).permissionValue);
    }

    /* loaded from: classes12.dex */
    public static class EditorInfo {
        private String permissionValue;
        private int permissionValueIndex;
        private String putPermissionValue;

        public EditorInfo(String str, String str2) {
            this.permissionValue = str;
            this.putPermissionValue = str2;
        }
    }
}
