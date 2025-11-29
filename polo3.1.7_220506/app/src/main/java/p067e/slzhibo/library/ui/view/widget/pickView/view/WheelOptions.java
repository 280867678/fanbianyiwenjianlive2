package p067e.slzhibo.library.ui.view.widget.pickView.view;

import android.graphics.Typeface;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.ui.view.widget.pickView.view.WheelView;
import java.util.List;
import p067e.slzhibo.library.ui.view.widget.pickView.adapter.ArrayWheelAdapter;
import p067e.slzhibo.library.ui.view.widget.pickView.interfaces.OnOptionsSelectChangeListener;
import p067e.slzhibo.library.ui.view.widget.pickView.listener.OnItemSelectedListener;

/* renamed from: e.t.a.h.f.k.x.h.d */
/* loaded from: classes2.dex */
public class WheelOptions<T> {

    /* renamed from: a */
    public WheelView f19858a;

    /* renamed from: b */
    public WheelView f19859b;

    /* renamed from: c */
    public WheelView f19860c;

    /* renamed from: d */
    public List<T> f19861d;

    /* renamed from: e */
    public List<List<T>> f19862e;

    /* renamed from: f */
    public List<List<List<T>>> f19863f;

    /* renamed from: g */
    public boolean f19864g = true;

    /* renamed from: h */
    public boolean f19865h;

    /* renamed from: i */
    public OnItemSelectedListener f19866i;

    /* renamed from: j */
    public OnItemSelectedListener f19867j;

    /* renamed from: k */
    public OnOptionsSelectChangeListener f19868k;

    /* compiled from: WheelOptions.java */
    /* renamed from: e.t.a.h.f.k.x.h.d$a */
    /* loaded from: classes2.dex */
    public class C5927a implements OnItemSelectedListener {
        public C5927a() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p419e.OnItemSelectedListener
        /* renamed from: a */
        public void mo1823a(int i) {
            int i2;
            if (WheelOptions.this.f19862e != null) {
                if (!WheelOptions.this.f19865h) {
                    i2 = WheelOptions.this.f19859b.getCurrentItem();
                    if (i2 >= ((List) WheelOptions.this.f19862e.get(i)).size() - 1) {
                        i2 = ((List) WheelOptions.this.f19862e.get(i)).size() - 1;
                    }
                } else {
                    i2 = 0;
                }
                WheelOptions.this.f19859b.setAdapter(new ArrayWheelAdapter((List) WheelOptions.this.f19862e.get(i)));
                WheelOptions.this.f19859b.setCurrentItem(i2);
                if (WheelOptions.this.f19863f != null) {
                    WheelOptions.this.f19867j.mo1823a(i2);
                } else if (WheelOptions.this.f19868k != null) {
                    WheelOptions.this.f19868k.m1940a(i, i2, 0);
                }
            } else if (WheelOptions.this.f19868k != null) {
                WheelOptions.this.f19868k.m1940a(WheelOptions.this.f19858a.getCurrentItem(), 0, 0);
            }
        }
    }

    /* compiled from: WheelOptions.java */
    /* renamed from: e.t.a.h.f.k.x.h.d$b */
    /* loaded from: classes2.dex */
    public class C5928b implements OnItemSelectedListener {
        public C5928b() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p419e.OnItemSelectedListener
        /* renamed from: a */
        public void mo1823a(int i) {
            int i2 = 0;
            if (WheelOptions.this.f19863f != null) {
                int currentItem = WheelOptions.this.f19858a.getCurrentItem();
                if (currentItem >= WheelOptions.this.f19863f.size() - 1) {
                    currentItem = WheelOptions.this.f19863f.size() - 1;
                }
                if (i >= ((List) WheelOptions.this.f19862e.get(currentItem)).size() - 1) {
                    i = ((List) WheelOptions.this.f19862e.get(currentItem)).size() - 1;
                }
                if (!WheelOptions.this.f19865h) {
                    i2 = WheelOptions.this.f19860c.getCurrentItem() >= ((List) ((List) WheelOptions.this.f19863f.get(currentItem)).get(i)).size() + (-1) ? ((List) ((List) WheelOptions.this.f19863f.get(currentItem)).get(i)).size() - 1 : WheelOptions.this.f19860c.getCurrentItem();
                }
                WheelOptions.this.f19860c.setAdapter(new ArrayWheelAdapter((List) ((List) WheelOptions.this.f19863f.get(WheelOptions.this.f19858a.getCurrentItem())).get(i)));
                WheelOptions.this.f19860c.setCurrentItem(i2);
                if (WheelOptions.this.f19868k != null) {
                    WheelOptions.this.f19868k.m1940a(WheelOptions.this.f19858a.getCurrentItem(), i, i2);
                }
            } else if (WheelOptions.this.f19868k != null) {
                WheelOptions.this.f19868k.m1940a(WheelOptions.this.f19858a.getCurrentItem(), i, 0);
            }
        }
    }

