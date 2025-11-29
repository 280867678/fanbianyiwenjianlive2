package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.MessageSnapshotTaker;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.k */
/* loaded from: classes2.dex */
public class FileDownloadList {

    /* renamed from: a */
    private final ArrayList<BaseDownloadTask.AbstractC4767b> f27485a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileDownloadList.java */
    /* renamed from: com.liulishuo.filedownloader.k$a */
    /* loaded from: classes2.dex */
    public static final class C4833a {

        /* renamed from: a */
        private static final FileDownloadList f27486a = new FileDownloadList();

        private C4833a() {
        }
    }

    /* renamed from: a */
    public static FileDownloadList m13655a() {
        return C4833a.f27486a;
    }

    private FileDownloadList() {
        this.f27485a = new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m13648b() {
        return this.f27485a.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m13645c() {
        return this.f27485a.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m13654a(int i) {
        int i2;
        synchronized (this.f27485a) {
            Iterator<BaseDownloadTask.AbstractC4767b> it = this.f27485a.iterator();
            i2 = 0;
            while (it.hasNext()) {
                if (it.next().mo13886f(i)) {
                    i2++;
                }
            }
        }
        return i2;
    }

    /* renamed from: b */
    public BaseDownloadTask.AbstractC4767b m13647b(int i) {
        synchronized (this.f27485a) {
            Iterator<BaseDownloadTask.AbstractC4767b> it = this.f27485a.iterator();
            while (it.hasNext()) {
                BaseDownloadTask.AbstractC4767b next = it.next();
                if (next.mo13886f(i)) {
                    return next;
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public List<BaseDownloadTask.AbstractC4767b> m13644c(int i) {
        byte B;
        ArrayList arrayList = new ArrayList();
        synchronized (this.f27485a) {
            Iterator<BaseDownloadTask.AbstractC4767b> it = this.f27485a.iterator();
            while (it.hasNext()) {
                BaseDownloadTask.AbstractC4767b next = it.next();
                if (next.mo13886f(i) && !next.mo13925R() && (B = next.mo13927P().mo13941B()) != 0 && B != 10) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public List<BaseDownloadTask.AbstractC4767b> m13641d(int i) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f27485a) {
            Iterator<BaseDownloadTask.AbstractC4767b> it = this.f27485a.iterator();
            while (it.hasNext()) {
                BaseDownloadTask.AbstractC4767b next = it.next();
                if (next.mo13886f(i) && !next.mo13925R()) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m13652a(BaseDownloadTask.AbstractC4767b bVar) {
        return this.f27485a.isEmpty() || !this.f27485a.contains(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<BaseDownloadTask.AbstractC4767b> m13650a(FileDownloadListener lVar) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f27485a) {
            Iterator<BaseDownloadTask.AbstractC4767b> it = this.f27485a.iterator();
            while (it.hasNext()) {
                BaseDownloadTask.AbstractC4767b next = it.next();
                if (next.mo13899b(lVar)) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<BaseDownloadTask.AbstractC4767b> m13653a(int i, FileDownloadListener lVar) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f27485a) {
            Iterator<BaseDownloadTask.AbstractC4767b> it = this.f27485a.iterator();
            while (it.hasNext()) {
                BaseDownloadTask.AbstractC4767b next = it.next();
                if (next.mo13927P().mo13871t() == lVar && !next.mo13927P().mo13885g()) {
                    next.mo13884g(i);
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public BaseDownloadTask.AbstractC4767b[] m13642d() {
        BaseDownloadTask.AbstractC4767b[] bVarArr;
        synchronized (this.f27485a) {
            bVarArr = (BaseDownloadTask.AbstractC4767b[]) this.f27485a.toArray(new BaseDownloadTask.AbstractC4767b[this.f27485a.size()]);
        }
        return bVarArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m13649a(List<BaseDownloadTask.AbstractC4767b> list) {
        synchronized (this.f27485a) {
            Iterator<BaseDownloadTask.AbstractC4767b> it = this.f27485a.iterator();
            while (it.hasNext()) {
                BaseDownloadTask.AbstractC4767b next = it.next();
                if (!list.contains(next)) {
                    list.add(next);
                }
            }
            this.f27485a.clear();
        }
    }

    /* renamed from: a */
    public boolean m13651a(BaseDownloadTask.AbstractC4767b bVar, MessageSnapshot messageSnapshot) {
        boolean remove;
        byte b = messageSnapshot.mo13624b();
        synchronized (this.f27485a) {
            remove = this.f27485a.remove(bVar);
            if (remove && this.f27485a.size() == 0 && FileDownloadServiceProxy.m13501a().mo13302g()) {
                FileDownloader.m13383a().m13365a(true);
            }
        }
        if (FileDownloadLog.f27424a && this.f27485a.size() == 0) {
            FileDownloadLog.m13735e(this, "remove %s left %d %d", bVar, Byte.valueOf(b), Integer.valueOf(this.f27485a.size()));
        }
        if (remove) {
            IFileDownloadMessenger d = bVar.mo13926Q().mo13851d();
            switch (b) {
                case -4:
                    d.mo13323g(messageSnapshot);
                    break;
                case -3:
                    d.mo13325e(MessageSnapshotTaker.m13601a(messageSnapshot));
                    break;
                case -2:
                    d.mo13321i(messageSnapshot);
                    break;
                case -1:
                    d.mo13322h(messageSnapshot);
                    break;
            }
        } else {
            FileDownloadLog.m13740a(this, "remove error, not exist: %s %d", bVar, Byte.valueOf(b));
        }
        return remove;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m13646b(BaseDownloadTask.AbstractC4767b bVar) {
        if (!bVar.mo13927P().mo13885g()) {
            bVar.mo13923T();
        }
        if (bVar.mo13926Q().mo13851d().mo13335a()) {
            m13643c(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m13643c(BaseDownloadTask.AbstractC4767b bVar) {
        if (!bVar.mo13922U()) {
            synchronized (this.f27485a) {
                if (this.f27485a.contains(bVar)) {
                    FileDownloadLog.m13736d(this, "already has %s", bVar);
                } else {
                    bVar.mo13921V();
                    this.f27485a.add(bVar);
                    if (FileDownloadLog.f27424a) {
                        FileDownloadLog.m13735e(this, "add list in all %s %d %d", bVar, Byte.valueOf(bVar.mo13927P().mo13941B()), Integer.valueOf(this.f27485a.size()));
                    }
                }
            }
        }
    }
}
