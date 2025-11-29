package com.niming.weipa.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.niming.weipa.C5205R;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiamondLabelView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, m3940d2 = {"Lcom/niming/weipa/widget/DiamondLabelView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "setDiamond", "", "diamond", "is_free", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class DiamondLabelView extends FrameLayout {

    /* renamed from: a */
    private HashMap f32829a;

    @JvmOverloads
    public DiamondLabelView(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public DiamondLabelView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    /* renamed from: a */
    public View m6322a(int i) {
        if (this.f32829a == null) {
            this.f32829a = new HashMap();
        }
        View view = (View) this.f32829a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f32829a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m6323a() {
        HashMap hashMap = this.f32829a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @JvmOverloads
    public /* synthetic */ DiamondLabelView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DiamondLabelView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        LayoutInflater.from(context).inflate(R.layout.view_diamond_label, (ViewGroup) this, true);
    }

    /* renamed from: a */
    public final void m6321a(int i, boolean z) {
        if (z) {
            TextView tvCoinNum = (TextView) m6322a(C5205R.C5207id.tvCoinNum);
            Intrinsics.checkExpressionValueIsNotNull(tvCoinNum, "tvCoinNum");
            tvCoinNum.setText("免费");
            ((LinearLayout) m6322a(C5205R.C5207id.llDiamondContainer2)).setBackgroundResource(R.drawable.shape_231_35_29_r8);
            LinearLayout llDiamondContainer2 = (LinearLayout) m6322a(C5205R.C5207id.llDiamondContainer2);
            Intrinsics.checkExpressionValueIsNotNull(llDiamondContainer2, "llDiamondContainer2");
            llDiamondContainer2.setVisibility(0);
        } else if (i > 0) {
            ((LinearLayout) m6322a(C5205R.C5207id.llDiamondContainer2)).setBackgroundResource(R.drawable.shape_73_66_230_r8);
            LinearLayout llDiamondContainer22 = (LinearLayout) m6322a(C5205R.C5207id.llDiamondContainer2);
            Intrinsics.checkExpressionValueIsNotNull(llDiamondContainer22, "llDiamondContainer2");
            llDiamondContainer22.setVisibility(0);
            TextView tvCoinNum2 = (TextView) m6322a(C5205R.C5207id.tvCoinNum);
            Intrinsics.checkExpressionValueIsNotNull(tvCoinNum2, "tvCoinNum");
            tvCoinNum2.setText(i + "钻石");
        } else {
            LinearLayout llDiamondContainer23 = (LinearLayout) m6322a(C5205R.C5207id.llDiamondContainer2);
            Intrinsics.checkExpressionValueIsNotNull(llDiamondContainer23, "llDiamondContainer2");
            llDiamondContainer23.setVisibility(8);
        }
    }
}
