package tencent.p697vm;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1546o0;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.vm.n */
/* loaded from: classes.dex */
public final class WoWoVideoAdapter extends BaseQuickAdapter<WoWoVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f22704q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WoWoVideoAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f22704q = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, WoWoVideo woWoVideo) {
        WoWoVideo woWoVideo2 = woWoVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(woWoVideo2, "video");
        baseViewHolder.setText(R.id.video_title, woWoVideo2.getVideoName());
        GlideUtil.m2234a(this.f22704q, C1546o0.f7671a, (ImageView) baseViewHolder.getView(R.id.video_img), woWoVideo2.getVideoCover());
    }
}
