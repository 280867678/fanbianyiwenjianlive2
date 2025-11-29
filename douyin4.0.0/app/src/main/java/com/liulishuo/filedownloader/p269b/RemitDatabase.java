package com.liulishuo.filedownloader.p269b;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.p269b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p274g.FileDownloadHelper;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import com.liulishuo.filedownloader.p274g.FileDownloadProperties;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

/* renamed from: com.liulishuo.filedownloader.b.c */
/* loaded from: classes2.dex */
public class RemitDatabase implements FileDownloadDatabase {

    /* renamed from: h */
    private static final int f27174h = 0;

    /* renamed from: c */
    private Handler f27177c;

    /* renamed from: g */
    private volatile Thread f27181g;

    /* renamed from: e */
    private final List<Integer> f27179e = new ArrayList();

    /* renamed from: f */
    private AtomicInteger f27180f = new AtomicInteger();

    /* renamed from: a */
    private final NoDatabaseImpl f27175a = new NoDatabaseImpl();

    /* renamed from: b */
    private final SqliteDatabaseImpl f27176b = new SqliteDatabaseImpl();

    /* renamed from: d */
    private final long f27178d = FileDownloadProperties.m13734a().f27437b;

    public RemitDatabase() {
        HandlerThread handlerThread = new HandlerThread(FileDownloadUtils.m13676l("RemitHandoverToDB"));
        handlerThread.start();
        this.f27177c = new Handler(handlerThread.getLooper(), new Handler.Callback() { // from class: com.liulishuo.filedownloader.b.c.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    if (RemitDatabase.this.f27181g != null) {
                        LockSupport.unpark(RemitDatabase.this.f27181g);
                        RemitDatabase.this.f27181g = null;
                    }
                    return false;
                }
                try {
                    RemitDatabase.this.f27180f.set(i);
                    RemitDatabase.this.m14106g(i);
                    RemitDatabase.this.f27179e.add(Integer.valueOf(i));
                    return false;
                } finally {
                    RemitDatabase.this.f27180f.set(0);
                    if (RemitDatabase.this.f27181g != null) {
                        LockSupport.unpark(RemitDatabase.this.f27181g);
                        RemitDatabase.this.f27181g = null;
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m14106g(int i) {
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "sync cache to db %d", Integer.valueOf(i));
        }
        this.f27176b.mo14084b(this.f27175a.mo14087b(i));
        List<ConnectionModel> c = this.f27175a.mo14082c(i);
        this.f27176b.mo14080d(i);
        for (ConnectionModel aVar : c) {
            this.f27176b.mo14089a(aVar);
        }
    }

    /* renamed from: h */
    private boolean m14105h(int i) {
        return !this.f27179e.contains(Integer.valueOf(i));
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14102a(int i) {
        this.f27177c.sendEmptyMessageDelayed(i, this.f27178d);
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: b */
    public FileDownloadModel mo14087b(int i) {
        return this.f27175a.mo14087b(i);
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: c */
    public List<ConnectionModel> mo14082c(int i) {
        return this.f27175a.mo14082c(i);
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: d */
    public void mo14080d(int i) {
        this.f27175a.mo14080d(i);
        if (!m14105h(i)) {
            this.f27176b.mo14080d(i);
        }
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14089a(ConnectionModel aVar) {
        this.f27175a.mo14089a(aVar);
        if (!m14105h(aVar.m13547a())) {
            this.f27176b.mo14089a(aVar);
        }
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14100a(int i, int i2, long j) {
        this.f27175a.mo14100a(i, i2, j);
        if (!m14105h(i)) {
            this.f27176b.mo14100a(i, i2, j);
        }
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14099a(int i, long j) {
        this.f27175a.mo14099a(i, j);
        if (!m14105h(i)) {
            this.f27176b.mo14099a(i, j);
        }
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14101a(int i, int i2) {
        this.f27175a.mo14101a(i, i2);
        if (!m14105h(i)) {
            this.f27176b.mo14101a(i, i2);
        }
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14090a(FileDownloadModel fileDownloadModel) {
        this.f27175a.mo14090a(fileDownloadModel);
        if (!m14105h(fileDownloadModel.m13589a())) {
            this.f27176b.mo14090a(fileDownloadModel);
        }
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: b */
    public void mo14084b(FileDownloadModel fileDownloadModel) {
        this.f27175a.mo14084b(fileDownloadModel);
        if (!m14105h(fileDownloadModel.m13589a())) {
            this.f27176b.mo14084b(fileDownloadModel);
        }
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: e */
    public boolean mo14079e(int i) {
        this.f27176b.mo14079e(i);
        return this.f27175a.mo14079e(i);
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14103a() {
        this.f27175a.mo14103a();
        this.f27176b.mo14103a();
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14096a(int i, String str, long j, long j2, int i2) {
        this.f27175a.mo14096a(i, str, j, j2, i2);
        if (!m14105h(i)) {
            this.f27176b.mo14096a(i, str, j, j2, i2);
        }
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14098a(int i, long j, String str, String str2) {
        this.f27175a.mo14098a(i, j, str, str2);
        if (!m14105h(i)) {
            this.f27176b.mo14098a(i, j, str, str2);
        }
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: f */
    public void mo14078f(int i) {
        this.f27175a.mo14078f(i);
        if (!m14105h(i)) {
            this.f27176b.mo14078f(i);
        }
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14095a(int i, Throwable th) {
        this.f27175a.mo14095a(i, th);
        if (!m14105h(i)) {
            this.f27176b.mo14095a(i, th);
        }
    }

    /* renamed from: i */
    private void m14104i(int i) {
        this.f27177c.removeMessages(i);
        if (this.f27180f.get() == i) {
            this.f27181g = Thread.currentThread();
            this.f27177c.sendEmptyMessage(0);
            LockSupport.park();
            return;
        }
        m14106g(i);
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: a */
    public void mo14094a(int i, Throwable th, long j) {
        this.f27175a.mo14094a(i, th, j);
        if (m14105h(i)) {
            m14104i(i);
        }
        this.f27176b.mo14094a(i, th, j);
        this.f27179e.remove(Integer.valueOf(i));
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: b */
    public void mo14086b(int i, long j) {
        this.f27175a.mo14086b(i, j);
        if (m14105h(i)) {
            this.f27177c.removeMessages(i);
            if (this.f27180f.get() == i) {
                this.f27181g = Thread.currentThread();
                this.f27177c.sendEmptyMessage(0);
                LockSupport.park();
                this.f27176b.mo14086b(i, j);
            }
        } else {
            this.f27176b.mo14086b(i, j);
        }
        this.f27179e.remove(Integer.valueOf(i));
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: c */
    public void mo14081c(int i, long j) {
        this.f27175a.mo14081c(i, j);
        if (m14105h(i)) {
            m14104i(i);
        }
        this.f27176b.mo14081c(i, j);
        this.f27179e.remove(Integer.valueOf(i));
    }

    @Override // com.liulishuo.filedownloader.p269b.FileDownloadDatabase
    /* renamed from: b */
    public FileDownloadDatabase.AbstractC4778a mo14088b() {
        return this.f27176b.m14092a(this.f27175a.f27170a, this.f27175a.f27171b);
    }

    /* compiled from: RemitDatabase.java */
    /* renamed from: com.liulishuo.filedownloader.b.c$a */
    /* loaded from: classes2.dex */
    public static class C4783a implements FileDownloadHelper.AbstractC4817c {
        @Override // com.liulishuo.filedownloader.p274g.FileDownloadHelper.AbstractC4817c
        /* renamed from: a */
        public FileDownloadDatabase mo13746a() {
            return new RemitDatabase();
        }
    }
}
