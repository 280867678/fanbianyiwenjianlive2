package com.liulishuo.filedownloader.l0;

import android.util.SparseArray;
import com.liulishuo.filedownloader.l0.a;

/* compiled from: FileDownloadNotificationHelper.java */
/* loaded from: classes2.dex */
public class b<T extends a> {

    /* renamed from: a  reason: collision with root package name */
    private final SparseArray<T> f7936a = new SparseArray<>();

    public void a(T t) {
        this.f7936a.remove(t.c());
        this.f7936a.put(t.c(), t);
    }

    public boolean b(int i) {
        return c(i) != null;
    }

    public T c(int i) {
        return this.f7936a.get(i);
    }

    public T d(int i) {
        T c2 = c(i);
        if (c2 == null) {
            return null;
        }
        this.f7936a.remove(i);
        return c2;
    }

    public void a(int i, int i2, int i3) {
        T c2 = c(i);
        if (c2 != null) {
            c2.e(3);
            c2.a(i2, i3);
        }
    }

    public void a(int i, int i2) {
        T c2 = c(i);
        if (c2 != null) {
            c2.e(i2);
            c2.a(false);
        }
    }

    public void a(int i) {
        T d2 = d(i);
        if (d2 != null) {
            d2.a();
        }
    }

    public void a() {
        SparseArray<T> clone = this.f7936a.clone();
        this.f7936a.clear();
        for (int i = 0; i < clone.size(); i++) {
            clone.get(clone.keyAt(i)).a();
        }
    }
}
