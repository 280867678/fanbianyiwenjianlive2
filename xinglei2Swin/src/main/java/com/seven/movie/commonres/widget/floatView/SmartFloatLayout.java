package com.seven.movie.commonres.widget.floatView;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.RelativeLayout.LayoutParams;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.core.widget.NestedScrollView.OnScrollChangeListener;
import com.seven.movie.commonres.R$styleable;

public class SmartFloatLayout extends RelativeLayout implements SmartFloatLayoutHelper {
    int contentId;
    View contentView;
    LinearLayout floatLayout;
    int headerHeight;
    int headerId;
    View headerView;
    NestedScrollView nestedScrollView;
    int originId;
    LinearLayout originView;
    SmartFloatListener smartFloatListener;
    int targetId;
    View targetView;

    public void setSmartFloatListener(SmartFloatListener smartFloatListener) {
        this.smartFloatListener = smartFloatListener;
    }

    public LinearLayout getFloatLayout() {
        return this.floatLayout;
    }

    public SmartFloatLayout(Context context) {
        this(context, null);
    }

    public SmartFloatLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SmartFloatLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initLayoutParams(context, attributeSet);
    }

    void initLayoutParams(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            context = context.obtainStyledAttributes(attributeSet, R$styleable.SmartFloatLayout);
            this.headerId = context.getInt(R$styleable.SmartFloatLayout_float_header, -1);
            this.targetId = context.getInt(R$styleable.SmartFloatLayout_float_target, -1);
            this.originId = context.getInt(R$styleable.SmartFloatLayout_float_origin, -1);
            this.contentId = context.getInt(R$styleable.SmartFloatLayout_float_content, -1);
            context.recycle();
        }
    }

    protected void onFinishInflate() {
        super.onFinishInflate();
        initLayout();
    }

    void initLayout() {
        if (getChildCount() == 3) {
            int i = this.headerId;
            if (i != -1) {
                this.headerView = findViewById(i);
            } else {
                this.headerView = getChildAt(0);
            }
            this.headerView.post(new Runnable() {
                public void run() {
                    SmartFloatLayout smartFloatLayout = SmartFloatLayout.this;
                    smartFloatLayout.headerHeight = smartFloatLayout.headerView.getHeight();
                }
            });
            i = this.originId;
            if (i == -1) {
                View childAt = getChildAt(1);
                if (childAt instanceof LinearLayout) {
                    this.originView = (LinearLayout) childAt;
                } else {
                    throw new RuntimeException("the origin view (child index is 1) must be linear layout");
                }
            } else if (findViewById(i) instanceof LinearLayout) {
                this.originView = (LinearLayout) findViewById(this.originId);
            } else {
                throw new RuntimeException("the origin view (view of originId) must be linear layout");
            }
            i = this.targetId;
            if (i != -1) {
                this.targetView = findViewById(i);
            } else if (this.originView.getChildCount() >= 0) {
                this.targetView = this.originView.getChildAt(0);
            } else {
                throw new RuntimeException("the origin view can not have any child view");
            }
            i = this.contentId;
            if (i != -1) {
                this.contentView = findViewById(i);
            } else {
                this.contentView = getChildAt(2);
            }
            if (this.headerView == null || this.targetView == null || this.contentView == null || this.originView == null) {
                throw new RuntimeException("the child view must not be null");
            }
            resetLayout();
            return;
        }
        throw new RuntimeException("the child view  count must be three");
    }

    private void resetLayout() {
        removeAllViews();
        this.nestedScrollView = new NestedScrollView(getContext());
        this.nestedScrollView.setLayoutParams(new LayoutParams(-1, -2));
        addView(this.nestedScrollView);
        View linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        ViewGroup.LayoutParams layoutParams = new LayoutParams(-1, -2);
        linearLayout.setLayoutParams(layoutParams);
        this.nestedScrollView.addView(linearLayout);
        linearLayout.addView(this.headerView);
        linearLayout.addView(this.originView);
        linearLayout.addView(this.contentView);
        this.headerView.post(new -$$Lambda$SmartFloatLayout$wtmillI-9vy2-cchHi-URaXshHQ());
        this.floatLayout = new LinearLayout(getContext());
        this.floatLayout.setLayoutParams(layoutParams);
        addView(this.floatLayout);
        this.nestedScrollView.setOnScrollChangeListener(new OnScrollChangeListener() {
            long total = 0;

            public void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                this.total += (long) (i2 - i4);
                SmartFloatLayout.this.post(new -$$Lambda$SmartFloatLayout$2$V2DUoIwhicugCrX1AcpmclueC9k());
            }

            public /* synthetic */ void lambda$onScrollChange$0$SmartFloatLayout$2() {
                SmartFloatLayout.this.exchangeViewParent(this.total);
            }
        });
    }

    public /* synthetic */ void lambda$resetLayout$0$SmartFloatLayout() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.contentView.getLayoutParams();
        layoutParams.height = -1;
        this.contentView.setLayoutParams(layoutParams);
    }

    public void reset() {
        this.headerView.post(new Runnable() {
            public void run() {
                SmartFloatLayout smartFloatLayout = SmartFloatLayout.this;
                smartFloatLayout.headerHeight = smartFloatLayout.headerView.getHeight();
            }
        });
    }

    void exchangeViewParent(long j) {
        SmartFloatListener smartFloatListener = this.smartFloatListener;
        if (smartFloatListener != null) {
            smartFloatListener.onFloatView(true, j, this.headerHeight);
        }
        if (j >= ((long) this.headerHeight)) {
            if (this.targetView.getParent() != this.floatLayout) {
                this.originView.removeView(this.targetView);
                this.floatLayout.addView(this.targetView);
            }
        } else if (this.targetView.getParent() != this.originView) {
            this.floatLayout.removeView(this.targetView);
            this.originView.addView(this.targetView);
        }
    }
}
