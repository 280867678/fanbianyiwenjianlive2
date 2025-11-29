package com.kwad.sdk.pngencrypt.chunk;

/* loaded from: classes6.dex */
public abstract class PngChunk {

    /* renamed from: a  reason: collision with root package name */
    public final String f3666a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f3667b;
    public final boolean c;
    public final boolean d;
    protected final com.kwad.sdk.pngencrypt.k e;
    protected d f;
    private boolean h = false;
    protected int g = -1;

    /* loaded from: classes6.dex */
    public enum ChunkOrderingConstraint {
        NONE,
        BEFORE_PLTE_AND_IDAT,
        AFTER_PLTE_BEFORE_IDAT,
        AFTER_PLTE_BEFORE_IDAT_PLTE_REQUIRED,
        BEFORE_IDAT,
        AFTER_IDAT,
        NA;

        public final boolean isOk(int i, boolean z) {
            if (this == NONE) {
                return true;
            }
            return this == BEFORE_IDAT ? i < 4 : this == BEFORE_PLTE_AND_IDAT ? i < 2 : this == AFTER_PLTE_BEFORE_IDAT ? z ? i < 4 : i < 4 && i > 2 : this == AFTER_IDAT && i > 4;
        }

        public final boolean mustGoAfterIDAT() {
            return this == AFTER_IDAT;
        }

        public final boolean mustGoAfterPLTE() {
            return this == AFTER_PLTE_BEFORE_IDAT || this == AFTER_PLTE_BEFORE_IDAT_PLTE_REQUIRED;
        }

        public final boolean mustGoBeforeIDAT() {
            return this == BEFORE_IDAT || this == BEFORE_PLTE_AND_IDAT || this == AFTER_PLTE_BEFORE_IDAT;
        }

        public final boolean mustGoBeforePLTE() {
            return this == BEFORE_PLTE_AND_IDAT;
        }
    }

    public PngChunk(String str, com.kwad.sdk.pngencrypt.k kVar) {
        this.f3666a = str;
        this.e = kVar;
        this.f3667b = b.b(str);
        this.c = b.c(str);
        this.d = b.d(str);
    }

    private int a() {
        d dVar = this.f;
        if (dVar != null) {
            return dVar.f3671a;
        }
        return -1;
    }

    private long b() {
        d dVar = this.f;
        if (dVar != null) {
            return dVar.b();
        }
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(int i) {
        this.g = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void a(d dVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(d dVar) {
        this.f = dVar;
    }

    public String toString() {
        return "chunk id= " + this.f3666a + " (len=" + a() + " offset=" + b() + ")";
    }
}
