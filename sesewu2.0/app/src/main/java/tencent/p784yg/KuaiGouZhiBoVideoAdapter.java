package tencent.p784yg;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouZhiBoActor;
import com.qq.ssw.v2.widget.dsp.DSPDKPlayerView;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.List;
import tencent.p127dc.C1560v0;
import tencent.p583s1.outline;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.yg.g */
/* loaded from: classes.dex */
public final class KuaiGouZhiBoVideoAdapter extends RecyclerView.AbstractC0158g<C7007a> {

    /* renamed from: a */
    public final Fragment f26507a;

    /* renamed from: b */
    public final List<KuaiGouZhiBoActor> f26508b = new ArrayList();

    /* compiled from: KuaiGouZhiBoVideoAdapter.kt */
    /* renamed from: tencent.yg.g$a */
    /* loaded from: classes.dex */
    public static final class C7007a extends RecyclerView.AbstractC0155d0 {

        /* renamed from: a */
        public int f26509a;

        /* renamed from: b */
        public TextView f26510b;

        /* renamed from: c */
        public ImageView f26511c;

        /* renamed from: d */
        public DSPDKPlayerView f26512d;

        /* renamed from: e */
        public FrameLayout f26513e;

        /* renamed from: f */
        public ImageView f26514f;

        /* renamed from: g */
        public final LabelsView f26515g;

        /* renamed from: h */
        public final View f26516h;

        /* renamed from: i */
        public final View f26517i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7007a(View view) {
            super(view);
            C5964j.m2153e(view, "itemView");
            View findViewById = view.findViewById(R.id.dsp_dk_view);
            C5964j.m2154d(findViewById, "itemView.findViewById(R.id.dsp_dk_view)");
            DSPDKPlayerView dSPDKPlayerView = (DSPDKPlayerView) findViewById;
            this.f26512d = dSPDKPlayerView;
            View findViewById2 = dSPDKPlayerView.findViewById(R.id.tv_title);
            C5964j.m2154d(findViewById2, "mTikTokView.findViewById(R.id.tv_title)");
            this.f26510b = (TextView) findViewById2;
            View findViewById3 = this.f26512d.findViewById(R.id.iv_thumb);
            C5964j.m2154d(findViewById3, "mTikTokView.findViewById(R.id.iv_thumb)");
            this.f26511c = (ImageView) findViewById3;
            View findViewById4 = this.f26512d.findViewById(R.id.dsp_user_avatar);
            C5964j.m2154d(findViewById4, "mTikTokView.findViewById(R.id.dsp_user_avatar)");
            this.f26514f = (ImageView) findViewById4;
            View findViewById5 = view.findViewById(R.id.container);
            C5964j.m2154d(findViewById5, "itemView.findViewById(R.id.container)");
            this.f26513e = (FrameLayout) findViewById5;
            View findViewById6 = this.f26512d.findViewById(R.id.dsp_tags_container);
            C5964j.m2154d(findViewById6, "mTikTokView.findViewById(R.id.dsp_tags_container)");
            this.f26515g = (LabelsView) findViewById6;
            View findViewById7 = this.f26512d.findViewById(R.id.go_to_charge_vip_btn);
            C5964j.m2154d(findViewById7, "mTikTokView.findViewById….id.go_to_charge_vip_btn)");
            this.f26516h = findViewById7;
            View findViewById8 = this.f26512d.findViewById(R.id.dsp_see_long_video_btn);
            C5964j.m2154d(findViewById8, "mTikTokView.findViewById…d.dsp_see_long_video_btn)");
            this.f26517i = findViewById8;
            view.setTag(this);
        }
    }

    public KuaiGouZhiBoVideoAdapter(Fragment mVar) {
        C5964j.m2153e(mVar, "fragment");
        this.f26507a = mVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.f26508b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onBindViewHolder(C7007a aVar, int i) {
        C7007a aVar2 = aVar;
        C5964j.m2153e(aVar2, "holder");
        KuaiGouZhiBoActor kuaiGouZhiBoActor = this.f26508b.get(i);
        aVar2.f26517i.setVisibility(4);
        GlideUtil.m2234a(this.f26507a, C1560v0.f7749a, aVar2.f26511c, kuaiGouZhiBoActor.getImage());
        aVar2.f26510b.setText(kuaiGouZhiBoActor.getName());
        aVar2.f26509a = i;
        aVar2.f26514f.setVisibility(4);
        aVar2.f26515g.setVisibility(4);
        aVar2.f26516h.setOnClickListener(new View.OnClickListener() { // from class: tencent.yg.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KuaiGouZhiBoVideoAdapter gVar = KuaiGouZhiBoVideoAdapter.this;
                C5964j.m2153e(gVar, "this$0");
                gVar.f26507a.m926W0(outline.m3633d(gVar.f26507a, "fragment.requireActivity()"));
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public C7007a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C7007a(outline.m3627g(viewGroup, "parent", R.layout.dsp_dk_item_video, viewGroup, false, "from(parent.context).inf…tem_video, parent, false)"));
    }
}
