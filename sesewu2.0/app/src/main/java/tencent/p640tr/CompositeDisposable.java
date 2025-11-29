package tencent.p640tr;

import java.util.ArrayList;
import tencent.p207fs.ScheduledRunnable;
import tencent.p300is.ExceptionHelper;
import tencent.p300is.OpenHashSet;
import tencent.p485or.C4209e;
import tencent.p671ur.CompositeException;
import tencent.p733wr.DisposableContainer;

/* renamed from: tencent.tr.a */
/* loaded from: classes.dex */
public final class CompositeDisposable implements Disposable, DisposableContainer {

    /* renamed from: a */
    public OpenHashSet<Disposable> f20885a;

    /* renamed from: b */
    public volatile boolean f20886b;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0049 A[Catch: all -> 0x004d, DONT_GENERATE, TryCatch #0 {, blocks: (B:6:0x000c, B:8:0x0010, B:10:0x0012, B:12:0x0016, B:15:0x002a, B:17:0x0030, B:19:0x0035, B:22:0x003c, B:24:0x0042, B:27:0x0049, B:29:0x004b), top: B:34:0x000c }] */
    @Override // tencent.p733wr.DisposableContainer
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo1731a(tencent.p640tr.Disposable r8) {
        /*
            r7 = this;
            java.lang.String r0 = "disposables is null"
            java.util.Objects.requireNonNull(r8, r0)
            boolean r0 = r7.f20886b
            r1 = 0
            if (r0 == 0) goto Lb
            return r1
        Lb:
            monitor-enter(r7)
            boolean r0 = r7.f20886b     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto L12
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4d
            return r1
        L12:
            tencent.is.e<tencent.tr.b> r0 = r7.f20885a     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto L4b
            T[] r2 = r0.f11001d     // Catch: java.lang.Throwable -> L4d
            int r3 = r0.f10998a     // Catch: java.lang.Throwable -> L4d
            int r4 = r8.hashCode()     // Catch: java.lang.Throwable -> L4d
            int r4 = tencent.p300is.OpenHashSet.m8067b(r4)     // Catch: java.lang.Throwable -> L4d
            r4 = r4 & r3
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L4d
            r6 = 1
            if (r5 != 0) goto L2a
        L28:
            r8 = r1
            goto L46
        L2a:
            boolean r5 = r5.equals(r8)     // Catch: java.lang.Throwable -> L4d
            if (r5 == 0) goto L35
            r0.m8066c(r4, r2, r3)     // Catch: java.lang.Throwable -> L4d
        L33:
            r8 = r6
            goto L46
        L35:
            int r4 = r4 + r6
            r4 = r4 & r3
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L4d
            if (r5 != 0) goto L3c
            goto L28
        L3c:
            boolean r5 = r5.equals(r8)     // Catch: java.lang.Throwable -> L4d
            if (r5 == 0) goto L35
            r0.m8066c(r4, r2, r3)     // Catch: java.lang.Throwable -> L4d
            goto L33
        L46:
            if (r8 != 0) goto L49
            goto L4b
        L49:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4d
            return r6
        L4b:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4d
            return r1
        L4d:
            r8 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4d
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p640tr.CompositeDisposable.mo1731a(tencent.tr.b):boolean");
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
        if (!this.f20886b) {
            synchronized (this) {
                if (!this.f20886b) {
                    OpenHashSet<Disposable> eVar = this.f20885a;
                    if (eVar == null) {
                        eVar = new OpenHashSet<>(16, 0.75f);
                        this.f20885a = eVar;
                    }
                    eVar.m8068a(bVar);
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
        Disposable[] bVarArr;
        if (!this.f20886b) {
            synchronized (this) {
                if (!this.f20886b) {
                    this.f20886b = true;
                    OpenHashSet<Disposable> eVar = this.f20885a;
                    ArrayList arrayList = null;
                    this.f20885a = null;
                    if (eVar != null) {
                        for (Disposable bVar : eVar.f11001d) {
                            if (bVar instanceof Disposable) {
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
        return this.f20886b;
    }
}
