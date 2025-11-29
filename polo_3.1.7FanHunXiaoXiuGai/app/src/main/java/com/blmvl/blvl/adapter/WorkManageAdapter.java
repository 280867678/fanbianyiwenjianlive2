package com.blmvl.blvl.adapter;

import android.view.View;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.WorkManageVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class WorkManageAdapter extends BaseListViewAdapter {

    /* renamed from: a */
    public int f1031a;

    /* renamed from: b */
    public AbstractC0717a f1032b;

    /* renamed from: com.blmvl.blvl.adapter.WorkManageAdapter$a */
    /* loaded from: classes.dex */
    public interface AbstractC0717a {
        /* renamed from: a */
        void mo20197a(View view, VideoBean videoBean, int i);
    }

    /* renamed from: a */
    public void m20584a(int i) {
        this.f1031a = i;
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl createVHDelegate(int i) {
        return new WorkManageVHDelegate(this.f1031a, this.f1032b);
    }

    public void setOnMoreClickListener(AbstractC0717a aVar) {
        this.f1032b = aVar;
    }
}
