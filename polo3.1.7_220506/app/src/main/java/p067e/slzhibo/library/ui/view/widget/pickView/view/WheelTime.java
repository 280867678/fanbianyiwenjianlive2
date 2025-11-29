package p067e.slzhibo.library.ui.view.widget.pickView.view;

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
import p067e.slzhibo.library.ui.view.widget.pickView.adapter.ArrayWheelAdapter;
import p067e.slzhibo.library.ui.view.widget.pickView.adapter.NumericWheelAdapter;
import p067e.slzhibo.library.ui.view.widget.pickView.interfaces.ISelectTimeCallback;
import p067e.slzhibo.library.ui.view.widget.pickView.listener.OnItemSelectedListener;
import p067e.slzhibo.library.ui.view.widget.pickView.utils.ChinaDate;
import p067e.slzhibo.library.ui.view.widget.pickView.utils.LunarCalendar;

/* renamed from: e.t.a.h.f.k.x.h.e */
/* loaded from: classes2.dex */
public class WheelTime {

    /* renamed from: t */
    public static DateFormat f19872t = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: a */
    public View f19873a;

    /* renamed from: b */
    public WheelView f19874b;

    /* renamed from: c */
    public WheelView f19875c;

    /* renamed from: d */
    public WheelView f19876d;

    /* renamed from: e */
    public WheelView f19877e;

    /* renamed from: f */
    public WheelView f19878f;

    /* renamed from: g */
    public WheelView f19879g;

    /* renamed from: h */
    public int f19880h;

    /* renamed from: i */
    public boolean[] f19881i;

    /* renamed from: p */
    public int f19888p;

    /* renamed from: q */
    public int f19889q;

    /* renamed from: s */
    public ISelectTimeCallback f19891s;

    /* renamed from: j */
    public int f19882j = 1900;

    /* renamed from: k */
    public int f19883k = 2100;

    /* renamed from: l */
    public int f19884l = 1;

    /* renamed from: m */
    public int f19885m = 12;

    /* renamed from: n */
    public int f19886n = 1;

    /* renamed from: o */
    public int f19887o = 31;

    /* renamed from: r */
    public boolean f19890r = false;

    /* compiled from: WheelTime.java */
    /* renamed from: e.t.a.h.f.k.x.h.e$a */
    /* loaded from: classes2.dex */
    public class C5930a implements OnItemSelectedListener {
        public C5930a() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p419e.OnItemSelectedListener
        /* renamed from: a */
        public void mo1823a(int i) {
            int i2;
            int i3 = i + WheelTime.this.f19882j;
            WheelTime.this.f19875c.setAdapter(new ArrayWheelAdapter(ChinaDate.m1931d(i3)));
            if (ChinaDate.m1929f(i3) == 0 || WheelTime.this.f19875c.getCurrentItem() <= ChinaDate.m1929f(i3) - 1) {
                WheelTime.this.f19875c.setCurrentItem(WheelTime.this.f19875c.getCurrentItem());
            } else {
                WheelTime.this.f19875c.setCurrentItem(WheelTime.this.f19875c.getCurrentItem() + 1);
            }
            int currentItem = WheelTime.this.f19876d.getCurrentItem();
            if (ChinaDate.m1929f(i3) == 0 || WheelTime.this.f19875c.getCurrentItem() <= ChinaDate.m1929f(i3) - 1) {
                WheelTime.this.f19876d.setAdapter(new ArrayWheelAdapter(ChinaDate.m1934b(ChinaDate.m1933b(i3, WheelTime.this.f19875c.getCurrentItem() + 1))));
                i2 = ChinaDate.m1933b(i3, WheelTime.this.f19875c.getCurrentItem() + 1);
            } else if (WheelTime.this.f19875c.getCurrentItem() == ChinaDate.m1929f(i3) + 1) {
                WheelTime.this.f19876d.setAdapter(new ArrayWheelAdapter(ChinaDate.m1934b(ChinaDate.m1930e(i3))));
                i2 = ChinaDate.m1930e(i3);
            } else {
                WheelTime.this.f19876d.setAdapter(new ArrayWheelAdapter(ChinaDate.m1934b(ChinaDate.m1933b(i3, WheelTime.this.f19875c.getCurrentItem()))));
                i2 = ChinaDate.m1933b(i3, WheelTime.this.f19875c.getCurrentItem());
            }
            int i4 = i2 - 1;
            if (currentItem > i4) {
                WheelTime.this.f19876d.setCurrentItem(i4);
            }
            if (WheelTime.this.f19891s != null) {
                WheelTime.this.f19891s.mo1886a();
            }
        }
    }

