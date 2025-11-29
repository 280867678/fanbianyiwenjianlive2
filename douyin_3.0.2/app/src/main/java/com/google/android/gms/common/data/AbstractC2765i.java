package com.google.android.gms.common.data;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayList;

@KeepForSdk
/* renamed from: com.google.android.gms.common.data.i */
/* loaded from: classes.dex */
public abstract class AbstractC2765i<T> extends AbstractC2756a<T> {

    /* renamed from: b */
    private boolean f19314b = false;

    /* renamed from: c */
    private ArrayList<Integer> f19315c;

    @KeepForSdk
    protected AbstractC2765i(DataHolder dataHolder) {
        super(dataHolder);
    }

    @KeepForSdk
    /* renamed from: a */
    protected abstract T m19211a(int i, int i2);

    @KeepForSdk
    /* renamed from: g */
    protected abstract String m19209g();

    @KeepForSdk
    /* renamed from: h */
    protected String m19208h() {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0064, code lost:
        if (r6.f19303a.m19260c(r4, r7, r3) == null) goto L_0x0068;
     */
    @Override // com.google.android.gms.common.data.AbstractC2756a, com.google.android.gms.common.data.AbstractC2757b
    @com.google.android.gms.common.annotation.KeepForSdk
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final T mo19212a(int r7) {
        /*
            r6 = this;
            r6.m19207i()
            int r0 = r6.m19210b(r7)
            r1 = 0
            if (r7 < 0) goto L_0x0068
            java.util.ArrayList<java.lang.Integer> r2 = r6.f19315c
            int r2 = r2.size()
            if (r7 != r2) goto L_0x0013
            goto L_0x0068
        L_0x0013:
            java.util.ArrayList<java.lang.Integer> r2 = r6.f19315c
            int r2 = r2.size()
            r3 = 1
            int r2 = r2 - r3
            if (r7 != r2) goto L_0x0031
            com.google.android.gms.common.data.DataHolder r2 = r6.f19303a
            int r2 = r2.m19259d()
            java.util.ArrayList<java.lang.Integer> r4 = r6.f19315c
            java.lang.Object r4 = r4.get(r7)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            int r2 = r2 - r4
            goto L_0x004c
        L_0x0031:
            java.util.ArrayList<java.lang.Integer> r2 = r6.f19315c
            int r4 = r7 + 1
            java.lang.Object r2 = r2.get(r4)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.util.ArrayList<java.lang.Integer> r4 = r6.f19315c
            java.lang.Object r4 = r4.get(r7)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            int r2 = r2 - r4
        L_0x004c:
            if (r2 != r3) goto L_0x0067
            int r7 = r6.m19210b(r7)
            com.google.android.gms.common.data.DataHolder r3 = r6.f19303a
            int r3 = r3.m19272a(r7)
            java.lang.String r4 = r6.m19208h()
            if (r4 == 0) goto L_0x0067
            com.google.android.gms.common.data.DataHolder r5 = r6.f19303a
            java.lang.String r7 = r5.m19260c(r4, r7, r3)
            if (r7 != 0) goto L_0x0067
            goto L_0x0068
        L_0x0067:
            r1 = r2
        L_0x0068:
            java.lang.Object r7 = r6.m19211a(r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.data.AbstractC2765i.mo19212a(int):java.lang.Object");
    }

    @Override // com.google.android.gms.common.data.AbstractC2756a, com.google.android.gms.common.data.AbstractC2757b
    @KeepForSdk
    /* renamed from: a */
    public int mo19213a() {
        m19207i();
        return this.f19315c.size();
    }

    /* renamed from: i */
    private final void m19207i() {
        synchronized (this) {
            if (!this.f19314b) {
                int d = this.f19303a.m19259d();
                this.f19315c = new ArrayList<>();
                if (d > 0) {
                    this.f19315c.add(0);
                    String g = m19209g();
                    String c = this.f19303a.m19260c(g, 0, this.f19303a.m19272a(0));
                    for (int i = 1; i < d; i++) {
                        int a = this.f19303a.m19272a(i);
                        String c2 = this.f19303a.m19260c(g, i, a);
                        if (c2 != null) {
                            if (!c2.equals(c)) {
                                this.f19315c.add(Integer.valueOf(i));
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
                this.f19314b = true;
            }
        }
    }

    /* renamed from: b */
    private final int m19210b(int i) {
        if (i >= 0 && i < this.f19315c.size()) {
            return this.f19315c.get(i).intValue();
        }
        StringBuilder sb = new StringBuilder(53);
        sb.append("Position ");
        sb.append(i);
        sb.append(" is out of bounds for this buffer");
        throw new IllegalArgumentException(sb.toString());
    }
}
