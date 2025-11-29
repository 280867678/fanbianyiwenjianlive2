package tencent.p354kk;

import android.content.res.ColorStateList;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouShouYeContentHeader;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouShouYeContentResponse;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1520c0;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p605sn.XJUtil;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.kk.t */
/* loaded from: classes.dex */
public final class QiYouVideoWithCategoryListAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: s */
    public final Fragment f12902s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QiYouVideoWithCategoryListAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f12902s = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        QiYouVideo qiYouVideo = (QiYouVideo) aVar.f9906b;
        TextView textView = (TextView) baseViewHolder.getView(R.id.video_title);
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.white));
        textView.setText(qiYouVideo.getTitle());
        baseViewHolder.setText(R.id.video_duration, qiYouVideo.getDurationStr());
        GlideUtil.m2234a(this.f12902s, C1520c0.f7534a, (ImageView) baseViewHolder.getView(R.id.video_img), C5964j.m2149i("KS_IMG:", qiYouVideo.getImgUrl()));
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar2, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.header_content);
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.white));
        QiYouShouYeContentHeader header = ((QiYouShouYeContentResponse) aVar2.f9906b).getHeader();
        textView.setText(header == null ? null : header.getTitle());
        textView.setCompoundDrawableTintList(ColorStateList.valueOf(XJUtil.m3453y(R.color.qiyou_indication_selected)));
        ((TextView) baseViewHolder.getView(R.id.header_more)).setTextColor(m8745e().getResources().getColor(R.color.qiyou_gray_text_color));
        ((ImageView) baseViewHolder.getView(R.id.header_more_icon)).setImageTintList(ColorStateList.valueOf(m8745e().getResources().getColor(R.color.qiyou_gray_text_color)));
    }
}
