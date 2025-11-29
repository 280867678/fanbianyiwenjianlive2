package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import tencent.p020a0.C0820f;
import tencent.p767y.ConstraintWidget;

/* loaded from: classes.dex */
public class Placeholder extends View {

    /* renamed from: a */
    public int f789a = -1;

    /* renamed from: b */
    public View f790b = null;

    /* renamed from: c */
    public int f791c = 4;

    public Placeholder(Context context) {
        super(context);
        m12363a(null);
    }

    /* renamed from: a */
    public final void m12363a(AttributeSet attributeSet) {
        super.setVisibility(this.f791c);
        this.f789a = -1;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0820f.f5257c);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.f789a = obtainStyledAttributes.getResourceId(index, this.f789a);
                } else if (index == 1) {
                    this.f791c = obtainStyledAttributes.getInt(index, this.f791c);
                }
            }
        }
    }

    /* renamed from: b */
    public void m12362b() {
        if (this.f790b != null) {
            ConstraintLayout.C0102a aVar = (ConstraintLayout.C0102a) getLayoutParams();
            ConstraintLayout.C0102a aVar2 = (ConstraintLayout.C0102a) this.f790b.getLayoutParams();
            aVar2.f752l0.f25686e0 = 0;
            ConstraintWidget.EnumC6848a o = aVar.f752l0.m1158o();
            ConstraintWidget.EnumC6848a aVar3 = ConstraintWidget.EnumC6848a.FIXED;
            if (o != aVar3) {
                aVar.f752l0.m1166I(aVar2.f752l0.m1153t());
            }
            if (aVar.f752l0.m1154s() != aVar3) {
                aVar.f752l0.m1171D(aVar2.f752l0.m1159n());
            }
            aVar2.f752l0.f25686e0 = 8;
        }
    }

    public View getContent() {
        return this.f790b;
    }

    public int getEmptyVisibility() {
        return this.f791c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(NeuQuant.maxnetpos, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int height = rect.height();
            int width = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((width / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((rect.height() / 2.0f) + (height / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i) {
        View findViewById;
        if (this.f789a != i) {
            View view = this.f790b;
            if (view != null) {
                view.setVisibility(0);
                ((ConstraintLayout.C0102a) this.f790b.getLayoutParams()).f730a0 = false;
                this.f790b = null;
            }
            this.f789a = i;
            if (i != -1 && (findViewById = ((View) getParent()).findViewById(i)) != null) {
                findViewById.setVisibility(8);
            }
        }
    }

    public void setEmptyVisibility(int i) {
        this.f791c = i;
    }

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m12363a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m12363a(attributeSet);
    }
}
