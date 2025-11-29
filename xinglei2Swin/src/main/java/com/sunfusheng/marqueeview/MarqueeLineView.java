package com.sunfusheng.marqueeview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint.FontMetrics;
import android.graphics.Paint.Style;
import android.graphics.Rect;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import androidx.appcompat.widget.TintTypedArray;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.List;

public class MarqueeLineView extends View implements Runnable {
    public static final int REPET_CONTINUOUS = 2;
    public static final int REPET_INTERVAL = 1;
    public static final int REPET_ONCETIME = 0;
    private static final String TAG = "MarqueeView";
    private String black_count;
    private String content;
    private int contentWidth;
    private boolean isClickStop;
    private boolean isResetLocation;
    private boolean isRoll;
    private StopScollListener linstener;
    private float oneBlack_width;
    private TextPaint paint;
    private Rect rect;
    private int repetCount;
    private int repetType;
    private boolean resetInit;
    private float speed;
    private float startLocationDistance;
    private String string;
    private int textColor;
    private int textDistance1;
    private float textHeight;
    private float textSize;
    private int textdistance;
    private Thread thread;
    private float xLocation;

    public interface StopScollListener {
        void stopScoll();
    }

    public void appendContent(String str) {
    }

    public void setScollEnd() {
    }

    public MarqueeLineView(Context context) {
        this(context, null);
    }

