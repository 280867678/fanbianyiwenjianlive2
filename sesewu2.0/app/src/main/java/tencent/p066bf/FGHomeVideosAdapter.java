package tencent.p066bf;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1533i;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.bf.p */
/* loaded from: classes.dex */
public final class FGHomeVideosAdapter extends BaseQuickAdapter<FGVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f6052q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FGHomeVideosAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f6052q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, FGVideo fGVideo) {
        FGVideo fGVideo2 = fGVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(fGVideo2, "item");
        ((TextView) baseViewHolder.getView(R.id.video_title)).setText(fGVideo2.getTitle());
        String thumb_cover = fGVideo2.getThumb_cover();
        GlideUtil.m2234a(this.f6052q, C1533i.f7592a, (ImageView) baseViewHolder.getView(R.id.video_img), "FiftyGrey:" + thumb_cover);
    }
}
