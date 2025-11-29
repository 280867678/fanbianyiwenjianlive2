package tencent.p450nn;

import android.content.res.ColorStateList;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJFenLeiModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1552r0;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p605sn.XJUtil;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.nn.n */
/* loaded from: classes.dex */
public final class XJPinDaoListAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: s */
    public final Fragment f14975s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XJPinDaoListAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f14975s = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        XJVideoModel xJVideoModel = (XJVideoModel) aVar.f9906b;
        baseViewHolder.setText(R.id.video_title, xJVideoModel.getTitle());
        GlideUtil.m2234a(this.f14975s, C1552r0.f7702a, (ImageView) baseViewHolder.getView(R.id.video_img), xJVideoModel.getCoverpic());
        baseViewHolder.setText(R.id.video_score, xJVideoModel.getScorenum());
        baseViewHolder.setText(R.id.video_duration, xJVideoModel.getDuration());
        baseViewHolder.getView(R.id.icon_bf).setVisibility(8);
        baseViewHolder.getView(R.id.icon_vip).setVisibility(C5964j.m2157a(xJVideoModel.getIsvip(), "1") ? 0 : 4);
        int o = XJUtil.m3463o(xJVideoModel);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.icon_definition);
        if (o == -1) {
            imageView.setVisibility(4);
            return;
        }
        imageView.setVisibility(0);
        imageView.setImageResource(o);
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar2, "item");
        XJFenLeiModel xJFenLeiModel = (XJFenLeiModel) aVar2.f9906b;
        TextView textView = (TextView) baseViewHolder.getView(R.id.header_content);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.header_more);
        textView.setText(xJFenLeiModel.getSpname());
        textView.setTextColor(m8745e().getResources().getColor(R.color.white));
        textView2.setText(C5964j.m2149i(xJFenLeiModel.getItemcount(), "部影片"));
        textView2.setTextColor(m8745e().getResources().getColor(R.color.xj_header_more_color));
        ((ImageView) baseViewHolder.getView(R.id.header_more_icon)).setImageTintList(ColorStateList.valueOf(m8745e().getResources().getColor(R.color.xj_header_more_color)));
    }
}
