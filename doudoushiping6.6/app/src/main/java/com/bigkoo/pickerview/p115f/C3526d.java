package com.bigkoo.pickerview.p115f;

import android.graphics.Typeface;
import android.view.View;
import com.bigkoo.pickerview.C3495R;
import com.bigkoo.pickerview.p110a.C3501a;
import com.bigkoo.pickerview.p113d.AbstractC3509d;
import com.contrarywind.p134c.AbstractC4105b;
import com.contrarywind.view.WheelView;
import java.util.List;

/* renamed from: com.bigkoo.pickerview.f.d */
/* loaded from: classes2.dex */
public class C3526d<T> {

    /* renamed from: a */
    private View f10534a;

    /* renamed from: b */
    private WheelView f10535b;

    /* renamed from: c */
    private WheelView f10536c;

    /* renamed from: d */
    private WheelView f10537d;

    /* renamed from: e */
    private List<T> f10538e;

    /* renamed from: f */
    private List<List<T>> f10539f;

    /* renamed from: g */
    private List<List<List<T>>> f10540g;

    /* renamed from: h */
    private boolean f10541h = true;

    /* renamed from: i */
    private boolean f10542i;

    /* renamed from: j */
    private AbstractC4105b f10543j;

    /* renamed from: k */
    private AbstractC4105b f10544k;

    /* renamed from: l */
    private AbstractC3509d f10545l;

    /* renamed from: c */
    private void m60140c() {
    }

    /* renamed from: a */
    public View m60158a() {
        return this.f10534a;
    }

    /* renamed from: a */
    public void m60153a(View view) {
        this.f10534a = view;
    }

    public C3526d(View view, boolean z) {
        this.f10542i = z;
        this.f10534a = view;
        this.f10535b = (WheelView) view.findViewById(C3495R.C3498id.options1);
        this.f10536c = (WheelView) view.findViewById(C3495R.C3498id.options2);
        this.f10537d = (WheelView) view.findViewById(C3495R.C3498id.options3);
    }

    /* renamed from: a */
    public void m60149a(List<T> list, List<List<T>> list2, List<List<List<T>>> list3) {
        this.f10538e = list;
        this.f10539f = list2;
        this.f10540g = list3;
        this.f10535b.setAdapter(new C3501a(this.f10538e));
        this.f10535b.setCurrentItem(0);
        List<List<T>> list4 = this.f10539f;
        if (list4 != null) {
            this.f10536c.setAdapter(new C3501a(list4.get(0)));
        }
        WheelView wheelView = this.f10536c;
        wheelView.setCurrentItem(wheelView.getCurrentItem());
        List<List<List<T>>> list5 = this.f10540g;
        if (list5 != null) {
            this.f10537d.setAdapter(new C3501a(list5.get(0).get(0)));
        }
        WheelView wheelView2 = this.f10537d;
        wheelView2.setCurrentItem(wheelView2.getCurrentItem());
        this.f10535b.setIsOptions(true);
        this.f10536c.setIsOptions(true);
        this.f10537d.setIsOptions(true);
        if (this.f10539f == null) {
            this.f10536c.setVisibility(8);
        } else {
            this.f10536c.setVisibility(0);
        }
        if (this.f10540g == null) {
            this.f10537d.setVisibility(8);
        } else {
            this.f10537d.setVisibility(0);
        }
        this.f10543j = new AbstractC4105b() { // from class: com.bigkoo.pickerview.f.d.1
            @Override // com.contrarywind.p134c.AbstractC4105b
            /* renamed from: a */
            public void mo56905a(int i) {
                int i2;
                if (C3526d.this.f10539f != null) {
                    if (!C3526d.this.f10542i) {
                        i2 = C3526d.this.f10536c.getCurrentItem();
                        if (i2 >= ((List) C3526d.this.f10539f.get(i)).size() - 1) {
                            i2 = ((List) C3526d.this.f10539f.get(i)).size() - 1;
                        }
                    } else {
                        i2 = 0;
                    }
                    C3526d.this.f10536c.setAdapter(new C3501a((List) C3526d.this.f10539f.get(i)));
                    C3526d.this.f10536c.setCurrentItem(i2);
                    if (C3526d.this.f10540g != null) {
                        C3526d.this.f10544k.mo56905a(i2);
                    } else if (C3526d.this.f10545l != null) {
                        C3526d.this.f10545l.m60238a(i, i2, 0);
                    }
                } else if (C3526d.this.f10545l != null) {
                    C3526d.this.f10545l.m60238a(C3526d.this.f10535b.getCurrentItem(), 0, 0);
                }
            }
        };
        this.f10544k = new AbstractC4105b() { // from class: com.bigkoo.pickerview.f.d.2
            @Override // com.contrarywind.p134c.AbstractC4105b
            /* renamed from: a */
            public void mo56905a(int i) {
                int i2 = 0;
                if (C3526d.this.f10540g != null) {
                    int currentItem = C3526d.this.f10535b.getCurrentItem();
                    if (currentItem >= C3526d.this.f10540g.size() - 1) {
                        currentItem = C3526d.this.f10540g.size() - 1;
                    }
                    if (i >= ((List) C3526d.this.f10539f.get(currentItem)).size() - 1) {
                        i = ((List) C3526d.this.f10539f.get(currentItem)).size() - 1;
                    }
                    if (!C3526d.this.f10542i) {
                        i2 = C3526d.this.f10537d.getCurrentItem() >= ((List) ((List) C3526d.this.f10540g.get(currentItem)).get(i)).size() + (-1) ? ((List) ((List) C3526d.this.f10540g.get(currentItem)).get(i)).size() - 1 : C3526d.this.f10537d.getCurrentItem();
                    }
                    C3526d.this.f10537d.setAdapter(new C3501a((List) ((List) C3526d.this.f10540g.get(C3526d.this.f10535b.getCurrentItem())).get(i)));
                    C3526d.this.f10537d.setCurrentItem(i2);
                    if (C3526d.this.f10545l != null) {
                        C3526d.this.f10545l.m60238a(C3526d.this.f10535b.getCurrentItem(), i, i2);
                    }
                } else if (C3526d.this.f10545l != null) {
                    C3526d.this.f10545l.m60238a(C3526d.this.f10535b.getCurrentItem(), i, 0);
                }
            }
        };
        if (list != null && this.f10541h) {
            this.f10535b.setOnItemSelectedListener(this.f10543j);
        }
        if (list2 != null && this.f10541h) {
            this.f10536c.setOnItemSelectedListener(this.f10544k);
        }
        if (list3 != null && this.f10541h && this.f10545l != null) {
            this.f10537d.setOnItemSelectedListener(new AbstractC4105b() { // from class: com.bigkoo.pickerview.f.d.3
                @Override // com.contrarywind.p134c.AbstractC4105b
                /* renamed from: a */
                public void mo56905a(int i) {
                    C3526d.this.f10545l.m60238a(C3526d.this.f10535b.getCurrentItem(), C3526d.this.f10536c.getCurrentItem(), i);
                }
            });
        }
    }

