package tencent.p111cs;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p175es.SpscLinkedArrayQueue;
import tencent.p578rr.AbstractC5236i;
import tencent.p578rr.Observable;
import tencent.p578rr.ObservableSource;
import tencent.p640tr.Disposable;
import tencent.p702vr.AbstractC5961d;
import tencent.p733wr.DisposableHelper;
import tencent.p733wr.EmptyDisposable;

/* renamed from: tencent.cs.r */
/* loaded from: classes.dex */
public final class ObservableZip<T, R> extends Observable<R> {

    /* renamed from: a */
    public final ObservableSource<? extends T>[] f7110a;

    /* renamed from: b */
    public final AbstractC5961d<? super Object[], ? extends R> f7111b;

    /* renamed from: c */
    public final int f7112c;

    /* renamed from: d */
    public final boolean f7113d;

    /* compiled from: ObservableZip.java */
    /* renamed from: tencent.cs.r$a */
    /* loaded from: classes.dex */
    public static final class C1455a<T, R> extends AtomicInteger implements Disposable {
        private static final long serialVersionUID = 2983708048395377667L;
        public volatile boolean cancelled;
        public final boolean delayError;
        public final AbstractC5236i<? super R> downstream;
        public final C1456b<T, R>[] observers;
        public final T[] row;
        public final AbstractC5961d<? super Object[], ? extends R> zipper;

        public C1455a(AbstractC5236i<? super R> iVar, AbstractC5961d<? super Object[], ? extends R> dVar, int i, boolean z) {
            this.downstream = iVar;
            this.zipper = dVar;
            this.observers = new C1456b[i];
            this.row = (T[]) new Object[i];
            this.delayError = z;
        }

