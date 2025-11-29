package tencent.p783yf;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHChannel;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHVideo;
import com.qq.ssw6.R;
import tencent.p127dc.C1541m;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p195fg.KHUtil;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.yf.k */
/* loaded from: classes.dex */
public final class KHIndexAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {

    /* renamed from: s */
    public final Fragment f26495s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KHIndexAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f26495s = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        KHVideo kHVideo = (KHVideo) aVar.f9906b;
        baseViewHolder.setText(R.id.video_title, kHVideo.getTitle());
        GlideUtil.m2234a(this.f26495s, C1541m.f7641a, (ImageView) baseViewHolder.getView(R.id.video_img), kHVideo.getCover());
        baseViewHolder.setText(R.id.video_score, KHUtil.m8562d(kHVideo.getVisits()));
        baseViewHolder.setText(R.id.video_duration, kHVideo.getTimes());
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar2, "item");
        ((TextView) baseViewHolder.getView(R.id.header_content)).setText(((KHChannel) aVar2.f9906b).getName());
    }
}
