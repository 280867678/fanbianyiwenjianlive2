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

/* loaded from: classes.dex */
public class Placeholder extends View {

    /* renamed from: a */
    private int f2493a = -1;

    /* renamed from: b */
    private View f2494b = null;

    /* renamed from: c */
    private int f2495c = 4;

    public Placeholder(Context context) {
        super(context);
        m36694a((AttributeSet) null);
    }

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m36694a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m36694a(attributeSet);
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        m36694a(attributeSet);
    }

    /* renamed from: a */
    private void m36694a(AttributeSet attributeSet) {
        super.setVisibility(this.f2495c);
        this.f2493a = -1;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0312R.styleable.ConstraintLayout_placeholder);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0312R.styleable.ConstraintLayout_placeholder_content) {
                    this.f2493a = obtainStyledAttributes.getResourceId(index, this.f2493a);
                } else if (index == C0312R.styleable.ConstraintLayout_placeholder_emptyVisibility) {
                    this.f2495c = obtainStyledAttributes.getInt(index, this.f2495c);
                }
            }
        }
    }

    public void setEmptyVisibility(int i) {
        this.f2495c = i;
    }

    public int getEmptyVisibility() {
        return this.f2495c;
    }

    public View getContent() {
        return this.f2494b;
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
    public void m36693a(ConstraintLayout constraintLayout) {
        if (this.f2493a == -1 && !isInEditMode()) {
            setVisibility(this.f2495c);
        }
        this.f2494b = constraintLayout.findViewById(this.f2493a);
        View view = this.f2494b;
        if (view != null) {
            ((ConstraintLayout.LayoutParams) view.getLayoutParams()).f2410as = true;
            this.f2494b.setVisibility(0);
            setVisibility(0);
        }
    }

    public void setContentId(int i) {
        View findViewById;
        if (this.f2493a != i) {
            View view = this.f2494b;
            if (view != null) {
                view.setVisibility(0);
                ((ConstraintLayout.LayoutParams) this.f2494b.getLayoutParams()).f2410as = false;
                this.f2494b = null;
            }
            this.f2493a = i;
            if (i != -1 && (findViewById = ((View) getParent()).findViewById(i)) != null) {
                findViewById.setVisibility(8);
            }
        }
    }

    /* renamed from: b */
    public void m36692b(ConstraintLayout constraintLayout) {
        if (this.f2494b != null) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f2494b.getLayoutParams();
            layoutParams2.f2390aD.m36913i(0);
            layoutParams.f2390aD.m36899r(layoutParams2.f2390aD.m36997M());
            layoutParams.f2390aD.m36898s(layoutParams2.f2390aD.m36993Q());
            layoutParams2.f2390aD.m36913i(8);
        }
    }
}
