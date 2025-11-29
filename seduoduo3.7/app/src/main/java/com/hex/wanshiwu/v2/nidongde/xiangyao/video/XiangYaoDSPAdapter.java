package com.hex.wanshiwu.v2.nidongde.xiangyao.video;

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
import com.hex.wanshiwu.v2.nidongde.xiangyao.api.model.XiangYaoTag;
import com.hex.wanshiwu.v2.nidongde.xiangyao.api.model.XiangYaoVideo;
import com.hex.wanshiwu.v2.recharge.RechargeActivity;
import com.hex.wanshiwu.v2.widget.dsp.DSPDKPlayerView;
import com.hex.wanshiwu.util.GlideUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p132L.p135c.C1363d;

/* compiled from: XiangYaoDSPAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.video.XiangYaoDSPAdapter */
/* loaded from: classes2.dex */
public final class XiangYaoDSPAdapter extends RecyclerView.Adapter<C4336VH> {
    @NotNull

    /* renamed from: c */
    public final Fragment f31801c;
    @NotNull

    /* renamed from: d */
    public final DSPAdapterClickListener f31802d;
    @NotNull

    /* renamed from: e */
    public final List<XiangYaoVideo> f31803e = new ArrayList();

    /* compiled from: XiangYaoDSPAdapter.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.video.XiangYaoDSPAdapter$DSPAdapterClickListener */
    /* loaded from: classes2.dex */
    public interface DSPAdapterClickListener {
        /* renamed from: a */
        void mo10119a(@NotNull Object obj);

        /* renamed from: b */
        void mo10115b(@NotNull Object obj);
    }

    /* compiled from: XiangYaoDSPAdapter.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.video.XiangYaoDSPAdapter$VH */
    /* loaded from: classes2.dex */
    public static final class C4336VH extends RecyclerView.ViewHolder {
        @NotNull

        /* renamed from: a */
        public TextView f31804a;
        @NotNull

        /* renamed from: b */
        public ImageView f31805b;
        @NotNull

        /* renamed from: c */
        public DSPDKPlayerView f31806c;
        @NotNull

        /* renamed from: d */
        public FrameLayout f31807d;
        @NotNull

        /* renamed from: e */
        public ImageView f31808e;
        @NotNull

        /* renamed from: f */
        public final LabelsView f31809f;
        @NotNull

        /* renamed from: g */
        public final View f31810g;
        @NotNull

        /* renamed from: h */
        public final View f31811h;
        public int mPosition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4336VH(@NotNull View itemView) {
            super(itemView);
            Intrinsics.m3923c(itemView, "itemView");
            View findViewById = itemView.findViewById(R.id.dsp_dk_view);
            Intrinsics.m3926b(findViewById, "itemView.findViewById(R.id.dsp_dk_view)");
            this.f31806c = (DSPDKPlayerView) findViewById;
            View findViewById2 = this.f31806c.findViewById(R.id.tv_title);
            Intrinsics.m3926b(findViewById2, "mTikTokView.findViewById(R.id.tv_title)");
            this.f31804a = (TextView) findViewById2;
            View findViewById3 = this.f31806c.findViewById(R.id.iv_thumb);
            Intrinsics.m3926b(findViewById3, "mTikTokView.findViewById(R.id.iv_thumb)");
            this.f31805b = (ImageView) findViewById3;
            View findViewById4 = this.f31806c.findViewById(R.id.dsp_user_avatar);
            Intrinsics.m3926b(findViewById4, "mTikTokView.findViewById(R.id.dsp_user_avatar)");
            this.f31808e = (ImageView) findViewById4;
            View findViewById5 = itemView.findViewById(R.id.container);
            Intrinsics.m3926b(findViewById5, "itemView.findViewById(R.id.container)");
            this.f31807d = (FrameLayout) findViewById5;
            View findViewById6 = this.f31806c.findViewById(R.id.dsp_tags_container);
            Intrinsics.m3926b(findViewById6, "mTikTokView.findViewById(R.id.dsp_tags_container)");
            this.f31809f = (LabelsView) findViewById6;
            View findViewById7 = this.f31806c.findViewById(R.id.go_to_charge_vip_btn);
            Intrinsics.m3926b(findViewById7, "mTikTokView.findViewById(R.id.go_to_charge_vip_btn)");
            this.f31810g = findViewById7;
            View findViewById8 = this.f31806c.findViewById(R.id.dsp_see_long_video_btn);
            Intrinsics.m3926b(findViewById8, "mTikTokView.findViewById(R.id.dsp_see_long_video_btn)");
            this.f31811h = findViewById8;
            itemView.setTag(this);
        }

        /* renamed from: a */
        public final void m10141a(int i) {
            this.mPosition = i;
        }

        @NotNull
        /* renamed from: b */
        public final LabelsView m10140b() {
            return this.f31809f;
        }

        @NotNull
        /* renamed from: c */
        public final View m10139c() {
            return this.f31810g;
        }

        @NotNull
        /* renamed from: d */
        public final FrameLayout m10138d() {
            return this.f31807d;
        }

