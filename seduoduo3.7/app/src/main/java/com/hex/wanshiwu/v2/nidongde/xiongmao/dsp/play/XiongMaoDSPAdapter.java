package com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.play;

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
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoTag;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import com.hex.wanshiwu.v2.nidongde.xiongmao.util.XiongMaoImgUtil;
import com.hex.wanshiwu.v2.recharge.RechargeActivity;
import com.hex.wanshiwu.v2.widget.dsp.DSPDKPlayerView;
import com.hex.wanshiwu.util.GlideUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p142N.p149b.p150a.C1449b;

/* compiled from: XiongMaoDSPAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.play.XiongMaoDSPAdapter */
/* loaded from: classes2.dex */
public final class XiongMaoDSPAdapter extends RecyclerView.Adapter<C4338VH> {
    @NotNull

    /* renamed from: c */
    public final Fragment f31932c;
    @NotNull

    /* renamed from: d */
    public final DSPAdapterClickListener f31933d;
    @NotNull

    /* renamed from: e */
    public final List<XiongMaoVideo> f31934e = new ArrayList();

    /* compiled from: XiongMaoDSPAdapter.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.play.XiongMaoDSPAdapter$DSPAdapterClickListener */
    /* loaded from: classes2.dex */
    public interface DSPAdapterClickListener {
        /* renamed from: a */
        void mo9847a(@NotNull Object obj);

        /* renamed from: b */
        void mo9842b(@NotNull Object obj);
    }

    /* compiled from: XiongMaoDSPAdapter.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.play.XiongMaoDSPAdapter$VH */
    /* loaded from: classes2.dex */
    public static final class C4338VH extends RecyclerView.ViewHolder {
        @NotNull

        /* renamed from: a */
        public TextView f31935a;
        @NotNull

        /* renamed from: b */
        public ImageView f31936b;
        @NotNull

        /* renamed from: c */
        public DSPDKPlayerView f31937c;
        @NotNull

        /* renamed from: d */
        public FrameLayout f31938d;
        @NotNull

        /* renamed from: e */
        public ImageView f31939e;
        @NotNull

        /* renamed from: f */
        public final LabelsView f31940f;
        @NotNull

        /* renamed from: g */
        public final View f31941g;
        public int mPosition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4338VH(@NotNull View itemView) {
            super(itemView);
            Intrinsics.m3923c(itemView, "itemView");
            View findViewById = itemView.findViewById(R.id.dsp_dk_view);
            Intrinsics.m3926b(findViewById, "itemView.findViewById(R.id.dsp_dk_view)");
            this.f31937c = (DSPDKPlayerView) findViewById;
            View findViewById2 = this.f31937c.findViewById(R.id.tv_title);
            Intrinsics.m3926b(findViewById2, "mTikTokView.findViewById(R.id.tv_title)");
            this.f31935a = (TextView) findViewById2;
            View findViewById3 = this.f31937c.findViewById(R.id.iv_thumb);
            Intrinsics.m3926b(findViewById3, "mTikTokView.findViewById(R.id.iv_thumb)");
            this.f31936b = (ImageView) findViewById3;
            View findViewById4 = this.f31937c.findViewById(R.id.dsp_user_avatar);
            Intrinsics.m3926b(findViewById4, "mTikTokView.findViewById(R.id.dsp_user_avatar)");
            this.f31939e = (ImageView) findViewById4;
            View findViewById5 = itemView.findViewById(R.id.container);
            Intrinsics.m3926b(findViewById5, "itemView.findViewById(R.id.container)");
            this.f31938d = (FrameLayout) findViewById5;
            View findViewById6 = this.f31937c.findViewById(R.id.dsp_tags_container);
            Intrinsics.m3926b(findViewById6, "mTikTokView.findViewById(R.id.dsp_tags_container)");
            this.f31940f = (LabelsView) findViewById6;
            View findViewById7 = this.f31937c.findViewById(R.id.go_to_charge_vip_btn);
            Intrinsics.m3926b(findViewById7, "mTikTokView.findViewById(R.id.go_to_charge_vip_btn)");
            this.f31941g = findViewById7;
            itemView.setTag(this);
        }

        /* renamed from: a */
        public final void m9868a(int i) {
            this.mPosition = i;
        }

        @NotNull
        /* renamed from: b */
        public final LabelsView m9867b() {
            return this.f31940f;
        }

        @NotNull
        /* renamed from: c */
        public final View m9866c() {
            return this.f31941g;
        }

        @NotNull
        /* renamed from: d */
        public final FrameLayout m9865d() {
            return this.f31938d;
        }

