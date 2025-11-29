package tencent.p380lf;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.p009hg.api.model.HGShouYeSectionModel;
import com.qq.ssw.v2.nidongde.p009hg.api.model.HGVideo;
import com.qq.ssw6.R;
import tencent.p127dc.C1537k;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.lf.o */
/* loaded from: classes.dex */
public final class HGShouYeTabListAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {

    /* renamed from: s */
    public final Fragment f13314s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HGShouYeTabListAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f13314s = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        HGVideo hGVideo = (HGVideo) aVar.f9906b;
        baseViewHolder.setText(R.id.video_title, hGVideo.getMovName());
        baseViewHolder.setText(R.id.video_duration, hGVideo.getMins());
        GlideUtil.m2234a(this.f13314s, C1537k.f7616a, (ImageView) baseViewHolder.getView(R.id.video_img), C5964j.m2149i(C1537k.f7622g, hGVideo.getCover()));
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar2, "item");
        ((TextView) baseViewHolder.getView(R.id.header_content)).setText(((HGShouYeSectionModel) aVar2.f9906b).getName());
    }
}
