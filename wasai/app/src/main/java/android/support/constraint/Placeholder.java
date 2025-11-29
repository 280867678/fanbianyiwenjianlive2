package android.support.constraint;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.support.constraint.ConstraintLayout;
import android.view.View;
import com.tencent.imsdk.TIMImageElem;

/* renamed from: android.support.constraint.f */
/* loaded from: classes.dex */
public class Placeholder extends View {

    /* renamed from: a */
    private int f636a;

    /* renamed from: b */
    private View f637b;

    /* renamed from: c */
    private int f638c;

    public void setEmptyVisibility(int i) {
        this.f638c = i;
    }

    public int getEmptyVisibility() {
        return this.f638c;
    }

    public View getContent() {
        return this.f637b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int height = rect.height();
            int width = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((width / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((height / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    /* renamed from: a */
    public void m25822a(ConstraintLayout constraintLayout) {
        if (this.f636a == -1 && !isInEditMode()) {
            setVisibility(this.f638c);
        }
        this.f637b = constraintLayout.findViewById(this.f636a);
        View view = this.f637b;
        if (view != null) {
            ((ConstraintLayout.C0042a) view.getLayoutParams()).f206aa = true;
            this.f637b.setVisibility(0);
            setVisibility(0);
        }
    }

    public void setContentId(int i) {
        View findViewById;
        if (this.f636a != i) {
            View view = this.f637b;
            if (view != null) {
                view.setVisibility(0);
                ((ConstraintLayout.C0042a) this.f637b.getLayoutParams()).f206aa = false;
                this.f637b = null;
            }
            this.f636a = i;
            if (i != -1 && (findViewById = ((View) getParent()).findViewById(i)) != null) {
                findViewById.setVisibility(8);
            }
        }
    }

    /* renamed from: b */
    public void m25821b(ConstraintLayout constraintLayout) {
        if (this.f637b != null) {
            ConstraintLayout.C0042a aVar = (ConstraintLayout.C0042a) getLayoutParams();
            ConstraintLayout.C0042a aVar2 = (ConstraintLayout.C0042a) this.f637b.getLayoutParams();
            aVar2.f217al.m26026e(0);
            aVar.f217al.m26016j(aVar2.f217al.m26005p());
            aVar.f217al.m26014k(aVar2.f217al.m26001r());
            aVar2.f217al.m26026e(8);
        }
    }
}
