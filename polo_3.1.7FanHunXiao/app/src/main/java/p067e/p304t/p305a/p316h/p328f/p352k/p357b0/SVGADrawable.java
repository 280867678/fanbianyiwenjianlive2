package p067e.p304t.p305a.p316h.p328f.p352k.p357b0;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.media.SoundPool;
import android.widget.ImageView;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAVideoEntity;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p359h.SVGACanvasDrawer;
import p067e.p304t.p305a.p316h.p328f.p352k.p357b0.p360i.SVGAAudioEntity;
import p509g.p514i.p516b.Intrinsics;

/* renamed from: e.t.a.h.f.k.b0.d */
/* loaded from: classes2.dex */
public final class SVGADrawable extends Drawable {

    /* renamed from: a */
    public boolean f19070a;

    /* renamed from: b */
    public int f19071b;

    /* renamed from: c */
    public ImageView.ScaleType f19072c;

    /* renamed from: d */
    public final SVGACanvasDrawer f19073d;

    /* renamed from: e */
    public final SVGAVideoEntity f19074e;

    /* renamed from: f */
    public final SVGADynamicEntity f19075f;

    public SVGADrawable(SVGAVideoEntity sVGAVideoEntity, SVGADynamicEntity eVar) {
        Intrinsics.m373b(sVGAVideoEntity, "videoItem");
        Intrinsics.m373b(eVar, "dynamicItem");
        this.f19074e = sVGAVideoEntity;
        this.f19075f = eVar;
        this.f19070a = true;
        this.f19072c = ImageView.ScaleType.MATRIX;
        this.f19073d = new SVGACanvasDrawer(this.f19074e, this.f19075f);
    }

    /* renamed from: a */
    public final void m2826a(boolean z) {
        if (this.f19070a != z) {
            this.f19070a = z;
            invalidateSelf();
        }
    }

    /* renamed from: b */
    public final int m2825b() {
        return this.f19071b;
    }

    /* renamed from: c */
    public final SVGADynamicEntity m2824c() {
        return this.f19075f;
    }

    /* renamed from: d */
    public final SVGAVideoEntity m2823d() {
        return this.f19074e;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.m373b(canvas, "canvas");
        if (!this.f19070a) {
            this.f19073d.mo2793a(canvas, this.f19071b, this.f19072c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    /* renamed from: a */
    public final void m2828a(int i) {
        if (this.f19071b != i) {
            this.f19071b = i;
            invalidateSelf();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SVGADrawable(SVGAVideoEntity sVGAVideoEntity) {
        this(sVGAVideoEntity, new SVGADynamicEntity());
        Intrinsics.m373b(sVGAVideoEntity, "videoItem");
    }

    /* renamed from: a */
    public final void m2827a(ImageView.ScaleType scaleType) {
        Intrinsics.m373b(scaleType, "<set-?>");
        this.f19072c = scaleType;
    }

    /* renamed from: a */
    public final void m2829a() {
        for (SVGAAudioEntity aVar : this.f19074e.m13323c()) {
            Integer b = aVar.m2771b();
            if (b != null) {
                int intValue = b.intValue();
                SoundPool g = this.f19074e.m13315g();
                if (g != null) {
                    g.stop(intValue);
                }
            }
            aVar.m2772a(null);
        }
        this.f19074e.m13339a();
    }
}
