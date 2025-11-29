package com.liulishuo.filedownloader.i0;

import android.util.SparseArray;
import com.liulishuo.filedownloader.i0.a;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.n0.d;
import com.liulishuo.filedownloader.n0.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: NoDatabaseImpl.java */
/* loaded from: classes2.dex */
public class b implements com.liulishuo.filedownloader.i0.a {

    /* renamed from: a  reason: collision with root package name */
    final SparseArray<FileDownloadModel> f7877a = new SparseArray<>();

    /* renamed from: b  reason: collision with root package name */
    final SparseArray<List<com.liulishuo.filedownloader.model.a>> f7878b = new SparseArray<>();

    /* compiled from: NoDatabaseImpl.java */
    /* loaded from: classes2.dex */
    class a implements a.AbstractC0260a {
        a() {
        }

        @Override // com.liulishuo.filedownloader.i0.a.AbstractC0260a
        public void T() {
        }

        @Override // com.liulishuo.filedownloader.i0.a.AbstractC0260a
        public void a(int i, FileDownloadModel fileDownloadModel) {
        }

        @Override // com.liulishuo.filedownloader.i0.a.AbstractC0260a
        public void a(FileDownloadModel fileDownloadModel) {
        }

        @Override // com.liulishuo.filedownloader.i0.a.AbstractC0260a
        public void b(FileDownloadModel fileDownloadModel) {
        }

        @Override // java.lang.Iterable
        public Iterator<FileDownloadModel> iterator() {
            return new C0261b();
        }
    }

    /* compiled from: NoDatabaseImpl.java */
    /* renamed from: com.liulishuo.filedownloader.i0.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0261b implements Iterator<FileDownloadModel> {
        C0261b() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public FileDownloadModel next() {
            return null;
        }

        @Override // java.util.Iterator
        public void remove() {
        }
    }

    /* compiled from: NoDatabaseImpl.java */
    /* loaded from: classes2.dex */
    public static class c implements d.c {
        @Override // com.liulishuo.filedownloader.n0.d.c
        public com.liulishuo.filedownloader.i0.a a() {
            return new b();
        }
    }

    public static c b() {
        return new c();
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i) {
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i, int i2) {
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i, long j, String str, String str2) {
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i, String str, long j, long j2, int i2) {
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i, Throwable th) {
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i, Throwable th, long j) {
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(com.liulishuo.filedownloader.model.a aVar) {
        int c2 = aVar.c();
        List<com.liulishuo.filedownloader.model.a> list = this.f7878b.get(c2);
        if (list == null) {
            list = new ArrayList<>();
            this.f7878b.put(c2, list);
        }
        list.add(aVar);
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void b(int i, long j) {
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void c(int i) {
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void c(int i, long j) {
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void clear() {
        this.f7877a.clear();
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public List<com.liulishuo.filedownloader.model.a> d(int i) {
        ArrayList arrayList = new ArrayList();
        List<com.liulishuo.filedownloader.model.a> list = this.f7878b.get(i);
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public FileDownloadModel e(int i) {
        return this.f7877a.get(i);
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public boolean remove(int i) {
        this.f7877a.remove(i);
        return true;
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void b(int i) {
        this.f7878b.remove(i);
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void b(FileDownloadModel fileDownloadModel) {
        if (fileDownloadModel == null) {
            e.e(this, "update but model == null!", new Object[0]);
        } else if (e(fileDownloadModel.h()) != null) {
            this.f7877a.remove(fileDownloadModel.h());
            this.f7877a.put(fileDownloadModel.h(), fileDownloadModel);
        } else {
            a(fileDownloadModel);
        }
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i, int i2, long j) {
        List<com.liulishuo.filedownloader.model.a> list = this.f7878b.get(i);
        if (list != null) {
            for (com.liulishuo.filedownloader.model.a aVar : list) {
                if (aVar.d() == i2) {
                    aVar.a(j);
                    return;
                }
            }
        }
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(FileDownloadModel fileDownloadModel) {
        this.f7877a.put(fileDownloadModel.h(), fileDownloadModel);
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i, long j) {
        remove(i);
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public a.AbstractC0260a a() {
        return new a();
    }
}
