package com.seven.movie.hotfix.pack.axmleditor.editor;

import com.seven.movie.hotfix.pack.axmleditor.decode.AXMLDoc;
import com.seven.movie.hotfix.pack.axmleditor.decode.BTagNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.BXMLNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.StringBlock;
import com.seven.movie.hotfix.pack.axmleditor.entity.ReValue;
import java.io.PrintStream;

public class ReValueEditor extends BaseEditor<EditorInfo> {
    private int attrNameIndex;
    private String mAttrName;
    private String mNodeName;
    private int nodeIndex;

    public static class EditorInfo {
        private ReValue reValue;
        private int valueIndex;

        public EditorInfo(ReValue reValue) {
            this.reValue = reValue;
        }

        public String getValue() {
            ReValue reValue = this.reValue;
            if (reValue == null) {
                return "";
            }
            return reValue.getValue();
        }

        public String getReValue() {
            ReValue reValue = this.reValue;
            if (reValue == null) {
                return "";
            }
            return reValue.getReValue();
        }
    }

    public ReValueEditor(AXMLDoc aXMLDoc, String str, String str2) {
        super(aXMLDoc);
        this.mNodeName = str;
        this.mAttrName = str2;
    }

    public String getEditorName() {
        return this.mNodeName;
    }

    protected void editor() {
        BTagNode bTagNode = (BTagNode) findNode();
        if (bTagNode != null) {
            PrintStream printStream = System.out;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("replace : ");
            stringBuilder.append(((EditorInfo) this.editorInfo).getValue());
            printStream.println(stringBuilder.toString());
            bTagNode.setAttrStringForKey(this.attrNameIndex, ((EditorInfo) this.editorInfo).valueIndex);
            this.doc.getStringBlock().setString(((EditorInfo) this.editorInfo).valueIndex, ((EditorInfo) this.editorInfo).getReValue());
        }
    }

    protected BXMLNode findNode() {
        for (BTagNode bTagNode : this.doc.getApplicationNode().getChildren()) {
            int attrStringForKey = bTagNode.getAttrStringForKey(this.attrNameIndex);
            if (this.nodeIndex == bTagNode.getName() && attrStringForKey == ((EditorInfo) this.editorInfo).valueIndex) {
                return bTagNode;
            }
        }
        return null;
    }

    protected void registStringBlock(StringBlock stringBlock) {
        this.nodeIndex = stringBlock.putString(this.mNodeName);
        this.attrNameIndex = stringBlock.putString(this.mAttrName);
        Object obj = this.editorInfo;
        ((EditorInfo) obj).valueIndex = stringBlock.getStringMapping(((EditorInfo) obj).getValue());
        stringBlock = System.out;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("mNodeName:");
        stringBuilder.append(this.mNodeName);
        stringBuilder.append(" mAttrName:");
        stringBuilder.append(this.mAttrName);
        stringBuilder.append(" value:");
        stringBuilder.append(((EditorInfo) this.editorInfo).getValue());
        stringBlock.println(stringBuilder.toString());
    }
}
