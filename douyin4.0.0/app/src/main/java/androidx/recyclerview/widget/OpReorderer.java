package androidx.recyclerview.widget;

import androidx.recyclerview.widget.AdapterHelper;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.x */
/* loaded from: classes.dex */
class OpReorderer {

    /* renamed from: a */
    final AbstractC1052a f8090a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OpReorderer.java */
    /* renamed from: androidx.recyclerview.widget.x$a */
    /* loaded from: classes.dex */
    public interface AbstractC1052a {
        /* renamed from: a */
        AdapterHelper.C0968b mo36022a(int i, int i2, int i3, Object obj);

        /* renamed from: a */
        void mo36021a(AdapterHelper.C0968b bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public OpReorderer(AbstractC1052a aVar) {
        this.f8090a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m36028a(List<AdapterHelper.C0968b> list) {
        while (true) {
            int b = m36025b(list);
            if (b != -1) {
                m36027a(list, b, b + 1);
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    private void m36027a(List<AdapterHelper.C0968b> list, int i, int i2) {
        AdapterHelper.C0968b bVar = list.get(i);
        AdapterHelper.C0968b bVar2 = list.get(i2);
        int i3 = bVar2.f7632f;
        if (i3 != 4) {
            switch (i3) {
                case 1:
                    m36023c(list, i, bVar, i2, bVar2);
                    return;
                case 2:
                    m36026a(list, i, bVar, i2, bVar2);
                    return;
                default:
                    return;
            }
        } else {
            m36024b(list, i, bVar, i2, bVar2);
        }
    }

    /* renamed from: a */
    void m36026a(List<AdapterHelper.C0968b> list, int i, AdapterHelper.C0968b bVar, int i2, AdapterHelper.C0968b bVar2) {
        boolean z;
        boolean z2 = false;
        if (bVar.f7633g < bVar.f7635i) {
            if (bVar2.f7633g == bVar.f7633g && bVar2.f7635i == bVar.f7635i - bVar.f7633g) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
        } else if (bVar2.f7633g == bVar.f7635i + 1 && bVar2.f7635i == bVar.f7633g - bVar.f7635i) {
            z = true;
            z2 = true;
        } else {
            z = true;
        }
        if (bVar.f7635i < bVar2.f7633g) {
            bVar2.f7633g--;
        } else if (bVar.f7635i < bVar2.f7633g + bVar2.f7635i) {
            bVar2.f7635i--;
            bVar.f7632f = 2;
            bVar.f7635i = 1;
            if (bVar2.f7635i == 0) {
                list.remove(i2);
                this.f8090a.mo36021a(bVar2);
                return;
            }
            return;
        }
        AdapterHelper.C0968b bVar3 = null;
        if (bVar.f7633g <= bVar2.f7633g) {
            bVar2.f7633g++;
        } else if (bVar.f7633g < bVar2.f7633g + bVar2.f7635i) {
            bVar3 = this.f8090a.mo36022a(2, bVar.f7633g + 1, (bVar2.f7633g + bVar2.f7635i) - bVar.f7633g, null);
            bVar2.f7635i = bVar.f7633g - bVar2.f7633g;
        }
        if (z2) {
            list.set(i, bVar2);
            list.remove(i2);
            this.f8090a.mo36021a(bVar);
            return;
        }
        if (z) {
            if (bVar3 != null) {
                if (bVar.f7633g > bVar3.f7633g) {
                    bVar.f7633g -= bVar3.f7635i;
                }
                if (bVar.f7635i > bVar3.f7633g) {
                    bVar.f7635i -= bVar3.f7635i;
                }
            }
            if (bVar.f7633g > bVar2.f7633g) {
                bVar.f7633g -= bVar2.f7635i;
            }
            if (bVar.f7635i > bVar2.f7633g) {
                bVar.f7635i -= bVar2.f7635i;
            }
        } else {
            if (bVar3 != null) {
                if (bVar.f7633g >= bVar3.f7633g) {
                    bVar.f7633g -= bVar3.f7635i;
                }
                if (bVar.f7635i >= bVar3.f7633g) {
                    bVar.f7635i -= bVar3.f7635i;
                }
            }
            if (bVar.f7633g >= bVar2.f7633g) {
                bVar.f7633g -= bVar2.f7635i;
            }
            if (bVar.f7635i >= bVar2.f7633g) {
                bVar.f7635i -= bVar2.f7635i;
            }
        }
        list.set(i, bVar2);
        if (bVar.f7633g != bVar.f7635i) {
            list.set(i2, bVar);
        } else {
            list.remove(i2);
        }
        if (bVar3 != null) {
            list.add(i, bVar3);
        }
    }

    /* renamed from: c */
    private void m36023c(List<AdapterHelper.C0968b> list, int i, AdapterHelper.C0968b bVar, int i2, AdapterHelper.C0968b bVar2) {
        int i3 = bVar.f7635i < bVar2.f7633g ? -1 : 0;
        if (bVar.f7633g < bVar2.f7633g) {
            i3++;
        }
        if (bVar2.f7633g <= bVar.f7633g) {
            bVar.f7633g += bVar2.f7635i;
        }
        if (bVar2.f7633g <= bVar.f7635i) {
            bVar.f7635i += bVar2.f7635i;
        }
        bVar2.f7633g += i3;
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
    void m36024b(java.util.List<androidx.recyclerview.widget.AdapterHelper.C0968b> r8, int r9, androidx.recyclerview.widget.AdapterHelper.C0968b r10, int r11, androidx.recyclerview.widget.AdapterHelper.C0968b r12) {
        /*
            r7 = this;
            int r0 = r10.f7635i
            int r1 = r12.f7633g
            r2 = 4
            r3 = 0
            r4 = 1
            if (r0 >= r1) goto L_0x000f
            int r0 = r12.f7633g
            int r0 = r0 - r4
            r12.f7633g = r0
            goto L_0x0028
        L_0x000f:
            int r0 = r10.f7635i
            int r1 = r12.f7633g
            int r5 = r12.f7635i
            int r1 = r1 + r5
            if (r0 >= r1) goto L_0x0028
            int r0 = r12.f7635i
            int r0 = r0 - r4
            r12.f7635i = r0
            androidx.recyclerview.widget.x$a r0 = r7.f8090a
            int r1 = r10.f7633g
            java.lang.Object r5 = r12.f7634h
            androidx.recyclerview.widget.a$b r0 = r0.mo36022a(r2, r1, r4, r5)
            goto L_0x0029
        L_0x0028:
            r0 = r3
        L_0x0029:
            int r1 = r10.f7633g
            int r5 = r12.f7633g
            if (r1 > r5) goto L_0x0035
            int r1 = r12.f7633g
            int r1 = r1 + r4
            r12.f7633g = r1
            goto L_0x0056
        L_0x0035:
            int r1 = r10.f7633g
            int r5 = r12.f7633g
            int r6 = r12.f7635i
            int r5 = r5 + r6
            if (r1 >= r5) goto L_0x0056
            int r1 = r12.f7633g
            int r3 = r12.f7635i
            int r1 = r1 + r3
            int r3 = r10.f7633g
            int r1 = r1 - r3
            androidx.recyclerview.widget.x$a r3 = r7.f8090a
            int r5 = r10.f7633g
            int r5 = r5 + r4
            java.lang.Object r4 = r12.f7634h
            androidx.recyclerview.widget.a$b r3 = r3.mo36022a(r2, r5, r1, r4)
            int r2 = r12.f7635i
            int r2 = r2 - r1
            r12.f7635i = r2
        L_0x0056:
            r8.set(r11, r10)
            int r10 = r12.f7635i
            if (r10 <= 0) goto L_0x0061
            r8.set(r9, r12)
            goto L_0x0069
        L_0x0061:
            r8.remove(r9)
            androidx.recyclerview.widget.x$a r10 = r7.f8090a
            r10.mo36021a(r12)
        L_0x0069:
            if (r0 == 0) goto L_0x006e
            r8.add(r9, r0)
        L_0x006e:
            if (r3 == 0) goto L_0x0073
            r8.add(r9, r3)
        L_0x0073:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.OpReorderer.m36024b(java.util.List, int, androidx.recyclerview.widget.a$b, int, androidx.recyclerview.widget.a$b):void");
    }

    /* renamed from: b */
    private int m36025b(List<AdapterHelper.C0968b> list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).f7632f != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }
}
