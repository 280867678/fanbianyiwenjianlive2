package com.bigkoo.pickerview.p115f;

import android.view.View;
import com.bigkoo.pickerview.C3495R;
import com.bigkoo.pickerview.p110a.C3501a;
import com.bigkoo.pickerview.p110a.C3502b;
import com.bigkoo.pickerview.p113d.AbstractC3507b;
import com.bigkoo.pickerview.p114e.C3513a;
import com.bigkoo.pickerview.p114e.C3514b;
import com.contrarywind.p134c.AbstractC4105b;
import com.contrarywind.view.WheelView;
import com.one.cucumber.constants.AbstractC8888a;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

/* renamed from: com.bigkoo.pickerview.f.e */
/* loaded from: classes2.dex */
public class C3533e {

    /* renamed from: a */
    public static DateFormat f10552a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: k */
    private static final int f10553k = 1900;

    /* renamed from: l */
    private static final int f10554l = 2100;

    /* renamed from: m */
    private static final int f10555m = 1;

    /* renamed from: n */
    private static final int f10556n = 12;

    /* renamed from: o */
    private static final int f10557o = 1;

    /* renamed from: p */
    private static final int f10558p = 31;

    /* renamed from: b */
    private View f10559b;

    /* renamed from: c */
    private WheelView f10560c;

    /* renamed from: d */
    private WheelView f10561d;

    /* renamed from: e */
    private WheelView f10562e;

    /* renamed from: f */
    private WheelView f10563f;

    /* renamed from: g */
    private WheelView f10564g;

    /* renamed from: h */
    private WheelView f10565h;

    /* renamed from: i */
    private int f10566i;

    /* renamed from: j */
    private boolean[] f10567j;

    /* renamed from: w */
    private int f10574w;

    /* renamed from: x */
    private int f10575x;

    /* renamed from: z */
    private AbstractC3507b f10577z;

    /* renamed from: q */
    private int f10568q = 1900;

    /* renamed from: r */
    private int f10569r = f10554l;

    /* renamed from: s */
    private int f10570s = 1;

    /* renamed from: t */
    private int f10571t = 12;

    /* renamed from: u */
    private int f10572u = 1;

    /* renamed from: v */
    private int f10573v = 31;

    /* renamed from: y */
    private boolean f10576y = false;

    public C3533e(View view, boolean[] zArr, int i, int i2) {
        this.f10559b = view;
        this.f10567j = zArr;
        this.f10566i = i;
        this.f10575x = i2;
    }

    /* renamed from: a */
    public void m60112a(boolean z) {
        this.f10576y = z;
    }

    /* renamed from: a */
    public boolean m60127a() {
        return this.f10576y;
    }

    /* renamed from: a */
    public void m60124a(int i, int i2, int i3) {
        m60123a(i, i2, i3, 0, 0, 0);
    }

    /* renamed from: a */
    public void m60123a(int i, int i2, int i3, int i4, int i5, int i6) {
        if (this.f10576y) {
            int[] a = C3514b.m60219a(i, i2 + 1, i3);
            m60121a(a[0], a[1] - 1, a[2], a[3] == 1, i4, i5, i6);
            return;
        }
        m60104c(i, i2, i3, i4, i5, i6);
    }

