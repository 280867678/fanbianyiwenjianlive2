package tencent.p699vo;

import android.widget.ImageView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoVideo;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1559v;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.vo.l */
/* loaded from: classes.dex */
public final class YaBoVideosAdapter extends BaseQuickAdapter<YaBoVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f22734q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YaBoVideosAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f22734q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, YaBoVideo yaBoVideo) {
        YaBoVideo yaBoVideo2 = yaBoVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(yaBoVideo2, "video");
        baseViewHolder.setText(R.id.video_title, yaBoVideo2.getTitle());
        GlideUtil.m2234a(this.f22734q, C1559v.f7744a, (ImageView) baseViewHolder.getView(R.id.video_img), yaBoVideo2.fetchYaBoImg());
    }
}
