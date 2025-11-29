package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6422du;
import com.xiaomi.push.service.C6671av;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.Adler32;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.fc */
/* loaded from: classes2.dex */
public class C6471fc {

    /* renamed from: a */
    private C6480fh f24581a;

    /* renamed from: a */
    private InputStream f24582a;

    /* renamed from: a */
    private volatile boolean f24585a;

    /* renamed from: a */
    private byte[] f24586a;

    /* renamed from: a */
    private ByteBuffer f24583a = ByteBuffer.allocate(2048);

    /* renamed from: b */
    private ByteBuffer f24587b = ByteBuffer.allocate(4);

    /* renamed from: a */
    private Adler32 f24584a = new Adler32();

    /* renamed from: a */
    private C6478ff f24580a = new C6478ff();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6471fc(InputStream inputStream, C6480fh fhVar) {
        this.f24582a = new BufferedInputStream(inputStream);
        this.f24581a = fhVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0068, code lost:
        if (r0 < 2048) goto L_0x003f;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b5  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.nio.ByteBuffer m1914a() {
        /*
            r8 = this;
            java.nio.ByteBuffer r0 = r8.f24583a
            r0.clear()
            java.nio.ByteBuffer r0 = r8.f24583a
            r1 = 8
            r8.m1912a(r0, r1)
            java.nio.ByteBuffer r0 = r8.f24583a
            r1 = 0
            short r0 = r0.getShort(r1)
            java.nio.ByteBuffer r2 = r8.f24583a
            r3 = 2
            short r2 = r2.getShort(r3)
            r3 = -15618(0xffffffffffffc2fe, float:NaN)
            if (r0 != r3) goto L_0x00e8
            r0 = 5
            if (r2 != r0) goto L_0x00e8
            java.nio.ByteBuffer r0 = r8.f24583a
            r2 = 4
            int r0 = r0.getInt(r2)
            java.nio.ByteBuffer r3 = r8.f24583a
            int r3 = r3.position()
            r4 = 32768(0x8000, float:4.5918E-41)
            if (r0 > r4) goto L_0x00e0
            int r4 = r0 + 4
            java.nio.ByteBuffer r5 = r8.f24583a
            int r5 = r5.remaining()
            if (r4 <= r5) goto L_0x005c
            int r4 = r0 + 2048
        L_0x003f:
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.allocate(r4)
            java.nio.ByteBuffer r5 = r8.f24583a
            byte[] r5 = r5.array()
            java.nio.ByteBuffer r6 = r8.f24583a
            int r6 = r6.arrayOffset()
            java.nio.ByteBuffer r7 = r8.f24583a
            int r7 = r7.position()
            int r6 = r6 + r7
            r4.put(r5, r1, r6)
            r8.f24583a = r4
            goto L_0x006b
        L_0x005c:
            java.nio.ByteBuffer r4 = r8.f24583a
            int r4 = r4.capacity()
            r5 = 4096(0x1000, float:5.74E-42)
            if (r4 <= r5) goto L_0x006b
            r4 = 2048(0x800, float:2.87E-42)
            if (r0 >= r4) goto L_0x006b
            goto L_0x003f
        L_0x006b:
            java.nio.ByteBuffer r4 = r8.f24583a
            r8.m1912a(r4, r0)
            java.nio.ByteBuffer r4 = r8.f24587b
            r4.clear()
            java.nio.ByteBuffer r4 = r8.f24587b
            r8.m1912a(r4, r2)
            java.nio.ByteBuffer r2 = r8.f24587b
            r2.position(r1)
            java.nio.ByteBuffer r2 = r8.f24587b
            int r2 = r2.getInt()
            java.util.zip.Adler32 r4 = r8.f24584a
            r4.reset()
            java.util.zip.Adler32 r4 = r8.f24584a
            java.nio.ByteBuffer r5 = r8.f24583a
            byte[] r5 = r5.array()
            java.nio.ByteBuffer r6 = r8.f24583a
            int r6 = r6.position()
            r4.update(r5, r1, r6)
            java.util.zip.Adler32 r1 = r8.f24584a
            long r4 = r1.getValue()
            int r1 = (int) r4
            if (r2 != r1) goto L_0x00b5
            byte[] r1 = r8.f24586a
            if (r1 == 0) goto L_0x00b2
            java.nio.ByteBuffer r2 = r8.f24583a
            byte[] r2 = r2.array()
            r4 = 1
            com.xiaomi.push.service.C6689be.m602a(r1, r2, r4, r3, r0)
        L_0x00b2:
            java.nio.ByteBuffer r0 = r8.f24583a
            return r0
        L_0x00b5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "CRC = "
            r0.append(r1)
            java.util.zip.Adler32 r1 = r8.f24584a
            long r3 = r1.getValue()
            int r1 = (int) r3
            r0.append(r1)
            java.lang.String r1 = " and "
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3173a(r0)
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "Corrupted Blob bad CRC"
            r0.<init>(r1)
            throw r0
        L_0x00e0:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "Blob size too large"
            r0.<init>(r1)
            throw r0
        L_0x00e8:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "Malformed Input"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C6471fc.m1914a():java.nio.ByteBuffer");
    }

    /* renamed from: a */
    private void m1912a(ByteBuffer byteBuffer, int i) {
        int position = byteBuffer.position();
        do {
            int read = this.f24582a.read(byteBuffer.array(), position, i);
            if (read != -1) {
                i -= read;
                position += read;
            } else {
                throw new EOFException();
            }
        } while (i > 0);
        byteBuffer.position(position);
    }

    /* renamed from: c */
    private void m1910c() {
        StringBuilder sb;
        String str;
        boolean z = false;
        this.f24585a = false;
        C6469fa a = m1915a();
        if ("CONN".equals(a.m1938a())) {
            C6422du.C6428f a2 = C6422du.C6428f.m2142a(a.m1935a());
            if (a2.mo26326a()) {
                this.f24581a.mo1836a(a2.mo26326a());
                z = true;
            }
            if (a2.m2140c()) {
                C6422du.C6424b a3 = a2.mo26326a();
                C6469fa faVar = new C6469fa();
                faVar.m1929a("SYNC", "CONF");
                faVar.m1926a(a3.mo26326a(), (String) null);
                this.f24581a.m1891a(faVar);
            }
            AbstractC6188c.m3173a("[Slim] CONN: host = " + a2.mo26328b());
        }
        if (z) {
            this.f24586a = this.f24581a.mo26338a();
            while (!this.f24585a) {
                C6469fa a4 = m1915a();
                this.f24581a.mo1829c();
                switch (a4.m1937a()) {
                    case 1:
                        this.f24581a.m1891a(a4);
                        break;
                    case 2:
                        if ("SECMSG".equals(a4.m1938a()) && ((a4.m1939a() == 2 || a4.m1939a() == 3) && TextUtils.isEmpty(a4.m1924b()))) {
                            try {
                                this.f24581a.m1888b(this.f24580a.m1894a(a4.m1930a(C6671av.m655a().m644a(Integer.valueOf(a4.m1939a()).toString(), a4.m1917g()).f25909h), this.f24581a));
                            } catch (Exception e) {
                                e = e;
                                sb = new StringBuilder();
                                sb.append("[Slim] Parse packet from Blob chid=");
                                sb.append(a4.m1939a());
                                sb.append("; Id=");
                                sb.append(a4.m1919e());
                                sb.append(" failure:");
                                sb.append(e.getMessage());
                                str = sb.toString();
                                AbstractC6188c.m3173a(str);
                            }
                        }
                        this.f24581a.m1891a(a4);
                        break;
                    case 3:
                        try {
                            this.f24581a.m1888b(this.f24580a.m1894a(a4.m1935a(), this.f24581a));
                        } catch (Exception e2) {
                            e = e2;
                            sb = new StringBuilder();
                            sb.append("[Slim] Parse packet from Blob chid=");
                            sb.append(a4.m1939a());
                            sb.append("; Id=");
                            sb.append(a4.m1919e());
                            sb.append(" failure:");
                            sb.append(e.getMessage());
                            str = sb.toString();
                            AbstractC6188c.m3173a(str);
                        }
                    default:
                        str = "[Slim] unknow blob type " + ((int) a4.m1937a());
                        AbstractC6188c.m3173a(str);
                        break;
                }
            }
            return;
        }
        AbstractC6188c.m3173a("[Slim] Invalid CONN");
        throw new IOException("Invalid Connection");
    }

    /* renamed from: a */
    C6469fa m1915a() {
        int i;
        IOException e;
        ByteBuffer a;
        try {
            a = m1914a();
            i = a.position();
        } catch (IOException e2) {
            e = e2;
            i = 0;
        }
        try {
            a.flip();
            a.position(8);
            C6469fa fgVar = i == 8 ? new C6479fg() : C6469fa.m1928a(a.slice());
            AbstractC6188c.m3165c("[Slim] Read {cmd=" + fgVar.m1938a() + ";chid=" + fgVar.m1939a() + ";len=" + i + "}");
            return fgVar;
        } catch (IOException e3) {
            e = e3;
            if (i == 0) {
                i = this.f24583a.position();
            }
            StringBuilder sb = new StringBuilder();
            sb.append("[Slim] read Blob [");
            byte[] array = this.f24583a.array();
            if (i > 128) {
                i = 128;
            }
            sb.append(C6299af.m2692a(array, 0, i));
            sb.append("] Err:");
            sb.append(e.getMessage());
            AbstractC6188c.m3173a(sb.toString());
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1913a() {
        try {
            m1910c();
        } catch (IOException e) {
            if (!this.f24585a) {
                throw e;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m1911b() {
        this.f24585a = true;
    }
}