    /* renamed from: a */
    private void m60121a(int i, int i2, int i3, boolean z, int i4, int i5, int i6) {
        this.f10560c = (WheelView) this.f10559b.findViewById(C3495R.C3498id.year);
        this.f10560c.setAdapter(new C3501a(C3513a.m60231b(this.f10568q, this.f10569r)));
        this.f10560c.setLabel("");
        this.f10560c.setCurrentItem(i - this.f10568q);
        this.f10560c.setGravity(this.f10566i);
        this.f10561d = (WheelView) this.f10559b.findViewById(C3495R.C3498id.month);
        this.f10561d.setAdapter(new C3501a(C3513a.m60225g(i)));
        this.f10561d.setLabel("");
        int b = C3513a.m60232b(i);
        if (b == 0 || (i2 <= b - 1 && !z)) {
            this.f10561d.setCurrentItem(i2);
        } else {
            this.f10561d.setCurrentItem(i2 + 1);
        }
        this.f10561d.setGravity(this.f10566i);
        this.f10562e = (WheelView) this.f10559b.findViewById(C3495R.C3498id.day);
        if (C3513a.m60232b(i) == 0) {
            this.f10562e.setAdapter(new C3501a(C3513a.m60224h(C3513a.m60234a(i, i2))));
        } else {
            this.f10562e.setAdapter(new C3501a(C3513a.m60224h(C3513a.m60235a(i))));
        }
        this.f10562e.setLabel("");
        this.f10562e.setCurrentItem(i3 - 1);
        this.f10562e.setGravity(this.f10566i);
        this.f10563f = (WheelView) this.f10559b.findViewById(C3495R.C3498id.hour);
        this.f10563f.setAdapter(new C3502b(0, 23));
        this.f10563f.setCurrentItem(i4);
        this.f10563f.setGravity(this.f10566i);
        this.f10564g = (WheelView) this.f10559b.findViewById(C3495R.C3498id.min);
        this.f10564g.setAdapter(new C3502b(0, 59));
        this.f10564g.setCurrentItem(i5);
        this.f10564g.setGravity(this.f10566i);
        this.f10565h = (WheelView) this.f10559b.findViewById(C3495R.C3498id.second);
        this.f10565h.setAdapter(new C3502b(0, 59));
        this.f10565h.setCurrentItem(i5);
        this.f10565h.setGravity(this.f10566i);
        this.f10560c.setOnItemSelectedListener(new AbstractC4105b() { // from class: com.bigkoo.pickerview.f.e.1
            @Override // com.contrarywind.p134c.AbstractC4105b
            /* renamed from: a */
            public void mo56905a(int i7) {
                int i8;
                int i9 = i7 + C3533e.this.f10568q;
                C3533e.this.f10561d.setAdapter(new C3501a(C3513a.m60225g(i9)));
                if (C3513a.m60232b(i9) == 0 || C3533e.this.f10561d.getCurrentItem() <= C3513a.m60232b(i9) - 1) {
                    C3533e.this.f10561d.setCurrentItem(C3533e.this.f10561d.getCurrentItem());
                } else {
                    C3533e.this.f10561d.setCurrentItem(C3533e.this.f10561d.getCurrentItem() + 1);
                }
                int currentItem = C3533e.this.f10562e.getCurrentItem();
                if (C3513a.m60232b(i9) == 0 || C3533e.this.f10561d.getCurrentItem() <= C3513a.m60232b(i9) - 1) {
                    C3533e.this.f10562e.setAdapter(new C3501a(C3513a.m60224h(C3513a.m60234a(i9, C3533e.this.f10561d.getCurrentItem() + 1))));
                    i8 = C3513a.m60234a(i9, C3533e.this.f10561d.getCurrentItem() + 1);
                } else if (C3533e.this.f10561d.getCurrentItem() == C3513a.m60232b(i9) + 1) {
                    C3533e.this.f10562e.setAdapter(new C3501a(C3513a.m60224h(C3513a.m60235a(i9))));
                    i8 = C3513a.m60235a(i9);
                } else {
                    C3533e.this.f10562e.setAdapter(new C3501a(C3513a.m60224h(C3513a.m60234a(i9, C3533e.this.f10561d.getCurrentItem()))));
                    i8 = C3513a.m60234a(i9, C3533e.this.f10561d.getCurrentItem());
                }
                int i10 = i8 - 1;
                if (currentItem > i10) {
                    C3533e.this.f10562e.setCurrentItem(i10);
                }
                if (C3533e.this.f10577z != null) {
                    C3533e.this.f10577z.mo60159a();
                }
            }
        });
        this.f10561d.setOnItemSelectedListener(new AbstractC4105b() { // from class: com.bigkoo.pickerview.f.e.2
            @Override // com.contrarywind.p134c.AbstractC4105b
            /* renamed from: a */
            public void mo56905a(int i7) {
                int i8;
                int currentItem = C3533e.this.f10560c.getCurrentItem() + C3533e.this.f10568q;
                int currentItem2 = C3533e.this.f10562e.getCurrentItem();
                if (C3513a.m60232b(currentItem) == 0 || i7 <= C3513a.m60232b(currentItem) - 1) {
                    int i9 = i7 + 1;
                    C3533e.this.f10562e.setAdapter(new C3501a(C3513a.m60224h(C3513a.m60234a(currentItem, i9))));
                    i8 = C3513a.m60234a(currentItem, i9);
                } else if (C3533e.this.f10561d.getCurrentItem() == C3513a.m60232b(currentItem) + 1) {
                    C3533e.this.f10562e.setAdapter(new C3501a(C3513a.m60224h(C3513a.m60235a(currentItem))));
                    i8 = C3513a.m60235a(currentItem);
                } else {
                    C3533e.this.f10562e.setAdapter(new C3501a(C3513a.m60224h(C3513a.m60234a(currentItem, i7))));
                    i8 = C3513a.m60234a(currentItem, i7);
                }
                int i10 = i8 - 1;
                if (currentItem2 > i10) {
                    C3533e.this.f10562e.setCurrentItem(i10);
                }
                if (C3533e.this.f10577z != null) {
                    C3533e.this.f10577z.mo60159a();
                }
            }
        });
        m60115a(this.f10562e);
        m60115a(this.f10563f);
        m60115a(this.f10564g);
        m60115a(this.f10565h);
        boolean[] zArr = this.f10567j;
        if (zArr.length == 6) {
            int i7 = 8;
            this.f10560c.setVisibility(zArr[0] ? 0 : 8);
            this.f10561d.setVisibility(this.f10567j[1] ? 0 : 8);
            this.f10562e.setVisibility(this.f10567j[2] ? 0 : 8);
            this.f10563f.setVisibility(this.f10567j[3] ? 0 : 8);
            this.f10564g.setVisibility(this.f10567j[4] ? 0 : 8);
            WheelView wheelView = this.f10565h;
            if (this.f10567j[5]) {
                i7 = 0;
            }
            wheelView.setVisibility(i7);
            m60094f();
            return;
        }
        throw new RuntimeException("type[] length is not 6");
    }

