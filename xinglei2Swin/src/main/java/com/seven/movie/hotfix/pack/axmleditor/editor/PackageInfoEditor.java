package com.seven.movie.hotfix.pack.axmleditor.editor;

import com.seven.movie.hotfix.pack.axmleditor.decode.AXMLDoc;
import com.seven.movie.hotfix.pack.axmleditor.decode.BTagNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.BTagNode.Attribute;
import com.seven.movie.hotfix.pack.axmleditor.decode.BXMLNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.StringBlock;
import java.io.PrintStream;

public class PackageInfoEditor extends BaseEditor<EditorInfo> {
    private int manifest;
    private int pkgName;
    private int verCode;
    private int verName;

    public static class EditorInfo {
        public static final String PACKAGE = "package";
        public static final String VERSIONCODE = "versionCode";
        public static final String VERSIONNAME = "versionName";
        private String packageName;
        private boolean pkgNameHasEdit = false;
        private int pkgName_Value;
        private boolean verCodeHasEdit = false;
        private int verCode_Value;
        private boolean verNameHasEdit = false;
        private int verName_Value;
        private int versionCode;
        private String versionName;

        public EditorInfo(int i, String str, String str2) {
            this.versionCode = i;
            this.versionName = str;
            this.packageName = str2;
        }

        public int getVersionCode() {
            return this.versionCode;
        }

        public void setVersionCode(int i) {
            this.versionCode = i;
        }

        public String getVersionName() {
            return this.versionName;
        }

        public void setVersionName(String str) {
            this.versionName = str;
        }

        public String getPackageName() {
            return this.packageName;
        }

        public void setPackageName(String str) {
            this.packageName = str;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("EditorInfo{versionCode=");
            stringBuilder.append(this.versionCode);
            stringBuilder.append(", versionName='");
            stringBuilder.append(this.versionName);
            stringBuilder.append('\'');
            stringBuilder.append(", packageName='");
            stringBuilder.append(this.packageName);
            stringBuilder.append('\'');
            stringBuilder.append(", verCode_Value=");
            stringBuilder.append(this.verCode_Value);
            stringBuilder.append(", verName_Value=");
            stringBuilder.append(this.verName_Value);
            stringBuilder.append(", pkgName_Value=");
            stringBuilder.append(this.pkgName_Value);
            stringBuilder.append(", verCodeHasEdit=");
            stringBuilder.append(this.verCodeHasEdit);
            stringBuilder.append(", verNameHasEdit=");
            stringBuilder.append(this.verNameHasEdit);
            stringBuilder.append(", pkgNameHasEdit=");
            stringBuilder.append(this.pkgNameHasEdit);
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

    public String getEditorName() {
        return XEditor.NODE_MANIFEST;
    }

    public PackageInfoEditor(AXMLDoc aXMLDoc) {
        super(aXMLDoc);
    }

    protected void editor() {
        BTagNode bTagNode = (BTagNode) findNode();
        if (bTagNode != null) {
            StringBlock stringBlock = this.doc.getStringBlock();
            String stringFor = stringBlock.getStringFor(bTagNode.getAttrStringForKey(this.pkgName));
            PrintStream printStream = System.out;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("origin package name: ");
            stringBuilder.append(stringFor);
            printStream.println(stringBuilder.toString());
            if (((EditorInfo) this.editorInfo).verCodeHasEdit) {
                for (Attribute attribute : bTagNode.getAttribute()) {
                    if (attribute.mName == this.verCode) {
                        attribute.setValue(16, ((EditorInfo) this.editorInfo).versionCode);
                    }
                }
                stringBlock.setString(((EditorInfo) this.editorInfo).verCode_Value, String.valueOf(((EditorInfo) this.editorInfo).versionCode));
            }
            if (((EditorInfo) this.editorInfo).verNameHasEdit) {
                bTagNode.setAttrStringForKey(this.verName, ((EditorInfo) this.editorInfo).verName_Value);
                stringBlock.setString(((EditorInfo) this.editorInfo).verName_Value, ((EditorInfo) this.editorInfo).versionName);
            }
            if (((EditorInfo) this.editorInfo).pkgNameHasEdit) {
                bTagNode.setAttrStringForKey(this.pkgName, ((EditorInfo) this.editorInfo).pkgName_Value);
                stringBlock.setString(((EditorInfo) this.editorInfo).pkgName_Value, ((EditorInfo) this.editorInfo).packageName);
            }
        }
    }

    protected BXMLNode findNode() {
        return this.doc.getManifestNode();
    }

    protected void registStringBlock(StringBlock stringBlock) {
        this.namespace = stringBlock.putString(XEditor.NAME_SPACE);
        this.manifest = stringBlock.putString(XEditor.NODE_MANIFEST);
        this.attr_name = stringBlock.putString("name");
        this.attr_value = stringBlock.putString("value");
        this.verCode = stringBlock.putString("versionCode");
        this.verName = stringBlock.putString("versionName");
        this.pkgName = stringBlock.putString("package");
        if (((EditorInfo) this.editorInfo).versionCode > 0) {
            ((EditorInfo) this.editorInfo).verCodeHasEdit = true;
            Object obj = this.editorInfo;
            ((EditorInfo) obj).verCode_Value = stringBlock.addString(String.valueOf(((EditorInfo) obj).versionCode));
        }
        if (((EditorInfo) this.editorInfo).versionName != null) {
            ((EditorInfo) this.editorInfo).verNameHasEdit = true;
            obj = this.editorInfo;
            ((EditorInfo) obj).verName_Value = stringBlock.addString(((EditorInfo) obj).versionName);
        }
        if (((EditorInfo) this.editorInfo).packageName != null) {
            ((EditorInfo) this.editorInfo).pkgNameHasEdit = true;
            obj = this.editorInfo;
            ((EditorInfo) obj).pkgName_Value = stringBlock.addString(((EditorInfo) obj).packageName);
        }
    }
}
