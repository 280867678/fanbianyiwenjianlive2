package co.tinode.tinodesdk.basic;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.util.List;

/* loaded from: classes2.dex */
public class PopupList {
    public static final int DEFAULT_BACKGROUND_RADIUS_DP = 3;
    public static final int DEFAULT_DIVIDER_COLOR = -1;
    public static final float DEFAULT_DIVIDER_HEIGHT_DP = 20.0f;
    public static final float DEFAULT_DIVIDER_WIDTH_DP = 0.5f;
    public static final int DEFAULT_NORMAL_BACKGROUND_COLOR = -872415232;
    public static final int DEFAULT_NORMAL_TEXT_COLOR = -1;
    public static final int DEFAULT_PRESSED_BACKGROUND_COLOR = -411601033;
    public static final int DEFAULT_PRESSED_TEXT_COLOR = -1;
    public static final float DEFAULT_TEXT_PADDING_BOTTOM_DP = 12.0f;
    public static final float DEFAULT_TEXT_PADDING_LEFT_DP = 16.0f;
    public static final float DEFAULT_TEXT_PADDING_RIGHT_DP = 16.0f;
    public static final float DEFAULT_TEXT_PADDING_TOP_DP = 12.0f;
    public static final float DEFAULT_TEXT_SIZE_DP = 14.0f;
    private View mAdapterView;
    private View mAnchorView;
    private Context mContext;
    private int mContextPosition;
    private View mContextView;
    private GradientDrawable mCornerBackground;
    private StateListDrawable mCornerItemBackground;
    private int mIndicatorHeight;
    private View mIndicatorView;
    private int mIndicatorWidth;
    private StateListDrawable mLeftItemBackground;
    private float mOffsetX;
    private float mOffsetY;
    private List<String> mPopupItemList;
    private PopupListListener mPopupListListener;
    private PopupWindow mPopupWindow;
    private int mPopupWindowHeight;
    private int mPopupWindowWidth;
    private StateListDrawable mRightItemBackground;
    private ColorStateList mTextColorStateList;
    private boolean isUp = true;
    private int headerHeight = 0;
    private int mNormalTextColor = -1;
    private int mPressedTextColor = -1;
    private float mTextSize = dp2px(14.0f);
    private int mTextPaddingLeft = dp2px(16.0f);
    private int mTextPaddingTop = dp2px(12.0f);
    private int mTextPaddingRight = dp2px(16.0f);
    private int mTextPaddingBottom = dp2px(12.0f);
    private int mNormalBackgroundColor = DEFAULT_NORMAL_BACKGROUND_COLOR;
    private int mPressedBackgroundColor = DEFAULT_PRESSED_BACKGROUND_COLOR;
    private int mBackgroundCornerRadius = dp2px(3.0f);
    private int mDividerColor = -1;
    private int mDividerWidth = dp2px(0.5f);
    private int mDividerHeight = dp2px(20.0f);

    /* loaded from: classes2.dex */
    public interface AdapterPopupListListener extends PopupListListener {
        String formatText(View view, View view2, int i, int i2, String str);
    }

    /* loaded from: classes2.dex */
    public interface PopupListListener {
        void onPopupListClick(View view, int i, int i2);

        boolean showPopupList(View view, View view2, int i);
    }

    public PopupList(Context context) {
        this.mContext = context;
        this.mIndicatorView = getDefaultIndicatorView(this.mContext);
        refreshBackgroundOrRadiusStateList();
        refreshTextColorStateList(this.mPressedTextColor, this.mNormalTextColor);
    }