    /* renamed from: c */
    private void m60104c(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        String[] strArr = {"1", "3", "5", "7", AbstractC8888a.f28878h, "10", AbstractC8888a.f28882l};
        String[] strArr2 = {"4", AbstractC8888a.f28876f, AbstractC8888a.f28879i, AbstractC8888a.f28881k};
        final List asList = Arrays.asList(strArr);
        final List asList2 = Arrays.asList(strArr2);
        this.f10574w = i;
        this.f10560c = (WheelView) this.f10559b.findViewById(C3495R.C3498id.year);
        this.f10560c.setAdapter(new C3502b(this.f10568q, this.f10569r));
        this.f10560c.setCurrentItem(i - this.f10568q);
        this.f10560c.setGravity(this.f10566i);
        this.f10561d = (WheelView) this.f10559b.findViewById(C3495R.C3498id.month);
        int i9 = this.f10568q;
        int i10 = this.f10569r;
        if (i9 == i10) {
            this.f10561d.setAdapter(new C3502b(this.f10570s, this.f10571t));
            this.f10561d.setCurrentItem((i2 + 1) - this.f10570s);
        } else if (i == i9) {
            this.f10561d.setAdapter(new C3502b(this.f10570s, 12));
            this.f10561d.setCurrentItem((i2 + 1) - this.f10570s);
        } else if (i == i10) {
            this.f10561d.setAdapter(new C3502b(1, this.f10571t));
            this.f10561d.setCurrentItem(i2);
        } else {
            this.f10561d.setAdapter(new C3502b(1, 12));
            this.f10561d.setCurrentItem(i2);
        }
        this.f10561d.setGravity(this.f10566i);
        this.f10562e = (WheelView) this.f10559b.findViewById(C3495R.C3498id.day);
        boolean z = (i % 4 == 0 && i % 100 != 0) || i % 400 == 0;
        int i11 = 29;
        if (this.f10568q == this.f10569r && this.f10570s == this.f10571t) {
            int i12 = i2 + 1;
            if (asList.contains(String.valueOf(i12))) {
                if (this.f10573v > 31) {
                    this.f10573v = 31;
                }
                this.f10562e.setAdapter(new C3502b(this.f10572u, this.f10573v));
            } else if (asList2.contains(String.valueOf(i12))) {
                if (this.f10573v > 30) {
                    this.f10573v = 30;
                }
                this.f10562e.setAdapter(new C3502b(this.f10572u, this.f10573v));
            } else if (z) {
                if (this.f10573v > 29) {
                    this.f10573v = 29;
                }
                this.f10562e.setAdapter(new C3502b(this.f10572u, this.f10573v));
            } else {
                if (this.f10573v > 28) {
                    this.f10573v = 28;
                }
                this.f10562e.setAdapter(new C3502b(this.f10572u, this.f10573v));
            }
            this.f10562e.setCurrentItem(i3 - this.f10572u);
        } else if (i == this.f10568q && (i8 = i2 + 1) == this.f10570s) {
            if (asList.contains(String.valueOf(i8))) {
                this.f10562e.setAdapter(new C3502b(this.f10572u, 31));
            } else if (asList2.contains(String.valueOf(i8))) {
                this.f10562e.setAdapter(new C3502b(this.f10572u, 30));
            } else {
                WheelView wheelView = this.f10562e;
                int i13 = this.f10572u;
                if (!z) {
                    i11 = 28;
                }
                wheelView.setAdapter(new C3502b(i13, i11));
            }
            this.f10562e.setCurrentItem(i3 - this.f10572u);
        } else if (i == this.f10569r && (i7 = i2 + 1) == this.f10571t) {
            if (asList.contains(String.valueOf(i7))) {
                if (this.f10573v > 31) {
                    this.f10573v = 31;
                }
                this.f10562e.setAdapter(new C3502b(1, this.f10573v));
            } else if (asList2.contains(String.valueOf(i7))) {
                if (this.f10573v > 30) {
                    this.f10573v = 30;
                }
                this.f10562e.setAdapter(new C3502b(1, this.f10573v));
            } else if (z) {
                if (this.f10573v > 29) {
                    this.f10573v = 29;
                }
                this.f10562e.setAdapter(new C3502b(1, this.f10573v));
            } else {
                if (this.f10573v > 28) {
                    this.f10573v = 28;
                }
                this.f10562e.setAdapter(new C3502b(1, this.f10573v));
            }
            this.f10562e.setCurrentItem(i3 - 1);
        } else {
            int i14 = i2 + 1;
            if (asList.contains(String.valueOf(i14))) {
                this.f10562e.setAdapter(new C3502b(1, 31));
            } else if (asList2.contains(String.valueOf(i14))) {
                this.f10562e.setAdapter(new C3502b(1, 30));
            } else {
                WheelView wheelView2 = this.f10562e;
                int i15 = this.f10572u;
                if (!z) {
                    i11 = 28;
                }
                wheelView2.setAdapter(new C3502b(i15, i11));
            }
            this.f10562e.setCurrentItem(i3 - 1);
        }
        this.f10562e.setGravity(this.f10566i);
        this.f10563f = (WheelView) this.f10559b.findViewById(C3495R.C3498id.hour);
        this.f10563f.setAdapter(new C3502b(0, 23));
        this.f10563f.setCurrentItem(i4);
        this.f10563f.setGravity(this.f10566i);
        this.f10564g = (WheelView) this.f10559b.findViewById(C3495R.C3498id.min);
        this.f10564g.setAdapter(new C3502b(0, 59));
        this.f10564g.setCurrentItem(i5);
        this.f10564g.setGravity(this.f10566i);
        this.f10565h = (WheelView) this.f10559b.findViewById(C3495R.C3498id.second);
        this.f10565h.setAdapter(new C3502b(0, 59));
        this.f10565h.setCurrentItem(i6);
        this.f10565h.setGravity(this.f10566i);
        this.f10560c.setOnItemSelectedListener(new AbstractC4105b() { // from class: com.bigkoo.pickerview.f.e.3
            @Override // com.contrarywind.p134c.AbstractC4105b
            /* renamed from: a */
            public void mo56905a(int i16) {
                int i17 = i16 + C3533e.this.f10568q;
                C3533e.this.f10574w = i17;
                int currentItem = C3533e.this.f10561d.getCurrentItem();
                if (C3533e.this.f10568q == C3533e.this.f10569r) {
                    C3533e.this.f10561d.setAdapter(new C3502b(C3533e.this.f10570s, C3533e.this.f10571t));
                    if (currentItem > C3533e.this.f10561d.getAdapter().mo56908a() - 1) {
                        currentItem = C3533e.this.f10561d.getAdapter().mo56908a() - 1;
                        C3533e.this.f10561d.setCurrentItem(currentItem);
                    }
                    int i18 = currentItem + C3533e.this.f10570s;
                    if (C3533e.this.f10570s == C3533e.this.f10571t) {
                        C3533e eVar = C3533e.this;
                        eVar.m60122a(i17, i18, eVar.f10572u, C3533e.this.f10573v, asList, asList2);
                    } else if (i18 == C3533e.this.f10570s) {
                        C3533e eVar2 = C3533e.this;
                        eVar2.m60122a(i17, i18, eVar2.f10572u, 31, asList, asList2);
                    } else if (i18 == C3533e.this.f10571t) {
                        C3533e eVar3 = C3533e.this;
                        eVar3.m60122a(i17, i18, 1, eVar3.f10573v, asList, asList2);
                    } else {
                        C3533e.this.m60122a(i17, i18, 1, 31, asList, asList2);
                    }
                } else if (i17 == C3533e.this.f10568q) {
                    C3533e.this.f10561d.setAdapter(new C3502b(C3533e.this.f10570s, 12));
                    if (currentItem > C3533e.this.f10561d.getAdapter().mo56908a() - 1) {
                        currentItem = C3533e.this.f10561d.getAdapter().mo56908a() - 1;
                        C3533e.this.f10561d.setCurrentItem(currentItem);
                    }
                    int i19 = currentItem + C3533e.this.f10570s;
                    if (i19 == C3533e.this.f10570s) {
                        C3533e eVar4 = C3533e.this;
                        eVar4.m60122a(i17, i19, eVar4.f10572u, 31, asList, asList2);
                    } else {
                        C3533e.this.m60122a(i17, i19, 1, 31, asList, asList2);
                    }
                } else if (i17 == C3533e.this.f10569r) {
                    C3533e.this.f10561d.setAdapter(new C3502b(1, C3533e.this.f10571t));
                    if (currentItem > C3533e.this.f10561d.getAdapter().mo56908a() - 1) {
                        currentItem = C3533e.this.f10561d.getAdapter().mo56908a() - 1;
                        C3533e.this.f10561d.setCurrentItem(currentItem);
                    }
                    int i20 = 1 + currentItem;
                    if (i20 == C3533e.this.f10571t) {
                        C3533e eVar5 = C3533e.this;
                        eVar5.m60122a(i17, i20, 1, eVar5.f10573v, asList, asList2);
                    } else {
                        C3533e.this.m60122a(i17, i20, 1, 31, asList, asList2);
                    }
                } else {
                    C3533e.this.f10561d.setAdapter(new C3502b(1, 12));
                    C3533e eVar6 = C3533e.this;
                    eVar6.m60122a(i17, 1 + eVar6.f10561d.getCurrentItem(), 1, 31, asList, asList2);
                }
                if (C3533e.this.f10577z != null) {
                    C3533e.this.f10577z.mo60159a();
                }
            }
        });
        this.f10561d.setOnItemSelectedListener(new AbstractC4105b() { // from class: com.bigkoo.pickerview.f.e.4
            @Override // com.contrarywind.p134c.AbstractC4105b
            /* renamed from: a */
            public void mo56905a(int i16) {
                int i17 = i16 + 1;
                if (C3533e.this.f10568q == C3533e.this.f10569r) {
                    int i18 = (i17 + C3533e.this.f10570s) - 1;
                    if (C3533e.this.f10570s == C3533e.this.f10571t) {
                        C3533e eVar = C3533e.this;
                        eVar.m60122a(eVar.f10574w, i18, C3533e.this.f10572u, C3533e.this.f10573v, asList, asList2);
                    } else if (C3533e.this.f10570s == i18) {
                        C3533e eVar2 = C3533e.this;
                        eVar2.m60122a(eVar2.f10574w, i18, C3533e.this.f10572u, 31, asList, asList2);
                    } else if (C3533e.this.f10571t == i18) {
                        C3533e eVar3 = C3533e.this;
                        eVar3.m60122a(eVar3.f10574w, i18, 1, C3533e.this.f10573v, asList, asList2);
                    } else {
                        C3533e eVar4 = C3533e.this;
                        eVar4.m60122a(eVar4.f10574w, i18, 1, 31, asList, asList2);
                    }
                } else if (C3533e.this.f10574w == C3533e.this.f10568q) {
                    int i19 = (i17 + C3533e.this.f10570s) - 1;
                    if (i19 == C3533e.this.f10570s) {
                        C3533e eVar5 = C3533e.this;
                        eVar5.m60122a(eVar5.f10574w, i19, C3533e.this.f10572u, 31, asList, asList2);
                    } else {
                        C3533e eVar6 = C3533e.this;
                        eVar6.m60122a(eVar6.f10574w, i19, 1, 31, asList, asList2);
                    }
                } else if (C3533e.this.f10574w != C3533e.this.f10569r) {
                    C3533e eVar7 = C3533e.this;
                    eVar7.m60122a(eVar7.f10574w, i17, 1, 31, asList, asList2);
                } else if (i17 == C3533e.this.f10571t) {
                    C3533e eVar8 = C3533e.this;
                    eVar8.m60122a(eVar8.f10574w, C3533e.this.f10561d.getCurrentItem() + 1, 1, C3533e.this.f10573v, asList, asList2);
                } else {
                    C3533e eVar9 = C3533e.this;
                    eVar9.m60122a(eVar9.f10574w, C3533e.this.f10561d.getCurrentItem() + 1, 1, 31, asList, asList2);
                }
                if (C3533e.this.f10577z != null) {
                    C3533e.this.f10577z.mo60159a();
                }
            }
        });
        m60115a(this.f10562e);
        m60115a(this.f10563f);
        m60115a(this.f10564g);
        m60115a(this.f10565h);
        boolean[] zArr = this.f10567j;
        if (zArr.length == 6) {
            int i16 = 8;
            this.f10560c.setVisibility(zArr[0] ? 0 : 8);
            this.f10561d.setVisibility(this.f10567j[1] ? 0 : 8);
            this.f10562e.setVisibility(this.f10567j[2] ? 0 : 8);
            this.f10563f.setVisibility(this.f10567j[3] ? 0 : 8);
            this.f10564g.setVisibility(this.f10567j[4] ? 0 : 8);
            WheelView wheelView3 = this.f10565h;
            if (this.f10567j[5]) {
                i16 = 0;
            }
            wheelView3.setVisibility(i16);
            m60094f();
            return;
        }
        throw new IllegalArgumentException("type[] length is not 6");
    }

