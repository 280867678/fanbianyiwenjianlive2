package com.seven.movie.hotfix.pack.axmleditor.editor;

import com.seven.movie.hotfix.pack.axmleditor.decode.AXMLDoc;
import com.seven.movie.hotfix.pack.axmleditor.decode.BTagNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.BXMLNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.StringBlock;
import java.util.List;

public class ProviderEditor extends BaseEditor<EditorInfo> {
    private int providerId;

    public static class EditorInfo {
        public static final String ATTR_AUTHORITIES = "authorities";
        private String authoritiesValue;
        private int authoritiesValueIndex;
        private String putAuthoritiesValue;

        public EditorInfo(String str, String str2) {
            this.authoritiesValue = str;
            this.putAuthoritiesValue = str2;
        }
    }

    public String getEditorName() {
        return XEditor.NODE_PROVIDER;
    }

    public ProviderEditor(AXMLDoc aXMLDoc) {
        super(aXMLDoc);
    }

    protected void editor() {
        BTagNode bTagNode = (BTagNode) findNode();
        if (bTagNode != null) {
            bTagNode.setAttrStringForKey(this.attr_value, ((EditorInfo) this.editorInfo).authoritiesValueIndex);
            this.doc.getStringBlock().setString(((EditorInfo) this.editorInfo).authoritiesValueIndex, ((EditorInfo) this.editorInfo).putAuthoritiesValue);
        }
    }

    protected BXMLNode findNode() {
        List<BTagNode> children = this.doc.getApplicationNode().getChildren();
        StringBlock stringBlock = this.doc.getStringBlock();
        for (BTagNode bTagNode : children) {
            String stringFor = stringBlock.getStringFor(bTagNode.getAttrStringForKey(this.attr_name));
            if (!(stringFor == null || stringFor.equals(""))) {
                System.out.println(stringFor);
            }
            if (this.providerId == bTagNode.getName() && bTagNode.getAttrStringForKey(this.attr_name) == ((EditorInfo) this.editorInfo).authoritiesValueIndex) {
                bTagNode.getAttribute();
                return bTagNode;
            }
        }
        return null;
    }

    protected void registStringBlock(StringBlock stringBlock) {
        this.namespace = stringBlock.putString(XEditor.NAME_SPACE);
        this.providerId = stringBlock.putString(XEditor.NODE_PROVIDER);
        this.attr_name = stringBlock.putString("authorities");
        Object obj = this.editorInfo;
        ((EditorInfo) obj).authoritiesValueIndex = stringBlock.putString(((EditorInfo) obj).authoritiesValue);
    }
}
