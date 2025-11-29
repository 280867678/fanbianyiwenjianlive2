package tencent.p719wd;

import android.content.res.ColorStateList;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFVideo;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFYuanChuangModel;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.AppConst;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.wd.r */
/* loaded from: classes.dex */
public final class AVFYuanChuangAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: s */
    public final Fragment f23726s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AVFYuanChuangAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f23726s = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        AVFVideo aVFVideo = (AVFVideo) aVar.f9906b;
        baseViewHolder.setText(R.id.video_title, aVFVideo.getTitle());
        GlideUtil.m2234a(this.f23726s, AppConst.f7501a, (ImageView) baseViewHolder.getView(R.id.video_img), aVFVideo.getVideoImg());
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar2, "item");
        AVFYuanChuangModel aVFYuanChuangModel = (AVFYuanChuangModel) aVar2.f9906b;
        GlideUtil.m2234a(this.f23726s, AppConst.f7501a, (ImageView) baseViewHolder.getView(R.id.actor_img), aVFYuanChuangModel.getActorImg());
        TextView textView = (TextView) baseViewHolder.getView(R.id.actor_name);
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.white));
        textView.setText(aVFYuanChuangModel.getContentName());
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.actor_info);
        textView2.setTextColor(textView2.getContext().getResources().getColor(R.color.white));
        textView2.setText(aVFYuanChuangModel.getInfo());
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.header_more);
        textView3.setTextColor(textView3.getContext().getResources().getColor(R.color.xj_header_more_color));
        textView3.setText(aVFYuanChuangModel.getVideoNum() + "部影片");
        textView3.setVisibility(8);
        ((ImageView) baseViewHolder.getView(R.id.header_more_icon)).setImageTintList(ColorStateList.valueOf(m8745e().getResources().getColor(R.color.xj_header_more_color)));
        ((ImageView) baseViewHolder.getView(R.id.header_more_icon)).setVisibility(8);
    }
}
