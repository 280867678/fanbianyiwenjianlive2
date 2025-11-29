package tencent.p815zg;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouZhiBoPlatform;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1524d1;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.zg.f */
/* loaded from: classes.dex */
public final class KuaiGouZhiBoPlatformAdapter extends BaseQuickAdapter<KuaiGouZhiBoPlatform, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f27486q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KuaiGouZhiBoPlatformAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f27486q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, KuaiGouZhiBoPlatform kuaiGouZhiBoPlatform) {
        KuaiGouZhiBoPlatform kuaiGouZhiBoPlatform2 = kuaiGouZhiBoPlatform;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(kuaiGouZhiBoPlatform2, "actor");
        baseViewHolder.setText(R.id.video_title, kuaiGouZhiBoPlatform2.getPlatform());
        GlideUtil.m2234a(this.f27486q, C1524d1.f7556a, (ImageView) baseViewHolder.getView(R.id.video_img), kuaiGouZhiBoPlatform2.getImage());
    }
}
