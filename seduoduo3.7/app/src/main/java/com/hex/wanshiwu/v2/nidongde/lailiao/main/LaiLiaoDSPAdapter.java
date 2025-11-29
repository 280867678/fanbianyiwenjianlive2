package com.hex.wanshiwu.v2.nidongde.lailiao.main;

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
import com.hex.wanshiwu.v2.nidongde.lailiao.api.model.LaiLiaoVideo;
import com.hex.wanshiwu.v2.recharge.RechargeActivity;
import com.hex.wanshiwu.v2.widget.dsp.DSPDKPlayerView;
import com.hex.wanshiwu.util.GlideUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsJVM;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p246n.p248b.C2056f;

/* compiled from: LaiLiaoDSPAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.main.LaiLiaoDSPAdapter */
/* loaded from: classes2.dex */
public final class LaiLiaoDSPAdapter extends RecyclerView.Adapter<C4286VH> {
    @NotNull

    /* renamed from: c */
    public final Fragment f30373c;
    @NotNull

    /* renamed from: d */
    public final DSPAdapterClickListener f30374d;
    @NotNull

    /* renamed from: e */
    public final List<LaiLiaoVideo> f30375e = new ArrayList();

    /* compiled from: LaiLiaoDSPAdapter.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.main.LaiLiaoDSPAdapter$DSPAdapterClickListener */
    /* loaded from: classes2.dex */
    public interface DSPAdapterClickListener {
        /* renamed from: a */
        void mo12719a(@NotNull Object obj);
    }

    /* compiled from: LaiLiaoDSPAdapter.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.main.LaiLiaoDSPAdapter$VH */
    /* loaded from: classes2.dex */
    public static final class C4286VH extends RecyclerView.ViewHolder {
        @NotNull

        /* renamed from: a */
        public TextView f30376a;
        @NotNull

        /* renamed from: b */
        public ImageView f30377b;
        @NotNull

        /* renamed from: c */
        public DSPDKPlayerView f30378c;
        @NotNull

        /* renamed from: d */
        public FrameLayout f30379d;
        @NotNull

        /* renamed from: e */
        public ImageView f30380e;
        @NotNull

        /* renamed from: f */
        public final LabelsView f30381f;
        @NotNull

        /* renamed from: g */
        public final View f30382g;
        @NotNull

        /* renamed from: h */
        public final View f30383h;
        public int mPosition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4286VH(@NotNull View itemView) {
            super(itemView);
            Intrinsics.m3923c(itemView, "itemView");
            View findViewById = itemView.findViewById(R.id.dsp_dk_view);
            Intrinsics.m3926b(findViewById, "itemView.findViewById(R.id.dsp_dk_view)");
            this.f30378c = (DSPDKPlayerView) findViewById;
            View findViewById2 = this.f30378c.findViewById(R.id.tv_title);
            Intrinsics.m3926b(findViewById2, "mTikTokView.findViewById(R.id.tv_title)");
            this.f30376a = (TextView) findViewById2;
            View findViewById3 = this.f30378c.findViewById(R.id.iv_thumb);
            Intrinsics.m3926b(findViewById3, "mTikTokView.findViewById(R.id.iv_thumb)");
            this.f30377b = (ImageView) findViewById3;
            View findViewById4 = this.f30378c.findViewById(R.id.dsp_user_avatar);
            Intrinsics.m3926b(findViewById4, "mTikTokView.findViewById(R.id.dsp_user_avatar)");
            this.f30380e = (ImageView) findViewById4;
            View findViewById5 = itemView.findViewById(R.id.container);
            Intrinsics.m3926b(findViewById5, "itemView.findViewById(R.id.container)");
            this.f30379d = (FrameLayout) findViewById5;
            View findViewById6 = this.f30378c.findViewById(R.id.dsp_tags_container);
            Intrinsics.m3926b(findViewById6, "mTikTokView.findViewById(R.id.dsp_tags_container)");
            this.f30381f = (LabelsView) findViewById6;
            View findViewById7 = this.f30378c.findViewById(R.id.go_to_charge_vip_btn);
            Intrinsics.m3926b(findViewById7, "mTikTokView.findViewById(R.id.go_to_charge_vip_btn)");
            this.f30382g = findViewById7;
            View findViewById8 = this.f30378c.findViewById(R.id.dsp_see_long_video_btn);
            Intrinsics.m3926b(findViewById8, "mTikTokView.findViewById(R.id.dsp_see_long_video_btn)");
            this.f30383h = findViewById8;
            itemView.setTag(this);
        }

        /* renamed from: a */
        public final void m12740a(int i) {
            this.mPosition = i;
        }

