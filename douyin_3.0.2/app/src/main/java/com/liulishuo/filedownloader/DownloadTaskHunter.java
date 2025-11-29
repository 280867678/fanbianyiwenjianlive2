package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.IDownloadSpeed;
import com.liulishuo.filedownloader.ITaskHunter;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.MessageSnapshotTaker;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadStatus;
import com.liulishuo.filedownloader.p250g.FileDownloadHelper;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;
import java.io.File;
import java.io.IOException;
import java.security.InvalidParameterException;
import java.util.ArrayList;

/* renamed from: com.liulishuo.filedownloader.e */
/* loaded from: classes2.dex */
public class DownloadTaskHunter implements BaseDownloadTask.AbstractC4380d, ITaskHunter, ITaskHunter.AbstractC4383a, ITaskHunter.AbstractC4384b {

    /* renamed from: a */
    private IFileDownloadMessenger f25191a;

    /* renamed from: b */
    private final Object f25192b;

    /* renamed from: c */
    private final AbstractC4419a f25193c;

    /* renamed from: f */
    private final IDownloadSpeed.AbstractC4470b f25196f;

    /* renamed from: g */
    private final IDownloadSpeed.AbstractC4469a f25197g;

    /* renamed from: h */
    private long f25198h;

    /* renamed from: i */
    private long f25199i;

    /* renamed from: j */
    private int f25200j;

    /* renamed from: k */
    private boolean f25201k;

    /* renamed from: l */
    private boolean f25202l;

    /* renamed from: m */
    private String f25203m;

    /* renamed from: d */
    private volatile byte f25194d = 0;

    /* renamed from: e */
    private Throwable f25195e = null;

    /* renamed from: n */
    private boolean f25204n = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadTaskHunter.java */
    /* renamed from: com.liulishuo.filedownloader.e$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4419a {
        /* renamed from: ab */
        FileDownloadHeader mo11424ab();

        /* renamed from: ac */
        BaseDownloadTask.AbstractC4378b mo11423ac();

        /* renamed from: ad */
        ArrayList<BaseDownloadTask.AbstractC4377a> mo11422ad();

