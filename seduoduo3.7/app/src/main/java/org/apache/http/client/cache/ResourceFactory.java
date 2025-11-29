package org.apache.http.client.cache;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public interface ResourceFactory {
    /* renamed from: a */
    Resource mo1209a(String str, InputStream inputStream, InputLimit inputLimit) throws IOException;

    /* renamed from: a */
    Resource mo1208a(String str, Resource resource) throws IOException;
}
