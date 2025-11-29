package tencent.p504pf;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1539l;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.pf.j */
/* loaded from: classes.dex */
public final class HXCategoryListAdapter extends BaseQuickAdapter<HXVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f17219q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HXCategoryListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f17219q = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, HXVideo hXVideo) {
        HXVideo hXVideo2 = hXVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(hXVideo2, "video");
        baseViewHolder.setText(R.id.video_title, hXVideo2.getTitle());
        GlideUtil.m2234a(this.f17219q, C1539l.f7636a, (ImageView) baseViewHolder.getView(R.id.video_img), hXVideo2.getThumb());
        baseViewHolder.setText(R.id.video_score, hXVideo2.getScore());
        baseViewHolder.setText(R.id.video_duration, hXVideo2.getDuration());
        baseViewHolder.getView(R.id.item_root).setBackgroundColor(this.f17219q.m939Q().getColor(R.color.xj_bg));
        baseViewHolder.getView(R.id.icon_bf).setVisibility(8);
    }
}