    /* compiled from: WheelTime.java */
    /* renamed from: e.t.a.h.f.k.x.h.e$b */
    /* loaded from: classes2.dex */
    public class C5931b implements OnItemSelectedListener {
        public C5931b() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p419e.OnItemSelectedListener
        /* renamed from: a */
        public void mo1823a(int i) {
            int i2;
            int currentItem = WheelTime.this.f19874b.getCurrentItem() + WheelTime.this.f19882j;
            int currentItem2 = WheelTime.this.f19876d.getCurrentItem();
            if (ChinaDate.m1929f(currentItem) == 0 || i <= ChinaDate.m1929f(currentItem) - 1) {
                int i3 = i + 1;
                WheelTime.this.f19876d.setAdapter(new ArrayWheelAdapter(ChinaDate.m1934b(ChinaDate.m1933b(currentItem, i3))));
                i2 = ChinaDate.m1933b(currentItem, i3);
            } else if (WheelTime.this.f19875c.getCurrentItem() == ChinaDate.m1929f(currentItem) + 1) {
                WheelTime.this.f19876d.setAdapter(new ArrayWheelAdapter(ChinaDate.m1934b(ChinaDate.m1930e(currentItem))));
                i2 = ChinaDate.m1930e(currentItem);
            } else {
                WheelTime.this.f19876d.setAdapter(new ArrayWheelAdapter(ChinaDate.m1934b(ChinaDate.m1933b(currentItem, i))));
                i2 = ChinaDate.m1933b(currentItem, i);
            }
            int i4 = i2 - 1;
            if (currentItem2 > i4) {
                WheelTime.this.f19876d.setCurrentItem(i4);
            }
            if (WheelTime.this.f19891s != null) {
                WheelTime.this.f19891s.mo1886a();
            }
        }
    }

    /* compiled from: WheelTime.java */
    /* renamed from: e.t.a.h.f.k.x.h.e$c */
    /* loaded from: classes2.dex */
    public class C5932c implements OnItemSelectedListener {

        /* renamed from: a */
        public final /* synthetic */ List f19894a;

        /* renamed from: b */
        public final /* synthetic */ List f19895b;

        public C5932c(List list, List list2) {
            this.f19894a = list;
            this.f19895b = list2;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p419e.OnItemSelectedListener
        /* renamed from: a */
        public void mo1823a(int i) {
            int i2 = i + WheelTime.this.f19882j;
            WheelTime.this.f19888p = i2;
            int currentItem = WheelTime.this.f19875c.getCurrentItem();
            if (WheelTime.this.f19882j == WheelTime.this.f19883k) {
                WheelTime.this.f19875c.setAdapter(new NumericWheelAdapter(WheelTime.this.f19884l, WheelTime.this.f19885m));
                if (currentItem > WheelTime.this.f19875c.getAdapter().mo1971a() - 1) {
                    currentItem = WheelTime.this.f19875c.getAdapter().mo1971a() - 1;
                    WheelTime.this.f19875c.setCurrentItem(currentItem);
                }
                int i3 = currentItem + WheelTime.this.f19884l;
                if (WheelTime.this.f19884l == WheelTime.this.f19885m) {
                    WheelTime eVar = WheelTime.this;
                    eVar.m1856a(i2, i3, eVar.f19886n, WheelTime.this.f19887o, this.f19894a, this.f19895b);
                } else if (i3 == WheelTime.this.f19884l) {
                    WheelTime eVar2 = WheelTime.this;
                    eVar2.m1856a(i2, i3, eVar2.f19886n, 31, this.f19894a, this.f19895b);
                } else if (i3 == WheelTime.this.f19885m) {
                    WheelTime eVar3 = WheelTime.this;
                    eVar3.m1856a(i2, i3, 1, eVar3.f19887o, this.f19894a, this.f19895b);
                } else {
                    WheelTime.this.m1856a(i2, i3, 1, 31, this.f19894a, this.f19895b);
                }
            } else if (i2 == WheelTime.this.f19882j) {
                WheelTime.this.f19875c.setAdapter(new NumericWheelAdapter(WheelTime.this.f19884l, 12));
                if (currentItem > WheelTime.this.f19875c.getAdapter().mo1971a() - 1) {
                    currentItem = WheelTime.this.f19875c.getAdapter().mo1971a() - 1;
                    WheelTime.this.f19875c.setCurrentItem(currentItem);
                }
                int i4 = currentItem + WheelTime.this.f19884l;
                if (i4 == WheelTime.this.f19884l) {
                    WheelTime eVar4 = WheelTime.this;
                    eVar4.m1856a(i2, i4, eVar4.f19886n, 31, this.f19894a, this.f19895b);
                } else {
                    WheelTime.this.m1856a(i2, i4, 1, 31, this.f19894a, this.f19895b);
                }
            } else if (i2 == WheelTime.this.f19883k) {
                WheelTime.this.f19875c.setAdapter(new NumericWheelAdapter(1, WheelTime.this.f19885m));
                if (currentItem > WheelTime.this.f19875c.getAdapter().mo1971a() - 1) {
                    currentItem = WheelTime.this.f19875c.getAdapter().mo1971a() - 1;
                    WheelTime.this.f19875c.setCurrentItem(currentItem);
                }
                int i5 = 1 + currentItem;
                if (i5 == WheelTime.this.f19885m) {
                    WheelTime eVar5 = WheelTime.this;
                    eVar5.m1856a(i2, i5, 1, eVar5.f19887o, this.f19894a, this.f19895b);
                } else {
                    WheelTime.this.m1856a(i2, i5, 1, 31, this.f19894a, this.f19895b);
                }
            } else {
                WheelTime.this.f19875c.setAdapter(new NumericWheelAdapter(1, 12));
                WheelTime eVar6 = WheelTime.this;
                eVar6.m1856a(i2, 1 + eVar6.f19875c.getCurrentItem(), 1, 31, this.f19894a, this.f19895b);
            }
            if (WheelTime.this.f19891s != null) {
                WheelTime.this.f19891s.mo1886a();
            }
        }
    }

