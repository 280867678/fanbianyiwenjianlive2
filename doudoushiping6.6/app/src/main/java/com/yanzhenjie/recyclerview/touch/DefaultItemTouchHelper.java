package com.yanzhenjie.recyclerview.touch;

import android.support.p022v7.widget.helper.ItemTouchHelper;

/* loaded from: classes5.dex */
public class DefaultItemTouchHelper extends ItemTouchHelper {

    /* renamed from: a */
    private C17298a f54977a;

    public DefaultItemTouchHelper() {
        this(new C17298a());
    }

    private DefaultItemTouchHelper(C17298a aVar) {
        super(aVar);
        this.f54977a = aVar;
    }

    public void setOnItemMoveListener(AbstractC17299b bVar) {
        this.f54977a.setOnItemMoveListener(bVar);
    }

    /* renamed from: a */
    public AbstractC17299b m18884a() {
        return this.f54977a.m18877a();
    }

    public void setOnItemMovementListener(AbstractC17300c cVar) {
        this.f54977a.setOnItemMovementListener(cVar);
    }

    /* renamed from: b */
    public AbstractC17300c m18882b() {
        return this.f54977a.m18875b();
    }

    /* renamed from: a */
    public void m18883a(boolean z) {
        this.f54977a.m18876a(z);
    }

    /* renamed from: c */
    public boolean m18880c() {
        return this.f54977a.isLongPressDragEnabled();
    }

    /* renamed from: b */
    public void m18881b(boolean z) {
        this.f54977a.m18874b(z);
    }

    /* renamed from: d */
    public boolean m18879d() {
        return this.f54977a.isItemViewSwipeEnabled();
    }

    public void setOnItemStateChangedListener(AbstractC17301d dVar) {
        this.f54977a.setOnItemStateChangedListener(dVar);
    }

    /* renamed from: e */
    public AbstractC17301d m18878e() {
        return this.f54977a.m18873c();
    }
}
