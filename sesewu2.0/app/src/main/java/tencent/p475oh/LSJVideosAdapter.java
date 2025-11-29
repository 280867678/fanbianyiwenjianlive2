package tencent.p475oh;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJVideo;
import com.qq.ssw6.R;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import tencent.p019a.AbstractC0809c;
import tencent.p127dc.C1525e;
import tencent.p127dc.C1547p;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p542qm.EnumC4689a;
import tencent.p583s1.outline;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.oh.n */
/* loaded from: classes.dex */
public final class LSJVideosAdapter extends BaseQuickAdapter<LSJVideo, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final int f16441q;

    /* renamed from: r */
    public final Fragment f16442r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LSJVideosAdapter(int i, Fragment mVar, int i2) {
        super(i2, null);
        C5964j.m2153e(mVar, "fragment");
        this.f16441q = i;
        this.f16442r = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, LSJVideo lSJVideo) {
        String str;
        LSJVideo lSJVideo2 = lSJVideo;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(lSJVideo2, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.like_times);
        int fakeLikes = lSJVideo2.getFakeLikes();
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
        ((TextView) baseViewHolder.getView(R.id.video_title)).setText(lSJVideo2.getTitle());
        GlideUtil.m2234a(this.f16442r, this.f16441q == EnumC4689a.LSJ.type ? C1547p.f7674a : C1525e.f7557a, (ImageView) baseViewHolder.getView(R.id.video_img), lSJVideo2.getVideoImg());
    }
}
