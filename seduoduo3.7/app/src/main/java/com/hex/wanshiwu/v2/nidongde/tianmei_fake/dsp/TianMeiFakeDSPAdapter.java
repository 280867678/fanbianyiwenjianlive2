package com.hex.wanshiwu.v2.nidongde.tianmei_fake.dsp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.donkingliang.labels.LabelsView;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.glide.tianmei_fake.TianMeiFakeImageUtil;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeVideo;
import com.hex.wanshiwu.v2.recharge.RechargeActivity;
import com.hex.wanshiwu.v2.widget.dsp.DSPDKPlayerView;
import com.hex.wanshiwu.util.GlideUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TianMeiFakeDSPAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.dsp.TianMeiFakeDSPAdapter */
/* loaded from: classes2.dex */
public final class TianMeiFakeDSPAdapter extends RecyclerView.Adapter<C4315VH> {
    @NotNull

    /* renamed from: c */
    public final Fragment f31382c;
    @NotNull

    /* renamed from: d */
    public final List<TianMeiFakeVideo> f31383d = new ArrayList();

    /* compiled from: TianMeiFakeDSPAdapter.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.dsp.TianMeiFakeDSPAdapter$VH */
    /* loaded from: classes2.dex */
    public static final class C4315VH extends RecyclerView.ViewHolder {
        @NotNull

        /* renamed from: a */
        public TextView f31384a;
        @NotNull

        /* renamed from: b */
        public ImageView f31385b;
        @NotNull

        /* renamed from: c */
        public DSPDKPlayerView f31386c;
        @NotNull

        /* renamed from: d */
        public FrameLayout f31387d;
        @NotNull

        /* renamed from: e */
        public ImageView f31388e;
        @NotNull

        /* renamed from: f */
        public final LabelsView f31389f;
        @NotNull

        /* renamed from: g */
        public final View f31390g;
        public int mPosition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4315VH(@NotNull View itemView) {
            super(itemView);
            Intrinsics.m3923c(itemView, "itemView");
            View findViewById = itemView.findViewById(R.id.dsp_dk_view);
            Intrinsics.m3926b(findViewById, "itemView.findViewById(R.id.dsp_dk_view)");
            this.f31386c = (DSPDKPlayerView) findViewById;
            View findViewById2 = this.f31386c.findViewById(R.id.tv_title);
            Intrinsics.m3926b(findViewById2, "mTikTokView.findViewById(R.id.tv_title)");
            this.f31384a = (TextView) findViewById2;
            View findViewById3 = this.f31386c.findViewById(R.id.iv_thumb);
            Intrinsics.m3926b(findViewById3, "mTikTokView.findViewById(R.id.iv_thumb)");
            this.f31385b = (ImageView) findViewById3;
            View findViewById4 = this.f31386c.findViewById(R.id.dsp_user_avatar);
            Intrinsics.m3926b(findViewById4, "mTikTokView.findViewById(R.id.dsp_user_avatar)");
            this.f31388e = (ImageView) findViewById4;
            this.f31388e.setVisibility(8);
            View findViewById5 = itemView.findViewById(R.id.container);
            Intrinsics.m3926b(findViewById5, "itemView.findViewById(R.id.container)");
            this.f31387d = (FrameLayout) findViewById5;
            View findViewById6 = this.f31386c.findViewById(R.id.dsp_tags_container);
            Intrinsics.m3926b(findViewById6, "mTikTokView.findViewById(R.id.dsp_tags_container)");
            this.f31389f = (LabelsView) findViewById6;
            this.f31389f.setVisibility(8);
            View findViewById7 = this.f31386c.findViewById(R.id.go_to_charge_vip_btn);
            Intrinsics.m3926b(findViewById7, "mTikTokView.findViewById(R.id.go_to_charge_vip_btn)");
            this.f31390g = findViewById7;
            itemView.setTag(this);
        }

        /* renamed from: a */
        public final void m11015a(int i) {
            this.mPosition = i;
        }

        @NotNull
        /* renamed from: b */
        public final FrameLayout m11014b() {
            return this.f31387d;
        }

        /* renamed from: c */
        public final int m11013c() {
            return this.mPosition;
        }

        @NotNull
        /* renamed from: d */
        public final ImageView m11012d() {
            return this.f31385b;
        }

        @NotNull
        /* renamed from: e */
        public final DSPDKPlayerView m11011e() {
            return this.f31386c;
        }

        @NotNull
        /* renamed from: f */
        public final TextView m11010f() {
            return this.f31384a;
        }

        @NotNull
        /* renamed from: a */
        public final View m11016a() {
            return this.f31390g;
        }
    }

    public TianMeiFakeDSPAdapter(@NotNull Fragment fragment) {
        Intrinsics.m3923c(fragment, "fragment");
        this.f31382c = fragment;
    }

    /* renamed from: a */
    public void mo8886b(@NotNull C4315VH holder, int i) {
        Intrinsics.m3923c(holder, "holder");
        TianMeiFakeVideo tianMeiFakeVideo = this.f31383d.get(i);
        GlideUtil.m14701a(this.f31382c, AppConst.XiongMaoConfig.f28967p, holder.m11012d(), TianMeiFakeImageUtil.m14541a(tianMeiFakeVideo.getImage()));
        holder.m11010f().setText(tianMeiFakeVideo.getTitle());
        holder.m11015a(i);
        holder.m11016a().setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.C.a.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TianMeiFakeDSPAdapter.m11020a(TianMeiFakeDSPAdapter.this, view);
            }
        });
    }

    @NotNull
    /* renamed from: f */
    public final List<TianMeiFakeVideo> m11017f() {
        return this.f31383d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: b  reason: avoid collision after fix types in other method */
    public C4315VH mo8887b(@NotNull ViewGroup parent, int i) {
        Intrinsics.m3923c(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.dsp_dk_item_video, parent, false);
        Intrinsics.m3926b(inflate, "from(parent.context).inflate(R.layout.dsp_dk_item_video, parent, false)");
        return new C4315VH(inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public int mo8888b() {
        return this.f31383d.size();
    }

    /* renamed from: b */
    public final void m11018b(@NotNull List<TianMeiFakeVideo> data) {
        Intrinsics.m3923c(data, "data");
        this.f31383d.clear();
        this.f31383d.addAll(data);
        m37425e();
    }

    /* renamed from: a */
    public static final void m11020a(TianMeiFakeDSPAdapter this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        RechargeActivity.Companion companion = RechargeActivity.Companion;
        FragmentActivity Ca = this$0.f31382c.m38814Ca();
        Intrinsics.m3926b(Ca, "fragment.requireActivity()");
        this$0.f31382c.m38757b(companion.m9119a(Ca));
    }

    /* renamed from: a */
    public final void m11019a(@NotNull List<TianMeiFakeVideo> data) {
        Intrinsics.m3923c(data, "data");
        int size = this.f31383d.size();
        this.f31383d.addAll(data);
        m37433b(size, this.f31383d.size());
    }
}
