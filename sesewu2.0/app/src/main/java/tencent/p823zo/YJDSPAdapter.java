package tencent.p823zo;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.yaojing.api.response.YJDSP;
import com.qq.ssw.v2.widget.dsp.DSPDKPlayerView;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.List;
import tencent.p127dc.C1560v0;
import tencent.p583s1.outline;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.zo.i */
/* loaded from: classes.dex */
public final class YJDSPAdapter extends RecyclerView.AbstractC0158g<C7283b> {

    /* renamed from: a */
    public final Fragment f27589a;

    /* renamed from: b */
    public final AbstractC7282a f27590b;

    /* renamed from: c */
    public final List<YJDSP> f27591c = new ArrayList();

    /* compiled from: YJDSPAdapter.kt */
    /* renamed from: tencent.zo.i$a */
    /* loaded from: classes.dex */
    public interface AbstractC7282a {
        /* renamed from: c */
        void mo46c(Object obj);
    }

    /* compiled from: YJDSPAdapter.kt */
    /* renamed from: tencent.zo.i$b */
    /* loaded from: classes.dex */
    public static final class C7283b extends RecyclerView.AbstractC0155d0 {

        /* renamed from: a */
        public int f27592a;

        /* renamed from: b */
        public TextView f27593b;

        /* renamed from: c */
        public ImageView f27594c;

        /* renamed from: d */
        public DSPDKPlayerView f27595d;

        /* renamed from: e */
        public FrameLayout f27596e;

        /* renamed from: f */
        public ImageView f27597f;

        /* renamed from: g */
        public final LabelsView f27598g;

        /* renamed from: h */
        public final View f27599h;

        /* renamed from: i */
        public final View f27600i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7283b(View view) {
            super(view);
            C5964j.m2153e(view, "itemView");
            View findViewById = view.findViewById(R.id.dsp_dk_view);
            C5964j.m2154d(findViewById, "itemView.findViewById(R.id.dsp_dk_view)");
            DSPDKPlayerView dSPDKPlayerView = (DSPDKPlayerView) findViewById;
            this.f27595d = dSPDKPlayerView;
            View findViewById2 = dSPDKPlayerView.findViewById(R.id.tv_title);
            C5964j.m2154d(findViewById2, "mTikTokView.findViewById(R.id.tv_title)");
            this.f27593b = (TextView) findViewById2;
            View findViewById3 = this.f27595d.findViewById(R.id.iv_thumb);
            C5964j.m2154d(findViewById3, "mTikTokView.findViewById(R.id.iv_thumb)");
            this.f27594c = (ImageView) findViewById3;
            View findViewById4 = this.f27595d.findViewById(R.id.dsp_user_avatar);
            C5964j.m2154d(findViewById4, "mTikTokView.findViewById(R.id.dsp_user_avatar)");
            ImageView imageView = (ImageView) findViewById4;
            this.f27597f = imageView;
            imageView.setVisibility(8);
            View findViewById5 = view.findViewById(R.id.container);
            C5964j.m2154d(findViewById5, "itemView.findViewById(R.id.container)");
            this.f27596e = (FrameLayout) findViewById5;
            View findViewById6 = this.f27595d.findViewById(R.id.dsp_tags_container);
            C5964j.m2154d(findViewById6, "mTikTokView.findViewById(R.id.dsp_tags_container)");
            LabelsView labelsView = (LabelsView) findViewById6;
            this.f27598g = labelsView;
            labelsView.setVisibility(8);
            View findViewById7 = this.f27595d.findViewById(R.id.go_to_charge_vip_btn);
            C5964j.m2154d(findViewById7, "mTikTokView.findViewById….id.go_to_charge_vip_btn)");
            this.f27599h = findViewById7;
            View findViewById8 = this.f27595d.findViewById(R.id.dsp_see_long_video_btn);
            C5964j.m2154d(findViewById8, "mTikTokView.findViewById…d.dsp_see_long_video_btn)");
            this.f27600i = findViewById8;
            view.setTag(this);
        }
    }

    public YJDSPAdapter(Fragment mVar, AbstractC7282a aVar) {
        C5964j.m2153e(mVar, "fragment");
        C5964j.m2153e(aVar, "adapterClickListener");
        this.f27589a = mVar;
        this.f27590b = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.f27591c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onBindViewHolder(C7283b bVar, int i) {
        C7283b bVar2 = bVar;
        C5964j.m2153e(bVar2, "holder");
        final YJDSP yjdsp = this.f27591c.get(i);
        GlideUtil.m2234a(this.f27589a, C1560v0.f7749a, bVar2.f27594c, yjdsp.getCover());
        bVar2.f27593b.setText(yjdsp.getTitle());
        bVar2.f27592a = i;
        bVar2.f27599h.setOnClickListener(new View.OnClickListener() { // from class: tencent.zo.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YJDSPAdapter iVar = YJDSPAdapter.this;
                C5964j.m2153e(iVar, "this$0");
                iVar.f27589a.m926W0(outline.m3633d(iVar.f27589a, "fragment.requireActivity()"));
            }
        });
        bVar2.f27600i.setVisibility(0);
        bVar2.f27600i.setOnClickListener(new View.OnClickListener() { // from class: tencent.zo.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YJDSPAdapter iVar = YJDSPAdapter.this;
                YJDSP yjdsp2 = yjdsp;
                C5964j.m2153e(iVar, "this$0");
                C5964j.m2153e(yjdsp2, "$item");
                iVar.f27590b.mo46c(yjdsp2);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public C7283b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C7283b(outline.m3627g(viewGroup, "parent", R.layout.dsp_dk_item_video, viewGroup, false, "from(parent.context).inf…tem_video, parent, false)"));
    }
}
