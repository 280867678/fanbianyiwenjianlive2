package org.dom4j.tree;

import java.util.List;
import org.dom4j.p552a.AbstractC20364b;

/* loaded from: classes.dex */
public class DefaultDocumentType extends AbstractDocumentType {
    protected String elementName;
    private List<AbstractC20364b> externalDeclarations;
    private List<AbstractC20364b> internalDeclarations;
    private String publicID;
    private String systemID;

    public DefaultDocumentType() {
    }

    public DefaultDocumentType(String str, String str2) {
        this.elementName = str;
        this.systemID = str2;
    }

    public DefaultDocumentType(String str, String str2, String str3) {
        this.elementName = str;
        this.publicID = str2;
        this.systemID = str3;
    }

    @Override // org.dom4j.AbstractC20394h
    public String getElementName() {
        return this.elementName;
    }

    @Override // org.dom4j.AbstractC20394h
    public void setElementName(String str) {
        this.elementName = str;
    }

    @Override // org.dom4j.AbstractC20394h
    public String getPublicID() {
        return this.publicID;
    }

    @Override // org.dom4j.AbstractC20394h
    public void setPublicID(String str) {
        this.publicID = str;
    }

    @Override // org.dom4j.AbstractC20394h
    public String getSystemID() {
        return this.systemID;
    }

    @Override // org.dom4j.AbstractC20394h
    public void setSystemID(String str) {
        this.systemID = str;
    }

    @Override // org.dom4j.AbstractC20394h
    public List<AbstractC20364b> getInternalDeclarations() {
        return this.internalDeclarations;
    }

    @Override // org.dom4j.AbstractC20394h
    public void setInternalDeclarations(List<AbstractC20364b> list) {
        this.internalDeclarations = list;
    }

    @Override // org.dom4j.AbstractC20394h
    public List<AbstractC20364b> getExternalDeclarations() {
        return this.externalDeclarations;
    }

    @Override // org.dom4j.AbstractC20394h
    public void setExternalDeclarations(List<AbstractC20364b> list) {
        this.externalDeclarations = list;
    }
}
