package com.p271e.p273b;

import io.agora.rtc.Constants;
import java.io.IOException;
import p462d.BufferedSink;
import p462d.ByteString;

/* renamed from: com.e.b.h */
/* loaded from: classes.dex */
public final class ProtoWriter {

    /* renamed from: a */
    private final BufferedSink f14865a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m9943a(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static long m9938b(long j) {
        return (j >> 63) ^ (j << 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static int m9936c(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static long m9935c(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static int m9934d(int i) {
        return (i >> 31) ^ (i << 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static int m9932e(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    /* renamed from: b */
    private static int m9939b(int i, FieldEncoding cVar) {
        return (i << 3) | cVar.f14825e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m9945a(int i) {
        return m9936c(m9939b(i, FieldEncoding.VARINT));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m9941a(String str) {
        int i;
        int length = str.length();
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            char charAt = str.charAt(i2);
            if (charAt < 128) {
                i3++;
            } else if (charAt < 2048) {
                i3 += 2;
            } else if (charAt < 55296 || charAt > 57343) {
                i3 += 3;
            } else if (charAt > 56319 || (i = i2 + 1) >= length || str.charAt(i) < 56320 || str.charAt(i) > 57343) {
                i3++;
            } else {
                i3 += 4;
                i2 = i;
            }
            i2++;
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m9940b(int i) {
        if (i >= 0) {
            return m9936c(i);
        }
        return 10;
    }

    public ProtoWriter(BufferedSink dVar) {
        this.f14865a = dVar;
    }

    /* renamed from: a */
    public void m9942a(ByteString fVar) throws IOException {
        this.f14865a.mo244b(fVar);
    }

    /* renamed from: b */
    public void m9937b(String str) throws IOException {
        this.f14865a.mo243b(str);
    }

    /* renamed from: a */
    public void m9944a(int i, FieldEncoding cVar) throws IOException {
        m9929g(m9939b(i, cVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m9930f(int i) throws IOException {
        if (i >= 0) {
            m9929g(i);
        } else {
            m9933d(i);
        }
    }

    /* renamed from: g */
    public void m9929g(int i) throws IOException {
        while ((i & (-128)) != 0) {
            this.f14865a.mo237k((i & Constants.ERR_WATERMARKR_INFO) | 128);
            i >>>= 7;
        }
        this.f14865a.mo237k(i);
    }

    /* renamed from: d */
    public void m9933d(long j) throws IOException {
        while (((-128) & j) != 0) {
            this.f14865a.mo237k((((int) j) & Constants.ERR_WATERMARKR_INFO) | 128);
            j >>>= 7;
        }
        this.f14865a.mo237k((int) j);
    }

    /* renamed from: h */
    public void m9928h(int i) throws IOException {
        this.f14865a.mo240h(i);
    }

    /* renamed from: e */
    public void m9931e(long j) throws IOException {
        this.f14865a.mo234p(j);
    }
}
