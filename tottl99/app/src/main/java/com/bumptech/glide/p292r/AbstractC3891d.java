package com.bumptech.glide.p292r;

/* renamed from: com.bumptech.glide.r.d */
/* loaded from: classes.dex */
public interface AbstractC3891d {

    /* renamed from: com.bumptech.glide.r.d$a */
    /* loaded from: classes.dex */
    public enum EnumC3892a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);
        
        private final boolean isComplete;

        EnumC3892a(boolean z) {
            this.isComplete = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean isComplete() {
            return this.isComplete;
        }
    }

    /* renamed from: a */
    void mo13654a(AbstractC3890c abstractC3890c);

    /* renamed from: b */
    boolean mo13655b();

    /* renamed from: c */
    AbstractC3891d mo13656c();

    /* renamed from: e */
    boolean mo13659e(AbstractC3890c abstractC3890c);

    /* renamed from: g */
    boolean mo13661g(AbstractC3890c abstractC3890c);

    /* renamed from: i */
    void mo13663i(AbstractC3890c abstractC3890c);

    /* renamed from: j */
    boolean mo13666j(AbstractC3890c abstractC3890c);
}
