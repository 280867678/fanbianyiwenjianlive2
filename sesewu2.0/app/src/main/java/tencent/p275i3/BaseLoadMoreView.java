package tencent.p275i3;

import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import tencent.p703vs.C5964j;

/* renamed from: tencent.i3.a */
/* loaded from: classes.dex */
public abstract class BaseLoadMoreView {
    /* renamed from: a */
    public void m8206a(BaseViewHolder baseViewHolder, EnumC2355b bVar) {
        C5964j.m2152f(baseViewHolder, "holder");
        C5964j.m2152f(bVar, "loadMoreStatus");
        int ordinal = bVar.ordinal();
        if (ordinal == 0) {
            m8205g(mo8201e(baseViewHolder), false);
            m8205g(mo8204b(baseViewHolder), true);
            m8205g(mo8202d(baseViewHolder), false);
            m8205g(mo8203c(baseViewHolder), false);
        } else if (ordinal == 1) {
            m8205g(mo8201e(baseViewHolder), true);
            m8205g(mo8204b(baseViewHolder), false);
            m8205g(mo8202d(baseViewHolder), false);
            m8205g(mo8203c(baseViewHolder), false);
        } else if (ordinal == 2) {
            m8205g(mo8201e(baseViewHolder), false);
            m8205g(mo8204b(baseViewHolder), false);
            m8205g(mo8202d(baseViewHolder), true);
            m8205g(mo8203c(baseViewHolder), false);
        } else if (ordinal == 3) {
            m8205g(mo8201e(baseViewHolder), false);
            m8205g(mo8204b(baseViewHolder), false);
            m8205g(mo8202d(baseViewHolder), false);
            m8205g(mo8203c(baseViewHolder), true);
        }
    }

    /* renamed from: b */
    public abstract View mo8204b(BaseViewHolder baseViewHolder);

    /* renamed from: c */
    public abstract View mo8203c(BaseViewHolder baseViewHolder);

    /* renamed from: d */
    public abstract View mo8202d(BaseViewHolder baseViewHolder);

    /* renamed from: e */
    public abstract View mo8201e(BaseViewHolder baseViewHolder);

    /* renamed from: f */
    public abstract View mo8200f(ViewGroup viewGroup);

    /* renamed from: g */
    public final void m8205g(View view, boolean z) {
        view.setVisibility(z ? 0 : 8);
    }
}
