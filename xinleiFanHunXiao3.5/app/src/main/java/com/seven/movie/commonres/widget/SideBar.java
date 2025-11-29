package com.seven.movie.commonres.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.seven.movie.commonres.C4053R;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes10.dex */
public class SideBar extends View {

    /* renamed from: b */
    public static List<String> f1887b = Arrays.asList("热", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "D", ExifInterface.LONGITUDE_EAST, "F", "G", "H", "J", "K", "L", "M", "N", "P", "R", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_DIRECTION_TRUE, ExifInterface.LONGITUDE_WEST, "X", "Y", "Z", "#");
    public static int[] dialogColor = {C4053R.C4057drawable.dialog_color_blue, C4053R.C4057drawable.dialog_color_green, C4053R.C4057drawable.dialog_color_orange, C4053R.C4057drawable.dialog_color_purple, C4053R.C4057drawable.dialog_color_red};
    private TextView mTextDialog;
    private OnTouchingLetterChangedListener onTouchingLetterChangedListener;
    private float singleHeight;
    private int choose = -1;
    private Paint paint = new Paint();

    /* loaded from: classes10.dex */
    public interface OnTouchingLetterChangedListener {
        void onTouchingLetterChanged(String str);
    }

    public void setTextView(TextView textView) {
        this.mTextDialog = textView;
    }

    public SideBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public SideBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SideBar(Context context) {
        super(context);
    }

    public void setDataList(List<String> list) {
        f1887b = list;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int width = getWidth();
        float f = height * 1.0f;
        this.singleHeight = f / f1887b.size();
        this.singleHeight = (f - (this.singleHeight / 2.0f)) / f1887b.size();
        for (int i = 0; i < f1887b.size(); i++) {
            this.paint.setColor(getContext().getResources().getColor(C4053R.C4056color.text_blue));
            this.paint.setTypeface(Typeface.DEFAULT_BOLD);
            this.paint.setAntiAlias(true);
            this.paint.setTextSize((int) TypedValue.applyDimension(2, 9.0f, getResources().getDisplayMetrics()));
            float measureText = (width / 2) - (this.paint.measureText(f1887b.get(i)) / 2.0f);
            float f2 = this.singleHeight;
            float f3 = (i * f2) + f2;
            if (i == this.choose) {
                RectF rectF = new RectF();
                rectF.left = 1.0f;
                rectF.right = width;
                float f4 = this.singleHeight;
                rectF.top = f3 - (f4 / 2.0f);
                rectF.bottom = (f4 / 4.0f) + f3;
                this.paint.setColor(getContext().getResources().getColor(C4053R.C4056color.text_9f));
                canvas.drawRoundRect(rectF, 10.0f, 10.0f, this.paint);
                this.paint.setColor(getContext().getResources().getColor(C4053R.C4056color.public_white));
                this.paint.setFakeBoldText(true);
            }
            canvas.drawText(f1887b.get(i), measureText, f3, this.paint);
            this.paint.reset();
        }
    }

    public void setChoose(int i) {
        this.choose = i;
        invalidate();
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        float y = motionEvent.getY();
        int i = this.choose;
        OnTouchingLetterChangedListener onTouchingLetterChangedListener = this.onTouchingLetterChangedListener;
        int height = (int) ((y / getHeight()) * f1887b.size());
        if (action != 1) {
            setBackgroundResource(C4053R.C4057drawable.sidebar_bg);
            if (i != height && height >= 0 && height < f1887b.size()) {
                if (onTouchingLetterChangedListener != null) {
                    onTouchingLetterChangedListener.onTouchingLetterChanged(f1887b.get(height));
                }
                TextView textView = this.mTextDialog;
                if (textView != null) {
                    textView.setText(f1887b.get(height));
                    this.mTextDialog.setVisibility(0);
                    this.mTextDialog.setX((this.mTextDialog.getLeft() / 2) * 3);
                    if (height > 24) {
                        this.mTextDialog.setY(this.singleHeight * 24.0f);
                    } else {
                        this.mTextDialog.setY(this.singleHeight * height);
                    }
                    this.mTextDialog.setBackground(getContext().getResources().getDrawable(dialogColor[height / 6]));
                }
                this.choose = height;
                invalidate();
            }
        } else {
            setBackgroundDrawable(new ColorDrawable(0));
            invalidate();
            TextView textView2 = this.mTextDialog;
            if (textView2 != null) {
                textView2.setVisibility(4);
            }
        }
        return true;
    }

    public void setOnTouchingLetterChangedListener(OnTouchingLetterChangedListener onTouchingLetterChangedListener) {
        this.onTouchingLetterChangedListener = onTouchingLetterChangedListener;
    }
}