        /* renamed from: e */
        public final int m9864e() {
            return this.mPosition;
        }

        @NotNull
        /* renamed from: f */
        public final ImageView m9863f() {
            return this.f31936b;
        }

        @NotNull
        /* renamed from: g */
        public final DSPDKPlayerView m9862g() {
            return this.f31937c;
        }

        @NotNull
        /* renamed from: h */
        public final TextView m9861h() {
            return this.f31935a;
        }

        @NotNull
        /* renamed from: a */
        public final ImageView m9869a() {
            return this.f31939e;
        }
    }

    public XiongMaoDSPAdapter(@NotNull Fragment fragment, @NotNull DSPAdapterClickListener adapterClickListener) {
        Intrinsics.m3923c(fragment, "fragment");
        Intrinsics.m3923c(adapterClickListener, "adapterClickListener");
        this.f31932c = fragment;
        this.f31933d = adapterClickListener;
    }

    /* renamed from: a */
    public void mo8886b(@NotNull C4338VH holder, int i) {
        Intrinsics.m3923c(holder, "holder");
        final XiongMaoVideo xiongMaoVideo = this.f31934e.get(i);
        GlideUtil.m14701a(this.f31932c, AppConst.XiongMaoConfig.f28967p, holder.m9863f(), XiongMaoImgUtil.f31973a.m9756b(xiongMaoVideo.getImg()));
        holder.m9861h().setText(xiongMaoVideo.getTitle());
        holder.m9868a(i);
        ImageView a = holder.m9869a();
        GlideUtil.m14701a(this.f31932c, AppConst.XiongMaoConfig.f28967p, a, XiongMaoImgUtil.f31973a.m9756b(xiongMaoVideo.getUser_detail().getSmall_avatar()));
        a.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.N.b.a.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XiongMaoDSPAdapter.m9873a(XiongMaoDSPAdapter.this, xiongMaoVideo, view);
            }
        });
        LabelsView b = holder.m9867b();
        b.m31649a(xiongMaoVideo.getTags(), C1449b.f7462a);
        b.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.N.b.a.l
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i2) {
                XiongMaoDSPAdapter.m9874a(XiongMaoDSPAdapter.this, textView, obj, i2);
            }
        });
        holder.m9866c().setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.N.b.a.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XiongMaoDSPAdapter.m9875a(XiongMaoDSPAdapter.this, view);
            }
        });
    }

    @NotNull
    /* renamed from: f */
    public final List<XiongMaoVideo> m9870f() {
        return this.f31934e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: b  reason: avoid collision after fix types in other method */
    public C4338VH mo8887b(@NotNull ViewGroup parent, int i) {
        Intrinsics.m3923c(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.dsp_dk_item_video, parent, false);
        Intrinsics.m3926b(inflate, "from(parent.context).inflate(R.layout.dsp_dk_item_video, parent, false)");
        return new C4338VH(inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public int mo8888b() {
        return this.f31934e.size();
    }

    /* renamed from: b */
    public final void m9871b(@NotNull List<XiongMaoVideo> data) {
        Intrinsics.m3923c(data, "data");
        this.f31934e.clear();
        this.f31934e.addAll(data);
        m37425e();
    }

    /* renamed from: a */
    public static final void m9873a(XiongMaoDSPAdapter this$0, XiongMaoVideo item, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(item, "$item");
        this$0.f31933d.mo9842b(item);
    }

    /* renamed from: a */
    public static final CharSequence m9877a(TextView textView, int i, XiongMaoTag xiongMaoTag) {
        return Intrinsics.m3930a("#", (Object) xiongMaoTag.getName());
    }

    /* renamed from: a */
    public static final void m9874a(XiongMaoDSPAdapter this$0, TextView textView, Object data, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        DSPAdapterClickListener dSPAdapterClickListener = this$0.f31933d;
        Intrinsics.m3926b(data, "data");
        dSPAdapterClickListener.mo9847a(data);
    }

    /* renamed from: a */
    public static final void m9875a(XiongMaoDSPAdapter this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        RechargeActivity.Companion companion = RechargeActivity.Companion;
        FragmentActivity Ca = this$0.f31932c.m38814Ca();
        Intrinsics.m3926b(Ca, "fragment.requireActivity()");
        this$0.f31932c.m38757b(companion.m9119a(Ca));
    }

    /* renamed from: a */
    public final void m9872a(@NotNull List<XiongMaoVideo> data) {
        Intrinsics.m3923c(data, "data");
        int size = this.f31934e.size();
        this.f31934e.addAll(data);
        m37433b(size, this.f31934e.size());
    }
}
