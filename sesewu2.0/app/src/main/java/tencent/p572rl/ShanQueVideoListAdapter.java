package tencent.p572rl;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.shanque.api.model.ShanQueVideoInfo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1537k;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;
import tencent.p801z2.RequestOptions;

/* renamed from: tencent.rl.i */
/* loaded from: classes.dex */
public final class ShanQueVideoListAdapter extends BaseQuickAdapter<ShanQueVideoInfo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f20003q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShanQueVideoListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f20003q = mVar;
        m8748a(R.id.user_avatar, R.id.user_name);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, ShanQueVideoInfo shanQueVideoInfo) {
        ShanQueVideoInfo shanQueVideoInfo2 = shanQueVideoInfo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(shanQueVideoInfo2, "item");
        ((TextView) baseViewHolder.getView(R.id.video_title)).setText(shanQueVideoInfo2.getTitle());
        Fragment mVar = this.f20003q;
        RequestOptions fVar = C1537k.f7616a;
        GlideUtil.m2234a(mVar, fVar, (ImageView) baseViewHolder.getView(R.id.video_img), shanQueVideoInfo2.getThumb());
        ((TextView) baseViewHolder.getView(R.id.user_name)).setText(shanQueVideoInfo2.getUserinfo().getUser_nicename());
        GlideUtil.m2234a(this.f20003q, fVar, (ImageView) baseViewHolder.getView(R.id.user_avatar), shanQueVideoInfo2.getUserinfo().getAvatar());
    }
}
