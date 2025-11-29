package com.hex.wanshiwu.v2.main.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aiyouni.sdd67.R;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import us.ljj.vip01.C5413R;

/* compiled from: VipStatusView.kt */
/* renamed from: com.hex.wanshiwu.v2.main.view.VipStatusView */
/* loaded from: classes2.dex */
public final class VipStatusView extends ConstraintLayout {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VipStatusView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.m3923c(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VipStatusView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m3923c(context, "context");
    }

    public /* synthetic */ VipStatusView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: a */
    public final void m14380a(boolean z, @NotNull String expiredTimeShowContent) {
        Intrinsics.m3923c(expiredTimeShowContent, "expiredTimeShowContent");
        ((TextView) findViewById(C5413R.C5417id.vipStatusInfo)).setText(z ? R.string.vip_tips : R.string.none_vip_tips);
        ((TextView) findViewById(C5413R.C5417id.vipChargeBtn)).setText(z ? "会员续费" : "开通会员");
        ((TextView) findViewById(C5413R.C5417id.vipStatusTime)).setText(expiredTimeShowContent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VipStatusView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.m3923c(context, "context");
        ViewGroup.inflate(context, R.layout.vip_status_content_view, this);
    }
}
