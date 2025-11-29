package tencent.p691vg;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouStyle;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p703vs.C5964j;

/* renamed from: tencent.vg.c */
/* loaded from: classes.dex */
public final class KuaiGouStyleAdapter extends BaseQuickAdapter<KuaiGouStyle, BaseViewHolder> implements AbstractC0809c {
    public KuaiGouStyleAdapter(int i) {
        super(i, null);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, KuaiGouStyle kuaiGouStyle) {
        KuaiGouStyle kuaiGouStyle2 = kuaiGouStyle;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(kuaiGouStyle2, "item");
        baseViewHolder.setText(R.id.content, kuaiGouStyle2.getName());
    }
}
