package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.ITaskHunter;
import com.liulishuo.filedownloader.message.BlockCompleteMessage;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.model.FileDownloadStatus;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.liulishuo.filedownloader.n */
/* loaded from: classes2.dex */
class FileDownloadMessenger implements IFileDownloadMessenger {

    /* renamed from: a */
    private BaseDownloadTask.AbstractC4378b f25407a;

    /* renamed from: b */
    private BaseDownloadTask.AbstractC4380d f25408b;

    /* renamed from: c */
    private Queue<MessageSnapshot> f25409c;

    /* renamed from: d */
    private boolean f25410d = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FileDownloadMessenger(BaseDownloadTask.AbstractC4378b bVar, BaseDownloadTask.AbstractC4380d dVar) {
        m11127b(bVar, dVar);
    }

    /* renamed from: b */
    private void m11127b(BaseDownloadTask.AbstractC4378b bVar, BaseDownloadTask.AbstractC4380d dVar) {
        this.f25407a = bVar;
        this.f25408b = dVar;
        this.f25409c = new LinkedBlockingQueue();
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: a */
    public boolean mo10933a() {
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "notify begin %s", this.f25407a);
        }
        if (this.f25407a == null) {
            FileDownloadLog.m11334d(this, "can't begin the task, the holder fo the messenger is nil, %d", Integer.valueOf(this.f25409c.size()));
            return false;
        }
        this.f25408b.mo11456a();
        return true;
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: a */
    public void mo10931a(MessageSnapshot messageSnapshot) {
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "notify pending %s", this.f25407a);
        }
        this.f25408b.mo11457O_();
        m11126k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: b */
    public void mo10929b(MessageSnapshot messageSnapshot) {
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "notify started %s", this.f25407a);
        }
        this.f25408b.mo11457O_();
        m11126k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: c */
    public void mo10927c(MessageSnapshot messageSnapshot) {
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "notify connected %s", this.f25407a);
        }
        this.f25408b.mo11457O_();
        m11126k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: d */
    public void mo10925d(MessageSnapshot messageSnapshot) {
        BaseDownloadTask P = this.f25407a.mo11525P();
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "notify progress %s %d %d", P, Long.valueOf(P.mo11466w()), Long.valueOf(P.mo11463z()));
        }
        if (P.mo11475n() > 0) {
            this.f25408b.mo11457O_();
            m11126k(messageSnapshot);
        } else if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "notify progress but client not request notify %s", this.f25407a);
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: e */
    public void mo10923e(MessageSnapshot messageSnapshot) {
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "notify block completed %s %s", this.f25407a, Thread.currentThread().getName());
        }
        this.f25408b.mo11457O_();
        m11126k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: f */
    public void mo10922f(MessageSnapshot messageSnapshot) {
        if (FileDownloadLog.f25240a) {
            BaseDownloadTask P = this.f25407a.mo11525P();
            FileDownloadLog.m11335c(this, "notify retry %s %d %d %s", this.f25407a, Integer.valueOf(P.mo11530K()), Integer.valueOf(P.mo11529L()), P.mo11536E());
        }
        this.f25408b.mo11457O_();
        m11126k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: g */
    public void mo10921g(MessageSnapshot messageSnapshot) {
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "notify warn %s", this.f25407a);
        }
        this.f25408b.mo11451c();
        m11126k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: h */
    public void mo10920h(MessageSnapshot messageSnapshot) {
        if (FileDownloadLog.f25240a) {
            BaseDownloadTask.AbstractC4378b bVar = this.f25407a;
            FileDownloadLog.m11335c(this, "notify error %s %s", bVar, bVar.mo11525P().mo11536E());
        }
        this.f25408b.mo11451c();
        m11126k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: i */
    public void mo10919i(MessageSnapshot messageSnapshot) {
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "notify paused %s", this.f25407a);
        }
        this.f25408b.mo11451c();
        m11126k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: j */
    public void mo10918j(MessageSnapshot messageSnapshot) {
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "notify completed %s", this.f25407a);
        }
        this.f25408b.mo11451c();
        m11126k(messageSnapshot);
    }

    /* renamed from: k */
    private void m11126k(MessageSnapshot messageSnapshot) {
        BaseDownloadTask.AbstractC4378b bVar = this.f25407a;
        if (bVar == null) {
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, "occur this case, it would be the host task of this messenger has been over(paused/warn/completed/error) on the other thread before receiving the snapshot(id[%d], status[%d])", Integer.valueOf(messageSnapshot.mo11221c()), Byte.valueOf(messageSnapshot.mo11222b()));
            }
        } else if (this.f25410d || bVar.mo11525P().mo11469t() == null) {
            if ((FileDownloadMonitor.m11122c() || this.f25407a.mo11503aa()) && messageSnapshot.mo11222b() == 4) {
                this.f25408b.mo11451c();
            }
            m11128a(messageSnapshot.mo11222b());
        } else {
            this.f25409c.offer(messageSnapshot);
            FileDownloadMessageStation.m11236a().m11234a(this);
        }
    }

    /* renamed from: a */
    private void m11128a(int i) {
        if (FileDownloadStatus.m11133a(i)) {
            if (!this.f25409c.isEmpty()) {
                MessageSnapshot peek = this.f25409c.peek();
                FileDownloadLog.m11334d(this, "the messenger[%s](with id[%d]) has already accomplished all his job, but there still are some messages in parcel queue[%d] queue-top-status[%d]", this, Integer.valueOf(peek.mo11221c()), Integer.valueOf(this.f25409c.size()), Byte.valueOf(peek.mo11222b()));
            }
            this.f25407a = null;
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: b */
    public void mo10930b() {
        if (!this.f25410d) {
            MessageSnapshot poll = this.f25409c.poll();
            byte b = poll.mo11222b();
            BaseDownloadTask.AbstractC4378b bVar = this.f25407a;
            if (bVar != null) {
                BaseDownloadTask P = bVar.mo11525P();
                FileDownloadListener t = P.mo11469t();
                ITaskHunter.AbstractC4383a Q = bVar.mo11524Q();
                m11128a(b);
                if (t != null && !t.m11237a()) {
                    if (b == 4) {
                        try {
                            t.mo6559b(P);
                            mo10918j(((BlockCompleteMessage) poll).mo11226a());
                        } catch (Throwable th) {
                            mo10920h(Q.mo11453a(th));
                        }
                    } else {
                        FileDownloadLargeFileListener hVar = null;
                        if (t instanceof FileDownloadLargeFileListener) {
                            hVar = (FileDownloadLargeFileListener) t;
                        }
                        switch (b) {
                            case -4:
                                t.mo6555d(P);
                                return;
                            case -3:
                                t.mo6557c(P);
                                return;
                            case -2:
                                if (hVar != null) {
                                    hVar.m11263c(P, poll.mo11216h(), poll.mo11215i());
                                    return;
                                } else {
                                    t.mo6556c(P, poll.mo11214j(), poll.mo11213k());
                                    return;
                                }
                            case -1:
                                t.mo6561a(P, poll.mo11220d());
                                return;
                            case 0:
                            case 4:
                            default:
                                return;
                            case 1:
                                if (hVar != null) {
                                    hVar.m11267a(P, poll.mo11216h(), poll.mo11215i());
                                    return;
                                } else {
                                    t.mo6563a(P, poll.mo11214j(), poll.mo11213k());
                                    return;
                                }
                            case 2:
                                if (hVar != null) {
                                    hVar.m11266a(P, poll.mo11217g(), poll.mo11218f(), P.mo11466w(), poll.mo11215i());
                                    return;
                                } else {
                                    t.mo6562a(P, poll.mo11217g(), poll.mo11218f(), P.mo11467v(), poll.mo11213k());
                                    return;
                                }
                            case 3:
                                if (hVar != null) {
                                    hVar.m11264b(P, poll.mo11216h(), P.mo11463z());
                                    return;
                                } else {
                                    t.mo6558b(P, poll.mo11214j(), P.mo11464y());
                                    return;
                                }
                            case 5:
                                if (hVar != null) {
                                    hVar.m11265a(P, poll.mo11220d(), poll.mo11219e(), poll.mo11216h());
                                    return;
                                } else {
                                    t.mo6560a(P, poll.mo11220d(), poll.mo11219e(), poll.mo11214j());
                                    return;
                                }
                            case 6:
                                t.mo6564a(P);
                                return;
                        }
                    }
                }
            } else {
                throw new IllegalArgumentException(FileDownloadUtils.m11304a("can't handover the message, no master to receive this message(status[%d]) size[%d]", Integer.valueOf(b), Integer.valueOf(this.f25409c.size())));
            }
        }
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: c */
    public boolean mo10928c() {
        return this.f25407a.mo11525P().mo11528M();
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: a */
    public void mo10932a(BaseDownloadTask.AbstractC4378b bVar, BaseDownloadTask.AbstractC4380d dVar) {
        if (this.f25407a == null) {
            m11127b(bVar, dVar);
            return;
        }
        throw new IllegalStateException(FileDownloadUtils.m11304a("the messenger is working, can't re-appointment for %s", bVar));
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: d */
    public boolean mo10926d() {
        return this.f25409c.peek().mo11222b() == 4;
    }

    @Override // com.liulishuo.filedownloader.IFileDownloadMessenger
    /* renamed from: e */
    public void mo10924e() {
        this.f25410d = true;
    }

    public String toString() {
        Object[] objArr = new Object[2];
        BaseDownloadTask.AbstractC4378b bVar = this.f25407a;
        objArr[0] = Integer.valueOf(bVar == null ? -1 : bVar.mo11525P().mo11478k());
        objArr[1] = super.toString();
        return FileDownloadUtils.m11304a("%d:%s", objArr);
    }
}
