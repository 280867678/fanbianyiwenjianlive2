package io1.reactivex.p484b0.p497i;

import io1.reactivex.functions.AbstractC6140j;

/* renamed from: f.a.b0.i.a */
/* loaded from: classes2.dex */
public class AppendOnlyLinkedArrayList<T> {

    /* renamed from: a */
    public final int f20761a;

    /* renamed from: b */
    public final Object[] f20762b;

    /* renamed from: c */
    public Object[] f20763c;

    /* renamed from: d */
    public int f20764d;

    /* compiled from: AppendOnlyLinkedArrayList.java */
    /* renamed from: f.a.b0.i.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6200a<T> extends AbstractC6140j<T> {
        @Override // p481f.p482a.p483a0.AbstractC6140j
        boolean test(T t);
    }

    public AppendOnlyLinkedArrayList(int i) {
        this.f20761a = i;
        this.f20762b = new Object[i + 1];
        this.f20763c = this.f20762b;
    }

    /* renamed from: a */
    public void m630a(T t) {
        int i = this.f20761a;
        int i2 = this.f20764d;
        if (i2 == i) {
            Object[] objArr = new Object[i + 1];
            this.f20763c[i] = objArr;
            this.f20763c = objArr;
            i2 = 0;
        }
        this.f20763c[i2] = t;
        this.f20764d = i2 + 1;
    }

    /* renamed from: b */
    public void m629b(T t) {
        this.f20762b[0] = t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0018, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m633a(io1.reactivex.p484b0.p497i.AppendOnlyLinkedArrayList.AbstractC6200a<? super T> r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = r4.f20762b
            int r1 = r4.f20761a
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
        throw new UnsupportedOperationException("Method not decompiled: p481f.p482a.p484b0.p497i.AppendOnlyLinkedArrayList.m633a(f.a.b0.i.a$a):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0019, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <U> boolean m631a(org1.p534b.Subscriber<? super U> r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = r4.f20762b
            int r1 = r4.f20761a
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
        throw new UnsupportedOperationException("Method not decompiled: p481f.p482a.p484b0.p497i.AppendOnlyLinkedArrayList.m631a(h.b.b):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0019, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <U> boolean m632a(io1.reactivex.Observer<? super U> r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = r4.f20762b
            int r1 = r4.f20761a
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
        throw new UnsupportedOperationException("Method not decompiled: p481f.p482a.p484b0.p497i.AppendOnlyLinkedArrayList.m632a(f.a.r):boolean");
    }
}
