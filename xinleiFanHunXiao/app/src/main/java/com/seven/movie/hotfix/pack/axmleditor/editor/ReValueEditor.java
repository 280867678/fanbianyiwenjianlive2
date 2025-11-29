package com.seven.movie.hotfix.pack.axmleditor.editor;

import com.seven.movie.hotfix.pack.axmleditor.decode.AXMLDoc;
import com.seven.movie.hotfix.pack.axmleditor.decode.BTagNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.BXMLNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.StringBlock;
import com.seven.movie.hotfix.pack.axmleditor.entity.ReValue;
import java.io.PrintStream;
import java.util.Iterator;

/* loaded from: classes12.dex */
public class ReValueEditor extends BaseEditor<EditorInfo> {
    private int attrNameIndex;
    private String mAttrName;
    private String mNodeName;
    private int nodeIndex;

    public ReValueEditor(AXMLDoc aXMLDoc, String str, String str2) {
        super(aXMLDoc);
        this.mNodeName = str;
        this.mAttrName = str2;
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    public String getEditorName() {
        return this.mNodeName;
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected void editor() {
        BTagNode bTagNode = (BTagNode) findNode();
        if (bTagNode != null) {
            PrintStream printStream = System.out;
            printStream.println("replace : " + ((EditorInfo) this.editorInfo).getValue());
            bTagNode.setAttrStringForKey(this.attrNameIndex, ((EditorInfo) this.editorInfo).valueIndex);
            this.doc.getStringBlock().setString(((EditorInfo) this.editorInfo).valueIndex, ((EditorInfo) this.editorInfo).getReValue());
        }
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected BXMLNode findNode() {
        Iterator<BXMLNode> it2 = this.doc.getApplicationNode().getChildren().iterator();
        while (it2.hasNext()) {
            BTagNode bTagNode = (BTagNode) it2.next();
            int attrStringForKey = bTagNode.getAttrStringForKey(this.attrNameIndex);
            if (this.nodeIndex == bTagNode.getName() && attrStringForKey == ((EditorInfo) this.editorInfo).valueIndex) {
                return bTagNode;
            }
        }
        return null;
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected void registStringBlock(StringBlock stringBlock) {
        this.nodeIndex = stringBlock.putString(this.mNodeName);
        this.attrNameIndex = stringBlock.putString(this.mAttrName);
        T t = this.editorInfo;
        ((EditorInfo) t).valueIndex = stringBlock.getStringMapping(((EditorInfo) t).getValue());
        PrintStream printStream = System.out;
        printStream.println("mNodeName:" + this.mNodeName + " mAttrName:" + this.mAttrName + " value:" + ((EditorInfo) this.editorInfo).getValue());
    }

    /* loaded from: classes12.dex */
    public static class EditorInfo {
        private ReValue reValue;
        private int valueIndex;

        public EditorInfo(ReValue reValue) {
            this.reValue = reValue;
        }

        public String getValue() {
            ReValue reValue = this.reValue;
            return reValue == null ? "" : reValue.getValue();
        }

        public String getReValue() {
            ReValue reValue = this.reValue;
            return reValue == null ? "" : reValue.getReValue();
        }
    }
}
