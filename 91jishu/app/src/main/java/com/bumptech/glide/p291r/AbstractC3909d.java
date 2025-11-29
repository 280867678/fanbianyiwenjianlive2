package com.bumptech.glide.p291r;

/* renamed from: com.bumptech.glide.r.d */
/* loaded from: classes.dex */
public interface AbstractC3909d {

    /* renamed from: com.bumptech.glide.r.d$a */
    /* loaded from: classes.dex */
    public enum EnumC3910a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);
        
        private final boolean isComplete;

        EnumC3910a(boolean z) {
            this.isComplete = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean isComplete() {
            return this.isComplete;
        }
    }

    /* renamed from: a */
    void mo13058a(AbstractC3908c abstractC3908c);

    /* renamed from: b */
    boolean mo13057b();

    /* renamed from: c */
    AbstractC3909d mo13056c();

    /* renamed from: e */
    boolean mo13054e(AbstractC3908c abstractC3908c);

    /* renamed from: g */
    boolean mo13052g(AbstractC3908c abstractC3908c);

    /* renamed from: i */
    void mo13050i(AbstractC3908c abstractC3908c);

    /* renamed from: j */
    boolean mo13049j(AbstractC3908c abstractC3908c);
}
