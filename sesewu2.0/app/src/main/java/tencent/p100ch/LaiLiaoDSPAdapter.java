package tencent.p100ch;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoVideo;
import com.qq.ssw.v2.widget.dsp.DSPDKPlayerView;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.List;

import tencent.p127dc.C1560v0;
import tencent.p331js.RxJavaPlugins;
import tencent.p583s1.outline;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.ch.l */
/* loaded from: classes.dex */
public final class LaiLiaoDSPAdapter extends RecyclerView.AbstractC0158g<C1377b> {

    /* renamed from: a */
    public final Fragment f6853a;

    /* renamed from: b */
    public final AbstractC1376a f6854b;

    /* renamed from: c */
    public final List<LaiLiaoVideo> f6855c = new ArrayList();

    /* compiled from: LaiLiaoDSPAdapter.kt */
    /* renamed from: tencent.ch.l$a */
    /* loaded from: classes.dex */
    public interface AbstractC1376a {
        /* renamed from: a */
        void mo9373a(Object obj);
    }

    /* compiled from: LaiLiaoDSPAdapter.kt */
    /* renamed from: tencent.ch.l$b */
    /* loaded from: classes.dex */
    public static final class C1377b extends RecyclerView.AbstractC0155d0 {

        /* renamed from: a */
        public int f6856a;

        /* renamed from: b */
        public TextView f6857b;

        /* renamed from: c */
        public ImageView f6858c;

        /* renamed from: d */
        public DSPDKPlayerView f6859d;

        /* renamed from: e */
        public FrameLayout f6860e;

        /* renamed from: f */
        public ImageView f6861f;

        /* renamed from: g */
        public final LabelsView f6862g;

        /* renamed from: h */
        public final View f6863h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1377b(View view) {
            super(view);
            C5964j.m2153e(view, "itemView");
            View findViewById = view.findViewById(R.id.dsp_dk_view);
            C5964j.m2154d(findViewById, "itemView.findViewById(R.id.dsp_dk_view)");
            DSPDKPlayerView dSPDKPlayerView = (DSPDKPlayerView) findViewById;
            this.f6859d = dSPDKPlayerView;
            View findViewById2 = dSPDKPlayerView.findViewById(R.id.tv_title);
            C5964j.m2154d(findViewById2, "mTikTokView.findViewById(R.id.tv_title)");
            this.f6857b = (TextView) findViewById2;
            View findViewById3 = this.f6859d.findViewById(R.id.iv_thumb);
            C5964j.m2154d(findViewById3, "mTikTokView.findViewById(R.id.iv_thumb)");
            this.f6858c = (ImageView) findViewById3;
            View findViewById4 = this.f6859d.findViewById(R.id.dsp_user_avatar);
            C5964j.m2154d(findViewById4, "mTikTokView.findViewById(R.id.dsp_user_avatar)");
            this.f6861f = (ImageView) findViewById4;
            View findViewById5 = view.findViewById(R.id.container);
            C5964j.m2154d(findViewById5, "itemView.findViewById(R.id.container)");
            this.f6860e = (FrameLayout) findViewById5;
            View findViewById6 = this.f6859d.findViewById(R.id.dsp_tags_container);
            C5964j.m2154d(findViewById6, "mTikTokView.findViewById(R.id.dsp_tags_container)");
            this.f6862g = (LabelsView) findViewById6;
            View findViewById7 = this.f6859d.findViewById(R.id.go_to_charge_vip_btn);
            C5964j.m2154d(findViewById7, "mTikTokView.findViewById….id.go_to_charge_vip_btn)");
            this.f6863h = findViewById7;
            C5964j.m2154d(this.f6859d.findViewById(R.id.dsp_see_long_video_btn), "mTikTokView.findViewById…d.dsp_see_long_video_btn)");
            view.setTag(this);
        }
    }

    public LaiLiaoDSPAdapter(Fragment mVar, AbstractC1376a aVar) {
        C5964j.m2153e(mVar, "fragment");
        C5964j.m2153e(aVar, "adapterClickListener");
        this.f6853a = mVar;
        this.f6854b = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.f6855c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onBindViewHolder(C1377b bVar, int i) {
        C1377b bVar2 = bVar;
        C5964j.m2153e(bVar2, "holder");
        LaiLiaoVideo laiLiaoVideo = this.f6855c.get(i);
        GlideUtil.m2234a(this.f6853a, C1560v0.f7749a, bVar2.f6858c, laiLiaoVideo.getThumb());
        bVar2.f6857b.setText(laiLiaoVideo.getTitle());
        bVar2.f6856a = i;
        bVar2.f6861f.setVisibility(4);
        if (laiLiaoVideo.getClassname() != null) {
            bVar2.f6862g.setVisibility(0);
            LabelsView labelsView = bVar2.f6862g;
            labelsView.m12040h(RxJavaPlugins.m7681j(laiLiaoVideo.getClassname()), C1366a.f6841a);
            labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.ch.b
                @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                /* renamed from: a */
                public final void mo514a(TextView textView, Object obj, int i2) {
                    LaiLiaoDSPAdapter lVar = LaiLiaoDSPAdapter.this;
                    C5964j.m2153e(lVar, "this$0");
                    LaiLiaoDSPAdapter.AbstractC1376a aVar = lVar.f6854b;
                    C5964j.m2154d(obj, "data");
                    aVar.mo9373a(obj);
                }
            });
        } else {
            bVar2.f6862g.setVisibility(4);
        }
        bVar2.f6863h.setOnClickListener(new View.OnClickListener() { // from class: tencent.ch.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LaiLiaoDSPAdapter lVar = LaiLiaoDSPAdapter.this;
                C5964j.m2153e(lVar, "this$0");
                lVar.f6853a.m926W0(outline.m3633d(lVar.f6853a, "fragment.requireActivity()"));
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public C1377b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C1377b(outline.m3627g(viewGroup, "parent", R.layout.dsp_dk_item_video, viewGroup, false, "from(parent.context).inf…tem_video, parent, false)"));
    }
}
