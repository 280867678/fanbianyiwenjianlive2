package tencent.p712w6;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.w6.a0 */
/* loaded from: classes.dex */
public final class RawResourceDataSource extends BaseDataSource {

    /* renamed from: e */
    public final Resources f23423e;

    /* renamed from: f */
    public final String f23424f;

    /* renamed from: g */
    public Uri f23425g;

    /* renamed from: h */
    public AssetFileDescriptor f23426h;

    /* renamed from: i */
    public InputStream f23427i;

    /* renamed from: j */
    public long f23428j;

    /* renamed from: k */
    public boolean f23429k;

    /* compiled from: RawResourceDataSource.java */
    /* renamed from: tencent.w6.a0$a */
    /* loaded from: classes.dex */
    public static class C6119a extends IOException {
        public C6119a(String str) {
            super(str);
        }

        public C6119a(Throwable th) {
            super(th);
        }
    }

    public RawResourceDataSource(Context context) {
        super(false);
        this.f23423e = context.getResources();
        this.f23424f = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i) {
        StringBuilder sb = new StringBuilder(26);
        sb.append("rawresource:///");
        sb.append(i);
        return Uri.parse(sb.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0034, code lost:
        if (r1.matches("\\d+") != false) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0152  */
    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo226a(tencent.p712w6.DataSpec r14) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p712w6.RawResourceDataSource.mo226a(tencent.w6.m):long");
    }

    @Override // tencent.p712w6.DataReader
    /* renamed from: c */
    public int mo225c(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f23428j;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new C6119a(e);
            }
        }
        InputStream inputStream = this.f23427i;
        int i3 = C6958m0.f26345a;
        int read = inputStream.read(bArr, i, i2);
        if (read != -1) {
            long j2 = this.f23428j;
            if (j2 != -1) {
                this.f23428j = j2 - read;
            }
            m1888u(read);
            return read;
        } else if (this.f23428j == -1) {
            return -1;
        } else {
            throw new C6119a(new EOFException());
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    public void close() {
        this.f23425g = null;
        try {
            try {
                InputStream inputStream = this.f23427i;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f23427i = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f23426h;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } finally {
                        this.f23426h = null;
                        if (this.f23429k) {
                            this.f23429k = false;
                            m1887v();
                        }
                    }
                } catch (IOException e) {
                    throw new C6119a(e);
                }
            } catch (IOException e2) {
                throw new C6119a(e2);
            }
        } catch (Throwable th) {
            this.f23427i = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f23426h;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f23426h = null;
                    if (this.f23429k) {
                        this.f23429k = false;
                        m1887v();
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new C6119a(e3);
                }
            } finally {
                this.f23426h = null;
                if (this.f23429k) {
                    this.f23429k = false;
                    m1887v();
                }
            }
        }
    }

    @Override // tencent.p712w6.AbstractC6127k
    /* renamed from: n */
    public Uri mo222n() {
        return this.f23425g;
    }
}