    /* compiled from: WheelTime.java */
    /* renamed from: e.t.a.h.f.k.x.h.e$d */
    /* loaded from: classes2.dex */
    public class C5933d implements OnItemSelectedListener {

        /* renamed from: a */
        public final /* synthetic */ List f19897a;

        /* renamed from: b */
        public final /* synthetic */ List f19898b;

        public C5933d(List list, List list2) {
            this.f19897a = list;
            this.f19898b = list2;
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p419e.OnItemSelectedListener
        /* renamed from: a */
        public void mo1823a(int i) {
            int i2 = i + 1;
            if (WheelTime.this.f19882j == WheelTime.this.f19883k) {
                int i3 = (i2 + WheelTime.this.f19884l) - 1;
                if (WheelTime.this.f19884l == WheelTime.this.f19885m) {
                    WheelTime eVar = WheelTime.this;
                    eVar.m1856a(eVar.f19888p, i3, WheelTime.this.f19886n, WheelTime.this.f19887o, this.f19897a, this.f19898b);
                } else if (WheelTime.this.f19884l == i3) {
                    WheelTime eVar2 = WheelTime.this;
                    eVar2.m1856a(eVar2.f19888p, i3, WheelTime.this.f19886n, 31, this.f19897a, this.f19898b);
                } else if (WheelTime.this.f19885m == i3) {
                    WheelTime eVar3 = WheelTime.this;
                    eVar3.m1856a(eVar3.f19888p, i3, 1, WheelTime.this.f19887o, this.f19897a, this.f19898b);
                } else {
                    WheelTime eVar4 = WheelTime.this;
                    eVar4.m1856a(eVar4.f19888p, i3, 1, 31, this.f19897a, this.f19898b);
                }
            } else if (WheelTime.this.f19888p == WheelTime.this.f19882j) {
                int i4 = (i2 + WheelTime.this.f19884l) - 1;
                if (i4 == WheelTime.this.f19884l) {
                    WheelTime eVar5 = WheelTime.this;
                    eVar5.m1856a(eVar5.f19888p, i4, WheelTime.this.f19886n, 31, this.f19897a, this.f19898b);
                } else {
                    WheelTime eVar6 = WheelTime.this;
                    eVar6.m1856a(eVar6.f19888p, i4, 1, 31, this.f19897a, this.f19898b);
                }
            } else if (WheelTime.this.f19888p != WheelTime.this.f19883k) {
                WheelTime eVar7 = WheelTime.this;
                eVar7.m1856a(eVar7.f19888p, i2, 1, 31, this.f19897a, this.f19898b);
            } else if (i2 == WheelTime.this.f19885m) {
                WheelTime eVar8 = WheelTime.this;
                eVar8.m1856a(eVar8.f19888p, WheelTime.this.f19875c.getCurrentItem() + 1, 1, WheelTime.this.f19887o, this.f19897a, this.f19898b);
            } else {
                WheelTime eVar9 = WheelTime.this;
                eVar9.m1856a(eVar9.f19888p, WheelTime.this.f19875c.getCurrentItem() + 1, 1, 31, this.f19897a, this.f19898b);
            }
            if (WheelTime.this.f19891s != null) {
                WheelTime.this.f19891s.mo1886a();
            }
        }
    }

    /* compiled from: WheelTime.java */
    /* renamed from: e.t.a.h.f.k.x.h.e$e */
    /* loaded from: classes2.dex */
    public class C5934e implements OnItemSelectedListener {
        public C5934e() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p419e.OnItemSelectedListener
        /* renamed from: a */
        public void mo1823a(int i) {
            WheelTime.this.f19891s.mo1886a();
        }
    }

    public WheelTime(View view, boolean[] zArr, int i, int i2) {
        this.f19873a = view;
        this.f19881i = zArr;
        this.f19880h = i;
        this.f19889q = i2;
    }

