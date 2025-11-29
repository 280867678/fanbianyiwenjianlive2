package com.hex.wanshiwu.v2.nidongde.p361ks.dsp.play;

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
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSUser;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSVideo;
import com.hex.wanshiwu.v2.recharge.RechargeActivity;
import com.hex.wanshiwu.v2.widget.dsp.DSPDKPlayerView;
import com.hex.wanshiwu.util.GlideUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p237m.p238a.p239a.C1992f;

/* compiled from: KSDSPAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.dsp.play.KSDSPAdapter */
/* loaded from: classes2.dex */
public final class KSDSPAdapter extends RecyclerView.Adapter<C4282VH> {
    @NotNull

    /* renamed from: c */
    public final Fragment f30177c;
    @NotNull

    /* renamed from: d */
    public final DSPAdapterClickListener f30178d;
    @NotNull

    /* renamed from: e */
    public final List<KSVideo> f30179e = new ArrayList();

    /* compiled from: KSDSPAdapter.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ks.dsp.play.KSDSPAdapter$DSPAdapterClickListener */
    /* loaded from: classes2.dex */
    public interface DSPAdapterClickListener {
        /* renamed from: a */
        void mo13000a(@NotNull Object obj);

        /* renamed from: b */
        void mo12995b(@NotNull Object obj);

        /* renamed from: c */
        void mo12992c(@NotNull Object obj);
    }

    /* compiled from: KSDSPAdapter.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.ks.dsp.play.KSDSPAdapter$VH */
    /* loaded from: classes2.dex */
    public static final class C4282VH extends RecyclerView.ViewHolder {
        @NotNull

        /* renamed from: a */
        public TextView f30180a;
        @NotNull

        /* renamed from: b */
        public ImageView f30181b;
        @NotNull

        /* renamed from: c */
        public DSPDKPlayerView f30182c;
        @NotNull

        /* renamed from: d */
        public FrameLayout f30183d;
        @NotNull

        /* renamed from: e */
        public ImageView f30184e;
        @NotNull

        /* renamed from: f */
        public final LabelsView f30185f;
        @NotNull

        /* renamed from: g */
        public final View f30186g;
        @NotNull

        /* renamed from: h */
        public final View f30187h;
        public int mPosition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4282VH(@NotNull View itemView) {
            super(itemView);
            Intrinsics.m3923c(itemView, "itemView");
            View findViewById = itemView.findViewById(R.id.dsp_dk_view);
            Intrinsics.m3926b(findViewById, "itemView.findViewById(R.id.dsp_dk_view)");
            this.f30182c = (DSPDKPlayerView) findViewById;
            View findViewById2 = this.f30182c.findViewById(R.id.tv_title);
            Intrinsics.m3926b(findViewById2, "mTikTokView.findViewById(R.id.tv_title)");
            this.f30180a = (TextView) findViewById2;
            View findViewById3 = this.f30182c.findViewById(R.id.iv_thumb);
            Intrinsics.m3926b(findViewById3, "mTikTokView.findViewById(R.id.iv_thumb)");
            this.f30181b = (ImageView) findViewById3;
            View findViewById4 = this.f30182c.findViewById(R.id.dsp_user_avatar);
            Intrinsics.m3926b(findViewById4, "mTikTokView.findViewById(R.id.dsp_user_avatar)");
            this.f30184e = (ImageView) findViewById4;
            View findViewById5 = itemView.findViewById(R.id.container);
            Intrinsics.m3926b(findViewById5, "itemView.findViewById(R.id.container)");
            this.f30183d = (FrameLayout) findViewById5;
            View findViewById6 = this.f30182c.findViewById(R.id.dsp_tags_container);
            Intrinsics.m3926b(findViewById6, "mTikTokView.findViewById(R.id.dsp_tags_container)");
            this.f30185f = (LabelsView) findViewById6;
            View findViewById7 = this.f30182c.findViewById(R.id.go_to_charge_vip_btn);
            Intrinsics.m3926b(findViewById7, "mTikTokView.findViewById(R.id.go_to_charge_vip_btn)");
            this.f30186g = findViewById7;
            View findViewById8 = this.f30182c.findViewById(R.id.dsp_see_long_video_btn);
            Intrinsics.m3926b(findViewById8, "mTikTokView.findViewById(R.id.dsp_see_long_video_btn)");
            this.f30187h = findViewById8;
            itemView.setTag(this);
        }

        /* renamed from: a */
        public final void m13022a(int i) {
            this.mPosition = i;
        }

        @NotNull
        /* renamed from: b */
        public final LabelsView m13021b() {
            return this.f30185f;
        }

        @NotNull
        /* renamed from: c */
        public final View m13020c() {
            return this.f30186g;
        }

        @NotNull
        /* renamed from: d */
        public final FrameLayout m13019d() {
            return this.f30183d;
        }

        /* renamed from: e */
        public final int m13018e() {
            return this.mPosition;
        }

