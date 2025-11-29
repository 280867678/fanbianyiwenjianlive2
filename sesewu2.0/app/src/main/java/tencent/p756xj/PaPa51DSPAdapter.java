package tencent.p756xj;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaVideoDetail;
import com.qq.ssw.v2.widget.dsp.DSPDKPlayerView;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.List;
import tencent.p127dc.C1560v0;
import tencent.p583s1.outline;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.xj.g */
/* loaded from: classes.dex */
public final class PaPa51DSPAdapter extends RecyclerView.AbstractC0158g<C6793a> {

    /* renamed from: a */
    public final Fragment f25473a;

    /* renamed from: b */
    public final List<PaPaVideoDetail> f25474b = new ArrayList();

    /* compiled from: PaPa51DSPAdapter.kt */
    /* renamed from: tencent.xj.g$a */
    /* loaded from: classes.dex */
    public static final class C6793a extends RecyclerView.AbstractC0155d0 {

        /* renamed from: a */
        public int f25475a;

        /* renamed from: b */
        public TextView f25476b;

        /* renamed from: c */
        public ImageView f25477c;

        /* renamed from: d */
        public DSPDKPlayerView f25478d;

        /* renamed from: e */
        public FrameLayout f25479e;

        /* renamed from: f */
        public ImageView f25480f;

        /* renamed from: g */
        public final LabelsView f25481g;

        /* renamed from: h */
        public final View f25482h;

        /* renamed from: i */
        public final View f25483i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6793a(View view) {
            super(view);
            C5964j.m2153e(view, "itemView");
            View findViewById = view.findViewById(R.id.dsp_dk_view);
            C5964j.m2154d(findViewById, "itemView.findViewById(R.id.dsp_dk_view)");
            DSPDKPlayerView dSPDKPlayerView = (DSPDKPlayerView) findViewById;
            this.f25478d = dSPDKPlayerView;
            View findViewById2 = dSPDKPlayerView.findViewById(R.id.tv_title);
            C5964j.m2154d(findViewById2, "mTikTokView.findViewById(R.id.tv_title)");
            this.f25476b = (TextView) findViewById2;
            View findViewById3 = this.f25478d.findViewById(R.id.iv_thumb);
            C5964j.m2154d(findViewById3, "mTikTokView.findViewById(R.id.iv_thumb)");
            this.f25477c = (ImageView) findViewById3;
            View findViewById4 = this.f25478d.findViewById(R.id.dsp_user_avatar);
            C5964j.m2154d(findViewById4, "mTikTokView.findViewById(R.id.dsp_user_avatar)");
            this.f25480f = (ImageView) findViewById4;
            View findViewById5 = view.findViewById(R.id.container);
            C5964j.m2154d(findViewById5, "itemView.findViewById(R.id.container)");
            this.f25479e = (FrameLayout) findViewById5;
            View findViewById6 = this.f25478d.findViewById(R.id.dsp_tags_container);
            C5964j.m2154d(findViewById6, "mTikTokView.findViewById(R.id.dsp_tags_container)");
            this.f25481g = (LabelsView) findViewById6;
            View findViewById7 = this.f25478d.findViewById(R.id.go_to_charge_vip_btn);
            C5964j.m2154d(findViewById7, "mTikTokView.findViewById….id.go_to_charge_vip_btn)");
            this.f25482h = findViewById7;
            View findViewById8 = this.f25478d.findViewById(R.id.dsp_see_long_video_btn);
            C5964j.m2154d(findViewById8, "mTikTokView.findViewById…d.dsp_see_long_video_btn)");
            this.f25483i = findViewById8;
            view.setTag(this);
        }
    }

    public PaPa51DSPAdapter(Fragment mVar) {
        C5964j.m2153e(mVar, "fragment");
        this.f25473a = mVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.f25474b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onBindViewHolder(C6793a aVar, int i) {
        C6793a aVar2 = aVar;
        C5964j.m2153e(aVar2, "holder");
        PaPaVideoDetail paPaVideoDetail = this.f25474b.get(i);
        aVar2.f25483i.setVisibility(4);
        GlideUtil.m2234a(this.f25473a, C1560v0.f7749a, aVar2.f25477c, paPaVideoDetail.getV_cover());
        aVar2.f25476b.setText(paPaVideoDetail.getV_title());
        aVar2.f25475a = i;
        aVar2.f25480f.setVisibility(4);
        aVar2.f25481g.setVisibility(4);
        aVar2.f25482h.setOnClickListener(new View.OnClickListener() { // from class: tencent.xj.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaPa51DSPAdapter gVar = PaPa51DSPAdapter.this;
                C5964j.m2153e(gVar, "this$0");
                gVar.f25473a.m926W0(outline.m3633d(gVar.f25473a, "fragment.requireActivity()"));
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public C6793a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C6793a(outline.m3627g(viewGroup, "parent", R.layout.dsp_dk_item_video, viewGroup, false, "from(parent.context).inf…tem_video, parent, false)"));
    }
}
