package tencent.p607sp;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDVideo;
import com.qq.ssw6.R;
import tencent.p127dc.C1559v;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.sp.n */
/* loaded from: classes.dex */
public final class ZYDSearchAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {

    /* renamed from: s */
    public final Fragment f20393s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZYDSearchAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f20393s = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        ZYDVideo zYDVideo = (ZYDVideo) aVar.f9906b;
        ((TextView) baseViewHolder.getView(R.id.video_title)).setText(zYDVideo.getTitle());
        GlideUtil.m2234a(this.f20393s, C1559v.f7744a, (ImageView) baseViewHolder.getView(R.id.video_img), zYDVideo.getThumb());
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar2, "item");
        ((TextView) baseViewHolder.getView(R.id.title)).setText((String) aVar2.f9906b);
    }
}
