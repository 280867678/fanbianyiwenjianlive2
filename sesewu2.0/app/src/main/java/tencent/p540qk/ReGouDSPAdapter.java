package tencent.p540qk;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.donkingliang.labels.LabelsView;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouDSPVideo;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouTag;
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

/* renamed from: tencent.qk.o */
/* loaded from: classes.dex */
public final class ReGouDSPAdapter extends RecyclerView.AbstractC0158g<C4675b> {

    /* renamed from: a */
    public final Fragment f18237a;

    /* renamed from: b */
    public final AbstractC4674a f18238b;

    /* renamed from: c */
    public final List<ReGouDSPVideo> f18239c = new ArrayList();

    /* compiled from: ReGouDSPAdapter.kt */
    /* renamed from: tencent.qk.o$a */
    /* loaded from: classes.dex */
    public interface AbstractC4674a {
        /* renamed from: a */
        void mo4501a(Object obj);

        /* renamed from: b */
        void mo4500b(Object obj);
    }

    /* compiled from: ReGouDSPAdapter.kt */
    /* renamed from: tencent.qk.o$b */
    /* loaded from: classes.dex */
    public static final class C4675b extends RecyclerView.AbstractC0155d0 {

        /* renamed from: a */
        public int f18240a;

        /* renamed from: b */
        public TextView f18241b;

        /* renamed from: c */
        public ImageView f18242c;

        /* renamed from: d */
        public DSPDKPlayerView f18243d;

        /* renamed from: e */
        public FrameLayout f18244e;

        /* renamed from: f */
        public ImageView f18245f;

        /* renamed from: g */
        public final LabelsView f18246g;

        /* renamed from: h */
        public final View f18247h;

        /* renamed from: i */
        public final View f18248i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4675b(View view) {
            super(view);
            C5964j.m2153e(view, "itemView");
            View findViewById = view.findViewById(R.id.dsp_dk_view);
            C5964j.m2154d(findViewById, "itemView.findViewById(R.id.dsp_dk_view)");
            DSPDKPlayerView dSPDKPlayerView = (DSPDKPlayerView) findViewById;
            this.f18243d = dSPDKPlayerView;
            View findViewById2 = dSPDKPlayerView.findViewById(R.id.tv_title);
            C5964j.m2154d(findViewById2, "mTikTokView.findViewById(R.id.tv_title)");
            this.f18241b = (TextView) findViewById2;
            View findViewById3 = this.f18243d.findViewById(R.id.iv_thumb);
            C5964j.m2154d(findViewById3, "mTikTokView.findViewById(R.id.iv_thumb)");
            this.f18242c = (ImageView) findViewById3;
            View findViewById4 = this.f18243d.findViewById(R.id.dsp_user_avatar);
            C5964j.m2154d(findViewById4, "mTikTokView.findViewById(R.id.dsp_user_avatar)");
            this.f18245f = (ImageView) findViewById4;
            View findViewById5 = view.findViewById(R.id.container);
            C5964j.m2154d(findViewById5, "itemView.findViewById(R.id.container)");
            this.f18244e = (FrameLayout) findViewById5;
            View findViewById6 = this.f18243d.findViewById(R.id.dsp_tags_container);
            C5964j.m2154d(findViewById6, "mTikTokView.findViewById(R.id.dsp_tags_container)");
            this.f18246g = (LabelsView) findViewById6;
            View findViewById7 = this.f18243d.findViewById(R.id.go_to_charge_vip_btn);
            C5964j.m2154d(findViewById7, "mTikTokView.findViewById….id.go_to_charge_vip_btn)");
            this.f18247h = findViewById7;
            View findViewById8 = this.f18243d.findViewById(R.id.dsp_see_long_video_btn);
            C5964j.m2154d(findViewById8, "mTikTokView.findViewById…d.dsp_see_long_video_btn)");
            this.f18248i = findViewById8;
            view.setTag(this);
        }
    }

    public ReGouDSPAdapter(Fragment mVar, AbstractC4674a aVar) {
        C5964j.m2153e(mVar, "fragment");
        C5964j.m2153e(aVar, "adapterClickListener");
        this.f18237a = mVar;
        this.f18238b = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.f18239c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onBindViewHolder(C4675b bVar, int i) {
        C4675b bVar2 = bVar;
        C5964j.m2153e(bVar2, "holder");
        final ReGouDSPVideo reGouDSPVideo = this.f18239c.get(i);
        bVar2.f18248i.setVisibility(4);
        Fragment mVar = this.f18237a;
        RequestOptions fVar = C1560v0.f7749a;
        GlideUtil.m2234a(mVar, fVar, bVar2.f18242c, reGouDSPVideo.getPoster());
        bVar2.f18241b.setText(reGouDSPVideo.getName());
        bVar2.f18240a = i;
        ImageView imageView = bVar2.f18245f;
        GlideUtil.m2234a(this.f18237a, fVar, imageView, reGouDSPVideo.getUserInfoVo().getAvatar());
        imageView.setOnClickListener(new View.OnClickListener() { // from class: tencent.qk.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReGouDSPAdapter oVar = ReGouDSPAdapter.this;
                ReGouDSPVideo reGouDSPVideo2 = reGouDSPVideo;
                C5964j.m2153e(oVar, "this$0");
                C5964j.m2153e(reGouDSPVideo2, "$item");
                oVar.f18238b.mo4500b(reGouDSPVideo2.getUserInfoVo());
            }
        });
        ArrayList arrayList = new ArrayList();
        List<ReGouTag> vlogTagsVoList = reGouDSPVideo.getVlogTagsVoList();
        if (vlogTagsVoList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : vlogTagsVoList) {
                if (((ReGouTag) obj).getId() != 0) {
                    arrayList2.add(obj);
                }
            }
            arrayList.addAll(arrayList2);
        }
        if (arrayList.isEmpty()) {
            bVar2.f18246g.setVisibility(8);
        } else {
            bVar2.f18246g.setVisibility(0);
            LabelsView labelsView = bVar2.f18246g;
            labelsView.m12040h(arrayList, C4663c.f18221a);
            labelsView.setOnLabelClickListener(new LabelsView.AbstractC0283c() { // from class: tencent.qk.a
                @Override // com.donkingliang.labels.LabelsView.AbstractC0283c
                /* renamed from: a */
                public final void mo514a(TextView textView, Object obj2, int i2) {
                    ReGouDSPAdapter oVar = ReGouDSPAdapter.this;
                    C5964j.m2153e(oVar, "this$0");
                    ReGouDSPAdapter.AbstractC4674a aVar = oVar.f18238b;
                    C5964j.m2154d(obj2, "data");
                    aVar.mo4501a(obj2);
                }
            });
        }
        bVar2.f18247h.setOnClickListener(new View.OnClickListener() { // from class: tencent.qk.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReGouDSPAdapter oVar = ReGouDSPAdapter.this;
                C5964j.m2153e(oVar, "this$0");
                oVar.f18237a.m926W0(outline.m3633d(oVar.f18237a, "fragment.requireActivity()"));
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public C4675b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4675b(outline.m3627g(viewGroup, "parent", R.layout.dsp_dk_item_video, viewGroup, false, "from(parent.context).inf…tem_video, parent, false)"));
    }
}
