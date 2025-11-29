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
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes.dex */
public class Placeholder extends View {

    /* renamed from: a */
    public int f2890a = -1;

    /* renamed from: b */
    public View f2891b = null;

    /* renamed from: c */
    public int f2892c = 4;

    public Placeholder(Context context) {
        super(context);
        m40451a((AttributeSet) null);
    }

    /* renamed from: a */
    public final void m40451a(AttributeSet attributeSet) {
        super.setVisibility(this.f2892c);
        this.f2890a = -1;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0220R.styleable.ConstraintLayout_placeholder);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0220R.styleable.ConstraintLayout_placeholder_content) {
                    this.f2890a = obtainStyledAttributes.getResourceId(index, this.f2890a);
                } else if (index == C0220R.styleable.ConstraintLayout_placeholder_placeholder_emptyVisibility) {
                    this.f2892c = obtainStyledAttributes.getInt(index, this.f2892c);
                }
            }
        }
    }

    /* renamed from: b */
    public void m40449b(ConstraintLayout constraintLayout) {
        if (this.f2890a == -1 && !isInEditMode()) {
            setVisibility(this.f2892c);
        }
        this.f2891b = constraintLayout.findViewById(this.f2890a);
        View view = this.f2891b;
        if (view != null) {
            ((ConstraintLayout.LayoutParams) view.getLayoutParams()).f2711ba = true;
            this.f2891b.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.f2891b;
    }

    public int getEmptyVisibility() {
        return this.f2892c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM);
            Paint paint = new Paint();
            paint.setARGB(255, TbsListener.ErrorCode.ROM_NOT_ENOUGH, TbsListener.ErrorCode.ROM_NOT_ENOUGH, TbsListener.ErrorCode.ROM_NOT_ENOUGH);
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

    public void setContentId(int i) {
        View findViewById;
        if (this.f2890a != i) {
            View view = this.f2891b;
            if (view != null) {
                view.setVisibility(0);
                ((ConstraintLayout.LayoutParams) this.f2891b.getLayoutParams()).f2711ba = false;
                this.f2891b = null;
            }
            this.f2890a = i;
            if (i != -1 && (findViewById = ((View) getParent()).findViewById(i)) != null) {
                findViewById.setVisibility(8);
            }
        }
    }

    public void setEmptyVisibility(int i) {
        this.f2892c = i;
    }

    public Placeholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m40451a(attributeSet);
    }

    /* renamed from: a */
    public void m40450a(ConstraintLayout constraintLayout) {
        if (this.f2891b != null) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f2891b.getLayoutParams();
            layoutParams2.f2735na.m40757p(0);
            if (layoutParams.f2735na.m40762n() != ConstraintWidget.DimensionBehaviour.FIXED) {
                layoutParams.f2735na.m40755q(layoutParams2.f2735na.m40821A());
            }
            if (layoutParams.f2735na.m40746x() != ConstraintWidget.DimensionBehaviour.FIXED) {
                layoutParams.f2735na.m40771i(layoutParams2.f2735na.m40768k());
            }
            layoutParams2.f2735na.m40757p(8);
        }
    }

    public Placeholder(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m40451a(attributeSet);
    }
}
