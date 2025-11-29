package com.one.cucumber.p292ui.mine;

import com.one.cucumber.constants.C8915i;
import com.one.cucumber.utils.C10700h;
import com.one.cucumber.utils.C10723w;
import com.success.wtsecret.wtsecret.C12050n;
import java.io.File;
import java.lang.ref.WeakReference;
import jaygoo.library.m3u8downloader.AbstractC18712j;
import jaygoo.library.m3u8downloader.bean.C18692a;
import org.xutils.common.util.LogUtil;
import org.xutils.p603ex.DbException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.one.cucumber.ui.mine.h */
/* loaded from: classes4.dex */
public class C9993h extends AbstractC18712j {

    /* renamed from: a */
    private C9988c f33613a;

    /* renamed from: b */
    private WeakReference<AbstractC9991f> f33614b;

    /* renamed from: c */
    private C9989d f33615c;

    /* renamed from: d */
    private boolean f33616d = false;

    /* renamed from: e */
    private long f33617e;

    public C9993h(AbstractC9991f fVar) {
        m38497a(fVar);
    }

    /* renamed from: a */
    public boolean m38497a(AbstractC9991f fVar) {
        if (fVar == null) {
            return false;
        }
        synchronized (C9993h.class) {
            if (this.f33613a != null && m38496b()) {
                return false;
            }
            this.f33613a = fVar.m38503d();
            this.f33614b = new WeakReference<>(fVar);
            return true;
        }
    }

    /* renamed from: a */
    public void m38498a(C9989d dVar) {
        this.f33615c = dVar;
    }

    /* renamed from: a */
    private AbstractC9991f m38500a() {
        AbstractC9991f fVar;
        WeakReference<AbstractC9991f> weakReference = this.f33614b;
        if (!(weakReference == null || (fVar = weakReference.get()) == null)) {
            C9988c d = fVar.m38503d();
            C9988c cVar = this.f33613a;
            if (cVar != null && cVar.equals(d)) {
                return fVar;
            }
        }
        return null;
    }

    /* renamed from: b */
    private boolean m38496b() {
        return this.f33613a.getState().value() > DownloadState.STARTED.value();
    }

    @Override // jaygoo.library.m3u8downloader.AbstractC18712j
    /* renamed from: a */
    public void mo14746a(C18692a aVar, long j, int i, int i2) {
        super.mo14746a(aVar, j, i, i2);
        StringBuilder sb = new StringBuilder();
        sb.append("onDownloadItem====");
        double d = j / 1024;
        Double.isNaN(d);
        sb.append(d / 1024.0d);
        LogUtil.m974e(sb.toString());
        this.f33613a.setRetryStatus(0);
        try {
            if (this.f33617e == 0) {
                C9988c cVar = this.f33613a;
                double d2 = this.f33617e;
                Double.isNaN(d2);
                cVar.setDownloadLenght((long) (d2 / 1024.0d));
            }
            this.f33617e += j;
            this.f33613a.setState(DownloadState.STARTED);
            if (aVar.m14830h() != null) {
                this.f33613a.setFileLength(aVar.m14830h().getFileSize());
                C9988c cVar2 = this.f33613a;
                double d3 = this.f33617e;
                Double.isNaN(d3);
                cVar2.setDownloadLenght((long) (d3 / 1024.0d));
            }
            if (this.f33613a.getFileLength() != 0) {
                this.f33613a.setProgress((int) (((this.f33617e / 1024) * 100) / this.f33613a.getFileLength()));
            }
            this.f33615c.m38527a(this.f33613a);
        } catch (DbException e) {
            LogUtil.m973e(e.getMessage(), e);
        }
        AbstractC9991f a = m38500a();
        if (a != null) {
            a.mo38510a(i, i2);
        }
    }

    @Override // jaygoo.library.m3u8downloader.AbstractC18712j
    /* renamed from: a */
    public void mo14747a(C18692a aVar) {
        super.mo14747a(aVar);
        synchronized (C9987b.class) {
            try {
                this.f33613a.setState(DownloadState.FINISHED);
                this.f33615c.m38527a(this.f33613a);
                this.f33615c.m38513c(this.f33613a);
            } catch (DbException e) {
                LogUtil.m973e(e.getMessage(), e);
            }
            AbstractC9991f a = m38500a();
            if (a != null) {
                a.mo38508a(new File(C10723w.m36016g().getAbsolutePath()));
                this.f33615c.m38526a(a);
            } else {
                this.f33615c.m38526a((AbstractC9991f) null);
            }
        }
    }

