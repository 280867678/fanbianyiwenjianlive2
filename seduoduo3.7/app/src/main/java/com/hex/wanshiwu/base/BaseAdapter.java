package com.hex.wanshiwu.base;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class BaseAdapter<T> extends RecyclerView.Adapter {

    /* renamed from: c */
    public List<T> f28536c = new ArrayList();

    /* renamed from: a */
    public void m14974a(List<T> list) {
        if (list != null && !list.isEmpty()) {
            this.f28536c.addAll(list);
            m37425e();
        }
    }

    /* renamed from: b */
    public void m14973b(List list) {
        this.f28536c.clear();
        m14974a(list);
    }

    /* renamed from: f */
    public List<T> m14972f() {
        return this.f28536c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public int mo8888b() {
        return this.f28536c.size();
    }
}
