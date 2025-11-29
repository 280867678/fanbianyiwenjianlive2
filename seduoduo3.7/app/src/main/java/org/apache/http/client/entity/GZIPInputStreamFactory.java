package org.apache.http.client.entity;

import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* loaded from: classes3.dex */
public class GZIPInputStreamFactory implements InputStreamFactory {

    /* renamed from: a */
    public static final GZIPInputStreamFactory f42669a = new GZIPInputStreamFactory();

    /* renamed from: a */
    public static GZIPInputStreamFactory m2018a() {
        return f42669a;
    }

    @Override // org.apache.http.client.entity.InputStreamFactory
    /* renamed from: a */
    public InputStream mo2017a(InputStream inputStream) throws IOException {
        return new GZIPInputStream(inputStream);
    }
}
