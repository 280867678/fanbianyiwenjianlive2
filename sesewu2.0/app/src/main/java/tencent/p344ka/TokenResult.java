package tencent.p344ka;

import com.google.auto.value.AutoValue;
import tencent.p344ka.AutoValue_TokenResult;

@AutoValue
/* renamed from: tencent.ka.f */
/* loaded from: classes.dex */
public abstract class TokenResult {

    /* compiled from: TokenResult.java */
    @AutoValue.Builder
    /* renamed from: tencent.ka.f$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2884a {
        /* renamed from: a */
        public abstract TokenResult mo7376a();

        /* renamed from: b */
        public abstract AbstractC2884a mo7375b(long j);
    }

    /* compiled from: TokenResult.java */
    /* renamed from: tencent.ka.f$b */
    /* loaded from: classes.dex */
    public enum EnumC2885b {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    /* renamed from: a */
    public static AbstractC2884a m7380a() {
        AutoValue_TokenResult.C2882b bVar = new AutoValue_TokenResult.C2882b();
        bVar.mo7375b(0L);
        return bVar;
    }

    /* renamed from: b */
    public abstract EnumC2885b mo7379b();

    /* renamed from: c */
    public abstract String mo7378c();

    /* renamed from: d */
    public abstract long mo7377d();
}
