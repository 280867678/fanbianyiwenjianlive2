package tencent.p568rh;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTVideoModel;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1559v;
import tencent.p127dc.C1565y;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p605sn.XJUtil;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p723wh.LutubeHandler;
import tencent.p768y0.Fragment;

/* renamed from: tencent.rh.h */
/* loaded from: classes.dex */
public final class LTVideosListAdapter extends BaseQuickAdapter<LTVideoModel, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f19930q;

    /* renamed from: r */
    public final boolean f19931r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LTVideosListAdapter(Fragment mVar, boolean z, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f19930q = mVar;
        this.f19931r = z;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, LTVideoModel lTVideoModel) {
        LTVideoModel lTVideoModel2 = lTVideoModel;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(lTVideoModel2, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.video_title);
        textView.setText(lTVideoModel2.getVideo_title());
        if (!this.f19931r) {
            textView.setTextColor(XJUtil.m3453y(R.color.white));
        }
        GlideUtil.m2234a(this.f19930q, this.f19931r ? C1559v.f7744a : C1565y.f7783a, (ImageView) baseViewHolder.getView(R.id.video_img), LutubeHandler.f23749a.m1783c(lTVideoModel2.getThumb()));
    }
}
