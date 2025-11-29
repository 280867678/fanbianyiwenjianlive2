package com.liulishuo.filedownloader.p245b;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.p245b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p250g.FileDownloadHelper;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import com.liulishuo.filedownloader.p250g.FileDownloadProperties;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

/* renamed from: com.liulishuo.filedownloader.b.c */
/* loaded from: classes2.dex */
public class RemitDatabase implements FileDownloadDatabase {

    /* renamed from: h */
    private static final int f24990h = 0;

    /* renamed from: c */
    private Handler f24993c;

    /* renamed from: g */
    private volatile Thread f24997g;

    /* renamed from: e */
    private final List<Integer> f24995e = new ArrayList();

    /* renamed from: f */
    private AtomicInteger f24996f = new AtomicInteger();

    /* renamed from: a */
    private final NoDatabaseImpl f24991a = new NoDatabaseImpl();

    /* renamed from: b */
    private final SqliteDatabaseImpl f24992b = new SqliteDatabaseImpl();

    /* renamed from: d */
    private final long f24994d = FileDownloadProperties.m11332a().f25253b;

    public RemitDatabase() {
        HandlerThread handlerThread = new HandlerThread(FileDownloadUtils.m11274l("RemitHandoverToDB"));
        handlerThread.start();
        this.f24993c = new Handler(handlerThread.getLooper(), new Handler.Callback() { // from class: com.liulishuo.filedownloader.b.c.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    if (RemitDatabase.this.f24997g != null) {
                        LockSupport.unpark(RemitDatabase.this.f24997g);
                        RemitDatabase.this.f24997g = null;
                    }
                    return false;
                }
                try {
                    RemitDatabase.this.f24996f.set(i);
                    RemitDatabase.this.m11704g(i);
                    RemitDatabase.this.f24995e.add(Integer.valueOf(i));
                    return false;
                } finally {
                    RemitDatabase.this.f24996f.set(0);
                    if (RemitDatabase.this.f24997g != null) {
                        LockSupport.unpark(RemitDatabase.this.f24997g);
                        RemitDatabase.this.f24997g = null;
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m11704g(int i) {
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "sync cache to db %d", Integer.valueOf(i));
        }
        this.f24992b.mo11682b(this.f24991a.mo11685b(i));
        List<ConnectionModel> c = this.f24991a.mo11680c(i);
        this.f24992b.mo11678d(i);
        for (ConnectionModel aVar : c) {
            this.f24992b.mo11687a(aVar);
        }
    }

    /* renamed from: h */
    private boolean m11703h(int i) {
        return !this.f24995e.contains(Integer.valueOf(i));
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11700a(int i) {
        this.f24993c.sendEmptyMessageDelayed(i, this.f24994d);
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: b */
    public FileDownloadModel mo11685b(int i) {
        return this.f24991a.mo11685b(i);
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: c */
    public List<ConnectionModel> mo11680c(int i) {
        return this.f24991a.mo11680c(i);
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: d */
    public void mo11678d(int i) {
        this.f24991a.mo11678d(i);
        if (!m11703h(i)) {
            this.f24992b.mo11678d(i);
        }
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11687a(ConnectionModel aVar) {
        this.f24991a.mo11687a(aVar);
        if (!m11703h(aVar.m11145a())) {
            this.f24992b.mo11687a(aVar);
        }
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11698a(int i, int i2, long j) {
        this.f24991a.mo11698a(i, i2, j);
        if (!m11703h(i)) {
            this.f24992b.mo11698a(i, i2, j);
        }
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11697a(int i, long j) {
        this.f24991a.mo11697a(i, j);
        if (!m11703h(i)) {
            this.f24992b.mo11697a(i, j);
        }
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11699a(int i, int i2) {
        this.f24991a.mo11699a(i, i2);
        if (!m11703h(i)) {
            this.f24992b.mo11699a(i, i2);
        }
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11688a(FileDownloadModel fileDownloadModel) {
        this.f24991a.mo11688a(fileDownloadModel);
        if (!m11703h(fileDownloadModel.m11187a())) {
            this.f24992b.mo11688a(fileDownloadModel);
        }
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: b */
    public void mo11682b(FileDownloadModel fileDownloadModel) {
        this.f24991a.mo11682b(fileDownloadModel);
        if (!m11703h(fileDownloadModel.m11187a())) {
            this.f24992b.mo11682b(fileDownloadModel);
        }
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: e */
    public boolean mo11677e(int i) {
        this.f24992b.mo11677e(i);
        return this.f24991a.mo11677e(i);
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11701a() {
        this.f24991a.mo11701a();
        this.f24992b.mo11701a();
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11694a(int i, String str, long j, long j2, int i2) {
        this.f24991a.mo11694a(i, str, j, j2, i2);
        if (!m11703h(i)) {
            this.f24992b.mo11694a(i, str, j, j2, i2);
        }
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11696a(int i, long j, String str, String str2) {
        this.f24991a.mo11696a(i, j, str, str2);
        if (!m11703h(i)) {
            this.f24992b.mo11696a(i, j, str, str2);
        }
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: f */
    public void mo11676f(int i) {
        this.f24991a.mo11676f(i);
        if (!m11703h(i)) {
            this.f24992b.mo11676f(i);
        }
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11693a(int i, Throwable th) {
        this.f24991a.mo11693a(i, th);
        if (!m11703h(i)) {
            this.f24992b.mo11693a(i, th);
        }
    }

    /* renamed from: i */
    private void m11702i(int i) {
        this.f24993c.removeMessages(i);
        if (this.f24996f.get() == i) {
            this.f24997g = Thread.currentThread();
            this.f24993c.sendEmptyMessage(0);
            LockSupport.park();
            return;
        }
        m11704g(i);
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: a */
    public void mo11692a(int i, Throwable th, long j) {
        this.f24991a.mo11692a(i, th, j);
        if (m11703h(i)) {
            m11702i(i);
        }
        this.f24992b.mo11692a(i, th, j);
        this.f24995e.remove(Integer.valueOf(i));
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: b */
    public void mo11684b(int i, long j) {
        this.f24991a.mo11684b(i, j);
        if (m11703h(i)) {
            this.f24993c.removeMessages(i);
            if (this.f24996f.get() == i) {
                this.f24997g = Thread.currentThread();
                this.f24993c.sendEmptyMessage(0);
                LockSupport.park();
                this.f24992b.mo11684b(i, j);
            }
        } else {
            this.f24992b.mo11684b(i, j);
        }
        this.f24995e.remove(Integer.valueOf(i));
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: c */
    public void mo11679c(int i, long j) {
        this.f24991a.mo11679c(i, j);
        if (m11703h(i)) {
            m11702i(i);
        }
        this.f24992b.mo11679c(i, j);
        this.f24995e.remove(Integer.valueOf(i));
    }

    @Override // com.liulishuo.filedownloader.p245b.FileDownloadDatabase
    /* renamed from: b */
    public FileDownloadDatabase.AbstractC4389a mo11686b() {
        return this.f24992b.m11690a(this.f24991a.f24986a, this.f24991a.f24987b);
    }

    /* compiled from: RemitDatabase.java */
    /* renamed from: com.liulishuo.filedownloader.b.c$a */
    /* loaded from: classes2.dex */
    public static class C4394a implements FileDownloadHelper.AbstractC4428c {
        @Override // com.liulishuo.filedownloader.p250g.FileDownloadHelper.AbstractC4428c
        /* renamed from: a */
        public FileDownloadDatabase mo11344a() {
            return new RemitDatabase();
        }
    }
}
