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
import com.seven.movie.commonres.R$color;
import com.seven.movie.commonres.R$drawable;
import java.util.Arrays;
import java.util.List;

public class SideBar extends View {
    public static List<String> b = Arrays.asList(new String[]{"热", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "D", ExifInterface.LONGITUDE_EAST, "F", "G", "H", "J", "K", "L", "M", "N", "P", "R", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_DIRECTION_TRUE, ExifInterface.LONGITUDE_WEST, "X", "Y", "Z", "#"});
    public static int[] dialogColor = new int[]{R$drawable.dialog_color_blue, R$drawable.dialog_color_green, R$drawable.dialog_color_orange, R$drawable.dialog_color_purple, R$drawable.dialog_color_red};
    private int choose = -1;
    private TextView mTextDialog;
    private OnTouchingLetterChangedListener onTouchingLetterChangedListener;
    private Paint paint = new Paint();
    private float singleHeight;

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
        b = list;
        invalidate();
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int width = getWidth();
        float f = ((float) height) * 1.0f;
        this.singleHeight = f / ((float) b.size());
        this.singleHeight = (f - (this.singleHeight / 2.0f)) / ((float) b.size());
        for (height = 0; height < b.size(); height++) {
            this.paint.setColor(getContext().getResources().getColor(R$color.text_blue));
            this.paint.setTypeface(Typeface.DEFAULT_BOLD);
            this.paint.setAntiAlias(true);
            this.paint.setTextSize((float) ((int) TypedValue.applyDimension(2, 9.0f, getResources().getDisplayMetrics())));
            float measureText = ((float) (width / 2)) - (this.paint.measureText((String) b.get(height)) / 2.0f);
            float f2 = this.singleHeight;
            float f3 = (((float) height) * f2) + f2;
            if (height == this.choose) {
                RectF rectF = new RectF();
                rectF.left = 1.0f;
                rectF.right = (float) width;
                float f4 = this.singleHeight;
                rectF.top = f3 - (f4 / 2.0f);
                rectF.bottom = (f4 / 4.0f) + f3;
                this.paint.setColor(getContext().getResources().getColor(R$color.text_9f));
                canvas.drawRoundRect(rectF, 10.0f, 10.0f, this.paint);
                this.paint.setColor(getContext().getResources().getColor(R$color.public_white));
                this.paint.setFakeBoldText(true);
            }
            canvas.drawText((String) b.get(height), measureText, f3, this.paint);
            this.paint.reset();
        }
    }

    public void setChoose(int i) {
        this.choose = i;
        invalidate();
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        motionEvent = motionEvent.getY();
        int i = this.choose;
        OnTouchingLetterChangedListener onTouchingLetterChangedListener = this.onTouchingLetterChangedListener;
        motionEvent = (int) ((motionEvent / ((float) getHeight())) * ((float) b.size()));
        if (action != 1) {
            setBackgroundResource(R$drawable.sidebar_bg);
            if (i != motionEvent && motionEvent >= null && motionEvent < b.size()) {
                if (onTouchingLetterChangedListener != null) {
                    onTouchingLetterChangedListener.onTouchingLetterChanged((String) b.get(motionEvent));
                }
                TextView textView = this.mTextDialog;
                if (textView != null) {
                    textView.setText((CharSequence) b.get(motionEvent));
                    this.mTextDialog.setVisibility(0);
                    this.mTextDialog.setX((float) ((this.mTextDialog.getLeft() / 2) * 3));
                    if (motionEvent > 24) {
                        this.mTextDialog.setY(this.singleHeight * 24.0f);
                    } else {
                        this.mTextDialog.setY(this.singleHeight * ((float) motionEvent));
                    }
                    this.mTextDialog.setBackground(getContext().getResources().getDrawable(dialogColor[motionEvent / 6]));
                }
                this.choose = motionEvent;
                invalidate();
            }
        } else {
            setBackgroundDrawable(new ColorDrawable(0));
            invalidate();
            motionEvent = this.mTextDialog;
            if (motionEvent != null) {
                motionEvent.setVisibility(4);
            }
        }
        return true;
    }

    public void setOnTouchingLetterChangedListener(OnTouchingLetterChangedListener onTouchingLetterChangedListener) {
        this.onTouchingLetterChangedListener = onTouchingLetterChangedListener;
    }
}
