package com.one.cucumber.p292ui.mine;

import java.io.File;
import java.lang.ref.WeakReference;
import org.xutils.common.Callback;
import org.xutils.common.util.LogUtil;
import org.xutils.p603ex.DbException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.one.cucumber.ui.mine.g */
/* loaded from: classes4.dex */
public class C9992g implements Callback.Cancelable, Callback.CommonCallback<File>, Callback.ProgressCallback<File> {

    /* renamed from: a */
    private C9988c f33608a;

    /* renamed from: b */
    private WeakReference<AbstractC9991f> f33609b;

    /* renamed from: c */
    private C9989d f33610c;

    /* renamed from: d */
    private boolean f33611d = false;

    /* renamed from: e */
    private Callback.Cancelable f33612e;

    @Override // org.xutils.common.Callback.ProgressCallback
    public void onLoading(long j, long j2, boolean z) {
    }

    public C9992g(AbstractC9991f fVar) {
        switchViewHolder(fVar);
    }

    public boolean switchViewHolder(AbstractC9991f fVar) {
        if (fVar == null) {
            return false;
        }
        synchronized (C9992g.class) {
            if (this.f33608a != null && m38501b()) {
                return false;
            }
            this.f33608a = fVar.m38503d();
            this.f33609b = new WeakReference<>(fVar);
            return true;
        }
    }

    public void setDownloadManager(C9989d dVar) {
        this.f33610c = dVar;
    }

    public void setCancelable(Callback.Cancelable cancelable) {
        this.f33612e = cancelable;
    }

    /* renamed from: a */
    private AbstractC9991f m38502a() {
        AbstractC9991f fVar;
        WeakReference<AbstractC9991f> weakReference = this.f33609b;
        if (!(weakReference == null || (fVar = weakReference.get()) == null)) {
            C9988c d = fVar.m38503d();
            C9988c cVar = this.f33608a;
            if (cVar != null && cVar.equals(d)) {
                return fVar;
            }
        }
        return null;
    }

    @Override // org.xutils.common.Callback.ProgressCallback
    public void onWaiting() {
        try {
            this.f33608a.setImgState(DownloadState.WAITING);
            this.f33610c.m38527a(this.f33608a);
        } catch (DbException e) {
            LogUtil.m973e(e.getMessage(), e);
        }
        AbstractC9991f a = m38502a();
        if (a != null) {
            a.mo38511a();
        }
    }

    @Override // org.xutils.common.Callback.ProgressCallback
    public void onStarted() {
        try {
            this.f33608a.setImgState(DownloadState.STARTED);
            this.f33610c.m38527a(this.f33608a);
        } catch (DbException e) {
            LogUtil.m973e(e.getMessage(), e);
        }
        AbstractC9991f a = m38502a();
        if (a != null) {
            a.mo38505b();
        }
    }

    public void onSuccess(File file) {
        synchronized (C9992g.class) {
            try {
                this.f33608a.setImgState(DownloadState.FINISHED);
                this.f33610c.m38527a(this.f33608a);
            } catch (DbException e) {
                LogUtil.m973e(e.getMessage(), e);
            }
            AbstractC9991f a = m38502a();
            if (a != null) {
                a.mo38508a(file);
            }
        }
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onError(Throwable th, boolean z) {
        LogUtil.m974e("img error===" + th.toString());
        synchronized (C9992g.class) {
            try {
                this.f33608a.setImgState(DownloadState.ERROR);
                this.f33610c.m38527a(this.f33608a);
            } catch (DbException e) {
                LogUtil.m973e(e.getMessage(), e);
            }
            AbstractC9991f a = m38502a();
            if (a != null) {
                a.mo38507a(th, z);
            }
        }
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onCancelled(Callback.CancelledException cancelledException) {
        synchronized (C9992g.class) {
            try {
                this.f33608a.setImgState(DownloadState.STOPPED);
                this.f33610c.m38527a(this.f33608a);
                AbstractC9991f a = m38502a();
                if (a != null) {
                    a.mo38506a(cancelledException);
                }
            } catch (DbException e) {
                LogUtil.m973e(e.getMessage(), e);
            }
        }
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onFinished() {
        this.f33611d = false;
    }

    /* renamed from: b */
    private boolean m38501b() {
        return isCancelled() || this.f33608a.getState().value() > DownloadState.STARTED.value();
    }

    @Override // org.xutils.common.Callback.Cancelable
    public void cancel() {
        this.f33611d = true;
        Callback.Cancelable cancelable = this.f33612e;
        if (cancelable != null) {
            cancelable.cancel();
        }
    }

    @Override // org.xutils.common.Callback.Cancelable
    public boolean isCancelled() {
        return this.f33611d;
    }
}
