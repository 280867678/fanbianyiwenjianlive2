package tencent.p692vh;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTVideoModel;
import com.qq.ssw6.R;
import tencent.p127dc.C1559v;
import tencent.p127dc.C1565y;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p605sn.XJUtil;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p723wh.LutubeHandler;
import tencent.p768y0.Fragment;

/* renamed from: tencent.vh.m */
/* loaded from: classes.dex */
public final class LTSearchAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {

    /* renamed from: s */
    public final Fragment f22631s;

    /* renamed from: t */
    public final boolean f22632t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LTSearchAdapter(Fragment mVar, boolean z, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f22631s = mVar;
        this.f22632t = z;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        LTVideoModel lTVideoModel = (LTVideoModel) aVar.f9906b;
        TextView textView = (TextView) baseViewHolder.getView(R.id.video_title);
        textView.setText(lTVideoModel.getVideo_title());
        if (!this.f22632t) {
            textView.setTextColor(XJUtil.m3453y(R.color.white));
        }
        GlideUtil.m2234a(this.f22631s, this.f22632t ? C1559v.f7744a : C1565y.f7783a, (ImageView) baseViewHolder.getView(R.id.video_img), LutubeHandler.f23749a.m1783c(lTVideoModel.getCover()));
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar2, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.header_content);
        textView.setText((String) aVar2.f9906b);
        textView.setTextColor(m8745e().getResources().getColor(this.f22632t ? R.color.black : R.color.white));
        baseViewHolder.getView(R.id.header_more).setVisibility(4);
        baseViewHolder.getView(R.id.header_more_icon).setVisibility(4);
    }
}