        /* renamed from: e */
        public final int m10137e() {
            return this.mPosition;
        }

        @NotNull
        /* renamed from: f */
        public final ImageView m10136f() {
            return this.f31805b;
        }

        @NotNull
        /* renamed from: g */
        public final DSPDKPlayerView m10135g() {
            return this.f31806c;
        }

        @NotNull
        /* renamed from: h */
        public final TextView m10134h() {
            return this.f31804a;
        }

        @NotNull
        /* renamed from: i */
        public final View m10133i() {
            return this.f31811h;
        }

        @NotNull
        /* renamed from: a */
        public final ImageView m10142a() {
            return this.f31808e;
        }
    }

    public XiangYaoDSPAdapter(@NotNull Fragment fragment, @NotNull DSPAdapterClickListener adapterClickListener) {
        Intrinsics.m3923c(fragment, "fragment");
        Intrinsics.m3923c(adapterClickListener, "adapterClickListener");
        this.f31801c = fragment;
        this.f31802d = adapterClickListener;
    }

    /* renamed from: a */
    public void mo8886b(@NotNull C4336VH holder, int i) {
        Intrinsics.m3923c(holder, "holder");
        final XiangYaoVideo xiangYaoVideo = this.f31803e.get(i);
        holder.m10133i().setVisibility(4);
        GlideUtil.m14701a(this.f31801c, AppConst.XiongMaoConfig.f28967p, holder.m10136f(), xiangYaoVideo.getCover());
        holder.m10134h().setText(xiangYaoVideo.getTitle());
        holder.m10141a(i);
        ImageView a = holder.m10142a();
        GlideUtil.m14701a(this.f31801c, AppConst.XiongMaoConfig.f28967p, a, xiangYaoVideo.getAvatar());
        a.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.L.c.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XiangYaoDSPAdapter.m10146a(XiangYaoDSPAdapter.this, xiangYaoVideo, view);
            }
        });
        LabelsView b = holder.m10140b();
        b.m31649a(xiangYaoVideo.getTags(), C1363d.f7367a);
        b.setOnLabelClickListener(new LabelsView.OnLabelClickListener() { // from class: c.c.a.g.c.L.c.e
            @Override // com.donkingliang.labels.LabelsView.OnLabelClickListener
            /* renamed from: a */
            public final void mo31641a(TextView textView, Object obj, int i2) {
                XiangYaoDSPAdapter.m10147a(XiangYaoDSPAdapter.this, textView, obj, i2);
            }
        });
        holder.m10139c().setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.L.c.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XiangYaoDSPAdapter.m10148a(XiangYaoDSPAdapter.this, view);
            }
        });
    }

    @NotNull
    /* renamed from: f */
    public final List<XiangYaoVideo> m10143f() {
        return this.f31803e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: b  reason: avoid collision after fix types in other method */
    public C4336VH mo8887b(@NotNull ViewGroup parent, int i) {
        Intrinsics.m3923c(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.dsp_dk_item_video, parent, false);
        Intrinsics.m3926b(inflate, "from(parent.context).inflate(R.layout.dsp_dk_item_video, parent, false)");
        return new C4336VH(inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public int mo8888b() {
        return this.f31803e.size();
    }

    /* renamed from: b */
    public final void m10144b(@NotNull List<XiangYaoVideo> data) {
        Intrinsics.m3923c(data, "data");
        this.f31803e.clear();
        this.f31803e.addAll(data);
        m37425e();
    }

    /* renamed from: a */
    public static final void m10146a(XiangYaoDSPAdapter this$0, XiangYaoVideo item, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        Intrinsics.m3923c(item, "$item");
        this$0.f31802d.mo10115b(item);
    }

    /* renamed from: a */
    public static final CharSequence m10150a(TextView textView, int i, XiangYaoTag xiangYaoTag) {
        return Intrinsics.m3930a("#", (Object) xiangYaoTag.getName());
    }

    /* renamed from: a */
    public static final void m10147a(XiangYaoDSPAdapter this$0, TextView textView, Object data, int i) {
        Intrinsics.m3923c(this$0, "this$0");
        DSPAdapterClickListener dSPAdapterClickListener = this$0.f31802d;
        Intrinsics.m3926b(data, "data");
        dSPAdapterClickListener.mo10119a(data);
    }

    /* renamed from: a */
    public static final void m10148a(XiangYaoDSPAdapter this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        RechargeActivity.Companion companion = RechargeActivity.Companion;
        FragmentActivity Ca = this$0.f31801c.m38814Ca();
        Intrinsics.m3926b(Ca, "fragment.requireActivity()");
        this$0.f31801c.m38757b(companion.m9119a(Ca));
    }

    /* renamed from: a */
    public final void m10145a(@NotNull List<XiangYaoVideo> data) {
        Intrinsics.m3923c(data, "data");
        int size = this.f31803e.size();
        this.f31803e.addAll(data);
        m37433b(size, this.f31803e.size());
    }
}
