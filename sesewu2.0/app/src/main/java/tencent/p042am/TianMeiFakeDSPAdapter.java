package tencent.p042am;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeVideo;
import com.qq.ssw.v2.widget.dsp.DSPDKPlayerView;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.List;
import tencent.p127dc.C1560v0;
import tencent.p583s1.outline;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p718wc.TianMeiFakeImageUtil;
import tencent.p768y0.Fragment;

/* renamed from: tencent.am.g */
/* loaded from: classes.dex */
public final class TianMeiFakeDSPAdapter extends RecyclerView.AbstractC0158g<C0936a> {

    /* renamed from: a */
    public final Fragment f5571a;

    /* renamed from: b */
    public final List<TianMeiFakeVideo> f5572b = new ArrayList();

    /* compiled from: TianMeiFakeDSPAdapter.kt */
    /* renamed from: tencent.am.g$a */
    /* loaded from: classes.dex */
    public static final class C0936a extends RecyclerView.AbstractC0155d0 {

        /* renamed from: a */
        public int f5573a;

        /* renamed from: b */
        public TextView f5574b;

        /* renamed from: c */
        public ImageView f5575c;

        /* renamed from: d */
        public DSPDKPlayerView f5576d;

        /* renamed from: e */
        public FrameLayout f5577e;

        /* renamed from: f */
        public ImageView f5578f;

        /* renamed from: g */
        public final LabelsView f5579g;

        /* renamed from: h */
        public final View f5580h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0936a(View view) {
            super(view);
            C5964j.m2153e(view, "itemView");
            View findViewById = view.findViewById(R.id.dsp_dk_view);
            C5964j.m2154d(findViewById, "itemView.findViewById(R.id.dsp_dk_view)");
            DSPDKPlayerView dSPDKPlayerView = (DSPDKPlayerView) findViewById;
            this.f5576d = dSPDKPlayerView;
            View findViewById2 = dSPDKPlayerView.findViewById(R.id.tv_title);
            C5964j.m2154d(findViewById2, "mTikTokView.findViewById(R.id.tv_title)");
            this.f5574b = (TextView) findViewById2;
            View findViewById3 = this.f5576d.findViewById(R.id.iv_thumb);
            C5964j.m2154d(findViewById3, "mTikTokView.findViewById(R.id.iv_thumb)");
            this.f5575c = (ImageView) findViewById3;
            View findViewById4 = this.f5576d.findViewById(R.id.dsp_user_avatar);
            C5964j.m2154d(findViewById4, "mTikTokView.findViewById(R.id.dsp_user_avatar)");
            ImageView imageView = (ImageView) findViewById4;
            this.f5578f = imageView;
            imageView.setVisibility(8);
            View findViewById5 = view.findViewById(R.id.container);
            C5964j.m2154d(findViewById5, "itemView.findViewById(R.id.container)");
            this.f5577e = (FrameLayout) findViewById5;
            View findViewById6 = this.f5576d.findViewById(R.id.dsp_tags_container);
            C5964j.m2154d(findViewById6, "mTikTokView.findViewById(R.id.dsp_tags_container)");
            LabelsView labelsView = (LabelsView) findViewById6;
            this.f5579g = labelsView;
            labelsView.setVisibility(8);
            View findViewById7 = this.f5576d.findViewById(R.id.go_to_charge_vip_btn);
            C5964j.m2154d(findViewById7, "mTikTokView.findViewById….id.go_to_charge_vip_btn)");
            this.f5580h = findViewById7;
            view.setTag(this);
        }
    }

    public TianMeiFakeDSPAdapter(Fragment mVar) {
        C5964j.m2153e(mVar, "fragment");
        this.f5571a = mVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.f5572b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onBindViewHolder(C0936a aVar, int i) {
        C0936a aVar2 = aVar;
        C5964j.m2153e(aVar2, "holder");
        TianMeiFakeVideo tianMeiFakeVideo = this.f5572b.get(i);
        GlideUtil.m2234a(this.f5571a, C1560v0.f7749a, aVar2.f5575c, TianMeiFakeImageUtil.m1796a(tianMeiFakeVideo.getImage()));
        aVar2.f5574b.setText(tianMeiFakeVideo.getTitle());
        aVar2.f5573a = i;
        aVar2.f5580h.setOnClickListener(new View.OnClickListener() { // from class: tencent.am.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TianMeiFakeDSPAdapter gVar = TianMeiFakeDSPAdapter.this;
                C5964j.m2153e(gVar, "this$0");
                gVar.f5571a.m926W0(outline.m3633d(gVar.f5571a, "fragment.requireActivity()"));
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public C0936a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C0936a(outline.m3627g(viewGroup, "parent", R.layout.dsp_dk_item_video, viewGroup, false, "from(parent.context).inf…tem_video, parent, false)"));
    }
}
