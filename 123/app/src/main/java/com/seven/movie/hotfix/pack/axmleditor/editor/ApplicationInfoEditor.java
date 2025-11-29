package com.seven.movie.hotfix.pack.axmleditor.editor;

import com.seven.movie.hotfix.pack.axmleditor.decode.AXMLDoc;
import com.seven.movie.hotfix.pack.axmleditor.decode.BTagNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.BXMLNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.StringBlock;
import java.io.PrintStream;

/* loaded from: classes12.dex */
public class ApplicationInfoEditor extends BaseEditor<EditorInfo> {
    private int appNameIndex = 0;
    private String orginApplicationName;

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    public String getEditorName() {
        return "application";
    }

    public ApplicationInfoEditor(AXMLDoc aXMLDoc) {
        super(aXMLDoc);
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected void editor() {
        BTagNode bTagNode = (BTagNode) findNode();
        if (bTagNode != null) {
            StringBlock stringBlock = this.doc.getStringBlock();
            int attrStringForKey = bTagNode.getAttrStringForKey(this.attr_name);
            String stringFor = stringBlock.getStringFor(attrStringForKey);
            PrintStream printStream = System.out;
            printStream.println("origin application name: " + stringFor);
            this.orginApplicationName = stringFor;
            PrintStream printStream2 = System.out;
            printStream2.println("editorInfo.labelHasEditor: " + ((EditorInfo) this.editorInfo).labelHasEditor + " label:" + ((EditorInfo) this.editorInfo).label);
            if (((EditorInfo) this.editorInfo).labelHasEditor) {
                bTagNode.setAttrStringForKey(((EditorInfo) this.editorInfo).label_Name, ((EditorInfo) this.editorInfo).label_Value);
                stringBlock.setString(((EditorInfo) this.editorInfo).label_Value, ((EditorInfo) this.editorInfo).label);
            }
            if (((EditorInfo) this.editorInfo).debuggableHasEditor) {
                if (!((EditorInfo) this.editorInfo).debuggableNewEditor) {
                    BTagNode.Attribute[] attribute = bTagNode.getAttribute();
                    int length = attribute.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        BTagNode.Attribute attribute2 = attribute[i];
                        if (attribute2.mName == ((EditorInfo) this.editorInfo).debuggable_Index) {
                            attribute2.setValue(18, ((EditorInfo) this.editorInfo).debuggable ? 1 : 0);
                            break;
                        }
                        i++;
                    }
                } else {
                    BTagNode.Attribute attribute3 = new BTagNode.Attribute(this.namespace, ((EditorInfo) this.editorInfo).debuggable_Index, 3);
                    attribute3.setValue(18, ((EditorInfo) this.editorInfo).debuggable ? 1 : 0);
                    bTagNode.setAttribute(attribute3);
                }
                stringBlock.setString(((EditorInfo) this.editorInfo).debuggable_Value, String.valueOf(((EditorInfo) this.editorInfo).debuggable));
            }
            if (((EditorInfo) this.editorInfo).appNameHasEditor) {
                bTagNode.setAttrStringForKey(this.attr_name, attrStringForKey);
                stringBlock.setString(attrStringForKey, ((EditorInfo) this.editorInfo).appName);
            }
        }
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected BXMLNode findNode() {
        return this.doc.getApplicationNode();
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected void registStringBlock(StringBlock stringBlock) {
        this.namespace = stringBlock.putString(XEditor.NAME_SPACE);
        this.attr_name = stringBlock.putString("name");
        this.attr_value = stringBlock.putString("value");
        ((EditorInfo) this.editorInfo).label_Name = stringBlock.putString("label");
        if (stringBlock.containsString("debuggable")) {
            ((EditorInfo) this.editorInfo).debuggable_Index = stringBlock.getStringMapping("debuggable");
            T t = this.editorInfo;
            ((EditorInfo) t).debuggable_Value = stringBlock.putString(String.valueOf(((EditorInfo) t).debuggable));
            ((EditorInfo) this.editorInfo).debuggableNewEditor = false;
            ((EditorInfo) this.editorInfo).debuggableHasEditor = true;
        } else {
            ((EditorInfo) this.editorInfo).debuggableHasEditor = false;
            if (((EditorInfo) this.editorInfo).debuggable) {
                ((EditorInfo) this.editorInfo).debuggable_Index = stringBlock.addString("debuggable");
                T t2 = this.editorInfo;
                ((EditorInfo) t2).debuggable_Value = stringBlock.putString(String.valueOf(((EditorInfo) t2).debuggable));
                ((EditorInfo) this.editorInfo).debuggableHasEditor = true;
                ((EditorInfo) this.editorInfo).debuggableNewEditor = true;
            }
        }
        if (((EditorInfo) this.editorInfo).label != null) {
            ((EditorInfo) this.editorInfo).labelHasEditor = true;
            T t3 = this.editorInfo;
            ((EditorInfo) t3).label_Value = stringBlock.addString(String.valueOf(((EditorInfo) t3).label));
        }
        if (((EditorInfo) this.editorInfo).appName != null && !((EditorInfo) this.editorInfo).appName.equals("")) {
            ((EditorInfo) this.editorInfo).appNameHasEditor = true;
            this.appNameIndex = stringBlock.addString(((EditorInfo) this.editorInfo).appName);
        }
    }

    /* loaded from: classes12.dex */
    public static class EditorInfo {
        public static final String DEBUGGABLE = "debuggable";
        public static final String LABEL = "label";
        private String appName;
        private boolean appNameHasEditor;
        private boolean debuggable;
        private boolean debuggableHasEditor;
        private boolean debuggableNewEditor;
        private int debuggable_Index;
        private int debuggable_Value;
        private String label;
        private boolean labelHasEditor;
        private int label_Name;
        private int label_Value;

        public EditorInfo(boolean z) {
            this.debuggable = false;
            this.labelHasEditor = false;
            this.appNameHasEditor = false;
            this.debuggableHasEditor = false;
            this.debuggableNewEditor = false;
            this.debuggable = z;
        }

        public EditorInfo(String str, boolean z) {
            this.debuggable = false;
            this.labelHasEditor = false;
            this.appNameHasEditor = false;
            this.debuggableHasEditor = false;
            this.debuggableNewEditor = false;
            this.label = str;
            this.debuggable = z;
        }

        public EditorInfo(String str, String str2, boolean z) {
            this(str2, z);
            this.appName = str;
        }
    }

    public String getOrginApplicationName() {
        return this.orginApplicationName;
    }
}
