package tencent.p097ce;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.bale.api.model.BLVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1519c;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.ce.h */
/* loaded from: classes.dex */
public final class BLTuiJianListAdapter extends BaseQuickAdapter<BLVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f6809q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BLTuiJianListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f6809q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, BLVideo bLVideo) {
        BLVideo bLVideo2 = bLVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(bLVideo2, "video");
        baseViewHolder.setText(R.id.video_title, bLVideo2.getTitle());
        String url = bLVideo2.getCoverbase64().getUrl();
        C5964j.m2153e(url, "imageUrl");
        String str = "BL210526:" + url;
        C5964j.m2154d(str, "pack(imageUrl)");
        GlideUtil.m2234a(this.f6809q, C1519c.f7531a, (ImageView) baseViewHolder.getView(R.id.video_img), str);
    }
}
