package tencent.p259hi;

import android.content.res.ColorStateList;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.adapter.ManManLuShouYeSection;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuComic;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1557u;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p605sn.XJUtil;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.hi.m */
/* loaded from: classes.dex */
public final class ManManLuComicsAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: s */
    public final Fragment f10335s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManManLuComicsAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f10335s = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        ManManLuComic manManLuComic = (ManManLuComic) aVar.f9906b;
        baseViewHolder.setText(R.id.video_title, manManLuComic.getTitle());
        GlideUtil.m2234a(this.f10335s, C1557u.f7726a, (ImageView) baseViewHolder.getView(R.id.video_img), manManLuComic.getImgUrl());
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar2, "item");
        ManManLuShouYeSection manManLuShouYeSection = (ManManLuShouYeSection) aVar2.f9906b;
        TextView textView = (TextView) baseViewHolder.getView(R.id.header_content);
        textView.setText(manManLuShouYeSection.getTitle());
        textView.setCompoundDrawableTintList(ColorStateList.valueOf(XJUtil.m3453y(R.color.smt_selected_color)));
        textView.setTextColor(-7829368);
        ((TextView) baseViewHolder.getView(R.id.header_more)).setTextColor(-7829368);
        if (C5964j.m2157a(manManLuShouYeSection.getActionFrom(), "REQUEST_DATA_ACTION_FROM_NO_MORE_CONTENT")) {
            ((TextView) baseViewHolder.getView(R.id.header_more)).setVisibility(4);
        }
    }
}
