package tencent.p452np;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1515a1;
import tencent.p127dc.C1519c;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.np.i */
/* loaded from: classes.dex */
public final class YouShouVideoAdapter extends BaseQuickAdapter<YouShouVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f15011q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YouShouVideoAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f15011q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, YouShouVideo youShouVideo) {
        YouShouVideo youShouVideo2 = youShouVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(youShouVideo2, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.video_title);
        textView.setText(youShouVideo2.getName());
        textView.setTextColor(textView.getResources().getColor(R.color.you_shou_indicator_normal));
        String pic = youShouVideo2.getPic();
        C5964j.m2153e(pic, "originalImgPath");
        GlideUtil.m2234a(this.f15011q, C1519c.f7531a, (ImageView) baseViewHolder.getView(R.id.video_img), "YOUSHOU211110:" + ((Object) C1515a1.f7519b) + '/' + pic);
    }
}
