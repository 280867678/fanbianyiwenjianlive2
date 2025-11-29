package p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h.IMGSticker;
import p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h.IMGStickerPortrait;

/* renamed from: e.t.a.h.f.i.b.h.c */
/* loaded from: classes2.dex */
public class IMGStickerHelper<StickerView extends View & IMGSticker> implements IMGStickerPortrait, IMGStickerPortrait.AbstractC5789a {

    /* renamed from: b */
    public RectF f19048b;

    /* renamed from: c */
    public StickerView f19049c;

    /* renamed from: d */
    public IMGStickerPortrait.AbstractC5789a f19050d;

    /* renamed from: e */
    public boolean f19051e = false;

    public IMGStickerHelper(StickerView stickerview) {
        this.f19049c = stickerview;
    }

    /* renamed from: a */
    public boolean m2862a() {
        return mo2857b(this.f19049c);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h.IMGStickerPortrait.AbstractC5789a
    /* renamed from: b */
    public <V extends View & IMGSticker> boolean mo2857b(V v) {
        IMGStickerPortrait.AbstractC5789a aVar = this.f19050d;
        return aVar != null && aVar.mo2857b(v);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h.IMGStickerPortrait
    public boolean dismiss() {
        if (!isShowing()) {
            return false;
        }
        this.f19051e = false;
        onDismiss(this.f19049c);
        return true;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h.IMGStickerPortrait
    public RectF getFrame() {
        if (this.f19048b == null) {
            this.f19048b = new RectF(0.0f, 0.0f, this.f19049c.getWidth(), this.f19049c.getHeight());
            float x = this.f19049c.getX() + this.f19049c.getPivotX();
            float y = this.f19049c.getY() + this.f19049c.getPivotY();
            Matrix matrix = new Matrix();
            matrix.setTranslate(this.f19049c.getX(), this.f19049c.getY());
            matrix.postScale(this.f19049c.getScaleX(), this.f19049c.getScaleY(), x, y);
            matrix.mapRect(this.f19048b);
        }
        return this.f19048b;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h.IMGStickerPortrait
    public boolean isShowing() {
        return this.f19051e;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h.IMGStickerPortrait.AbstractC5789a
    public <V extends View & IMGSticker> void onDismiss(V v) {
        this.f19048b = null;
        v.invalidate();
        IMGStickerPortrait.AbstractC5789a aVar = this.f19050d;
        if (aVar != null) {
            aVar.onDismiss(v);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h.IMGStickerPortrait
    public boolean show() {
        if (isShowing()) {
            return false;
        }
        this.f19051e = true;
        mo2858a((IMGStickerHelper<StickerView>) this.f19049c);
        return true;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h.IMGStickerPortrait
    /* renamed from: a */
    public void mo2859a(IMGStickerPortrait.AbstractC5789a aVar) {
        this.f19050d = null;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h.IMGStickerPortrait.AbstractC5789a
    /* renamed from: a */
    public <V extends View & IMGSticker> void mo2858a(V v) {
        v.invalidate();
        IMGStickerPortrait.AbstractC5789a aVar = this.f19050d;
        if (aVar != null) {
            aVar.mo2858a(v);
        }
    }
}
