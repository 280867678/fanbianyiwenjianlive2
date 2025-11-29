package com.google.android.gms.common.data;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayList;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class i<T> extends a<T> {
    private boolean p0 = false;
    private ArrayList<Integer> q0;

    @KeepForSdk
    protected i(DataHolder dataHolder) {
        super(dataHolder);
    }

    private final int a(int i) {
        if (i >= 0 && i < this.q0.size()) {
            return this.q0.get(i).intValue();
        }
        StringBuilder sb = new StringBuilder(53);
        sb.append("Position ");
        sb.append(i);
        sb.append(" is out of bounds for this buffer");
        throw new IllegalArgumentException(sb.toString());
    }

    private final void c() {
        synchronized (this) {
            if (!this.p0) {
                int count = this.o0.getCount();
                this.q0 = new ArrayList<>();
                if (count > 0) {
                    this.q0.add(0);
                    String b2 = b();
                    String f = this.o0.f(b2, 0, this.o0.j(0));
                    for (int i = 1; i < count; i++) {
                        int j = this.o0.j(i);
                        String f2 = this.o0.f(b2, i, j);
                        if (f2 != null) {
                            if (!f2.equals(f)) {
                                this.q0.add(Integer.valueOf(i));
                                f = f2;
                            }
                        } else {
                            StringBuilder sb = new StringBuilder(String.valueOf(b2).length() + 78);
                            sb.append("Missing value for markerColumn: ");
                            sb.append(b2);
                            sb.append(", at row: ");
                            sb.append(i);
                            sb.append(", for window: ");
                            sb.append(j);
                            throw new NullPointerException(sb.toString());
                        }
                    }
                }
                this.p0 = true;
            }
        }
    }

    @KeepForSdk
    protected abstract T a(int i, int i2);

    @KeepForSdk
    protected String a() {
        return null;
    }

    @KeepForSdk
    protected abstract String b();

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0063, code lost:
        if (r6.o0.f(r4, r7, r3) == null) goto L_0x0067;
     */
    @Override // com.google.android.gms.common.data.a, com.google.android.gms.common.data.b
    @com.google.android.gms.common.annotation.KeepForSdk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final T get(int r7) {
        /*
            r6 = this;
            r6.c()
            int r0 = r6.a(r7)
            r1 = 0
            if (r7 < 0) goto L_0x0067
            java.util.ArrayList<java.lang.Integer> r2 = r6.q0
            int r2 = r2.size()
            if (r7 != r2) goto L_0x0013
            goto L_0x0067
        L_0x0013:
            java.util.ArrayList<java.lang.Integer> r2 = r6.q0
            int r2 = r2.size()
            r3 = 1
            int r2 = r2 - r3
            if (r7 != r2) goto L_0x0030
            com.google.android.gms.common.data.DataHolder r2 = r6.o0
            int r2 = r2.getCount()
            java.util.ArrayList<java.lang.Integer> r4 = r6.q0
            java.lang.Object r4 = r4.get(r7)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            goto L_0x004a
        L_0x0030:
            java.util.ArrayList<java.lang.Integer> r2 = r6.q0
            int r4 = r7 + 1
            java.lang.Object r2 = r2.get(r4)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.util.ArrayList<java.lang.Integer> r4 = r6.q0
            java.lang.Object r4 = r4.get(r7)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
        L_0x004a:
            int r2 = r2 - r4
            if (r2 != r3) goto L_0x0066
            int r7 = r6.a(r7)
            com.google.android.gms.common.data.DataHolder r3 = r6.o0
            int r3 = r3.j(r7)
            java.lang.String r4 = r6.a()
            if (r4 == 0) goto L_0x0066
            com.google.android.gms.common.data.DataHolder r5 = r6.o0
            java.lang.String r7 = r5.f(r4, r7, r3)
            if (r7 != 0) goto L_0x0066
            goto L_0x0067
        L_0x0066:
            r1 = r2
        L_0x0067:
            java.lang.Object r7 = r6.a(r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.data.i.get(int):java.lang.Object");
    }

    @Override // com.google.android.gms.common.data.a, com.google.android.gms.common.data.b
    @KeepForSdk
    public int getCount() {
        c();
        return this.q0.size();
    }
}
