package com.liulishuo.filedownloader.p272e;

import android.util.SparseArray;
import com.liulishuo.filedownloader.p272e.BaseNotificationItem;

/* renamed from: com.liulishuo.filedownloader.e.b */
/* loaded from: classes2.dex */
public class FileDownloadNotificationHelper<T extends BaseNotificationItem> {

    /* renamed from: a */
    private final SparseArray<T> f27397a = new SparseArray<>();

    /* renamed from: a */
    public T m13807a(int i) {
        return this.f27397a.get(i);
    }

    /* renamed from: b */
    public boolean m13803b(int i) {
        return m13807a(i) != null;
    }

    /* renamed from: c */
    public T m13802c(int i) {
        T a = m13807a(i);
        if (a == null) {
            return null;
        }
        this.f27397a.remove(i);
        return a;
    }

    /* renamed from: a */
    public void m13804a(T t) {
        this.f27397a.remove(t.m13820c());
        this.f27397a.put(t.m13820c(), t);
    }

    /* renamed from: a */
    public void m13805a(int i, int i2, int i3) {
        T a = m13807a(i);
        if (a != null) {
            a.m13831a(3);
            a.m13830a(i2, i3);
        }
    }

    /* renamed from: a */
    public void m13806a(int i, int i2) {
        T a = m13807a(i);
        if (a != null) {
            a.m13831a(i2);
            a.m13828a(false);
        }
    }

    /* renamed from: d */
    public void m13801d(int i) {
        T c = m13802c(i);
        if (c != null) {
            c.m13832a();
        }
    }

    /* renamed from: a */
    public void m13808a() {
        SparseArray<T> clone = this.f27397a.clone();
        this.f27397a.clear();
        for (int i = 0; i < clone.size(); i++) {
            clone.get(clone.keyAt(i)).m13832a();
        }
    }
}
