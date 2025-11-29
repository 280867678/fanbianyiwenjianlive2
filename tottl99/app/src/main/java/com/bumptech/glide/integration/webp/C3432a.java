package com.bumptech.glide.integration.webp;

/* renamed from: com.bumptech.glide.integration.webp.a */
/* loaded from: classes.dex */
public class C3432a {

    /* renamed from: a */
    public final int f13886a;

    /* renamed from: b */
    public final int f13887b;

    /* renamed from: c */
    public final int f13888c;

    /* renamed from: d */
    public final int f13889d;

    /* renamed from: e */
    public final int f13890e;

    /* renamed from: f */
    public final int f13891f;

    /* renamed from: g */
    public final boolean f13892g;

    /* renamed from: h */
    public final boolean f13893h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3432a(int i, WebpFrame webpFrame) {
        this.f13886a = i;
        this.f13887b = webpFrame.getXOffest();
        this.f13888c = webpFrame.getYOffest();
        this.f13889d = webpFrame.getWidth();
        this.f13890e = webpFrame.getHeight();
        this.f13891f = webpFrame.getDurationMs();
        this.f13892g = webpFrame.isBlendWithPreviousFrame();
        this.f13893h = webpFrame.shouldDisposeToBackgroundColor();
    }

    public String toString() {
        return "frameNumber=" + this.f13886a + ", xOffset=" + this.f13887b + ", yOffset=" + this.f13888c + ", width=" + this.f13889d + ", height=" + this.f13890e + ", duration=" + this.f13891f + ", blendPreviousFrame=" + this.f13892g + ", disposeBackgroundColor=" + this.f13893h;
    }
}
