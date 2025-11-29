package tencent.p180f1;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import tencent.p180f1.OpReorderer;
import tencent.p427n0.C3330d;
import tencent.p427n0.Pools;

/* renamed from: tencent.f1.a */
/* loaded from: classes.dex */
public class AdapterHelper implements OpReorderer.AbstractC1817a {

    /* renamed from: d */
    public final AbstractC1796a f8607d;

    /* renamed from: a */
    public Pools<C1797b> f8604a = new C3330d(30);

    /* renamed from: b */
    public final ArrayList<C1797b> f8605b = new ArrayList<>();

    /* renamed from: c */
    public final ArrayList<C1797b> f8606c = new ArrayList<>();

    /* renamed from: f */
    public int f8609f = 0;

    /* renamed from: e */
    public final OpReorderer f8608e = new OpReorderer(this);

    /* compiled from: AdapterHelper.java */
    /* renamed from: tencent.f1.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC1796a {
    }

    /* compiled from: AdapterHelper.java */
    /* renamed from: tencent.f1.a$b */
    /* loaded from: classes.dex */
    public static class C1797b {

        /* renamed from: a */
        public int f8610a;

        /* renamed from: b */
        public int f8611b;

        /* renamed from: c */
        public Object f8612c;

        /* renamed from: d */
        public int f8613d;

