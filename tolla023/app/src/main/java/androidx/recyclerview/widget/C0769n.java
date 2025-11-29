package androidx.recyclerview.widget;

import androidx.recyclerview.widget.C0715a;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.recyclerview.widget.n */
/* loaded from: classes.dex */
public class C0769n {

    /* renamed from: a */
    final AbstractC0770a f3896a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.n$a */
    /* loaded from: classes.dex */
    public interface AbstractC0770a {
        /* renamed from: a */
        void mo24157a(C0715a.C0717b c0717b);

        /* renamed from: b */
        C0715a.C0717b mo24156b(int i, int i2, int i3, Object obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0769n(AbstractC0770a abstractC0770a) {
        this.f3896a = abstractC0770a;
    }

    /* renamed from: a */
    private int m24163a(List<C0715a.C0717b> list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).f3678a != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }

    /* renamed from: c */
    private void m24161c(List<C0715a.C0717b> list, int i, C0715a.C0717b c0717b, int i2, C0715a.C0717b c0717b2) {
        int i3 = c0717b.f3681d;
        int i4 = c0717b2.f3679b;
        int i5 = i3 < i4 ? -1 : 0;
        int i6 = c0717b.f3679b;
        if (i6 < i4) {
            i5++;
        }
        if (i4 <= i6) {
            c0717b.f3679b = i6 + c0717b2.f3681d;
        }
        int i7 = c0717b2.f3679b;
        if (i7 <= i3) {
            c0717b.f3681d = i3 + c0717b2.f3681d;
        }
        c0717b2.f3679b = i7 + i5;
        list.set(i, c0717b2);
        list.set(i2, c0717b);
    }

