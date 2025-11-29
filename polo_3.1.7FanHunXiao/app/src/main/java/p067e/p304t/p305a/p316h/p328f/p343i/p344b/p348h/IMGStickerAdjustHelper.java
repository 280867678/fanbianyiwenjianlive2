package p067e.p304t.p305a.p316h.p328f.p343i.p344b.p348h;

import android.graphics.Matrix;
import android.view.MotionEvent;
import android.view.View;
import com.slzhibo.library.p018ui.view.sticker.view.IMGStickerView;

/* renamed from: e.t.a.h.f.i.b.h.b */
/* loaded from: classes2.dex */
public class IMGStickerAdjustHelper implements View.OnTouchListener {

    /* renamed from: b */
    public View f19044b;

    /* renamed from: c */
    public IMGStickerView f19045c;

    /* renamed from: d */
    public double f19046d;

    /* renamed from: e */
    public Matrix f19047e = new Matrix();

    public IMGStickerAdjustHelper(IMGStickerView iMGStickerView, View view) {
        this.f19044b = view;
        this.f19045c = iMGStickerView;
        this.f19044b.setOnTouchListener(this);
    }

    /* renamed from: a */
    public static double m2864a(float f, float f2) {
        return Math.toDegrees(Math.atan2(f, f2));
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = (this.f19044b.getX() + x) - this.f19045c.getPivotX();
            float y2 = (this.f19044b.getY() + y) - this.f19045c.getPivotY();
            this.f19046d = m2863a(0.0f, 0.0f, x2, y2);
            m2864a(y2, x2);
            this.f19047e.setTranslate(x2 - x, y2 - y);
            return true;
        } else if (action != 2) {
            return false;
        } else {
            float[] fArr = {motionEvent.getX(), motionEvent.getY()};
            double a = m2863a(0.0f, 0.0f, (this.f19044b.getX() + fArr[0]) - this.f19045c.getPivotX(), (this.f19044b.getY() + fArr[1]) - this.f19045c.getPivotY());
            this.f19045c.mo2887a((float) (a / this.f19046d));
            this.f19046d = a;
            return true;
        }
    }

    /* renamed from: a */
    public static double m2863a(float f, float f2, float f3, float f4) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        return Math.sqrt((f5 * f5) + (f6 * f6));
    }
}
