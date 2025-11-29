package org.apache.http.impl.client.cache;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.http.client.cache.Resource;
import org.apache.http.client.cache.ResourceFactory;

/* loaded from: classes3.dex */
public class FileResourceFactory implements ResourceFactory {

    /* renamed from: a */
    public final File f43561a;

    /* renamed from: b */
    public final BasicIdGenerator f43562b = new BasicIdGenerator();

    public FileResourceFactory(File file) {
        this.f43561a = file;
    }

    /* renamed from: a */
    public final File m1213a(String str) {
        StringBuilder sb = new StringBuilder();
        this.f43562b.m1398a(sb);
        sb.append('.');
        int min = Math.min(str.length(), 100);
        for (int i = 0; i < min; i++) {
            char charAt = str.charAt(i);
            if (Character.isLetterOrDigit(charAt) || charAt == '.') {
                sb.append(charAt);
            } else {
                sb.append('-');
            }
        }
        return new File(this.f43561a, sb.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
        r10.m2060c();
     */
    /* JADX WARN: Finally extract failed */
    @Override // org.apache.http.client.cache.ResourceFactory
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.apache.http.client.cache.Resource mo1209a(java.lang.String r8, java.io.InputStream r9, org.apache.http.client.cache.InputLimit r10) throws java.io.IOException {
        /*
            r7 = this;
            java.io.File r8 = r7.m1213a(r8)
            java.io.FileOutputStream r0 = new java.io.FileOutputStream
            r0.<init>(r8)
            r1 = 2048(0x800, float:2.87E-42)
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L32
            r2 = 0
        Lf:
            int r4 = r9.read(r1)     // Catch: java.lang.Throwable -> L32
            r5 = -1
            if (r4 == r5) goto L29
            r5 = 0
            r0.write(r1, r5, r4)     // Catch: java.lang.Throwable -> L32
            long r4 = (long) r4     // Catch: java.lang.Throwable -> L32
            long r2 = r2 + r4
            if (r10 == 0) goto Lf
            long r4 = r10.m2062a()     // Catch: java.lang.Throwable -> L32
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto Lf
            r10.m2060c()     // Catch: java.lang.Throwable -> L32
        L29:
            r0.close()
            org.apache.http.impl.client.cache.FileResource r9 = new org.apache.http.impl.client.cache.FileResource
            r9.<init>(r8)
            return r9
        L32:
            r8 = move-exception
            r0.close()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.impl.client.cache.FileResourceFactory.mo1209a(java.lang.String, java.io.InputStream, org.apache.http.client.cache.InputLimit):org.apache.http.client.cache.Resource");
    }

    @Override // org.apache.http.client.cache.ResourceFactory
    /* renamed from: a */
    public Resource mo1208a(String str, Resource resource) throws IOException {
        File a = m1213a(str);
        if (resource instanceof FileResource) {
            IOUtils.m1195a(((FileResource) resource).m1214b(), a);
        } else {
            IOUtils.m1192b(resource.mo1210k(), new FileOutputStream(a));
        }
        return new FileResource(a);
    }
}
