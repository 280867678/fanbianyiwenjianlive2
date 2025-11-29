package com.one.cucumber.p292ui.mine;

import com.one.cucumber.constants.C8915i;
import com.one.cucumber.utils.C10700h;
import com.success.wtsecret.wtsecret.C12050n;
import java.io.File;
import java.lang.ref.WeakReference;
import org.xutils.common.Callback;
import org.xutils.common.util.LogUtil;
import org.xutils.p603ex.DbException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.one.cucumber.ui.mine.b */
/* loaded from: classes4.dex */
public class C9987b implements Callback.Cancelable, Callback.CommonCallback<File>, Callback.ProgressCallback<File> {

    /* renamed from: a */
    private C9988c f33591a;

    /* renamed from: b */
    private WeakReference<AbstractC9991f> f33592b;

    /* renamed from: c */
    private C9989d f33593c;

    /* renamed from: d */
    private boolean f33594d = false;

    /* renamed from: e */
    private Callback.Cancelable f33595e;

    public C9987b(AbstractC9991f fVar) {
        switchViewHolder(fVar);
    }

    public boolean switchViewHolder(AbstractC9991f fVar) {
        if (fVar == null) {
            return false;
        }
        synchronized (C9987b.class) {
            if (this.f33591a != null && m38530b()) {
                return false;
            }
            this.f33591a = fVar.m38503d();
            this.f33592b = new WeakReference<>(fVar);
            return true;
        }
    }

    public void setDownloadManager(C9989d dVar) {
        this.f33593c = dVar;
    }

    public void setCancelable(Callback.Cancelable cancelable) {
        this.f33595e = cancelable;
    }

    /* renamed from: a */
    private AbstractC9991f m38531a() {
        AbstractC9991f fVar;
        WeakReference<AbstractC9991f> weakReference = this.f33592b;
        if (!(weakReference == null || (fVar = weakReference.get()) == null)) {
            C9988c d = fVar.m38503d();
            C9988c cVar = this.f33591a;
            if (cVar != null && cVar.equals(d)) {
                return fVar;
            }
        }
        return null;
    }

    @Override // org.xutils.common.Callback.ProgressCallback
    public void onWaiting() {
        try {
            this.f33591a.setState(DownloadState.PREPARE);
            this.f33593c.m38527a(this.f33591a);
        } catch (DbException e) {
            LogUtil.m973e(e.getMessage(), e);
        }
        AbstractC9991f a = m38531a();
        if (a != null) {
            a.mo38511a();
        }
    }

    @Override // org.xutils.common.Callback.ProgressCallback
    public void onStarted() {
        try {
            this.f33591a.setState(DownloadState.WAITING);
            this.f33593c.m38527a(this.f33591a);
        } catch (DbException e) {
            LogUtil.m973e(e.getMessage(), e);
        }
        AbstractC9991f a = m38531a();
        if (a != null) {
            a.mo38505b();
        }
    }

    @Override // org.xutils.common.Callback.ProgressCallback
    public void onLoading(long j, long j2, boolean z) {
        if (z) {
            try {
                this.f33591a.setRetryStatus(0);
                this.f33591a.setState(DownloadState.STARTED);
                this.f33591a.setFileLength(j);
                this.f33591a.setProgress((int) ((100 * j2) / j));
                this.f33593c.m38527a(this.f33591a);
            } catch (DbException e) {
                LogUtil.m973e(e.getMessage(), e);
            }
            AbstractC9991f a = m38531a();
            if (a != null) {
                a.mo38510a(j, j2);
            }
        }
    }

    public void onSuccess(File file) {
        synchronized (C9987b.class) {
            try {
                this.f33591a.setState(DownloadState.FINISHED);
                this.f33593c.m38527a(this.f33591a);
                this.f33593c.m38513c(this.f33591a);
            } catch (DbException e) {
                LogUtil.m973e(e.getMessage(), e);
            }
            AbstractC9991f a = m38531a();
            if (a != null) {
                a.mo38508a(file);
            }
        }
    }

    public void retry(int i) {
        int a = C10700h.m36195a().m36194a(this.f33591a != null ? C10700h.m36195a().m36189a(this.f33591a.getUrl()) : 1);
        switch (i) {
            case 0:
            case 2:
            case 4:
            case 6:
            case 8:
                long currentTimeMillis = System.currentTimeMillis();
                C9988c cVar = this.f33591a;
                cVar.setResultUrl(C8915i.m41417a(a) + this.f33591a.getUrl() + "?time=" + currentTimeMillis);
                return;
            case 1:
            case 3:
            case 5:
            case 7:
            case 9:
                C12050n.m31511d(a);
                C9988c cVar2 = this.f33591a;
                cVar2.setResultUrl(C8915i.m41417a(a) + this.f33591a.getUrl());
                return;
            default:
                return;
        }
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onError(Throwable th, boolean z) {
        synchronized (C9987b.class) {
            try {
                if (this.f33591a.getRetryStatus() < 10) {
                    this.f33591a.setState(DownloadState.LOADING);
                    retry(this.f33591a.getRetryStatus());
                    this.f33591a.setRetryStatus(this.f33591a.getRetryStatus() + 1);
                    this.f33593c.m38527a(this.f33591a);
                    LogUtil.m974e("retryStatus===" + this.f33591a.getRetryStatus());
                    try {
                        this.f33593c.m38521a(this.f33591a.getUrl(), (int) this.f33591a.getDownloadId(), this.f33591a.getCover(), this.f33591a.getLabel(), this.f33591a.getFileSavePath(), this.f33591a.getCoverFileSavePath(), this.f33591a.isAutoResume(), this.f33591a.isAutoRename(), m38531a());
                    } catch (DbException e) {
                        e.printStackTrace();
                    }
                } else {
                    this.f33591a.setRetryStatus(10);
                    this.f33593c.m38527a(this.f33591a);
                    this.f33591a.setState(DownloadState.ERROR);
                    this.f33593c.m38527a(this.f33591a);
                    AbstractC9991f a = m38531a();
                    if (a != null) {
                        a.mo38507a(th, true);
                        this.f33593c.m38526a(a);
                    } else {
                        this.f33593c.m38526a((AbstractC9991f) null);
                    }
                }
            } catch (DbException e2) {
                LogUtil.m973e(e2.getMessage(), e2);
            }
        }
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onCancelled(Callback.CancelledException cancelledException) {
        synchronized (C9987b.class) {
            try {
                this.f33591a.setState(DownloadState.STOPPED);
                this.f33593c.m38527a(this.f33591a);
            } catch (DbException e) {
                LogUtil.m973e(e.getMessage(), e);
            }
            AbstractC9991f a = m38531a();
            if (a != null) {
                a.mo38506a(cancelledException);
            }
        }
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onFinished() {
        this.f33594d = false;
    }

    /* renamed from: b */
    private boolean m38530b() {
        return isCancelled() || this.f33591a.getState().value() > DownloadState.STARTED.value();
    }

    @Override // org.xutils.common.Callback.Cancelable
    public void cancel() {
        this.f33594d = true;
        Callback.Cancelable cancelable = this.f33595e;
        if (cancelable != null) {
            cancelable.cancel();
        }
    }

    @Override // org.xutils.common.Callback.Cancelable
    public boolean isCancelled() {
        return this.f33594d;
    }
}
