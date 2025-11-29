package e.t.a.h.f.k.x.h;

import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.widget.pickView.view.WheelView;
import com.slzhibo.library.utils.ConstantUtils;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

/* compiled from: WheelTime.java */
/* loaded from: classes2.dex */
public class e {
    public static DateFormat t = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: a  reason: collision with root package name */
    public View f13722a;

    /* renamed from: b  reason: collision with root package name */
    public WheelView f13723b;

    /* renamed from: c  reason: collision with root package name */
    public WheelView f13724c;

    /* renamed from: d  reason: collision with root package name */
    public WheelView f13725d;

    /* renamed from: e  reason: collision with root package name */
    public WheelView f13726e;

    /* renamed from: f  reason: collision with root package name */
    public WheelView f13727f;

    /* renamed from: g  reason: collision with root package name */
    public WheelView f13728g;

    /* renamed from: h  reason: collision with root package name */
    public int f13729h;

    /* renamed from: i  reason: collision with root package name */
    public boolean[] f13730i;
    public int p;
    public int q;
    public e.t.a.h.f.k.x.d.c s;
    public int j = 1900;
    public int k = 2100;
    public int l = 1;
    public int m = 12;
    public int n = 1;
    public int o = 31;
    public boolean r = false;

    /* compiled from: WheelTime.java */
    /* loaded from: classes2.dex */
    public class a implements e.t.a.h.f.k.x.e.b {
        public a() {
        }

