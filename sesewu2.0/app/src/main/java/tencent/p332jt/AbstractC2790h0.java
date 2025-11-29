package tencent.p332jt;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.annotation.Nullable;
import tencent.p363kt.C3002e;
import tencent.p704vt.BufferedSink;

/* compiled from: RequestBody.java */
/* renamed from: tencent.jt.h0 */
/* loaded from: classes.dex */
public abstract class AbstractC2790h0 {
    /* renamed from: c */
    public static AbstractC2790h0 m7646c(@Nullable MediaType yVar, String str) {
        Charset charset = StandardCharsets.UTF_8;
        if (yVar != null && (charset = yVar.m7570a(null)) == null) {
            charset = StandardCharsets.UTF_8;
            yVar = MediaType.m7568c(yVar + "; charset=utf-8");
        }
        return m7645d(yVar, str.getBytes(charset));
    }

    /* renamed from: d */
    public static AbstractC2790h0 m7645d(@Nullable MediaType yVar, byte[] bArr) {
        int length = bArr.length;
        C3002e.m7304d(bArr.length, 0, length);
        return new C2781f0(yVar, length, bArr, 0);
    }

    /* renamed from: a */
    public long mo7567a() {
        return -1L;
    }

    @Nullable
    /* renamed from: b */
    public abstract MediaType mo7566b();

    /* renamed from: e */
    public abstract void mo7565e(BufferedSink gVar);
}
