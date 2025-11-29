package com.liulishuo.filedownloader.p248e;

import android.util.SparseArray;
import com.liulishuo.filedownloader.p248e.BaseNotificationItem;

/* renamed from: com.liulishuo.filedownloader.e.b */
/* loaded from: classes2.dex */
public class FileDownloadNotificationHelper<T extends BaseNotificationItem> {

    /* renamed from: a */
    private final SparseArray<T> f25213a = new SparseArray<>();

    /* renamed from: a */
    public T m11405a(int i) {
        return this.f25213a.get(i);
    }

    /* renamed from: b */
    public boolean m11401b(int i) {
        return m11405a(i) != null;
    }

    /* renamed from: c */
    public T m11400c(int i) {
        T a = m11405a(i);
        if (a == null) {
            return null;
        }
        this.f25213a.remove(i);
        return a;
    }

    /* renamed from: a */
    public void m11402a(T t) {
        this.f25213a.remove(t.m11418c());
        this.f25213a.put(t.m11418c(), t);
    }

    /* renamed from: a */
    public void m11403a(int i, int i2, int i3) {
        T a = m11405a(i);
        if (a != null) {
            a.m11429a(3);
            a.m11428a(i2, i3);
        }
    }

    /* renamed from: a */
    public void m11404a(int i, int i2) {
        T a = m11405a(i);
        if (a != null) {
            a.m11429a(i2);
            a.m11426a(false);
        }
    }

    /* renamed from: d */
    public void m11399d(int i) {
        T c = m11400c(i);
        if (c != null) {
            c.m11430a();
        }
    }

    /* renamed from: a */
    public void m11406a() {
        SparseArray<T> clone = this.f25213a.clone();
        this.f25213a.clear();
        for (int i = 0; i < clone.size(); i++) {
            clone.get(clone.keyAt(i)).m11430a();
        }
    }
}
