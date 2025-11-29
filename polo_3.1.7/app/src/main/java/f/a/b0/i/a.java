package f.a.b0.i;

import f.a.a0.j;

/* compiled from: AppendOnlyLinkedArrayList.java */
/* loaded from: classes2.dex */
public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    public final int f14492a;

    /* renamed from: b  reason: collision with root package name */
    public final Object[] f14493b;

    /* renamed from: c  reason: collision with root package name */
    public Object[] f14494c;

    /* renamed from: d  reason: collision with root package name */
    public int f14495d;

    /* compiled from: AppendOnlyLinkedArrayList.java */
    /* renamed from: f.a.b0.i.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0177a<T> extends j<T> {
        @Override // f.a.a0.j
        boolean test(T t);
    }

    public a(int i2) {
        this.f14492a = i2;
        this.f14493b = new Object[i2 + 1];
        this.f14494c = this.f14493b;
    }

    public void a(T t) {
        int i2 = this.f14492a;
        int i3 = this.f14495d;
        if (i3 == i2) {
            Object[] objArr = new Object[i2 + 1];
            this.f14494c[i2] = objArr;
            this.f14494c = objArr;
            i3 = 0;
        }
        this.f14494c[i3] = t;
        this.f14495d = i3 + 1;
    }

    public void b(T t) {
        this.f14493b[0] = t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0018, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(f.a.b0.i.a.AbstractC0177a<? super T> r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = r4.f14493b
            int r1 = r4.f14492a
        L_0x0004:
            if (r0 == 0) goto L_0x001d
            r2 = 0
        L_0x0007:
            if (r2 >= r1) goto L_0x0018
            r3 = r0[r2]
            if (r3 != 0) goto L_0x000e
            goto L_0x0018
        L_0x000e:
            boolean r3 = r5.test(r3)
            if (r3 == 0) goto L_0x0015
            return
        L_0x0015:
            int r2 = r2 + 1
            goto L_0x0007
        L_0x0018:
            r0 = r0[r1]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            goto L_0x0004
        L_0x001d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f.a.b0.i.a.a(f.a.b0.i.a$a):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0019, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <U> boolean a(h.b.b<? super U> r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = r4.f14493b
            int r1 = r4.f14492a
        L_0x0004:
            r2 = 0
            if (r0 == 0) goto L_0x001e
        L_0x0007:
            if (r2 >= r1) goto L_0x0019
            r3 = r0[r2]
            if (r3 != 0) goto L_0x000e
            goto L_0x0019
        L_0x000e:
            boolean r3 = io.reactivex.internal.util.NotificationLite.acceptFull(r3, r5)
            if (r3 == 0) goto L_0x0016
            r5 = 1
            return r5
        L_0x0016:
            int r2 = r2 + 1
            goto L_0x0007
        L_0x0019:
            r0 = r0[r1]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            goto L_0x0004
        L_0x001e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: f.a.b0.i.a.a(h.b.b):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0019, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <U> boolean a(f.a.r<? super U> r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = r4.f14493b
            int r1 = r4.f14492a
        L_0x0004:
            r2 = 0
            if (r0 == 0) goto L_0x001e
        L_0x0007:
            if (r2 >= r1) goto L_0x0019
            r3 = r0[r2]
            if (r3 != 0) goto L_0x000e
            goto L_0x0019
        L_0x000e:
            boolean r3 = io.reactivex.internal.util.NotificationLite.acceptFull(r3, r5)
            if (r3 == 0) goto L_0x0016
            r5 = 1
            return r5
        L_0x0016:
            int r2 = r2 + 1
            goto L_0x0007
        L_0x0019:
            r0 = r0[r1]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            goto L_0x0004
        L_0x001e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: f.a.b0.i.a.a(f.a.r):boolean");
    }
}
