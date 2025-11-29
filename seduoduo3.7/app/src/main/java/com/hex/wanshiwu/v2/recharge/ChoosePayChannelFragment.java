package com.hex.wanshiwu.v2.recharge;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.aiyouni.sdd67.R;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.hex.wanshiwu.v2.core.utils.SizeUtil;
import com.hex.wanshiwu.v2.recharge.model.PayChannel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ChoosePayChannelFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.recharge.ChoosePayChannelFragment */
/* loaded from: classes2.dex */
public final class ChoosePayChannelFragment extends BottomSheetDialogFragment {
    @NotNull

    /* renamed from: sa */
    public static final Companion f32220sa = new Companion(null);
    @Nullable

    /* renamed from: ta */
    public ArrayList<PayChannel> f32221ta;
    @Nullable

    /* renamed from: ua */
    public OnPayChannelChooseListener f32222ua;
    @NotNull

    /* renamed from: va */
    public final String f32223va;

    /* compiled from: ChoosePayChannelFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.recharge.ChoosePayChannelFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final ChoosePayChannelFragment m9142a(@NotNull ArrayList<PayChannel> payChannels) {
            Intrinsics.m3923c(payChannels, "payChannels");
            ChoosePayChannelFragment choosePayChannelFragment = new ChoosePayChannelFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("PAY_CHANNELS_KEY", payChannels);
            choosePayChannelFragment.m38703m(bundle);
            return choosePayChannelFragment;
        }
    }

    /* compiled from: ChoosePayChannelFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.recharge.ChoosePayChannelFragment$OnPayChannelChooseListener */
    /* loaded from: classes2.dex */
    public interface OnPayChannelChooseListener {
        void onSelectPayChannel(int i);
    }

    public ChoosePayChannelFragment() {
        String simpleName = ChoosePayChannelFragment.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "ChoosePayChannelFragment::class.java.simpleName");
        this.f32223va = simpleName;
    }

    /* renamed from: Pa */
    public final LinearLayout m9147Pa() {
        LinearLayout linearLayout = new LinearLayout(m38707l());
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        linearLayout.addView(m9146Qa());
        return linearLayout;
    }

    /* renamed from: Qa */
    public final TextView m9146Qa() {
        TextView textView = new TextView(m38707l());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int a = (int) SizeUtil.m14511a(12.0f);
        layoutParams.setMargins((int) SizeUtil.m14511a(16.0f), a, 0, a);
        textView.setLayoutParams(layoutParams);
        textView.setText("请选择支付渠道");
        textView.setTextSize(14.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        return textView;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    /* renamed from: a */
    public View mo9145a(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        int i;
        TextView textView;
        Intrinsics.m3923c(inflater, "inflater");
        LinearLayout Pa = m9147Pa();
        ArrayList<PayChannel> arrayList = this.f32221ta;
        if (arrayList != null) {
            Intrinsics.m3934a(arrayList);
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = arrayList.iterator();
            while (true) {
                boolean z = true;
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                PayChannel payChannel = (PayChannel) next;
                if (payChannel.m9079a() == 3 || WXPlatformRechargeUtil.m9081b(payChannel.m9079a())) {
                    z = false;
                }
                if (z) {
                    arrayList2.add(next);
                }
            }
            ArrayList<PayChannel> arrayList3 = this.f32221ta;
            Intrinsics.m3934a(arrayList3);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : arrayList3) {
                if (WXPlatformRechargeUtil.m9081b(((PayChannel) obj).m9079a())) {
                    arrayList4.add(obj);
                }
            }
            ArrayList<PayChannel> arrayList5 = this.f32221ta;
            Intrinsics.m3934a(arrayList5);
            ArrayList<PayChannel> arrayList6 = new ArrayList();
            for (Object obj2 : arrayList5) {
                if (((PayChannel) obj2).m9079a() == 3) {
                    arrayList6.add(obj2);
                }
            }
            int i2 = 0;
            for (Object obj3 : arrayList2) {
                int i3 = i2 + 1;
                if (i2 >= 0) {
                    Pa.addView(m9143a(Intrinsics.m3930a("支付宝渠道", (Object) Integer.valueOf(i3)), R.drawable.icon_alipay, ((PayChannel) obj3).m9079a()));
                    i2 = i3;
                } else {
                    CollectionsKt__CollectionsKt.m4206c();
                    throw null;
                }
            }
            for (Object obj4 : arrayList4) {
                int i4 = i + 1;
                if (i >= 0) {
                    Pa.addView(m9143a(Intrinsics.m3930a("微信渠道", (Object) Integer.valueOf(i4)), R.drawable.icon_wechatpay, ((PayChannel) obj4).m9079a()));
                    i = i4;
                } else {
                    CollectionsKt__CollectionsKt.m4206c();
                    throw null;
                }
            }
            for (PayChannel payChannel2 : arrayList6) {
                if (payChannel2.m9079a() == 3) {
                    textView = m9143a("激活码支付", R.drawable.timg, payChannel2.m9079a());
                } else {
                    textView = m9143a("激活码支付", R.drawable.timg, payChannel2.m9079a());
                }
                Pa.addView(textView);
            }
        }
        return Pa;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /* renamed from: c */
    public void mo362c(@Nullable Bundle bundle) {
        super.mo362c(bundle);
        this.f32221ta = m38812Da().getParcelableArrayList("PAY_CHANNELS_KEY");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /* renamed from: ma */
    public void mo9091ma() {
        this.f32222ua = null;
        super.mo9091ma();
    }

    /* renamed from: a */
    public final TextView m9143a(String str, int i, final int i2) {
        TextView textView = new TextView(m38707l());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int a = (int) SizeUtil.m14511a(16.0f);
        layoutParams.setMargins(a, 0, 0, a);
        textView.setLayoutParams(layoutParams);
        textView.setText(str);
        textView.setTextSize(16.0f);
        textView.setGravity(16);
        Drawable c = ContextCompat.m40140c(m38810Ea(), i);
        Intrinsics.m3934a(c);
        Intrinsics.m3926b(c, "getDrawable(requireContext(), leftIconID)!!");
        c.setBounds(0, 0, (int) SizeUtil.m14511a(26.0f), (int) SizeUtil.m14511a(26.0f));
        textView.setCompoundDrawablePadding((int) SizeUtil.m14511a(8.0f));
        textView.setCompoundDrawables(c, null, null, null);
        textView.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.d.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChoosePayChannelFragment.m9144a(ChoosePayChannelFragment.this, i2, view);
            }
        });
        return textView;
    }

    /* renamed from: a */
    public static final void m9144a(ChoosePayChannelFragment this$0, int i, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.mo21427Ja();
        OnPayChannelChooseListener onPayChannelChooseListener = this$0.f32222ua;
        if (onPayChannelChooseListener != null) {
            onPayChannelChooseListener.onSelectPayChannel(i);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /* renamed from: a */
    public void mo9105a(@NotNull Context context) {
        Intrinsics.m3923c(context, "context");
        super.mo9105a(context);
        if (context instanceof OnPayChannelChooseListener) {
            this.f32222ua = (OnPayChannelChooseListener) context;
        }
    }
}
