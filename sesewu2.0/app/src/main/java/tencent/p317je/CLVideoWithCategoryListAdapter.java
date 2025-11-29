package tencent.p317je;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJCategoryWrapper;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJVideo;
import com.qq.ssw6.R;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1525e;
import tencent.p182f3.BaseSectionQuickAdapter;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p583s1.outline;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.je.u */
/* loaded from: classes.dex */
public final class CLVideoWithCategoryListAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: s */
    public final Fragment f11878s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CLVideoWithCategoryListAdapter(Fragment mVar, int i, int i2) {
        super(i, i2, null, 4);
        C5964j.m2153e(mVar, "fragment");
        this.f11878s = mVar;
        m8748a(R.id.header_more);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        String str;
        CommonIndexSectionModel aVar = (CommonIndexSectionModel) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar, "item");
        LSJVideo lSJVideo = (LSJVideo) aVar.f9906b;
        TextView textView = (TextView) baseViewHolder.getView(R.id.like_times);
        int fakeLikes = lSJVideo.getFakeLikes();
        if (fakeLikes > 10000) {
            StringBuilder P = outline.m3650P(' ');
            DecimalFormat decimalFormat = new DecimalFormat("0.##");
            decimalFormat.setRoundingMode(RoundingMode.FLOOR);
            String format = decimalFormat.format(fakeLikes / 10000.0d);
            C5964j.m2154d(format, "format.format(number)");
            P.append(format);
            P.append(" 万");
            str = P.toString();
        } else {
            str = C5964j.m2149i(" ", Integer.valueOf(fakeLikes));
        }
        textView.setText(str);
        ((TextView) baseViewHolder.getView(R.id.video_title)).setText(lSJVideo.getTitle());
        GlideUtil.m2234a(this.f11878s, C1525e.f7557a, (ImageView) baseViewHolder.getView(R.id.video_img), lSJVideo.getVideoImg());
    }

    @Override // tencent.p182f3.BaseSectionQuickAdapter
    /* renamed from: t */
    public void mo83t(BaseViewHolder baseViewHolder, CommonIndexSectionModel aVar) {
        CommonIndexSectionModel aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "helper");
        C5964j.m2153e(aVar2, "item");
        ((TextView) baseViewHolder.getView(R.id.header_content)).setText(((LSJCategoryWrapper) aVar2.f9906b).getTitle());
    }
}
