package com.blmvl.blvl.adapter;

import com.blmvl.blvl.bean.WithdrawAccountBean;
import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.WithdrawAccountVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class WithdrawAccountAdapter extends BaseListViewAdapter {

    /* renamed from: a */
    public int f1029a;

    /* renamed from: b */
    public AbstractC0716a f1030b;

    /* renamed from: com.blmvl.blvl.adapter.WithdrawAccountAdapter$a */
    /* loaded from: classes.dex */
    public interface AbstractC0716a {
        /* renamed from: a */
        void mo20585a(WithdrawAccountBean withdrawAccountBean, int i);
    }

    public WithdrawAccountAdapter(int i, AbstractC0716a aVar) {
        this.f1029a = i;
        this.f1030b = aVar;
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl createVHDelegate(int i) {
        return new WithdrawAccountVHDelegate(this.f1029a, this.f1030b);
    }
}
