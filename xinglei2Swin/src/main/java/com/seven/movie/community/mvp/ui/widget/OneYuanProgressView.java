package com.seven.movie.community.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.community.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0014J\u0016\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0016J\u000e\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J \u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0016H\u0002R\u000e\u0010\u0007\u001a\u00020\bX.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0001X.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/seven/movie/community/mvp/ui/widget/OneYuanProgressView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "progressBar", "Landroid/widget/ImageView;", "progressContainer", "Landroid/widget/LinearLayout;", "progressLeft", "progressMiddle", "progressOpenAmount", "Landroid/widget/TextView;", "progressRight", "progressTradAmount", "progressUpContainer", "progressUpInfo", "drawProgress", "", "progress", "", "initView", "setAmount", "investIn", "openAmount", "setProgress", "setViewValue", "percent", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class OneYuanProgressView extends FrameLayout {
    private HashMap _$_findViewCache;
    private ImageView progressBar;
    private LinearLayout progressContainer;
    private ImageView progressLeft;
    private ImageView progressMiddle;
    private TextView progressOpenAmount;
    private ImageView progressRight;
    private TextView progressTradAmount;
    private FrameLayout progressUpContainer;
    private TextView progressUpInfo;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public OneYuanProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        initView();
    }

    public /* synthetic */ OneYuanProgressView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static final /* synthetic */ ImageView access$getProgressBar$p(OneYuanProgressView oneYuanProgressView) {
        oneYuanProgressView = oneYuanProgressView.progressBar;
        if (oneYuanProgressView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        }
        return oneYuanProgressView;
    }

    public static final /* synthetic */ ImageView access$getProgressLeft$p(OneYuanProgressView oneYuanProgressView) {
        oneYuanProgressView = oneYuanProgressView.progressLeft;
        if (oneYuanProgressView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressLeft");
        }
        return oneYuanProgressView;
    }

    public static final /* synthetic */ ImageView access$getProgressMiddle$p(OneYuanProgressView oneYuanProgressView) {
        oneYuanProgressView = oneYuanProgressView.progressMiddle;
        if (oneYuanProgressView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressMiddle");
        }
        return oneYuanProgressView;
    }

    public static final /* synthetic */ ImageView access$getProgressRight$p(OneYuanProgressView oneYuanProgressView) {
        oneYuanProgressView = oneYuanProgressView.progressRight;
        if (oneYuanProgressView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressRight");
        }
        return oneYuanProgressView;
    }

    public static final /* synthetic */ FrameLayout access$getProgressUpContainer$p(OneYuanProgressView oneYuanProgressView) {
        oneYuanProgressView = oneYuanProgressView.progressUpContainer;
        if (oneYuanProgressView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressUpContainer");
        }
        return oneYuanProgressView;
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.widget_one_yuan_progress, this, true);
        View findViewById = findViewById(R.id.fl_one_yuan_progress);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.fl_one_yuan_progress)");
        this.progressUpContainer = (FrameLayout) findViewById;
        findViewById = findViewById(R.id.tv_one_yuan_progress);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.tv_one_yuan_progress)");
        this.progressUpInfo = (TextView) findViewById;
        findViewById = findViewById(R.id.iv_one_yuan_progress_bar);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.iv_one_yuan_progress_bar)");
        this.progressBar = (ImageView) findViewById;
        findViewById = findViewById(R.id.iv_one_yuan_progress_container);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.iv_one_yuan_progress_container)");
        this.progressContainer = (LinearLayout) findViewById;
        findViewById = findViewById(R.id.iv_one_yuan_progress_left);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.iv_one_yuan_progress_left)");
        this.progressLeft = (ImageView) findViewById;
        findViewById = findViewById(R.id.iv_one_yuan_progress_middle);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.iv_one_yuan_progress_middle)");
        this.progressMiddle = (ImageView) findViewById;
        findViewById = findViewById(R.id.iv_one_yuan_progress_right);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.iv_one_yuan_progress_right)");
        this.progressRight = (ImageView) findViewById;
        findViewById = findViewById(R.id.tv_one_yuan_progress_trad_amount);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.tv_one…uan_progress_trad_amount)");
        this.progressTradAmount = (TextView) findViewById;
        findViewById = findViewById(R.id.tv_one_yuan_progress_open_amount);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.tv_one…uan_progress_open_amount)");
        this.progressOpenAmount = (TextView) findViewById;
    }

    public final void setAmount(int i, int i2) {
        int i3 = (int) ((((float) i) / ((float) i2)) * ((float) 100));
        drawProgress(i3);
        setViewValue(i, i2, i3);
    }

    public final void drawProgress(int i) {
        ImageView imageView = this.progressBar;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        }
        imageView.post(new OneYuanProgressView$drawProgress$1(this, i));
    }

    public final void setProgress(int i) {
        int i2 = i;
        int makeMeasureSpec = MeasureSpec.makeMeasureSpec(0, 0);
        int makeMeasureSpec2 = MeasureSpec.makeMeasureSpec(0, 0);
        ImageView imageView = this.progressBar;
        String str = "progressBar";
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        imageView.measure(makeMeasureSpec, makeMeasureSpec2);
        imageView = r0.progressBar;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        int measuredWidth = imageView.getMeasuredWidth();
        ImageView imageView2 = r0.progressBar;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        imageView2.getMeasuredHeight();
        int dip2px = ArmsUtils.dip2px(getContext(), 28.0f);
        imageView2 = r0.progressRight;
        String str2 = "progressRight";
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str2);
        }
        imageView2.measure(makeMeasureSpec, makeMeasureSpec2);
        ImageView imageView3 = r0.progressRight;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str2);
        }
        makeMeasureSpec = imageView3.getMeasuredWidth();
        ImageView imageView4 = r0.progressRight;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str2);
        }
        imageView4.getMeasuredHeight();
        makeMeasureSpec2 = (measuredWidth - dip2px) - makeMeasureSpec;
        float f = (float) makeMeasureSpec2;
        float f2 = f / 100.0f;
        ImageView imageView5 = r0.progressMiddle;
        String str3 = "progressMiddle";
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str3);
        }
        LayoutParams layoutParams = imageView5.getLayoutParams();
        String str4 = "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams";
        if (layoutParams != null) {
            ImageView imageView6;
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            float f3 = ((float) (100 - i2)) * f2;
            if (f3 <= f2) {
                String str5 = "progressLeft";
                if (i2 >= 100) {
                    imageView6 = r0.progressRight;
                    if (imageView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(str2);
                    }
                    imageView6.setVisibility(8);
                    imageView6 = r0.progressLeft;
                    if (imageView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(str5);
                    }
                    imageView6.setVisibility(8);
                    f3 = 0.0f;
                } else {
                    imageView6 = r0.progressRight;
                    if (imageView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(str2);
                    }
                    imageView6.setVisibility(0);
                    imageView6 = r0.progressLeft;
                    if (imageView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(str5);
                    }
                    imageView6.setVisibility(0);
                    f3 = f2;
                }
            }
            layoutParams2.width = (int) f3;
            imageView6 = r0.progressMiddle;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
            }
            imageView6.setLayoutParams(layoutParams2);
            f -= f3;
            if (f3 == 0.0f) {
                f += (float) makeMeasureSpec;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("progressSize: ");
            stringBuilder.append(f2);
            stringBuilder.append(", totalWidth: ");
            stringBuilder.append(makeMeasureSpec2);
            stringBuilder.append(", middleIvWidth:");
            stringBuilder.append(f3);
            stringBuilder.append(", puContainerX:");
            stringBuilder.append(f);
            stringBuilder.append(", pbWidth:");
            stringBuilder.append(measuredWidth);
            stringBuilder.append(", puWidth: ");
            stringBuilder.append(dip2px);
            stringBuilder.append(", prWidth:");
            stringBuilder.append(makeMeasureSpec);
            Log.i("PB", stringBuilder.toString());
            FrameLayout frameLayout = r0.progressUpContainer;
            String str6 = "progressUpContainer";
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str6);
            }
            LayoutParams layoutParams3 = frameLayout.getLayoutParams();
            if (layoutParams3 != null) {
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                layoutParams4.leftMargin = (int) f;
                FrameLayout frameLayout2 = r0.progressUpContainer;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str6);
                }
                frameLayout2.setLayoutParams(layoutParams4);
                return;
            }
            throw new NullPointerException(str4);
        }
        throw new NullPointerException(str4);
    }

    private final void setViewValue(int i, int i2, int i3) {
        TextView textView = this.progressTradAmount;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressTradAmount");
        }
        textView.setText(String.valueOf(i));
        i = this.progressOpenAmount;
        if (i == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("progressOpenAmount");
        }
        i.setText(String.valueOf(i2));
        i = this.progressUpInfo;
        if (i == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("progressUpInfo");
        }
        i2 = new StringBuilder();
        i2.append(i3);
        i2.append(37);
        i.setText(i2.toString());
    }
}
