package tencent.p544qo;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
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

/* renamed from: tencent.qo.p */
/* loaded from: classes.dex */
public final class XiongMaoDSPAdapter extends RecyclerView.AbstractC0158g<C4709b> {

    /* renamed from: a */
    public final Fragment f18383a;

    /* renamed from: b */
    public final AbstractC4708a f18384b;

    /* renamed from: c */
    public final List<XiongMaoVideo> f18385c = new ArrayList();

    /* compiled from: XiongMaoDSPAdapter.kt */
    /* renamed from: tencent.qo.p$a */
    /* loaded from: classes.dex */
    public interface AbstractC4708a {
        /* renamed from: a */
        void mo4487a(Object obj);

        /* renamed from: b */
        void mo4486b(Object obj);
    }

    /* compiled from: XiongMaoDSPAdapter.kt */
    /* renamed from: tencent.qo.p$b */
    /* loaded from: classes.dex */
    public static final class C4709b extends RecyclerView.AbstractC0155d0 {

        /* renamed from: a */
        public int f18386a;

        /* renamed from: b */
        public TextView f18387b;

        /* renamed from: c */
        public ImageView f18388c;

        /* renamed from: d */
        public DSPDKPlayerView f18389d;

        /* renamed from: e */
        public FrameLayout f18390e;

        /* renamed from: f */
        public ImageView f18391f;

        /* renamed from: g */
        public final LabelsView f18392g;

        /* renamed from: h */
        public final View f18393h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4709b(View view) {
            super(view);
            C5964j.m2153e(view, "itemView");
            View findViewById = view.findViewById(R.id.dsp_dk_view);
            C5964j.m2154d(findViewById, "itemView.findViewById(R.id.dsp_dk_view)");
            DSPDKPlayerView dSPDKPlayerView = (DSPDKPlayerView) findViewById;
            this.f18389d = dSPDKPlayerView;
            View findViewById2 = dSPDKPlayerView.findViewById(R.id.tv_title);
            C5964j.m2154d(findViewById2, "mTikTokView.findViewById(R.id.tv_title)");
            this.f18387b = (TextView) findViewById2;
            View findViewById3 = this.f18389d.findViewById(R.id.iv_thumb);
            C5964j.m2154d(findViewById3, "mTikTokView.findViewById(R.id.iv_thumb)");
            this.f18388c = (ImageView) findViewById3;
            View findViewById4 = this.f18389d.findViewById(R.id.dsp_user_avatar);
            C5964j.m2154d(findViewById4, "mTikTokView.findViewById(R.id.dsp_user_avatar)");
            this.f18391f = (ImageView) findViewById4;
            View findViewById5 = view.findViewById(R.id.container);
            C5964j.m2154d(findViewById5, "itemView.findViewById(R.id.container)");
            this.f18390e = (FrameLayout) findViewById5;
            View findViewById6 = this.f18389d.findViewById(R.id.dsp_tags_container);
            C5964j.m2154d(findViewById6, "mTikTokView.findViewById(R.id.dsp_tags_container)");
            this.f18392g = (LabelsView) findViewById6;
            View findViewById7 = this.f18389d.findViewById(R.id.go_to_charge_vip_btn);
            C5964j.m2154d(findViewById7, "mTikTokView.findViewById….id.go_to_charge_vip_btn)");
            this.f18393h = findViewById7;
            view.setTag(this);
        }
    }

    public XiongMaoDSPAdapter(Fragment mVar, AbstractC4708a aVar) {
        C5964j.m2153e(mVar, "fragment");
        C5964j.m2153e(aVar, "adapterClickListener");
        this.f18383a = mVar;
        this.f18384b = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.f18385c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onBindViewHolder(C4709b bVar, int i) {
        C4709b bVar2 = bVar;
        C5964j.m2153e(bVar2, "holder");
        final XiongMaoVideo xiongMaoVideo = this.f18385c.get(i);
        Fragment mVar = this.f18383a;
        RequestOptions fVar = C1560v0.f7749a;
        ImageView imageView = bVar2.f18388c;
        String img = xiongMaoVideo.getImg();
        C5964j.m2153e(img, "originalImgPath");
        GlideUtil.m2234a(mVar, fVar, imageView, C5964j.m2149i("XIONGMAO211120:", img));
        bVar2.f18387b.setText(xiongMaoVideo.getTitle());
        bVar2.f18386a = i;
        ImageView imageView2 = bVar2.f18391f;
        Fragment mVar2 = this.f18383a;
        String small_avatar = xiongMaoVideo.getUser_detail().getSmall_avatar();
        C5964j.m2153e(small_avatar, "originalImgPath");
        GlideUtil.m2234a(mVar2, fVar, imageView2, C5964j.m2149i("XIONGMAO211120:", small_avatar));
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: tencent.qo.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XiongMaoDSPAdapter pVar = XiongMaoDSPAdapter.this;
                XiongMaoVideo xiongMaoVideo2 = xiongMaoVideo;
                C5964j.m2153e(pVar, "this$0");
                C5964j.m2153e(xiongMaoVideo2, "$item");
                pVar.f18384b.mo4486b(xiongMaoVideo2);
            }
        });
        LabelsView labelsView = bVar2.f18392g;
        labelsView.m12040h(xiongMaoVideo.getTags(), C4697d.f18370a);
        labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.qo.a
            @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
            /* renamed from: a */
            public final void mo514a(TextView textView, Object obj, int i2) {
                XiongMaoDSPAdapter pVar = XiongMaoDSPAdapter.this;
                C5964j.m2153e(pVar, "this$0");
                XiongMaoDSPAdapter.AbstractC4708a aVar = pVar.f18384b;
                C5964j.m2154d(obj, "data");
                aVar.mo4487a(obj);
            }
        });
        bVar2.f18393h.setOnClickListener(new View.OnClickListener() { // from class: tencent.qo.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XiongMaoDSPAdapter pVar = XiongMaoDSPAdapter.this;
                C5964j.m2153e(pVar, "this$0");
                pVar.f18383a.m926W0(outline.m3633d(pVar.f18383a, "fragment.requireActivity()"));
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public C4709b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4709b(outline.m3627g(viewGroup, "parent", R.layout.dsp_dk_item_video, viewGroup, false, "from(parent.context).inf…tem_video, parent, false)"));
    }
}
