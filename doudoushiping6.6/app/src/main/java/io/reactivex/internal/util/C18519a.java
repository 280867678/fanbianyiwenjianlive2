package io.reactivex.internal.util;

import io.reactivex.p468c.AbstractC17770d;
import io.reactivex.p468c.AbstractC17784r;

/* renamed from: io.reactivex.internal.util.a */
/* loaded from: classes.dex */
public class C18519a<T> {

    /* renamed from: a */
    final int f58991a;

    /* renamed from: b */
    final Object[] f58992b;

    /* renamed from: c */
    Object[] f58993c;

    /* renamed from: d */
    int f58994d;

    /* renamed from: io.reactivex.internal.util.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC18520a<T> extends AbstractC17784r<T> {
        @Override // io.reactivex.p468c.AbstractC17784r
        boolean test(T t);
    }

    public C18519a(int i) {
        this.f58991a = i;
        this.f58992b = new Object[i + 1];
        this.f58993c = this.f58992b;
    }

    /* renamed from: a */
    public void m16582a(T t) {
        int i = this.f58991a;
        int i2 = this.f58994d;
        if (i2 == i) {
            Object[] objArr = new Object[i + 1];
            this.f58993c[i] = objArr;
            this.f58993c = objArr;
            i2 = 0;
        }
        this.f58993c[i2] = t;
        this.f58994d = i2 + 1;
    }

    /* renamed from: b */
    public void m16579b(T t) {
        this.f58992b[0] = t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0018, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m16583a(io.reactivex.internal.util.C18519a.AbstractC18520a<? super T> r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = r4.f58992b
            int r1 = r4.f58991a
        L4:
            if (r0 == 0) goto L1f
            r2 = 0
        L7:
            if (r2 >= r1) goto L18
            r3 = r0[r2]
            if (r3 != 0) goto Le
            goto L18
        Le:
            boolean r3 = r5.test(r3)
            if (r3 == 0) goto L15
            return
        L15:
            int r2 = r2 + 1
            goto L7
        L18:
            r0 = r0[r1]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            goto L4
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.C18519a.m16583a(io.reactivex.internal.util.a$a):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0019, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <U> boolean m16580a(org.p551b.AbstractC20360c<? super U> r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = r4.f58992b
            int r1 = r4.f58991a
        L4:
            r2 = 0
            if (r0 == 0) goto L20
        L7:
            if (r2 >= r1) goto L19
            r3 = r0[r2]
            if (r3 != 0) goto Le
            goto L19
        Le:
            boolean r3 = io.reactivex.internal.util.NotificationLite.acceptFull(r3, r5)
            if (r3 == 0) goto L16
            r5 = 1
            return r5
        L16:
            int r2 = r2 + 1
            goto L7
        L19:
            r0 = r0[r1]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            goto L4
        L20:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.C18519a.m16580a(org.b.c):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0019, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <U> boolean m16584a(io.reactivex.AbstractC17742ag<? super U> r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = r4.f58992b
            int r1 = r4.f58991a
        L4:
            r2 = 0
            if (r0 == 0) goto L20
        L7:
            if (r2 >= r1) goto L19
            r3 = r0[r2]
            if (r3 != 0) goto Le
            goto L19
        Le:
            boolean r3 = io.reactivex.internal.util.NotificationLite.acceptFull(r3, r5)
            if (r3 == 0) goto L16
            r5 = 1
            return r5
        L16:
            int r2 = r2 + 1
            goto L7
        L19:
            r0 = r0[r1]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            goto L4
        L20:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.C18519a.m16584a(io.reactivex.ag):boolean");
    }

    /* renamed from: a */
    public <S> void m16581a(S s, AbstractC17770d<? super S, ? super T> dVar) throws Exception {
        Object[] objArr = this.f58992b;
        int i = this.f58991a;
        while (true) {
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = objArr[i2];
                if (obj == null || dVar.mo16929a(s, obj)) {
                    return;
                }
            }
            objArr = objArr[i];
        }
    }
}
