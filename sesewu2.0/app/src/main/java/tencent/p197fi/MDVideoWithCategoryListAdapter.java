package tencent.p197fi;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDVideo;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDVideoWithCategory;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1537k;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p583s1.outline;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.fi.p */
/* loaded from: classes.dex */
public final class MDVideoWithCategoryListAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: s */
    public final Fragment f9327s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDVideoWithCategoryListAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f9327s = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        MDVideo mDVideo = (MDVideo) aVar.f9906b;
        baseViewHolder.setText(R.id.video_title, mDVideo.getVod_name());
        baseViewHolder.setText(R.id.video_duration, mDVideo.getVod_length());
        GlideUtil.m2234a(this.f9327s, C1537k.f7616a, (ImageView) baseViewHolder.getView(R.id.video_img), mDVideo.getImageUrl());
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar2, "item");
        MDVideoWithCategory mDVideoWithCategory = (MDVideoWithCategory) aVar2.f9906b;
        ((TextView) baseViewHolder.getView(R.id.header_content)).setText(mDVideoWithCategory.getNav_title());
        StringBuilder P = outline.m3650P(' ');
        P.append(mDVideoWithCategory.getNav_amount());
        P.append("部 ");
        ((TextView) baseViewHolder.getView(R.id.header_more)).setText(P.toString());
    }
}
