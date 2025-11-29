package tencent.p729wn;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.xiangyao.api.model.XiangYaoVideo;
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

/* renamed from: tencent.wn.o */
/* loaded from: classes.dex */
public final class XiangYaoDSPAdapter extends RecyclerView.AbstractC0158g<C6266b> {

    /* renamed from: a */
    public final Fragment f23849a;

    /* renamed from: b */
    public final AbstractC6265a f23850b;

    /* renamed from: c */
    public final List<XiangYaoVideo> f23851c = new ArrayList();

    /* compiled from: XiangYaoDSPAdapter.kt */
    /* renamed from: tencent.wn.o$a */
    /* loaded from: classes.dex */
    public interface AbstractC6265a {
        /* renamed from: a */
        void mo1763a(Object obj);

        /* renamed from: b */
        void mo1762b(Object obj);
    }

    /* compiled from: XiangYaoDSPAdapter.kt */
    /* renamed from: tencent.wn.o$b */
    /* loaded from: classes.dex */
    public static final class C6266b extends RecyclerView.AbstractC0155d0 {

        /* renamed from: a */
        public int f23852a;

        /* renamed from: b */
        public TextView f23853b;

        /* renamed from: c */
        public ImageView f23854c;

        /* renamed from: d */
        public DSPDKPlayerView f23855d;

        /* renamed from: e */
        public FrameLayout f23856e;

        /* renamed from: f */
        public ImageView f23857f;

        /* renamed from: g */
        public final LabelsView f23858g;

        /* renamed from: h */
        public final View f23859h;

        /* renamed from: i */
        public final View f23860i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6266b(View view) {
            super(view);
            C5964j.m2153e(view, "itemView");
            View findViewById = view.findViewById(R.id.dsp_dk_view);
            C5964j.m2154d(findViewById, "itemView.findViewById(R.id.dsp_dk_view)");
            DSPDKPlayerView dSPDKPlayerView = (DSPDKPlayerView) findViewById;
            this.f23855d = dSPDKPlayerView;
            View findViewById2 = dSPDKPlayerView.findViewById(R.id.tv_title);
            C5964j.m2154d(findViewById2, "mTikTokView.findViewById(R.id.tv_title)");
            this.f23853b = (TextView) findViewById2;
            View findViewById3 = this.f23855d.findViewById(R.id.iv_thumb);
            C5964j.m2154d(findViewById3, "mTikTokView.findViewById(R.id.iv_thumb)");
            this.f23854c = (ImageView) findViewById3;
            View findViewById4 = this.f23855d.findViewById(R.id.dsp_user_avatar);
            C5964j.m2154d(findViewById4, "mTikTokView.findViewById(R.id.dsp_user_avatar)");
            this.f23857f = (ImageView) findViewById4;
            View findViewById5 = view.findViewById(R.id.container);
            C5964j.m2154d(findViewById5, "itemView.findViewById(R.id.container)");
            this.f23856e = (FrameLayout) findViewById5;
            View findViewById6 = this.f23855d.findViewById(R.id.dsp_tags_container);
            C5964j.m2154d(findViewById6, "mTikTokView.findViewById(R.id.dsp_tags_container)");
            this.f23858g = (LabelsView) findViewById6;
            View findViewById7 = this.f23855d.findViewById(R.id.go_to_charge_vip_btn);
            C5964j.m2154d(findViewById7, "mTikTokView.findViewById….id.go_to_charge_vip_btn)");
            this.f23859h = findViewById7;
            View findViewById8 = this.f23855d.findViewById(R.id.dsp_see_long_video_btn);
            C5964j.m2154d(findViewById8, "mTikTokView.findViewById…d.dsp_see_long_video_btn)");
            this.f23860i = findViewById8;
            view.setTag(this);
        }
    }

    public XiangYaoDSPAdapter(Fragment mVar, AbstractC6265a aVar) {
        C5964j.m2153e(mVar, "fragment");
        C5964j.m2153e(aVar, "adapterClickListener");
        this.f23849a = mVar;
        this.f23850b = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.f23851c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onBindViewHolder(C6266b bVar, int i) {
        C6266b bVar2 = bVar;
        C5964j.m2153e(bVar2, "holder");
        final XiangYaoVideo xiangYaoVideo = this.f23851c.get(i);
        bVar2.f23860i.setVisibility(4);
        Fragment mVar = this.f23849a;
        RequestOptions fVar = C1560v0.f7749a;
        GlideUtil.m2234a(mVar, fVar, bVar2.f23854c, xiangYaoVideo.getCover());
        bVar2.f23853b.setText(xiangYaoVideo.getTitle());
        bVar2.f23852a = i;
        ImageView imageView = bVar2.f23857f;
        GlideUtil.m2234a(this.f23849a, fVar, imageView, xiangYaoVideo.getAvatar());
        imageView.setOnClickListener(new View.OnClickListener() { // from class: tencent.wn.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XiangYaoDSPAdapter oVar = XiangYaoDSPAdapter.this;
                XiangYaoVideo xiangYaoVideo2 = xiangYaoVideo;
                C5964j.m2153e(oVar, "this$0");
                C5964j.m2153e(xiangYaoVideo2, "$item");
                oVar.f23850b.mo1762b(xiangYaoVideo2);
            }
        });
        LabelsView labelsView = bVar2.f23858g;
        labelsView.m12040h(xiangYaoVideo.getTags(), C6253b.f23834a);
        labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.wn.c
            @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
            /* renamed from: a */
            public final void mo514a(TextView textView, Object obj, int i2) {
                XiangYaoDSPAdapter oVar = XiangYaoDSPAdapter.this;
                C5964j.m2153e(oVar, "this$0");
                XiangYaoDSPAdapter.AbstractC6265a aVar = oVar.f23850b;
                C5964j.m2154d(obj, "data");
                aVar.mo1763a(obj);
            }
        });
        bVar2.f23859h.setOnClickListener(new View.OnClickListener() { // from class: tencent.wn.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XiangYaoDSPAdapter oVar = XiangYaoDSPAdapter.this;
                C5964j.m2153e(oVar, "this$0");
                oVar.f23849a.m926W0(outline.m3633d(oVar.f23849a, "fragment.requireActivity()"));
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public C6266b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C6266b(outline.m3627g(viewGroup, "parent", R.layout.dsp_dk_item_video, viewGroup, false, "from(parent.context).inf…tem_video, parent, false)"));
    }
}
