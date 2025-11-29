package com.google.android.gms.common.data;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayList;

@KeepForSdk
/* renamed from: com.google.android.gms.common.data.i */
/* loaded from: classes.dex */
public abstract class AbstractC3128i<T> extends AbstractC3119a<T> {

    /* renamed from: b */
    private boolean f21340b = false;

    /* renamed from: c */
    private ArrayList<Integer> f21341c;

    @KeepForSdk
    protected AbstractC3128i(DataHolder dataHolder) {
        super(dataHolder);
    }

    @KeepForSdk
    /* renamed from: a */
    protected abstract T m21796a(int i, int i2);

    @KeepForSdk
    /* renamed from: g */
    protected abstract String m21794g();

    @KeepForSdk
    /* renamed from: h */
    protected String m21793h() {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0064, code lost:
        if (r6.f21329a.m21845c(r4, r7, r3) == null) goto L_0x0068;
     */
    @Override // com.google.android.gms.common.data.AbstractC3119a, com.google.android.gms.common.data.AbstractC3120b
    @com.google.android.gms.common.annotation.KeepForSdk
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final T mo21797a(int r7) {
        /*
            r6 = this;
            r6.m21792i()
            int r0 = r6.m21795b(r7)
            r1 = 0
            if (r7 < 0) goto L_0x0068
            java.util.ArrayList<java.lang.Integer> r2 = r6.f21341c
            int r2 = r2.size()
            if (r7 != r2) goto L_0x0013
            goto L_0x0068
        L_0x0013:
            java.util.ArrayList<java.lang.Integer> r2 = r6.f21341c
            int r2 = r2.size()
            r3 = 1
            int r2 = r2 - r3
            if (r7 != r2) goto L_0x0031
            com.google.android.gms.common.data.DataHolder r2 = r6.f21329a
            int r2 = r2.m21844d()
            java.util.ArrayList<java.lang.Integer> r4 = r6.f21341c
            java.lang.Object r4 = r4.get(r7)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            int r2 = r2 - r4
            goto L_0x004c
        L_0x0031:
            java.util.ArrayList<java.lang.Integer> r2 = r6.f21341c
            int r4 = r7 + 1
            java.lang.Object r2 = r2.get(r4)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.util.ArrayList<java.lang.Integer> r4 = r6.f21341c
            java.lang.Object r4 = r4.get(r7)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            int r2 = r2 - r4
        L_0x004c:
            if (r2 != r3) goto L_0x0067
            int r7 = r6.m21795b(r7)
            com.google.android.gms.common.data.DataHolder r3 = r6.f21329a
            int r3 = r3.m21857a(r7)
            java.lang.String r4 = r6.m21793h()
            if (r4 == 0) goto L_0x0067
            com.google.android.gms.common.data.DataHolder r5 = r6.f21329a
            java.lang.String r7 = r5.m21845c(r4, r7, r3)
            if (r7 != 0) goto L_0x0067
            goto L_0x0068
        L_0x0067:
            r1 = r2
        L_0x0068:
            java.lang.Object r7 = r6.m21796a(r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.data.AbstractC3128i.mo21797a(int):java.lang.Object");
    }

    @Override // com.google.android.gms.common.data.AbstractC3119a, com.google.android.gms.common.data.AbstractC3120b
    @KeepForSdk
    /* renamed from: a */
    public int mo21798a() {
        m21792i();
        return this.f21341c.size();
    }

    /* renamed from: i */
    private final void m21792i() {
        synchronized (this) {
            if (!this.f21340b) {
                int d = this.f21329a.m21844d();
                this.f21341c = new ArrayList<>();
                if (d > 0) {
                    this.f21341c.add(0);
                    String g = m21794g();
                    String c = this.f21329a.m21845c(g, 0, this.f21329a.m21857a(0));
                    for (int i = 1; i < d; i++) {
                        int a = this.f21329a.m21857a(i);
                        String c2 = this.f21329a.m21845c(g, i, a);
                        if (c2 != null) {
                            if (!c2.equals(c)) {
                                this.f21341c.add(Integer.valueOf(i));
                                c = c2;
                            }
                        } else {
                            StringBuilder sb = new StringBuilder(String.valueOf(g).length() + 78);
                            sb.append("Missing value for markerColumn: ");
                            sb.append(g);
                            sb.append(", at row: ");
                            sb.append(i);
                            sb.append(", for window: ");
                            sb.append(a);
                            throw new NullPointerException(sb.toString());
                        }
                    }
                }
                this.f21340b = true;
            }
        }
    }

    /* renamed from: b */
    private final int m21795b(int i) {
        if (i >= 0 && i < this.f21341c.size()) {
            return this.f21341c.get(i).intValue();
        }
        StringBuilder sb = new StringBuilder(53);
        sb.append("Position ");
        sb.append(i);
        sb.append(" is out of bounds for this buffer");
        throw new IllegalArgumentException(sb.toString());
    }
}
