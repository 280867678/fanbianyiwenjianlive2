package tencent.p034ae;

import android.content.res.ColorStateList;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.bale.api.model.BLFirstCategoryContent;
import com.qq.ssw.v2.nidongde.bale.api.model.BLVideo;
import com.qq.ssw6.R;
import tencent.p127dc.C1519c;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p605sn.XJUtil;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.ae.p */
/* loaded from: classes.dex */
public final class BLMainTabListAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {

    /* renamed from: s */
    public final Fragment f5492s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BLMainTabListAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f5492s = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        BLVideo bLVideo = (BLVideo) aVar.f9906b;
        baseViewHolder.setText(R.id.video_title, bLVideo.getTitle());
        String url = bLVideo.getCoverbase64().getUrl();
        C5964j.m2153e(url, "imageUrl");
        String str = "BL210526:" + url;
        C5964j.m2154d(str, "pack(imageUrl)");
        GlideUtil.m2234a(this.f5492s, C1519c.f7531a, (ImageView) baseViewHolder.getView(R.id.video_img), str);
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar2, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.header_content);
        textView.setText(((BLFirstCategoryContent) aVar2.f9906b).getName());
        textView.setCompoundDrawableTintList(ColorStateList.valueOf(XJUtil.m3453y(R.color.bl_text_sel_color)));
    }
}
