package org.apache.http.client.entity;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public class DeflateInputStreamFactory implements InputStreamFactory {

    /* renamed from: a */
    public static final DeflateInputStreamFactory f42668a = new DeflateInputStreamFactory();

    /* renamed from: a */
    public static DeflateInputStreamFactory m2019a() {
        return f42668a;
    }

    @Override // org.apache.http.client.entity.InputStreamFactory
    /* renamed from: a */
    public InputStream mo2017a(InputStream inputStream) throws IOException {
        return new DeflateInputStream(inputStream);
    }
}
