package tencent.p558r7;

import java.util.Map;
import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.d4 */
/* loaded from: classes.dex */
public final class RunnableC4805d4 implements Runnable {

    /* renamed from: a */
    public final AbstractC4793c4 f18777a;

    /* renamed from: b */
    public final int f18778b;

    /* renamed from: c */
    public final Throwable f18779c;

    /* renamed from: d */
    public final byte[] f18780d;

    /* renamed from: e */
    public final String f18781e;

    /* renamed from: f */
    public final Map f18782f;

    public RunnableC4805d4(String str, AbstractC4793c4 c4Var, int i, Throwable th, byte[] bArr, Map map) {
        Objects.requireNonNull(c4Var, "null reference");
        this.f18777a = c4Var;
        this.f18778b = i;
        this.f18779c = th;
        this.f18780d = bArr;
        this.f18781e = str;
        this.f18782f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18777a.mo3903a(this.f18781e, this.f18778b, this.f18779c, this.f18780d, this.f18782f);
    }
}
