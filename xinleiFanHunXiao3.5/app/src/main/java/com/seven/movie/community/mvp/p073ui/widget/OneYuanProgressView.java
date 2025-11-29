package com.seven.movie.community.mvp.p073ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.community.C4334R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0014J\u0016\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0016J\u000e\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J \u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0016H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/OneYuanProgressView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "progressBar", "Landroid/widget/ImageView;", "progressContainer", "Landroid/widget/LinearLayout;", "progressLeft", "progressMiddle", "progressOpenAmount", "Landroid/widget/TextView;", "progressRight", "progressTradAmount", "progressUpContainer", "progressUpInfo", "drawProgress", "", NotificationCompat.CATEGORY_PROGRESS, "", "initView", "setAmount", "investIn", "openAmount", "setProgress", "setViewValue", "percent", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.widget.OneYuanProgressView */
/* loaded from: classes11.dex */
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneYuanProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public /* synthetic */ OneYuanProgressView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public static final /* synthetic */ ImageView access$getProgressBar$p(OneYuanProgressView oneYuanProgressView) {
        ImageView imageView = oneYuanProgressView.progressBar;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        }
        return imageView;
    }

    public static final /* synthetic */ ImageView access$getProgressLeft$p(OneYuanProgressView oneYuanProgressView) {
        ImageView imageView = oneYuanProgressView.progressLeft;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressLeft");
        }
        return imageView;
    }

    public static final /* synthetic */ ImageView access$getProgressMiddle$p(OneYuanProgressView oneYuanProgressView) {
        ImageView imageView = oneYuanProgressView.progressMiddle;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressMiddle");
        }
        return imageView;
    }

    public static final /* synthetic */ ImageView access$getProgressRight$p(OneYuanProgressView oneYuanProgressView) {
        ImageView imageView = oneYuanProgressView.progressRight;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressRight");
        }
        return imageView;
    }

    public static final /* synthetic */ FrameLayout access$getProgressUpContainer$p(OneYuanProgressView oneYuanProgressView) {
        FrameLayout frameLayout = oneYuanProgressView.progressUpContainer;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressUpContainer");
        }
        return frameLayout;
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(C4334R.C4341layout.widget_one_yuan_progress, (ViewGroup) this, true);
        View findViewById = findViewById(C4334R.C4339id.fl_one_yuan_progress);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(R.id.fl_one_yuan_progress)");
        this.progressUpContainer = (FrameLayout) findViewById;
        View findViewById2 = findViewById(C4334R.C4339id.tv_one_yuan_progress);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(R.id.tv_one_yuan_progress)");
        this.progressUpInfo = (TextView) findViewById2;
        View findViewById3 = findViewById(C4334R.C4339id.iv_one_yuan_progress_bar);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(R.id.iv_one_yuan_progress_bar)");
        this.progressBar = (ImageView) findViewById3;
        View findViewById4 = findViewById(C4334R.C4339id.iv_one_yuan_progress_container);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(R.id.iv_one_yuan_progress_container)");
        this.progressContainer = (LinearLayout) findViewById4;
        View findViewById5 = findViewById(C4334R.C4339id.iv_one_yuan_progress_left);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(R.id.iv_one_yuan_progress_left)");
        this.progressLeft = (ImageView) findViewById5;
        View findViewById6 = findViewById(C4334R.C4339id.iv_one_yuan_progress_middle);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(R.id.iv_one_yuan_progress_middle)");
        this.progressMiddle = (ImageView) findViewById6;
        View findViewById7 = findViewById(C4334R.C4339id.iv_one_yuan_progress_right);
        Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(R.id.iv_one_yuan_progress_right)");
        this.progressRight = (ImageView) findViewById7;
        View findViewById8 = findViewById(C4334R.C4339id.tv_one_yuan_progress_trad_amount);
        Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(R.id.tv_one…uan_progress_trad_amount)");
        this.progressTradAmount = (TextView) findViewById8;
        View findViewById9 = findViewById(C4334R.C4339id.tv_one_yuan_progress_open_amount);
        Intrinsics.checkNotNullExpressionValue(findViewById9, "findViewById(R.id.tv_one…uan_progress_open_amount)");
        this.progressOpenAmount = (TextView) findViewById9;
    }

    public final void setAmount(int i, int i2) {
        int i3 = (int) ((i / i2) * 100);
        drawProgress(i3);
        setViewValue(i, i2, i3);
    }

    public final void drawProgress(final int i) {
        ImageView imageView = this.progressBar;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        }
        imageView.post(new Runnable() { // from class: com.seven.movie.community.mvp.ui.widget.OneYuanProgressView$drawProgress$1
            @Override // java.lang.Runnable
            public final void run() {
                if (OneYuanProgressView.access$getProgressBar$p(OneYuanProgressView.this) != null) {
                    int width = OneYuanProgressView.access$getProgressBar$p(OneYuanProgressView.this).getWidth();
                    int dip2px = ArmsUtils.dip2px(OneYuanProgressView.this.getContext(), 28.0f);
                    OneYuanProgressView.access$getProgressRight$p(OneYuanProgressView.this).measure(OneYuanProgressView.this.getWidth(), OneYuanProgressView.this.getHeight());
                    int measuredWidth = OneYuanProgressView.access$getProgressRight$p(OneYuanProgressView.this).getMeasuredWidth();
                    float f = (width - dip2px) - measuredWidth;
                    float f2 = f / 100.0f;
                    ViewGroup.LayoutParams layoutParams = OneYuanProgressView.access$getProgressMiddle$p(OneYuanProgressView.this).getLayoutParams();
                    if (layoutParams != null) {
                        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                        int i2 = i;
                        float f3 = (100 - i2) * f2;
                        if (f3 > f2) {
                            OneYuanProgressView.access$getProgressRight$p(OneYuanProgressView.this).setVisibility(0);
                            OneYuanProgressView.access$getProgressLeft$p(OneYuanProgressView.this).setVisibility(0);
                            f2 = f3;
                        } else if (i2 >= 100) {
                            OneYuanProgressView.access$getProgressRight$p(OneYuanProgressView.this).setVisibility(8);
                            OneYuanProgressView.access$getProgressLeft$p(OneYuanProgressView.this).setVisibility(8);
                            f2 = 0.0f;
                        } else {
                            OneYuanProgressView.access$getProgressRight$p(OneYuanProgressView.this).setVisibility(0);
                            OneYuanProgressView.access$getProgressLeft$p(OneYuanProgressView.this).setVisibility(0);
                        }
                        layoutParams2.width = (int) f2;
                        OneYuanProgressView.access$getProgressMiddle$p(OneYuanProgressView.this).setLayoutParams(layoutParams2);
                        float f4 = f - f2;
                        if (f2 == 0.0f) {
                            f4 += measuredWidth;
                        }
                        ViewGroup.LayoutParams layoutParams3 = OneYuanProgressView.access$getProgressUpContainer$p(OneYuanProgressView.this).getLayoutParams();
                        if (layoutParams3 != null) {
                            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                            layoutParams4.leftMargin = (int) f4;
                            OneYuanProgressView.access$getProgressUpContainer$p(OneYuanProgressView.this).setLayoutParams(layoutParams4);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                }
            }
        });
    }

    public final void setProgress(int i) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        ImageView imageView = this.progressBar;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        }
        imageView.measure(makeMeasureSpec, makeMeasureSpec2);
        ImageView imageView2 = this.progressBar;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        }
        int measuredWidth = imageView2.getMeasuredWidth();
        ImageView imageView3 = this.progressBar;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        }
        imageView3.getMeasuredHeight();
        int dip2px = ArmsUtils.dip2px(getContext(), 28.0f);
        ImageView imageView4 = this.progressRight;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressRight");
        }
        imageView4.measure(makeMeasureSpec, makeMeasureSpec2);
        ImageView imageView5 = this.progressRight;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressRight");
        }
        int measuredWidth2 = imageView5.getMeasuredWidth();
        ImageView imageView6 = this.progressRight;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressRight");
        }
        imageView6.getMeasuredHeight();
        int i2 = (measuredWidth - dip2px) - measuredWidth2;
        float f = i2;
        float f2 = f / 100.0f;
        ImageView imageView7 = this.progressMiddle;
        if (imageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressMiddle");
        }
        ViewGroup.LayoutParams layoutParams = imageView7.getLayoutParams();
        if (layoutParams != null) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            float f3 = (100 - i) * f2;
            if (f3 <= f2) {
                if (i >= 100) {
                    ImageView imageView8 = this.progressRight;
                    if (imageView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("progressRight");
                    }
                    imageView8.setVisibility(8);
                    ImageView imageView9 = this.progressLeft;
                    if (imageView9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("progressLeft");
                    }
                    imageView9.setVisibility(8);
                    f3 = 0.0f;
                } else {
                    ImageView imageView10 = this.progressRight;
                    if (imageView10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("progressRight");
                    }
                    imageView10.setVisibility(0);
                    ImageView imageView11 = this.progressLeft;
                    if (imageView11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("progressLeft");
                    }
                    imageView11.setVisibility(0);
                    f3 = f2;
                }
            }
            layoutParams2.width = (int) f3;
            ImageView imageView12 = this.progressMiddle;
            if (imageView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressMiddle");
            }
            imageView12.setLayoutParams(layoutParams2);
            float f4 = f - f3;
            if (f3 == 0.0f) {
                f4 += measuredWidth2;
            }
            Log.i("PB", "progressSize: " + f2 + ", totalWidth: " + i2 + ", middleIvWidth:" + f3 + ", puContainerX:" + f4 + ", pbWidth:" + measuredWidth + ", puWidth: " + dip2px + ", prWidth:" + measuredWidth2);
            FrameLayout frameLayout = this.progressUpContainer;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressUpContainer");
            }
            ViewGroup.LayoutParams layoutParams3 = frameLayout.getLayoutParams();
            if (layoutParams3 != null) {
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                layoutParams4.leftMargin = (int) f4;
                FrameLayout frameLayout2 = this.progressUpContainer;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressUpContainer");
                }
                frameLayout2.setLayoutParams(layoutParams4);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    }

    private final void setViewValue(int i, int i2, int i3) {
        TextView textView = this.progressTradAmount;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressTradAmount");
        }
        textView.setText(String.valueOf(i));
        TextView textView2 = this.progressOpenAmount;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressOpenAmount");
        }
        textView2.setText(String.valueOf(i2));
        TextView textView3 = this.progressUpInfo;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressUpInfo");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i3);
        sb.append('%');
        textView3.setText(sb.toString());
    }
}
