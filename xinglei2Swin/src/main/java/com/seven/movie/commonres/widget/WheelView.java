package com.seven.movie.commonres.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.FrameLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.R$color;
import java.util.ArrayList;
import java.util.List;

public class WheelView extends ScrollView {
    public static final int OFF_SET_DEFAULT = 1;
    private static final int SCROLL_DIRECTION_DOWN = 1;
    private static final int SCROLL_DIRECTION_UP = 0;
    public static final String TAG = WheelView.class.getSimpleName();
    private Context context;
    int displayItemCount;
    int initialY;
    int itemHeight = 0;
    List items;
    int newCheck = 50;
    int offset = 1;
    private OnWheelViewListener onWheelViewListener;
    Paint paint;
    private int scrollDirection = -1;
    Runnable scrollerTask;
    int[] selectedAreaBorder;
    int selectedIndex = 1;
    int viewWidth;
    private LinearLayout views;
    public int width;

    public interface OnWheelViewListener<T> {
        void onSelected(int i, T t);

        String setText(T t);
    }

    public void setWidth(int i) {
        this.width = i;
        this.viewWidth = i;
    }

    public WheelView(Context context) {
        super(context);
        init(context);
    }

    public WheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public WheelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    private List getItems() {
        return this.items;
    }

    public void setItems(List list) {
        if (this.items == null) {
            this.items = new ArrayList();
        }
        this.items.clear();
        this.items.addAll(list);
        for (int i = 0; i < this.offset; i++) {
            this.items.add(null, null);
            this.items.add(null);
        }
        initData();
    }

    public int getOffset() {
        return this.offset;
    }

    public void setOffset(int i) {
        this.offset = i;
    }

    private void init(Context context) {
        this.context = context;
        String str = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("parent: ");
        stringBuilder.append(getParent());
        Log.d(str, stringBuilder.toString());
        setVerticalScrollBarEnabled(false);
        this.views = new LinearLayout(context);
        this.views.setOrientation(1);
        addView(this.views);
        this.scrollerTask = new Runnable() {
            public void run() {
                int scrollY = WheelView.this.getScrollY();
                ScrollView scrollView = WheelView.this;
                int i = scrollView.initialY;
                if (i - scrollY == 0) {
                    scrollY = scrollView.itemHeight;
                    final int i2 = i % scrollY;
                    i /= scrollY;
                    if (i2 == 0) {
                        scrollView.selectedIndex = i + scrollView.offset;
                        scrollView.onSeletedCallBack();
                        return;
                    } else if (i2 > scrollY / 2) {
                        scrollView.post(new Runnable() {
                            public void run() {
                                ScrollView scrollView = WheelView.this;
                                scrollView.smoothScrollTo(0, (scrollView.initialY - i2) + scrollView.itemHeight);
                                WheelView wheelView = WheelView.this;
                                wheelView.selectedIndex = (i + wheelView.offset) + 1;
                                wheelView.onSeletedCallBack();
                            }
                        });
                        return;
                    } else {
                        scrollView.post(new Runnable() {
                            public void run() {
                                ScrollView scrollView = WheelView.this;
                                scrollView.smoothScrollTo(0, scrollView.initialY - i2);
                                WheelView wheelView = WheelView.this;
                                wheelView.selectedIndex = i + wheelView.offset;
                                wheelView.onSeletedCallBack();
                            }
                        });
                        return;
                    }
                }
                scrollView.initialY = scrollView.getScrollY();
                ScrollView scrollView2 = WheelView.this;
                scrollView2.postDelayed(scrollView2.scrollerTask, (long) scrollView2.newCheck);
            }
        };
    }

    public void startScrollerTask() {
        this.initialY = getScrollY();
        postDelayed(this.scrollerTask, (long) this.newCheck);
    }

    private void initData() {
        this.views.removeAllViews();
        this.displayItemCount = (this.offset * 2) + 1;
        for (Object createView : this.items) {
            this.views.addView(createView(createView));
        }
        refreshItemView(0);
    }

