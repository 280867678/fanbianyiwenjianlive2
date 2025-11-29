package tencent.p107co;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1560v0;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.co.l */
/* loaded from: classes.dex */
public final class XiaoHuangShuDSPVideosListAdapter extends BaseQuickAdapter<XiaoHuangShuVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f7017q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiaoHuangShuDSPVideosListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f7017q = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, XiaoHuangShuVideo xiaoHuangShuVideo) {
        XiaoHuangShuVideo xiaoHuangShuVideo2 = xiaoHuangShuVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(xiaoHuangShuVideo2, "video");
        baseViewHolder.setText(R.id.video_title, xiaoHuangShuVideo2.getNote_title());
        GlideUtil.m2234a(this.f7017q, C1560v0.f7750b, (ImageView) baseViewHolder.getView(R.id.video_img), xiaoHuangShuVideo2.getVideoThumbnailUrl());
    }
}
