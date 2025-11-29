package tencent.p754xh;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTVideoModel;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p095cc.CommonVideoAdapter;
import tencent.p127dc.C1559v;
import tencent.p127dc.C1565y;
import tencent.p605sn.XJUtil;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p723wh.LutubeHandler;
import tencent.p768y0.Fragment;

/* renamed from: tencent.xh.h */
/* loaded from: classes.dex */
public final class LTVideosAdapter extends CommonVideoAdapter<LTVideoModel, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f25448q;

    /* renamed from: r */
    public final boolean f25449r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LTVideosAdapter(Fragment mVar, boolean z, int i) {
        super(i, null, 2);
        C5964j.m2153e(mVar, "fragment");
        this.f25448q = mVar;
        this.f25449r = z;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        LTVideoModel lTVideoModel = (LTVideoModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(lTVideoModel, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.video_title);
        textView.setText(lTVideoModel.getVideo_title());
        if (!this.f25449r) {
            textView.setTextColor(XJUtil.m3453y(R.color.white));
        }
        GlideUtil.m2234a(this.f25448q, this.f25449r ? C1559v.f7744a : C1565y.f7783a, (ImageView) baseViewHolder.getView(R.id.video_img), LutubeHandler.f23749a.m1783c(lTVideoModel.getCover()));
    }
}