    public void bind(View view, List<String> list, PopupListListener popupListListener) {
        this.mAnchorView = view;
        this.mPopupItemList = list;
        this.mPopupListListener = popupListListener;
        this.mPopupWindow = null;
        this.mAnchorView.setOnTouchListener(new View.OnTouchListener() { // from class: co.tinode.tinodesdk.basic.PopupList.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                PopupList.this.mOffsetX = motionEvent.getX();
                PopupList.this.mOffsetY = motionEvent.getY();
                return false;
            }
        });
        View view2 = this.mAnchorView;
        if (view2 instanceof AbsListView) {
            ((AbsListView) view2).setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() { // from class: co.tinode.tinodesdk.basic.PopupList.2
                @Override // android.widget.AdapterView.OnItemLongClickListener
                public boolean onItemLongClick(AdapterView<?> adapterView, View view3, int i, long j) {
                    if (PopupList.this.mPopupListListener != null && !PopupList.this.mPopupListListener.showPopupList(adapterView, view3, i)) {
                        return false;
                    }
                    PopupList.this.mAdapterView = adapterView;
                    PopupList.this.mContextView = view3;
                    PopupList.this.mContextPosition = i;
                    PopupList popupList = PopupList.this;
                    popupList.showPopupListWindow(popupList.mOffsetX, PopupList.this.mOffsetY);
                    return true;
                }
            });
        } else {
            view2.setOnLongClickListener(new View.OnLongClickListener() { // from class: co.tinode.tinodesdk.basic.PopupList.3
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view3) {
                    if (PopupList.this.mPopupListListener != null && !PopupList.this.mPopupListListener.showPopupList(view3, view3, 0)) {
                        return false;
                    }
                    PopupList.this.mContextView = view3;
                    PopupList.this.mContextPosition = 0;
                    PopupList popupList = PopupList.this;
                    popupList.showPopupListWindow(popupList.mOffsetX, PopupList.this.mOffsetY);
                    return true;
                }
            });
        }
    }

    public int getHeaderHeight() {
        return this.headerHeight;
    }

    public void setHeaderHeight(int i) {
        this.headerHeight = i;
    }

    public void showPopupListWindow(View view, int i, float f, float f2, List<String> list, PopupListListener popupListListener) {
        this.mAnchorView = view;
        this.mContextPosition = i;
        this.mPopupItemList = list;
        this.mPopupListListener = popupListListener;
        this.mPopupWindow = null;
        this.mContextView = view;
        PopupListListener popupListListener2 = this.mPopupListListener;
        if (popupListListener2 != null) {
            View view2 = this.mContextView;
            if (!popupListListener2.showPopupList(view2, view2, i)) {
                return;
            }
        }
        int[] iArr = new int[2];
        this.mAnchorView.getLocationOnScreen(iArr);
        if (iArr[1] < this.headerHeight) {
            this.isUp = false;
        } else {
            this.isUp = true;
        }
        this.mIndicatorView = getDefaultIndicatorView(this.mContext);
        showPopupListWindow(f - iArr[0], f2 - iArr[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPopupListWindow(float f, float f2) {
        int[] iArr;
        View view;
        View view2;
        LinearLayout.LayoutParams layoutParams;
        Context context = this.mContext;
        if (!(context instanceof Activity) || !((Activity) context).isFinishing()) {
            if (this.mPopupWindow == null || (this.mPopupListListener instanceof AdapterPopupListListener)) {
                LinearLayout linearLayout = new LinearLayout(this.mContext);
                linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                linearLayout.setOrientation(1);
                LinearLayout linearLayout2 = new LinearLayout(this.mContext);
                linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                linearLayout2.setOrientation(0);
                linearLayout2.setBackgroundDrawable(this.mCornerBackground);
                View view3 = this.mIndicatorView;
                if (view3 != null) {
                    if (view3.getLayoutParams() == null) {
                        layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    } else {
                        layoutParams = (LinearLayout.LayoutParams) this.mIndicatorView.getLayoutParams();
                    }
                    layoutParams.gravity = 17;
                    this.mIndicatorView.setLayoutParams(layoutParams);
                    ViewParent parent = this.mIndicatorView.getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(this.mIndicatorView);
                    }
                }
                if (!this.isUp && (view2 = this.mIndicatorView) != null) {
                    linearLayout.addView(view2);
                }
                linearLayout.addView(linearLayout2);
                if (this.isUp && (view = this.mIndicatorView) != null) {
                    linearLayout.addView(view);
                }
                for (final int i = 0; i < this.mPopupItemList.size(); i++) {
                    TextView textView = new TextView(this.mContext);
                    textView.setTextColor(this.mTextColorStateList);
                    textView.setTextSize(0, this.mTextSize);
                    textView.setPadding(this.mTextPaddingLeft, this.mTextPaddingTop, this.mTextPaddingRight, this.mTextPaddingBottom);
                    textView.setClickable(true);
                    textView.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tinodesdk.basic.PopupList.4
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view4) {
                            if (PopupList.this.mPopupListListener != null) {
                                PopupList.this.mPopupListListener.onPopupListClick(PopupList.this.mContextView, PopupList.this.mContextPosition, i);
                                PopupList.this.hidePopupListWindow();
                            }
                        }
                    });
                    PopupListListener popupListListener = this.mPopupListListener;
                    if (popupListListener instanceof AdapterPopupListListener) {
                        textView.setText(((AdapterPopupListListener) popupListListener).formatText(this.mAdapterView, this.mContextView, this.mContextPosition, i, this.mPopupItemList.get(i)));
                    } else {
                        textView.setText(this.mPopupItemList.get(i));
                    }
                    if (this.mPopupItemList.size() > 1 && i == 0) {
                        textView.setBackgroundDrawable(this.mLeftItemBackground);
                    } else if (this.mPopupItemList.size() > 1 && i == this.mPopupItemList.size() - 1) {
                        textView.setBackgroundDrawable(this.mRightItemBackground);
                    } else if (this.mPopupItemList.size() == 1) {
                        textView.setBackgroundDrawable(this.mCornerItemBackground);
                    } else {
                        textView.setBackgroundDrawable(getCenterItemBackground());
                    }
                    linearLayout2.addView(textView);
                    if (this.mPopupItemList.size() > 1 && i != this.mPopupItemList.size() - 1) {
                        View view4 = new View(this.mContext);
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.mDividerWidth, this.mDividerHeight);
                        layoutParams2.gravity = 17;
                        view4.setLayoutParams(layoutParams2);
                        view4.setBackgroundColor(this.mDividerColor);
                        linearLayout2.addView(view4);
                    }
                }
                if (this.mPopupWindowWidth == 0) {
                    this.mPopupWindowWidth = getViewWidth(linearLayout2);
                }
                View view5 = this.mIndicatorView;
                if (view5 != null && this.mIndicatorWidth == 0) {
                    if (view5.getLayoutParams().width > 0) {
                        this.mIndicatorWidth = this.mIndicatorView.getLayoutParams().width;
                    } else {
                        this.mIndicatorWidth = getViewWidth(this.mIndicatorView);
                    }
                }
                View view6 = this.mIndicatorView;
                if (view6 != null && this.mIndicatorHeight == 0) {
                    if (view6.getLayoutParams().height > 0) {
                        this.mIndicatorHeight = this.mIndicatorView.getLayoutParams().height;
                    } else {
                        this.mIndicatorHeight = getViewHeight(this.mIndicatorView);
                    }
                }
                if (this.mPopupWindowHeight == 0) {
                    this.mPopupWindowHeight = getViewHeight(linearLayout2) + this.mIndicatorHeight;
                }
                this.mPopupWindow = new PopupWindow((View) linearLayout, this.mPopupWindowWidth, this.mPopupWindowHeight, true);
                this.mPopupWindow.setTouchable(true);
                this.mPopupWindow.setBackgroundDrawable(new BitmapDrawable());
            }
            this.mAnchorView.getLocationOnScreen(new int[2]);
            if (this.mIndicatorView != null) {
                int i2 = this.mIndicatorWidth;
                int i3 = this.mBackgroundCornerRadius;
                int i4 = this.mPopupWindowWidth;
                float f3 = ((i2 / 2.0f) + i3) - (i4 / 2.0f);
                float f4 = ((i4 / 2.0f) - (i2 / 2.0f)) - i3;
                float f5 = this.mContext.getResources().getDisplayMetrics().widthPixels;
                int i5 = this.mPopupWindowWidth;
                if (iArr[0] + f < i5 / 2.0f) {
                    this.mIndicatorView.setTranslationX(Math.max((iArr[0] + f) - (i5 / 2.0f), f3));
                } else if (iArr[0] + f + (i5 / 2.0f) > f5) {
                    this.mIndicatorView.setTranslationX(Math.min(((iArr[0] + f) + (i5 / 2.0f)) - f5, f4));
                } else {
                    this.mIndicatorView.setTranslationX(0.0f);
                }
            }
            if (!this.mPopupWindow.isShowing()) {
                int i6 = (int) (((iArr[0] + f) - (this.mPopupWindowWidth / 2.0f)) + 0.5f);
                int i7 = (int) (((iArr[1] + f2) - this.mPopupWindowHeight) + 0.5f);
                if (this.isUp) {
                    this.mPopupWindow.showAtLocation(this.mAnchorView, 0, i6, i7);
                } else {
                    this.mPopupWindow.showAsDropDown(this.mAnchorView);
                }
            }
        }
    }

    private void refreshBackgroundOrRadiusStateList() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.mPressedBackgroundColor);
        int i = this.mBackgroundCornerRadius;
        gradientDrawable.setCornerRadii(new float[]{i, i, 0.0f, 0.0f, 0.0f, 0.0f, i, i});
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(0);
        int i2 = this.mBackgroundCornerRadius;
        gradientDrawable2.setCornerRadii(new float[]{i2, i2, 0.0f, 0.0f, 0.0f, 0.0f, i2, i2});
        this.mLeftItemBackground = new StateListDrawable();
        this.mLeftItemBackground.addState(new int[]{16842919}, gradientDrawable);
        this.mLeftItemBackground.addState(new int[0], gradientDrawable2);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(this.mPressedBackgroundColor);
        int i3 = this.mBackgroundCornerRadius;
        gradientDrawable3.setCornerRadii(new float[]{0.0f, 0.0f, i3, i3, i3, i3, 0.0f, 0.0f});
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setColor(0);
        int i4 = this.mBackgroundCornerRadius;
        gradientDrawable4.setCornerRadii(new float[]{0.0f, 0.0f, i4, i4, i4, i4, 0.0f, 0.0f});
        this.mRightItemBackground = new StateListDrawable();
        this.mRightItemBackground.addState(new int[]{16842919}, gradientDrawable3);
        this.mRightItemBackground.addState(new int[0], gradientDrawable4);
        GradientDrawable gradientDrawable5 = new GradientDrawable();
        gradientDrawable5.setColor(this.mPressedBackgroundColor);
        gradientDrawable5.setCornerRadius(this.mBackgroundCornerRadius);
        GradientDrawable gradientDrawable6 = new GradientDrawable();
        gradientDrawable6.setColor(0);
        gradientDrawable6.setCornerRadius(this.mBackgroundCornerRadius);
        this.mCornerItemBackground = new StateListDrawable();
        this.mCornerItemBackground.addState(new int[]{16842919}, gradientDrawable5);
        this.mCornerItemBackground.addState(new int[0], gradientDrawable6);
        this.mCornerBackground = new GradientDrawable();
        this.mCornerBackground.setColor(this.mNormalBackgroundColor);
        this.mCornerBackground.setCornerRadius(this.mBackgroundCornerRadius);
    }

    private StateListDrawable getCenterItemBackground() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.mPressedBackgroundColor);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(0);
        stateListDrawable.addState(new int[]{16842919}, gradientDrawable);
        stateListDrawable.addState(new int[0], gradientDrawable2);
        return stateListDrawable;
    }

    private void refreshTextColorStateList(int i, int i2) {
        this.mTextColorStateList = new ColorStateList(new int[][]{new int[]{16842919}, new int[0]}, new int[]{i, i2});
    }

    public void hidePopupListWindow() {
        PopupWindow popupWindow;
        Context context = this.mContext;
        if ((!(context instanceof Activity) || !((Activity) context).isFinishing()) && (popupWindow = this.mPopupWindow) != null && popupWindow.isShowing()) {
            this.mPopupWindow.dismiss();
        }
    }

    public View getIndicatorView() {
        return this.mIndicatorView;
    }

    public View getDefaultIndicatorView(Context context) {
        return getTriangleIndicatorView(context, dp2px(16.0f), dp2px(8.0f), DEFAULT_NORMAL_BACKGROUND_COLOR);
    }

    public View getTriangleIndicatorView(Context context, final float f, final float f2, final int i) {
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(new Drawable() { // from class: co.tinode.tinodesdk.basic.PopupList.5
            @Override // android.graphics.drawable.Drawable
            public int getOpacity() {
                return -3;
            }

            @Override // android.graphics.drawable.Drawable
            public void setAlpha(int i2) {
            }

            @Override // android.graphics.drawable.Drawable
            public void setColorFilter(ColorFilter colorFilter) {
            }

            @Override // android.graphics.drawable.Drawable
            public void draw(Canvas canvas) {
                if (PopupList.this.isUp) {
                    Path path = new Path();
                    Paint paint = new Paint();
                    paint.setColor(i);
                    paint.setStyle(Paint.Style.FILL);
                    path.moveTo(0.0f, 0.0f);
                    path.lineTo(f, 0.0f);
                    path.lineTo(f / 2.0f, f2);
                    path.close();
                    canvas.drawPath(path, paint);
                    return;
                }
                Path path2 = new Path();
                Paint paint2 = new Paint();
                paint2.setColor(i);
                paint2.setStyle(Paint.Style.FILL);
                path2.moveTo(f / 2.0f, 0.0f);
                path2.lineTo(f, f2);
                path2.lineTo(0.0f, f2);
                path2.close();
                canvas.drawPath(path2, paint2);
            }

            @Override // android.graphics.drawable.Drawable
            public int getIntrinsicWidth() {
                return (int) f;
            }

            @Override // android.graphics.drawable.Drawable
            public int getIntrinsicHeight() {
                return (int) f2;
            }
        });
        return imageView;
    }

    public void setIndicatorView(View view) {
        this.mIndicatorView = view;
    }

    public void setIndicatorSize(int i, int i2) {
        this.mIndicatorWidth = i;
        this.mIndicatorHeight = i2;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.mIndicatorWidth, this.mIndicatorHeight);
        layoutParams.gravity = 17;
        View view = this.mIndicatorView;
        if (view != null) {
            view.setLayoutParams(layoutParams);
        }
    }

    public int getNormalTextColor() {
        return this.mNormalTextColor;
    }

    public void setNormalTextColor(int i) {
        this.mNormalTextColor = i;
        refreshTextColorStateList(this.mPressedTextColor, this.mNormalTextColor);
    }

    public int getPressedTextColor() {
        return this.mPressedTextColor;
    }

    public void setPressedTextColor(int i) {
        this.mPressedTextColor = i;
        refreshTextColorStateList(this.mPressedTextColor, this.mNormalTextColor);
    }

    public float getTextSize() {
        return this.mTextSize;
    }

    public void setTextSize(float f) {
        this.mTextSize = f;
    }

    public int getTextPaddingLeft() {
        return this.mTextPaddingLeft;
    }

    public void setTextPaddingLeft(int i) {
        this.mTextPaddingLeft = i;
    }

    public int getTextPaddingTop() {
        return this.mTextPaddingTop;
    }

    public void setTextPaddingTop(int i) {
        this.mTextPaddingTop = i;
    }

    public int getTextPaddingRight() {
        return this.mTextPaddingRight;
    }

    public void setTextPaddingRight(int i) {
        this.mTextPaddingRight = i;
    }

    public int getTextPaddingBottom() {
        return this.mTextPaddingBottom;
    }

    public void setTextPaddingBottom(int i) {
        this.mTextPaddingBottom = i;
    }

    public void setTextPadding(int i, int i2, int i3, int i4) {
        this.mTextPaddingLeft = i;
        this.mTextPaddingTop = i2;
        this.mTextPaddingRight = i3;
        this.mTextPaddingBottom = i4;
    }

    public int getNormalBackgroundColor() {
        return this.mNormalBackgroundColor;
    }

    public void setNormalBackgroundColor(int i) {
        this.mNormalBackgroundColor = i;
        refreshBackgroundOrRadiusStateList();
    }

    public int getPressedBackgroundColor() {
        return this.mPressedBackgroundColor;
    }

    public void setPressedBackgroundColor(int i) {
        this.mPressedBackgroundColor = i;
        refreshBackgroundOrRadiusStateList();
    }

    public int getBackgroundCornerRadius() {
        return this.mBackgroundCornerRadius;
    }

    public void setBackgroundCornerRadius(int i) {
        this.mBackgroundCornerRadius = i;
        refreshBackgroundOrRadiusStateList();
    }

    public int getDividerColor() {
        return this.mDividerColor;
    }

    public void setDividerColor(int i) {
        this.mDividerColor = i;
    }

    public int getDividerWidth() {
        return this.mDividerWidth;
    }

    public void setDividerWidth(int i) {
        this.mDividerWidth = i;
    }

    public int getDividerHeight() {
        return this.mDividerHeight;
    }

    public void setDividerHeight(int i) {
        this.mDividerHeight = i;
    }

    public Resources getResources() {
        Context context = this.mContext;
        if (context == null) {
            return Resources.getSystem();
        }
        return context.getResources();
    }

    private int getViewWidth(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredWidth();
    }

    private int getViewHeight(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredHeight();
    }

    public int dp2px(float f) {
        return (int) TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    public int sp2px(float f) {
        return (int) TypedValue.applyDimension(2, f, getResources().getDisplayMetrics());
    }
}
