package io.reactivex.subjects;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class SerializedSubject<T> extends Subject<T> implements AppendOnlyLinkedArrayList.NonThrowingPredicate<Object> {

    /* renamed from: a */
    public final Subject<T> f40100a;

    /* renamed from: b */
    public boolean f40101b;

    /* renamed from: c */
    public AppendOnlyLinkedArrayList<Object> f40102c;

    /* renamed from: d */
    public volatile boolean f40103d;

    public SerializedSubject(Subject<T> subject) {
        this.f40100a = subject;
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo119a(Disposable disposable) {
        boolean z = true;
        if (!this.f40103d) {
            synchronized (this) {
                if (!this.f40103d) {
                    if (this.f40101b) {
                        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.f40102c;
                        if (appendOnlyLinkedArrayList == null) {
                            appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>(4);
                            this.f40102c = appendOnlyLinkedArrayList;
                        }
                        appendOnlyLinkedArrayList.m4699a((AppendOnlyLinkedArrayList<Object>) NotificationLite.m4663a(disposable));
                        return;
                    }
                    this.f40101b = true;
                    z = false;
                }
            }
        }
        if (z) {
            disposable.mo124a();
            return;
        }
        this.f40100a.mo119a(disposable);
        m4478l();
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f40100a.mo4970a((Observer) observer);
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public void mo115c() {
        if (!this.f40103d) {
            synchronized (this) {
                if (!this.f40103d) {
                    this.f40103d = true;
                    if (this.f40101b) {
                        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.f40102c;
                        if (appendOnlyLinkedArrayList == null) {
                            appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>(4);
                            this.f40102c = appendOnlyLinkedArrayList;
                        }
                        appendOnlyLinkedArrayList.m4699a((AppendOnlyLinkedArrayList<Object>) NotificationLite.m4654c());
                        return;
                    }
                    this.f40101b = true;
                    this.f40100a.mo115c();
                }
            }
        }
    }

    /* renamed from: l */
    public void m4478l() {
        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList;
        while (true) {
            synchronized (this) {
                appendOnlyLinkedArrayList = this.f40102c;
                if (appendOnlyLinkedArrayList == null) {
                    this.f40101b = false;
                    return;
                }
                this.f40102c = null;
            }
            appendOnlyLinkedArrayList.m4700a((AppendOnlyLinkedArrayList.NonThrowingPredicate<? super Object>) this);
        }
    }

    @Override // io.reactivex.internal.util.AppendOnlyLinkedArrayList.NonThrowingPredicate, io.reactivex.functions.Predicate
    public boolean test(Object obj) {
        return NotificationLite.m4656b(obj, this.f40100a);
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo118a(T t) {
        if (!this.f40103d) {
            synchronized (this) {
                if (!this.f40103d) {
                    if (this.f40101b) {
                        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.f40102c;
                        if (appendOnlyLinkedArrayList == null) {
                            appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>(4);
                            this.f40102c = appendOnlyLinkedArrayList;
                        }
                        NotificationLite.m4651e(t);
                        appendOnlyLinkedArrayList.m4699a((AppendOnlyLinkedArrayList<Object>) t);
                        return;
                    }
                    this.f40101b = true;
                    this.f40100a.mo118a((Subject<T>) t);
                    m4478l();
                }
            }
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(Throwable th) {
        boolean z;
        if (this.f40103d) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        synchronized (this) {
            if (this.f40103d) {
                z = true;
            } else {
                this.f40103d = true;
                if (this.f40101b) {
                    AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.f40102c;
                    if (appendOnlyLinkedArrayList == null) {
                        appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>(4);
                        this.f40102c = appendOnlyLinkedArrayList;
                    }
                    appendOnlyLinkedArrayList.m4697b(NotificationLite.m4659a(th));
                    return;
                }
                z = false;
                this.f40101b = true;
            }
            if (z) {
                RxJavaPlugins.m4582b(th);
            } else {
                this.f40100a.mo117a(th);
            }
        }
    }
}
