package android.support.p036v7.widget;

import android.support.p036v7.widget.AdapterHelper;
import java.util.List;

/* renamed from: android.support.v7.widget.ay */
/* loaded from: classes.dex */
class OpReorderer {

    /* renamed from: a */
    final AbstractC0755a f4016a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OpReorderer.java */
    /* renamed from: android.support.v7.widget.ay$a */
    /* loaded from: classes.dex */
    public interface AbstractC0755a {
        /* renamed from: a */
        AdapterHelper.C0790b mo21830a(int i, int i2, int i3, Object obj);

        /* renamed from: a */
        void mo21828a(AdapterHelper.C0790b bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public OpReorderer(AbstractC0755a aVar) {
        this.f4016a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22160a(List<AdapterHelper.C0790b> list) {
        while (true) {
            int b = m22157b(list);
            if (b != -1) {
                m22159a(list, b, b + 1);
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    private void m22159a(List<AdapterHelper.C0790b> list, int i, int i2) {
        AdapterHelper.C0790b bVar = list.get(i);
        AdapterHelper.C0790b bVar2 = list.get(i2);
        int i3 = bVar2.f4253a;
        if (i3 != 4) {
            switch (i3) {
                case 1:
                    m22155c(list, i, bVar, i2, bVar2);
                    return;
                case 2:
                    m22158a(list, i, bVar, i2, bVar2);
                    return;
                default:
                    return;
            }
        } else {
            m22156b(list, i, bVar, i2, bVar2);
        }
    }

    /* renamed from: a */
    void m22158a(List<AdapterHelper.C0790b> list, int i, AdapterHelper.C0790b bVar, int i2, AdapterHelper.C0790b bVar2) {
        boolean z;
        boolean z2 = false;
        if (bVar.f4254b < bVar.f4256d) {
            if (bVar2.f4254b == bVar.f4254b && bVar2.f4256d == bVar.f4256d - bVar.f4254b) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
        } else if (bVar2.f4254b == bVar.f4256d + 1 && bVar2.f4256d == bVar.f4254b - bVar.f4256d) {
            z = true;
            z2 = true;
        } else {
            z = true;
        }
        if (bVar.f4256d < bVar2.f4254b) {
            bVar2.f4254b--;
        } else if (bVar.f4256d < bVar2.f4254b + bVar2.f4256d) {
            bVar2.f4256d--;
            bVar.f4253a = 2;
            bVar.f4256d = 1;
            if (bVar2.f4256d == 0) {
                list.remove(i2);
                this.f4016a.mo21828a(bVar2);
                return;
            }
            return;
        }
        AdapterHelper.C0790b bVar3 = null;
        if (bVar.f4254b <= bVar2.f4254b) {
            bVar2.f4254b++;
        } else if (bVar.f4254b < bVar2.f4254b + bVar2.f4256d) {
            bVar3 = this.f4016a.mo21830a(2, bVar.f4254b + 1, (bVar2.f4254b + bVar2.f4256d) - bVar.f4254b, null);
            bVar2.f4256d = bVar.f4254b - bVar2.f4254b;
        }
        if (z2) {
            list.set(i, bVar2);
            list.remove(i2);
            this.f4016a.mo21828a(bVar);
            return;
        }
        if (z) {
            if (bVar3 != null) {
                if (bVar.f4254b > bVar3.f4254b) {
                    bVar.f4254b -= bVar3.f4256d;
                }
                if (bVar.f4256d > bVar3.f4254b) {
                    bVar.f4256d -= bVar3.f4256d;
                }
            }
            if (bVar.f4254b > bVar2.f4254b) {
                bVar.f4254b -= bVar2.f4256d;
            }
            if (bVar.f4256d > bVar2.f4254b) {
                bVar.f4256d -= bVar2.f4256d;
            }
        } else {
            if (bVar3 != null) {
                if (bVar.f4254b >= bVar3.f4254b) {
                    bVar.f4254b -= bVar3.f4256d;
                }
                if (bVar.f4256d >= bVar3.f4254b) {
                    bVar.f4256d -= bVar3.f4256d;
                }
            }
            if (bVar.f4254b >= bVar2.f4254b) {
                bVar.f4254b -= bVar2.f4256d;
            }
            if (bVar.f4256d >= bVar2.f4254b) {
                bVar.f4256d -= bVar2.f4256d;
            }
        }
        list.set(i, bVar2);
        if (bVar.f4254b != bVar.f4256d) {
            list.set(i2, bVar);
        } else {
            list.remove(i2);
        }
        if (bVar3 != null) {
            list.add(i, bVar3);
        }
    }

    /* renamed from: c */
    private void m22155c(List<AdapterHelper.C0790b> list, int i, AdapterHelper.C0790b bVar, int i2, AdapterHelper.C0790b bVar2) {
        int i3 = bVar.f4256d < bVar2.f4254b ? -1 : 0;
        if (bVar.f4254b < bVar2.f4254b) {
            i3++;
        }
        if (bVar2.f4254b <= bVar.f4254b) {
            bVar.f4254b += bVar2.f4256d;
        }
        if (bVar2.f4254b <= bVar.f4256d) {
            bVar.f4256d += bVar2.f4256d;
        }
        bVar2.f4254b += i3;
        list.set(i, bVar2);
        list.set(i2, bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m22156b(java.util.List<android.support.p036v7.widget.AdapterHelper.C0790b> r8, int r9, android.support.p036v7.widget.AdapterHelper.C0790b r10, int r11, android.support.p036v7.widget.AdapterHelper.C0790b r12) {
        /*
            r7 = this;
            int r0 = r10.f4256d
            int r1 = r12.f4254b
            r2 = 4
            r3 = 0
            r4 = 1
            if (r0 >= r1) goto L_0x000f
            int r0 = r12.f4254b
            int r0 = r0 - r4
            r12.f4254b = r0
            goto L_0x0028
        L_0x000f:
            int r0 = r10.f4256d
            int r1 = r12.f4254b
            int r5 = r12.f4256d
            int r1 = r1 + r5
            if (r0 >= r1) goto L_0x0028
            int r0 = r12.f4256d
            int r0 = r0 - r4
            r12.f4256d = r0
            android.support.v7.widget.ay$a r0 = r7.f4016a
            int r1 = r10.f4254b
            java.lang.Object r5 = r12.f4255c
            android.support.v7.widget.e$b r0 = r0.mo21830a(r2, r1, r4, r5)
            goto L_0x0029
        L_0x0028:
            r0 = r3
        L_0x0029:
            int r1 = r10.f4254b
            int r5 = r12.f4254b
            if (r1 > r5) goto L_0x0035
            int r1 = r12.f4254b
            int r1 = r1 + r4
            r12.f4254b = r1
            goto L_0x0056
        L_0x0035:
            int r1 = r10.f4254b
            int r5 = r12.f4254b
            int r6 = r12.f4256d
            int r5 = r5 + r6
            if (r1 >= r5) goto L_0x0056
            int r1 = r12.f4254b
            int r3 = r12.f4256d
            int r1 = r1 + r3
            int r3 = r10.f4254b
            int r1 = r1 - r3
            android.support.v7.widget.ay$a r3 = r7.f4016a
            int r5 = r10.f4254b
            int r5 = r5 + r4
            java.lang.Object r4 = r12.f4255c
            android.support.v7.widget.e$b r3 = r3.mo21830a(r2, r5, r1, r4)
            int r2 = r12.f4256d
            int r2 = r2 - r1
            r12.f4256d = r2
        L_0x0056:
            r8.set(r11, r10)
            int r10 = r12.f4256d
            if (r10 <= 0) goto L_0x0061
            r8.set(r9, r12)
            goto L_0x0069
        L_0x0061:
            r8.remove(r9)
            android.support.v7.widget.ay$a r10 = r7.f4016a
            r10.mo21828a(r12)
        L_0x0069:
            if (r0 == 0) goto L_0x006e
            r8.add(r9, r0)
        L_0x006e:
            if (r3 == 0) goto L_0x0073
            r8.add(r9, r3)
        L_0x0073:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p036v7.widget.OpReorderer.m22156b(java.util.List, int, android.support.v7.widget.e$b, int, android.support.v7.widget.e$b):void");
    }

    /* renamed from: b */
    private int m22157b(List<AdapterHelper.C0790b> list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).f4253a != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }
}
