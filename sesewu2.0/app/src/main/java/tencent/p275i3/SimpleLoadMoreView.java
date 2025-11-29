package tencent.p275i3;

import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw6.R;
import tencent.p676v1.C5708a;
import tencent.p703vs.C5964j;

/* renamed from: tencent.i3.c */
/* loaded from: classes.dex */
public final class SimpleLoadMoreView extends BaseLoadMoreView {
    @Override // tencent.p275i3.BaseLoadMoreView
    /* renamed from: b */
    public View mo8204b(BaseViewHolder baseViewHolder) {
        C5964j.m2152f(baseViewHolder, "holder");
        return baseViewHolder.getView(R.id.load_more_load_complete_view);
    }

    @Override // tencent.p275i3.BaseLoadMoreView
    /* renamed from: c */
    public View mo8203c(BaseViewHolder baseViewHolder) {
        C5964j.m2152f(baseViewHolder, "holder");
        return baseViewHolder.getView(R.id.load_more_load_end_view);
    }

    @Override // tencent.p275i3.BaseLoadMoreView
    /* renamed from: d */
    public View mo8202d(BaseViewHolder baseViewHolder) {
        C5964j.m2152f(baseViewHolder, "holder");
        return baseViewHolder.getView(R.id.load_more_load_fail_view);
    }

    @Override // tencent.p275i3.BaseLoadMoreView
    /* renamed from: e */
    public View mo8201e(BaseViewHolder baseViewHolder) {
        C5964j.m2152f(baseViewHolder, "holder");
        return baseViewHolder.getView(R.id.load_more_loading_view);
    }

    @Override // tencent.p275i3.BaseLoadMoreView
    /* renamed from: f */
    public View mo8200f(ViewGroup viewGroup) {
        C5964j.m2152f(viewGroup, "parent");
        return C5708a.m2913U(viewGroup, R.layout.brvah_quick_view_load_more);
    }
}
