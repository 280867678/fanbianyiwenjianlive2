package e.t.a.h.f.i.b.h;

import android.graphics.Matrix;
import android.view.MotionEvent;
import android.view.View;
import com.slzhibo.library.ui.view.sticker.view.IMGStickerView;

/* compiled from: IMGStickerAdjustHelper.java */
/* loaded from: classes2.dex */
public class b implements View.OnTouchListener {

    /* renamed from: b  reason: collision with root package name */
    public View f13121b;

    /* renamed from: c  reason: collision with root package name */
    public IMGStickerView f13122c;

    /* renamed from: d  reason: collision with root package name */
    public double f13123d;

    /* renamed from: e  reason: collision with root package name */
    public Matrix f13124e = new Matrix();

    public b(IMGStickerView iMGStickerView, View view) {
        this.f13121b = view;
        this.f13122c = iMGStickerView;
        this.f13121b.setOnTouchListener(this);
    }

    public static double a(float f2, float f3) {
        return Math.toDegrees(Math.atan2(f2, f3));
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float x2 = (this.f13121b.getX() + x) - this.f13122c.getPivotX();
            float y2 = (this.f13121b.getY() + y) - this.f13122c.getPivotY();
            this.f13123d = a(0.0f, 0.0f, x2, y2);
            a(y2, x2);
            this.f13124e.setTranslate(x2 - x, y2 - y);
            return true;
        } else if (action != 2) {
            return false;
        } else {
            float[] fArr = {motionEvent.getX(), motionEvent.getY()};
            double a2 = a(0.0f, 0.0f, (this.f13121b.getX() + fArr[0]) - this.f13122c.getPivotX(), (this.f13121b.getY() + fArr[1]) - this.f13122c.getPivotY());
            this.f13122c.a((float) (a2 / this.f13123d));
            this.f13123d = a2;
            return true;
        }
    }

    public static double a(float f2, float f3, float f4, float f5) {
        float f6 = f2 - f4;
        float f7 = f3 - f5;
        return Math.sqrt((f6 * f6) + (f7 * f7));
    }
}
