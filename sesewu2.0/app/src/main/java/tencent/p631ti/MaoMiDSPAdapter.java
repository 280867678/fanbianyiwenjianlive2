package tencent.p631ti;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.maomi.model.MaoMiDSPVideo;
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

/* renamed from: tencent.ti.j */
/* loaded from: classes.dex */
public final class MaoMiDSPAdapter extends RecyclerView.AbstractC0158g<C5507b> {

    /* renamed from: a */
    public final Fragment f20797a;

    /* renamed from: b */
    public final AbstractC5506a f20798b;

    /* renamed from: c */
    public final List<MaoMiDSPVideo> f20799c = new ArrayList();

    /* compiled from: MaoMiDSPAdapter.kt */
    /* renamed from: tencent.ti.j$a */
    /* loaded from: classes.dex */
    public interface AbstractC5506a {
        /* renamed from: b */
        void mo3306b(Object obj);
    }

    /* compiled from: MaoMiDSPAdapter.kt */
    /* renamed from: tencent.ti.j$b */
    /* loaded from: classes.dex */
    public static final class C5507b extends RecyclerView.AbstractC0155d0 {

        /* renamed from: a */
        public int f20800a;

        /* renamed from: b */
        public TextView f20801b;

        /* renamed from: c */
        public ImageView f20802c;

        /* renamed from: d */
        public DSPDKPlayerView f20803d;

        /* renamed from: e */
        public FrameLayout f20804e;

        /* renamed from: f */
        public ImageView f20805f;

        /* renamed from: g */
        public final LabelsView f20806g;

        /* renamed from: h */
        public final View f20807h;

        /* renamed from: i */
        public final View f20808i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5507b(View view) {
            super(view);
            C5964j.m2153e(view, "itemView");
            View findViewById = view.findViewById(R.id.dsp_dk_view);
            C5964j.m2154d(findViewById, "itemView.findViewById(R.id.dsp_dk_view)");
            DSPDKPlayerView dSPDKPlayerView = (DSPDKPlayerView) findViewById;
            this.f20803d = dSPDKPlayerView;
            View findViewById2 = dSPDKPlayerView.findViewById(R.id.tv_title);
            C5964j.m2154d(findViewById2, "mTikTokView.findViewById(R.id.tv_title)");
            this.f20801b = (TextView) findViewById2;
            View findViewById3 = this.f20803d.findViewById(R.id.iv_thumb);
            C5964j.m2154d(findViewById3, "mTikTokView.findViewById(R.id.iv_thumb)");
            this.f20802c = (ImageView) findViewById3;
            View findViewById4 = this.f20803d.findViewById(R.id.dsp_user_avatar);
            C5964j.m2154d(findViewById4, "mTikTokView.findViewById(R.id.dsp_user_avatar)");
            this.f20805f = (ImageView) findViewById4;
            View findViewById5 = view.findViewById(R.id.container);
            C5964j.m2154d(findViewById5, "itemView.findViewById(R.id.container)");
            this.f20804e = (FrameLayout) findViewById5;
            View findViewById6 = this.f20803d.findViewById(R.id.dsp_tags_container);
            C5964j.m2154d(findViewById6, "mTikTokView.findViewById(R.id.dsp_tags_container)");
            this.f20806g = (LabelsView) findViewById6;
            View findViewById7 = this.f20803d.findViewById(R.id.go_to_charge_vip_btn);
            C5964j.m2154d(findViewById7, "mTikTokView.findViewById….id.go_to_charge_vip_btn)");
            this.f20807h = findViewById7;
            View findViewById8 = this.f20803d.findViewById(R.id.dsp_see_long_video_btn);
            C5964j.m2154d(findViewById8, "mTikTokView.findViewById…d.dsp_see_long_video_btn)");
            this.f20808i = findViewById8;
            view.setTag(this);
        }
    }

    public MaoMiDSPAdapter(Fragment mVar, AbstractC5506a aVar) {
        C5964j.m2153e(mVar, "fragment");
        C5964j.m2153e(aVar, "adapterClickListener");
        this.f20797a = mVar;
        this.f20798b = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.f20799c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onBindViewHolder(C5507b bVar, int i) {
        C5507b bVar2 = bVar;
        C5964j.m2153e(bVar2, "holder");
        final MaoMiDSPVideo maoMiDSPVideo = this.f20799c.get(i);
        bVar2.f20808i.setVisibility(4);
        Fragment mVar = this.f20797a;
        RequestOptions fVar = C1560v0.f7749a;
        GlideUtil.m2234a(mVar, fVar, bVar2.f20802c, maoMiDSPVideo.getVideo_img());
        bVar2.f20801b.setText(maoMiDSPVideo.getContent());
        bVar2.f20800a = i;
        ImageView imageView = bVar2.f20805f;
        GlideUtil.m2234a(this.f20797a, fVar, imageView, maoMiDSPVideo.getUser().getPhoto());
        imageView.setOnClickListener(new View.OnClickListener() { // from class: tencent.ti.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MaoMiDSPAdapter jVar = MaoMiDSPAdapter.this;
                MaoMiDSPVideo maoMiDSPVideo2 = maoMiDSPVideo;
                C5964j.m2153e(jVar, "this$0");
                C5964j.m2153e(maoMiDSPVideo2, "$item");
                jVar.f20798b.mo3306b(maoMiDSPVideo2.getUser());
            }
        });
        bVar2.f20806g.setVisibility(8);
        bVar2.f20807h.setOnClickListener(new View.OnClickListener() { // from class: tencent.ti.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MaoMiDSPAdapter jVar = MaoMiDSPAdapter.this;
                C5964j.m2153e(jVar, "this$0");
                jVar.f20797a.m926W0(outline.m3633d(jVar.f20797a, "fragment.requireActivity()"));
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public C5507b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5507b(outline.m3627g(viewGroup, "parent", R.layout.dsp_dk_item_video, viewGroup, false, "from(parent.context).inf…tem_video, parent, false)"));
    }
}
