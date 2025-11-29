package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.IDownloadSpeed;
import com.liulishuo.filedownloader.ITaskHunter;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.MessageSnapshotTaker;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadStatus;
import com.liulishuo.filedownloader.p274g.FileDownloadHelper;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;
import java.io.File;
import java.io.IOException;
import java.security.InvalidParameterException;
import java.util.ArrayList;

/* renamed from: com.liulishuo.filedownloader.e */
/* loaded from: classes2.dex */
public class DownloadTaskHunter implements BaseDownloadTask.AbstractC4769d, ITaskHunter, ITaskHunter.AbstractC4772a, ITaskHunter.AbstractC4773b {

    /* renamed from: a */
    private IFileDownloadMessenger f27375a;

    /* renamed from: b */
    private final Object f27376b;

    /* renamed from: c */
    private final AbstractC4808a f27377c;

    /* renamed from: f */
    private final IDownloadSpeed.AbstractC4859b f27380f;

    /* renamed from: g */
    private final IDownloadSpeed.AbstractC4858a f27381g;

    /* renamed from: h */
    private long f27382h;

    /* renamed from: i */
    private long f27383i;

    /* renamed from: j */
    private int f27384j;

    /* renamed from: k */
    private boolean f27385k;

    /* renamed from: l */
    private boolean f27386l;

    /* renamed from: m */
    private String f27387m;

    /* renamed from: d */
    private volatile byte f27378d = 0;

    /* renamed from: e */
    private Throwable f27379e = null;

    /* renamed from: n */
    private boolean f27388n = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadTaskHunter.java */
    /* renamed from: com.liulishuo.filedownloader.e$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4808a {
        /* renamed from: ab */
        FileDownloadHeader mo13826ab();

        /* renamed from: ac */
        BaseDownloadTask.AbstractC4767b mo13825ac();

        /* renamed from: ad */
        ArrayList<BaseDownloadTask.AbstractC4766a> mo13824ad();

