package com.seven.movie.hotfix.pack.axmleditor.editor;

import com.seven.movie.hotfix.pack.axmleditor.decode.AXMLDoc;
import com.seven.movie.hotfix.pack.axmleditor.decode.BTagNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.BTagNode.Attribute;
import com.seven.movie.hotfix.pack.axmleditor.decode.BXMLNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.StringBlock;
import java.io.PrintStream;

public class ApplicationInfoEditor extends BaseEditor<EditorInfo> {
    private int appNameIndex = null;
    private String orginApplicationName;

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

    public String getEditorName() {
        return "application";
    }

    public ApplicationInfoEditor(AXMLDoc aXMLDoc) {
        super(aXMLDoc);
    }

    protected void editor() {
        BTagNode bTagNode = (BTagNode) findNode();
        if (bTagNode != null) {
            StringBlock stringBlock = this.doc.getStringBlock();
            int attrStringForKey = bTagNode.getAttrStringForKey(this.attr_name);
            String stringFor = stringBlock.getStringFor(attrStringForKey);
            PrintStream printStream = System.out;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("origin application name: ");
            stringBuilder.append(stringFor);
            printStream.println(stringBuilder.toString());
            this.orginApplicationName = stringFor;
            PrintStream printStream2 = System.out;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("editorInfo.labelHasEditor: ");
            stringBuilder2.append(((EditorInfo) this.editorInfo).labelHasEditor);
            stringBuilder2.append(" label:");
            stringBuilder2.append(((EditorInfo) this.editorInfo).label);
            printStream2.println(stringBuilder2.toString());
            if (((EditorInfo) this.editorInfo).labelHasEditor) {
                bTagNode.setAttrStringForKey(((EditorInfo) this.editorInfo).label_Name, ((EditorInfo) this.editorInfo).label_Value);
                stringBlock.setString(((EditorInfo) this.editorInfo).label_Value, ((EditorInfo) this.editorInfo).label);
            }
            if (((EditorInfo) this.editorInfo).debuggableHasEditor) {
                if (((EditorInfo) this.editorInfo).debuggableNewEditor) {
                    Attribute attribute = new Attribute(this.namespace, ((EditorInfo) this.editorInfo).debuggable_Index, 3);
                    attribute.setValue(18, ((EditorInfo) this.editorInfo).debuggable);
                    bTagNode.setAttribute(attribute);
                } else {
                    for (Attribute attribute2 : bTagNode.getAttribute()) {
                        if (attribute2.mName == ((EditorInfo) this.editorInfo).debuggable_Index) {
                            attribute2.setValue(18, ((EditorInfo) this.editorInfo).debuggable);
                            break;
                        }
                    }
                }
                stringBlock.setString(((EditorInfo) this.editorInfo).debuggable_Value, String.valueOf(((EditorInfo) this.editorInfo).debuggable));
            }
            if (((EditorInfo) this.editorInfo).appNameHasEditor) {
                bTagNode.setAttrStringForKey(this.attr_name, attrStringForKey);
                stringBlock.setString(attrStringForKey, ((EditorInfo) this.editorInfo).appName);
            }
        }
    }

    protected BXMLNode findNode() {
        return this.doc.getApplicationNode();
    }

    protected void registStringBlock(StringBlock stringBlock) {
        Object obj;
        this.namespace = stringBlock.putString(XEditor.NAME_SPACE);
        this.attr_name = stringBlock.putString("name");
        this.attr_value = stringBlock.putString("value");
        ((EditorInfo) this.editorInfo).label_Name = stringBlock.putString("label");
        String str = "debuggable";
        if (stringBlock.containsString(str)) {
            ((EditorInfo) this.editorInfo).debuggable_Index = stringBlock.getStringMapping(str);
            obj = this.editorInfo;
            ((EditorInfo) obj).debuggable_Value = stringBlock.putString(String.valueOf(((EditorInfo) obj).debuggable));
            ((EditorInfo) this.editorInfo).debuggableNewEditor = false;
            ((EditorInfo) this.editorInfo).debuggableHasEditor = true;
        } else {
            ((EditorInfo) this.editorInfo).debuggableHasEditor = false;
            if (((EditorInfo) this.editorInfo).debuggable) {
                ((EditorInfo) this.editorInfo).debuggable_Index = stringBlock.addString(str);
                obj = this.editorInfo;
                ((EditorInfo) obj).debuggable_Value = stringBlock.putString(String.valueOf(((EditorInfo) obj).debuggable));
                ((EditorInfo) this.editorInfo).debuggableHasEditor = true;
                ((EditorInfo) this.editorInfo).debuggableNewEditor = true;
            }
        }
        if (((EditorInfo) this.editorInfo).label != null) {
            ((EditorInfo) this.editorInfo).labelHasEditor = true;
            obj = this.editorInfo;
            ((EditorInfo) obj).label_Value = stringBlock.addString(String.valueOf(((EditorInfo) obj).label));
        }
        if (((EditorInfo) this.editorInfo).appName != null && !((EditorInfo) this.editorInfo).appName.equals("")) {
            ((EditorInfo) this.editorInfo).appNameHasEditor = true;
            this.appNameIndex = stringBlock.addString(((EditorInfo) this.editorInfo).appName);
        }
    }

    public String getOrginApplicationName() {
        return this.orginApplicationName;
    }
}
