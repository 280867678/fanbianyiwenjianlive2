package androidx.recyclerview.widget;

import androidx.recyclerview.widget.AdapterHelper;
import java.util.List;

/* loaded from: classes.dex */
public class OpReorderer {

    /* renamed from: a */
    public final Callback f5255a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface Callback {
        /* renamed from: a */
        AdapterHelper.UpdateOp mo37618a(int i, int i2, int i3, Object obj);

        /* renamed from: a */
        void mo37617a(AdapterHelper.UpdateOp updateOp);
    }

    public OpReorderer(Callback callback) {
        this.f5255a = callback;
    }

    /* renamed from: a */
    public final void m37623a(List<AdapterHelper.UpdateOp> list, int i, int i2) {
        AdapterHelper.UpdateOp updateOp = list.get(i);
        AdapterHelper.UpdateOp updateOp2 = list.get(i2);
        int i3 = updateOp2.f4936a;
        if (i3 == 1) {
            m37622a(list, i, updateOp, i2, updateOp2);
        } else if (i3 == 2) {
            m37620b(list, i, updateOp, i2, updateOp2);
        } else if (i3 == 4) {
            m37619c(list, i, updateOp, i2, updateOp2);
        }
    }

    /* renamed from: b */
    public void m37621b(List<AdapterHelper.UpdateOp> list) {
        while (true) {
            int a = m37624a(list);
            if (a != -1) {
                m37623a(list, a, a + 1);
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m37619c(java.util.List<androidx.recyclerview.widget.AdapterHelper.UpdateOp> r9, int r10, androidx.recyclerview.widget.AdapterHelper.UpdateOp r11, int r12, androidx.recyclerview.widget.AdapterHelper.UpdateOp r13) {
        /*
            r8 = this;
            int r0 = r11.f4939d
            int r1 = r13.f4937b
            r2 = 4
            r3 = 0
            r4 = 1
            if (r0 >= r1) goto Ld
            int r1 = r1 - r4
            r13.f4937b = r1
            goto L20
        Ld:
            int r5 = r13.f4939d
            int r1 = r1 + r5
            if (r0 >= r1) goto L20
            int r5 = r5 - r4
            r13.f4939d = r5
            androidx.recyclerview.widget.OpReorderer$Callback r0 = r8.f5255a
            int r1 = r11.f4937b
            java.lang.Object r5 = r13.f4938c
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r0 = r0.mo37618a(r2, r1, r4, r5)
            goto L21
        L20:
            r0 = r3
        L21:
            int r1 = r11.f4937b
            int r5 = r13.f4937b
            if (r1 > r5) goto L2b
            int r5 = r5 + r4
            r13.f4937b = r5
            goto L41
        L2b:
            int r6 = r13.f4939d
            int r7 = r5 + r6
            if (r1 >= r7) goto L41
            int r5 = r5 + r6
            int r5 = r5 - r1
            androidx.recyclerview.widget.OpReorderer$Callback r3 = r8.f5255a
            int r1 = r1 + r4
            java.lang.Object r4 = r13.f4938c
            androidx.recyclerview.widget.AdapterHelper$UpdateOp r3 = r3.mo37618a(r2, r1, r5, r4)
            int r1 = r13.f4939d
            int r1 = r1 - r5
            r13.f4939d = r1
        L41:
            r9.set(r12, r11)
            int r11 = r13.f4939d
            if (r11 <= 0) goto L4c
            r9.set(r10, r13)
            goto L54
        L4c:
            r9.remove(r10)
            androidx.recyclerview.widget.OpReorderer$Callback r11 = r8.f5255a
            r11.mo37617a(r13)
        L54:
            if (r0 == 0) goto L59
            r9.add(r10, r0)
        L59:
            if (r3 == 0) goto L5e
            r9.add(r10, r3)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.OpReorderer.m37619c(java.util.List, int, androidx.recyclerview.widget.AdapterHelper$UpdateOp, int, androidx.recyclerview.widget.AdapterHelper$UpdateOp):void");
    }

    /* renamed from: b */
    public void m37620b(List<AdapterHelper.UpdateOp> list, int i, AdapterHelper.UpdateOp updateOp, int i2, AdapterHelper.UpdateOp updateOp2) {
        boolean z;
        int i3 = updateOp.f4937b;
        int i4 = updateOp.f4939d;
        boolean z2 = false;
        if (i3 < i4) {
            if (updateOp2.f4937b == i3 && updateOp2.f4939d == i4 - i3) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
        } else if (updateOp2.f4937b == i4 + 1 && updateOp2.f4939d == i3 - i4) {
            z = true;
            z2 = true;
        } else {
            z = true;
        }
        int i5 = updateOp.f4939d;
        int i6 = updateOp2.f4937b;
        if (i5 < i6) {
            updateOp2.f4937b = i6 - 1;
        } else {
            int i7 = updateOp2.f4939d;
            if (i5 < i6 + i7) {
                updateOp2.f4939d = i7 - 1;
                updateOp.f4936a = 2;
                updateOp.f4939d = 1;
                if (updateOp2.f4939d == 0) {
                    list.remove(i2);
                    this.f5255a.mo37617a(updateOp2);
                    return;
                }
                return;
            }
        }
        int i8 = updateOp.f4937b;
        int i9 = updateOp2.f4937b;
        AdapterHelper.UpdateOp updateOp3 = null;
        if (i8 <= i9) {
            updateOp2.f4937b = i9 + 1;
        } else {
            int i10 = updateOp2.f4939d;
            if (i8 < i9 + i10) {
                updateOp3 = this.f5255a.mo37618a(2, i8 + 1, (i9 + i10) - i8, null);
                updateOp2.f4939d = updateOp.f4937b - updateOp2.f4937b;
            }
        }
        if (z2) {
            list.set(i, updateOp2);
            list.remove(i2);
            this.f5255a.mo37617a(updateOp);
            return;
        }
        if (z) {
            if (updateOp3 != null) {
                int i11 = updateOp.f4937b;
                if (i11 > updateOp3.f4937b) {
                    updateOp.f4937b = i11 - updateOp3.f4939d;
                }
                int i12 = updateOp.f4939d;
                if (i12 > updateOp3.f4937b) {
                    updateOp.f4939d = i12 - updateOp3.f4939d;
                }
            }
            int i13 = updateOp.f4937b;
            if (i13 > updateOp2.f4937b) {
                updateOp.f4937b = i13 - updateOp2.f4939d;
            }
            int i14 = updateOp.f4939d;
            if (i14 > updateOp2.f4937b) {
                updateOp.f4939d = i14 - updateOp2.f4939d;
            }
        } else {
            if (updateOp3 != null) {
                int i15 = updateOp.f4937b;
                if (i15 >= updateOp3.f4937b) {
                    updateOp.f4937b = i15 - updateOp3.f4939d;
                }
                int i16 = updateOp.f4939d;
                if (i16 >= updateOp3.f4937b) {
                    updateOp.f4939d = i16 - updateOp3.f4939d;
                }
            }
            int i17 = updateOp.f4937b;
            if (i17 >= updateOp2.f4937b) {
                updateOp.f4937b = i17 - updateOp2.f4939d;
            }
            int i18 = updateOp.f4939d;
            if (i18 >= updateOp2.f4937b) {
                updateOp.f4939d = i18 - updateOp2.f4939d;
            }
        }
        list.set(i, updateOp2);
        if (updateOp.f4937b != updateOp.f4939d) {
            list.set(i2, updateOp);
        } else {
            list.remove(i2);
        }
        if (updateOp3 != null) {
            list.add(i, updateOp3);
        }
    }

    /* renamed from: a */
    public final void m37622a(List<AdapterHelper.UpdateOp> list, int i, AdapterHelper.UpdateOp updateOp, int i2, AdapterHelper.UpdateOp updateOp2) {
        int i3 = updateOp.f4939d < updateOp2.f4937b ? -1 : 0;
        if (updateOp.f4937b < updateOp2.f4937b) {
            i3++;
        }
        int i4 = updateOp2.f4937b;
        int i5 = updateOp.f4937b;
        if (i4 <= i5) {
            updateOp.f4937b = i5 + updateOp2.f4939d;
        }
        int i6 = updateOp2.f4937b;
        int i7 = updateOp.f4939d;
        if (i6 <= i7) {
            updateOp.f4939d = i7 + updateOp2.f4939d;
        }
        updateOp2.f4937b += i3;
        list.set(i, updateOp2);
        list.set(i2, updateOp);
    }

    /* renamed from: a */
    public final int m37624a(List<AdapterHelper.UpdateOp> list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).f4936a != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }
}
