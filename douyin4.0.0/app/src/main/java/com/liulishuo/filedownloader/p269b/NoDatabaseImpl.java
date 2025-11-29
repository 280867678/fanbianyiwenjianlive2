package com.liulishuo.filedownloader.p269b;

import android.util.SparseArray;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.p269b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p274g.FileDownloadHelper;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.b.b */
/* loaded from: classes2.dex */
public class NoDatabaseImpl implements FileDownloadDatabase {

    /* renamed from: a */
    final SparseArray<FileDownloadModel> f27170a = new SparseArray<>();

    /* renamed from: b */
    final SparseArray<List<ConnectionModel>> f27171b = new SparseArray<>();

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14102a(int i) {
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14101a(int i, int i2) {
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14099a(int i, long j) {
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14098a(int i, long j, String str, String str2) {
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14096a(int i, String str, long j, long j2, int i2) {
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14095a(int i, Throwable th) {
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14094a(int i, Throwable th, long j) {
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: c */
    public void mo14081c(int i, long j) {
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: f */
    public void mo14078f(int i) {
    }

    /* renamed from: c */
    public static C4781c m14113c() {
        return new C4781c();
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: b */
    public FileDownloadModel mo14087b(int i) {
        return this.f27170a.get(i);
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: c */
    public List<ConnectionModel> mo14082c(int i) {
        ArrayList arrayList = new ArrayList();
        List<ConnectionModel> list = this.f27171b.get(i);
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: d */
    public void mo14080d(int i) {
        this.f27171b.remove(i);
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14089a(ConnectionModel aVar) {
        int a = aVar.m13547a();
        List<ConnectionModel> list = this.f27171b.get(a);
        if (list == null) {
            list = new ArrayList<>();
            this.f27171b.put(a, list);
        }
        list.add(aVar);
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14100a(int i, int i2, long j) {
        List<ConnectionModel> list = this.f27171b.get(i);
        if (list != null) {
            for (ConnectionModel aVar : list) {
                if (aVar.m13543b() == i2) {
                    aVar.m13541b(j);
                    return;
                }
            }
        }
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14090a(FileDownloadModel fileDownloadModel) {
        this.f27170a.put(fileDownloadModel.m13589a(), fileDownloadModel);
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: b */
    public void mo14084b(FileDownloadModel fileDownloadModel) {
        if (fileDownloadModel == null) {
            FileDownloadLog.m13736d(this, "update but model == null!", new Object[0]);
        } else if (mo14087b(fileDownloadModel.m13589a()) != null) {
            this.f27170a.remove(fileDownloadModel.m13589a());
            this.f27170a.put(fileDownloadModel.m13589a(), fileDownloadModel);
        } else {
            mo14090a(fileDownloadModel);
        }
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: e */
    public boolean mo14079e(int i) {
        this.f27170a.remove(i);
        return true;
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14103a() {
        this.f27170a.clear();
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: b */
    public void mo14086b(int i, long j) {
        mo14079e(i);
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: b */
    public FileDownloadDatabase.AbstractC4778a mo14088b() {
        return new C4779a();
    }

    /* compiled from: NoDatabaseImpl.java */
    /* renamed from: com.liulishuo.filedownloader.b.b$a */
    /* loaded from: classes2.dex */
    class C4779a implements FileDownloadDatabase.AbstractC4778a {
        @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase.AbstractC4778a
        /* renamed from: a */
        public void mo14077a() {
        }

        @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase.AbstractC4778a
        /* renamed from: a */
        public void mo14076a(int i, FileDownloadModel fileDownloadModel) {
        }

        @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase.AbstractC4778a
        /* renamed from: a */
        public void mo14075a(FileDownloadModel fileDownloadModel) {
        }

        @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase.AbstractC4778a
        /* renamed from: b */
        public void mo14074b(FileDownloadModel fileDownloadModel) {
        }

        C4779a() {
        }

        @Override // java.lang.Iterable
        public Iterator<FileDownloadModel> iterator() {
            return new C4780b();
        }
    }

    /* compiled from: NoDatabaseImpl.java */
    /* renamed from: com.liulishuo.filedownloader.b.b$b */
    /* loaded from: classes2.dex */
    class C4780b implements Iterator<FileDownloadModel> {
        /* renamed from: a */
        public FileDownloadModel next() {
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
        }

        C4780b() {
        }
    }

    /* compiled from: NoDatabaseImpl.java */
    /* renamed from: com.liulishuo.filedownloader.b.b$c */
    /* loaded from: classes2.dex */
    public static class C4781c implements FileDownloadHelper.AbstractC4817c {
        @Override // com.liulishuo.filedownloader.p274g.FileDownloadHelper.AbstractC4817c
        /* renamed from: a */
        public FileDownloadDatabase mo13746a() {
            return new NoDatabaseImpl();
        }
    }
}
