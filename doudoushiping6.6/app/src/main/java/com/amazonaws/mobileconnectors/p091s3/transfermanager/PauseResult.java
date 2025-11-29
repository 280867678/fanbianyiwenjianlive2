package com.amazonaws.mobileconnectors.p091s3.transfermanager;

@Deprecated
/* renamed from: com.amazonaws.mobileconnectors.s3.transfermanager.PauseResult */
/* loaded from: classes2.dex */
public final class PauseResult<T> {

    /* renamed from: a */
    private final PauseStatus f7363a;

    /* renamed from: b */
    private final T f7364b;

    public PauseResult(PauseStatus pauseStatus, T t) {
        if (pauseStatus != null) {
            this.f7363a = pauseStatus;
            this.f7364b = t;
            return;
        }
        throw new IllegalArgumentException();
    }

    public PauseResult(PauseStatus pauseStatus) {
        this(pauseStatus, null);
    }

    /* renamed from: a */
    public PauseStatus m64983a() {
        return this.f7363a;
    }

    /* renamed from: b */
    public T m64982b() {
        return this.f7364b;
    }
}
