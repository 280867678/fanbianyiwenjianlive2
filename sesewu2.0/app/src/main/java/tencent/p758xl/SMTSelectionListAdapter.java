package tencent.p758xl;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1532h0;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.xl.h */
/* loaded from: classes.dex */
public final class SMTSelectionListAdapter extends BaseQuickAdapter<SMTVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f25520q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SMTSelectionListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f25520q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, SMTVideo sMTVideo) {
        SMTVideo sMTVideo2 = sMTVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(sMTVideo2, "video");
        baseViewHolder.setText(R.id.video_title, sMTVideo2.getTitle());
        baseViewHolder.setText(R.id.video_duration, sMTVideo2.getDuration_str());
        GlideUtil.m2234a(this.f25520q, C1532h0.f7584a, (ImageView) baseViewHolder.getView(R.id.video_img), C5964j.m2149i("KS_IMG:", sMTVideo2.getCover_thumb_full()));
    }
}
