package tencent.p733wr;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import tencent.p207fs.ScheduledRunnable;
import tencent.p300is.ExceptionHelper;
import tencent.p485or.C4209e;
import tencent.p640tr.Disposable;
import tencent.p671ur.CompositeException;

/* renamed from: tencent.wr.d */
/* loaded from: classes.dex */
public final class ListCompositeDisposable implements Disposable, DisposableContainer {

    /* renamed from: a */
    public List<Disposable> f23941a;

    /* renamed from: b */
    public volatile boolean f23942b;

    @Override // tencent.p733wr.DisposableContainer
    /* renamed from: a */
    public boolean mo1731a(Disposable bVar) {
        Objects.requireNonNull(bVar, "Disposable item is null");
        if (this.f23942b) {
            return false;
        }
        synchronized (this) {
            if (this.f23942b) {
                return false;
            }
            List<Disposable> list = this.f23941a;
            if (list != null && list.remove(bVar)) {
                return true;
            }
            return false;
        }
    }

    @Override // tencent.p733wr.DisposableContainer
    /* renamed from: b */
    public boolean mo1730b(Disposable bVar) {
        if (!mo1731a(bVar)) {
            return false;
        }
        ((ScheduledRunnable) bVar).mo21f();
        return true;
    }

    @Override // tencent.p733wr.DisposableContainer
    /* renamed from: c */
    public boolean mo1729c(Disposable bVar) {
        if (!this.f23942b) {
            synchronized (this) {
                if (!this.f23942b) {
                    List list = this.f23941a;
                    if (list == null) {
                        list = new LinkedList();
                        this.f23941a = list;
                    }
                    list.add(bVar);
                    return true;
                }
            }
        }
        bVar.mo21f();
        return false;
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: f */
    public void mo21f() {
        if (!this.f23942b) {
            synchronized (this) {
                if (!this.f23942b) {
                    this.f23942b = true;
                    List<Disposable> list = this.f23941a;
                    ArrayList arrayList = null;
                    this.f23941a = null;
                    if (list != null) {
                        for (Disposable bVar : list) {
                            try {
                                bVar.mo21f();
                            } catch (Throwable th) {
                                C4209e.m5271h(th);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(th);
                            }
                        }
                        if (arrayList == null) {
                            return;
                        }
                        if (arrayList.size() == 1) {
                            throw ExceptionHelper.m8069a((Throwable) arrayList.get(0));
                        }
                        throw new CompositeException(arrayList);
                    }
                }
            }
        }
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: i */
    public boolean mo20i() {
        return this.f23942b;
    }
}
