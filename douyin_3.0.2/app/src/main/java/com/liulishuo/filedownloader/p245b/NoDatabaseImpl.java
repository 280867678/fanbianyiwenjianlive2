package com.liulishuo.filedownloader.p245b;

import android.util.SparseArray;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.p245b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p250g.FileDownloadHelper;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.b.b */
/* loaded from: classes2.dex */
public class NoDatabaseImpl implements FileDownloadDatabase {

    /* renamed from: a */
    final SparseArray<FileDownloadModel> f24986a = new SparseArray<>();

    /* renamed from: b */
    final SparseArray<List<ConnectionModel>> f24987b = new SparseArray<>();

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11700a(int i) {
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11699a(int i, int i2) {
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11697a(int i, long j) {
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11696a(int i, long j, String str, String str2) {
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11694a(int i, String str, long j, long j2, int i2) {
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11693a(int i, Throwable th) {
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11692a(int i, Throwable th, long j) {
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: c */
    public void mo11679c(int i, long j) {
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: f */
    public void mo11676f(int i) {
    }

    /* renamed from: c */
    public static C4392c m11711c() {
        return new C4392c();
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: b */
    public FileDownloadModel mo11685b(int i) {
        return this.f24986a.get(i);
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: c */
    public List<ConnectionModel> mo11680c(int i) {
        ArrayList arrayList = new ArrayList();
        List<ConnectionModel> list = this.f24987b.get(i);
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: d */
    public void mo11678d(int i) {
        this.f24987b.remove(i);
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11687a(ConnectionModel aVar) {
        int a = aVar.m11145a();
        List<ConnectionModel> list = this.f24987b.get(a);
        if (list == null) {
            list = new ArrayList<>();
            this.f24987b.put(a, list);
        }
        list.add(aVar);
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11698a(int i, int i2, long j) {
        List<ConnectionModel> list = this.f24987b.get(i);
        if (list != null) {
            for (ConnectionModel aVar : list) {
                if (aVar.m11141b() == i2) {
                    aVar.m11139b(j);
                    return;
                }
            }
        }
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11688a(FileDownloadModel fileDownloadModel) {
        this.f24986a.put(fileDownloadModel.m11187a(), fileDownloadModel);
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: b */
    public void mo11682b(FileDownloadModel fileDownloadModel) {
        if (fileDownloadModel == null) {
            FileDownloadLog.m11334d(this, "update but model == null!", new Object[0]);
        } else if (mo11685b(fileDownloadModel.m11187a()) != null) {
            this.f24986a.remove(fileDownloadModel.m11187a());
            this.f24986a.put(fileDownloadModel.m11187a(), fileDownloadModel);
        } else {
            mo11688a(fileDownloadModel);
        }
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: e */
    public boolean mo11677e(int i) {
        this.f24986a.remove(i);
        return true;
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11701a() {
        this.f24986a.clear();
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: b */
    public void mo11684b(int i, long j) {
        mo11677e(i);
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: b */
    public FileDownloadDatabase.AbstractC4389a mo11686b() {
        return new C4390a();
    }

    /* compiled from: NoDatabaseImpl.java */
    /* renamed from: com.liulishuo.filedownloader.b.b$a */
    /* loaded from: classes2.dex */
    class C4390a implements FileDownloadDatabase.AbstractC4389a {
        @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase.AbstractC4389a
        /* renamed from: a */
        public void mo11675a() {
        }

        @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase.AbstractC4389a
        /* renamed from: a */
        public void mo11674a(int i, FileDownloadModel fileDownloadModel) {
        }

        @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase.AbstractC4389a
        /* renamed from: a */
        public void mo11673a(FileDownloadModel fileDownloadModel) {
        }

        @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase.AbstractC4389a
        /* renamed from: b */
        public void mo11672b(FileDownloadModel fileDownloadModel) {
        }

        C4390a() {
        }

        @Override // java.lang.Iterable
        public Iterator<FileDownloadModel> iterator() {
            return new C4391b();
        }
    }

    /* compiled from: NoDatabaseImpl.java */
    /* renamed from: com.liulishuo.filedownloader.b.b$b */
    /* loaded from: classes2.dex */
    class C4391b implements Iterator<FileDownloadModel> {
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

        C4391b() {
        }
    }

    /* compiled from: NoDatabaseImpl.java */
    /* renamed from: com.liulishuo.filedownloader.b.b$c */
    /* loaded from: classes2.dex */
    public static class C4392c implements FileDownloadHelper.AbstractC4428c {
        @Override // com.liulishuo.filedownloader.p250g.FileDownloadHelper.AbstractC4428c
        /* renamed from: a */
        public FileDownloadDatabase mo11344a() {
            return new NoDatabaseImpl();
        }
    }
}
