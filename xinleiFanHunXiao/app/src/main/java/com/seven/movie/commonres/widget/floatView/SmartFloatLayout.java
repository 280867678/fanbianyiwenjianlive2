package com.seven.movie.commonres.widget.floatView;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.seven.movie.commonres.R;
import com.seven.movie.commonres.widget.floatView.SmartFloatLayout;

/* loaded from: classes10.dex */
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

    @Override // com.seven.movie.commonres.widget.floatView.SmartFloatLayoutHelper
    public void setSmartFloatListener(SmartFloatListener smartFloatListener) {
        this.smartFloatListener = smartFloatListener;
    }

    @Override // com.seven.movie.commonres.widget.floatView.SmartFloatLayoutHelper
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
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SmartFloatLayout);
            this.headerId = obtainStyledAttributes.getInt(R.styleable.SmartFloatLayout_float_header, -1);
            this.targetId = obtainStyledAttributes.getInt(R.styleable.SmartFloatLayout_float_target, -1);
            this.originId = obtainStyledAttributes.getInt(R.styleable.SmartFloatLayout_float_origin, -1);
            this.contentId = obtainStyledAttributes.getInt(R.styleable.SmartFloatLayout_float_content, -1);
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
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
            this.headerView.post(new Runnable() { // from class: com.seven.movie.commonres.widget.floatView.SmartFloatLayout.1
                @Override // java.lang.Runnable
                public void run() {
                    SmartFloatLayout smartFloatLayout = SmartFloatLayout.this;
                    smartFloatLayout.headerHeight = smartFloatLayout.headerView.getHeight();
                }
            });
            int i2 = this.originId;
            if (i2 == -1) {
                View childAt = getChildAt(1);
                if (childAt instanceof LinearLayout) {
                    this.originView = (LinearLayout) childAt;
                } else {
                    throw new RuntimeException("the origin view (child index is 1) must be linear layout");
                }
            } else if (findViewById(i2) instanceof LinearLayout) {
                this.originView = (LinearLayout) findViewById(this.originId);
            } else {
                throw new RuntimeException("the origin view (view of originId) must be linear layout");
            }
            int i3 = this.targetId;
            if (i3 != -1) {
                this.targetView = findViewById(i3);
            } else if (this.originView.getChildCount() >= 0) {
                this.targetView = this.originView.getChildAt(0);
            } else {
                throw new RuntimeException("the origin view can not have any child view");
            }
            int i4 = this.contentId;
            if (i4 != -1) {
                this.contentView = findViewById(i4);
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
        this.nestedScrollView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        addView(this.nestedScrollView);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        linearLayout.setLayoutParams(layoutParams);
        this.nestedScrollView.addView(linearLayout);
        linearLayout.addView(this.headerView);
        linearLayout.addView(this.originView);
        linearLayout.addView(this.contentView);
        this.headerView.post(new Runnable() { // from class: com.seven.movie.commonres.widget.floatView.-$$Lambda$SmartFloatLayout$wtmillI-9vy2-cchHi-URaXshHQ
            @Override // java.lang.Runnable
            public final void run() {
                SmartFloatLayout.this.lambda$resetLayout$0$SmartFloatLayout();
            }
        });
        this.floatLayout = new LinearLayout(getContext());
        this.floatLayout.setLayoutParams(layoutParams);
        addView(this.floatLayout);
        this.nestedScrollView.setOnScrollChangeListener(new AnonymousClass2());
    }

    public /* synthetic */ void lambda$resetLayout$0$SmartFloatLayout() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.contentView.getLayoutParams();
        layoutParams.height = -1;
        this.contentView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.seven.movie.commonres.widget.floatView.SmartFloatLayout$2  reason: invalid class name */
    /* loaded from: classes10.dex */
    public class AnonymousClass2 implements NestedScrollView.OnScrollChangeListener {
        long total = 0;

        AnonymousClass2() {
        }

        @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
        public void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
            this.total += i2 - i4;
            SmartFloatLayout.this.post(new Runnable() { // from class: com.seven.movie.commonres.widget.floatView.-$$Lambda$SmartFloatLayout$2$V2DUoIwhicugCrX1AcpmclueC9k
                @Override // java.lang.Runnable
                public final void run() {
                    SmartFloatLayout.AnonymousClass2.this.lambda$onScrollChange$0$SmartFloatLayout$2();
                }
            });
        }

        public /* synthetic */ void lambda$onScrollChange$0$SmartFloatLayout$2() {
            SmartFloatLayout.this.exchangeViewParent(this.total);
        }
    }

    public void reset() {
        this.headerView.post(new Runnable() { // from class: com.seven.movie.commonres.widget.floatView.SmartFloatLayout.3
            @Override // java.lang.Runnable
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
        if (j >= this.headerHeight) {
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