    /* renamed from: b */
    public final void m1843b(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        List asList = Arrays.asList("1", "3", "5", "7", "8", "10", "12");
        List asList2 = Arrays.asList("4", "6", "9", "11");
        this.f19888p = i;
        this.f19874b = (WheelView) this.f19873a.findViewById(R$id.year);
        this.f19874b.setAdapter(new NumericWheelAdapter(this.f19882j, this.f19883k));
        this.f19874b.setCurrentItem(i - this.f19882j);
        this.f19874b.setGravity(this.f19880h);
        this.f19875c = (WheelView) this.f19873a.findViewById(R$id.month);
        int i9 = this.f19882j;
        int i10 = this.f19883k;
        if (i9 == i10) {
            this.f19875c.setAdapter(new NumericWheelAdapter(this.f19884l, this.f19885m));
            this.f19875c.setCurrentItem((i2 + 1) - this.f19884l);
        } else if (i == i9) {
            this.f19875c.setAdapter(new NumericWheelAdapter(this.f19884l, 12));
            this.f19875c.setCurrentItem((i2 + 1) - this.f19884l);
        } else if (i == i10) {
            this.f19875c.setAdapter(new NumericWheelAdapter(1, this.f19885m));
            this.f19875c.setCurrentItem(i2);
        } else {
            this.f19875c.setAdapter(new NumericWheelAdapter(1, 12));
            this.f19875c.setCurrentItem(i2);
        }
        this.f19875c.setGravity(this.f19880h);
        this.f19876d = (WheelView) this.f19873a.findViewById(R$id.day);
        boolean z = (i % 4 == 0 && i % 100 != 0) || i % 400 == 0;
        int i11 = 29;
        if (this.f19882j == this.f19883k && this.f19884l == this.f19885m) {
            int i12 = i2 + 1;
            if (asList.contains(String.valueOf(i12))) {
                if (this.f19887o > 31) {
                    this.f19887o = 31;
                }
                this.f19876d.setAdapter(new NumericWheelAdapter(this.f19886n, this.f19887o));
            } else if (asList2.contains(String.valueOf(i12))) {
                if (this.f19887o > 30) {
                    this.f19887o = 30;
                }
                this.f19876d.setAdapter(new NumericWheelAdapter(this.f19886n, this.f19887o));
            } else if (z) {
                if (this.f19887o > 29) {
                    this.f19887o = 29;
                }
                this.f19876d.setAdapter(new NumericWheelAdapter(this.f19886n, this.f19887o));
            } else {
                if (this.f19887o > 28) {
                    this.f19887o = 28;
                }
                this.f19876d.setAdapter(new NumericWheelAdapter(this.f19886n, this.f19887o));
            }
            this.f19876d.setCurrentItem(i3 - this.f19886n);
        } else if (i == this.f19882j && (i8 = i2 + 1) == this.f19884l) {
            if (asList.contains(String.valueOf(i8))) {
                this.f19876d.setAdapter(new NumericWheelAdapter(this.f19886n, 31));
            } else if (asList2.contains(String.valueOf(i8))) {
                this.f19876d.setAdapter(new NumericWheelAdapter(this.f19886n, 30));
            } else {
                WheelView wheelView = this.f19876d;
                int i13 = this.f19886n;
                if (!z) {
                    i11 = 28;
                }
                wheelView.setAdapter(new NumericWheelAdapter(i13, i11));
            }
            this.f19876d.setCurrentItem(i3 - this.f19886n);
        } else if (i == this.f19883k && (i7 = i2 + 1) == this.f19885m) {
            if (asList.contains(String.valueOf(i7))) {
                if (this.f19887o > 31) {
                    this.f19887o = 31;
                }
                this.f19876d.setAdapter(new NumericWheelAdapter(1, this.f19887o));
            } else if (asList2.contains(String.valueOf(i7))) {
                if (this.f19887o > 30) {
                    this.f19887o = 30;
                }
                this.f19876d.setAdapter(new NumericWheelAdapter(1, this.f19887o));
            } else if (z) {
                if (this.f19887o > 29) {
                    this.f19887o = 29;
                }
                this.f19876d.setAdapter(new NumericWheelAdapter(1, this.f19887o));
            } else {
                if (this.f19887o > 28) {
                    this.f19887o = 28;
                }
                this.f19876d.setAdapter(new NumericWheelAdapter(1, this.f19887o));
            }
            this.f19876d.setCurrentItem(i3 - 1);
        } else {
            int i14 = i2 + 1;
            if (asList.contains(String.valueOf(i14))) {
                this.f19876d.setAdapter(new NumericWheelAdapter(1, 31));
            } else if (asList2.contains(String.valueOf(i14))) {
                this.f19876d.setAdapter(new NumericWheelAdapter(1, 30));
            } else {
                WheelView wheelView2 = this.f19876d;
                int i15 = this.f19886n;
                if (!z) {
                    i11 = 28;
                }
                wheelView2.setAdapter(new NumericWheelAdapter(i15, i11));
            }
            this.f19876d.setCurrentItem(i3 - 1);
        }
        this.f19876d.setGravity(this.f19880h);
        this.f19877e = (WheelView) this.f19873a.findViewById(R$id.hour);
        this.f19877e.setAdapter(new NumericWheelAdapter(0, 23));
        this.f19877e.setCurrentItem(i4);
        this.f19877e.setGravity(this.f19880h);
        this.f19878f = (WheelView) this.f19873a.findViewById(R$id.min);
        this.f19878f.setAdapter(new NumericWheelAdapter(0, 59));
        this.f19878f.setCurrentItem(i5);
        this.f19878f.setGravity(this.f19880h);
        this.f19879g = (WheelView) this.f19873a.findViewById(R$id.second);
        this.f19879g.setAdapter(new NumericWheelAdapter(0, 59));
        this.f19879g.setCurrentItem(i6);
        this.f19879g.setGravity(this.f19880h);
        this.f19874b.setOnItemSelectedListener(new C5932c(asList, asList2));
        this.f19875c.setOnItemSelectedListener(new C5933d(asList, asList2));
        m1853a(this.f19876d);
        m1853a(this.f19877e);
        m1853a(this.f19878f);
        m1853a(this.f19879g);
        boolean[] zArr = this.f19881i;
        if (zArr.length == 6) {
            int i16 = 8;
            this.f19874b.setVisibility(zArr[0] ? 0 : 8);
            this.f19875c.setVisibility(this.f19881i[1] ? 0 : 8);
            this.f19876d.setVisibility(this.f19881i[2] ? 0 : 8);
            this.f19877e.setVisibility(this.f19881i[3] ? 0 : 8);
            this.f19878f.setVisibility(this.f19881i[4] ? 0 : 8);
            WheelView wheelView3 = this.f19879g;
            if (this.f19881i[5]) {
                i16 = 0;
            }
            wheelView3.setVisibility(i16);
            m1840c();
            return;
        }
        throw new IllegalArgumentException("type[] length is not 6");
    }

