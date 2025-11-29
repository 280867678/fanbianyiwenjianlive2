package tencent.p647u3;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;
import tencent.p081bu.Converter;
import tencent.p081bu.Retrofit;
import tencent.p332jt.AbstractC2797k0;

/* renamed from: tencent.u3.e */
/* loaded from: classes.dex */
public class StringResponseConverter implements Converter<AbstractC2797k0, Object> {

    /* renamed from: a */
    public Retrofit f21038a;

    public StringResponseConverter() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006c, code lost:
        r1 = m3130d(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0070, code lost:
        if (r1 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0073, code lost:
        if (r1.length <= 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
        r2 = new java.lang.String(r1, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007b, code lost:
        r2 = new java.lang.String(r5, r0);
     */
    /* JADX WARN: Finally extract failed */
    @Override // tencent.p081bu.Converter
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo2205a(tencent.p332jt.AbstractC2797k0 r7) {
        /*
            r6 = this;
            tencent.jt.k0 r7 = (tencent.p332jt.AbstractC2797k0) r7
            java.lang.String r0 = "response body is empty"
            if (r7 == 0) goto Lbb
            long r1 = r7.mo5349s()
            r3 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 > 0) goto Laf
            tencent.vt.h r3 = r7.mo5350T()
            r4 = 0
            byte[] r5 = r3.mo2065w()     // Catch: java.lang.Throwable -> La6
            tencent.p332jt.AbstractC2797k0.m7633b(r4, r3)
            r3 = -1
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L49
            int r3 = r5.length
            long r3 = (long) r3
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 != 0) goto L2a
            goto L49
        L2a:
            java.io.IOException r7 = new java.io.IOException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "Content-Length ("
            r0.append(r3)
            r0.append(r1)
            java.lang.String r1 = ") and stream length ("
            r0.append(r1)
            int r1 = r5.length
            java.lang.String r2 = ") disagree"
            java.lang.String r0 = tencent.p583s1.outline.m3656J(r0, r1, r2)
            r7.<init>(r0)
            throw r7
        L49:
            if (r5 == 0) goto La0
            int r1 = r5.length
            if (r1 == 0) goto La0
            java.lang.String r0 = r6.mo3131c()     // Catch: java.lang.Throwable -> L8e java.io.UnsupportedEncodingException -> L90
            r1 = 0
            int r2 = r5.length     // Catch: java.lang.Throwable -> L8e java.io.UnsupportedEncodingException -> L90
            r3 = 2
            if (r2 >= r3) goto L58
            goto L6a
        L58:
            r2 = r5[r1]     // Catch: java.lang.Throwable -> L8e java.io.UnsupportedEncodingException -> L90
            r2 = r2 & 255(0xff, float:3.57E-43)
            r3 = 1
            r4 = r5[r3]     // Catch: java.lang.Throwable -> L8e java.io.UnsupportedEncodingException -> L90
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << 8
            r2 = r2 | r4
            r4 = 35615(0x8b1f, float:4.9907E-41)
            if (r2 != r4) goto L6a
            r1 = r3
        L6a:
            if (r1 == 0) goto L81
            byte[] r1 = r6.m3130d(r5)     // Catch: java.lang.Throwable -> L8e java.io.UnsupportedEncodingException -> L90
            if (r1 == 0) goto L7b
            int r2 = r1.length     // Catch: java.lang.Throwable -> L8e java.io.UnsupportedEncodingException -> L90
            if (r2 <= 0) goto L7b
            java.lang.String r2 = new java.lang.String     // Catch: java.lang.Throwable -> L8e java.io.UnsupportedEncodingException -> L90
            r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> L8e java.io.UnsupportedEncodingException -> L90
            goto L86
        L7b:
            java.lang.String r2 = new java.lang.String     // Catch: java.lang.Throwable -> L8e java.io.UnsupportedEncodingException -> L90
            r2.<init>(r5, r0)     // Catch: java.lang.Throwable -> L8e java.io.UnsupportedEncodingException -> L90
            goto L86
        L81:
            java.lang.String r2 = new java.lang.String     // Catch: java.lang.Throwable -> L8e java.io.UnsupportedEncodingException -> L90
            r2.<init>(r5, r0)     // Catch: java.lang.Throwable -> L8e java.io.UnsupportedEncodingException -> L90
        L86:
            r7.close()
            java.lang.Object r7 = r6.mo3132b(r2)
            return r7
        L8e:
            r0 = move-exception
            goto L9c
        L90:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L8e
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L8e
            java.lang.String r1 = "charset is not supported."
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L8e
            throw r0     // Catch: java.lang.Throwable -> L8e
        L9c:
            r7.close()
            throw r0
        La0:
            java.io.IOException r7 = new java.io.IOException
            r7.<init>(r0)
            throw r7
        La6:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> La8
        La8:
            r0 = move-exception
            if (r3 == 0) goto Lae
            tencent.p332jt.AbstractC2797k0.m7633b(r7, r3)
        Lae:
            throw r0
        Laf:
            java.io.IOException r7 = new java.io.IOException
            java.lang.String r0 = "Cannot buffer entire body for content length: "
            java.lang.String r0 = tencent.p583s1.outline.m3665A(r0, r1)
            r7.<init>(r0)
            throw r7
        Lbb:
            java.io.IOException r7 = new java.io.IOException
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p647u3.StringResponseConverter.mo2205a(java.lang.Object):java.lang.Object");
    }

    /* renamed from: b */
    public Object mo3132b(String str) {
        throw null;
    }

    /* renamed from: c */
    public String mo3131c() {
        return "UTF-8";
    }

    /* renamed from: d */
    public byte[] m3130d(byte[] bArr) {
        byte[] bArr2;
        IOException e;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
            byte[] bArr3 = new byte[1024];
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    try {
                        int read = gZIPInputStream.read(bArr3, 0, 100);
                        if (read <= 0) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr3, 0, read);
                    } catch (Throwable th2) {
                        th = th2;
                        th.printStackTrace();
                        if (byteArrayOutputStream == null) {
                            return null;
                        }
                        try {
                            byteArrayOutputStream.close();
                            return null;
                        } catch (IOException e2) {
                            e = e2;
                            bArr2 = null;
                            e.printStackTrace();
                            return bArr2;
                        }
                    }
                }
                bArr2 = byteArrayOutputStream.toByteArray();
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e3) {
                    e = e3;
                    e.printStackTrace();
                    return bArr2;
                }
                return bArr2;
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream = null;
            }
        } catch (Exception e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public StringResponseConverter(Retrofit b0Var) {
        this.f21038a = b0Var;
    }
}
