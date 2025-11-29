package org.apache.http.client.cache;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;

/* loaded from: classes3.dex */
public interface Resource extends Serializable {
    /* renamed from: a */
    void mo1212a();

    /* renamed from: k */
    InputStream mo1210k() throws IOException;

    long length();
}