        public C1797b(int i, int i2, int i3, Object obj) {
            this.f8610a = i;
            this.f8611b = i2;
            this.f8613d = i3;
            this.f8612c = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C1797b.class != obj.getClass()) {
                return false;
            }
            C1797b bVar = (C1797b) obj;
            int i = this.f8610a;
            if (i != bVar.f8610a) {
                return false;
            }
            if (i == 8 && Math.abs(this.f8613d - this.f8611b) == 1 && this.f8613d == bVar.f8611b && this.f8611b == bVar.f8613d) {
                return true;
            }
            if (this.f8613d != bVar.f8613d || this.f8611b != bVar.f8611b) {
                return false;
            }
            Object obj2 = this.f8612c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f8612c)) {
                    return false;
                }
            } else if (bVar.f8612c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f8610a * 31) + this.f8611b) * 31) + this.f8613d;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append("[");
            int i = this.f8610a;
            sb.append(i != 1 ? i != 2 ? i != 4 ? i != 8 ? "??" : "mv" : "up" : "rm" : "add");
            sb.append(",s:");
            sb.append(this.f8611b);
            sb.append("c:");
            sb.append(this.f8613d);
            sb.append(",p:");
            sb.append(this.f8612c);
            sb.append("]");
            return sb.toString();
        }
    }

    public AdapterHelper(AbstractC1796a aVar) {
        this.f8607d = aVar;
    }

    /* renamed from: a */
    public final boolean m8848a(int i) {
        int size = this.f8606c.size();
        for (int i2 = 0; i2 < size; i2++) {
            C1797b bVar = this.f8606c.get(i2);
            int i3 = bVar.f8610a;
            if (i3 == 8) {
                if (m8843f(bVar.f8613d, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = bVar.f8611b;
                int i5 = bVar.f8613d + i4;
                while (i4 < i5) {
                    if (m8843f(i4, i2 + 1) == i) {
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

    /* renamed from: b */
    public void m8847b() {
        int size = this.f8606c.size();
        for (int i = 0; i < size; i++) {
            ((RecyclerView.C0157f) this.f8607d).m12239a(this.f8606c.get(i));
        }
        m8837l(this.f8606c);
        this.f8609f = 0;
    }

    /* renamed from: c */
    public void m8846c() {
        m8847b();
        int size = this.f8605b.size();
        for (int i = 0; i < size; i++) {
            C1797b bVar = this.f8605b.get(i);
            int i2 = bVar.f8610a;
            if (i2 == 1) {
                ((RecyclerView.C0157f) this.f8607d).m12239a(bVar);
                RecyclerView.C0157f fVar = (RecyclerView.C0157f) this.f8607d;
                RecyclerView.this.offsetPositionRecordsForInsert(bVar.f8611b, bVar.f8613d);
                RecyclerView.this.mItemsAddedOrRemoved = true;
            } else if (i2 == 2) {
                ((RecyclerView.C0157f) this.f8607d).m12239a(bVar);
                AbstractC1796a aVar = this.f8607d;
                int i3 = bVar.f8611b;
                int i4 = bVar.f8613d;
                RecyclerView.C0157f fVar2 = (RecyclerView.C0157f) aVar;
                RecyclerView.this.offsetPositionRecordsForRemove(i3, i4, true);
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.mItemsAddedOrRemoved = true;
                recyclerView.mState.f1012c += i4;
            } else if (i2 == 4) {
                ((RecyclerView.C0157f) this.f8607d).m12239a(bVar);
                ((RecyclerView.C0157f) this.f8607d).m12237c(bVar.f8611b, bVar.f8613d, bVar.f8612c);
            } else if (i2 == 8) {
                ((RecyclerView.C0157f) this.f8607d).m12239a(bVar);
                RecyclerView.C0157f fVar3 = (RecyclerView.C0157f) this.f8607d;
                RecyclerView.this.offsetPositionRecordsForMove(bVar.f8611b, bVar.f8613d);
                RecyclerView.this.mItemsAddedOrRemoved = true;
            }
        }
        m8837l(this.f8605b);
        this.f8609f = 0;
    }

    /* renamed from: d */
    public final void m8845d(C1797b bVar) {
        int i;
        int i2 = bVar.f8610a;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int m = m8836m(bVar.f8611b, i2);
        int i3 = bVar.f8611b;
        int i4 = bVar.f8610a;
        if (i4 == 2) {
            i = 0;
        } else if (i4 == 4) {
            i = 1;
        } else {
            throw new IllegalArgumentException("op should be remove or update." + bVar);
        }
        int i5 = 1;
        for (int i6 = 1; i6 < bVar.f8613d; i6++) {
            int m2 = m8836m((i * i6) + bVar.f8611b, bVar.f8610a);
            int i7 = bVar.f8610a;
            if (i7 == 2 ? m2 == m : i7 == 4 && m2 == m + 1) {
                i5++;
            } else {
                C1797b h = m8841h(i7, m, i5, bVar.f8612c);
                m8844e(h, i3);
                m8838k(h);
                if (bVar.f8610a == 4) {
                    i3 += i5;
                }
                i5 = 1;
                m = m2;
            }
        }
        Object obj = bVar.f8612c;
        m8838k(bVar);
        if (i5 > 0) {
            C1797b h2 = m8841h(bVar.f8610a, m, i5, obj);
            m8844e(h2, i3);
            m8838k(h2);
        }
    }

    /* renamed from: e */
    public void m8844e(C1797b bVar, int i) {
        ((RecyclerView.C0157f) this.f8607d).m12239a(bVar);
        int i2 = bVar.f8610a;
        if (i2 == 2) {
            AbstractC1796a aVar = this.f8607d;
            int i3 = bVar.f8613d;
            RecyclerView.C0157f fVar = (RecyclerView.C0157f) aVar;
            RecyclerView.this.offsetPositionRecordsForRemove(i, i3, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.mItemsAddedOrRemoved = true;
            recyclerView.mState.f1012c += i3;
        } else if (i2 == 4) {
            RecyclerView.C0157f fVar2 = (RecyclerView.C0157f) this.f8607d;
            RecyclerView.this.viewRangeUpdate(i, bVar.f8613d, bVar.f8612c);
            RecyclerView.this.mItemsChanged = true;
        } else {
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
    }

    /* renamed from: f */
    public int m8843f(int i, int i2) {
        int size = this.f8606c.size();
        while (i2 < size) {
            C1797b bVar = this.f8606c.get(i2);
            int i3 = bVar.f8610a;
            if (i3 == 8) {
                int i4 = bVar.f8611b;
                if (i4 == i) {
                    i = bVar.f8613d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (bVar.f8613d <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = bVar.f8611b;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = bVar.f8613d;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += bVar.f8613d;
                }
            }
            i2++;
        }
        return i;
    }

    /* renamed from: g */
    public boolean m8842g() {
        return this.f8605b.size() > 0;
    }

    /* renamed from: h */
    public C1797b m8841h(int i, int i2, int i3, Object obj) {
        C1797b b = this.f8604a.mo6910b();
        if (b == null) {
            return new C1797b(i, i2, i3, obj);
        }
        b.f8610a = i;
        b.f8611b = i2;
        b.f8613d = i3;
        b.f8612c = obj;
        return b;
    }

    /* renamed from: i */
    public final void m8840i(C1797b bVar) {
        this.f8606c.add(bVar);
        int i = bVar.f8610a;
        if (i == 1) {
            AbstractC1796a aVar = this.f8607d;
            RecyclerView.C0157f fVar = (RecyclerView.C0157f) aVar;
            RecyclerView.this.offsetPositionRecordsForInsert(bVar.f8611b, bVar.f8613d);
            RecyclerView.this.mItemsAddedOrRemoved = true;
        } else if (i == 2) {
            AbstractC1796a aVar2 = this.f8607d;
            RecyclerView.C0157f fVar2 = (RecyclerView.C0157f) aVar2;
            RecyclerView.this.offsetPositionRecordsForRemove(bVar.f8611b, bVar.f8613d, false);
            RecyclerView.this.mItemsAddedOrRemoved = true;
        } else if (i == 4) {
            ((RecyclerView.C0157f) this.f8607d).m12237c(bVar.f8611b, bVar.f8613d, bVar.f8612c);
        } else if (i == 8) {
            AbstractC1796a aVar3 = this.f8607d;
            RecyclerView.C0157f fVar3 = (RecyclerView.C0157f) aVar3;
            RecyclerView.this.offsetPositionRecordsForMove(bVar.f8611b, bVar.f8613d);
            RecyclerView.this.mItemsAddedOrRemoved = true;
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fe  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m8839j() {
        /*
            Method dump skipped, instructions count: 672
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p180f1.AdapterHelper.m8839j():void");
    }

    /* renamed from: k */
    public void m8838k(C1797b bVar) {
        bVar.f8612c = null;
        this.f8604a.mo6911a(bVar);
    }

    /* renamed from: l */
    public void m8837l(List<C1797b> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            m8838k(list.get(i));
        }
        list.clear();
    }

    /* renamed from: m */
    public final int m8836m(int i, int i2) {
        int i3;
        int i4;
        for (int size = this.f8606c.size() - 1; size >= 0; size--) {
            C1797b bVar = this.f8606c.get(size);
            int i5 = bVar.f8610a;
            if (i5 == 8) {
                int i6 = bVar.f8611b;
                int i7 = bVar.f8613d;
                if (i6 < i7) {
                    i4 = i6;
                    i3 = i7;
                } else {
                    i3 = i6;
                    i4 = i7;
                }
                if (i < i4 || i > i3) {
                    if (i < i6) {
                        if (i2 == 1) {
                            bVar.f8611b = i6 + 1;
                            bVar.f8613d = i7 + 1;
                        } else if (i2 == 2) {
                            bVar.f8611b = i6 - 1;
                            bVar.f8613d = i7 - 1;
                        }
                    }
                } else if (i4 == i6) {
                    if (i2 == 1) {
                        bVar.f8613d = i7 + 1;
                    } else if (i2 == 2) {
                        bVar.f8613d = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        bVar.f8611b = i6 + 1;
                    } else if (i2 == 2) {
                        bVar.f8611b = i6 - 1;
                    }
                    i--;
                }
            } else {
                int i8 = bVar.f8611b;
                if (i8 <= i) {
                    if (i5 == 1) {
                        i -= bVar.f8613d;
                    } else if (i5 == 2) {
                        i += bVar.f8613d;
                    }
                } else if (i2 == 1) {
                    bVar.f8611b = i8 + 1;
                } else if (i2 == 2) {
                    bVar.f8611b = i8 - 1;
                }
            }
        }
        for (int size2 = this.f8606c.size() - 1; size2 >= 0; size2--) {
            C1797b bVar2 = this.f8606c.get(size2);
            if (bVar2.f8610a == 8) {
                int i9 = bVar2.f8613d;
                if (i9 == bVar2.f8611b || i9 < 0) {
                    this.f8606c.remove(size2);
                    m8838k(bVar2);
                }
            } else if (bVar2.f8613d <= 0) {
                this.f8606c.remove(size2);
                m8838k(bVar2);
            }
        }
        return i;
    }
}
