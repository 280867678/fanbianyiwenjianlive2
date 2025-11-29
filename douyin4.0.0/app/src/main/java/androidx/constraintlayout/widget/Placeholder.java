package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: classes.dex */
public class Placeholder extends View {

    /* renamed from: a */
    private int f3654a = -1;

    /* renamed from: b */
    private View f3655b = null;

    /* renamed from: c */
    private int f3656c = 4;

    public Placeholder(Context context) {
        super(context);
        m40658a((AttributeSet) null);
    }

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m40658a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m40658a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        m40658a(attributeSet);
    }

    /* renamed from: a */
    private void m40658a(AttributeSet attributeSet) {
        super.setVisibility(this.f3656c);
        this.f3654a = -1;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0416R.styleable.ConstraintLayout_placeholder);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416R.styleable.ConstraintLayout_placeholder_content) {
                    this.f3654a = obtainStyledAttributes.getResourceId(index, this.f3654a);
                } else if (index == C0416R.styleable.ConstraintLayout_placeholder_placeholder_emptyVisibility) {
                    this.f3656c = obtainStyledAttributes.getInt(index, this.f3656c);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void setEmptyVisibility(int i) {
        this.f3656c = i;
    }

    public int getEmptyVisibility() {
        return this.f3656c;
    }

    public View getContent() {
        return this.f3655b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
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
    public void m40657a(ConstraintLayout constraintLayout) {
        if (this.f3654a == -1 && !isInEditMode()) {
            setVisibility(this.f3656c);
        }
        this.f3655b = constraintLayout.findViewById(this.f3654a);
        View view = this.f3655b;
        if (view != null) {
            ((ConstraintLayout.LayoutParams) view.getLayoutParams()).f3563at = true;
            this.f3655b.setVisibility(0);
            setVisibility(0);
        }
    }

    public void setContentId(int i) {
        View findViewById;
        if (this.f3654a != i) {
            View view = this.f3655b;
            if (view != null) {
                view.setVisibility(0);
                ((ConstraintLayout.LayoutParams) this.f3655b.getLayoutParams()).f3563at = false;
                this.f3655b = null;
            }
            this.f3654a = i;
            if (i != -1 && (findViewById = ((View) getParent()).findViewById(i)) != null) {
                findViewById.setVisibility(8);
            }
        }
    }

    /* renamed from: b */
    public void m40656b(ConstraintLayout constraintLayout) {
        if (this.f3655b != null) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f3655b.getLayoutParams();
            layoutParams2.f3542aF.m41051k(0);
            if (layoutParams.f3542aF.m41090aj() != ConstraintWidget.DimensionBehaviour.FIXED) {
                layoutParams.f3542aF.m41041p(layoutParams2.f3542aF.m41142I());
            }
            if (layoutParams.f3542aF.m41089ak() != ConstraintWidget.DimensionBehaviour.FIXED) {
                layoutParams.f3542aF.m41039q(layoutParams2.f3542aF.m41139L());
            }
            layoutParams2.f3542aF.m41051k(8);
        }
    }
}