    private TextView createView(Object obj) {
        View textView = new TextView(this.context);
        textView.setLayoutParams(new LayoutParams(this.width, -2));
        textView.setSingleLine(true);
        textView.setTextSize(2, 14.0f);
        textView.setText(this.onWheelViewListener.setText(obj));
        textView.setGravity(17);
        obj = dip2px(9.0f);
        textView.setPadding(obj, obj, obj, obj);
        if (this.itemHeight == null) {
            this.itemHeight = getViewMeasuredHeight(textView);
            obj = TAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("itemHeight: ");
            stringBuilder.append(this.itemHeight);
            Log.d(obj, stringBuilder.toString());
            this.views.setLayoutParams(new LayoutParams(-1, this.itemHeight * this.displayItemCount));
            setLayoutParams(new LinearLayout.LayoutParams(((LinearLayout.LayoutParams) getLayoutParams()).width, this.itemHeight * this.displayItemCount));
        }
        return textView;
    }

    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        refreshItemView(i2);
        if (i2 > i4) {
            this.scrollDirection = 1;
        } else {
            this.scrollDirection = 0;
        }
    }

    private void refreshItemView(int i) {
        int i2 = this.itemHeight;
        int i3 = i / i2;
        int i4 = this.offset;
        i3 += i4;
        int i5 = i % i2;
        i /= i2;
        if (i5 == 0) {
            i3 = i + i4;
        } else if (i5 > i2 / 2) {
            i3 = (i + i4) + 1;
        }
        i = this.views.getChildCount();
        i2 = 0;
        while (i2 < i) {
            TextView textView = (TextView) this.views.getChildAt(i2);
            if (textView != null) {
                if (i3 == i2) {
                    textView.setTextColor(ContextCompat.getColor(this.context, R$color.text_title));
                    textView.setTextSize(16.0f);
                    textView.setTypeface(Typeface.DEFAULT_BOLD);
                } else {
                    textView.setTextColor(ContextCompat.getColor(this.context, R$color.text_cc));
                    textView.setTextSize(14.0f);
                    textView.setTypeface(Typeface.DEFAULT_BOLD);
                }
                i2++;
            } else {
                return;
            }
        }
    }

    private int[] obtainSelectedAreaBorder() {
        if (this.selectedAreaBorder == null) {
            this.selectedAreaBorder = new int[2];
            int[] iArr = this.selectedAreaBorder;
            int i = this.itemHeight;
            int i2 = this.offset;
            iArr[0] = i * i2;
            iArr[1] = i * (i2 + 1);
        }
        return this.selectedAreaBorder;
    }

    public void setBackground(Drawable drawable) {
        if (this.paint == null) {
            this.paint = new Paint();
        }
        super.setBackground(new Drawable() {
            public void draw(Canvas canvas) {
            }

            @SuppressLint({"WrongConstant"})
            public int getOpacity() {
                return 0;
            }

            public void setAlpha(int i) {
            }

            public void setColorFilter(ColorFilter colorFilter) {
            }
        });
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        String str = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("w: ");
        stringBuilder.append(i);
        stringBuilder.append(", h: ");
        stringBuilder.append(i2);
        stringBuilder.append(", oldw: ");
        stringBuilder.append(i3);
        stringBuilder.append(", oldh: ");
        stringBuilder.append(i4);
        Log.d(str, stringBuilder.toString());
        this.viewWidth = i;
        setBackground(0);
    }

    private void onSeletedCallBack() {
        OnWheelViewListener onWheelViewListener = this.onWheelViewListener;
        if (onWheelViewListener != null) {
            int i = this.selectedIndex;
            onWheelViewListener.onSelected(i, this.items.get(i));
        }
    }

    public void setSeletion(final int i) {
        this.selectedIndex = this.offset + i;
        post(new Runnable() {
            public void run() {
                ScrollView scrollView = WheelView.this;
                scrollView.smoothScrollTo(0, i * scrollView.itemHeight);
            }
        });
    }

    public Object getSeletedItem() {
        return this.items.get(this.selectedIndex);
    }

    public int getSeletedIndex() {
        return this.selectedIndex - this.offset;
    }

    public void fling(int i) {
        super.fling(i / 3);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            startScrollerTask();
        }
        return super.onTouchEvent(motionEvent);
    }

    public OnWheelViewListener getOnWheelViewListener() {
        return this.onWheelViewListener;
    }

    public void setOnWheelViewListener(OnWheelViewListener onWheelViewListener) {
        this.onWheelViewListener = onWheelViewListener;
    }

    private int dip2px(float f) {
        return (int) ((f * this.context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private int getViewMeasuredHeight(View view) {
        view.measure(MeasureSpec.makeMeasureSpec(0, 0), MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
        return view.getMeasuredHeight();
    }
}
