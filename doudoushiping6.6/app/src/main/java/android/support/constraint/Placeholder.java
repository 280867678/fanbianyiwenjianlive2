package android.support.constraint;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes3.dex */
public class Placeholder extends View {

    /* renamed from: a */
    private int f422a = -1;

    /* renamed from: b */
    private View f423b = null;

    /* renamed from: c */
    private int f424c = 4;

    public Placeholder(Context context) {
        super(context);
        m72175a((AttributeSet) null);
    }

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m72175a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m72175a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        m72175a(attributeSet);
    }

    /* renamed from: a */
    private void m72175a(AttributeSet attributeSet) {
        super.setVisibility(this.f424c);
        this.f422a = -1;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0264R.styleable.ConstraintLayout_placeholder);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0264R.styleable.ConstraintLayout_placeholder_content) {
                    this.f422a = obtainStyledAttributes.getResourceId(index, this.f422a);
                } else if (index == C0264R.styleable.ConstraintLayout_placeholder_emptyVisibility) {
                    this.f424c = obtainStyledAttributes.getInt(index, this.f424c);
                }
            }
        }
    }

    public void setEmptyVisibility(int i) {
        this.f424c = i;
    }

    public int getEmptyVisibility() {
        return this.f424c;
    }

    public View getContent() {
        return this.f423b;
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
    public void m72176a(ConstraintLayout constraintLayout) {
        if (this.f422a == -1 && !isInEditMode()) {
            setVisibility(this.f424c);
        }
        this.f423b = constraintLayout.findViewById(this.f422a);
        View view = this.f423b;
        if (view != null) {
            ((ConstraintLayout.LayoutParams) view.getLayoutParams()).f339as = true;
            this.f423b.setVisibility(0);
            setVisibility(0);
        }
    }

    public void setContentId(int i) {
        View findViewById;
        if (this.f422a != i) {
            View view = this.f423b;
            if (view != null) {
                view.setVisibility(0);
                ((ConstraintLayout.LayoutParams) this.f423b.getLayoutParams()).f339as = false;
                this.f423b = null;
            }
            this.f422a = i;
            if (i != -1 && (findViewById = ((View) getParent()).findViewById(i)) != null) {
                findViewById.setVisibility(8);
            }
        }
    }

    /* renamed from: b */
    public void m72174b(ConstraintLayout constraintLayout) {
        if (this.f423b != null) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f423b.getLayoutParams();
            layoutParams2.f319aD.m71846i(0);
            layoutParams.f319aD.m71837p(layoutParams2.f319aD.m71927M());
            layoutParams.f319aD.m71835q(layoutParams2.f319aD.m71923Q());
            layoutParams2.f319aD.m71846i(8);
        }
    }
}
