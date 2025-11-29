package com.hex.wanshiwu.download.httpdownload;

import android.annotation.SuppressLint;
import com.hex.wanshiwu.download.httpdownload.downloadlistener.DownloadProgressListener;
import com.hex.wanshiwu.download.listener.HttpProgressOnNextListener;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class ProgressDownSubscriber<T> implements Observer<T>, DownloadProgressListener {

    /* renamed from: a */
    public WeakReference<HttpProgressOnNextListener<T>> f28598a;

    /* renamed from: b */
    public DownInfo f28599b;

    /* renamed from: c */
    public Disposable f28600c;

    public ProgressDownSubscriber(DownInfo downInfo, HttpProgressOnNextListener<T> httpProgressOnNextListener) {
        this.f28598a = new WeakReference<>(httpProgressOnNextListener);
        this.f28599b = downInfo;
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public void mo115c() {
        this.f28600c.mo124a();
        if (this.f28598a.get() != null) {
            this.f28598a.get().mo14888a();
        }
        this.f28599b.m14939a(DownState.FINISH);
    }

    /* renamed from: a */
    public void m14914a() {
        Disposable disposable = this.f28600c;
        if (disposable != null) {
            disposable.mo124a();
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo119a(Disposable disposable) {
        this.f28600c = disposable;
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo118a(T t) {
        if (this.f28598a.get() != null) {
            this.f28598a.get().mo14885a((HttpProgressOnNextListener<T>) t);
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(Throwable th) {
        this.f28600c.mo124a();
        HttpDownManager.m14920a().m14919a(this.f28599b);
        if (this.f28598a.get() != null) {
            this.f28598a.get().mo14884a(th);
        }
        this.f28599b.m14939a(DownState.ERROR);
    }

    @Override // com.hex.wanshiwu.download.httpdownload.downloadlistener.DownloadProgressListener
    @SuppressLint({"CheckResult"})
    /* renamed from: a */
    public void mo14910a(long j, long j2, boolean z) {
        if (this.f28599b.m14934c() > j2) {
            j += this.f28599b.m14934c() - j2;
        } else {
            this.f28599b.m14941a(j2);
        }
        this.f28599b.m14936b(j);
        if (this.f28598a.get() != null) {
            Observable.m5682c(Long.valueOf(j)).m5703a(AndroidSchedulers.m5648a()).m5701a(new Consumer<Long>() { // from class: com.hex.wanshiwu.download.httpdownload.ProgressDownSubscriber.1
                /* renamed from: a */
                public void accept(Long l) {
                    if (ProgressDownSubscriber.this.f28599b.m14924h() != DownState.PAUSE && ProgressDownSubscriber.this.f28599b.m14924h() != DownState.STOP) {
                        ProgressDownSubscriber.this.f28599b.m14939a(DownState.DOWN);
                        ((HttpProgressOnNextListener) ProgressDownSubscriber.this.f28598a.get()).mo14887a(l.longValue(), ProgressDownSubscriber.this.f28599b.m14934c());
                    }
                }
            });
        }
    }
}
