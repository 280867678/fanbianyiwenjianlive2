package tencent.p338k4;

import com.google.auto.value.AutoValue;

@AutoValue
/* renamed from: tencent.k4.g */
/* loaded from: classes.dex */
public abstract class BackendResponse {

    /* compiled from: BackendResponse.java */
    /* renamed from: tencent.k4.g$a */
    /* loaded from: classes.dex */
    public enum EnumC2827a {
        OK,
        TRANSIENT_ERROR,
        FATAL_ERROR,
        INVALID_PAYLOAD
    }

    /* renamed from: a */
    public static BackendResponse m7503a() {
        return new AutoValue_BackendResponse(EnumC2827a.FATAL_ERROR, -1L);
    }

    /* renamed from: b */
    public abstract long mo7502b();

    /* renamed from: c */
    public abstract EnumC2827a mo7501c();
}
