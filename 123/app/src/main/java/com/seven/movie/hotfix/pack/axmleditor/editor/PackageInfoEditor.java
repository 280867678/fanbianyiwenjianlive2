package com.seven.movie.hotfix.pack.axmleditor.editor;

import com.seven.movie.hotfix.pack.axmleditor.decode.AXMLDoc;
import com.seven.movie.hotfix.pack.axmleditor.decode.BTagNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.BXMLNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.StringBlock;

/* loaded from: classes12.dex */
public class PackageInfoEditor extends BaseEditor<EditorInfo> {
    private int manifest;
    private int pkgName;
    private int verCode;
    private int verName;

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    public String getEditorName() {
        return XEditor.NODE_MANIFEST;
    }

    public PackageInfoEditor(AXMLDoc aXMLDoc) {
        super(aXMLDoc);
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected void editor() {
        BTagNode.Attribute[] attribute;
        BTagNode bTagNode = (BTagNode) findNode();
        if (bTagNode != null) {
            StringBlock stringBlock = this.doc.getStringBlock();
            String stringFor = stringBlock.getStringFor(bTagNode.getAttrStringForKey(this.pkgName));
            System.out.println("origin package name: " + stringFor);
            if (((EditorInfo) this.editorInfo).verCodeHasEdit) {
                for (BTagNode.Attribute attribute2 : bTagNode.getAttribute()) {
                    if (attribute2.mName == this.verCode) {
                        attribute2.setValue(16, ((EditorInfo) this.editorInfo).versionCode);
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

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
    protected BXMLNode findNode() {
        return this.doc.getManifestNode();
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.BaseEditor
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
            T t = this.editorInfo;
            ((EditorInfo) t).verCode_Value = stringBlock.addString(String.valueOf(((EditorInfo) t).versionCode));
        }
        if (((EditorInfo) this.editorInfo).versionName != null) {
            ((EditorInfo) this.editorInfo).verNameHasEdit = true;
            T t2 = this.editorInfo;
            ((EditorInfo) t2).verName_Value = stringBlock.addString(((EditorInfo) t2).versionName);
        }
        if (((EditorInfo) this.editorInfo).packageName != null) {
            ((EditorInfo) this.editorInfo).pkgNameHasEdit = true;
            T t3 = this.editorInfo;
            ((EditorInfo) t3).pkgName_Value = stringBlock.addString(((EditorInfo) t3).packageName);
        }
    }

    /* loaded from: classes12.dex */
    public static class EditorInfo {
        public static final String PACKAGE = "package";
        public static final String VERSIONCODE = "versionCode";
        public static final String VERSIONNAME = "versionName";
        private String packageName;
        private int pkgName_Value;
        private int verCode_Value;
        private int verName_Value;
        private int versionCode;
        private String versionName;
        private boolean verCodeHasEdit = false;
        private boolean verNameHasEdit = false;
        private boolean pkgNameHasEdit = false;

        public EditorInfo() {
        }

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
            return "EditorInfo{versionCode=" + this.versionCode + ", versionName='" + this.versionName + "', packageName='" + this.packageName + "', verCode_Value=" + this.verCode_Value + ", verName_Value=" + this.verName_Value + ", pkgName_Value=" + this.pkgName_Value + ", verCodeHasEdit=" + this.verCodeHasEdit + ", verNameHasEdit=" + this.verNameHasEdit + ", pkgNameHasEdit=" + this.pkgNameHasEdit + '}';
        }
    }
}