    @Override // jaygoo.library.m3u8downloader.AbstractC18712j
    /* renamed from: b */
    public void mo14744b(C18692a aVar) {
        super.mo14744b(aVar);
        synchronized (C9987b.class) {
            try {
                this.f33613a.setState(DownloadState.WAITING);
                this.f33615c.m38527a(this.f33613a);
            } catch (DbException e) {
                LogUtil.m973e(e.getMessage(), e);
            }
            AbstractC9991f a = m38500a();
            if (a != null) {
                a.mo38511a();
                a.mo38509a(this.f33613a);
            }
        }
    }

    @Override // jaygoo.library.m3u8downloader.AbstractC18712j
    /* renamed from: c */
    public void mo14743c(C18692a aVar) {
        super.mo14743c(aVar);
        synchronized (C9987b.class) {
            try {
                this.f33613a.setState(DownloadState.STOPPED);
                this.f33615c.m38527a(this.f33613a);
            } catch (DbException e) {
                LogUtil.m973e(e.getMessage(), e);
            }
            AbstractC9991f a = m38500a();
            if (a != null) {
                a.mo38504c();
            }
        }
    }

    @Override // jaygoo.library.m3u8downloader.AbstractC18712j
    /* renamed from: d */
    public void mo14742d(C18692a aVar) {
        super.mo14742d(aVar);
    }

    @Override // jaygoo.library.m3u8downloader.AbstractC18712j
    /* renamed from: e */
    public void mo14741e(C18692a aVar) {
        super.mo14741e(aVar);
    }

    /* renamed from: a */
    public void m38499a(int i) {
        int a = C10700h.m36195a().m36194a(this.f33613a != null ? C10700h.m36195a().m36189a(this.f33613a.getUrl()) : 1);
        switch (i) {
            case 0:
            case 2:
            case 4:
            case 6:
            case 8:
                long currentTimeMillis = System.currentTimeMillis();
                C9988c cVar = this.f33613a;
                cVar.setResultUrl(C8915i.m41417a(a) + this.f33613a.getUrl() + "?time=" + currentTimeMillis);
                return;
            case 1:
            case 3:
            case 5:
            case 7:
            case 9:
                C12050n.m31511d(a);
                C9988c cVar2 = this.f33613a;
                cVar2.setResultUrl(C8915i.m41417a(a) + this.f33613a.getUrl());
                return;
            default:
                return;
        }
    }

    @Override // jaygoo.library.m3u8downloader.AbstractC18712j
    /* renamed from: a */
    public void mo14745a(C18692a aVar, Throwable th) {
        super.mo14745a(aVar, th);
        synchronized (C9987b.class) {
            try {
                if (this.f33613a.getRetryStatus() < 10) {
                    this.f33613a.setState(DownloadState.LOADING);
                    m38499a(this.f33613a.getRetryStatus());
                    this.f33613a.setRetryStatus(this.f33613a.getRetryStatus() + 1);
                    this.f33615c.m38527a(this.f33613a);
                    LogUtil.m974e("retryStatus===" + this.f33613a.getRetryStatus());
                    try {
                        C9989d.m38529a().m38520a(this.f33613a.getUrl(), this.f33613a.getEncryKey(), (int) this.f33613a.getDownloadId(), this.f33613a.getDownId(), this.f33613a.isChecked(), this.f33613a.getCover(), this.f33613a.getFileLength(), this.f33613a.getLabel(), this.f33613a.getFileSavePath(), this.f33613a.getCoverFileSavePath(), this.f33613a.isAutoResume(), this.f33613a.isAutoRename(), this.f33613a.getVipFlag(), this.f33613a.getPayFlag(), this.f33613a.getMins(), m38500a(), this.f33613a.isSquareVideo());
                    } catch (DbException e) {
                        e.printStackTrace();
                    }
                } else {
                    this.f33613a.setRetryStatus(10);
                    this.f33615c.m38527a(this.f33613a);
                    this.f33613a.setState(DownloadState.ERROR);
                    this.f33615c.m38527a(this.f33613a);
                    AbstractC9991f a = m38500a();
                    if (a != null) {
                        a.mo38507a(th, true);
                        this.f33615c.m38526a(a);
                    } else {
                        this.f33615c.m38526a((AbstractC9991f) null);
                    }
                }
            } catch (DbException e2) {
                LogUtil.m973e(e2.getMessage(), e2);
            }
        }
    }
}
