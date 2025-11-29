package com.fanchen.imovie.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.TextView;
import com.aiyouni.sdd67.R;

/* loaded from: classes.dex */
public class EditTextLineView extends TextView {

    /* renamed from: a */
    public final Paint f12895a = new MPaint(this, 5);

    /* loaded from: classes.dex */
    public static class MPaint extends Paint {
        public MPaint(EditTextLineView editTextLineView, int i) {
            super(i);
            setStyle(Paint.Style.FILL);
        }
    }

    public EditTextLineView(Context context) {
        super(context);
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true);
        this.f12895a.setColor(typedValue.data);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        this.f12895a.setStrokeWidth(2.0f);
        canvas.drawLine(0.0f, getMeasuredHeight() / 2, getMeasuredWidth(), getMeasuredHeight() / 2, this.f12895a);
        this.f12895a.setStrokeWidth(1.0f);
    }

    public EditTextLineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true);
        this.f12895a.setColor(typedValue.data);
    }

    public EditTextLineView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true);
        this.f12895a.setColor(typedValue.data);
    }
}