    public MarqueeLineView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MarqueeLineView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.speed = 1.0f;
        this.textColor = -16777216;
        this.textSize = 1094713344;
        this.textDistance1 = 10;
        i = "";
        this.black_count = i;
        this.repetType = 1;
        this.startLocationDistance = 1.0f;
        this.isClickStop = false;
        this.isResetLocation = true;
        this.xLocation = 0.0f;
        this.isRoll = false;
        this.repetCount = 0;
        this.resetInit = true;
        this.content = i;
        initattrs(attributeSet);
        initpaint();
        initClick();
    }

    private void initClick() {
        setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (MarqueeLineView.this.isClickStop == null) {
                    return;
                }
                if (MarqueeLineView.this.isRoll != null) {
                    MarqueeLineView.this.stopRoll();
                } else {
                    MarqueeLineView.this.continueRoll();
                }
            }
        });
    }

    @SuppressLint({"RestrictedApi"})
    private void initattrs(AttributeSet attributeSet) {
        attributeSet = TintTypedArray.obtainStyledAttributes(getContext(), attributeSet, R.styleable.MarqueeView);
        this.textColor = attributeSet.getColor(R.styleable.MarqueeView_marqueeview_text_color, this.textColor);
        this.isClickStop = attributeSet.getBoolean(R.styleable.MarqueeView_marqueeview_isclickalbe_stop, this.isClickStop);
        this.isResetLocation = attributeSet.getBoolean(R.styleable.MarqueeView_marqueeview_is_resetLocation, this.isResetLocation);
        this.speed = attributeSet.getFloat(R.styleable.MarqueeView_marqueeview_text_speed, this.speed);
        this.textSize = attributeSet.getFloat(R.styleable.MarqueeView_marqueeview_text_size, this.textSize);
        this.textDistance1 = attributeSet.getInteger(R.styleable.MarqueeView_marqueeview_text_distance, this.textDistance1);
        this.startLocationDistance = attributeSet.getFloat(R.styleable.MarqueeView_marqueeview_text_startlocationdistance, this.startLocationDistance);
        this.repetType = attributeSet.getInt(R.styleable.MarqueeView_marqueeview_repet_type, this.repetType);
        attributeSet.recycle();
    }

    private void initpaint() {
        this.rect = new Rect();
        this.paint = new TextPaint(1);
        this.paint.setStyle(Style.FILL);
        this.paint.setColor(this.textColor);
        this.paint.setTextSize((float) dp2px(this.textSize));
    }

    public int dp2px(float f) {
        return (int) ((f * getResources().getDisplayMetrics().density) + 0.5f);
    }

    protected void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.resetInit) {
            setTextDistance(this.textDistance1);
            f = this.startLocationDistance;
            if (f < 0.0f) {
                this.startLocationDistance = 0.0f;
            } else if (f > 1.0f) {
                this.startLocationDistance = 1.0f;
            }
            this.xLocation = ((float) getWidth()) * this.startLocationDistance;
            this.resetInit = false;
        }
        int i = this.repetType;
        StopScollListener stopScollListener;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    f = this.xLocation;
                    if (f < 0.0f) {
                        i = (int) ((-f) / ((float) this.contentWidth));
                        int i2 = this.repetCount;
                        if (i >= i2) {
                            this.repetCount = i2 + 1;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(this.string);
                            stringBuilder.append(this.content);
                            this.string = stringBuilder.toString();
                        }
                    }
                } else if (((float) this.contentWidth) < (-this.xLocation)) {
                    stopRoll();
                    stopScollListener = this.linstener;
                    if (stopScollListener != null) {
                        stopScollListener.stopScoll();
                    }
                }
            } else if (((float) this.contentWidth) <= (-this.xLocation)) {
                this.xLocation = (float) getWidth();
            }
        } else if (((float) this.contentWidth) < (-this.xLocation)) {
            stopRoll();
            stopScollListener = this.linstener;
            if (stopScollListener != null) {
                stopScollListener.stopScoll();
            }
        }
        String str = this.string;
        if (str != null) {
            canvas.drawText(str, this.xLocation, ((float) (getHeight() / 2)) + (this.textHeight / 2.0f), this.paint);
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            motionEvent.getX();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setRepetType(int i) {
        this.repetType = i;
        this.resetInit = true;
        setContent(this.content);
    }

    public void run() {
        while (this.isRoll && !TextUtils.isEmpty(this.content)) {
            try {
                Thread.sleep(10);
                this.xLocation -= this.speed;
                postInvalidate();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void continueRoll() {
        if (!this.isRoll) {
            Thread thread = this.thread;
            if (thread != null) {
                thread.interrupt();
                this.thread = null;
            }
            this.isRoll = true;
            this.thread = new Thread(this);
            this.thread.start();
        }
    }

    public void stopRoll() {
        this.isRoll = false;
        Thread thread = this.thread;
        if (thread != null) {
            thread.interrupt();
            this.thread = null;
        }
    }

    public void setClickStop(boolean z) {
        this.isClickStop = z;
    }

    private void setContinueble(int i) {
        this.repetType = i;
    }

    public void setTextDistance(int i) {
        this.oneBlack_width = getBlacktWidth();
        i = (int) (((float) dp2px((float) i)) / this.oneBlack_width);
        if (i == 0) {
            i = 1;
        }
        this.textdistance = (int) (this.oneBlack_width * ((float) i));
        this.black_count = "";
        for (int i2 = 0; i2 <= i; i2++) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.black_count);
            stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            this.black_count = stringBuilder.toString();
        }
        setContent(this.content);
    }

    public float getBlackCount() {
        float blacktWidth = getBlacktWidth();
        return ((float) ((int) (((float) dp2px((float) this.textDistance1)) / blacktWidth))) * blacktWidth;
    }

    private float getBlacktWidth() {
        return getContentWidth("en en") - getContentWidth("enen");
    }

    private float getContentWidth(String str) {
        if (str != null) {
            if (str != "") {
                if (this.rect == null) {
                    this.rect = new Rect();
                }
                this.paint.getTextBounds(str, 0, str.length(), this.rect);
                this.textHeight = getContentHeight();
                return (float) this.rect.width();
            }
        }
        return null;
    }

    private float getContentHeight() {
        FontMetrics fontMetrics = this.paint.getFontMetrics();
        return Math.abs(fontMetrics.bottom - fontMetrics.top) / 2.0f;
    }

    public void setTextColor(int i) {
        if (i != 0) {
            this.textColor = i;
            this.paint.setColor(getResources().getColor(i));
        }
    }

    public void setTextSize(float f) {
        if (f > 0.0f) {
            this.textSize = f;
            this.paint.setTextSize((float) dp2px(f));
            this.contentWidth = (int) (getContentWidth(this.content) + ((float) this.textdistance));
        }
    }

    public void setTextSpeed(float f) {
        this.speed = f;
    }

    public void setContent(List<String> list) {
        setTextDistance(this.textDistance1);
        String str = "";
        if (!(list == null || list.size() == 0)) {
            for (int i = 0; i < list.size(); i++) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append((String) list.get(i));
                stringBuilder.append(this.black_count);
                str = stringBuilder.toString();
            }
        }
        setContent(str);
    }

    public void setContent(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.isResetLocation) {
                this.xLocation = ((float) getWidth()) * this.startLocationDistance;
            }
            if (!str.endsWith(this.black_count)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(this.black_count);
                str = stringBuilder.toString();
            }
            this.content = str;
            int i = this.repetType;
            if (i == 2) {
                this.contentWidth = (int) (getContentWidth(this.content) + ((float) this.textdistance));
                str = null;
                this.repetCount = 0;
                i = (getWidth() / this.contentWidth) + 2;
                this.string = "";
                while (str <= i) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(this.string);
                    stringBuilder2.append(this.content);
                    this.string = stringBuilder2.toString();
                    str++;
                }
            } else {
                float f = this.xLocation;
                if (f < 0.0f && i == 0 && (-f) > ((float) this.contentWidth)) {
                    this.xLocation = ((float) getWidth()) * this.startLocationDistance;
                }
                this.contentWidth = (int) getContentWidth(this.content);
                this.string = str;
            }
        }
    }

    private void setResetLocation(boolean z) {
        this.isResetLocation = z;
    }

    public int getContentWidth() {
        return this.contentWidth;
    }

    public void setLinstener(StopScollListener stopScollListener) {
        this.linstener = stopScollListener;
    }
}
