package tencent.p075bo;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuVideo;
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
import tencent.p801z2.RequestOptions;

/* renamed from: tencent.bo.q */
/* loaded from: classes.dex */
public final class XiaoHuangShuDSPAdapter extends RecyclerView.AbstractC0158g<C1144b> {

    /* renamed from: a */
    public final Fragment f6145a;

    /* renamed from: b */
    public final AbstractC1143a f6146b;

    /* renamed from: c */
    public final List<XiaoHuangShuVideo> f6147c = new ArrayList();

    /* compiled from: XiaoHuangShuDSPAdapter.kt */
    /* renamed from: tencent.bo.q$a */
    /* loaded from: classes.dex */
    public interface AbstractC1143a {
        /* renamed from: a */
        void mo9653a(Object obj);

        /* renamed from: b */
        void mo9652b(Object obj);
    }

    /* compiled from: XiaoHuangShuDSPAdapter.kt */
    /* renamed from: tencent.bo.q$b */
    /* loaded from: classes.dex */
    public static final class C1144b extends RecyclerView.AbstractC0155d0 {

        /* renamed from: a */
        public int f6148a;

        /* renamed from: b */
        public TextView f6149b;

        /* renamed from: c */
        public ImageView f6150c;

        /* renamed from: d */
        public DSPDKPlayerView f6151d;

        /* renamed from: e */
        public FrameLayout f6152e;

        /* renamed from: f */
        public ImageView f6153f;

        /* renamed from: g */
        public final LabelsView f6154g;

        /* renamed from: h */
        public final View f6155h;

        /* renamed from: i */
        public final View f6156i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1144b(View view) {
            super(view);
            C5964j.m2153e(view, "itemView");
            View findViewById = view.findViewById(R.id.dsp_dk_view);
            C5964j.m2154d(findViewById, "itemView.findViewById(R.id.dsp_dk_view)");
            DSPDKPlayerView dSPDKPlayerView = (DSPDKPlayerView) findViewById;
            this.f6151d = dSPDKPlayerView;
            View findViewById2 = dSPDKPlayerView.findViewById(R.id.tv_title);
            C5964j.m2154d(findViewById2, "mTikTokView.findViewById(R.id.tv_title)");
            this.f6149b = (TextView) findViewById2;
            View findViewById3 = this.f6151d.findViewById(R.id.iv_thumb);
            C5964j.m2154d(findViewById3, "mTikTokView.findViewById(R.id.iv_thumb)");
            this.f6150c = (ImageView) findViewById3;
            View findViewById4 = this.f6151d.findViewById(R.id.dsp_user_avatar);
            C5964j.m2154d(findViewById4, "mTikTokView.findViewById(R.id.dsp_user_avatar)");
            this.f6153f = (ImageView) findViewById4;
            View findViewById5 = view.findViewById(R.id.container);
            C5964j.m2154d(findViewById5, "itemView.findViewById(R.id.container)");
            this.f6152e = (FrameLayout) findViewById5;
            View findViewById6 = this.f6151d.findViewById(R.id.dsp_tags_container);
            C5964j.m2154d(findViewById6, "mTikTokView.findViewById(R.id.dsp_tags_container)");
            this.f6154g = (LabelsView) findViewById6;
            View findViewById7 = this.f6151d.findViewById(R.id.go_to_charge_vip_btn);
            C5964j.m2154d(findViewById7, "mTikTokView.findViewById….id.go_to_charge_vip_btn)");
            this.f6155h = findViewById7;
            View findViewById8 = this.f6151d.findViewById(R.id.dsp_see_long_video_btn);
            C5964j.m2154d(findViewById8, "mTikTokView.findViewById…d.dsp_see_long_video_btn)");
            this.f6156i = findViewById8;
            view.setTag(this);
        }
    }

    public XiaoHuangShuDSPAdapter(Fragment mVar, AbstractC1143a aVar) {
        C5964j.m2153e(mVar, "fragment");
        C5964j.m2153e(aVar, "adapterClickListener");
        this.f6145a = mVar;
        this.f6146b = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.f6147c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onBindViewHolder(C1144b bVar, int i) {
        C1144b bVar2 = bVar;
        C5964j.m2153e(bVar2, "holder");
        final XiaoHuangShuVideo xiaoHuangShuVideo = this.f6147c.get(i);
        bVar2.f6156i.setVisibility(4);
        Fragment mVar = this.f6145a;
        RequestOptions fVar = C1560v0.f7749a;
        GlideUtil.m2234a(mVar, fVar, bVar2.f6150c, xiaoHuangShuVideo.getVideoCover());
        bVar2.f6149b.setText(xiaoHuangShuVideo.getNote_title());
        bVar2.f6148a = i;
        ImageView imageView = bVar2.f6153f;
        GlideUtil.m2234a(this.f6145a, fVar, imageView, xiaoHuangShuVideo.getAvatar());
        imageView.setOnClickListener(new View.OnClickListener() { // from class: tencent.bo.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XiaoHuangShuDSPAdapter qVar = XiaoHuangShuDSPAdapter.this;
                XiaoHuangShuVideo xiaoHuangShuVideo2 = xiaoHuangShuVideo;
                C5964j.m2153e(qVar, "this$0");
                C5964j.m2153e(xiaoHuangShuVideo2, "$item");
                qVar.f6146b.mo9652b(xiaoHuangShuVideo2);
            }
        });
        if (xiaoHuangShuVideo.getTopic_id() != null) {
            String topic_title = xiaoHuangShuVideo.getTopic_title();
            if (!(topic_title == null || topic_title.length() == 0)) {
                bVar2.f6154g.setVisibility(0);
                LabelsView labelsView = bVar2.f6154g;
                labelsView.m12040h(RxJavaPlugins.m7681j(xiaoHuangShuVideo), C1130c.f6128a);
                labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.bo.b
                    @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                    /* renamed from: a */
                    public final void mo514a(TextView textView, Object obj, int i2) {
                        XiaoHuangShuDSPAdapter qVar = XiaoHuangShuDSPAdapter.this;
                        C5964j.m2153e(qVar, "this$0");
                        XiaoHuangShuDSPAdapter.AbstractC1143a aVar = qVar.f6146b;
                        C5964j.m2154d(obj, "data");
                        aVar.mo9653a(obj);
                    }
                });
                bVar2.f6155h.setOnClickListener(new View.OnClickListener() { // from class: tencent.bo.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        XiaoHuangShuDSPAdapter qVar = XiaoHuangShuDSPAdapter.this;
                        C5964j.m2153e(qVar, "this$0");
                        qVar.f6145a.m926W0(outline.m3633d(qVar.f6145a, "fragment.requireActivity()"));
                    }
                });
            }
        }
        bVar2.f6154g.setVisibility(8);
        bVar2.f6155h.setOnClickListener(new View.OnClickListener() { // from class: tencent.bo.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XiaoHuangShuDSPAdapter qVar = XiaoHuangShuDSPAdapter.this;
                C5964j.m2153e(qVar, "this$0");
                qVar.f6145a.m926W0(outline.m3633d(qVar.f6145a, "fragment.requireActivity()"));
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public C1144b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C1144b(outline.m3627g(viewGroup, "parent", R.layout.dsp_dk_item_video, viewGroup, false, "from(parent.context).inf…tem_video, parent, false)"));
    }
}
