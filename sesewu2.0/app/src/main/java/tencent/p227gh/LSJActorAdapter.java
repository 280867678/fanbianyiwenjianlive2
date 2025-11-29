package tencent.p227gh;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJActor;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1547p;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p605sn.XJUtil;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.gh.f */
/* loaded from: classes.dex */
public final class LSJActorAdapter extends BaseQuickAdapter<LSJActor, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f9896q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LSJActorAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f9896q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, LSJActor lSJActor) {
        LSJActor lSJActor2 = lSJActor;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(lSJActor2, "actor");
        TextView textView = (TextView) baseViewHolder.getView(R.id.title);
        textView.setTextColor(XJUtil.m3453y(R.color.white));
        textView.setText(lSJActor2.getNickName());
        GlideUtil.m2234a(this.f9896q, C1547p.f7674a, (ImageView) baseViewHolder.getView(R.id.icon), lSJActor2.getLogoUrl());
    }
}