    /* compiled from: WheelOptions.java */
    /* renamed from: e.t.a.h.f.k.x.h.d$c */
    /* loaded from: classes2.dex */
    public class C5929c implements OnItemSelectedListener {
        public C5929c() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p419e.OnItemSelectedListener
        /* renamed from: a */
        public void mo1823a(int i) {
            WheelOptions.this.f19868k.m1940a(WheelOptions.this.f19858a.getCurrentItem(), WheelOptions.this.f19859b.getCurrentItem(), i);
        }
    }

    public WheelOptions(View view, boolean z) {
        this.f19865h = z;
        this.f19858a = (WheelView) view.findViewById(R$id.options1);
        this.f19859b = (WheelView) view.findViewById(R$id.options2);
        this.f19860c = (WheelView) view.findViewById(R$id.options3);
    }

    public void setOptionsSelectChangeListener(OnOptionsSelectChangeListener eVar) {
        this.f19868k = eVar;
    }

    /* renamed from: a */
    public void m1877a(List<T> list, List<List<T>> list2, List<List<List<T>>> list3) {
        this.f19861d = list;
        this.f19862e = list2;
        this.f19863f = list3;
        this.f19858a.setAdapter(new ArrayWheelAdapter(this.f19861d));
        this.f19858a.setCurrentItem(0);
        List<List<T>> list4 = this.f19862e;
        if (list4 != null) {
            this.f19859b.setAdapter(new ArrayWheelAdapter(list4.get(0)));
        }
        WheelView wheelView = this.f19859b;
        wheelView.setCurrentItem(wheelView.getCurrentItem());
        List<List<List<T>>> list5 = this.f19863f;
        if (list5 != null) {
            this.f19860c.setAdapter(new ArrayWheelAdapter(list5.get(0).get(0)));
        }
        WheelView wheelView2 = this.f19860c;
        wheelView2.setCurrentItem(wheelView2.getCurrentItem());
        this.f19858a.setIsOptions(true);
        this.f19859b.setIsOptions(true);
        this.f19860c.setIsOptions(true);
        if (this.f19862e == null) {
            this.f19859b.setVisibility(8);
        } else {
            this.f19859b.setVisibility(0);
        }
        if (this.f19863f == null) {
            this.f19860c.setVisibility(8);
        } else {
            this.f19860c.setVisibility(0);
        }
        this.f19866i = new C5927a();
        this.f19867j = new C5928b();
        if (list != null && this.f19864g) {
            this.f19858a.setOnItemSelectedListener(this.f19866i);
        }
        if (list2 != null && this.f19864g) {
            this.f19859b.setOnItemSelectedListener(this.f19867j);
        }
        if (list3 != null && this.f19864g && this.f19868k != null) {
            this.f19860c.setOnItemSelectedListener(new C5929c());
        }
    }

    /* renamed from: b */
    public void m1873b(int i, int i2, int i3) {
        if (this.f19864g) {
            m1882a(i, i2, i3);
            return;
        }
        this.f19858a.setCurrentItem(i);
        this.f19859b.setCurrentItem(i2);
        this.f19860c.setCurrentItem(i3);
    }

    /* renamed from: c */
    public void m1869c(int i, int i2, int i3) {
        this.f19858a.setTextXOffset(i);
        this.f19859b.setTextXOffset(i2);
        this.f19860c.setTextXOffset(i3);
    }

    /* renamed from: d */
    public void m1867d(int i) {
        this.f19858a.setTextColorOut(i);
        this.f19859b.setTextColorOut(i);
        this.f19860c.setTextColorOut(i);
    }

