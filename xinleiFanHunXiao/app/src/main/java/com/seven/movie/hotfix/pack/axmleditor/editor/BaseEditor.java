package com.seven.movie.hotfix.pack.axmleditor.editor;

import com.seven.movie.hotfix.pack.axmleditor.decode.AXMLDoc;
import com.seven.movie.hotfix.pack.axmleditor.decode.BXMLNode;
import com.seven.movie.hotfix.pack.axmleditor.decode.StringBlock;

/* loaded from: classes12.dex */
public abstract class BaseEditor<T> implements XEditor {
    protected String arrrValue;
    protected String attrName;
    protected int attr_name;
    protected int attr_value;
    protected AXMLDoc doc;
    protected T editorInfo;
    protected int namespace;

    protected abstract void editor();

    protected abstract BXMLNode findNode();

    public abstract String getEditorName();

    protected abstract void registStringBlock(StringBlock stringBlock);

    public BaseEditor(AXMLDoc aXMLDoc) {
        this.doc = aXMLDoc;
    }

    public void setEditorInfo(T t) {
        this.editorInfo = t;
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.XEditor
    public void setEditor(String str, String str2) {
        this.attrName = str;
        this.arrrValue = str2;
    }

    @Override // com.seven.movie.hotfix.pack.axmleditor.editor.XEditor
    public void commit() {
        if (this.editorInfo != null) {
            registStringBlock(this.doc.getStringBlock());
            editor();
        }
    }
}
