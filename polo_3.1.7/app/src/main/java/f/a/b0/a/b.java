package f.a.b0.a;

import f.a.z.a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* compiled from: ListCompositeDisposable.java */
/* loaded from: classes2.dex */
public final class b implements f.a.y.b, a {

    /* renamed from: b  reason: collision with root package name */
    public List<f.a.y.b> f14261b;

    /* renamed from: c  reason: collision with root package name */
    public volatile boolean f14262c;

    @Override // f.a.b0.a.a
    public boolean a(f.a.y.b bVar) {
        if (!c(bVar)) {
            return false;
        }
        bVar.dispose();
        return true;
    }

    @Override // f.a.b0.a.a
    public boolean b(f.a.y.b bVar) {
        f.a.b0.b.b.a(bVar, "d is null");
        if (!this.f14262c) {
            synchronized (this) {
                if (!this.f14262c) {
                    List list = this.f14261b;
                    if (list == null) {
                        list = new LinkedList();
                        this.f14261b = list;
                    }
                    list.add(bVar);
                    return true;
                }
            }
        }
        bVar.dispose();
        return false;
    }

    @Override // f.a.b0.a.a
    public boolean c(f.a.y.b bVar) {
        f.a.b0.b.b.a(bVar, "Disposable item is null");
        if (this.f14262c) {
            return false;
        }
        synchronized (this) {
            if (this.f14262c) {
                return false;
            }
            List<f.a.y.b> list = this.f14261b;
            if (list != null && list.remove(bVar)) {
                return true;
            }
            return false;
        }
    }

    @Override // f.a.y.b
    public void dispose() {
        if (!this.f14262c) {
            synchronized (this) {
                if (!this.f14262c) {
                    this.f14262c = true;
                    List<f.a.y.b> list = this.f14261b;
                    this.f14261b = null;
                    a(list);
                }
            }
        }
    }

    @Override // f.a.y.b
    public boolean isDisposed() {
        return this.f14262c;
    }

    public void a(List<f.a.y.b> list) {
        if (list != null) {
            ArrayList arrayList = null;
            for (f.a.y.b bVar : list) {
                try {
                    bVar.dispose();
                } catch (Throwable th) {
                    a.b(th);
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
                throw ExceptionHelper.b((Throwable) arrayList.get(0));
            }
            throw new CompositeException(arrayList);
        }
    }
}
