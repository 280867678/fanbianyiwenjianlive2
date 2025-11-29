package androidx.recyclerview.widget;

import androidx.recyclerview.widget.AdapterHelper;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.v */
/* loaded from: classes.dex */
class OpReorderer {

    /* renamed from: a */
    final AbstractC0905a f6796a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OpReorderer.java */
    /* renamed from: androidx.recyclerview.widget.v$a */
    /* loaded from: classes.dex */
    public interface AbstractC0905a {
        /* renamed from: a */
        AdapterHelper.C0841b mo31986a(int i, int i2, int i3, Object obj);

        /* renamed from: a */
        void mo31985a(AdapterHelper.C0841b bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public OpReorderer(AbstractC0905a aVar) {
        this.f6796a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m31992a(List<AdapterHelper.C0841b> list) {
        while (true) {
            int b = m31989b(list);
            if (b != -1) {
                m31991a(list, b, b + 1);
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    private void m31991a(List<AdapterHelper.C0841b> list, int i, int i2) {
        AdapterHelper.C0841b bVar = list.get(i);
        AdapterHelper.C0841b bVar2 = list.get(i2);
        int i3 = bVar2.f6366f;
        if (i3 != 4) {
            switch (i3) {
                case 1:
                    m31987c(list, i, bVar, i2, bVar2);
                    return;
                case 2:
                    m31990a(list, i, bVar, i2, bVar2);
                    return;
                default:
                    return;
            }
        } else {
            m31988b(list, i, bVar, i2, bVar2);
        }
    }

    /* renamed from: a */
    void m31990a(List<AdapterHelper.C0841b> list, int i, AdapterHelper.C0841b bVar, int i2, AdapterHelper.C0841b bVar2) {
        boolean z;
        boolean z2 = false;
        if (bVar.f6367g < bVar.f6369i) {
            if (bVar2.f6367g == bVar.f6367g && bVar2.f6369i == bVar.f6369i - bVar.f6367g) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
        } else if (bVar2.f6367g == bVar.f6369i + 1 && bVar2.f6369i == bVar.f6367g - bVar.f6369i) {
            z = true;
            z2 = true;
        } else {
            z = true;
        }
        if (bVar.f6369i < bVar2.f6367g) {
            bVar2.f6367g--;
        } else if (bVar.f6369i < bVar2.f6367g + bVar2.f6369i) {
            bVar2.f6369i--;
            bVar.f6366f = 2;
            bVar.f6369i = 1;
            if (bVar2.f6369i == 0) {
                list.remove(i2);
                this.f6796a.mo31985a(bVar2);
                return;
            }
            return;
        }
        AdapterHelper.C0841b bVar3 = null;
        if (bVar.f6367g <= bVar2.f6367g) {
            bVar2.f6367g++;
        } else if (bVar.f6367g < bVar2.f6367g + bVar2.f6369i) {
            bVar3 = this.f6796a.mo31986a(2, bVar.f6367g + 1, (bVar2.f6367g + bVar2.f6369i) - bVar.f6367g, null);
            bVar2.f6369i = bVar.f6367g - bVar2.f6367g;
        }
        if (z2) {
            list.set(i, bVar2);
            list.remove(i2);
            this.f6796a.mo31985a(bVar);
            return;
        }
        if (z) {
            if (bVar3 != null) {
                if (bVar.f6367g > bVar3.f6367g) {
                    bVar.f6367g -= bVar3.f6369i;
                }
                if (bVar.f6369i > bVar3.f6367g) {
                    bVar.f6369i -= bVar3.f6369i;
                }
            }
            if (bVar.f6367g > bVar2.f6367g) {
                bVar.f6367g -= bVar2.f6369i;
            }
            if (bVar.f6369i > bVar2.f6367g) {
                bVar.f6369i -= bVar2.f6369i;
            }
        } else {
            if (bVar3 != null) {
                if (bVar.f6367g >= bVar3.f6367g) {
                    bVar.f6367g -= bVar3.f6369i;
                }
                if (bVar.f6369i >= bVar3.f6367g) {
                    bVar.f6369i -= bVar3.f6369i;
                }
            }
            if (bVar.f6367g >= bVar2.f6367g) {
                bVar.f6367g -= bVar2.f6369i;
            }
            if (bVar.f6369i >= bVar2.f6367g) {
                bVar.f6369i -= bVar2.f6369i;
            }
        }
        list.set(i, bVar2);
        if (bVar.f6367g != bVar.f6369i) {
            list.set(i2, bVar);
        } else {
            list.remove(i2);
        }
        if (bVar3 != null) {
            list.add(i, bVar3);
        }
    }

    /* renamed from: c */
    private void m31987c(List<AdapterHelper.C0841b> list, int i, AdapterHelper.C0841b bVar, int i2, AdapterHelper.C0841b bVar2) {
        int i3 = bVar.f6369i < bVar2.f6367g ? -1 : 0;
        if (bVar.f6367g < bVar2.f6367g) {
            i3++;
        }
        if (bVar2.f6367g <= bVar.f6367g) {
            bVar.f6367g += bVar2.f6369i;
        }
        if (bVar2.f6367g <= bVar.f6369i) {
            bVar.f6369i += bVar2.f6369i;
        }
        bVar2.f6367g += i3;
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
    void m31988b(java.util.List<androidx.recyclerview.widget.AdapterHelper.C0841b> r8, int r9, androidx.recyclerview.widget.AdapterHelper.C0841b r10, int r11, androidx.recyclerview.widget.AdapterHelper.C0841b r12) {
        /*
            r7 = this;
            int r0 = r10.f6369i
            int r1 = r12.f6367g
            r2 = 4
            r3 = 0
            r4 = 1
            if (r0 >= r1) goto L_0x000f
            int r0 = r12.f6367g
            int r0 = r0 - r4
            r12.f6367g = r0
            goto L_0x0028
        L_0x000f:
            int r0 = r10.f6369i
            int r1 = r12.f6367g
            int r5 = r12.f6369i
            int r1 = r1 + r5
            if (r0 >= r1) goto L_0x0028
            int r0 = r12.f6369i
            int r0 = r0 - r4
            r12.f6369i = r0
            androidx.recyclerview.widget.v$a r0 = r7.f6796a
            int r1 = r10.f6367g
            java.lang.Object r5 = r12.f6368h
            androidx.recyclerview.widget.a$b r0 = r0.mo31986a(r2, r1, r4, r5)
            goto L_0x0029
        L_0x0028:
            r0 = r3
        L_0x0029:
            int r1 = r10.f6367g
            int r5 = r12.f6367g
            if (r1 > r5) goto L_0x0035
            int r1 = r12.f6367g
            int r1 = r1 + r4
            r12.f6367g = r1
            goto L_0x0056
        L_0x0035:
            int r1 = r10.f6367g
            int r5 = r12.f6367g
            int r6 = r12.f6369i
            int r5 = r5 + r6
            if (r1 >= r5) goto L_0x0056
            int r1 = r12.f6367g
            int r3 = r12.f6369i
            int r1 = r1 + r3
            int r3 = r10.f6367g
            int r1 = r1 - r3
            androidx.recyclerview.widget.v$a r3 = r7.f6796a
            int r5 = r10.f6367g
            int r5 = r5 + r4
            java.lang.Object r4 = r12.f6368h
            androidx.recyclerview.widget.a$b r3 = r3.mo31986a(r2, r5, r1, r4)
            int r2 = r12.f6369i
            int r2 = r2 - r1
            r12.f6369i = r2
        L_0x0056:
            r8.set(r11, r10)
            int r10 = r12.f6369i
            if (r10 <= 0) goto L_0x0061
            r8.set(r9, r12)
            goto L_0x0069
        L_0x0061:
            r8.remove(r9)
            androidx.recyclerview.widget.v$a r10 = r7.f6796a
            r10.mo31985a(r12)
        L_0x0069:
            if (r0 == 0) goto L_0x006e
            r8.add(r9, r0)
        L_0x006e:
            if (r3 == 0) goto L_0x0073
            r8.add(r9, r3)
        L_0x0073:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.OpReorderer.m31988b(java.util.List, int, androidx.recyclerview.widget.a$b, int, androidx.recyclerview.widget.a$b):void");
    }

    /* renamed from: b */
    private int m31989b(List<AdapterHelper.C0841b> list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).f6366f != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }
}
