package tencent.p386ll;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p095cc.CommonVideoAdapter;
import tencent.p127dc.C1559v;
import tencent.p523q3.Video;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.ll.j */
/* loaded from: classes.dex */
public final class SGSearchedVideoAdapter extends CommonVideoAdapter<Video, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f13498q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SGSearchedVideoAdapter(Fragment mVar, int i) {
        super(i, null, 2);
        C5964j.m2153e(mVar, "fragment");
        this.f13498q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        Video bVar = (Video) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(bVar, "item");
        ((TextView) baseViewHolder.getView(R.id.video_title)).setText(bVar.f17652b);
        GlideUtil.m2234a(this.f13498q, C1559v.f7744a, (ImageView) baseViewHolder.getView(R.id.video_img), bVar.f17653c);
    }
}
