package tencent.p451no;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1537k;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.no.p */
/* loaded from: classes.dex */
public final class XiongMaoAVSearchRecommendAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: s */
    public final Fragment f15001s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiongMaoAVSearchRecommendAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f15001s = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        XiongMaoVideo xiongMaoVideo = (XiongMaoVideo) aVar.f9906b;
        TextView textView = (TextView) baseViewHolder.getView(R.id.video_title);
        textView.setText(xiongMaoVideo.getTitle());
        textView.setTextColor(textView.getResources().getColor(R.color.black));
        String img = xiongMaoVideo.getImg();
        C5964j.m2153e(img, "originalImgPath");
        GlideUtil.m2234a(this.f15001s, C1537k.f7616a, (ImageView) baseViewHolder.getView(R.id.video_img), C5964j.m2149i("XIONGMAO211120:", img));
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar2, "item");
        ((TextView) baseViewHolder.getView(R.id.header_content)).setText((String) aVar2.f9906b);
        ((TextView) baseViewHolder.getView(R.id.header_more)).setVisibility(8);
        ((ImageView) baseViewHolder.getView(R.id.header_more_icon)).setVisibility(8);
    }
}
