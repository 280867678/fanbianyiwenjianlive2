package com.bumptech.glide.integration.webp;

/* renamed from: com.bumptech.glide.integration.webp.a */
/* loaded from: classes.dex */
public class C3450a {

    /* renamed from: a */
    public final int f13892a;

    /* renamed from: b */
    public final int f13893b;

    /* renamed from: c */
    public final int f13894c;

    /* renamed from: d */
    public final int f13895d;

    /* renamed from: e */
    public final int f13896e;

    /* renamed from: f */
    public final int f13897f;

    /* renamed from: g */
    public final boolean f13898g;

    /* renamed from: h */
    public final boolean f13899h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3450a(int i, WebpFrame webpFrame) {
        this.f13892a = i;
        this.f13893b = webpFrame.getXOffest();
        this.f13894c = webpFrame.getYOffest();
        this.f13895d = webpFrame.getWidth();
        this.f13896e = webpFrame.getHeight();
        this.f13897f = webpFrame.getDurationMs();
        this.f13898g = webpFrame.isBlendWithPreviousFrame();
        this.f13899h = webpFrame.shouldDisposeToBackgroundColor();
    }

    public String toString() {
        return "frameNumber=" + this.f13892a + ", xOffset=" + this.f13893b + ", yOffset=" + this.f13894c + ", width=" + this.f13895d + ", height=" + this.f13896e + ", duration=" + this.f13897f + ", blendPreviousFrame=" + this.f13898g + ", disposeBackgroundColor=" + this.f13899h;
    }
}
