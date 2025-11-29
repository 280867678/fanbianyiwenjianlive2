package p477jc.slidebar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.support.p014f.C0460a;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import co.tinode.tinodesdk.C1908R;
import com.tencent.rtmp.sharp.jni.QLog;

/* renamed from: jc.slidebar.SlideBar */
/* loaded from: classes.dex */
public class SlideBar extends View {
    private boolean isTouch;
    private OnTouchLetterChangeListenner onTouchLetterChangeListenner;
    private int padding;
    private Rect rectBound;
    private int textSize;
    private Paint paint = new Paint();
    private Paint paintCircle = new Paint();
    private int index = -1;
    private int defaultColor = -16777216;
    private int chooseColor = -65281;
    private int chooseTextBackgroundColor = -7829368;
    private String[] letters = {C0460a.f1905ek, "B", "C", QLog.TAG_REPORTLEVEL_DEVELOPER, "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", C0460a.f1900ef, C0460a.f1912er, "U", C0460a.f1906el, "W", "X", "Y", "Z", "#"};

    /* renamed from: jc.slidebar.SlideBar$OnTouchLetterChangeListenner */
    /* loaded from: classes.dex */
    public interface OnTouchLetterChangeListenner {
        void onTouchLetterChange(boolean z, String str);
    }

    public void setLetter(String str) {
        int i = 0;
        while (true) {
            String[] strArr = this.letters;
            if (i >= strArr.length) {
                break;
            } else if (strArr[i].equalsIgnoreCase(str)) {
                this.index = i;
                break;
            } else {
                i++;
            }
        }
        invalidate();
    }

    public SlideBar(Context context) {
        super(context);
        init(context, null);
    }

    public SlideBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public SlideBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.padding = (int) (getResources().getDisplayMetrics().density * 14.0f);
        this.rectBound = new Rect();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1908R.styleable.jccore_SlideBar);
        this.textSize = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_SlideBar_android_textSize, (int) TypedValue.applyDimension(2, 16.0f, getResources().getDisplayMetrics()));
        this.defaultColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_SlideBar_android_textColor, -16777216);
        this.chooseColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_SlideBar_jccore_slideBar_chooseTextColor, -65281);
        this.chooseTextBackgroundColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_SlideBar_jccore_slideBar_chooseTextBackgroundColor, -7829368);
        this.paintCircle.setColor(this.chooseTextBackgroundColor);
        obtainStyledAttributes.recycle();
    }

    public void setDefaultColor(int i) {
        this.defaultColor = i;
    }

    public void setChooseColor(int i) {
        this.chooseColor = i;
    }

    public void setTextSize(int i) {
        this.textSize = i;
    }

    public String[] getLetters() {
        return this.letters;
    }

    public void setLetters(String[] strArr) {
        if (strArr == null || strArr.length < 1) {
            this.index = -1;
            setVisibility(8);
            return;
        }
        setVisibility(0);
        this.index = 1;
        this.letters = strArr;
        invalidate();
    }

    public void setOnTouchLetterChangeListenner(OnTouchLetterChangeListenner onTouchLetterChangeListenner) {
        this.onTouchLetterChangeListenner = onTouchLetterChangeListenner;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.paint.setTextSize(this.textSize);
        this.paint.getTextBounds("#", 0, 1, this.rectBound);
        int width = this.rectBound.width() + this.padding;
        int height = this.rectBound.height() + this.padding;
        setMeasuredDimension(measureHandler(i, getPaddingLeft() + width + getPaddingRight()), measureHandler(i2, getPaddingTop() + (height * this.letters.length) + getPaddingBottom()));
    }

    private int measureHandler(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        return mode == 1073741824 ? size : mode == Integer.MIN_VALUE ? Math.min(i2, size) : i2;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight() - this.padding;
        int length = this.letters.length;
        int i = height / length;
        int i2 = 0;
        while (i2 < length) {
            this.paint.setTypeface(Typeface.DEFAULT);
            this.paint.setTextAlign(Paint.Align.CENTER);
            this.paint.setAntiAlias(true);
            this.paint.setTextSize(this.textSize);
            if (i2 == this.index) {
                this.paint.setColor(this.chooseColor);
            } else {
                this.paint.setColor(this.defaultColor);
            }
            float f = width / 2;
            int i3 = i2 + 1;
            float measureText = ((i * i3) - (this.paint.measureText(this.letters[i2]) / 2.0f)) + this.padding;
            if (i2 == this.index) {
                canvas.drawCircle(f, measureText - (width / 4), f, this.paintCircle);
            }
            canvas.drawText(this.letters[i2], f, measureText, this.paint);
            this.paint.reset();
            i2 = i3;
        }
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        OnTouchLetterChangeListenner onTouchLetterChangeListenner;
        int y = (int) ((motionEvent.getY() / getHeight()) * this.letters.length);
        int i = this.index;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.isTouch = true;
            if (y != i && y >= 0) {
                String[] strArr = this.letters;
                if (y < strArr.length) {
                    this.index = y;
                    OnTouchLetterChangeListenner onTouchLetterChangeListenner2 = this.onTouchLetterChangeListenner;
                    if (onTouchLetterChangeListenner2 != null) {
                        onTouchLetterChangeListenner2.onTouchLetterChange(this.isTouch, strArr[y]);
                    }
                    invalidate();
                }
            }
        } else if (action == 1) {
            this.isTouch = false;
            if (y >= 0) {
                String[] strArr2 = this.letters;
                if (y < strArr2.length && (onTouchLetterChangeListenner = this.onTouchLetterChangeListenner) != null) {
                    onTouchLetterChangeListenner.onTouchLetterChange(this.isTouch, strArr2[y]);
                }
            }
            invalidate();
        } else if (action == 2) {
            this.isTouch = true;
            if (y != i && y >= 0) {
                String[] strArr3 = this.letters;
                if (y < strArr3.length) {
                    this.index = y;
                    OnTouchLetterChangeListenner onTouchLetterChangeListenner3 = this.onTouchLetterChangeListenner;
                    if (onTouchLetterChangeListenner3 != null) {
                        onTouchLetterChangeListenner3.onTouchLetterChange(this.isTouch, strArr3[y]);
                    }
                    invalidate();
                }
            }
        }
        return true;
    }
}
