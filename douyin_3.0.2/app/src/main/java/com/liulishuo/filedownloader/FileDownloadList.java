package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.MessageSnapshotTaker;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.k */
/* loaded from: classes2.dex */
public class FileDownloadList {

    /* renamed from: a */
    private final ArrayList<BaseDownloadTask.AbstractC4378b> f25301a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileDownloadList.java */
    /* renamed from: com.liulishuo.filedownloader.k$a */
    /* loaded from: classes2.dex */
    public static final class C4444a {

        /* renamed from: a */
        private static final FileDownloadList f25302a = new FileDownloadList();

        private C4444a() {
        }
    }

    /* renamed from: a */
    public static FileDownloadList m11253a() {
        return C4444a.f25302a;
    }

    private FileDownloadList() {
        this.f25301a = new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m11246b() {
        return this.f25301a.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m11243c() {
        return this.f25301a.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m11252a(int i) {
        int i2;
        synchronized (this.f25301a) {
            Iterator<BaseDownloadTask.AbstractC4378b> it = this.f25301a.iterator();
            i2 = 0;
            while (it.hasNext()) {
                if (it.next().mo11484f(i)) {
                    i2++;
                }
            }
        }
        return i2;
    }

    /* renamed from: b */
    public BaseDownloadTask.AbstractC4378b m11245b(int i) {
        synchronized (this.f25301a) {
            Iterator<BaseDownloadTask.AbstractC4378b> it = this.f25301a.iterator();
            while (it.hasNext()) {
                BaseDownloadTask.AbstractC4378b next = it.next();
                if (next.mo11484f(i)) {
                    return next;
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public List<BaseDownloadTask.AbstractC4378b> m11242c(int i) {
        byte B;
        ArrayList arrayList = new ArrayList();
        synchronized (this.f25301a) {
            Iterator<BaseDownloadTask.AbstractC4378b> it = this.f25301a.iterator();
            while (it.hasNext()) {
                BaseDownloadTask.AbstractC4378b next = it.next();
                if (next.mo11484f(i) && !next.mo11523R() && (B = next.mo11525P().mo11539B()) != 0 && B != 10) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public List<BaseDownloadTask.AbstractC4378b> m11239d(int i) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f25301a) {
            Iterator<BaseDownloadTask.AbstractC4378b> it = this.f25301a.iterator();
            while (it.hasNext()) {
                BaseDownloadTask.AbstractC4378b next = it.next();
                if (next.mo11484f(i) && !next.mo11523R()) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m11250a(BaseDownloadTask.AbstractC4378b bVar) {
        return this.f25301a.isEmpty() || !this.f25301a.contains(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<BaseDownloadTask.AbstractC4378b> m11248a(FileDownloadListener lVar) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f25301a) {
            Iterator<BaseDownloadTask.AbstractC4378b> it = this.f25301a.iterator();
            while (it.hasNext()) {
                BaseDownloadTask.AbstractC4378b next = it.next();
                if (next.mo11497b(lVar)) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<BaseDownloadTask.AbstractC4378b> m11251a(int i, FileDownloadListener lVar) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f25301a) {
            Iterator<BaseDownloadTask.AbstractC4378b> it = this.f25301a.iterator();
            while (it.hasNext()) {
                BaseDownloadTask.AbstractC4378b next = it.next();
                if (next.mo11525P().mo11469t() == lVar && !next.mo11525P().mo11483g()) {
                    next.mo11482g(i);
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public BaseDownloadTask.AbstractC4378b[] m11240d() {
        BaseDownloadTask.AbstractC4378b[] bVarArr;
        synchronized (this.f25301a) {
            bVarArr = (BaseDownloadTask.AbstractC4378b[]) this.f25301a.toArray(new BaseDownloadTask.AbstractC4378b[this.f25301a.size()]);
        }
        return bVarArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m11247a(List<BaseDownloadTask.AbstractC4378b> list) {
        synchronized (this.f25301a) {
            Iterator<BaseDownloadTask.AbstractC4378b> it = this.f25301a.iterator();
            while (it.hasNext()) {
                BaseDownloadTask.AbstractC4378b next = it.next();
                if (!list.contains(next)) {
                    list.add(next);
                }
            }
            this.f25301a.clear();
        }
    }

    /* renamed from: a */
    public boolean m11249a(BaseDownloadTask.AbstractC4378b bVar, MessageSnapshot messageSnapshot) {
        boolean remove;
        byte b = messageSnapshot.mo11222b();
        synchronized (this.f25301a) {
            remove = this.f25301a.remove(bVar);
            if (remove && this.f25301a.size() == 0 && FileDownloadServiceProxy.m11099a().mo10900g()) {
                FileDownloader.m10981a().m10963a(true);
            }
        }
        if (FileDownloadLog.f25240a && this.f25301a.size() == 0) {
            FileDownloadLog.m11333e(this, "remove %s left %d %d", bVar, Byte.valueOf(b), Integer.valueOf(this.f25301a.size()));
        }
        if (remove) {
            IFileDownloadMessenger d = bVar.mo11524Q().mo11449d();
            switch (b) {
                case -4:
                    d.mo10921g(messageSnapshot);
                    break;
                case -3:
                    d.mo10923e(MessageSnapshotTaker.m11199a(messageSnapshot));
                    break;
                case -2:
                    d.mo10919i(messageSnapshot);
                    break;
                case -1:
                    d.mo10920h(messageSnapshot);
                    break;
            }
        } else {
            FileDownloadLog.m11338a(this, "remove error, not exist: %s %d", bVar, Byte.valueOf(b));
        }
        return remove;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m11244b(BaseDownloadTask.AbstractC4378b bVar) {
        if (!bVar.mo11525P().mo11483g()) {
            bVar.mo11521T();
        }
        if (bVar.mo11524Q().mo11449d().mo10933a()) {
            m11241c(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m11241c(BaseDownloadTask.AbstractC4378b bVar) {
        if (!bVar.mo11520U()) {
            synchronized (this.f25301a) {
                if (this.f25301a.contains(bVar)) {
                    FileDownloadLog.m11334d(this, "already has %s", bVar);
                } else {
                    bVar.mo11519V();
                    this.f25301a.add(bVar);
                    if (FileDownloadLog.f25240a) {
                        FileDownloadLog.m11333e(this, "add list in all %s %d %d", bVar, Byte.valueOf(bVar.mo11525P().mo11539B()), Integer.valueOf(this.f25301a.size()));
                    }
                }
            }
        }
    }
}