        /* renamed from: a */
        public void m9313a() {
            for (C1456b<T, R> bVar : this.observers) {
                bVar.f7115b.clear();
            }
            for (C1456b<T, R> bVar2 : this.observers) {
                DisposableHelper.m1736a(bVar2.f7118e);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0067 A[SYNTHETIC] */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m9312b() {
            /*
                r16 = this;
                r1 = r16
                int r0 = r16.getAndIncrement()
                if (r0 == 0) goto L9
                return
            L9:
                tencent.cs.r$b<T, R>[] r0 = r1.observers
                tencent.rr.i<? super R> r2 = r1.downstream
                T[] r3 = r1.row
                boolean r4 = r1.delayError
                r5 = 1
                r6 = r5
            L13:
                int r7 = r0.length
                r9 = 0
                r10 = 0
                r11 = 0
            L17:
                if (r9 >= r7) goto L88
                r12 = r0[r9]
                r13 = r3[r11]
                if (r13 != 0) goto L70
                boolean r13 = r12.f7116c
                tencent.es.b<T> r14 = r12.f7115b
                java.lang.Object r14 = r14.mo487g()
                if (r14 != 0) goto L2b
                r15 = r5
                goto L2c
            L2b:
                r15 = 0
            L2c:
                boolean r8 = r1.cancelled
                if (r8 == 0) goto L35
                r16.m9313a()
            L33:
                r8 = r5
                goto L65
            L35:
                if (r13 == 0) goto L64
                if (r4 == 0) goto L4c
                if (r15 == 0) goto L64
                java.lang.Throwable r8 = r12.f7117d
                r1.cancelled = r5
                r16.m9313a()
                if (r8 == 0) goto L48
                r2.mo25a(r8)
                goto L33
            L48:
                r2.mo24b()
                goto L33
            L4c:
                java.lang.Throwable r8 = r12.f7117d
                if (r8 == 0) goto L59
                r1.cancelled = r5
                r16.m9313a()
                r2.mo25a(r8)
                goto L33
            L59:
                if (r15 == 0) goto L64
                r1.cancelled = r5
                r16.m9313a()
                r2.mo24b()
                goto L33
            L64:
                r8 = 0
            L65:
                if (r8 == 0) goto L68
                return
            L68:
                if (r15 != 0) goto L6d
                r3[r11] = r14
                goto L83
            L6d:
                int r10 = r10 + 1
                goto L83
            L70:
                boolean r8 = r12.f7116c
                if (r8 == 0) goto L83
                if (r4 != 0) goto L83
                java.lang.Throwable r8 = r12.f7117d
                if (r8 == 0) goto L83
                r1.cancelled = r5
                r16.m9313a()
                r2.mo25a(r8)
                return
            L83:
                int r11 = r11 + 1
                int r9 = r9 + 1
                goto L17
            L88:
                if (r10 == 0) goto L92
                int r6 = -r6
                int r6 = r1.addAndGet(r6)
                if (r6 != 0) goto L13
                return
            L92:
                tencent.vr.d<? super java.lang.Object[], ? extends R> r7 = r1.zipper     // Catch: java.lang.Throwable -> Laa
                java.lang.Object r8 = r3.clone()     // Catch: java.lang.Throwable -> Laa
                java.lang.Object r7 = r7.apply(r8)     // Catch: java.lang.Throwable -> Laa
                java.lang.String r8 = "The zipper returned a null value"
                java.util.Objects.requireNonNull(r7, r8)     // Catch: java.lang.Throwable -> Laa
                r2.mo22d(r7)
                r7 = 0
                java.util.Arrays.fill(r3, r7)
                goto L13
            Laa:
                r0 = move-exception
                tencent.p485or.C4209e.m5271h(r0)
                r16.m9313a()
                r2.mo25a(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p111cs.ObservableZip.C1455a.m9312b():void");
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            if (!this.cancelled) {
                this.cancelled = true;
                for (C1456b<T, R> bVar : this.observers) {
                    DisposableHelper.m1736a(bVar.f7118e);
                }
                if (getAndIncrement() == 0) {
                    for (C1456b<T, R> bVar2 : this.observers) {
                        bVar2.f7115b.clear();
                    }
                }
            }
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return this.cancelled;
        }
    }

    /* compiled from: ObservableZip.java */
    /* renamed from: tencent.cs.r$b */
    /* loaded from: classes.dex */
    public static final class C1456b<T, R> implements AbstractC5236i<T> {

        /* renamed from: a */
        public final C1455a<T, R> f7114a;

        /* renamed from: b */
        public final SpscLinkedArrayQueue<T> f7115b;

        /* renamed from: c */
        public volatile boolean f7116c;

        /* renamed from: d */
        public Throwable f7117d;

        /* renamed from: e */
        public final AtomicReference<Disposable> f7118e = new AtomicReference<>();

        public C1456b(C1455a<T, R> aVar, int i) {
            this.f7114a = aVar;
            this.f7115b = new SpscLinkedArrayQueue<>(i);
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: a */
        public void mo25a(Throwable th) {
            this.f7117d = th;
            this.f7116c = true;
            this.f7114a.m9312b();
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: b */
        public void mo24b() {
            this.f7116c = true;
            this.f7114a.m9312b();
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: c */
        public void mo23c(Disposable bVar) {
            DisposableHelper.m1733h(this.f7118e, bVar);
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: d */
        public void mo22d(T t) {
            this.f7115b.mo32h(t);
            this.f7114a.m9312b();
        }
    }

    public ObservableZip(ObservableSource<? extends T>[] hVarArr, Iterable<? extends ObservableSource<? extends T>> iterable, AbstractC5961d<? super Object[], ? extends R> dVar, int i, boolean z) {
        this.f7110a = hVarArr;
        this.f7111b = dVar;
        this.f7112c = i;
        this.f7113d = z;
    }

    @Override // tencent.p578rr.Observable
    /* renamed from: k */
    public void mo3720k(AbstractC5236i<? super R> iVar) {
        ObservableSource<? extends T>[] hVarArr = this.f7110a;
        Objects.requireNonNull(hVarArr);
        int length = hVarArr.length;
        if (length == 0) {
            iVar.mo23c(EmptyDisposable.INSTANCE);
            iVar.mo24b();
            return;
        }
        C1455a aVar = new C1455a(iVar, this.f7111b, length, this.f7113d);
        int i = this.f7112c;
        C1456b<T, R>[] bVarArr = aVar.observers;
        int length2 = bVarArr.length;
        for (int i2 = 0; i2 < length2; i2++) {
            bVarArr[i2] = new C1456b<>(aVar, i);
        }
        aVar.lazySet(0);
        aVar.downstream.mo23c(aVar);
        for (int i3 = 0; i3 < length2 && !aVar.cancelled; i3++) {
            hVarArr[i3].mo3717f(bVarArr[i3]);
        }
    }
}
