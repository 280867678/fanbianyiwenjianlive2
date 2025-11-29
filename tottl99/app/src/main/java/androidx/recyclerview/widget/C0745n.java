package androidx.recyclerview.widget;

import androidx.recyclerview.widget.C0698a;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.recyclerview.widget.n */
/* loaded from: classes.dex */
public class C0745n {

    /* renamed from: a */
    final AbstractC0746a f3845a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.n$a */
    /* loaded from: classes.dex */
    public interface AbstractC0746a {
        /* renamed from: a */
        void mo4359a(C0698a.C0700b c0700b);

        /* renamed from: b */
        C0698a.C0700b mo4360b(int i, int i2, int i3, Object obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0745n(AbstractC0746a abstractC0746a) {
        this.f3845a = abstractC0746a;
    }

    /* renamed from: a */
    private int m4303a(List<C0698a.C0700b> list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).f3675a != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }

    /* renamed from: c */
    private void m4304c(List<C0698a.C0700b> list, int i, C0698a.C0700b c0700b, int i2, C0698a.C0700b c0700b2) {
        int i3 = c0700b.f3678d;
        int i4 = c0700b2.f3676b;
        int i5 = i3 < i4 ? -1 : 0;
        int i6 = c0700b.f3676b;
        if (i6 < i4) {
            i5++;
        }
        if (i4 <= i6) {
            c0700b.f3676b = i6 + c0700b2.f3678d;
        }
        int i7 = c0700b2.f3676b;
        if (i7 <= i3) {
            c0700b.f3678d = i3 + c0700b2.f3678d;
        }
        c0700b2.f3676b = i7 + i5;
        list.set(i, c0700b2);
        list.set(i2, c0700b);
    }

