package com.hex.wanshiwu.v2.recharge;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aiyouni.sdd67.R;
import com.hex.entity.PayParam;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import us.ljj.vip01.C5413R;

/* compiled from: RechargeTypeView.kt */
/* renamed from: com.hex.wanshiwu.v2.recharge.RechargeTypeView */
/* loaded from: classes2.dex */
public final class RechargeTypeView extends ConstraintLayout {
    @Nullable

    /* renamed from: y */
    public PayParam f32261y;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RechargeTypeView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.m3923c(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RechargeTypeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m3923c(context, "context");
    }

    public /* synthetic */ RechargeTypeView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Nullable
    public final PayParam getModel() {
        return this.f32261y;
    }

    public final void setModel(@Nullable PayParam payParam) {
        this.f32261y = payParam;
    }

    public final void setRechargeTypeModel(@NotNull PayParam model) {
        Intrinsics.m3923c(model, "model");
        this.f32261y = model;
        ((TextView) findViewById(C5413R.C5417id.recharge_type)).setText(model.memo);
        ((TextView) findViewById(C5413R.C5417id.vip_current_price)).setText(Intrinsics.m3930a("¥", (Object) Integer.valueOf(model.price)));
        ((TextView) findViewById(C5413R.C5417id.vip_original_price)).setText(Intrinsics.m3930a("原价 ¥", (Object) Integer.valueOf(model.originalPrice)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RechargeTypeView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.m3923c(context, "context");
        ViewGroup.inflate(context, R.layout.recharge_type_view, this);
        ((TextView) findViewById(C5413R.C5417id.vip_original_price)).getPaint().setFlags(17);
    }
}
