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
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.C4053R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class WheelView extends ScrollView {
    public static final int OFF_SET_DEFAULT = 1;
    private static final int SCROLL_DIRECTION_DOWN = 1;
    private static final int SCROLL_DIRECTION_UP = 0;
    public static final String TAG = WheelView.class.getSimpleName();
    private Context context;
    int displayItemCount;
    int initialY;
    List items;
    private OnWheelViewListener onWheelViewListener;
    Paint paint;
    Runnable scrollerTask;
    int[] selectedAreaBorder;
    int viewWidth;
    private LinearLayout views;
    public int width;
    int offset = 1;
    int selectedIndex = 1;
    int newCheck = 50;
    int itemHeight = 0;
    private int scrollDirection = -1;

    /* loaded from: classes10.dex */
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
            this.items.add(0, null);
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
        Log.d(str, "parent: " + getParent());
        setVerticalScrollBarEnabled(false);
        this.views = new LinearLayout(context);
        this.views.setOrientation(1);
        addView(this.views);
        this.scrollerTask = new Runnable() { // from class: com.seven.movie.commonres.widget.WheelView.1
            @Override // java.lang.Runnable
            public void run() {
                int scrollY = WheelView.this.getScrollY();
                WheelView wheelView = WheelView.this;
                int i = wheelView.initialY;
                if (i - scrollY == 0) {
                    int i2 = wheelView.itemHeight;
                    final int i3 = i % i2;
                    final int i4 = i / i2;
                    if (i3 == 0) {
                        wheelView.selectedIndex = i4 + wheelView.offset;
                        wheelView.onSeletedCallBack();
                    } else if (i3 > i2 / 2) {
                        wheelView.post(new Runnable() { // from class: com.seven.movie.commonres.widget.WheelView.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                WheelView wheelView2 = WheelView.this;
                                wheelView2.smoothScrollTo(0, (wheelView2.initialY - i3) + wheelView2.itemHeight);
                                WheelView wheelView3 = WheelView.this;
                                wheelView3.selectedIndex = i4 + wheelView3.offset + 1;
                                wheelView3.onSeletedCallBack();
                            }
                        });
                    } else {
                        wheelView.post(new Runnable() { // from class: com.seven.movie.commonres.widget.WheelView.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                WheelView wheelView2 = WheelView.this;
                                wheelView2.smoothScrollTo(0, wheelView2.initialY - i3);
                                WheelView wheelView3 = WheelView.this;
                                wheelView3.selectedIndex = i4 + wheelView3.offset;
                                wheelView3.onSeletedCallBack();
                            }
                        });
                    }
                } else {
                    wheelView.initialY = wheelView.getScrollY();
                    WheelView wheelView2 = WheelView.this;
                    wheelView2.postDelayed(wheelView2.scrollerTask, wheelView2.newCheck);
                }
            }
        };
    }

    public void startScrollerTask() {
        this.initialY = getScrollY();
        postDelayed(this.scrollerTask, this.newCheck);
    }

    private void initData() {
        this.views.removeAllViews();
        this.displayItemCount = (this.offset * 2) + 1;
        for (Object obj : this.items) {
            this.views.addView(createView(obj));
        }
        refreshItemView(0);
    }

    private TextView createView(Object obj) {
        TextView textView = new TextView(this.context);
        textView.setLayoutParams(new FrameLayout.LayoutParams(this.width, -2));
        textView.setSingleLine(true);
        textView.setTextSize(2, 14.0f);
        textView.setText(this.onWheelViewListener.setText(obj));
        textView.setGravity(17);
        int dip2px = dip2px(9.0f);
        textView.setPadding(dip2px, dip2px, dip2px, dip2px);
        if (this.itemHeight == 0) {
            this.itemHeight = getViewMeasuredHeight(textView);
            String str = TAG;
            Log.d(str, "itemHeight: " + this.itemHeight);
            this.views.setLayoutParams(new FrameLayout.LayoutParams(-1, this.itemHeight * this.displayItemCount));
            setLayoutParams(new LinearLayout.LayoutParams(((LinearLayout.LayoutParams) getLayoutParams()).width, this.itemHeight * this.displayItemCount));
        }
        return textView;
    }

    @Override // android.view.View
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
        int i3 = this.offset;
        int i4 = (i / i2) + i3;
        int i5 = i % i2;
        int i6 = i / i2;
        if (i5 == 0) {
            i4 = i6 + i3;
        } else if (i5 > i2 / 2) {
            i4 = i6 + i3 + 1;
        }
        int childCount = this.views.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            TextView textView = (TextView) this.views.getChildAt(i7);
            if (textView != null) {
                if (i4 == i7) {
                    textView.setTextColor(ContextCompat.getColor(this.context, C4053R.C4056color.text_title));
                    textView.setTextSize(16.0f);
                    textView.setTypeface(Typeface.DEFAULT_BOLD);
                } else {
                    textView.setTextColor(ContextCompat.getColor(this.context, C4053R.C4056color.text_cc));
                    textView.setTextSize(14.0f);
                    textView.setTypeface(Typeface.DEFAULT_BOLD);
                }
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

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (this.paint == null) {
            this.paint = new Paint();
        }
        super.setBackground(new Drawable() { // from class: com.seven.movie.commonres.widget.WheelView.2
            @Override // android.graphics.drawable.Drawable
            public void draw(Canvas canvas) {
            }

            @Override // android.graphics.drawable.Drawable
            @SuppressLint({"WrongConstant"})
            public int getOpacity() {
                return 0;
            }

            @Override // android.graphics.drawable.Drawable
            public void setAlpha(int i) {
            }

            @Override // android.graphics.drawable.Drawable
            public void setColorFilter(ColorFilter colorFilter) {
            }
        });
    }

    @Override // android.widget.ScrollView, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        String str = TAG;
        Log.d(str, "w: " + i + ", h: " + i2 + ", oldw: " + i3 + ", oldh: " + i4);
        this.viewWidth = i;
        setBackground(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSeletedCallBack() {
        OnWheelViewListener onWheelViewListener = this.onWheelViewListener;
        if (onWheelViewListener != null) {
            int i = this.selectedIndex;
            onWheelViewListener.onSelected(i, this.items.get(i));
        }
    }

    public void setSeletion(final int i) {
        this.selectedIndex = this.offset + i;
        post(new Runnable() { // from class: com.seven.movie.commonres.widget.WheelView.3
            @Override // java.lang.Runnable
            public void run() {
                WheelView wheelView = WheelView.this;
                wheelView.smoothScrollTo(0, i * wheelView.itemHeight);
            }
        });
    }

    public Object getSeletedItem() {
        return this.items.get(this.selectedIndex);
    }

    public int getSeletedIndex() {
        return this.selectedIndex - this.offset;
    }

    @Override // android.widget.ScrollView
    public void fling(int i) {
        super.fling(i / 3);
    }

    @Override // android.widget.ScrollView, android.view.View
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
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
        return view.getMeasuredHeight();
    }
}
