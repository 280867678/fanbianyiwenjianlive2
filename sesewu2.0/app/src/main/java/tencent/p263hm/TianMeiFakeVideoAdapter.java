package tencent.p263hm;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1519c;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p718wc.TianMeiFakeImageUtil;
import tencent.p768y0.Fragment;

/* renamed from: tencent.hm.f */
/* loaded from: classes.dex */
public final class TianMeiFakeVideoAdapter extends BaseQuickAdapter<TianMeiFakeVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f10370q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TianMeiFakeVideoAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f10370q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, TianMeiFakeVideo tianMeiFakeVideo) {
        TianMeiFakeVideo tianMeiFakeVideo2 = tianMeiFakeVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(tianMeiFakeVideo2, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.video_title);
        textView.setText(tianMeiFakeVideo2.getTitle());
        textView.setTextColor(textView.getResources().getColor(R.color.you_shou_indicator_normal));
        GlideUtil.m2234a(this.f10370q, C1519c.f7531a, (ImageView) baseViewHolder.getView(R.id.video_img), TianMeiFakeImageUtil.m1796a(tianMeiFakeVideo2.getImage()));
    }
}
