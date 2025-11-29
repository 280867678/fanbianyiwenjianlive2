package tencent.p198fj;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.migu.api.model.MiGuVIdeo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p095cc.CommonVideoAdapter;
import tencent.p127dc.C1519c;
import tencent.p605sn.XJUtil;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.fj.f */
/* loaded from: classes.dex */
public final class MiGuVideoListAdapter extends CommonVideoAdapter<MiGuVIdeo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f9335q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiGuVideoListAdapter(Fragment mVar, int i) {
        super(i, null, 2);
        C5964j.m2153e(mVar, "fragment");
        this.f9335q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        MiGuVIdeo miGuVideo = (MiGuVIdeo) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(miGuVideo, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.video_title);
        textView.setText(miGuVideo.getTitle());
        textView.setTextColor(XJUtil.m3453y(R.color.white));
        GlideUtil.m2234a(this.f9335q, C1519c.f7531a, (ImageView) baseViewHolder.getView(R.id.video_img), miGuVideo.getFace_img());
        ((TextView) baseViewHolder.getView(R.id.video_duration)).setText(miGuVideo.getVideo_times());
    }
}