        @Override // e.t.a.h.f.k.x.e.b
        public void a(int i2) {
            int i3;
            int i4 = i2 + e.this.j;
            e.this.f13724c.setAdapter(new e.t.a.h.f.k.x.a.a(e.t.a.h.f.k.x.g.a.d(i4)));
            if (e.t.a.h.f.k.x.g.a.f(i4) == 0 || e.this.f13724c.getCurrentItem() <= e.t.a.h.f.k.x.g.a.f(i4) - 1) {
                e.this.f13724c.setCurrentItem(e.this.f13724c.getCurrentItem());
            } else {
                e.this.f13724c.setCurrentItem(e.this.f13724c.getCurrentItem() + 1);
            }
            int currentItem = e.this.f13725d.getCurrentItem();
            if (e.t.a.h.f.k.x.g.a.f(i4) == 0 || e.this.f13724c.getCurrentItem() <= e.t.a.h.f.k.x.g.a.f(i4) - 1) {
                e.this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.a(e.t.a.h.f.k.x.g.a.b(e.t.a.h.f.k.x.g.a.b(i4, e.this.f13724c.getCurrentItem() + 1))));
                i3 = e.t.a.h.f.k.x.g.a.b(i4, e.this.f13724c.getCurrentItem() + 1);
            } else if (e.this.f13724c.getCurrentItem() == e.t.a.h.f.k.x.g.a.f(i4) + 1) {
                e.this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.a(e.t.a.h.f.k.x.g.a.b(e.t.a.h.f.k.x.g.a.e(i4))));
                i3 = e.t.a.h.f.k.x.g.a.e(i4);
            } else {
                e.this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.a(e.t.a.h.f.k.x.g.a.b(e.t.a.h.f.k.x.g.a.b(i4, e.this.f13724c.getCurrentItem()))));
                i3 = e.t.a.h.f.k.x.g.a.b(i4, e.this.f13724c.getCurrentItem());
            }
            int i5 = i3 - 1;
            if (currentItem > i5) {
                e.this.f13725d.setCurrentItem(i5);
            }
            if (e.this.s != null) {
                e.this.s.a();
            }
        }
    }

    /* compiled from: WheelTime.java */
    /* loaded from: classes2.dex */
    public class b implements e.t.a.h.f.k.x.e.b {
        public b() {
        }

        @Override // e.t.a.h.f.k.x.e.b
        public void a(int i2) {
            int i3;
            int currentItem = e.this.f13723b.getCurrentItem() + e.this.j;
            int currentItem2 = e.this.f13725d.getCurrentItem();
            if (e.t.a.h.f.k.x.g.a.f(currentItem) == 0 || i2 <= e.t.a.h.f.k.x.g.a.f(currentItem) - 1) {
                int i4 = i2 + 1;
                e.this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.a(e.t.a.h.f.k.x.g.a.b(e.t.a.h.f.k.x.g.a.b(currentItem, i4))));
                i3 = e.t.a.h.f.k.x.g.a.b(currentItem, i4);
            } else if (e.this.f13724c.getCurrentItem() == e.t.a.h.f.k.x.g.a.f(currentItem) + 1) {
                e.this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.a(e.t.a.h.f.k.x.g.a.b(e.t.a.h.f.k.x.g.a.e(currentItem))));
                i3 = e.t.a.h.f.k.x.g.a.e(currentItem);
            } else {
                e.this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.a(e.t.a.h.f.k.x.g.a.b(e.t.a.h.f.k.x.g.a.b(currentItem, i2))));
                i3 = e.t.a.h.f.k.x.g.a.b(currentItem, i2);
            }
            int i5 = i3 - 1;
            if (currentItem2 > i5) {
                e.this.f13725d.setCurrentItem(i5);
            }
            if (e.this.s != null) {
                e.this.s.a();
            }
        }
    }

    /* compiled from: WheelTime.java */
    /* loaded from: classes2.dex */
    public class c implements e.t.a.h.f.k.x.e.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ List f13733a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ List f13734b;

        public c(List list, List list2) {
            this.f13733a = list;
            this.f13734b = list2;
        }

        @Override // e.t.a.h.f.k.x.e.b
        public void a(int i2) {
            int i3 = i2 + e.this.j;
            e.this.p = i3;
            int currentItem = e.this.f13724c.getCurrentItem();
            if (e.this.j == e.this.k) {
                e.this.f13724c.setAdapter(new e.t.a.h.f.k.x.a.b(e.this.l, e.this.m));
                if (currentItem > e.this.f13724c.getAdapter().a() - 1) {
                    currentItem = e.this.f13724c.getAdapter().a() - 1;
                    e.this.f13724c.setCurrentItem(currentItem);
                }
                int i4 = currentItem + e.this.l;
                if (e.this.l == e.this.m) {
                    e eVar = e.this;
                    eVar.a(i3, i4, eVar.n, e.this.o, this.f13733a, this.f13734b);
                } else if (i4 == e.this.l) {
                    e eVar2 = e.this;
                    eVar2.a(i3, i4, eVar2.n, 31, this.f13733a, this.f13734b);
                } else if (i4 == e.this.m) {
                    e eVar3 = e.this;
                    eVar3.a(i3, i4, 1, eVar3.o, this.f13733a, this.f13734b);
                } else {
                    e.this.a(i3, i4, 1, 31, this.f13733a, this.f13734b);
                }
            } else if (i3 == e.this.j) {
                e.this.f13724c.setAdapter(new e.t.a.h.f.k.x.a.b(e.this.l, 12));
                if (currentItem > e.this.f13724c.getAdapter().a() - 1) {
                    currentItem = e.this.f13724c.getAdapter().a() - 1;
                    e.this.f13724c.setCurrentItem(currentItem);
                }
                int i5 = currentItem + e.this.l;
                if (i5 == e.this.l) {
                    e eVar4 = e.this;
                    eVar4.a(i3, i5, eVar4.n, 31, this.f13733a, this.f13734b);
                } else {
                    e.this.a(i3, i5, 1, 31, this.f13733a, this.f13734b);
                }
            } else if (i3 == e.this.k) {
                e.this.f13724c.setAdapter(new e.t.a.h.f.k.x.a.b(1, e.this.m));
                if (currentItem > e.this.f13724c.getAdapter().a() - 1) {
                    currentItem = e.this.f13724c.getAdapter().a() - 1;
                    e.this.f13724c.setCurrentItem(currentItem);
                }
                int i6 = 1 + currentItem;
                if (i6 == e.this.m) {
                    e eVar5 = e.this;
                    eVar5.a(i3, i6, 1, eVar5.o, this.f13733a, this.f13734b);
                } else {
                    e.this.a(i3, i6, 1, 31, this.f13733a, this.f13734b);
                }
            } else {
                e.this.f13724c.setAdapter(new e.t.a.h.f.k.x.a.b(1, 12));
                e eVar6 = e.this;
                eVar6.a(i3, 1 + eVar6.f13724c.getCurrentItem(), 1, 31, this.f13733a, this.f13734b);
            }
            if (e.this.s != null) {
                e.this.s.a();
            }
        }
    }

    /* compiled from: WheelTime.java */
    /* loaded from: classes2.dex */
    public class d implements e.t.a.h.f.k.x.e.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ List f13736a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ List f13737b;

        public d(List list, List list2) {
            this.f13736a = list;
            this.f13737b = list2;
        }

        @Override // e.t.a.h.f.k.x.e.b
        public void a(int i2) {
            int i3 = i2 + 1;
            if (e.this.j == e.this.k) {
                int i4 = (i3 + e.this.l) - 1;
                if (e.this.l == e.this.m) {
                    e eVar = e.this;
                    eVar.a(eVar.p, i4, e.this.n, e.this.o, this.f13736a, this.f13737b);
                } else if (e.this.l == i4) {
                    e eVar2 = e.this;
                    eVar2.a(eVar2.p, i4, e.this.n, 31, this.f13736a, this.f13737b);
                } else if (e.this.m == i4) {
                    e eVar3 = e.this;
                    eVar3.a(eVar3.p, i4, 1, e.this.o, this.f13736a, this.f13737b);
                } else {
                    e eVar4 = e.this;
                    eVar4.a(eVar4.p, i4, 1, 31, this.f13736a, this.f13737b);
                }
            } else if (e.this.p == e.this.j) {
                int i5 = (i3 + e.this.l) - 1;
                if (i5 == e.this.l) {
                    e eVar5 = e.this;
                    eVar5.a(eVar5.p, i5, e.this.n, 31, this.f13736a, this.f13737b);
                } else {
                    e eVar6 = e.this;
                    eVar6.a(eVar6.p, i5, 1, 31, this.f13736a, this.f13737b);
                }
            } else if (e.this.p != e.this.k) {
                e eVar7 = e.this;
                eVar7.a(eVar7.p, i3, 1, 31, this.f13736a, this.f13737b);
            } else if (i3 == e.this.m) {
                e eVar8 = e.this;
                eVar8.a(eVar8.p, e.this.f13724c.getCurrentItem() + 1, 1, e.this.o, this.f13736a, this.f13737b);
            } else {
                e eVar9 = e.this;
                eVar9.a(eVar9.p, e.this.f13724c.getCurrentItem() + 1, 1, 31, this.f13736a, this.f13737b);
            }
            if (e.this.s != null) {
                e.this.s.a();
            }
        }
    }

    /* compiled from: WheelTime.java */
    /* renamed from: e.t.a.h.f.k.x.h.e$e  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0157e implements e.t.a.h.f.k.x.e.b {
        public C0157e() {
        }

        @Override // e.t.a.h.f.k.x.e.b
        public void a(int i2) {
            e.this.s.a();
        }
    }

    public e(View view, boolean[] zArr, int i2, int i3) {
        this.f13722a = view;
        this.f13730i = zArr;
        this.f13729h = i2;
        this.q = i3;
    }

    public final void b(int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8;
        int i9;
        List asList = Arrays.asList("1", "3", "5", "7", "8", "10", "12");
        List asList2 = Arrays.asList("4", "6", "9", "11");
        this.p = i2;
        this.f13723b = (WheelView) this.f13722a.findViewById(R$id.year);
        this.f13723b.setAdapter(new e.t.a.h.f.k.x.a.b(this.j, this.k));
        this.f13723b.setCurrentItem(i2 - this.j);
        this.f13723b.setGravity(this.f13729h);
        this.f13724c = (WheelView) this.f13722a.findViewById(R$id.month);
        int i10 = this.j;
        int i11 = this.k;
        if (i10 == i11) {
            this.f13724c.setAdapter(new e.t.a.h.f.k.x.a.b(this.l, this.m));
            this.f13724c.setCurrentItem((i3 + 1) - this.l);
        } else if (i2 == i10) {
            this.f13724c.setAdapter(new e.t.a.h.f.k.x.a.b(this.l, 12));
            this.f13724c.setCurrentItem((i3 + 1) - this.l);
        } else if (i2 == i11) {
            this.f13724c.setAdapter(new e.t.a.h.f.k.x.a.b(1, this.m));
            this.f13724c.setCurrentItem(i3);
        } else {
            this.f13724c.setAdapter(new e.t.a.h.f.k.x.a.b(1, 12));
            this.f13724c.setCurrentItem(i3);
        }
        this.f13724c.setGravity(this.f13729h);
        this.f13725d = (WheelView) this.f13722a.findViewById(R$id.day);
        boolean z = (i2 % 4 == 0 && i2 % 100 != 0) || i2 % 400 == 0;
        int i12 = 29;
        if (this.j == this.k && this.l == this.m) {
            int i13 = i3 + 1;
            if (asList.contains(String.valueOf(i13))) {
                if (this.o > 31) {
                    this.o = 31;
                }
                this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.b(this.n, this.o));
            } else if (asList2.contains(String.valueOf(i13))) {
                if (this.o > 30) {
                    this.o = 30;
                }
                this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.b(this.n, this.o));
            } else if (z) {
                if (this.o > 29) {
                    this.o = 29;
                }
                this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.b(this.n, this.o));
            } else {
                if (this.o > 28) {
                    this.o = 28;
                }
                this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.b(this.n, this.o));
            }
            this.f13725d.setCurrentItem(i4 - this.n);
        } else if (i2 == this.j && (i9 = i3 + 1) == this.l) {
            if (asList.contains(String.valueOf(i9))) {
                this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.b(this.n, 31));
            } else if (asList2.contains(String.valueOf(i9))) {
                this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.b(this.n, 30));
            } else {
                WheelView wheelView = this.f13725d;
                int i14 = this.n;
                if (!z) {
                    i12 = 28;
                }
                wheelView.setAdapter(new e.t.a.h.f.k.x.a.b(i14, i12));
            }
            this.f13725d.setCurrentItem(i4 - this.n);
        } else if (i2 == this.k && (i8 = i3 + 1) == this.m) {
            if (asList.contains(String.valueOf(i8))) {
                if (this.o > 31) {
                    this.o = 31;
                }
                this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.b(1, this.o));
            } else if (asList2.contains(String.valueOf(i8))) {
                if (this.o > 30) {
                    this.o = 30;
                }
                this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.b(1, this.o));
            } else if (z) {
                if (this.o > 29) {
                    this.o = 29;
                }
                this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.b(1, this.o));
            } else {
                if (this.o > 28) {
                    this.o = 28;
                }
                this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.b(1, this.o));
            }
            this.f13725d.setCurrentItem(i4 - 1);
        } else {
            int i15 = i3 + 1;
            if (asList.contains(String.valueOf(i15))) {
                this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.b(1, 31));
            } else if (asList2.contains(String.valueOf(i15))) {
                this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.b(1, 30));
            } else {
                WheelView wheelView2 = this.f13725d;
                int i16 = this.n;
                if (!z) {
                    i12 = 28;
                }
                wheelView2.setAdapter(new e.t.a.h.f.k.x.a.b(i16, i12));
            }
            this.f13725d.setCurrentItem(i4 - 1);
        }
        this.f13725d.setGravity(this.f13729h);
        this.f13726e = (WheelView) this.f13722a.findViewById(R$id.hour);
        this.f13726e.setAdapter(new e.t.a.h.f.k.x.a.b(0, 23));
        this.f13726e.setCurrentItem(i5);
        this.f13726e.setGravity(this.f13729h);
        this.f13727f = (WheelView) this.f13722a.findViewById(R$id.min);
        this.f13727f.setAdapter(new e.t.a.h.f.k.x.a.b(0, 59));
        this.f13727f.setCurrentItem(i6);
        this.f13727f.setGravity(this.f13729h);
        this.f13728g = (WheelView) this.f13722a.findViewById(R$id.second);
        this.f13728g.setAdapter(new e.t.a.h.f.k.x.a.b(0, 59));
        this.f13728g.setCurrentItem(i7);
        this.f13728g.setGravity(this.f13729h);
        this.f13723b.setOnItemSelectedListener(new c(asList, asList2));
        this.f13724c.setOnItemSelectedListener(new d(asList, asList2));
        a(this.f13725d);
        a(this.f13726e);
        a(this.f13727f);
        a(this.f13728g);
        boolean[] zArr = this.f13730i;
        if (zArr.length == 6) {
            int i17 = 8;
            this.f13723b.setVisibility(zArr[0] ? 0 : 8);
            this.f13724c.setVisibility(this.f13730i[1] ? 0 : 8);
            this.f13725d.setVisibility(this.f13730i[2] ? 0 : 8);
            this.f13726e.setVisibility(this.f13730i[3] ? 0 : 8);
            this.f13727f.setVisibility(this.f13730i[4] ? 0 : 8);
            WheelView wheelView3 = this.f13728g;
            if (this.f13730i[5]) {
                i17 = 0;
            }
            wheelView3.setVisibility(i17);
            c();
            return;
        }
        throw new IllegalArgumentException("type[] length is not 6");
    }

    public final void c() {
        this.f13725d.setTextSize(this.q);
        this.f13724c.setTextSize(this.q);
        this.f13723b.setTextSize(this.q);
        this.f13726e.setTextSize(this.q);
        this.f13727f.setTextSize(this.q);
        this.f13728g.setTextSize(this.q);
    }

    public void d(boolean z) {
        this.r = z;
    }

    public void e(int i2) {
        this.f13725d.setTextColorCenter(i2);
        this.f13724c.setTextColorCenter(i2);
        this.f13723b.setTextColorCenter(i2);
        this.f13726e.setTextColorCenter(i2);
        this.f13727f.setTextColorCenter(i2);
        this.f13728g.setTextColorCenter(i2);
    }

    public void f(int i2) {
        this.f13725d.setTextColorOut(i2);
        this.f13724c.setTextColorOut(i2);
        this.f13723b.setTextColorOut(i2);
        this.f13726e.setTextColorOut(i2);
        this.f13727f.setTextColorOut(i2);
        this.f13728g.setTextColorOut(i2);
    }

    public void d(int i2) {
        this.j = i2;
    }

    public void a(int i2, int i3, int i4, int i5, int i6, int i7) {
        if (this.r) {
            int[] c2 = e.t.a.h.f.k.x.g.b.c(i2, i3 + 1, i4);
            a(c2[0], c2[1] - 1, c2[2], c2[3] == 1, i5, i6, i7);
            return;
        }
        b(i2, i3, i4, i5, i6, i7);
    }

    public final void a(int i2, int i3, int i4, boolean z, int i5, int i6, int i7) {
        this.f13723b = (WheelView) this.f13722a.findViewById(R$id.year);
        this.f13723b.setAdapter(new e.t.a.h.f.k.x.a.a(e.t.a.h.f.k.x.g.a.a(this.j, this.k)));
        this.f13723b.setLabel("");
        this.f13723b.setCurrentItem(i2 - this.j);
        this.f13723b.setGravity(this.f13729h);
        this.f13724c = (WheelView) this.f13722a.findViewById(R$id.month);
        this.f13724c.setAdapter(new e.t.a.h.f.k.x.a.a(e.t.a.h.f.k.x.g.a.d(i2)));
        this.f13724c.setLabel("");
        int f2 = e.t.a.h.f.k.x.g.a.f(i2);
        if (f2 == 0 || (i3 <= f2 - 1 && !z)) {
            this.f13724c.setCurrentItem(i3);
        } else {
            this.f13724c.setCurrentItem(i3 + 1);
        }
        this.f13724c.setGravity(this.f13729h);
        this.f13725d = (WheelView) this.f13722a.findViewById(R$id.day);
        if (e.t.a.h.f.k.x.g.a.f(i2) == 0) {
            this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.a(e.t.a.h.f.k.x.g.a.b(e.t.a.h.f.k.x.g.a.b(i2, i3))));
        } else {
            this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.a(e.t.a.h.f.k.x.g.a.b(e.t.a.h.f.k.x.g.a.e(i2))));
        }
        this.f13725d.setLabel("");
        this.f13725d.setCurrentItem(i4 - 1);
        this.f13725d.setGravity(this.f13729h);
        this.f13726e = (WheelView) this.f13722a.findViewById(R$id.hour);
        this.f13726e.setAdapter(new e.t.a.h.f.k.x.a.b(0, 23));
        this.f13726e.setCurrentItem(i5);
        this.f13726e.setGravity(this.f13729h);
        this.f13727f = (WheelView) this.f13722a.findViewById(R$id.min);
        this.f13727f.setAdapter(new e.t.a.h.f.k.x.a.b(0, 59));
        this.f13727f.setCurrentItem(i6);
        this.f13727f.setGravity(this.f13729h);
        this.f13728g = (WheelView) this.f13722a.findViewById(R$id.second);
        this.f13728g.setAdapter(new e.t.a.h.f.k.x.a.b(0, 59));
        this.f13728g.setCurrentItem(i6);
        this.f13728g.setGravity(this.f13729h);
        this.f13723b.setOnItemSelectedListener(new a());
        this.f13724c.setOnItemSelectedListener(new b());
        a(this.f13725d);
        a(this.f13726e);
        a(this.f13727f);
        a(this.f13728g);
        boolean[] zArr = this.f13730i;
        if (zArr.length == 6) {
            int i8 = 8;
            this.f13723b.setVisibility(zArr[0] ? 0 : 8);
            this.f13724c.setVisibility(this.f13730i[1] ? 0 : 8);
            this.f13725d.setVisibility(this.f13730i[2] ? 0 : 8);
            this.f13726e.setVisibility(this.f13730i[3] ? 0 : 8);
            this.f13727f.setVisibility(this.f13730i[4] ? 0 : 8);
            WheelView wheelView = this.f13728g;
            if (this.f13730i[5]) {
                i8 = 0;
            }
            wheelView.setVisibility(i8);
            c();
            return;
        }
        throw new RuntimeException("type[] length is not 6");
    }

    public void c(int i2, int i3, int i4, int i5, int i6, int i7) {
        this.f13723b.setTextXOffset(i2);
        this.f13724c.setTextXOffset(i3);
        this.f13725d.setTextXOffset(i4);
        this.f13726e.setTextXOffset(i5);
        this.f13727f.setTextXOffset(i6);
        this.f13728g.setTextXOffset(i7);
    }

    public void c(boolean z) {
        this.f13723b.setCyclic(z);
        this.f13724c.setCyclic(z);
        this.f13725d.setCyclic(z);
        this.f13726e.setCyclic(z);
        this.f13727f.setCyclic(z);
        this.f13728g.setCyclic(z);
    }

    public void c(int i2) {
        this.f13725d.setItemsVisibleCount(i2);
        this.f13724c.setItemsVisibleCount(i2);
        this.f13723b.setItemsVisibleCount(i2);
        this.f13726e.setItemsVisibleCount(i2);
        this.f13727f.setItemsVisibleCount(i2);
        this.f13728g.setItemsVisibleCount(i2);
    }

    public final void a(WheelView wheelView) {
        if (this.s != null) {
            wheelView.setOnItemSelectedListener(new C0157e());
        }
    }

    public final void a(int i2, int i3, int i4, int i5, List<String> list, List<String> list2) {
        int currentItem = this.f13725d.getCurrentItem();
        if (list.contains(String.valueOf(i3))) {
            int i6 = 31;
            if (i5 <= 31) {
                i6 = i5;
            }
            this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.b(i4, i6));
        } else if (list2.contains(String.valueOf(i3))) {
            int i7 = 30;
            if (i5 <= 30) {
                i7 = i5;
            }
            this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.b(i4, i7));
        } else if ((i2 % 4 != 0 || i2 % 100 == 0) && i2 % 400 != 0) {
            int i8 = 28;
            if (i5 <= 28) {
                i8 = i5;
            }
            this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.b(i4, i8));
        } else {
            int i9 = 29;
            if (i5 <= 29) {
                i9 = i5;
            }
            this.f13725d.setAdapter(new e.t.a.h.f.k.x.a.b(i4, i9));
        }
        if (currentItem > this.f13725d.getAdapter().a() - 1) {
            this.f13725d.setCurrentItem(this.f13725d.getAdapter().a() - 1);
        }
    }

    public void a(String str, String str2, String str3, String str4, String str5, String str6) {
        if (!this.r) {
            if (str != null) {
                this.f13723b.setLabel(str);
            } else {
                this.f13723b.setLabel(this.f13722a.getContext().getString(R$string.fq_pickerview_year));
            }
            if (str2 != null) {
                this.f13724c.setLabel(str2);
            } else {
                this.f13724c.setLabel(this.f13722a.getContext().getString(R$string.fq_pickerview_month));
            }
            if (str3 != null) {
                this.f13725d.setLabel(str3);
            } else {
                this.f13725d.setLabel(this.f13722a.getContext().getString(R$string.fq_pickerview_day));
            }
            if (str4 != null) {
                this.f13726e.setLabel(str4);
            } else {
                this.f13726e.setLabel(this.f13722a.getContext().getString(R$string.fq_pickerview_hours));
            }
            if (str5 != null) {
                this.f13727f.setLabel(str5);
            } else {
                this.f13727f.setLabel(this.f13722a.getContext().getString(R$string.fq_pickerview_minutes));
            }
            if (str6 != null) {
                this.f13728g.setLabel(str6);
            } else {
                this.f13728g.setLabel(this.f13722a.getContext().getString(R$string.fq_pickerview_seconds));
            }
        }
    }

    public final String a() {
        boolean z;
        int i2;
        int currentItem;
        StringBuilder sb = new StringBuilder();
        int currentItem2 = this.f13723b.getCurrentItem() + this.j;
        if (e.t.a.h.f.k.x.g.a.f(currentItem2) == 0) {
            currentItem = this.f13724c.getCurrentItem();
        } else if ((this.f13724c.getCurrentItem() + 1) - e.t.a.h.f.k.x.g.a.f(currentItem2) <= 0) {
            currentItem = this.f13724c.getCurrentItem();
        } else if ((this.f13724c.getCurrentItem() + 1) - e.t.a.h.f.k.x.g.a.f(currentItem2) == 1) {
            i2 = this.f13724c.getCurrentItem();
            z = true;
            int[] a2 = e.t.a.h.f.k.x.g.b.a(currentItem2, i2, this.f13725d.getCurrentItem() + 1, z);
            sb.append(a2[0]);
            sb.append("-");
            sb.append(a2[1]);
            sb.append("-");
            sb.append(a2[2]);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(this.f13726e.getCurrentItem());
            sb.append(":");
            sb.append(this.f13727f.getCurrentItem());
            sb.append(":");
            sb.append(this.f13728g.getCurrentItem());
            return sb.toString();
        } else {
            i2 = this.f13724c.getCurrentItem();
            z = false;
            int[] a22 = e.t.a.h.f.k.x.g.b.a(currentItem2, i2, this.f13725d.getCurrentItem() + 1, z);
            sb.append(a22[0]);
            sb.append("-");
            sb.append(a22[1]);
            sb.append("-");
            sb.append(a22[2]);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(this.f13726e.getCurrentItem());
            sb.append(":");
            sb.append(this.f13727f.getCurrentItem());
            sb.append(":");
            sb.append(this.f13728g.getCurrentItem());
            return sb.toString();
        }
        i2 = currentItem + 1;
        z = false;
        int[] a222 = e.t.a.h.f.k.x.g.b.a(currentItem2, i2, this.f13725d.getCurrentItem() + 1, z);
        sb.append(a222[0]);
        sb.append("-");
        sb.append(a222[1]);
        sb.append("-");
        sb.append(a222[2]);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(this.f13726e.getCurrentItem());
        sb.append(":");
        sb.append(this.f13727f.getCurrentItem());
        sb.append(":");
        sb.append(this.f13728g.getCurrentItem());
        return sb.toString();
    }

    public String b() {
        if (this.r) {
            return a();
        }
        StringBuilder sb = new StringBuilder();
        if (this.p == this.j) {
            int currentItem = this.f13724c.getCurrentItem();
            int i2 = this.l;
            if (currentItem + i2 == i2) {
                sb.append(this.f13723b.getCurrentItem() + this.j);
                sb.append("-");
                sb.append(this.f13724c.getCurrentItem() + this.l);
                sb.append("-");
                sb.append(this.f13725d.getCurrentItem() + this.n);
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb.append(this.f13726e.getCurrentItem());
                sb.append(":");
                sb.append(this.f13727f.getCurrentItem());
                sb.append(":");
                sb.append(this.f13728g.getCurrentItem());
            } else {
                sb.append(this.f13723b.getCurrentItem() + this.j);
                sb.append("-");
                sb.append(this.f13724c.getCurrentItem() + this.l);
                sb.append("-");
                sb.append(this.f13725d.getCurrentItem() + 1);
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb.append(this.f13726e.getCurrentItem());
                sb.append(":");
                sb.append(this.f13727f.getCurrentItem());
                sb.append(":");
                sb.append(this.f13728g.getCurrentItem());
            }
        } else {
            sb.append(this.f13723b.getCurrentItem() + this.j);
            sb.append("-");
            sb.append(this.f13724c.getCurrentItem() + 1);
            sb.append("-");
            sb.append(this.f13725d.getCurrentItem() + 1);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(this.f13726e.getCurrentItem());
            sb.append(":");
            sb.append(this.f13727f.getCurrentItem());
            sb.append(":");
            sb.append(this.f13728g.getCurrentItem());
        }
        return sb.toString();
    }

    public void a(Calendar calendar, Calendar calendar2) {
        if (calendar == null && calendar2 != null) {
            int i2 = calendar2.get(1);
            int i3 = calendar2.get(2) + 1;
            int i4 = calendar2.get(5);
            int i5 = this.j;
            if (i2 > i5) {
                this.k = i2;
                this.m = i3;
                this.o = i4;
            } else if (i2 == i5) {
                int i6 = this.l;
                if (i3 > i6) {
                    this.k = i2;
                    this.m = i3;
                    this.o = i4;
                } else if (i3 == i6 && i4 > this.n) {
                    this.k = i2;
                    this.m = i3;
                    this.o = i4;
                }
            }
        } else if (calendar != null && calendar2 == null) {
            int i7 = calendar.get(1);
            int i8 = calendar.get(2) + 1;
            int i9 = calendar.get(5);
            int i10 = this.k;
            if (i7 < i10) {
                this.l = i8;
                this.n = i9;
                this.j = i7;
            } else if (i7 == i10) {
                int i11 = this.m;
                if (i8 < i11) {
                    this.l = i8;
                    this.n = i9;
                    this.j = i7;
                } else if (i8 == i11 && i9 < this.o) {
                    this.l = i8;
                    this.n = i9;
                    this.j = i7;
                }
            }
        } else if (calendar != null && calendar2 != null) {
            this.j = calendar.get(1);
            this.k = calendar2.get(1);
            this.l = calendar.get(2) + 1;
            this.m = calendar2.get(2) + 1;
            this.n = calendar.get(5);
            this.o = calendar2.get(5);
        }
    }

    public void b(int i2) {
        this.k = i2;
    }

    public void b(boolean z) {
        this.f13725d.setAlphaGradient(z);
        this.f13724c.setAlphaGradient(z);
        this.f13723b.setAlphaGradient(z);
        this.f13726e.setAlphaGradient(z);
        this.f13727f.setAlphaGradient(z);
        this.f13728g.setAlphaGradient(z);
    }

    public void a(float f2) {
        this.f13725d.setLineSpacingMultiplier(f2);
        this.f13724c.setLineSpacingMultiplier(f2);
        this.f13723b.setLineSpacingMultiplier(f2);
        this.f13726e.setLineSpacingMultiplier(f2);
        this.f13727f.setLineSpacingMultiplier(f2);
        this.f13728g.setLineSpacingMultiplier(f2);
    }

    public void a(int i2) {
        this.f13725d.setDividerColor(i2);
        this.f13724c.setDividerColor(i2);
        this.f13723b.setDividerColor(i2);
        this.f13726e.setDividerColor(i2);
        this.f13727f.setDividerColor(i2);
        this.f13728g.setDividerColor(i2);
    }

    public void a(WheelView.DividerType dividerType) {
        this.f13725d.setDividerType(dividerType);
        this.f13724c.setDividerType(dividerType);
        this.f13723b.setDividerType(dividerType);
        this.f13726e.setDividerType(dividerType);
        this.f13727f.setDividerType(dividerType);
        this.f13728g.setDividerType(dividerType);
    }

    public void a(boolean z) {
        this.f13725d.a(z);
        this.f13724c.a(z);
        this.f13723b.a(z);
        this.f13726e.a(z);
        this.f13727f.a(z);
        this.f13728g.a(z);
    }

    public void a(e.t.a.h.f.k.x.d.c cVar) {
        this.s = cVar;
    }
}