        /* renamed from: d */
        void mo11414d(String str);
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter.AbstractC4383a
    /* renamed from: a */
    public boolean mo11454a(MessageSnapshot messageSnapshot) {
        if (!FileDownloadStatus.m11132a(mo11444g(), messageSnapshot.mo11222b())) {
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, "can't update mStatus change by keep ahead, %d, but the current mStatus is %d, %d", Byte.valueOf(this.f25194d), Byte.valueOf(mo11444g()), Integer.valueOf(m11431t()));
            }
            return false;
        }
        m11446e(messageSnapshot);
        return true;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter.AbstractC4383a
    /* renamed from: b */
    public boolean mo11452b(MessageSnapshot messageSnapshot) {
        byte g = mo11444g();
        byte b = messageSnapshot.mo11222b();
        if (-2 == g && FileDownloadStatus.m11130b(b)) {
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, "High concurrent cause, callback pending, but has already be paused %d", Integer.valueOf(m11431t()));
            }
            return true;
        } else if (!FileDownloadStatus.m11129b(g, b)) {
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, "can't update mStatus change by keep flow, %d, but the current mStatus is %d, %d", Byte.valueOf(this.f25194d), Byte.valueOf(mo11444g()), Integer.valueOf(m11431t()));
            }
            return false;
        } else {
            m11446e(messageSnapshot);
            return true;
        }
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter.AbstractC4383a
    /* renamed from: c */
    public boolean mo11450c(MessageSnapshot messageSnapshot) {
        if (!FileDownloadStatus.m11131a(this.f25193c.mo11423ac().mo11525P())) {
            return false;
        }
        m11446e(messageSnapshot);
        return true;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter.AbstractC4383a
    /* renamed from: d */
    public boolean mo11448d(MessageSnapshot messageSnapshot) {
        if (!this.f25193c.mo11423ac().mo11525P().mo11472q() || messageSnapshot.mo11222b() != -4 || mo11444g() != 2) {
            return false;
        }
        m11446e(messageSnapshot);
        return true;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter.AbstractC4383a
    /* renamed from: d */
    public IFileDownloadMessenger mo11449d() {
        return this.f25191a;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter.AbstractC4383a
    /* renamed from: a */
    public MessageSnapshot mo11453a(Throwable th) {
        this.f25194d = (byte) -1;
        this.f25195e = th;
        return MessageSnapshotTaker.m11202a(m11431t(), mo11442i(), th);
    }

    /* renamed from: e */
    private void m11446e(MessageSnapshot messageSnapshot) {
        BaseDownloadTask P = this.f25193c.mo11423ac().mo11525P();
        byte b = messageSnapshot.mo11222b();
        this.f25194d = b;
        this.f25201k = messageSnapshot.mo11211m();
        switch (b) {
            case -4:
                this.f25196f.mo10937a();
                int a = FileDownloadList.m11253a().m11252a(P.mo11478k());
                if (a + ((a > 1 || !P.mo11472q()) ? 0 : FileDownloadList.m11253a().m11252a(FileDownloadUtils.m11296b(P.mo11476m(), P.mo11470s()))) <= 1) {
                    byte d = FileDownloadServiceProxy.m11099a().mo10905d(P.mo11478k());
                    FileDownloadLog.m11334d(this, "warn, but no mListener to receive, switch to pending %d %d", Integer.valueOf(P.mo11478k()), Integer.valueOf(d));
                    if (FileDownloadStatus.m11130b(d)) {
                        this.f25194d = (byte) 1;
                        this.f25199i = messageSnapshot.mo11215i();
                        this.f25198h = messageSnapshot.mo11216h();
                        this.f25196f.mo10936a(this.f25198h);
                        this.f25191a.mo10931a(((MessageSnapshot.AbstractC4449a) messageSnapshot).mo11223a());
                        return;
                    }
                }
                FileDownloadList.m11253a().m11249a(this.f25193c.mo11423ac(), messageSnapshot);
                return;
            case -3:
                this.f25204n = messageSnapshot.mo11212l();
                this.f25198h = messageSnapshot.mo11215i();
                this.f25199i = messageSnapshot.mo11215i();
                FileDownloadList.m11253a().m11249a(this.f25193c.mo11423ac(), messageSnapshot);
                return;
            case -2:
            case 0:
            case 4:
            default:
                return;
            case -1:
                this.f25195e = messageSnapshot.mo11220d();
                this.f25198h = messageSnapshot.mo11216h();
                FileDownloadList.m11253a().m11249a(this.f25193c.mo11423ac(), messageSnapshot);
                return;
            case 1:
                this.f25198h = messageSnapshot.mo11216h();
                this.f25199i = messageSnapshot.mo11215i();
                this.f25191a.mo10931a(messageSnapshot);
                return;
            case 2:
                this.f25199i = messageSnapshot.mo11215i();
                this.f25202l = messageSnapshot.mo11218f();
                this.f25203m = messageSnapshot.mo11217g();
                String n = messageSnapshot.mo11210n();
                if (n != null) {
                    if (P.mo11471r() != null) {
                        FileDownloadLog.m11334d(this, "already has mFilename[%s], but assign mFilename[%s] again", P.mo11471r(), n);
                    }
                    this.f25193c.mo11414d(n);
                }
                this.f25196f.mo10936a(this.f25198h);
                this.f25191a.mo10927c(messageSnapshot);
                return;
            case 3:
                this.f25198h = messageSnapshot.mo11216h();
                this.f25196f.mo10934c(messageSnapshot.mo11216h());
                this.f25191a.mo10925d(messageSnapshot);
                return;
            case 5:
                this.f25198h = messageSnapshot.mo11216h();
                this.f25195e = messageSnapshot.mo11220d();
                this.f25200j = messageSnapshot.mo11219e();
                this.f25196f.mo10937a();
                this.f25191a.mo10922f(messageSnapshot);
                return;
            case 6:
                this.f25191a.mo10929b(messageSnapshot);
                return;
        }
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4380d
    /* renamed from: a */
    public void mo11456a() {
        if (FileDownloadMonitor.m11122c()) {
            FileDownloadMonitor.m11123b().m11119b(this.f25193c.mo11423ac().mo11525P());
        }
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11333e(this, "filedownloader:lifecycle:start %s by %d ", toString(), Byte.valueOf(mo11444g()));
        }
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4380d
    /* renamed from: O_ */
    public void mo11457O_() {
        if (FileDownloadMonitor.m11122c() && mo11444g() == 6) {
            FileDownloadMonitor.m11123b().m11118c(this.f25193c.mo11423ac().mo11525P());
        }
    }

    @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4380d
    /* renamed from: c */
    public void mo11451c() {
        BaseDownloadTask P = this.f25193c.mo11423ac().mo11525P();
        if (FileDownloadMonitor.m11122c()) {
            FileDownloadMonitor.m11123b().m11117d(P);
        }
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11333e(this, "filedownloader:lifecycle:over %s by %d ", toString(), Byte.valueOf(mo11444g()));
        }
        this.f25196f.mo10935b(this.f25198h);
        if (this.f25193c.mo11422ad() != null) {
            ArrayList arrayList = (ArrayList) this.f25193c.mo11422ad().clone();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((BaseDownloadTask.AbstractC4377a) arrayList.get(i)).mo11320a(P);
            }
        }
        FileDownloader.m10981a().m10941n().mo11737b(this.f25193c.mo11423ac());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DownloadTaskHunter(AbstractC4419a aVar, Object obj) {
        this.f25192b = obj;
        this.f25193c = aVar;
        DownloadSpeedMonitor cVar = new DownloadSpeedMonitor();
        this.f25196f = cVar;
        this.f25197g = cVar;
        this.f25191a = new FileDownloadMessenger(aVar.mo11423ac(), this);
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: e */
    public void mo11447e() {
        boolean z;
        synchronized (this.f25192b) {
            if (this.f25194d != 0) {
                FileDownloadLog.m11334d(this, "High concurrent cause, this task %d will not input to launch pool, because of the status isn't idle : %d", Integer.valueOf(m11431t()), Byte.valueOf(this.f25194d));
                return;
            }
            this.f25194d = (byte) 10;
            BaseDownloadTask.AbstractC4378b ac = this.f25193c.mo11423ac();
            BaseDownloadTask P = ac.mo11525P();
            if (FileDownloadMonitor.m11122c()) {
                FileDownloadMonitor.m11123b().m11120a(P);
            }
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11333e(this, "call start Url[%s], Path[%s] Listener[%s], Tag[%s]", P.mo11476m(), P.mo11473p(), P.mo11469t(), P.mo11534G());
            }
            try {
                m11432s();
                z = true;
            } catch (Throwable th) {
                FileDownloadList.m11253a().m11244b(ac);
                FileDownloadList.m11253a().m11249a(ac, mo11453a(th));
                z = false;
            }
            if (z) {
                FileDownloadTaskLauncher.m10994a().m10993a(this);
            }
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11333e(this, "the task[%d] has been into the launch pool.", Integer.valueOf(m11431t()));
            }
        }
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: f */
    public boolean mo11445f() {
        if (FileDownloadStatus.m11133a(mo11444g())) {
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, "High concurrent cause, Already is over, can't pause again, %d %d", Byte.valueOf(mo11444g()), Integer.valueOf(this.f25193c.mo11423ac().mo11525P().mo11478k()));
            }
            return false;
        }
        this.f25194d = (byte) -2;
        BaseDownloadTask.AbstractC4378b ac = this.f25193c.mo11423ac();
        BaseDownloadTask P = ac.mo11525P();
        FileDownloadTaskLauncher.m10994a().m10990b(this);
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11333e(this, "the task[%d] has been expired from the launch pool.", Integer.valueOf(m11431t()));
        }
        if (FileDownloader.m10981a().m10945j()) {
            FileDownloadServiceProxy.m11099a().mo10917a(P.mo11478k());
        } else if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "request pause the task[%d] to the download service, but the download service isn't connected yet.", Integer.valueOf(P.mo11478k()));
        }
        FileDownloadList.m11253a().m11244b(ac);
        FileDownloadList.m11253a().m11249a(ac, MessageSnapshotTaker.m11200a(P));
        FileDownloader.m10981a().m10941n().mo11737b(ac);
        return true;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: g */
    public byte mo11444g() {
        return this.f25194d;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: h */
    public void mo11443h() {
        this.f25195e = null;
        this.f25203m = null;
        this.f25202l = false;
        this.f25200j = 0;
        this.f25204n = false;
        this.f25201k = false;
        this.f25198h = 0L;
        this.f25199i = 0L;
        this.f25196f.mo10937a();
        if (FileDownloadStatus.m11133a(this.f25194d)) {
            this.f25191a.mo10924e();
            this.f25191a = new FileDownloadMessenger(this.f25193c.mo11423ac(), this);
        } else {
            this.f25191a.mo10932a(this.f25193c.mo11423ac(), this);
        }
        this.f25194d = (byte) 0;
    }

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.AbstractC4469a
    /* renamed from: a */
    public void mo10939a(int i) {
        this.f25197g.mo10939a(i);
    }

    @Override // com.liulishuo.filedownloader.IDownloadSpeed.AbstractC4469a
    /* renamed from: b */
    public int mo10938b() {
        return this.f25197g.mo10938b();
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: i */
    public long mo11442i() {
        return this.f25198h;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: j */
    public long mo11441j() {
        return this.f25199i;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: k */
    public Throwable mo11440k() {
        return this.f25195e;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: l */
    public int mo11439l() {
        return this.f25200j;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: m */
    public boolean mo11438m() {
        return this.f25204n;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: n */
    public boolean mo11437n() {
        return this.f25202l;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: o */
    public String mo11436o() {
        return this.f25203m;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: p */
    public boolean mo11435p() {
        return this.f25201k;
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter
    /* renamed from: q */
    public void mo11434q() {
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "free the task %d, when the status is %d", Integer.valueOf(m11431t()), Byte.valueOf(this.f25194d));
        }
        this.f25194d = (byte) 0;
    }

    /* renamed from: s */
    private void m11432s() throws IOException {
        File file;
        BaseDownloadTask P = this.f25193c.mo11423ac().mo11525P();
        if (P.mo11473p() == null) {
            P.mo11507a(FileDownloadUtils.m11297b(P.mo11476m()));
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, "save Path is null to %s", P.mo11473p());
            }
        }
        if (P.mo11472q()) {
            file = new File(P.mo11473p());
        } else {
            String k = FileDownloadUtils.m11275k(P.mo11473p());
            if (k != null) {
                file = new File(k);
            } else {
                throw new InvalidParameterException(FileDownloadUtils.m11304a("the provided mPath[%s] is invalid, can't find its directory", P.mo11473p()));
            }
        }
        if (!file.exists() && !file.mkdirs() && !file.exists()) {
            throw new IOException(FileDownloadUtils.m11304a("Create parent directory failed, please make sure you have permission to create file or directory on the path: %s", file.getAbsolutePath()));
        }
    }

    /* renamed from: t */
    private int m11431t() {
        return this.f25193c.mo11423ac().mo11525P().mo11478k();
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter.AbstractC4384b
    /* renamed from: r */
    public void mo11433r() {
        if (this.f25194d != 10) {
            FileDownloadLog.m11334d(this, "High concurrent cause, this task %d will not start, because the of status isn't toLaunchPool: %d", Integer.valueOf(m11431t()), Byte.valueOf(this.f25194d));
            return;
        }
        BaseDownloadTask.AbstractC4378b ac = this.f25193c.mo11423ac();
        BaseDownloadTask P = ac.mo11525P();
        ILostServiceConnectedHandler n = FileDownloader.m10981a().m10941n();
        try {
            if (!n.mo11736c(ac)) {
                synchronized (this.f25192b) {
                    if (this.f25194d != 10) {
                        FileDownloadLog.m11334d(this, "High concurrent cause, this task %d will not start, the status can't assign to toFileDownloadService, because the status isn't toLaunchPool: %d", Integer.valueOf(m11431t()), Byte.valueOf(this.f25194d));
                        return;
                    }
                    this.f25194d = FileDownloadStatus.f25395b;
                    FileDownloadList.m11253a().m11244b(ac);
                    if (!FileDownloadHelper.m11347a(P.mo11478k(), P.mo11470s(), P.mo11538C(), true)) {
                        boolean a = FileDownloadServiceProxy.m11099a().mo10912a(P.mo11476m(), P.mo11473p(), P.mo11472q(), P.mo11475n(), P.mo11474o(), P.mo11530K(), P.mo11538C(), this.f25193c.mo11424ab(), P.mo11526O());
                        if (this.f25194d == -2) {
                            FileDownloadLog.m11334d(this, "High concurrent cause, this task %d will be paused,because of the status is paused, so the pause action must be applied", Integer.valueOf(m11431t()));
                            if (a) {
                                FileDownloadServiceProxy.m11099a().mo10917a(m11431t());
                            }
                        } else if (a) {
                            n.mo11737b(ac);
                        } else if (!n.mo11736c(ac)) {
                            MessageSnapshot a2 = mo11453a(new RuntimeException("Occur Unknown Error, when request to start maybe some problem in binder, maybe the process was killed in unexpected."));
                            if (FileDownloadList.m11253a().m11250a(ac)) {
                                n.mo11737b(ac);
                                FileDownloadList.m11253a().m11244b(ac);
                            }
                            FileDownloadList.m11253a().m11249a(ac, a2);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            FileDownloadList.m11253a().m11249a(ac, mo11453a(th));
        }
    }

    @Override // com.liulishuo.filedownloader.ITaskHunter.AbstractC4384b
    /* renamed from: a */
    public boolean mo11455a(FileDownloadListener lVar) {
        return this.f25193c.mo11423ac().mo11525P().mo11469t() == lVar;
    }
}