    /* renamed from: c */
    public final void m1840c() {
        this.f19876d.setTextSize(this.f19889q);
        this.f19875c.setTextSize(this.f19889q);
        this.f19874b.setTextSize(this.f19889q);
        this.f19877e.setTextSize(this.f19889q);
        this.f19878f.setTextSize(this.f19889q);
        this.f19879g.setTextSize(this.f19889q);
    }

    /* renamed from: d */
    public void m1833d(boolean z) {
        this.f19890r = z;
    }

    /* renamed from: e */
    public void m1832e(int i) {
        this.f19876d.setTextColorCenter(i);
        this.f19875c.setTextColorCenter(i);
        this.f19874b.setTextColorCenter(i);
        this.f19877e.setTextColorCenter(i);
        this.f19878f.setTextColorCenter(i);
        this.f19879g.setTextColorCenter(i);
    }

    /* renamed from: f */
    public void m1830f(int i) {
        this.f19876d.setTextColorOut(i);
        this.f19875c.setTextColorOut(i);
        this.f19874b.setTextColorOut(i);
        this.f19877e.setTextColorOut(i);
        this.f19878f.setTextColorOut(i);
        this.f19879g.setTextColorOut(i);
    }

    /* renamed from: d */
    public void m1835d(int i) {
        this.f19882j = i;
    }

    /* renamed from: a */
    public void m1857a(int i, int i2, int i3, int i4, int i5, int i6) {
        if (this.f19890r) {
            int[] c = LunarCalendar.m1925c(i, i2 + 1, i3);
            m1855a(c[0], c[1] - 1, c[2], c[3] == 1, i4, i5, i6);
            return;
        }
        m1843b(i, i2, i3, i4, i5, i6);
    }

