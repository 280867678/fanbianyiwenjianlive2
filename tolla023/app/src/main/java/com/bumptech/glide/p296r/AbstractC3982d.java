package com.bumptech.glide.p296r;

/* renamed from: com.bumptech.glide.r.d */
/* loaded from: classes.dex */
public interface AbstractC3982d {

    /* renamed from: com.bumptech.glide.r.d$a */
    /* loaded from: classes.dex */
    public enum EnumC3983a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);
        
        private final boolean isComplete;

        EnumC3983a(boolean z) {
            this.isComplete = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean isComplete() {
            return this.isComplete;
        }
    }

    /* renamed from: a */
    void mo13969a(AbstractC3981c abstractC3981c);

    /* renamed from: b */
    boolean mo13968b();

    /* renamed from: c */
    AbstractC3982d mo13967c();

    /* renamed from: e */
    boolean mo13965e(AbstractC3981c abstractC3981c);

    /* renamed from: g */
    boolean mo13963g(AbstractC3981c abstractC3981c);

    /* renamed from: i */
    void mo13961i(AbstractC3981c abstractC3981c);

    /* renamed from: j */
    boolean mo13960j(AbstractC3981c abstractC3981c);
}
