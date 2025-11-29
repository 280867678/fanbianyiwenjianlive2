package tencent.p420mo;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoAVRecommendItem;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1537k;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.mo.h */
/* loaded from: classes.dex */
public final class XiongMaoAVRecommencdAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: s */
    public final Fragment f13948s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiongMaoAVRecommencdAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f13948s = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        XiongMaoVideo xiongMaoVideo = (XiongMaoVideo) aVar.f9906b;
        baseViewHolder.setText(R.id.video_title, xiongMaoVideo.getTitle());
        String img = xiongMaoVideo.getImg();
        C5964j.m2153e(img, "originalImgPath");
        GlideUtil.m2234a(this.f13948s, C1537k.f7616a, (ImageView) baseViewHolder.getView(R.id.video_img), C5964j.m2149i("XIONGMAO211120:", img));
        baseViewHolder.getView(R.id.bottom_text_bg).setVisibility(4);
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar2, "item");
        XiongMaoAVRecommendItem xiongMaoAVRecommendItem = (XiongMaoAVRecommendItem) aVar2.f9906b;
        ((TextView) baseViewHolder.getView(R.id.header_content)).setText(xiongMaoAVRecommendItem.getName());
        boolean z = true;
        int i = 0;
        baseViewHolder.getView(R.id.header_more).setVisibility(xiongMaoAVRecommendItem.getId().length() == 0 ? 4 : 0);
        View view = baseViewHolder.getView(R.id.header_more_icon);
        if (xiongMaoAVRecommendItem.getId().length() != 0) {
            z = false;
        }
        if (z) {
            i = 4;
        }
        view.setVisibility(i);
    }
}
