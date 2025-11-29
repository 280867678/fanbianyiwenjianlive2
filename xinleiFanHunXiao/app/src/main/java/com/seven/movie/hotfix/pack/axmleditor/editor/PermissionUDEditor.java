package com.seven.movie.hotfix.pack.axmleditor.editor;

import com.common.use.util.StringUtils;
import com.seven.movie.hotfix.pack.axmleditor.decode.AXMLDoc;
import com.seven.movie.hotfix.pack.axmleditor.decode.BTagNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.BXMLNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.StringBlock;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class PermissionUDEditor extends BaseEditor<EditorInfo> {
    private int nameIndex;
    private int permissionIndex;

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    public String getEditorName() {
        return XEditor.NODE_PREMISSION;
    }

    public PermissionUDEditor(AXMLDoc aXMLDoc) {
        super(aXMLDoc);
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected void editor() {
        List<BXMLNode> children = findNode().getChildren();
        StringBlock stringBlock = this.doc.getStringBlock();
        Iterator<BXMLNode> it2 = children.iterator();
        while (it2.hasNext()) {
            String stringFor = stringBlock.getStringFor(((BTagNode) it2.next()).getAttrStringForKey(this.nameIndex));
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

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected BXMLNode findNode() {
        return this.doc.getManifestNode();
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected void registStringBlock(StringBlock stringBlock) {
        this.permissionIndex = stringBlock.putString(XEditor.NODE_PREMISSION);
        this.nameIndex = stringBlock.putString("name");
    }

    /* loaded from: classes12.dex */
    public static class EditorInfo {
        private String newPackageId;
        private String oldPackageId;

        public EditorInfo(String str, String str2) {
            this.oldPackageId = str;
            this.newPackageId = str2;
        }
    }
}
