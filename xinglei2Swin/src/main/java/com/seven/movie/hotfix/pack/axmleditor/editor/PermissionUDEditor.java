package com.seven.movie.hotfix.pack.axmleditor.editor;

import com.common.use.util.StringUtils;
import com.seven.movie.hotfix.pack.axmleditor.decode.AXMLDoc;
import com.seven.movie.hotfix.pack.axmleditor.decode.BTagNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.BXMLNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.StringBlock;
import java.util.List;

public class PermissionUDEditor extends BaseEditor<EditorInfo> {
    private int nameIndex;
    private int permissionIndex;

    public static class EditorInfo {
        private String newPackageId;
        private String oldPackageId;

        public EditorInfo(String str, String str2) {
            this.oldPackageId = str;
            this.newPackageId = str2;
        }
    }

    public String getEditorName() {
        return XEditor.NODE_PREMISSION;
    }

    public PermissionUDEditor(AXMLDoc aXMLDoc) {
        super(aXMLDoc);
    }

    protected void editor() {
        List<BTagNode> children = findNode().getChildren();
        StringBlock stringBlock = this.doc.getStringBlock();
        for (BTagNode attrStringForKey : children) {
            String stringFor = stringBlock.getStringFor(attrStringForKey.getAttrStringForKey(this.nameIndex));
            if (stringFor != null || !stringFor.equals("")) {
                if (stringFor.startsWith(((EditorInfo) this.editorInfo).oldPackageId)) {
                    System.out.println(stringFor);
                    String replace = stringFor.trim().replace(((EditorInfo) this.editorInfo).oldPackageId, ((EditorInfo) this.editorInfo).newPackageId);
                    System.out.println(replace);
                    replacePermission(stringBlock, stringFor, replace);
                }
            }
        }
    }

    private void replacePermission(StringBlock stringBlock, String str, String str2) {
        if (stringBlock != null && !StringUtils.isEmpty(str) && !StringUtils.isEmpty(str2)) {
            this.doc.getStringBlock().setString(stringBlock.putString(str), str2);
        }
    }

    protected BXMLNode findNode() {
        return this.doc.getManifestNode();
    }

    protected void registStringBlock(StringBlock stringBlock) {
        this.permissionIndex = stringBlock.putString(XEditor.NODE_PREMISSION);
        this.nameIndex = stringBlock.putString("name");
    }
}
