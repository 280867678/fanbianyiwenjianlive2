package a.r.c;

import a.h.i.c;
import a.r.c.q;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class a implements q.a {

    /* renamed from: d  reason: collision with root package name */
    public final AbstractC0027a f1251d;

    /* renamed from: a  reason: collision with root package name */
    public c<b> f1248a = new c<>(30);

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList<b> f1249b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList<b> f1250c = new ArrayList<>();

    /* renamed from: e  reason: collision with root package name */
    public final q f1252e = new q(this);

    /* renamed from: a.r.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0027a {
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f1253a;

        /* renamed from: b  reason: collision with root package name */
        public int f1254b;

        /* renamed from: c  reason: collision with root package name */
        public Object f1255c;

        /* renamed from: d  reason: collision with root package name */
        public int f1256d;

        public b(int i, int i2, int i3, Object obj) {
            this.f1253a = i;
            this.f1254b = i2;
            this.f1256d = i3;
            this.f1255c = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            int i = this.f1253a;
            if (i != bVar.f1253a) {
                return false;
            }
            if (i == 8 && Math.abs(this.f1256d - this.f1254b) == 1 && this.f1256d == bVar.f1254b && this.f1254b == bVar.f1256d) {
                return true;
            }
            if (this.f1256d != bVar.f1256d || this.f1254b != bVar.f1254b) {
                return false;
            }
            Object obj2 = this.f1255c;
            Object obj3 = bVar.f1255c;
            if (obj2 != null) {
                if (!obj2.equals(obj3)) {
                    return false;
                }
            } else if (obj3 != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f1253a * 31) + this.f1254b) * 31) + this.f1256d;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append("[");
            int i = this.f1253a;
            sb.append(i != 1 ? i != 2 ? i != 4 ? i != 8 ? "??" : "mv" : "up" : "rm" : "add");
            sb.append(",s:");
            sb.append(this.f1254b);
            sb.append("c:");
            sb.append(this.f1256d);
            sb.append(",p:");
            sb.append(this.f1255c);
            sb.append("]");
            return sb.toString();
        }
    }

    public a(AbstractC0027a aVar) {
        this.f1251d = aVar;
    }

    public final boolean a(int i) {
        int size = this.f1250c.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.f1250c.get(i2);
            int i3 = bVar.f1253a;
            if (i3 == 8) {
                if (f(bVar.f1256d, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = bVar.f1254b;
                int i5 = bVar.f1256d + i4;
                while (i4 < i5) {
                    if (f(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
                continue;
            } else {
                continue;
            }
        }
        return false;
    }

    public void b() {
        int size = this.f1250c.size();
        for (int i = 0; i < size; i++) {
            ((v) this.f1251d).a(this.f1250c.get(i));
        }
        l(this.f1250c);
    }

    public void c() {
        b();
        int size = this.f1249b.size();
        for (int i = 0; i < size; i++) {
            b bVar = this.f1249b.get(i);
            int i2 = bVar.f1253a;
            if (i2 == 1) {
                ((v) this.f1251d).a(bVar);
                ((v) this.f1251d).d(bVar.f1254b, bVar.f1256d);
            } else if (i2 == 2) {
                ((v) this.f1251d).a(bVar);
                AbstractC0027a aVar = this.f1251d;
                int i3 = bVar.f1254b;
                int i4 = bVar.f1256d;
                v vVar = (v) aVar;
                vVar.f1355a.R(i3, i4, true);
                RecyclerView recyclerView = vVar.f1355a;
                recyclerView.i0 = true;
                recyclerView.f0.f1893c += i4;
            } else if (i2 == 4) {
                ((v) this.f1251d).a(bVar);
                ((v) this.f1251d).c(bVar.f1254b, bVar.f1256d, bVar.f1255c);
            } else if (i2 == 8) {
                ((v) this.f1251d).a(bVar);
                ((v) this.f1251d).e(bVar.f1254b, bVar.f1256d);
            }
        }
        l(this.f1249b);
    }

    public final void d(b bVar) {
        int i;
        int i2 = bVar.f1253a;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int m = m(bVar.f1254b, i2);
        int i3 = bVar.f1254b;
        int i4 = bVar.f1253a;
        if (i4 == 2) {
            i = 0;
        } else if (i4 == 4) {
            i = 1;
        } else {
            throw new IllegalArgumentException("op should be remove or update." + bVar);
        }
        int i5 = 1;
        for (int i6 = 1; i6 < bVar.f1256d; i6++) {
            int m2 = m((i * i6) + bVar.f1254b, bVar.f1253a);
            int i7 = bVar.f1253a;
            if (i7 == 2 ? m2 == m : i7 == 4 && m2 == m + 1) {
                i5++;
            } else {
                b h = h(i7, m, i5, bVar.f1255c);
                e(h, i3);
                k(h);
                if (bVar.f1253a == 4) {
                    i3 += i5;
                }
                m = m2;
                i5 = 1;
            }
        }
        Object obj = bVar.f1255c;
        k(bVar);
        if (i5 > 0) {
            b h2 = h(bVar.f1253a, m, i5, obj);
            e(h2, i3);
            k(h2);
        }
    }

    public void e(b bVar, int i) {
        ((v) this.f1251d).a(bVar);
        int i2 = bVar.f1253a;
        if (i2 == 2) {
            AbstractC0027a aVar = this.f1251d;
            int i3 = bVar.f1256d;
            v vVar = (v) aVar;
            vVar.f1355a.R(i, i3, true);
            RecyclerView recyclerView = vVar.f1355a;
            recyclerView.i0 = true;
            recyclerView.f0.f1893c += i3;
        } else if (i2 == 4) {
            ((v) this.f1251d).c(i, bVar.f1256d, bVar.f1255c);
        } else {
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
    }

    public int f(int i, int i2) {
        int size = this.f1250c.size();
        while (i2 < size) {
            b bVar = this.f1250c.get(i2);
            int i3 = bVar.f1253a;
            if (i3 == 8) {
                int i4 = bVar.f1254b;
                if (i4 == i) {
                    i = bVar.f1256d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (bVar.f1256d <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = bVar.f1254b;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = bVar.f1256d;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += bVar.f1256d;
                }
            }
            i2++;
        }
        return i;
    }

    public boolean g() {
        return this.f1249b.size() > 0;
    }

    public b h(int i, int i2, int i3, Object obj) {
        b a2 = this.f1248a.a();
        if (a2 == null) {
            return new b(i, i2, i3, obj);
        }
        a2.f1253a = i;
        a2.f1254b = i2;
        a2.f1256d = i3;
        a2.f1255c = obj;
        return a2;
    }

    public final void i(b bVar) {
        this.f1250c.add(bVar);
        int i = bVar.f1253a;
        if (i == 1) {
            ((v) this.f1251d).d(bVar.f1254b, bVar.f1256d);
        } else if (i == 2) {
            AbstractC0027a aVar = this.f1251d;
            v vVar = (v) aVar;
            vVar.f1355a.R(bVar.f1254b, bVar.f1256d, false);
            vVar.f1355a.i0 = true;
        } else if (i == 4) {
            ((v) this.f1251d).c(bVar.f1254b, bVar.f1256d, bVar.f1255c);
        } else if (i == 8) {
            ((v) this.f1251d).e(bVar.f1254b, bVar.f1256d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x014c, code lost:
        if (r4 > r12.f1254b) goto L_0x0178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0176, code lost:
        if (r4 >= r12.f1254b) goto L_0x0178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0178, code lost:
        r11.f1256d = r4 - r12.f1256d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x017d, code lost:
        r2.set(r3, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0184, code lost:
        if (r11.f1254b == r11.f1256d) goto L_0x018a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0186, code lost:
        r2.set(r7, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x018a, code lost:
        r2.remove(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x018d, code lost:
        if (r6 == null) goto L_0x0009;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x018f, code lost:
        r2.add(r3, r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:172:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j() {
        /*
            Method dump skipped, instructions count: 662
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.r.c.a.j():void");
    }

    public void k(b bVar) {
        bVar.f1255c = null;
        this.f1248a.b(bVar);
    }

    public void l(List<b> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            k(list.get(i));
        }
        list.clear();
    }

    public final int m(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        for (int size = this.f1250c.size() - 1; size >= 0; size--) {
            b bVar = this.f1250c.get(size);
            int i9 = bVar.f1253a;
            if (i9 == 8) {
                int i10 = bVar.f1254b;
                int i11 = bVar.f1256d;
                if (i10 < i11) {
                    i5 = i10;
                    i4 = i11;
                } else {
                    i4 = i10;
                    i5 = i11;
                }
                if (i < i5 || i > i4) {
                    if (i < i10) {
                        if (i2 == 1) {
                            bVar.f1254b = i10 + 1;
                            i6 = i11 + 1;
                        } else if (i2 == 2) {
                            bVar.f1254b = i10 - 1;
                            i6 = i11 - 1;
                        }
                        bVar.f1256d = i6;
                    }
                } else if (i5 == i10) {
                    if (i2 == 1) {
                        i8 = i11 + 1;
                    } else {
                        if (i2 == 2) {
                            i8 = i11 - 1;
                        }
                        i++;
                    }
                    bVar.f1256d = i8;
                    i++;
                } else {
                    if (i2 == 1) {
                        i7 = i10 + 1;
                    } else {
                        if (i2 == 2) {
                            i7 = i10 - 1;
                        }
                        i--;
                    }
                    bVar.f1254b = i7;
                    i--;
                }
            } else {
                int i12 = bVar.f1254b;
                if (i12 > i) {
                    if (i2 == 1) {
                        i3 = i12 + 1;
                    } else if (i2 == 2) {
                        i3 = i12 - 1;
                    }
                    bVar.f1254b = i3;
                } else if (i9 == 1) {
                    i -= bVar.f1256d;
                } else if (i9 == 2) {
                    i += bVar.f1256d;
                }
            }
        }
        for (int size2 = this.f1250c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f1250c.get(size2);
            if (bVar2.f1253a == 8) {
                int i13 = bVar2.f1256d;
                if (i13 != bVar2.f1254b && i13 >= 0) {
                }
                this.f1250c.remove(size2);
                k(bVar2);
            } else {
                if (bVar2.f1256d > 0) {
                }
                this.f1250c.remove(size2);
                k(bVar2);
            }
        }
        return i;
    }
}
