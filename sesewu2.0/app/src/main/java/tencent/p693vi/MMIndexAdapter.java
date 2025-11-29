package tencent.p693vi;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.maomi.model.MMCollectionModel;
import com.qq.ssw.v2.nidongde.maomi.model.MMVideo;
import com.qq.ssw6.R;
import tencent.p127dc.C1559v;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.vi.g */
/* loaded from: classes.dex */
public final class MMIndexAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {

    /* renamed from: s */
    public final Fragment f22649s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMIndexAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f22649s = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        MMVideo mMVideo = (MMVideo) aVar.f9906b;
        baseViewHolder.setText(R.id.video_title, mMVideo.getName());
        GlideUtil.m2234a(this.f22649s, C1559v.f7744a, (ImageView) baseViewHolder.getView(R.id.video_img), mMVideo.getImage());
        baseViewHolder.setText(R.id.video_score, String.valueOf(mMVideo.getRate()));
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar2, "item");
        baseViewHolder.setText(R.id.header_content, ((MMCollectionModel) aVar2.f9906b).getName());
    }
}
