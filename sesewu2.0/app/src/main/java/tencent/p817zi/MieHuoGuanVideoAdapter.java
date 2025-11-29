package tencent.p817zi;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.miehuoguan.api.model.MieHuoGuanVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p095cc.CommonVideoAdapter;
import tencent.p127dc.C1559v;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.zi.f */
/* loaded from: classes.dex */
public final class MieHuoGuanVideoAdapter extends CommonVideoAdapter<MieHuoGuanVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f27510q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MieHuoGuanVideoAdapter(Fragment mVar, int i) {
        super(i, null, 2);
        C5964j.m2153e(mVar, "fragment");
        this.f27510q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        MieHuoGuanVideo mieHuoGuanVideo = (MieHuoGuanVideo) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(mieHuoGuanVideo, "item");
        ((TextView) baseViewHolder.getView(R.id.video_title)).setText(mieHuoGuanVideo.getTitle());
        GlideUtil.m2234a(this.f27510q, C1559v.f7744a, (ImageView) baseViewHolder.getView(R.id.video_img), mieHuoGuanVideo.getPoster_small());
    }
}
