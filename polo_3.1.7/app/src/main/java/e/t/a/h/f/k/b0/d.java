package e.t.a.h.f.k.b0;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.media.SoundPool;
import android.widget.ImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;
import e.t.a.h.f.k.b0.h.b;
import e.t.a.h.f.k.b0.i.a;

/* compiled from: SVGADrawable.kt */
/* loaded from: classes2.dex */
public final class d extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public boolean f13147a;

    /* renamed from: b  reason: collision with root package name */
    public int f13148b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView.ScaleType f13149c;

    /* renamed from: d  reason: collision with root package name */
    public final b f13150d;

    /* renamed from: e  reason: collision with root package name */
    public final SVGAVideoEntity f13151e;

    /* renamed from: f  reason: collision with root package name */
    public final e f13152f;

    public d(SVGAVideoEntity sVGAVideoEntity, e eVar) {
        g.i.b.d.b(sVGAVideoEntity, "videoItem");
        g.i.b.d.b(eVar, "dynamicItem");
        this.f13151e = sVGAVideoEntity;
        this.f13152f = eVar;
        this.f13147a = true;
        this.f13149c = ImageView.ScaleType.MATRIX;
        this.f13150d = new b(this.f13151e, this.f13152f);
    }

    public final void a(boolean z) {
        if (this.f13147a != z) {
            this.f13147a = z;
            invalidateSelf();
        }
    }

    public final int b() {
        return this.f13148b;
    }

    public final e c() {
        return this.f13152f;
    }

    public final SVGAVideoEntity d() {
        return this.f13151e;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        g.i.b.d.b(canvas, "canvas");
        if (!this.f13147a) {
            this.f13150d.a(canvas, this.f13148b, this.f13149c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public final void a(int i2) {
        if (this.f13148b != i2) {
            this.f13148b = i2;
            invalidateSelf();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(SVGAVideoEntity sVGAVideoEntity) {
        this(sVGAVideoEntity, new e());
        g.i.b.d.b(sVGAVideoEntity, "videoItem");
    }

    public final void a(ImageView.ScaleType scaleType) {
        g.i.b.d.b(scaleType, "<set-?>");
        this.f13149c = scaleType;
    }

    public final void a() {
        for (a aVar : this.f13151e.c()) {
            Integer b2 = aVar.b();
            if (b2 != null) {
                int intValue = b2.intValue();
                SoundPool g2 = this.f13151e.g();
                if (g2 != null) {
                    g2.stop(intValue);
                }
            }
            aVar.a(null);
        }
        this.f13151e.a();
    }
}