        /* renamed from: d */
        void mo13816d(String str);
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter.AbstractC4772a
    /* renamed from: a */
    public boolean mo13856a(MessageSnapshot messageSnapshot) {
        if (!FileDownloadStatus.m13534a(mo13846g(), messageSnapshot.mo13624b())) {
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, "can't update mStatus change by keep ahead, %d, but the current mStatus is %d, %d", Byte.valueOf(this.f27378d), Byte.valueOf(mo13846g()), Integer.valueOf(m13833t()));
            }
            return false;
        }
        m13848e(messageSnapshot);
        return true;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter.AbstractC4772a
    /* renamed from: b */
    public boolean mo13854b(MessageSnapshot messageSnapshot) {
        byte g = mo13846g();
        byte b = messageSnapshot.mo13624b();
        if (-2 == g && FileDownloadStatus.m13532b(b)) {
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, "High concurrent cause, callback pending, but has already be paused %d", Integer.valueOf(m13833t()));
            }
            return true;
        } else if (!FileDownloadStatus.m13531b(g, b)) {
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, "can't update mStatus change by keep flow, %d, but the current mStatus is %d, %d", Byte.valueOf(this.f27378d), Byte.valueOf(mo13846g()), Integer.valueOf(m13833t()));
            }
            return false;
        } else {
            m13848e(messageSnapshot);
            return true;
        }
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter.AbstractC4772a
    /* renamed from: c */
    public boolean mo13852c(MessageSnapshot messageSnapshot) {
        if (!FileDownloadStatus.m13533a(this.f27377c.mo13825ac().mo13927P())) {
            return false;
        }
        m13848e(messageSnapshot);
        return true;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter.AbstractC4772a
    /* renamed from: d */
    public boolean mo13850d(MessageSnapshot messageSnapshot) {
        if (!this.f27377c.mo13825ac().mo13927P().mo13874q() || messageSnapshot.mo13624b() != -4 || mo13846g() != 2) {
            return false;
        }
        m13848e(messageSnapshot);
        return true;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter.AbstractC4772a
    /* renamed from: d */
    public IFileDownloadMessenger mo13851d() {
        return this.f27375a;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter.AbstractC4772a
    /* renamed from: a */
    public MessageSnapshot mo13855a(Throwable th) {
        this.f27378d = (byte) -1;
        this.f27379e = th;
        return MessageSnapshotTaker.m13604a(m13833t(), mo13844i(), th);
    }

    /* renamed from: e */
    private void m13848e(MessageSnapshot messageSnapshot) {
        BaseDownloadTask P = this.f27377c.mo13825ac().mo13927P();
        byte b = messageSnapshot.mo13624b();
        this.f27378d = b;
        this.f27385k = messageSnapshot.mo13613m();
        switch (b) {
            case -4:
                this.f27380f.mo13339a();
                int a = FileDownloadList.m13655a().m13654a(P.mo13880k());
                if (a + ((a > 1 || !P.mo13874q()) ? 0 : FileDownloadList.m13655a().m13654a(FileDownloadUtils.m13698b(P.mo13878m(), P.mo13872s()))) <= 1) {
                    byte d = FileDownloadServiceProxy.m13501a().mo13307d(P.mo13880k());
                    FileDownloadLog.m13736d(this, "warn, but no mListener to receive, switch to pending %d %d", Integer.valueOf(P.mo13880k()), Integer.valueOf(d));
                    if (FileDownloadStatus.m13532b(d)) {
                        this.f27378d = (byte) 1;
                        this.f27383i = messageSnapshot.mo13617i();
                        this.f27382h = messageSnapshot.mo13618h();
                        this.f27380f.mo13338a(this.f27382h);
                        this.f27375a.mo13333a(((MessageSnapshot.AbstractC4838a) messageSnapshot).mo13625a());
                        return;
                    }
                }
                FileDownloadList.m13655a().m13651a(this.f27377c.mo13825ac(), messageSnapshot);
                return;
            case -3:
                this.f27388n = messageSnapshot.mo13614l();
                this.f27382h = messageSnapshot.mo13617i();
                this.f27383i = messageSnapshot.mo13617i();
                FileDownloadList.m13655a().m13651a(this.f27377c.mo13825ac(), messageSnapshot);
                return;
            case -2:
            case 0:
            case 4:
            default:
                return;
            case -1:
                this.f27379e = messageSnapshot.mo13622d();
                this.f27382h = messageSnapshot.mo13618h();
                FileDownloadList.m13655a().m13651a(this.f27377c.mo13825ac(), messageSnapshot);
                return;
            case 1:
                this.f27382h = messageSnapshot.mo13618h();
                this.f27383i = messageSnapshot.mo13617i();
                this.f27375a.mo13333a(messageSnapshot);
                return;
            case 2:
                this.f27383i = messageSnapshot.mo13617i();
                this.f27386l = messageSnapshot.mo13620f();
                this.f27387m = messageSnapshot.mo13619g();
                String n = messageSnapshot.mo13612n();
                if (n != null) {
                    if (P.mo13873r() != null) {
                        FileDownloadLog.m13736d(this, "already has mFilename[%s], but assign mFilename[%s] again", P.mo13873r(), n);
                    }
                    this.f27377c.mo13816d(n);
                }
                this.f27380f.mo13338a(this.f27382h);
                this.f27375a.mo13329c(messageSnapshot);
                return;
            case 3:
                this.f27382h = messageSnapshot.mo13618h();
                this.f27380f.mo13336c(messageSnapshot.mo13618h());
                this.f27375a.mo13327d(messageSnapshot);
                return;
            case 5:
                this.f27382h = messageSnapshot.mo13618h();
                this.f27379e = messageSnapshot.mo13622d();
                this.f27384j = messageSnapshot.mo13621e();
                this.f27380f.mo13339a();
                this.f27375a.mo13324f(messageSnapshot);
                return;
            case 6:
                this.f27375a.mo13331b(messageSnapshot);
                return;
        }
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4769d
    /* renamed from: a */
    public void mo13858a() {
        if (FileDownloadMonitor.m13524c()) {
            FileDownloadMonitor.m13525b().m13521b(this.f27377c.mo13825ac().mo13927P());
        }
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13735e(this, "filedownloader:lifecycle:start %s by %d ", toString(), Byte.valueOf(mo13846g()));
        }
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4769d
    /* renamed from: N_ */
    public void mo13859N_() {
        if (FileDownloadMonitor.m13524c() && mo13846g() == 6) {
            FileDownloadMonitor.m13525b().m13520c(this.f27377c.mo13825ac().mo13927P());
        }
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4769d
    /* renamed from: c */
    public void mo13853c() {
        BaseDownloadTask P = this.f27377c.mo13825ac().mo13927P();
        if (FileDownloadMonitor.m13524c()) {
            FileDownloadMonitor.m13525b().m13519d(P);
        }
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13735e(this, "filedownloader:lifecycle:over %s by %d ", toString(), Byte.valueOf(mo13846g()));
        }
        this.f27380f.mo13337b(this.f27382h);
        if (this.f27377c.mo13824ad() != null) {
            ArrayList arrayList = (ArrayList) this.f27377c.mo13824ad().clone();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((BaseDownloadTask.AbstractC4766a) arrayList.get(i)).mo13722a(P);
            }
        }
        FileDownloader.m13383a().m13343n().mo14139b(this.f27377c.mo13825ac());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DownloadTaskHunter(AbstractC4808a aVar, Object obj) {
        this.f27376b = obj;
        this.f27377c = aVar;
        DownloadSpeedMonitor cVar = new DownloadSpeedMonitor();
        this.f27380f = cVar;
        this.f27381g = cVar;
        this.f27375a = new FileDownloadMessenger(aVar.mo13825ac(), this);
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: e */
    public void mo13849e() {
        boolean z;
        synchronized (this.f27376b) {
            if (this.f27378d != 0) {
                FileDownloadLog.m13736d(this, "High concurrent cause, this task %d will not input to launch pool, because of the status isn't idle : %d", Integer.valueOf(m13833t()), Byte.valueOf(this.f27378d));
                return;
            }
            this.f27378d = (byte) 10;
            BaseDownloadTask.AbstractC4767b ac = this.f27377c.mo13825ac();
            BaseDownloadTask P = ac.mo13927P();
            if (FileDownloadMonitor.m13524c()) {
                FileDownloadMonitor.m13525b().m13522a(P);
            }
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13735e(this, "call start Url[%s], Path[%s] Listener[%s], Tag[%s]", P.mo13878m(), P.mo13875p(), P.mo13871t(), P.mo13936G());
            }
            try {
                m13834s();
                z = true;
            } catch (Throwable th) {
                FileDownloadList.m13655a().m13646b(ac);
                FileDownloadList.m13655a().m13651a(ac, mo13855a(th));
                z = false;
            }
            if (z) {
                FileDownloadTaskLauncher.m13396a().m13395a(this);
            }
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13735e(this, "the task[%d] has been into the launch pool.", Integer.valueOf(m13833t()));
            }
        }
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: f */
    public boolean mo13847f() {
        if (FileDownloadStatus.m13535a(mo13846g())) {
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, "High concurrent cause, Already is over, can't pause again, %d %d", Byte.valueOf(mo13846g()), Integer.valueOf(this.f27377c.mo13825ac().mo13927P().mo13880k()));
            }
            return false;
        }
        this.f27378d = (byte) -2;
        BaseDownloadTask.AbstractC4767b ac = this.f27377c.mo13825ac();
        BaseDownloadTask P = ac.mo13927P();
        FileDownloadTaskLauncher.m13396a().m13392b(this);
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13735e(this, "the task[%d] has been expired from the launch pool.", Integer.valueOf(m13833t()));
        }
        if (FileDownloader.m13383a().m13347j()) {
            FileDownloadServiceProxy.m13501a().mo13319a(P.mo13880k());
        } else if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "request pause the task[%d] to the download service, but the download service isn't connected yet.", Integer.valueOf(P.mo13880k()));
        }
        FileDownloadList.m13655a().m13646b(ac);
        FileDownloadList.m13655a().m13651a(ac, MessageSnapshotTaker.m13602a(P));
        FileDownloader.m13383a().m13343n().mo14139b(ac);
        return true;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: g */
    public byte mo13846g() {
        return this.f27378d;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: h */
    public void mo13845h() {
        this.f27379e = null;
        this.f27387m = null;
        this.f27386l = false;
        this.f27384j = 0;
        this.f27388n = false;
        this.f27385k = false;
        this.f27382h = 0L;
        this.f27383i = 0L;
        this.f27380f.mo13339a();
        if (FileDownloadStatus.m13535a(this.f27378d)) {
            this.f27375a.mo13326e();
            this.f27375a = new FileDownloadMessenger(this.f27377c.mo13825ac(), this);
        } else {
            this.f27375a.mo13334a(this.f27377c.mo13825ac(), this);
        }
        this.f27378d = (byte) 0;
    }

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.AbstractC4858a
    /* renamed from: a */
    public void mo13341a(int i) {
        this.f27381g.mo13341a(i);
    }

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.AbstractC4858a
    /* renamed from: b */
    public int mo13340b() {
        return this.f27381g.mo13340b();
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: i */
    public long mo13844i() {
        return this.f27382h;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: j */
    public long mo13843j() {
        return this.f27383i;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: k */
    public Throwable mo13842k() {
        return this.f27379e;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: l */
    public int mo13841l() {
        return this.f27384j;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: m */
    public boolean mo13840m() {
        return this.f27388n;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: n */
    public boolean mo13839n() {
        return this.f27386l;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: o */
    public String mo13838o() {
        return this.f27387m;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: p */
    public boolean mo13837p() {
        return this.f27385k;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: q */
    public void mo13836q() {
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "free the task %d, when the status is %d", Integer.valueOf(m13833t()), Byte.valueOf(this.f27378d));
        }
        this.f27378d = (byte) 0;
    }

    /* renamed from: s */
    private void m13834s() throws IOException {
        File file;
        BaseDownloadTask P = this.f27377c.mo13825ac().mo13927P();
        if (P.mo13875p() == null) {
            P.mo13909a(FileDownloadUtils.m13699b(P.mo13878m()));
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, "save Path is null to %s", P.mo13875p());
            }
        }
        if (P.mo13874q()) {
            file = new File(P.mo13875p());
        } else {
            String k = FileDownloadUtils.m13677k(P.mo13875p());
            if (k != null) {
                file = new File(k);
            } else {
                throw new InvalidParameterException(FileDownloadUtils.m13706a("the provided mPath[%s] is invalid, can't find its directory", P.mo13875p()));
            }
        }
        if (!file.exists() && !file.mkdirs() && !file.exists()) {
            throw new IOException(FileDownloadUtils.m13706a("Create parent directory failed, please make sure you have permission to create file or directory on the path: %s", file.getAbsolutePath()));
        }
    }

    /* renamed from: t */
    private int m13833t() {
        return this.f27377c.mo13825ac().mo13927P().mo13880k();
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter.AbstractC4773b
    /* renamed from: r */
    public void mo13835r() {
        if (this.f27378d != 10) {
            FileDownloadLog.m13736d(this, "High concurrent cause, this task %d will not start, because the of status isn't toLaunchPool: %d", Integer.valueOf(m13833t()), Byte.valueOf(this.f27378d));
            return;
        }
        BaseDownloadTask.AbstractC4767b ac = this.f27377c.mo13825ac();
        BaseDownloadTask P = ac.mo13927P();
        ILostServiceConnectedHandler n = FileDownloader.m13383a().m13343n();
        try {
            if (!n.mo14138c(ac)) {
                synchronized (this.f27376b) {
                    if (this.f27378d != 10) {
                        FileDownloadLog.m13736d(this, "High concurrent cause, this task %d will not start, the status can't assign to toFileDownloadService, because the status isn't toLaunchPool: %d", Integer.valueOf(m13833t()), Byte.valueOf(this.f27378d));
                        return;
                    }
                    this.f27378d = FileDownloadStatus.f27579b;
                    FileDownloadList.m13655a().m13646b(ac);
                    if (!FileDownloadHelper.m13749a(P.mo13880k(), P.mo13872s(), P.mo13940C(), true)) {
                        boolean a = FileDownloadServiceProxy.m13501a().mo13314a(P.mo13878m(), P.mo13875p(), P.mo13874q(), P.mo13877n(), P.mo13876o(), P.mo13932K(), P.mo13940C(), this.f27377c.mo13826ab(), P.mo13928O());
                        if (this.f27378d == -2) {
                            FileDownloadLog.m13736d(this, "High concurrent cause, this task %d will be paused,because of the status is paused, so the pause action must be applied", Integer.valueOf(m13833t()));
                            if (a) {
                                FileDownloadServiceProxy.m13501a().mo13319a(m13833t());
                            }
                        } else if (a) {
                            n.mo14139b(ac);
                        } else if (!n.mo14138c(ac)) {
                            MessageSnapshot a2 = mo13855a(new RuntimeException("Occur Unknown Error, when request to start maybe some problem in binder, maybe the process was killed in unexpected."));
                            if (FileDownloadList.m13655a().m13652a(ac)) {
                                n.mo14139b(ac);
                                FileDownloadList.m13655a().m13646b(ac);
                            }
                            FileDownloadList.m13655a().m13651a(ac, a2);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            FileDownloadList.m13655a().m13651a(ac, mo13855a(th));
        }
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter.AbstractC4773b
    /* renamed from: a */
    public boolean mo13857a(FileDownloadListener lVar) {
        return this.f27377c.mo13825ac().mo13927P().mo13871t() == lVar;
    }
}
