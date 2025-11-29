package org.apache.http.impl.client.cache;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.client.cache.InputLimit;
import org.apache.http.client.cache.Resource;
import org.apache.http.client.cache.ResourceFactory;

/* loaded from: classes3.dex */
public class HeapResourceFactory implements ResourceFactory {
    @Override // org.apache.http.client.cache.ResourceFactory
    /* renamed from: a */
    public Resource mo1209a(String str, InputStream inputStream, InputLimit inputLimit) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[2048];
        long j = 0;
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, read);
            j += read;
            if (inputLimit != null && j > inputLimit.m2062a()) {
                inputLimit.m2060c();
                break;
            }
        }
        return m1207a(byteArrayOutputStream.toByteArray());
    }

    @Override // org.apache.http.client.cache.ResourceFactory
    /* renamed from: a */
    public Resource mo1208a(String str, Resource resource) throws IOException {
        byte[] bArr;
        if (resource instanceof HeapResource) {
            bArr = ((HeapResource) resource).m1211b();
        } else {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            IOUtils.m1192b(resource.mo1210k(), byteArrayOutputStream);
            bArr = byteArrayOutputStream.toByteArray();
        }
        return m1207a(bArr);
    }

    /* renamed from: a */
    public Resource m1207a(byte[] bArr) {
        return new HeapResource(bArr);
    }
}
