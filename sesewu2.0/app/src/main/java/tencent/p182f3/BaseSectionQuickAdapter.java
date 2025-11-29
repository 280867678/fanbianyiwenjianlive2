package tencent.p182f3;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.List;
import tencent.p213g3.SectionEntity;
import tencent.p703vs.C5964j;

/* renamed from: tencent.f3.c */
/* loaded from: classes.dex */
public abstract class BaseSectionQuickAdapter<T extends SectionEntity, VH extends BaseViewHolder> extends BaseMultiItemQuickAdapter<T, VH> {

    /* renamed from: r */
    public final int f8770r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSectionQuickAdapter(int i, int i2, List list, int i3) {
        super(null);
        int i4 = i3 & 4;
        this.f8770r = i;
        m8749s(-99, i);
        m8749s(-100, i2);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: l */
    public boolean mo8733l(int i) {
        return super.mo8733l(i) || i == -99;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: m */
    public void onBindViewHolder(VH vh, int i) {
        C5964j.m2152f(vh, "holder");
        if (vh.getItemViewType() == -99) {
            mo83t(vh, (SectionEntity) m8743g(i - (m8739k() ? 1 : 0)));
        } else {
            super.onBindViewHolder(vh, i);
        }
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: n */
    public void onBindViewHolder(VH vh, int i, List<Object> list) {
        C5964j.m2152f(vh, "holder");
        C5964j.m2152f(list, "payloads");
        if (list.isEmpty()) {
            onBindViewHolder(vh, i);
        } else if (vh.getItemViewType() == -99) {
            C5964j.m2152f(vh, "helper");
            C5964j.m2152f((SectionEntity) m8743g(i - (m8739k() ? 1 : 0)), "item");
            C5964j.m2152f(list, "payloads");
        } else {
            super.onBindViewHolder(vh, i, list);
        }
    }

    /* renamed from: t */
    public abstract void mo83t(VH vh, T t);
}
