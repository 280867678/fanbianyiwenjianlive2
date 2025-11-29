package org.fourthline.cling.model.message.header;

import org.seamless.util.C21483e;

/* loaded from: classes.dex */
public class ContentTypeHeader extends UpnpHeader<C21483e> {
    public static final C21483e DEFAULT_CONTENT_TYPE = C21483e.m1289a("text/xml");
    public static final C21483e DEFAULT_CONTENT_TYPE_UTF8 = C21483e.m1289a("text/xml;charset=\"utf-8\"");

    public ContentTypeHeader() {
        setValue(DEFAULT_CONTENT_TYPE);
    }

    public ContentTypeHeader(C21483e eVar) {
        setValue(eVar);
    }

    public ContentTypeHeader(String str) throws InvalidHeaderException {
        setString(str);
    }

    @Override // org.fourthline.cling.model.message.header.UpnpHeader
    public void setString(String str) throws InvalidHeaderException {
        setValue(C21483e.m1289a(str));
    }

    @Override // org.fourthline.cling.model.message.header.UpnpHeader
    public String getString() {
        return getValue().toString();
    }

    public boolean isUDACompliantXML() {
        return isText() && getValue().m1284c().equals(DEFAULT_CONTENT_TYPE.m1284c());
    }

    public boolean isText() {
        return getValue() != null && getValue().m1290a().equals(DEFAULT_CONTENT_TYPE.m1290a());
    }
}