    /* renamed from: b */
    public void m60142b(List<T> list, List<T> list2, List<T> list3) {
        this.f10535b.setAdapter(new C3501a(list));
        this.f10535b.setCurrentItem(0);
        if (list2 != null) {
            this.f10536c.setAdapter(new C3501a(list2));
        }
        WheelView wheelView = this.f10536c;
        wheelView.setCurrentItem(wheelView.getCurrentItem());
        if (list3 != null) {
            this.f10537d.setAdapter(new C3501a(list3));
        }
        WheelView wheelView2 = this.f10537d;
        wheelView2.setCurrentItem(wheelView2.getCurrentItem());
        this.f10535b.setIsOptions(true);
        this.f10536c.setIsOptions(true);
        this.f10537d.setIsOptions(true);
        if (this.f10545l != null) {
            this.f10535b.setOnItemSelectedListener(new AbstractC4105b() { // from class: com.bigkoo.pickerview.f.d.4
                @Override // com.contrarywind.p134c.AbstractC4105b
                /* renamed from: a */
                public void mo56905a(int i) {
                    C3526d.this.f10545l.m60238a(i, C3526d.this.f10536c.getCurrentItem(), C3526d.this.f10537d.getCurrentItem());
                }
            });
        }
        if (list2 == null) {
            this.f10536c.setVisibility(8);
        } else {
            this.f10536c.setVisibility(0);
            if (this.f10545l != null) {
                this.f10536c.setOnItemSelectedListener(new AbstractC4105b() { // from class: com.bigkoo.pickerview.f.d.5
                    @Override // com.contrarywind.p134c.AbstractC4105b
                    /* renamed from: a */
                    public void mo56905a(int i) {
                        C3526d.this.f10545l.m60238a(C3526d.this.f10535b.getCurrentItem(), i, C3526d.this.f10537d.getCurrentItem());
                    }
                });
            }
        }
        if (list3 == null) {
            this.f10537d.setVisibility(8);
            return;
        }
        this.f10537d.setVisibility(0);
        if (this.f10545l != null) {
            this.f10537d.setOnItemSelectedListener(new AbstractC4105b() { // from class: com.bigkoo.pickerview.f.d.6
                @Override // com.contrarywind.p134c.AbstractC4105b
                /* renamed from: a */
                public void mo56905a(int i) {
                    C3526d.this.f10545l.m60238a(C3526d.this.f10535b.getCurrentItem(), C3526d.this.f10536c.getCurrentItem(), i);
                }
            });
        }
    }

    /* renamed from: a */
    public void m60156a(int i) {
        float f = i;
        this.f10535b.setTextSize(f);
        this.f10536c.setTextSize(f);
        this.f10537d.setTextSize(f);
    }

