package tencent.p728wm;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoVideo;
import com.qq.ssw6.R;
import tencent.p127dc.C1546o0;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p605sn.XJUtil;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.wm.h */
/* loaded from: classes.dex */
public final class WoWoIndexAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {

    /* renamed from: s */
    public final Fragment f23827s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WoWoIndexAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f23827s = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        WoWoVideo woWoVideo = (WoWoVideo) aVar.f9906b;
        baseViewHolder.setText(R.id.video_title, woWoVideo.getVideoName());
        GlideUtil.m2234a(this.f23827s, C1546o0.f7671a, (ImageView) baseViewHolder.getView(R.id.video_img), woWoVideo.getVideoCover());
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar2, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.header_content);
        textView.setText((String) aVar2.f9906b);
        textView.setTextColor(XJUtil.m3453y(R.color.black));
    }
}
