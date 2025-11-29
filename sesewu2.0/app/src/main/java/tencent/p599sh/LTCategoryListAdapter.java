package tencent.p599sh;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTCategoryModel;
import com.qq.ssw6.R;
import tencent.p127dc.C1559v;
import tencent.p127dc.C1565y;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p444nh.LSJUtil;
import tencent.p594sc.NaNaImgUtil;
import tencent.p605sn.XJUtil;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p723wh.LutubeHandler;
import tencent.p768y0.Fragment;
import tencent.p801z2.RequestOptions;

/* renamed from: tencent.sh.a0 */
/* loaded from: classes.dex */
public final class LTCategoryListAdapter extends BaseQuickAdapter<LTCategoryModel, BaseViewHolder> {

    /* renamed from: q */
    public final Fragment f20276q;

    /* renamed from: r */
    public final boolean f20277r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LTCategoryListAdapter(Fragment mVar, boolean z, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f20276q = mVar;
        this.f20277r = z;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, LTCategoryModel lTCategoryModel) {
        String str;
        LTCategoryModel lTCategoryModel2 = lTCategoryModel;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(lTCategoryModel2, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.title);
        textView.setText(lTCategoryModel2.getCategory_name());
        if (!this.f20277r) {
            textView.setTextColor(XJUtil.m3453y(R.color.white));
        }
        Fragment mVar = this.f20276q;
        RequestOptions fVar = this.f20277r ? C1559v.f7744a : C1565y.f7783a;
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.icon);
        LutubeHandler bVar = LutubeHandler.f23749a;
        if (LSJUtil.m6765A(LutubeHandler.f23750b)) {
            str = lTCategoryModel2.getCategory_image();
        } else {
            str = NaNaImgUtil.m3521a(lTCategoryModel2.getCategory_image());
        }
        GlideUtil.m2234a(mVar, fVar, imageView, str);
    }
}