        @NotNull
        /* renamed from: b */
        public final LabelsView m12739b() {
            return this.f30381f;
        }

        @NotNull
        /* renamed from: c */
        public final View m12738c() {
            return this.f30382g;
        }

        @NotNull
        /* renamed from: d */
        public final FrameLayout m12737d() {
            return this.f30379d;
        }

        /* renamed from: e */
        public final int m12736e() {
            return this.mPosition;
        }

        @NotNull
        /* renamed from: f */
        public final ImageView m12735f() {
            return this.f30377b;
        }

        @NotNull
        /* renamed from: g */
        public final DSPDKPlayerView m12734g() {
            return this.f30378c;
        }

        @NotNull
        /* renamed from: h */
        public final TextView m12733h() {
            return this.f30376a;
        }

        @NotNull
        /* renamed from: a */
        public final ImageView m12741a() {
            return this.f30380e;
        }
    }

    public LaiLiaoDSPAdapter(@NotNull Fragment fragment, @NotNull DSPAdapterClickListener adapterClickListener) {
        Intrinsics.m3923c(fragment, "fragment");
        Intrinsics.m3923c(adapterClickListener, "adapterClickListener");
        this.f30373c = fragment;
        this.f30374d = adapterClickListener;
    }

    /* renamed from: a */
    public void mo8886b(@NotNull C4286VH holder, int i) {
        Intrinsics.m3923c(holder, "holder");
        LaiLiaoVideo laiLiaoVideo = this.f30375e.get(i);
        GlideUtil.m14701a(this.f30373c, AppConst.XiongMaoConfig.f28967p, holder.m12735f(), laiLiaoVideo.getThumb());
        holder.m12733h().setText(laiLiaoVideo.getTitle());
        holder.m12740a(i);
        holder.m12741a().setVisibility(4);
        if (laiLiaoVideo.getClassname() != null) {
            holder.m12739b().setVisibility(0);
            LabelsView b = holder.m12739b();
            b.m31649a(CollectionsJVM.m4215a(laiLiaoVideo.getClassname()), C2056f.f8133a);
            b.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.n.b.a
                @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
                /* renamed from: a */
                public final void mo31641a(TextView textView, Object obj, int i2) {
                    LaiLiaoDSPAdapter.m12745a(LaiLiaoDSPAdapter.this, textView, obj, i2);
                }
            });
        } else {
            holder.m12739b().setVisibility(4);
        }
        holder.m12738c().setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.n.b.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LaiLiaoDSPAdapter.m12746a(LaiLiaoDSPAdapter.this, view);
            }
        });
    }

    @NotNull
    /* renamed from: f */
    public final List<LaiLiaoVideo> m12742f() {
        return this.f30375e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: b  reason: avoid collision after fix types in other method */
    public C4286VH mo8887b(@NotNull ViewGroup parent, int i) {
        Intrinsics.m3923c(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.dsp_dk_item_video, parent, false);
        Intrinsics.m3926b(inflate, "from(parent.context).inflate(R.layout.dsp_dk_item_video, parent, false)");
        return new C4286VH(inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public int mo8888b() {
        return this.f30375e.size();
    }

    /* renamed from: b */
    public final void m12743b(@NotNull List<LaiLiaoVideo> data) {
        Intrinsics.m3923c(data, "data");
        this.f30375e.clear();
        this.f30375e.addAll(data);
        m37425e();
    }

    /* renamed from: a */
    public static final CharSequence m12748a(TextView textView, int i, String str) {
        return Intrinsics.m3930a("#", (Object) str);
    }

    /* renamed from: a */
    public static final void m12745a(LaiLiaoDSPAdapter this$0, TextView textView, Object data, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        DSPAdapterClickListener dSPAdapterClickListener = this$0.f30374d;
        Intrinsics.m3926b(data, "data");
        dSPAdapterClickListener.mo12719a(data);
    }

    /* renamed from: a */
    public static final void m12746a(LaiLiaoDSPAdapter this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        RechargeActivity.Companion companion = RechargeActivity.Companion;
        FragmentActivity Ca = this$0.f30373c.m38814Ca();
        Intrinsics.m3926b(Ca, "fragment.requireActivity()");
        this$0.f30373c.m38757b(companion.m9119a(Ca));
    }

    /* renamed from: a */
    public final void m12744a(@NotNull List<LaiLiaoVideo> data) {
        Intrinsics.m3923c(data, "data");
        int size = this.f30375e.size();
        this.f30375e.addAll(data);
        m37433b(size, this.f30375e.size());
    }
}
