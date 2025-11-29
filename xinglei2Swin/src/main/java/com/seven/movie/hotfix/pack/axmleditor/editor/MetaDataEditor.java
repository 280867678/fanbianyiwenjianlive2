package com.seven.movie.hotfix.pack.axmleditor.editor;

import com.seven.movie.hotfix.pack.axmleditor.decode.AXMLDoc;
import com.seven.movie.hotfix.pack.axmleditor.decode.BTagNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.BTagNode.Attribute;
import com.seven.movie.hotfix.pack.axmleditor.decode.BXMLNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.StringBlock;
import java.util.List;

public class MetaDataEditor extends BaseEditor<EditorInfo> {
    private int meta_data;

    public static class EditorInfo {
        private String metaName;
        private boolean metaNameHasEditor;
        private int metaName_Index;
        private String metaValue;
        private boolean metaValueHasEditor;
        private int metaValue_Index;

        public EditorInfo(String str, String str2) {
            this.metaName = str;
            this.metaValue = str2;
        }
    }

    public String getEditorName() {
        return XEditor.NODE_METADATA;
    }

    public MetaDataEditor(AXMLDoc aXMLDoc) {
        super(aXMLDoc);
        setEditor("name", "value");
    }

    protected void editor() {
        List children = this.doc.getApplicationNode().getChildren();
        BTagNode bTagNode = (BTagNode) findNode();
        if (bTagNode != null) {
            bTagNode.setAttrStringForKey(this.attr_value, ((EditorInfo) this.editorInfo).metaValue_Index);
        } else {
            Attribute attribute = new Attribute(this.namespace, this.attr_name, 3);
            attribute.setString(((EditorInfo) this.editorInfo).metaName_Index);
            Attribute attribute2 = new Attribute(this.namespace, this.attr_value, 3);
            attribute2.setString(((EditorInfo) this.editorInfo).metaValue_Index);
            BTagNode bTagNode2 = new BTagNode(-1, this.meta_data);
            bTagNode2.setAttribute(attribute);
            bTagNode2.setAttribute(attribute2);
            children.add(bTagNode2);
        }
        this.doc.getStringBlock().setString(((EditorInfo) this.editorInfo).metaValue_Index, ((EditorInfo) this.editorInfo).metaValue);
    }

    protected BXMLNode findNode() {
        for (BTagNode bTagNode : this.doc.getApplicationNode().getChildren()) {
            if (this.meta_data == bTagNode.getName() && bTagNode.getAttrStringForKey(this.attr_name) == ((EditorInfo) this.editorInfo).metaName_Index) {
                return bTagNode;
            }
        }
        return null;
    }

    protected void registStringBlock(StringBlock stringBlock) {
        this.namespace = stringBlock.putString(XEditor.NAME_SPACE);
        this.meta_data = stringBlock.putString(XEditor.NODE_METADATA);
        this.attr_name = stringBlock.putString("name");
        this.attr_value = stringBlock.putString("value");
        Object obj = this.editorInfo;
        ((EditorInfo) obj).metaName_Index = stringBlock.putString(((EditorInfo) obj).metaName);
        obj = this.editorInfo;
        ((EditorInfo) obj).metaValue_Index = stringBlock.addString(((EditorInfo) obj).metaValue);
    }
}
