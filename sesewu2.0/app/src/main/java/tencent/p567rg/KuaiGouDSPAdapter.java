package tencent.p567rg;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouDSP;
import com.qq.ssw.v2.widget.dsp.DSPDKPlayerView;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.List;
import tencent.p127dc.C1560v0;
import tencent.p583s1.outline;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.rg.g */
/* loaded from: classes.dex */
public final class KuaiGouDSPAdapter extends RecyclerView.AbstractC0158g<C5162a> {

    /* renamed from: a */
    public final Fragment f19896a;

    /* renamed from: b */
    public final List<KuaiGouDSP> f19897b = new ArrayList();

    /* compiled from: KuaiGouDSPAdapter.kt */
    /* renamed from: tencent.rg.g$a */
    /* loaded from: classes.dex */
    public static final class C5162a extends RecyclerView.AbstractC0155d0 {

        /* renamed from: a */
        public int f19898a;

        /* renamed from: b */
        public TextView f19899b;

        /* renamed from: c */
        public ImageView f19900c;

        /* renamed from: d */
        public DSPDKPlayerView f19901d;

        /* renamed from: e */
        public FrameLayout f19902e;

        /* renamed from: f */
        public ImageView f19903f;

        /* renamed from: g */
        public final LabelsView f19904g;

        /* renamed from: h */
        public final View f19905h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5162a(View view) {
            super(view);
            C5964j.m2153e(view, "itemView");
            View findViewById = view.findViewById(R.id.dsp_dk_view);
            C5964j.m2154d(findViewById, "itemView.findViewById(R.id.dsp_dk_view)");
            DSPDKPlayerView dSPDKPlayerView = (DSPDKPlayerView) findViewById;
            this.f19901d = dSPDKPlayerView;
            View findViewById2 = dSPDKPlayerView.findViewById(R.id.tv_title);
            C5964j.m2154d(findViewById2, "mTikTokView.findViewById(R.id.tv_title)");
            this.f19899b = (TextView) findViewById2;
            View findViewById3 = this.f19901d.findViewById(R.id.iv_thumb);
            C5964j.m2154d(findViewById3, "mTikTokView.findViewById(R.id.iv_thumb)");
            this.f19900c = (ImageView) findViewById3;
            View findViewById4 = this.f19901d.findViewById(R.id.dsp_user_avatar);
            C5964j.m2154d(findViewById4, "mTikTokView.findViewById(R.id.dsp_user_avatar)");
            ImageView imageView = (ImageView) findViewById4;
            this.f19903f = imageView;
            imageView.setVisibility(8);
            View findViewById5 = view.findViewById(R.id.container);
            C5964j.m2154d(findViewById5, "itemView.findViewById(R.id.container)");
            this.f19902e = (FrameLayout) findViewById5;
            View findViewById6 = this.f19901d.findViewById(R.id.dsp_tags_container);
            C5964j.m2154d(findViewById6, "mTikTokView.findViewById(R.id.dsp_tags_container)");
            LabelsView labelsView = (LabelsView) findViewById6;
            this.f19904g = labelsView;
            labelsView.setVisibility(8);
            View findViewById7 = this.f19901d.findViewById(R.id.go_to_charge_vip_btn);
            C5964j.m2154d(findViewById7, "mTikTokView.findViewById….id.go_to_charge_vip_btn)");
            this.f19905h = findViewById7;
            view.setTag(this);
        }
    }

    public KuaiGouDSPAdapter(Fragment mVar) {
        C5964j.m2153e(mVar, "fragment");
        this.f19896a = mVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.f19897b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onBindViewHolder(C5162a aVar, int i) {
        C5162a aVar2 = aVar;
        C5964j.m2153e(aVar2, "holder");
        KuaiGouDSP kuaiGouDSP = this.f19897b.get(i);
        GlideUtil.m2234a(this.f19896a, C1560v0.f7749a, aVar2.f19900c, kuaiGouDSP.getPicUrl());
        aVar2.f19899b.setText(kuaiGouDSP.getName());
        aVar2.f19898a = i;
        aVar2.f19905h.setOnClickListener(new View.OnClickListener() { // from class: tencent.rg.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KuaiGouDSPAdapter gVar = KuaiGouDSPAdapter.this;
                C5964j.m2153e(gVar, "this$0");
                gVar.f19896a.m926W0(outline.m3633d(gVar.f19896a, "fragment.requireActivity()"));
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public C5162a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5162a(outline.m3627g(viewGroup, "parent", R.layout.dsp_dk_item_video, viewGroup, false, "from(parent.context).inf…tem_video, parent, false)"));
    }
}