    /* renamed from: d */
    private void m24160d(List<C0715a.C0717b> list, int i, int i2) {
        C0715a.C0717b c0717b = list.get(i);
        C0715a.C0717b c0717b2 = list.get(i2);
        int i3 = c0717b2.f3678a;
        if (i3 == 1) {
            m24161c(list, i, c0717b, i2, c0717b2);
        } else if (i3 == 2) {
            m24159e(list, i, c0717b, i2, c0717b2);
        } else if (i3 != 4) {
        } else {
            m24158f(list, i, c0717b, i2, c0717b2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m24162b(List<C0715a.C0717b> list) {
        while (true) {
            int m24163a = m24163a(list);
            if (m24163a != -1) {
                m24160d(list, m24163a, m24163a + 1);
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x009d, code lost:
        if (r0 > r14.f3679b) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c9, code lost:
        r12.f3681d = r0 - r14.f3681d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c7, code lost:
        if (r0 >= r14.f3679b) goto L39;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void m24159e(List<C0715a.C0717b> list, int i, C0715a.C0717b c0717b, int i2, C0715a.C0717b c0717b2) {
        boolean z;
        int i3;
        int i4 = c0717b.f3679b;
        int i5 = c0717b.f3681d;
        boolean z2 = false;
        int i6 = c0717b2.f3679b;
        if (i4 < i5) {
            if (i6 == i4 && c0717b2.f3681d == i5 - i4) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
        } else if (i6 == i5 + 1 && c0717b2.f3681d == i4 - i5) {
            z = true;
            z2 = true;
        } else {
            z = true;
        }
        int i7 = c0717b2.f3679b;
        if (i5 < i7) {
            c0717b2.f3679b = i7 - 1;
        } else {
            int i8 = c0717b2.f3681d;
            if (i5 < i7 + i8) {
                c0717b2.f3681d = i8 - 1;
                c0717b.f3678a = 2;
                c0717b.f3681d = 1;
                if (c0717b2.f3681d != 0) {
                    return;
                }
                list.remove(i2);
                this.f3896a.mo24157a(c0717b2);
                return;
            }
        }
        int i9 = c0717b.f3679b;
        int i10 = c0717b2.f3679b;
        C0715a.C0717b c0717b3 = null;
        if (i9 <= i10) {
            c0717b2.f3679b = i10 + 1;
        } else {
            int i11 = c0717b2.f3681d;
            if (i9 < i10 + i11) {
                c0717b3 = this.f3896a.mo24156b(2, i9 + 1, (i10 + i11) - i9, null);
                c0717b2.f3681d = c0717b.f3679b - c0717b2.f3679b;
            }
        }
        if (z2) {
            list.set(i, c0717b2);
            list.remove(i2);
            this.f3896a.mo24157a(c0717b);
            return;
        }
        if (z) {
            if (c0717b3 != null) {
                int i12 = c0717b.f3679b;
                if (i12 > c0717b3.f3679b) {
                    c0717b.f3679b = i12 - c0717b3.f3681d;
                }
                int i13 = c0717b.f3681d;
                if (i13 > c0717b3.f3679b) {
                    c0717b.f3681d = i13 - c0717b3.f3681d;
                }
            }
            int i14 = c0717b.f3679b;
            if (i14 > c0717b2.f3679b) {
                c0717b.f3679b = i14 - c0717b2.f3681d;
            }
            i3 = c0717b.f3681d;
        } else {
            if (c0717b3 != null) {
                int i15 = c0717b.f3679b;
                if (i15 >= c0717b3.f3679b) {
                    c0717b.f3679b = i15 - c0717b3.f3681d;
                }
                int i16 = c0717b.f3681d;
                if (i16 >= c0717b3.f3679b) {
                    c0717b.f3681d = i16 - c0717b3.f3681d;
                }
            }
            int i17 = c0717b.f3679b;
            if (i17 >= c0717b2.f3679b) {
                c0717b.f3679b = i17 - c0717b2.f3681d;
            }
            i3 = c0717b.f3681d;
        }
        list.set(i, c0717b2);
        if (c0717b.f3679b != c0717b.f3681d) {
            list.set(i2, c0717b);
        } else {
            list.remove(i2);
        }
        if (c0717b3 == null) {
            return;
        }
        list.add(i, c0717b3);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void m24158f(List<C0715a.C0717b> list, int i, C0715a.C0717b c0717b, int i2, C0715a.C0717b c0717b2) {
        C0715a.C0717b mo24156b;
        int i3;
        int i4;
        int i5 = c0717b.f3681d;
        int i6 = c0717b2.f3679b;
        C0715a.C0717b c0717b3 = null;
        if (i5 < i6) {
            c0717b2.f3679b = i6 - 1;
        } else {
            int i7 = c0717b2.f3681d;
            if (i5 < i6 + i7) {
                c0717b2.f3681d = i7 - 1;
                mo24156b = this.f3896a.mo24156b(4, c0717b.f3679b, 1, c0717b2.f3680c);
                i3 = c0717b.f3679b;
                i4 = c0717b2.f3679b;
                if (i3 > i4) {
                    c0717b2.f3679b = i4 + 1;
                } else {
                    int i8 = c0717b2.f3681d;
                    if (i3 < i4 + i8) {
                        int i9 = (i4 + i8) - i3;
                        c0717b3 = this.f3896a.mo24156b(4, i3 + 1, i9, c0717b2.f3680c);
                        c0717b2.f3681d -= i9;
                    }
                }
                list.set(i2, c0717b);
                if (c0717b2.f3681d <= 0) {
                    list.set(i, c0717b2);
                } else {
                    list.remove(i);
                    this.f3896a.mo24157a(c0717b2);
                }
                if (mo24156b != null) {
                    list.add(i, mo24156b);
                }
                if (c0717b3 != null) {
                    return;
                }
                list.add(i, c0717b3);
                return;
            }
        }
        mo24156b = null;
        i3 = c0717b.f3679b;
        i4 = c0717b2.f3679b;
        if (i3 > i4) {
        }
        list.set(i2, c0717b);
        if (c0717b2.f3681d <= 0) {
        }
        if (mo24156b != null) {
        }
        if (c0717b3 != null) {
        }
    }
}