    /* renamed from: a */
    public void m60150a(String str, String str2, String str3) {
        if (str != null) {
            this.f10535b.setLabel(str);
        }
        if (str2 != null) {
            this.f10536c.setLabel(str2);
        }
        if (str3 != null) {
            this.f10537d.setLabel(str3);
        }
    }

    /* renamed from: a */
    public void m60155a(int i, int i2, int i3) {
        this.f10535b.setTextXOffset(i);
        this.f10536c.setTextXOffset(i2);
        this.f10537d.setTextXOffset(i3);
    }

    /* renamed from: a */
    public void m60148a(boolean z) {
        this.f10535b.setCyclic(z);
        this.f10536c.setCyclic(z);
        this.f10537d.setCyclic(z);
    }

    /* renamed from: a */
    public void m60154a(Typeface typeface) {
        this.f10535b.setTypeface(typeface);
        this.f10536c.setTypeface(typeface);
        this.f10537d.setTypeface(typeface);
    }

    /* renamed from: a */
    public void m60147a(boolean z, boolean z2, boolean z3) {
        this.f10535b.setCyclic(z);
        this.f10536c.setCyclic(z2);
        this.f10537d.setCyclic(z3);
    }

    /* renamed from: b */
    public int[] m60146b() {
        int[] iArr = new int[3];
        int i = 0;
        iArr[0] = this.f10535b.getCurrentItem();
        List<List<T>> list = this.f10539f;
        if (list == null || list.size() <= 0) {
            iArr[1] = this.f10536c.getCurrentItem();
        } else {
            iArr[1] = this.f10536c.getCurrentItem() > this.f10539f.get(iArr[0]).size() - 1 ? 0 : this.f10536c.getCurrentItem();
        }
        List<List<List<T>>> list2 = this.f10540g;
        if (list2 == null || list2.size() <= 0) {
            iArr[2] = this.f10537d.getCurrentItem();
        } else {
            if (this.f10537d.getCurrentItem() <= this.f10540g.get(iArr[0]).get(iArr[1]).size() - 1) {
                i = this.f10537d.getCurrentItem();
            }
            iArr[2] = i;
        }
        return iArr;
    }

    /* renamed from: b */
    public void m60144b(int i, int i2, int i3) {
        if (this.f10541h) {
            m60138c(i, i2, i3);
            return;
        }
        this.f10535b.setCurrentItem(i);
        this.f10536c.setCurrentItem(i2);
        this.f10537d.setCurrentItem(i3);
    }

    /* renamed from: c */
    private void m60138c(int i, int i2, int i3) {
        if (this.f10538e != null) {
            this.f10535b.setCurrentItem(i);
        }
        List<List<T>> list = this.f10539f;
        if (list != null) {
            this.f10536c.setAdapter(new C3501a(list.get(i)));
            this.f10536c.setCurrentItem(i2);
        }
        List<List<List<T>>> list2 = this.f10540g;
        if (list2 != null) {
            this.f10537d.setAdapter(new C3501a(list2.get(i).get(i2)));
            this.f10537d.setCurrentItem(i3);
        }
    }

    /* renamed from: a */
    public void m60157a(float f) {
        this.f10535b.setLineSpacingMultiplier(f);
        this.f10536c.setLineSpacingMultiplier(f);
        this.f10537d.setLineSpacingMultiplier(f);
    }

    /* renamed from: b */
    public void m60145b(int i) {
        this.f10535b.setDividerColor(i);
        this.f10536c.setDividerColor(i);
        this.f10537d.setDividerColor(i);
    }

    /* renamed from: a */
    public void m60151a(WheelView.DividerType dividerType) {
        this.f10535b.setDividerType(dividerType);
        this.f10536c.setDividerType(dividerType);
        this.f10537d.setDividerType(dividerType);
    }

    /* renamed from: c */
    public void m60139c(int i) {
        this.f10535b.setTextColorCenter(i);
        this.f10536c.setTextColorCenter(i);
        this.f10537d.setTextColorCenter(i);
    }

    /* renamed from: d */
    public void m60135d(int i) {
        this.f10535b.setTextColorOut(i);
        this.f10536c.setTextColorOut(i);
        this.f10537d.setTextColorOut(i);
    }

    /* renamed from: b */
    public void m60141b(boolean z) {
        this.f10535b.m56894a(z);
        this.f10536c.m56894a(z);
        this.f10537d.m56894a(z);
    }

    public void setOptionsSelectChangeListener(AbstractC3509d dVar) {
        this.f10545l = dVar;
    }

    /* renamed from: c */
    public void m60136c(boolean z) {
        this.f10541h = z;
    }

    /* renamed from: e */
    public void m60132e(int i) {
        this.f10535b.setItemsVisibleCount(i);
        this.f10536c.setItemsVisibleCount(i);
        this.f10537d.setItemsVisibleCount(i);
    }

    /* renamed from: d */
    public void m60133d(boolean z) {
        this.f10535b.setAlphaGradient(z);
        this.f10536c.setAlphaGradient(z);
        this.f10537d.setAlphaGradient(z);
    }
}
