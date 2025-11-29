package com.seven.movie.commonres.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.WindowManager;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.LayoutParams;
import androidx.recyclerview.widget.RecyclerView.State;
import com.common.use.util.Utils;
import com.seven.movie.commonres.R$color;
import java.util.HashMap;
import java.util.Map;

public class FloatingItemDecoration extends ItemDecoration {
    private static final int[] ATTRS = new int[]{16843284};
    private static final String TAG = "FloatingItemDecoration";
    private int dividerHeight;
    private int dividerWidth;
    private Map<Integer, String> keys = new HashMap();
    private Paint mBackgroundPaint;
    private Context mContext;
    private Drawable mDivider;
    private onScrollListener mScrollListener;
    private float mTextBaselineOffset;
    private float mTextHeight;
    private Paint mTextPaint;
    private int mTitleHeight;
    private boolean showFloatingHeaderOnScrolling = true;

    public interface onScrollListener {
        void onScrollPos(String str);
    }

    public void setOnScrollListener(onScrollListener onscrolllistener) {
        this.mScrollListener = onscrolllistener;
    }

    public FloatingItemDecoration(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(ATTRS);
        this.mDivider = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        this.dividerHeight = this.mDivider.getIntrinsicHeight();
        this.dividerWidth = this.mDivider.getIntrinsicWidth();
        init(context);
    }

    public FloatingItemDecoration(Context context, @DrawableRes int i) {
        this.mDivider = ContextCompat.getDrawable(context, i);
        this.dividerHeight = this.mDivider.getIntrinsicHeight();
        this.dividerWidth = this.mDivider.getIntrinsicWidth();
        init(context);
    }

    public FloatingItemDecoration(Context context, @ColorInt int i, @Dimension float f, @Dimension float f2) {
        this.mDivider = new ColorDrawable(i);
        this.dividerWidth = (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
        this.dividerHeight = (int) TypedValue.applyDimension(1, f2, context.getResources().getDisplayMetrics());
        init(context);
    }

    private void init(Context context) {
        this.mContext = context;
        this.mTextPaint = new Paint();
        this.mTextPaint.setAntiAlias(true);
        this.mTextPaint.setTextSize(TypedValue.applyDimension(2, 12.0f, context.getResources().getDisplayMetrics()));
        this.mTextPaint.setColor(context.getResources().getColor(R$color.text_66));
        context = this.mTextPaint.getFontMetrics();
        float f = context.bottom;
        this.mTextHeight = f - context.top;
        this.mTextBaselineOffset = f;
        this.mBackgroundPaint = new Paint();
        this.mBackgroundPaint.setAntiAlias(true);
        this.mBackgroundPaint.setColor(Color.parseColor("#f7f8f8"));
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, State state) {
        super.onDraw(canvas, recyclerView, state);
        drawVertical(canvas, recyclerView);
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, State state) {
        super.onDrawOver(canvas, recyclerView, state);
        if (this.showFloatingHeaderOnScrolling != null) {
            state = ((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstVisibleItemPosition();
            if (state != -1) {
                String title = getTitle(state);
                if (!TextUtils.isEmpty(title)) {
                    this.mScrollListener.onScrollPos(title);
                    Object obj = null;
                    int i = state + 1;
                    if (!(getTitle(i) == null || title.equals(getTitle(i)))) {
                        state = recyclerView.findViewHolderForAdapterPosition(state).itemView;
                        if (state.getTop() + state.getMeasuredHeight() < this.mTitleHeight) {
                            canvas.save();
                            canvas.translate(0.0f, (float) ((state.getTop() + state.getMeasuredHeight()) - this.mTitleHeight));
                            obj = 1;
                        }
                    }
                    state = recyclerView.getPaddingLeft();
                    i = recyclerView.getWidth() - recyclerView.getPaddingRight();
                    recyclerView = recyclerView.getPaddingTop();
                    int i2 = this.mTitleHeight + recyclerView;
                    RectF rectF = new RectF();
                    rectF.left = (float) state;
                    rectF.right = (float) i;
                    rectF.top = (float) recyclerView;
                    recyclerView = (float) i2;
                    rectF.bottom = recyclerView;
                    canvas.drawRoundRect(rectF, 10.0f, 10.0f, this.mBackgroundPaint);
                    recyclerView = (recyclerView - ((((float) this.mTitleHeight) - this.mTextHeight) / 2.0f)) - this.mTextBaselineOffset;
                    canvas.drawText(title, ((float) (getScreenWidth() / 2)) - (TypedValue.applyDimension(1, 21.0f, this.mContext.getResources().getDisplayMetrics()) / 1073741824), recyclerView, this.mTextPaint);
                    if (obj != null) {
                        canvas.restore();
                    }
                }
            }
        }
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
        if (this.keys.containsKey(Integer.valueOf(recyclerView.getChildViewHolder(view).getAdapterPosition())) != null) {
            rect.set(0, this.mTitleHeight, 0, 0);
        } else {
            rect.set(0, this.dividerHeight, 0, 0);
        }
    }

    private String getTitle(int i) {
        while (i >= 0) {
            if (this.keys.containsKey(Integer.valueOf(i))) {
                return (String) this.keys.get(Integer.valueOf(i));
            }
            i--;
        }
        return 0;
    }

    private void drawVertical(Canvas canvas, RecyclerView recyclerView) {
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            View childAt = recyclerView.getChildAt(i);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int top;
            if (this.keys.containsKey(Integer.valueOf(layoutParams.getViewLayoutPosition()))) {
                top = childAt.getTop() - layoutParams.topMargin;
                int i2 = this.mTitleHeight;
                top -= i2;
                i2 += top;
                RectF rectF = new RectF();
                rectF.left = (float) paddingLeft;
                rectF.right = (float) width;
                rectF.top = (float) top;
                float f = (float) i2;
                rectF.bottom = f;
                canvas.drawRoundRect(rectF, 10.0f, 10.0f, this.mBackgroundPaint);
                f = (f - ((((float) this.mTitleHeight) - this.mTextHeight) / 2.0f)) - this.mTextBaselineOffset;
                canvas.drawText((String) this.keys.get(Integer.valueOf(layoutParams.getViewLayoutPosition())), ((float) (getScreenWidth() / 2)) - (TypedValue.applyDimension(1, 21.0f, this.mContext.getResources().getDisplayMetrics()) / 2.0f), f, this.mTextPaint);
            } else {
                top = childAt.getTop() - layoutParams.topMargin;
                int i3 = this.dividerHeight;
                top -= i3;
                this.mDivider.setBounds(paddingLeft, top, width, i3 + top);
                this.mDivider.draw(canvas);
            }
        }
    }

    public void setShowFloatingHeaderOnScrolling(boolean z) {
        this.showFloatingHeaderOnScrolling = z;
    }

    public void setKeys(Map<Integer, String> map) {
        this.keys.clear();
        this.keys.putAll(map);
    }

    public void setmTitleHeight(int i) {
        this.mTitleHeight = i;
    }

    public int getScreenWidth() {
        WindowManager windowManager = (WindowManager) Utils.getApp().getSystemService("window");
        Point point = new Point();
        if (VERSION.SDK_INT >= 17) {
            windowManager.getDefaultDisplay().getRealSize(point);
        } else {
            windowManager.getDefaultDisplay().getSize(point);
        }
        return point.x;
    }
}
