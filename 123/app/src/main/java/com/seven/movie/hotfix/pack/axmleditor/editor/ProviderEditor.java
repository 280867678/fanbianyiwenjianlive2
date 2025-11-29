package com.seven.movie.hotfix.pack.axmleditor.editor;

import com.seven.movie.hotfix.pack.axmleditor.decode.AXMLDoc;
import com.seven.movie.hotfix.pack.axmleditor.decode.BTagNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.BXMLNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.StringBlock;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class ProviderEditor extends BaseEditor<EditorInfo> {
    private int providerId;

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    public String getEditorName() {
        return XEditor.NODE_PROVIDER;
    }

    public ProviderEditor(AXMLDoc aXMLDoc) {
        super(aXMLDoc);
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected void editor() {
        BTagNode bTagNode = (BTagNode) findNode();
        if (bTagNode != null) {
            bTagNode.setAttrStringForKey(this.attr_value, ((EditorInfo) this.editorInfo).authoritiesValueIndex);
            this.doc.getStringBlock().setString(((EditorInfo) this.editorInfo).authoritiesValueIndex, ((EditorInfo) this.editorInfo).putAuthoritiesValue);
        }
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected BXMLNode findNode() {
        List<BXMLNode> children = this.doc.getApplicationNode().getChildren();
        StringBlock stringBlock = this.doc.getStringBlock();
        Iterator<BXMLNode> it2 = children.iterator();
        while (it2.hasNext()) {
            BTagNode bTagNode = (BTagNode) it2.next();
            String stringFor = stringBlock.getStringFor(bTagNode.getAttrStringForKey(this.attr_name));
            if (stringFor != null && !stringFor.equals("")) {
                System.out.println(stringFor);
            }
            if (this.providerId == bTagNode.getName() && bTagNode.getAttrStringForKey(this.attr_name) == ((EditorInfo) this.editorInfo).authoritiesValueIndex) {
                bTagNode.getAttribute();
                return bTagNode;
            }
        }
        return null;
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected void registStringBlock(StringBlock stringBlock) {
        this.namespace = stringBlock.putString(XEditor.NAME_SPACE);
        this.providerId = stringBlock.putString(XEditor.NODE_PROVIDER);
        this.attr_name = stringBlock.putString("authorities");
        T t = this.editorInfo;
        ((EditorInfo) t).authoritiesValueIndex = stringBlock.putString(((EditorInfo) t).authoritiesValue);
    }

    /* loaded from: classes12.dex */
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
}