    /* renamed from: a */
    private void m60115a(WheelView wheelView) {
        if (this.f10577z != null) {
            wheelView.setOnItemSelectedListener(new AbstractC4105b() { // from class: com.bigkoo.pickerview.f.e.5
                @Override // com.contrarywind.p134c.AbstractC4105b
                /* renamed from: a */
                public void mo56905a(int i) {
                    C3533e.this.f10577z.mo60159a();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m60122a(int i, int i2, int i3, int i4, List<String> list, List<String> list2) {
        int currentItem = this.f10562e.getCurrentItem();
        if (list.contains(String.valueOf(i2))) {
            int i5 = 31;
            if (i4 <= 31) {
                i5 = i4;
            }
            this.f10562e.setAdapter(new C3502b(i3, i5));
        } else if (list2.contains(String.valueOf(i2))) {
            int i6 = 30;
            if (i4 <= 30) {
                i6 = i4;
            }
            this.f10562e.setAdapter(new C3502b(i3, i6));
        } else if ((i % 4 != 0 || i % 100 == 0) && i % 400 != 0) {
            int i7 = 28;
            if (i4 <= 28) {
                i7 = i4;
            }
            this.f10562e.setAdapter(new C3502b(i3, i7));
        } else {
            int i8 = 29;
            if (i4 <= 29) {
                i8 = i4;
            }
            this.f10562e.setAdapter(new C3502b(i3, i8));
        }
        if (currentItem > this.f10562e.getAdapter().mo56908a() - 1) {
            this.f10562e.setCurrentItem(this.f10562e.getAdapter().mo56908a() - 1);
        }
    }

    /* renamed from: f */
    private void m60094f() {
        this.f10562e.setTextSize(this.f10575x);
        this.f10561d.setTextSize(this.f10575x);
        this.f10560c.setTextSize(this.f10575x);
        this.f10563f.setTextSize(this.f10575x);
        this.f10564g.setTextSize(this.f10575x);
        this.f10565h.setTextSize(this.f10575x);
    }

    /* renamed from: a */
    public void m60114a(String str, String str2, String str3, String str4, String str5, String str6) {
        if (!this.f10576y) {
            if (str != null) {
                this.f10560c.setLabel(str);
            } else {
                this.f10560c.setLabel(this.f10559b.getContext().getString(C3495R.string.pickerview_year));
            }
            if (str2 != null) {
                this.f10561d.setLabel(str2);
            } else {
                this.f10561d.setLabel(this.f10559b.getContext().getString(C3495R.string.pickerview_month));
            }
            if (str3 != null) {
                this.f10562e.setLabel(str3);
            } else {
                this.f10562e.setLabel(this.f10559b.getContext().getString(C3495R.string.pickerview_day));
            }
            if (str4 != null) {
                this.f10563f.setLabel(str4);
            } else {
                this.f10563f.setLabel(this.f10559b.getContext().getString(C3495R.string.pickerview_hours));
            }
            if (str5 != null) {
                this.f10564g.setLabel(str5);
            } else {
                this.f10564g.setLabel(this.f10559b.getContext().getString(C3495R.string.pickerview_minutes));
            }
            if (str6 != null) {
                this.f10565h.setLabel(str6);
            } else {
                this.f10565h.setLabel(this.f10559b.getContext().getString(C3495R.string.pickerview_seconds));
            }
        }
    }

    /* renamed from: b */
    public void m60109b(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f10560c.setTextXOffset(i);
        this.f10561d.setTextXOffset(i2);
        this.f10562e.setTextXOffset(i3);
        this.f10563f.setTextXOffset(i4);
        this.f10564g.setTextXOffset(i5);
        this.f10565h.setTextXOffset(i6);
    }

    /* renamed from: b */
    public void m60107b(boolean z) {
        this.f10560c.setCyclic(z);
        this.f10561d.setCyclic(z);
        this.f10562e.setCyclic(z);
        this.f10563f.setCyclic(z);
        this.f10564g.setCyclic(z);
        this.f10565h.setCyclic(z);
    }

    /* renamed from: b */
    public String m60111b() {
        if (this.f10576y) {
            return m60091g();
        }
        StringBuilder sb = new StringBuilder();
        if (this.f10574w == this.f10568q) {
            int currentItem = this.f10561d.getCurrentItem();
            int i = this.f10570s;
            if (currentItem + i == i) {
                sb.append(this.f10560c.getCurrentItem() + this.f10568q);
                sb.append(C16737c.f52603s);
                sb.append(this.f10561d.getCurrentItem() + this.f10570s);
                sb.append(C16737c.f52603s);
                sb.append(this.f10562e.getCurrentItem() + this.f10572u);
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb.append(this.f10563f.getCurrentItem());
                sb.append(C16737c.f52579I);
                sb.append(this.f10564g.getCurrentItem());
                sb.append(C16737c.f52579I);
                sb.append(this.f10565h.getCurrentItem());
            } else {
                sb.append(this.f10560c.getCurrentItem() + this.f10568q);
                sb.append(C16737c.f52603s);
                sb.append(this.f10561d.getCurrentItem() + this.f10570s);
                sb.append(C16737c.f52603s);
                sb.append(this.f10562e.getCurrentItem() + 1);
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb.append(this.f10563f.getCurrentItem());
                sb.append(C16737c.f52579I);
                sb.append(this.f10564g.getCurrentItem());
                sb.append(C16737c.f52579I);
                sb.append(this.f10565h.getCurrentItem());
            }
        } else {
            sb.append(this.f10560c.getCurrentItem() + this.f10568q);
            sb.append(C16737c.f52603s);
            sb.append(this.f10561d.getCurrentItem() + 1);
            sb.append(C16737c.f52603s);
            sb.append(this.f10562e.getCurrentItem() + 1);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(this.f10563f.getCurrentItem());
            sb.append(C16737c.f52579I);
            sb.append(this.f10564g.getCurrentItem());
            sb.append(C16737c.f52579I);
            sb.append(this.f10565h.getCurrentItem());
        }
        return sb.toString();
    }

    /* renamed from: g */
    private String m60091g() {
        boolean z;
        int i;
        int currentItem;
        StringBuilder sb = new StringBuilder();
        int currentItem2 = this.f10560c.getCurrentItem() + this.f10568q;
        if (C3513a.m60232b(currentItem2) == 0) {
            currentItem = this.f10561d.getCurrentItem();
        } else if ((this.f10561d.getCurrentItem() + 1) - C3513a.m60232b(currentItem2) <= 0) {
            currentItem = this.f10561d.getCurrentItem();
        } else if ((this.f10561d.getCurrentItem() + 1) - C3513a.m60232b(currentItem2) == 1) {
            i = this.f10561d.getCurrentItem();
            z = true;
            int[] a = C3514b.m60218a(currentItem2, i, this.f10562e.getCurrentItem() + 1, z);
            sb.append(a[0]);
            sb.append(C16737c.f52603s);
            sb.append(a[1]);
            sb.append(C16737c.f52603s);
            sb.append(a[2]);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(this.f10563f.getCurrentItem());
            sb.append(C16737c.f52579I);
            sb.append(this.f10564g.getCurrentItem());
            sb.append(C16737c.f52579I);
            sb.append(this.f10565h.getCurrentItem());
            return sb.toString();
        } else {
            i = this.f10561d.getCurrentItem();
            z = false;
            int[] a2 = C3514b.m60218a(currentItem2, i, this.f10562e.getCurrentItem() + 1, z);
            sb.append(a2[0]);
            sb.append(C16737c.f52603s);
            sb.append(a2[1]);
            sb.append(C16737c.f52603s);
            sb.append(a2[2]);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(this.f10563f.getCurrentItem());
            sb.append(C16737c.f52579I);
            sb.append(this.f10564g.getCurrentItem());
            sb.append(C16737c.f52579I);
            sb.append(this.f10565h.getCurrentItem());
            return sb.toString();
        }
        i = currentItem + 1;
        z = false;
        int[] a22 = C3514b.m60218a(currentItem2, i, this.f10562e.getCurrentItem() + 1, z);
        sb.append(a22[0]);
        sb.append(C16737c.f52603s);
        sb.append(a22[1]);
        sb.append(C16737c.f52603s);
        sb.append(a22[2]);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(this.f10563f.getCurrentItem());
        sb.append(C16737c.f52579I);
        sb.append(this.f10564g.getCurrentItem());
        sb.append(C16737c.f52579I);
        sb.append(this.f10565h.getCurrentItem());
        return sb.toString();
    }

    /* renamed from: c */
    public View m60106c() {
        return this.f10559b;
    }

    /* renamed from: d */
    public int m60101d() {
        return this.f10568q;
    }

    /* renamed from: a */
    public void m60125a(int i) {
        this.f10568q = i;
    }

    /* renamed from: e */
    public int m60097e() {
        return this.f10569r;
    }

    /* renamed from: b */
    public void m60110b(int i) {
        this.f10569r = i;
    }

    /* renamed from: a */
    public void m60113a(Calendar calendar, Calendar calendar2) {
        if (calendar == null && calendar2 != null) {
            int i = calendar2.get(1);
            int i2 = calendar2.get(2) + 1;
            int i3 = calendar2.get(5);
            int i4 = this.f10568q;
            if (i > i4) {
                this.f10569r = i;
                this.f10571t = i2;
                this.f10573v = i3;
            } else if (i == i4) {
                int i5 = this.f10570s;
                if (i2 > i5) {
                    this.f10569r = i;
                    this.f10571t = i2;
                    this.f10573v = i3;
                } else if (i2 == i5 && i3 > this.f10572u) {
                    this.f10569r = i;
                    this.f10571t = i2;
                    this.f10573v = i3;
                }
            }
        } else if (calendar != null && calendar2 == null) {
            int i6 = calendar.get(1);
            int i7 = calendar.get(2) + 1;
            int i8 = calendar.get(5);
            int i9 = this.f10569r;
            if (i6 < i9) {
                this.f10570s = i7;
                this.f10572u = i8;
                this.f10568q = i6;
            } else if (i6 == i9) {
                int i10 = this.f10571t;
                if (i7 < i10) {
                    this.f10570s = i7;
                    this.f10572u = i8;
                    this.f10568q = i6;
                } else if (i7 == i10 && i8 < this.f10573v) {
                    this.f10570s = i7;
                    this.f10572u = i8;
                    this.f10568q = i6;
                }
            }
        } else if (calendar != null && calendar2 != null) {
            this.f10568q = calendar.get(1);
            this.f10569r = calendar2.get(1);
            this.f10570s = calendar.get(2) + 1;
            this.f10571t = calendar2.get(2) + 1;
            this.f10572u = calendar.get(5);
            this.f10573v = calendar2.get(5);
        }
    }

    /* renamed from: a */
    public void m60126a(float f) {
        this.f10562e.setLineSpacingMultiplier(f);
        this.f10561d.setLineSpacingMultiplier(f);
        this.f10560c.setLineSpacingMultiplier(f);
        this.f10563f.setLineSpacingMultiplier(f);
        this.f10564g.setLineSpacingMultiplier(f);
        this.f10565h.setLineSpacingMultiplier(f);
    }

    /* renamed from: c */
    public void m60105c(int i) {
        this.f10562e.setDividerColor(i);
        this.f10561d.setDividerColor(i);
        this.f10560c.setDividerColor(i);
        this.f10563f.setDividerColor(i);
        this.f10564g.setDividerColor(i);
        this.f10565h.setDividerColor(i);
    }

    /* renamed from: a */
    public void m60116a(WheelView.DividerType dividerType) {
        this.f10562e.setDividerType(dividerType);
        this.f10561d.setDividerType(dividerType);
        this.f10560c.setDividerType(dividerType);
        this.f10563f.setDividerType(dividerType);
        this.f10564g.setDividerType(dividerType);
        this.f10565h.setDividerType(dividerType);
    }

    /* renamed from: d */
    public void m60100d(int i) {
        this.f10562e.setTextColorCenter(i);
        this.f10561d.setTextColorCenter(i);
        this.f10560c.setTextColorCenter(i);
        this.f10563f.setTextColorCenter(i);
        this.f10564g.setTextColorCenter(i);
        this.f10565h.setTextColorCenter(i);
    }

    /* renamed from: e */
    public void m60096e(int i) {
        this.f10562e.setTextColorOut(i);
        this.f10561d.setTextColorOut(i);
        this.f10560c.setTextColorOut(i);
        this.f10563f.setTextColorOut(i);
        this.f10564g.setTextColorOut(i);
        this.f10565h.setTextColorOut(i);
    }

    /* renamed from: c */
    public void m60102c(boolean z) {
        this.f10562e.m56894a(z);
        this.f10561d.m56894a(z);
        this.f10560c.m56894a(z);
        this.f10563f.m56894a(z);
        this.f10564g.m56894a(z);
        this.f10565h.m56894a(z);
    }

    /* renamed from: a */
    public void m60120a(AbstractC3507b bVar) {
        this.f10577z = bVar;
    }

    /* renamed from: f */
    public void m60093f(int i) {
        this.f10562e.setItemsVisibleCount(i);
        this.f10561d.setItemsVisibleCount(i);
        this.f10560c.setItemsVisibleCount(i);
        this.f10563f.setItemsVisibleCount(i);
        this.f10564g.setItemsVisibleCount(i);
        this.f10565h.setItemsVisibleCount(i);
    }

    /* renamed from: d */
    public void m60098d(boolean z) {
        this.f10562e.setAlphaGradient(z);
        this.f10561d.setAlphaGradient(z);
        this.f10560c.setAlphaGradient(z);
        this.f10563f.setAlphaGradient(z);
        this.f10564g.setAlphaGradient(z);
        this.f10565h.setAlphaGradient(z);
    }
}