    /* renamed from: d */
    private void m4305d(List<C0698a.C0700b> list, int i, int i2) {
        C0698a.C0700b c0700b = list.get(i);
        C0698a.C0700b c0700b2 = list.get(i2);
        int i3 = c0700b2.f3675a;
        if (i3 == 1) {
            m4304c(list, i, c0700b, i2, c0700b2);
        } else if (i3 == 2) {
            mo4530e(list, i, c0700b, i2, c0700b2);
        } else if (i3 != 4) {
        } else {
            mo4531f(list, i, c0700b, i2, c0700b2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo4529b(List<C0698a.C0700b> list) {
        while (true) {
            int m4303a = m4303a(list);
            if (m4303a != -1) {
                m4305d(list, m4303a, m4303a + 1);
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x009d, code lost:
        if (r0 > r14.f3676b) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c9, code lost:
        r12.f3678d = r0 - r14.f3678d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c7, code lost:
        if (r0 >= r14.f3676b) goto L39;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void mo4530e(List<C0698a.C0700b> list, int i, C0698a.C0700b c0700b, int i2, C0698a.C0700b c0700b2) {
        boolean z;
        int i3;
        int i4 = c0700b.f3676b;
        int i5 = c0700b.f3678d;
        boolean z2 = false;
        int i6 = c0700b2.f3676b;
        if (i4 < i5) {
            if (i6 == i4 && c0700b2.f3678d == i5 - i4) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
        } else if (i6 == i5 + 1 && c0700b2.f3678d == i4 - i5) {
            z = true;
            z2 = true;
        } else {
            z = true;
        }
        int i7 = c0700b2.f3676b;
        if (i5 < i7) {
            c0700b2.f3676b = i7 - 1;
        } else {
            int i8 = c0700b2.f3678d;
            if (i5 < i7 + i8) {
                c0700b2.f3678d = i8 - 1;
                c0700b.f3675a = 2;
                c0700b.f3678d = 1;
                if (c0700b2.f3678d != 0) {
                    return;
                }
                list.remove(i2);
                this.f3845a.mo4359a(c0700b2);
                return;
            }
        }
        int i9 = c0700b.f3676b;
        int i10 = c0700b2.f3676b;
        C0698a.C0700b c0700b3 = null;
        if (i9 <= i10) {
            c0700b2.f3676b = i10 + 1;
        } else {
            int i11 = c0700b2.f3678d;
            if (i9 < i10 + i11) {
                c0700b3 = this.f3845a.mo4360b(2, i9 + 1, (i10 + i11) - i9, null);
                c0700b2.f3678d = c0700b.f3676b - c0700b2.f3676b;
            }
        }
        if (z2) {
            list.set(i, c0700b2);
            list.remove(i2);
            this.f3845a.mo4359a(c0700b);
            return;
        }
        if (z) {
            if (c0700b3 != null) {
                int i12 = c0700b.f3676b;
                if (i12 > c0700b3.f3676b) {
                    c0700b.f3676b = i12 - c0700b3.f3678d;
                }
                int i13 = c0700b.f3678d;
                if (i13 > c0700b3.f3676b) {
                    c0700b.f3678d = i13 - c0700b3.f3678d;
                }
            }
            int i14 = c0700b.f3676b;
            if (i14 > c0700b2.f3676b) {
                c0700b.f3676b = i14 - c0700b2.f3678d;
            }
            i3 = c0700b.f3678d;
        } else {
            if (c0700b3 != null) {
                int i15 = c0700b.f3676b;
                if (i15 >= c0700b3.f3676b) {
                    c0700b.f3676b = i15 - c0700b3.f3678d;
                }
                int i16 = c0700b.f3678d;
                if (i16 >= c0700b3.f3676b) {
                    c0700b.f3678d = i16 - c0700b3.f3678d;
                }
            }
            int i17 = c0700b.f3676b;
            if (i17 >= c0700b2.f3676b) {
                c0700b.f3676b = i17 - c0700b2.f3678d;
            }
            i3 = c0700b.f3678d;
        }
        list.set(i, c0700b2);
        if (c0700b.f3676b != c0700b.f3678d) {
            list.set(i2, c0700b);
        } else {
            list.remove(i2);
        }
        if (c0700b3 == null) {
            return;
        }
        list.add(i, c0700b3);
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
    void mo4531f(List<C0698a.C0700b> list, int i, C0698a.C0700b c0700b, int i2, C0698a.C0700b c0700b2) {
        C0698a.C0700b mo4360b;
        int i3;
        int i4;
        int i5 = c0700b.f3678d;
        int i6 = c0700b2.f3676b;
        C0698a.C0700b c0700b3 = null;
        if (i5 < i6) {
            c0700b2.f3676b = i6 - 1;
        } else {
            int i7 = c0700b2.f3678d;
            if (i5 < i6 + i7) {
                c0700b2.f3678d = i7 - 1;
                mo4360b = this.f3845a.mo4360b(4, c0700b.f3676b, 1, c0700b2.f3677c);
                i3 = c0700b.f3676b;
                i4 = c0700b2.f3676b;
                if (i3 > i4) {
                    c0700b2.f3676b = i4 + 1;
                } else {
                    int i8 = c0700b2.f3678d;
                    if (i3 < i4 + i8) {
                        int i9 = (i4 + i8) - i3;
                        c0700b3 = this.f3845a.mo4360b(4, i3 + 1, i9, c0700b2.f3677c);
                        c0700b2.f3678d -= i9;
                    }
                }
                list.set(i2, c0700b);
                if (c0700b2.f3678d <= 0) {
                    list.set(i, c0700b2);
                } else {
                    list.remove(i);
                    this.f3845a.mo4359a(c0700b2);
                }
                if (mo4360b != null) {
                    list.add(i, mo4360b);
                }
                if (c0700b3 != null) {
                    return;
                }
                list.add(i, c0700b3);
                return;
            }
        }
        mo4360b = null;
        i3 = c0700b.f3676b;
        i4 = c0700b2.f3676b;
        if (i3 > i4) {
        }
        list.set(i2, c0700b);
        if (c0700b2.f3678d <= 0) {
        }
        if (mo4360b != null) {
        }
        if (c0700b3 != null) {
        }
    }
}
