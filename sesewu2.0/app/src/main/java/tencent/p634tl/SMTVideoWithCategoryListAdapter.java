package tencent.p634tl;

import android.content.res.ColorStateList;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTCategory;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1532h0;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p605sn.XJUtil;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.tl.j */
/* loaded from: classes.dex */
public final class SMTVideoWithCategoryListAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: s */
    public final Fragment f20846s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SMTVideoWithCategoryListAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f20846s = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        SMTVideo sMTVideo = (SMTVideo) aVar.f9906b;
        baseViewHolder.setText(R.id.video_title, sMTVideo.getTitle());
        baseViewHolder.setText(R.id.video_duration, sMTVideo.getDuration_str());
        GlideUtil.m2234a(this.f20846s, C1532h0.f7584a, (ImageView) baseViewHolder.getView(R.id.video_img), C5964j.m2149i("KS_IMG:", sMTVideo.getCover_thumb_full()));
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar2, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.header_content);
        textView.setText(((SMTCategory) aVar2.f9906b).getName());
        textView.setCompoundDrawableTintList(ColorStateList.valueOf(XJUtil.m3453y(R.color.smt_selected_color)));
        textView.setTextColor(-7829368);
        ((TextView) baseViewHolder.getView(R.id.header_more)).setTextColor(-7829368);
    }
}
