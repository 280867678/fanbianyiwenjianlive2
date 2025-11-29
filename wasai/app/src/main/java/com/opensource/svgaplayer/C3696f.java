package com.opensource.svgaplayer;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.tencent.imsdk.TIMImageElem;
import p044b.Unit;
import p044b.p047c.p049b.Intrinsics;

/* compiled from: SVGAImageView.kt */
/* renamed from: com.opensource.svgaplayer.f */
/* loaded from: classes.dex */
public final class C3696f extends Drawable {

    /* renamed from: a */
    private boolean f17198a;

    /* renamed from: b */
    private int f17199b;

    /* renamed from: c */
    private ImageView.ScaleType f17200c;

    /* renamed from: d */
    private final SVGACanvasDrawer f17201d;

    /* renamed from: e */
    private final SVGAVideoEntity f17202e;

    /* renamed from: f */
    private final SVGADynamicEntity f17203f;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public C3696f(SVGAVideoEntity nVar, SVGADynamicEntity gVar) {
        Intrinsics.m21617b(nVar, "videoItem");
        Intrinsics.m21617b(gVar, "dynamicItem");
        this.f17202e = nVar;
        this.f17203f = gVar;
        this.f17198a = true;
        this.f17200c = ImageView.ScaleType.MATRIX;
        this.f17201d = new SVGACanvasDrawer(this.f17202e, this.f17203f);
    }

    /* renamed from: b */
    public final SVGAVideoEntity m6874b() {
        return this.f17202e;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3696f(SVGAVideoEntity nVar) {
        this(nVar, new SVGADynamicEntity());
        Intrinsics.m21617b(nVar, "videoItem");
    }

    /* renamed from: a */
    public final void m6875a(boolean z) {
        if (this.f17198a != z) {
            this.f17198a = z;
            invalidateSelf();
        }
    }

    /* renamed from: a */
    public final int m6878a() {
        return this.f17199b;
    }

    /* renamed from: a */
    public final void m6877a(int i) {
        if (this.f17199b != i) {
            this.f17199b = i;
            invalidateSelf();
        }
    }

    /* renamed from: a */
    public final void m6876a(ImageView.ScaleType scaleType) {
        Intrinsics.m21617b(scaleType, "<set-?>");
        this.f17200c = scaleType;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (!this.f17198a && canvas != null) {
            this.f17201d.m6885a(canvas);
            this.f17201d.mo6887a(this.f17199b, this.f17200c);
            Unit cVar = Unit.f4363a;
        }
    }
}
