package tencent.p257hg;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSUser;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSVideo;
import com.qq.ssw.v2.widget.dsp.DSPDKPlayerView;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.List;
import tencent.p127dc.C1560v0;
import tencent.p583s1.outline;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;
import tencent.p801z2.RequestOptions;

/* renamed from: tencent.hg.q */
/* loaded from: classes.dex */
public final class KSDSPAdapter extends RecyclerView.AbstractC0158g<C2291b> {

    /* renamed from: a */
    public final Fragment f10288a;

    /* renamed from: b */
    public final AbstractC2290a f10289b;

    /* renamed from: c */
    public final List<KSVideo> f10290c = new ArrayList();

    /* compiled from: KSDSPAdapter.kt */
    /* renamed from: tencent.hg.q$a */
    /* loaded from: classes.dex */
    public interface AbstractC2290a {
        /* renamed from: a */
        void mo8271a(Object obj);

        /* renamed from: b */
        void mo8270b(Object obj);

        /* renamed from: c */
        void mo8269c(Object obj);
    }

    /* compiled from: KSDSPAdapter.kt */
    /* renamed from: tencent.hg.q$b */
    /* loaded from: classes.dex */
    public static final class C2291b extends RecyclerView.AbstractC0155d0 {

        /* renamed from: a */
        public int f10291a;

        /* renamed from: b */
        public TextView f10292b;

        /* renamed from: c */
        public ImageView f10293c;

        /* renamed from: d */
        public DSPDKPlayerView f10294d;

        /* renamed from: e */
        public FrameLayout f10295e;

        /* renamed from: f */
        public ImageView f10296f;

        /* renamed from: g */
        public final LabelsView f10297g;

        /* renamed from: h */
        public final View f10298h;

        /* renamed from: i */
        public final View f10299i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2291b(View view) {
            super(view);
            C5964j.m2153e(view, "itemView");
            View findViewById = view.findViewById(R.id.dsp_dk_view);
            C5964j.m2154d(findViewById, "itemView.findViewById(R.id.dsp_dk_view)");
            DSPDKPlayerView dSPDKPlayerView = (DSPDKPlayerView) findViewById;
            this.f10294d = dSPDKPlayerView;
            View findViewById2 = dSPDKPlayerView.findViewById(R.id.tv_title);
            C5964j.m2154d(findViewById2, "mTikTokView.findViewById(R.id.tv_title)");
            this.f10292b = (TextView) findViewById2;
            View findViewById3 = this.f10294d.findViewById(R.id.iv_thumb);
            C5964j.m2154d(findViewById3, "mTikTokView.findViewById(R.id.iv_thumb)");
            this.f10293c = (ImageView) findViewById3;
            View findViewById4 = this.f10294d.findViewById(R.id.dsp_user_avatar);
            C5964j.m2154d(findViewById4, "mTikTokView.findViewById(R.id.dsp_user_avatar)");
            this.f10296f = (ImageView) findViewById4;
            View findViewById5 = view.findViewById(R.id.container);
            C5964j.m2154d(findViewById5, "itemView.findViewById(R.id.container)");
            this.f10295e = (FrameLayout) findViewById5;
            View findViewById6 = this.f10294d.findViewById(R.id.dsp_tags_container);
            C5964j.m2154d(findViewById6, "mTikTokView.findViewById(R.id.dsp_tags_container)");
            this.f10297g = (LabelsView) findViewById6;
            View findViewById7 = this.f10294d.findViewById(R.id.go_to_charge_vip_btn);
            C5964j.m2154d(findViewById7, "mTikTokView.findViewById….id.go_to_charge_vip_btn)");
            this.f10298h = findViewById7;
            View findViewById8 = this.f10294d.findViewById(R.id.dsp_see_long_video_btn);
            C5964j.m2154d(findViewById8, "mTikTokView.findViewById…d.dsp_see_long_video_btn)");
            this.f10299i = findViewById8;
            view.setTag(this);
        }
    }

    public KSDSPAdapter(Fragment mVar, AbstractC2290a aVar) {
        C5964j.m2153e(mVar, "fragment");
        C5964j.m2153e(aVar, "adapterClickListener");
        this.f10288a = mVar;
        this.f10289b = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.f10290c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onBindViewHolder(C2291b bVar, int i) {
        C2291b bVar2 = bVar;
        C5964j.m2153e(bVar2, "holder");
        final KSVideo kSVideo = this.f10290c.get(i);
        bVar2.f10299i.setVisibility(kSVideo.getCanPlayLongVideo() ? 0 : 4);
        bVar2.f10299i.setOnClickListener(new View.OnClickListener() { // from class: tencent.hg.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KSDSPAdapter qVar = KSDSPAdapter.this;
                KSVideo kSVideo2 = kSVideo;
                C5964j.m2153e(qVar, "this$0");
                C5964j.m2153e(kSVideo2, "$item");
                qVar.f10289b.mo8269c(kSVideo2);
            }
        });
        Fragment mVar = this.f10288a;
        RequestOptions fVar = C1560v0.f7749a;
        GlideUtil.m2234a(mVar, fVar, bVar2.f10293c, C5964j.m2149i("KS_IMG:", kSVideo.getThumbImg()));
        bVar2.f10292b.setText(kSVideo.getTitle());
        bVar2.f10291a = i;
        KSUser user = kSVideo.getUser();
        if (user != null) {
            ImageView imageView = bVar2.f10296f;
            GlideUtil.m2234a(this.f10288a, fVar, imageView, C5964j.m2149i("KS_IMG:", user.getThumb()));
            imageView.setOnClickListener(new View.OnClickListener() { // from class: tencent.hg.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KSDSPAdapter qVar = KSDSPAdapter.this;
                    KSVideo kSVideo2 = kSVideo;
                    C5964j.m2153e(qVar, "this$0");
                    C5964j.m2153e(kSVideo2, "$item");
                    qVar.f10289b.mo8270b(kSVideo2);
                }
            });
        }
        LabelsView labelsView = bVar2.f10297g;
        labelsView.m12040h(kSVideo.getTags(), C2279e.f10275a);
        labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.hg.c
            @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
            /* renamed from: a */
            public final void mo514a(TextView textView, Object obj, int i2) {
                KSDSPAdapter qVar = KSDSPAdapter.this;
                C5964j.m2153e(qVar, "this$0");
                KSDSPAdapter.AbstractC2290a aVar = qVar.f10289b;
                C5964j.m2154d(obj, "data");
                aVar.mo8271a(obj);
            }
        });
        bVar2.f10298h.setOnClickListener(new View.OnClickListener() { // from class: tencent.hg.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KSDSPAdapter qVar = KSDSPAdapter.this;
                C5964j.m2153e(qVar, "this$0");
                qVar.f10288a.m926W0(outline.m3633d(qVar.f10288a, "fragment.requireActivity()"));
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public C2291b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C2291b(outline.m3627g(viewGroup, "parent", R.layout.dsp_dk_item_video, viewGroup, false, "from(parent.context).inf…tem_video, parent, false)"));
    }
}