    /* renamed from: a */
    public final void m1855a(int i, int i2, int i3, boolean z, int i4, int i5, int i6) {
        this.f19874b = (WheelView) this.f19873a.findViewById(R$id.year);
        this.f19874b.setAdapter(new ArrayWheelAdapter(ChinaDate.m1935a(this.f19882j, this.f19883k)));
        this.f19874b.setLabel("");
        this.f19874b.setCurrentItem(i - this.f19882j);
        this.f19874b.setGravity(this.f19880h);
        this.f19875c = (WheelView) this.f19873a.findViewById(R$id.month);
        this.f19875c.setAdapter(new ArrayWheelAdapter(ChinaDate.m1931d(i)));
        this.f19875c.setLabel("");
        int f = ChinaDate.m1929f(i);
        if (f == 0 || (i2 <= f - 1 && !z)) {
            this.f19875c.setCurrentItem(i2);
        } else {
            this.f19875c.setCurrentItem(i2 + 1);
        }
        this.f19875c.setGravity(this.f19880h);
        this.f19876d = (WheelView) this.f19873a.findViewById(R$id.day);
        if (ChinaDate.m1929f(i) == 0) {
            this.f19876d.setAdapter(new ArrayWheelAdapter(ChinaDate.m1934b(ChinaDate.m1933b(i, i2))));
        } else {
            this.f19876d.setAdapter(new ArrayWheelAdapter(ChinaDate.m1934b(ChinaDate.m1930e(i))));
        }
        this.f19876d.setLabel("");
        this.f19876d.setCurrentItem(i3 - 1);
        this.f19876d.setGravity(this.f19880h);
        this.f19877e = (WheelView) this.f19873a.findViewById(R$id.hour);
        this.f19877e.setAdapter(new NumericWheelAdapter(0, 23));
        this.f19877e.setCurrentItem(i4);
        this.f19877e.setGravity(this.f19880h);
        this.f19878f = (WheelView) this.f19873a.findViewById(R$id.min);
        this.f19878f.setAdapter(new NumericWheelAdapter(0, 59));
        this.f19878f.setCurrentItem(i5);
        this.f19878f.setGravity(this.f19880h);
        this.f19879g = (WheelView) this.f19873a.findViewById(R$id.second);
        this.f19879g.setAdapter(new NumericWheelAdapter(0, 59));
        this.f19879g.setCurrentItem(i5);
        this.f19879g.setGravity(this.f19880h);
        this.f19874b.setOnItemSelectedListener(new C5930a());
        this.f19875c.setOnItemSelectedListener(new C5931b());
        m1853a(this.f19876d);
        m1853a(this.f19877e);
        m1853a(this.f19878f);
        m1853a(this.f19879g);
        boolean[] zArr = this.f19881i;
        if (zArr.length == 6) {
            int i7 = 8;
            this.f19874b.setVisibility(zArr[0] ? 0 : 8);
            this.f19875c.setVisibility(this.f19881i[1] ? 0 : 8);
            this.f19876d.setVisibility(this.f19881i[2] ? 0 : 8);
            this.f19877e.setVisibility(this.f19881i[3] ? 0 : 8);
            this.f19878f.setVisibility(this.f19881i[4] ? 0 : 8);
            WheelView wheelView = this.f19879g;
            if (this.f19881i[5]) {
                i7 = 0;
            }
            wheelView.setVisibility(i7);
            m1840c();
            return;
        }
        throw new RuntimeException("type[] length is not 6");
    }

    /* renamed from: c */
    public void m1838c(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f19874b.setTextXOffset(i);
        this.f19875c.setTextXOffset(i2);
        this.f19876d.setTextXOffset(i3);
        this.f19877e.setTextXOffset(i4);
        this.f19878f.setTextXOffset(i5);
        this.f19879g.setTextXOffset(i6);
    }

    /* renamed from: c */
    public void m1836c(boolean z) {
        this.f19874b.setCyclic(z);
        this.f19875c.setCyclic(z);
        this.f19876d.setCyclic(z);
        this.f19877e.setCyclic(z);
        this.f19878f.setCyclic(z);
        this.f19879g.setCyclic(z);
    }

    /* renamed from: c */
    public void m1839c(int i) {
        this.f19876d.setItemsVisibleCount(i);
        this.f19875c.setItemsVisibleCount(i);
        this.f19874b.setItemsVisibleCount(i);
        this.f19877e.setItemsVisibleCount(i);
        this.f19878f.setItemsVisibleCount(i);
        this.f19879g.setItemsVisibleCount(i);
    }

    /* renamed from: a */
    public final void m1853a(WheelView wheelView) {
        if (this.f19891s != null) {
            wheelView.setOnItemSelectedListener(new C5934e());
        }
    }

    /* renamed from: a */
    public final void m1856a(int i, int i2, int i3, int i4, List<String> list, List<String> list2) {
        int currentItem = this.f19876d.getCurrentItem();
        if (list.contains(String.valueOf(i2))) {
            int i5 = 31;
            if (i4 <= 31) {
                i5 = i4;
            }
            this.f19876d.setAdapter(new NumericWheelAdapter(i3, i5));
        } else if (list2.contains(String.valueOf(i2))) {
            int i6 = 30;
            if (i4 <= 30) {
                i6 = i4;
            }
            this.f19876d.setAdapter(new NumericWheelAdapter(i3, i6));
        } else if ((i % 4 != 0 || i % 100 == 0) && i % 400 != 0) {
            int i7 = 28;
            if (i4 <= 28) {
                i7 = i4;
            }
            this.f19876d.setAdapter(new NumericWheelAdapter(i3, i7));
        } else {
            int i8 = 29;
            if (i4 <= 29) {
                i8 = i4;
            }
            this.f19876d.setAdapter(new NumericWheelAdapter(i3, i8));
        }
        if (currentItem > this.f19876d.getAdapter().mo1971a() - 1) {
            this.f19876d.setCurrentItem(this.f19876d.getAdapter().mo1971a() - 1);
        }
    }

