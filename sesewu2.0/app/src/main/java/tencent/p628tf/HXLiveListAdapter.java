package tencent.p628tf;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXLiveModel;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1539l;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p659uf.HXImgUtil;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.tf.l */
/* loaded from: classes.dex */
public final class HXLiveListAdapter extends BaseQuickAdapter<HXLiveModel, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f20646q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HXLiveListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f20646q = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, HXLiveModel hXLiveModel) {
        HXLiveModel hXLiveModel2 = hXLiveModel;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(hXLiveModel2, "video");
        baseViewHolder.setText(R.id.video_title, hXLiveModel2.getTitle());
        baseViewHolder.setText(R.id.online_num, String.valueOf(hXLiveModel2.getOnline_num()));
        GlideUtil.m2234a(this.f20646q, C1539l.f7636a, (ImageView) baseViewHolder.getView(R.id.video_img), HXImgUtil.m3046b(hXLiveModel2.getThumb()));
    }
}
