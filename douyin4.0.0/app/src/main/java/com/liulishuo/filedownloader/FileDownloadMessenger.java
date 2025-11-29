package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.ITaskHunter;
import com.liulishuo.filedownloader.message.BlockCompleteMessage;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.model.FileDownloadStatus;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.liulishuo.filedownloader.n */
/* loaded from: classes2.dex */
class FileDownloadMessenger implements IFileDownloadMessenger {

    /* renamed from: a */
    private BaseDownloadTask.AbstractC4767b f27591a;

    /* renamed from: b */
    private BaseDownloadTask.AbstractC4769d f27592b;

    /* renamed from: c */
    private Queue<MessageSnapshot> f27593c;

    /* renamed from: d */
    private boolean f27594d = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FileDownloadMessenger(BaseDownloadTask.AbstractC4767b bVar, BaseDownloadTask.AbstractC4769d dVar) {
        m13529b(bVar, dVar);
    }

    /* renamed from: b */
    private void m13529b(BaseDownloadTask.AbstractC4767b bVar, BaseDownloadTask.AbstractC4769d dVar) {
        this.f27591a = bVar;
        this.f27592b = dVar;
        this.f27593c = new LinkedBlockingQueue();
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: a */
    public boolean mo13335a() {
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "notify begin %s", this.f27591a);
        }
        if (this.f27591a == null) {
            FileDownloadLog.m13736d(this, "can't begin the task, the holder fo the messenger is nil, %d", Integer.valueOf(this.f27593c.size()));
            return false;
        }
        this.f27592b.mo13858a();
        return true;
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: a */
    public void mo13333a(MessageSnapshot messageSnapshot) {
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "notify pending %s", this.f27591a);
        }
        this.f27592b.mo13859N_();
        m13528k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: b */
    public void mo13331b(MessageSnapshot messageSnapshot) {
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "notify started %s", this.f27591a);
        }
        this.f27592b.mo13859N_();
        m13528k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: c */
    public void mo13329c(MessageSnapshot messageSnapshot) {
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "notify connected %s", this.f27591a);
        }
        this.f27592b.mo13859N_();
        m13528k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: d */
    public void mo13327d(MessageSnapshot messageSnapshot) {
        BaseDownloadTask P = this.f27591a.mo13927P();
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "notify progress %s %d %d", P, Long.valueOf(P.mo13868w()), Long.valueOf(P.mo13865z()));
        }
        if (P.mo13877n() > 0) {
            this.f27592b.mo13859N_();
            m13528k(messageSnapshot);
        } else if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "notify progress but client not request notify %s", this.f27591a);
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: e */
    public void mo13325e(MessageSnapshot messageSnapshot) {
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "notify block completed %s %s", this.f27591a, Thread.currentThread().getName());
        }
        this.f27592b.mo13859N_();
        m13528k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: f */
    public void mo13324f(MessageSnapshot messageSnapshot) {
        if (FileDownloadLog.f27424a) {
            BaseDownloadTask P = this.f27591a.mo13927P();
            FileDownloadLog.m13737c(this, "notify retry %s %d %d %s", this.f27591a, Integer.valueOf(P.mo13932K()), Integer.valueOf(P.mo13931L()), P.mo13938E());
        }
        this.f27592b.mo13859N_();
        m13528k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: g */
    public void mo13323g(MessageSnapshot messageSnapshot) {
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "notify warn %s", this.f27591a);
        }
        this.f27592b.mo13853c();
        m13528k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: h */
    public void mo13322h(MessageSnapshot messageSnapshot) {
        if (FileDownloadLog.f27424a) {
            BaseDownloadTask.AbstractC4767b bVar = this.f27591a;
            FileDownloadLog.m13737c(this, "notify error %s %s", bVar, bVar.mo13927P().mo13938E());
        }
        this.f27592b.mo13853c();
        m13528k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: i */
    public void mo13321i(MessageSnapshot messageSnapshot) {
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "notify paused %s", this.f27591a);
        }
        this.f27592b.mo13853c();
        m13528k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: j */
    public void mo13320j(MessageSnapshot messageSnapshot) {
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "notify completed %s", this.f27591a);
        }
        this.f27592b.mo13853c();
        m13528k(messageSnapshot);
    }

    /* renamed from: k */
    private void m13528k(MessageSnapshot messageSnapshot) {
        BaseDownloadTask.AbstractC4767b bVar = this.f27591a;
        if (bVar == null) {
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, "occur this case, it would be the host task of this messenger has been over(paused/warn/completed/error) on the other thread before receiving the snapshot(id[%d], status[%d])", Integer.valueOf(messageSnapshot.mo13623c()), Byte.valueOf(messageSnapshot.mo13624b()));
            }
        } else if (this.f27594d || bVar.mo13927P().mo13871t() == null) {
            if ((FileDownloadMonitor.m13524c() || this.f27591a.mo13905aa()) && messageSnapshot.mo13624b() == 4) {
                this.f27592b.mo13853c();
            }
            m13530a(messageSnapshot.mo13624b());
        } else {
            this.f27593c.offer(messageSnapshot);
            FileDownloadMessageStation.m13638a().m13636a(this);
        }
    }

    /* renamed from: a */
    private void m13530a(int i) {
        if (FileDownloadStatus.m13535a(i)) {
            if (!this.f27593c.isEmpty()) {
                MessageSnapshot peek = this.f27593c.peek();
                FileDownloadLog.m13736d(this, "the messenger[%s](with id[%d]) has already accomplished all his job, but there still are some messages in parcel queue[%d] queue-top-status[%d]", this, Integer.valueOf(peek.mo13623c()), Integer.valueOf(this.f27593c.size()), Byte.valueOf(peek.mo13624b()));
            }
            this.f27591a = null;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: b */
    public void mo13332b() {
        if (!this.f27594d) {
            MessageSnapshot poll = this.f27593c.poll();
            byte b = poll.mo13624b();
            BaseDownloadTask.AbstractC4767b bVar = this.f27591a;
            if (bVar != null) {
                BaseDownloadTask P = bVar.mo13927P();
                FileDownloadListener t = P.mo13871t();
                ITaskHunter.AbstractC4772a Q = bVar.mo13926Q();
                m13530a(b);
                if (t != null && !t.m13639a()) {
                    if (b == 4) {
                        try {
                            t.mo6734b(P);
                            mo13320j(((BlockCompleteMessage) poll).mo13628a());
                        } catch (Throwable th) {
                            mo13322h(Q.mo13855a(th));
                        }
                    } else {
                        FileDownloadLargeFileListener hVar = null;
                        if (t instanceof FileDownloadLargeFileListener) {
                            hVar = (FileDownloadLargeFileListener) t;
                        }
                        switch (b) {
                            case -4:
                                t.mo6730d(P);
                                return;
                            case -3:
                                t.mo6732c(P);
                                return;
                            case -2:
                                if (hVar != null) {
                                    hVar.m13665c(P, poll.mo13618h(), poll.mo13617i());
                                    return;
                                } else {
                                    t.mo6731c(P, poll.mo13616j(), poll.mo13615k());
                                    return;
                                }
                            case -1:
                                t.mo6736a(P, poll.mo13622d());
                                return;
                            case 0:
                            case 4:
                            default:
                                return;
                            case 1:
                                if (hVar != null) {
                                    hVar.m13669a(P, poll.mo13618h(), poll.mo13617i());
                                    return;
                                } else {
                                    t.mo6738a(P, poll.mo13616j(), poll.mo13615k());
                                    return;
                                }
                            case 2:
                                if (hVar != null) {
                                    hVar.m13668a(P, poll.mo13619g(), poll.mo13620f(), P.mo13868w(), poll.mo13617i());
                                    return;
                                } else {
                                    t.mo6737a(P, poll.mo13619g(), poll.mo13620f(), P.mo13869v(), poll.mo13615k());
                                    return;
                                }
                            case 3:
                                if (hVar != null) {
                                    hVar.m13666b(P, poll.mo13618h(), P.mo13865z());
                                    return;
                                } else {
                                    t.mo6733b(P, poll.mo13616j(), P.mo13866y());
                                    return;
                                }
                            case 5:
                                if (hVar != null) {
                                    hVar.m13667a(P, poll.mo13622d(), poll.mo13621e(), poll.mo13618h());
                                    return;
                                } else {
                                    t.mo6735a(P, poll.mo13622d(), poll.mo13621e(), poll.mo13616j());
                                    return;
                                }
                            case 6:
                                t.mo6739a(P);
                                return;
                        }
                    }
                }
            } else {
                throw new IllegalArgumentException(FileDownloadUtils.m13706a("can't handover the message, no master to receive this message(status[%d]) size[%d]", Integer.valueOf(b), Integer.valueOf(this.f27593c.size())));
            }
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: c */
    public boolean mo13330c() {
        return this.f27591a.mo13927P().mo13930M();
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: a */
    public void mo13334a(BaseDownloadTask.AbstractC4767b bVar, BaseDownloadTask.AbstractC4769d dVar) {
        if (this.f27591a == null) {
            m13529b(bVar, dVar);
            return;
        }
        throw new IllegalStateException(FileDownloadUtils.m13706a("the messenger is working, can't re-appointment for %s", bVar));
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: d */
    public boolean mo13328d() {
        return this.f27593c.peek().mo13624b() == 4;
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: e */
    public void mo13326e() {
        this.f27594d = true;
    }

    public String toString() {
        Object[] objArr = new Object[2];
        BaseDownloadTask.AbstractC4767b bVar = this.f27591a;
        objArr[0] = Integer.valueOf(bVar == null ? -1 : bVar.mo13927P().mo13880k());
        objArr[1] = super.toString();
        return FileDownloadUtils.m13706a("%d:%s", objArr);
    }
}