        @NotNull
        /* renamed from: f */
        public final ImageView m13017f() {
            return this.f30181b;
        }

        @NotNull
        /* renamed from: g */
        public final DSPDKPlayerView m13016g() {
            return this.f30182c;
        }

        @NotNull
        /* renamed from: h */
        public final TextView m13015h() {
            return this.f30180a;
        }

        @NotNull
        /* renamed from: i */
        public final View m13014i() {
            return this.f30187h;
        }

        @NotNull
        /* renamed from: a */
        public final ImageView m13023a() {
            return this.f30184e;
        }
    }

    public KSDSPAdapter(@NotNull Fragment fragment, @NotNull DSPAdapterClickListener adapterClickListener) {
        Intrinsics.m3923c(fragment, "fragment");
        Intrinsics.m3923c(adapterClickListener, "adapterClickListener");
        this.f30177c = fragment;
        this.f30178d = adapterClickListener;
    }

    /* renamed from: a */
    public void mo8886b(@NotNull C4282VH holder, int i) {
        Intrinsics.m3923c(holder, "holder");
        final KSVideo kSVideo = this.f30179e.get(i);
        holder.m13014i().setVisibility(kSVideo.getHasLongVideo() ? 0 : 4);
        holder.m13014i().setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.m.a.a.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KSDSPAdapter.m13028a(KSDSPAdapter.this, kSVideo, view);
            }
        });
        GlideUtil.m14701a(this.f30177c, AppConst.XiongMaoConfig.f28967p, holder.m13017f(), Intrinsics.m3930a("KS_IMG:", (Object) kSVideo.getThumbImg()));
        holder.m13015h().setText(kSVideo.getTitle());
        holder.m13022a(i);
        KSUser user = kSVideo.getUser();
        if (user != null) {
            ImageView a = holder.m13023a();
            GlideUtil.m14701a(this.f30177c, AppConst.XiongMaoConfig.f28967p, a, Intrinsics.m3930a("KS_IMG:", (Object) user.getThumb()));
            a.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.m.a.a.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KSDSPAdapter.m13026b(KSDSPAdapter.this, kSVideo, view);
                }
            });
        }
        LabelsView b = holder.m13021b();
        b.m31649a(kSVideo.getTags(), C1992f.f8062a);
        b.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.m.a.a.d
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i2) {
                KSDSPAdapter.m13029a(KSDSPAdapter.this, textView, obj, i2);
            }
        });
        holder.m13020c().setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.m.a.a.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KSDSPAdapter.m13030a(KSDSPAdapter.this, view);
            }
        });
    }

    @NotNull
    /* renamed from: f */
    public final List<KSVideo> m13024f() {
        return this.f30179e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: b  reason: avoid collision after fix types in other method */
    public C4282VH mo8887b(@NotNull ViewGroup parent, int i) {
        Intrinsics.m3923c(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.dsp_dk_item_video, parent, false);
        Intrinsics.m3926b(inflate, "from(parent.context).inflate(R.layout.dsp_dk_item_video, parent, false)");
        return new C4282VH(inflate);
    }

    /* renamed from: b */
    public static final void m13026b(KSDSPAdapter this$0, KSVideo item, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(item, "$item");
        this$0.f30178d.mo12995b(item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public int mo8888b() {
        return this.f30179e.size();
    }

    /* renamed from: b */
    public final void m13025b(@NotNull List<KSVideo> data) {
        Intrinsics.m3923c(data, "data");
        this.f30179e.clear();
        this.f30179e.addAll(data);
        m37425e();
    }

    /* renamed from: a */
    public static final void m13028a(KSDSPAdapter this$0, KSVideo item, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(item, "$item");
        this$0.f30178d.mo12992c(item);
    }

    /* renamed from: a */
    public static final CharSequence m13032a(TextView textView, int i, String str) {
        return Intrinsics.m3930a("#", (Object) str);
    }

    /* renamed from: a */
    public static final void m13029a(KSDSPAdapter this$0, TextView textView, Object data, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        DSPAdapterClickListener dSPAdapterClickListener = this$0.f30178d;
        Intrinsics.m3926b(data, "data");
        dSPAdapterClickListener.mo13000a(data);
    }

    /* renamed from: a */
    public static final void m13030a(KSDSPAdapter this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        RechargeActivity.Companion companion = RechargeActivity.Companion;
        FragmentActivity Ca = this$0.f30177c.m38814Ca();
        Intrinsics.m3926b(Ca, "fragment.requireActivity()");
        this$0.f30177c.m38757b(companion.m9119a(Ca));
    }

    /* renamed from: a */
    public final void m13027a(@NotNull List<KSVideo> data) {
        Intrinsics.m3923c(data, "data");
        int size = this.f30179e.size();
        this.f30179e.addAll(data);
        m37433b(size, this.f30179e.size());
    }
}
