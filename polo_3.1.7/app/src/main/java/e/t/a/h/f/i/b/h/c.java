package e.t.a.h.f.i.b.h;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import e.t.a.h.f.i.b.h.a;
import e.t.a.h.f.i.b.h.e;

/* compiled from: IMGStickerHelper.java */
/* loaded from: classes2.dex */
public class c<StickerView extends View & a> implements e, e.a {

    /* renamed from: b  reason: collision with root package name */
    public RectF f13125b;

    /* renamed from: c  reason: collision with root package name */
    public StickerView f13126c;

    /* renamed from: d  reason: collision with root package name */
    public e.a f13127d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f13128e = false;

    public c(StickerView stickerview) {
        this.f13126c = stickerview;
    }

    public boolean a() {
        return b(this.f13126c);
    }

    @Override // e.t.a.h.f.i.b.h.e.a
    public <V extends View & a> boolean b(V v) {
        e.a aVar = this.f13127d;
        return aVar != null && aVar.b(v);
    }

    @Override // e.t.a.h.f.i.b.h.e
    public boolean dismiss() {
        if (!isShowing()) {
            return false;
        }
        this.f13128e = false;
        onDismiss(this.f13126c);
        return true;
    }

    @Override // e.t.a.h.f.i.b.h.e
    public RectF getFrame() {
        if (this.f13125b == null) {
            this.f13125b = new RectF(0.0f, 0.0f, this.f13126c.getWidth(), this.f13126c.getHeight());
            float x = this.f13126c.getX() + this.f13126c.getPivotX();
            float y = this.f13126c.getY() + this.f13126c.getPivotY();
            Matrix matrix = new Matrix();
            matrix.setTranslate(this.f13126c.getX(), this.f13126c.getY());
            matrix.postScale(this.f13126c.getScaleX(), this.f13126c.getScaleY(), x, y);
            matrix.mapRect(this.f13125b);
        }
        return this.f13125b;
    }

    @Override // e.t.a.h.f.i.b.h.e
    public boolean isShowing() {
        return this.f13128e;
    }

    @Override // e.t.a.h.f.i.b.h.e.a
    public <V extends View & a> void onDismiss(V v) {
        this.f13125b = null;
        v.invalidate();
        e.a aVar = this.f13127d;
        if (aVar != null) {
            aVar.onDismiss(v);
        }
    }

    @Override // e.t.a.h.f.i.b.h.e
    public boolean show() {
        if (isShowing()) {
            return false;
        }
        this.f13128e = true;
        a((c<StickerView>) this.f13126c);
        return true;
    }

    @Override // e.t.a.h.f.i.b.h.e
    public void a(e.a aVar) {
        this.f13127d = null;
    }

    @Override // e.t.a.h.f.i.b.h.e.a
    public <V extends View & a> void a(V v) {
        v.invalidate();
        e.a aVar = this.f13127d;
        if (aVar != null) {
            aVar.a(v);
        }
    }
}
