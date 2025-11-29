package com.niming.weipa.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.niming.weipa.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiamondLabelView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, d2 = {"Lcom/niming/weipa/widget/DiamondLabelView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "setDiamond", "", "diamond", "is_free", "", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class DiamondLabelView extends FrameLayout {
    private HashMap o0;

    @JvmOverloads
    public DiamondLabelView(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public DiamondLabelView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ DiamondLabelView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public View a(int i) {
        if (this.o0 == null) {
            this.o0 = new HashMap();
        }
        View view = (View) this.o0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.o0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.o0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final void a(int i, boolean z) {
        if (z) {
            TextView tvCoinNum = (TextView) a(R.id.tvCoinNum);
            Intrinsics.checkExpressionValueIsNotNull(tvCoinNum, "tvCoinNum");
            tvCoinNum.setText("免费");
            ((LinearLayout) a(R.id.llDiamondContainer2)).setBackgroundResource(com.wechat.zeroone_twenty_five_0125.R.drawable.shape_231_35_29_r8);
            LinearLayout llDiamondContainer2 = (LinearLayout) a(R.id.llDiamondContainer2);
            Intrinsics.checkExpressionValueIsNotNull(llDiamondContainer2, "llDiamondContainer2");
            llDiamondContainer2.setVisibility(0);
        } else if (i > 0) {
            ((LinearLayout) a(R.id.llDiamondContainer2)).setBackgroundResource(com.wechat.zeroone_twenty_five_0125.R.drawable.shape_73_66_230_r8);
            LinearLayout llDiamondContainer22 = (LinearLayout) a(R.id.llDiamondContainer2);
            Intrinsics.checkExpressionValueIsNotNull(llDiamondContainer22, "llDiamondContainer2");
            llDiamondContainer22.setVisibility(0);
            TextView tvCoinNum2 = (TextView) a(R.id.tvCoinNum);
            Intrinsics.checkExpressionValueIsNotNull(tvCoinNum2, "tvCoinNum");
            tvCoinNum2.setText(i + "钻石");
        } else {
            LinearLayout llDiamondContainer23 = (LinearLayout) a(R.id.llDiamondContainer2);
            Intrinsics.checkExpressionValueIsNotNull(llDiamondContainer23, "llDiamondContainer2");
            llDiamondContainer23.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DiamondLabelView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        LayoutInflater.from(context).inflate(com.wechat.zeroone_twenty_five_0125.R.layout.view_diamond_label, (ViewGroup) this, true);
    }
}
