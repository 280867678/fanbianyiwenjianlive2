package tencent.p753xg;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1533i;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.xg.g */
/* loaded from: classes.dex */
public final class KuaiGouVideosAdapter extends BaseQuickAdapter<KuaiGouVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f25434q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KuaiGouVideosAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f25434q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, KuaiGouVideo kuaiGouVideo) {
        KuaiGouVideo kuaiGouVideo2 = kuaiGouVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(kuaiGouVideo2, "item");
        ((TextView) baseViewHolder.getView(R.id.video_title)).setText(kuaiGouVideo2.getName());
        GlideUtil.m2234a(this.f25434q, C1533i.f7592a, (ImageView) baseViewHolder.getView(R.id.video_img), kuaiGouVideo2.getPicUrl());
    }
}
