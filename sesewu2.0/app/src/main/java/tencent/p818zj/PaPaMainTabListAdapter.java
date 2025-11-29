package tencent.p818zj;

import android.content.res.ColorStateList;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaMainTabVideoResponse;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaVideo;
import com.qq.ssw6.R;
import tencent.p127dc.C1519c;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p605sn.XJUtil;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.zj.o */
/* loaded from: classes.dex */
public final class PaPaMainTabListAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {

    /* renamed from: s */
    public final Fragment f27538s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaPaMainTabListAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f27538s = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        PaPaVideo paPaVideo = (PaPaVideo) aVar.f9906b;
        baseViewHolder.setText(R.id.video_title, paPaVideo.getV_title());
        GlideUtil.m2234a(this.f27538s, C1519c.f7531a, (ImageView) baseViewHolder.getView(R.id.video_img), paPaVideo.getV_cover());
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar2, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.header_content);
        textView.setText(((PaPaMainTabVideoResponse) aVar2.f9906b).getPa_name());
        textView.setCompoundDrawableTintList(ColorStateList.valueOf(XJUtil.m3453y(R.color.bl_text_sel_color)));
    }
}
