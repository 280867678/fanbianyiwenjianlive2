package com.seven.movie.hotfix.pack.axmleditor.editor;

import com.common.use.util.StringUtils;
import com.seven.movie.hotfix.pack.axmleditor.decode.AXMLDoc;
import com.seven.movie.hotfix.pack.axmleditor.decode.BTagNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.BXMLNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.StringBlock;
import java.util.List;

public class ProviderAutoEditor extends BaseEditor<EditorInfo> {
    private int attrAuthoritiesIndex;
    private int attrPermissionNameIndex;
    private int providerIndex;

    public static class EditorInfo {
        private String newPackageId;
        private String oldPackageId;

        public EditorInfo(String str, String str2) {
            this.oldPackageId = str;
            this.newPackageId = str2;
        }
    }

    public String getEditorName() {
        return XEditor.NODE_PROVIDER;
    }

    public ProviderAutoEditor(AXMLDoc aXMLDoc) {
        super(aXMLDoc);
    }

    protected void editor() {
        findNode();
    }

    protected BXMLNode findNode() {
        List<BTagNode> children = this.doc.getApplicationNode().getChildren();
        StringBlock stringBlock = this.doc.getStringBlock();
        for (BTagNode attrStringForKey : children) {
            String stringFor = stringBlock.getStringFor(attrStringForKey.getAttrStringForKey(this.attrAuthoritiesIndex));
            if (stringFor != null || !stringFor.equals("")) {
                if (stringFor.contains(((EditorInfo) this.editorInfo).oldPackageId)) {
                    System.out.println(stringFor);
                    String replace = stringFor.trim().replace(((EditorInfo) this.editorInfo).oldPackageId, ((EditorInfo) this.editorInfo).newPackageId);
                    System.out.println(replace);
                    replacePrvoviderAuthorities(stringBlock, stringFor, replace);
                }
            }
        }
        return null;
    }

    private void replacePrvoviderAuthorities(StringBlock stringBlock, String str, String str2) {
        if (stringBlock != null && !StringUtils.isEmpty(str) && !StringUtils.isEmpty(str2)) {
            this.doc.getStringBlock().setString(stringBlock.putString(str), str2);
        }
    }

    protected void registStringBlock(StringBlock stringBlock) {
        this.providerIndex = stringBlock.putString(XEditor.NODE_PROVIDER);
        this.attrAuthoritiesIndex = stringBlock.putString("authorities");
    }
}