    /* renamed from: a */
    public void m1848a(String str, String str2, String str3, String str4, String str5, String str6) {
        if (!this.f19890r) {
            if (str != null) {
                this.f19874b.setLabel(str);
            } else {
                this.f19874b.setLabel(this.f19873a.getContext().getString(R$string.fq_pickerview_year));
            }
            if (str2 != null) {
                this.f19875c.setLabel(str2);
            } else {
                this.f19875c.setLabel(this.f19873a.getContext().getString(R$string.fq_pickerview_month));
            }
            if (str3 != null) {
                this.f19876d.setLabel(str3);
            } else {
                this.f19876d.setLabel(this.f19873a.getContext().getString(R$string.fq_pickerview_day));
            }
            if (str4 != null) {
                this.f19877e.setLabel(str4);
            } else {
                this.f19877e.setLabel(this.f19873a.getContext().getString(R$string.fq_pickerview_hours));
            }
            if (str5 != null) {
                this.f19878f.setLabel(str5);
            } else {
                this.f19878f.setLabel(this.f19873a.getContext().getString(R$string.fq_pickerview_minutes));
            }
            if (str6 != null) {
                this.f19879g.setLabel(str6);
            } else {
                this.f19879g.setLabel(this.f19873a.getContext().getString(R$string.fq_pickerview_seconds));
            }
        }
    }

    /* renamed from: a */
    public final String m1860a() {
        boolean z;
        int i;
        int currentItem;
        StringBuilder sb = new StringBuilder();
        int currentItem2 = this.f19874b.getCurrentItem() + this.f19882j;
        if (ChinaDate.m1929f(currentItem2) == 0) {
            currentItem = this.f19875c.getCurrentItem();
        } else if ((this.f19875c.getCurrentItem() + 1) - ChinaDate.m1929f(currentItem2) <= 0) {
            currentItem = this.f19875c.getCurrentItem();
        } else if ((this.f19875c.getCurrentItem() + 1) - ChinaDate.m1929f(currentItem2) == 1) {
            i = this.f19875c.getCurrentItem();
            z = true;
            int[] a = LunarCalendar.m1927a(currentItem2, i, this.f19876d.getCurrentItem() + 1, z);
            sb.append(a[0]);
            sb.append("-");
            sb.append(a[1]);
            sb.append("-");
            sb.append(a[2]);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(this.f19877e.getCurrentItem());
            sb.append(":");
            sb.append(this.f19878f.getCurrentItem());
            sb.append(":");
            sb.append(this.f19879g.getCurrentItem());
            return sb.toString();
        } else {
            i = this.f19875c.getCurrentItem();
            z = false;
            int[] a2 = LunarCalendar.m1927a(currentItem2, i, this.f19876d.getCurrentItem() + 1, z);
            sb.append(a2[0]);
            sb.append("-");
            sb.append(a2[1]);
            sb.append("-");
            sb.append(a2[2]);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(this.f19877e.getCurrentItem());
            sb.append(":");
            sb.append(this.f19878f.getCurrentItem());
            sb.append(":");
            sb.append(this.f19879g.getCurrentItem());
            return sb.toString();
        }
        i = currentItem + 1;
        z = false;
        int[] a22 = LunarCalendar.m1927a(currentItem2, i, this.f19876d.getCurrentItem() + 1, z);
        sb.append(a22[0]);
        sb.append("-");
        sb.append(a22[1]);
        sb.append("-");
        sb.append(a22[2]);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(this.f19877e.getCurrentItem());
        sb.append(":");
        sb.append(this.f19878f.getCurrentItem());
        sb.append(":");
        sb.append(this.f19879g.getCurrentItem());
        return sb.toString();
    }