    /* renamed from: e */
    public void m1865e(int i) {
        float f = i;
        this.f19858a.setTextSize(f);
        this.f19859b.setTextSize(f);
        this.f19860c.setTextSize(f);
    }

    /* renamed from: c */
    public void m1870c(int i) {
        this.f19858a.setTextColorCenter(i);
        this.f19859b.setTextColorCenter(i);
        this.f19860c.setTextColorCenter(i);
    }

    /* renamed from: b */
    public void m1874b(int i) {
        this.f19858a.setItemsVisibleCount(i);
        this.f19859b.setItemsVisibleCount(i);
        this.f19860c.setItemsVisibleCount(i);
    }

    /* renamed from: b */
    public void m1871b(boolean z) {
        this.f19858a.setAlphaGradient(z);
        this.f19859b.setAlphaGradient(z);
        this.f19860c.setAlphaGradient(z);
    }

    /* renamed from: a */
    public void m1878a(String str, String str2, String str3) {
        if (str != null) {
            this.f19858a.setLabel(str);
        }
        if (str2 != null) {
            this.f19859b.setLabel(str2);
        }
        if (str3 != null) {
            this.f19860c.setLabel(str3);
        }
    }

    /* renamed from: a */
    public void m1881a(Typeface typeface) {
        this.f19858a.setTypeface(typeface);
        this.f19859b.setTypeface(typeface);
        this.f19860c.setTypeface(typeface);
    }

    /* renamed from: a */
    public void m1875a(boolean z, boolean z2, boolean z3) {
        this.f19858a.setCyclic(z);
        this.f19859b.setCyclic(z2);
        this.f19860c.setCyclic(z3);
    }

    /* renamed from: a */
    public int[] m1885a() {
        int[] iArr = new int[3];
        int i = 0;
        iArr[0] = this.f19858a.getCurrentItem();
        List<List<T>> list = this.f19862e;
        if (list == null || list.size() <= 0) {
            iArr[1] = this.f19859b.getCurrentItem();
        } else {
            iArr[1] = this.f19859b.getCurrentItem() > this.f19862e.get(iArr[0]).size() - 1 ? 0 : this.f19859b.getCurrentItem();
        }
        List<List<List<T>>> list2 = this.f19863f;
        if (list2 == null || list2.size() <= 0) {
            iArr[2] = this.f19860c.getCurrentItem();
        } else {
            if (this.f19860c.getCurrentItem() <= this.f19863f.get(iArr[0]).get(iArr[1]).size() - 1) {
                i = this.f19860c.getCurrentItem();
            }
            iArr[2] = i;
        }
        return iArr;
    }

    /* renamed from: a */
    public final void m1882a(int i, int i2, int i3) {
        if (this.f19861d != null) {
            this.f19858a.setCurrentItem(i);
        }
        List<List<T>> list = this.f19862e;
        if (list != null) {
            this.f19859b.setAdapter(new ArrayWheelAdapter(list.get(i)));
            this.f19859b.setCurrentItem(i2);
        }
        List<List<List<T>>> list2 = this.f19863f;
        if (list2 != null) {
            this.f19860c.setAdapter(new ArrayWheelAdapter(list2.get(i).get(i2)));
            this.f19860c.setCurrentItem(i3);
        }
    }

    /* renamed from: a */
    public void m1884a(float f) {
        this.f19858a.setLineSpacingMultiplier(f);
        this.f19859b.setLineSpacingMultiplier(f);
        this.f19860c.setLineSpacingMultiplier(f);
    }

    /* renamed from: a */
    public void m1883a(int i) {
        this.f19858a.setDividerColor(i);
        this.f19859b.setDividerColor(i);
        this.f19860c.setDividerColor(i);
    }

    /* renamed from: a */
    public void m1880a(WheelView.DividerType dividerType) {
        this.f19858a.setDividerType(dividerType);
        this.f19859b.setDividerType(dividerType);
        this.f19860c.setDividerType(dividerType);
    }

    /* renamed from: a */
    public void m1876a(boolean z) {
        this.f19858a.m13698a(z);
        this.f19859b.m13698a(z);
        this.f19860c.m13698a(z);
    }
}
