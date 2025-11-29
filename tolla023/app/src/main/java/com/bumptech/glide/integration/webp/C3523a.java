package com.bumptech.glide.integration.webp;

/* renamed from: com.bumptech.glide.integration.webp.a */
/* loaded from: classes.dex */
public class C3523a {

    /* renamed from: a */
    public final int f14065a;

    /* renamed from: b */
    public final int f14066b;

    /* renamed from: c */
    public final int f14067c;

    /* renamed from: d */
    public final int f14068d;

    /* renamed from: e */
    public final int f14069e;

    /* renamed from: f */
    public final int f14070f;

    /* renamed from: g */
    public final boolean f14071g;

    /* renamed from: h */
    public final boolean f14072h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3523a(int i, WebpFrame webpFrame) {
        this.f14065a = i;
        this.f14066b = webpFrame.getXOffest();
        this.f14067c = webpFrame.getYOffest();
        this.f14068d = webpFrame.getWidth();
        this.f14069e = webpFrame.getHeight();
        this.f14070f = webpFrame.getDurationMs();
        this.f14071g = webpFrame.isBlendWithPreviousFrame();
        this.f14072h = webpFrame.shouldDisposeToBackgroundColor();
    }

    public String toString() {
        return "frameNumber=" + this.f14065a + ", xOffset=" + this.f14066b + ", yOffset=" + this.f14067c + ", width=" + this.f14068d + ", height=" + this.f14069e + ", duration=" + this.f14070f + ", blendPreviousFrame=" + this.f14071g + ", disposeBackgroundColor=" + this.f14072h;
    }
}
