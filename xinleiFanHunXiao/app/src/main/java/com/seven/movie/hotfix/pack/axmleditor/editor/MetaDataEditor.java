package com.seven.movie.hotfix.pack.axmleditor.editor;

import com.seven.movie.hotfix.pack.axmleditor.decode.AXMLDoc;
import com.seven.movie.hotfix.pack.axmleditor.decode.BTagNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.BXMLNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.StringBlock;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class MetaDataEditor extends BaseEditor<EditorInfo> {
    private int meta_data;

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    public String getEditorName() {
        return XEditor.NODE_METADATA;
    }

    public MetaDataEditor(AXMLDoc aXMLDoc) {
        super(aXMLDoc);
        setEditor("name", "value");
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected void editor() {
        List<BXMLNode> children = this.doc.getApplicationNode().getChildren();
        BTagNode bTagNode = (BTagNode) findNode();
        if (bTagNode != null) {
            bTagNode.setAttrStringForKey(this.attr_value, ((EditorInfo) this.editorInfo).metaValue_Index);
        } else {
            BTagNode.Attribute attribute = new BTagNode.Attribute(this.namespace, this.attr_name, 3);
            attribute.setString(((EditorInfo) this.editorInfo).metaName_Index);
            BTagNode.Attribute attribute2 = new BTagNode.Attribute(this.namespace, this.attr_value, 3);
            attribute2.setString(((EditorInfo) this.editorInfo).metaValue_Index);
            BTagNode bTagNode2 = new BTagNode(-1, this.meta_data);
            bTagNode2.setAttribute(attribute);
            bTagNode2.setAttribute(attribute2);
            children.add(bTagNode2);
        }
        this.doc.getStringBlock().setString(((EditorInfo) this.editorInfo).metaValue_Index, ((EditorInfo) this.editorInfo).metaValue);
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected BXMLNode findNode() {
        Iterator<BXMLNode> it2 = this.doc.getApplicationNode().getChildren().iterator();
        while (it2.hasNext()) {
            BTagNode bTagNode = (BTagNode) it2.next();
            if (this.meta_data == bTagNode.getName() && bTagNode.getAttrStringForKey(this.attr_name) == ((EditorInfo) this.editorInfo).metaName_Index) {
                return bTagNode;
            }
        }
        return null;
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected void registStringBlock(StringBlock stringBlock) {
        this.namespace = stringBlock.putString(XEditor.NAME_SPACE);
        this.meta_data = stringBlock.putString(XEditor.NODE_METADATA);
        this.attr_name = stringBlock.putString("name");
        this.attr_value = stringBlock.putString("value");
        T t = this.editorInfo;
        ((EditorInfo) t).metaName_Index = stringBlock.putString(((EditorInfo) t).metaName);
        T t2 = this.editorInfo;
        ((EditorInfo) t2).metaValue_Index = stringBlock.addString(((EditorInfo) t2).metaValue);
    }

    /* loaded from: classes12.dex */
    public static class EditorInfo {
        private String metaName;
        private boolean metaNameHasEditor;
        private int metaName_Index;
        private String metaValue;
        private boolean metaValueHasEditor;
        private int metaValue_Index;

        public EditorInfo() {
        }

        public EditorInfo(String str, String str2) {
            this.metaName = str;
            this.metaValue = str2;
        }
    }
}