    /* renamed from: b */
    public String m1845b() {
        if (this.f19890r) {
            return m1860a();
        }
        StringBuilder sb = new StringBuilder();
        if (this.f19888p == this.f19882j) {
            int currentItem = this.f19875c.getCurrentItem();
            int i = this.f19884l;
            if (currentItem + i == i) {
                sb.append(this.f19874b.getCurrentItem() + this.f19882j);
                sb.append("-");
                sb.append(this.f19875c.getCurrentItem() + this.f19884l);
                sb.append("-");
                sb.append(this.f19876d.getCurrentItem() + this.f19886n);
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb.append(this.f19877e.getCurrentItem());
                sb.append(":");
                sb.append(this.f19878f.getCurrentItem());
                sb.append(":");
                sb.append(this.f19879g.getCurrentItem());
            } else {
                sb.append(this.f19874b.getCurrentItem() + this.f19882j);
                sb.append("-");
                sb.append(this.f19875c.getCurrentItem() + this.f19884l);
                sb.append("-");
                sb.append(this.f19876d.getCurrentItem() + 1);
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb.append(this.f19877e.getCurrentItem());
                sb.append(":");
                sb.append(this.f19878f.getCurrentItem());
                sb.append(":");
                sb.append(this.f19879g.getCurrentItem());
            }
        } else {
            sb.append(this.f19874b.getCurrentItem() + this.f19882j);
            sb.append("-");
            sb.append(this.f19875c.getCurrentItem() + 1);
            sb.append("-");
            sb.append(this.f19876d.getCurrentItem() + 1);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(this.f19877e.getCurrentItem());
            sb.append(":");
            sb.append(this.f19878f.getCurrentItem());
            sb.append(":");
            sb.append(this.f19879g.getCurrentItem());
        }
        return sb.toString();
    }

    /* renamed from: a */
    public void m1847a(Calendar calendar, Calendar calendar2) {
        if (calendar == null && calendar2 != null) {
            int i = calendar2.get(1);
            int i2 = calendar2.get(2) + 1;
            int i3 = calendar2.get(5);
            int i4 = this.f19882j;
            if (i > i4) {
                this.f19883k = i;
                this.f19885m = i2;
                this.f19887o = i3;
            } else if (i == i4) {
                int i5 = this.f19884l;
                if (i2 > i5) {
                    this.f19883k = i;
                    this.f19885m = i2;
                    this.f19887o = i3;
                } else if (i2 == i5 && i3 > this.f19886n) {
                    this.f19883k = i;
                    this.f19885m = i2;
                    this.f19887o = i3;
                }
            }
        } else if (calendar != null && calendar2 == null) {
            int i6 = calendar.get(1);
            int i7 = calendar.get(2) + 1;
            int i8 = calendar.get(5);
            int i9 = this.f19883k;
            if (i6 < i9) {
                this.f19884l = i7;
                this.f19886n = i8;
                this.f19882j = i6;
            } else if (i6 == i9) {
                int i10 = this.f19885m;
                if (i7 < i10) {
                    this.f19884l = i7;
                    this.f19886n = i8;
                    this.f19882j = i6;
                } else if (i7 == i10 && i8 < this.f19887o) {
                    this.f19884l = i7;
                    this.f19886n = i8;
                    this.f19882j = i6;
                }
            }
        } else if (calendar != null && calendar2 != null) {
            this.f19882j = calendar.get(1);
            this.f19883k = calendar2.get(1);
            this.f19884l = calendar.get(2) + 1;
            this.f19885m = calendar2.get(2) + 1;
            this.f19886n = calendar.get(5);
            this.f19887o = calendar2.get(5);
        }
    }

    /* renamed from: b */
    public void m1844b(int i) {
        this.f19883k = i;
    }

    /* renamed from: b */
    public void m1841b(boolean z) {
        this.f19876d.setAlphaGradient(z);
        this.f19875c.setAlphaGradient(z);
        this.f19874b.setAlphaGradient(z);
        this.f19877e.setAlphaGradient(z);
        this.f19878f.setAlphaGradient(z);
        this.f19879g.setAlphaGradient(z);
    }

    /* renamed from: a */
    public void m1859a(float f) {
        this.f19876d.setLineSpacingMultiplier(f);
        this.f19875c.setLineSpacingMultiplier(f);
        this.f19874b.setLineSpacingMultiplier(f);
        this.f19877e.setLineSpacingMultiplier(f);
        this.f19878f.setLineSpacingMultiplier(f);
        this.f19879g.setLineSpacingMultiplier(f);
    }

    /* renamed from: a */
    public void m1858a(int i) {
        this.f19876d.setDividerColor(i);
        this.f19875c.setDividerColor(i);
        this.f19874b.setDividerColor(i);
        this.f19877e.setDividerColor(i);
        this.f19878f.setDividerColor(i);
        this.f19879g.setDividerColor(i);
    }

    /* renamed from: a */
    public void m1854a(WheelView.DividerType dividerType) {
        this.f19876d.setDividerType(dividerType);
        this.f19875c.setDividerType(dividerType);
        this.f19874b.setDividerType(dividerType);
        this.f19877e.setDividerType(dividerType);
        this.f19878f.setDividerType(dividerType);
        this.f19879g.setDividerType(dividerType);
    }

    /* renamed from: a */
    public void m1846a(boolean z) {
        this.f19876d.m13698a(z);
        this.f19875c.m13698a(z);
        this.f19874b.m13698a(z);
        this.f19877e.m13698a(z);
        this.f19878f.m13698a(z);
        this.f19879g.m13698a(z);
    }

    /* renamed from: a */
    public void m1852a(ISelectTimeCallback cVar) {
        this.f19891s = cVar;
    }
}
