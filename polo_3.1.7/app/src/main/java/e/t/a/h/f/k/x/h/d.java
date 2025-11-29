package e.t.a.h.f.k.x.h;

import android.graphics.Typeface;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.ui.view.widget.pickView.view.WheelView;
import e.t.a.h.f.k.x.d.e;
import java.util.List;

/* compiled from: WheelOptions.java */
/* loaded from: classes2.dex */
public class d<T> {

    /* renamed from: a  reason: collision with root package name */
    public WheelView f13710a;

    /* renamed from: b  reason: collision with root package name */
    public WheelView f13711b;

    /* renamed from: c  reason: collision with root package name */
    public WheelView f13712c;

    /* renamed from: d  reason: collision with root package name */
    public List<T> f13713d;

    /* renamed from: e  reason: collision with root package name */
    public List<List<T>> f13714e;

    /* renamed from: f  reason: collision with root package name */
    public List<List<List<T>>> f13715f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f13716g = true;

    /* renamed from: h  reason: collision with root package name */
    public boolean f13717h;

    /* renamed from: i  reason: collision with root package name */
    public e.t.a.h.f.k.x.e.b f13718i;
    public e.t.a.h.f.k.x.e.b j;
    public e k;

    /* compiled from: WheelOptions.java */
    /* loaded from: classes2.dex */
    public class a implements e.t.a.h.f.k.x.e.b {
        public a() {
        }

        @Override // e.t.a.h.f.k.x.e.b
        public void a(int i2) {
            int i3;
            if (d.this.f13714e != null) {
                if (!d.this.f13717h) {
                    i3 = d.this.f13711b.getCurrentItem();
                    if (i3 >= ((List) d.this.f13714e.get(i2)).size() - 1) {
                        i3 = ((List) d.this.f13714e.get(i2)).size() - 1;
                    }
                } else {
                    i3 = 0;
                }
                d.this.f13711b.setAdapter(new e.t.a.h.f.k.x.a.a((List) d.this.f13714e.get(i2)));
                d.this.f13711b.setCurrentItem(i3);
                if (d.this.f13715f != null) {
                    d.this.j.a(i3);
                } else if (d.this.k != null) {
                    d.this.k.a(i2, i3, 0);
                }
            } else if (d.this.k != null) {
                d.this.k.a(d.this.f13710a.getCurrentItem(), 0, 0);
            }
        }
    }

    /* compiled from: WheelOptions.java */
    /* loaded from: classes2.dex */
    public class b implements e.t.a.h.f.k.x.e.b {
        public b() {
        }

        @Override // e.t.a.h.f.k.x.e.b
        public void a(int i2) {
            int i3 = 0;
            if (d.this.f13715f != null) {
                int currentItem = d.this.f13710a.getCurrentItem();
                if (currentItem >= d.this.f13715f.size() - 1) {
                    currentItem = d.this.f13715f.size() - 1;
                }
                if (i2 >= ((List) d.this.f13714e.get(currentItem)).size() - 1) {
                    i2 = ((List) d.this.f13714e.get(currentItem)).size() - 1;
                }
                if (!d.this.f13717h) {
                    i3 = d.this.f13712c.getCurrentItem() >= ((List) ((List) d.this.f13715f.get(currentItem)).get(i2)).size() + (-1) ? ((List) ((List) d.this.f13715f.get(currentItem)).get(i2)).size() - 1 : d.this.f13712c.getCurrentItem();
                }
                d.this.f13712c.setAdapter(new e.t.a.h.f.k.x.a.a((List) ((List) d.this.f13715f.get(d.this.f13710a.getCurrentItem())).get(i2)));
                d.this.f13712c.setCurrentItem(i3);
                if (d.this.k != null) {
                    d.this.k.a(d.this.f13710a.getCurrentItem(), i2, i3);
                }
            } else if (d.this.k != null) {
                d.this.k.a(d.this.f13710a.getCurrentItem(), i2, 0);
            }
        }
    }

    /* compiled from: WheelOptions.java */
    /* loaded from: classes2.dex */
    public class c implements e.t.a.h.f.k.x.e.b {
        public c() {
        }

        @Override // e.t.a.h.f.k.x.e.b
        public void a(int i2) {
            d.this.k.a(d.this.f13710a.getCurrentItem(), d.this.f13711b.getCurrentItem(), i2);
        }
    }

    public d(View view, boolean z) {
        this.f13717h = z;
        this.f13710a = (WheelView) view.findViewById(R$id.options1);
        this.f13711b = (WheelView) view.findViewById(R$id.options2);
        this.f13712c = (WheelView) view.findViewById(R$id.options3);
    }

    public void setOptionsSelectChangeListener(e eVar) {
        this.k = eVar;
    }

    public void a(List<T> list, List<List<T>> list2, List<List<List<T>>> list3) {
        this.f13713d = list;
        this.f13714e = list2;
        this.f13715f = list3;
        this.f13710a.setAdapter(new e.t.a.h.f.k.x.a.a(this.f13713d));
        this.f13710a.setCurrentItem(0);
        List<List<T>> list4 = this.f13714e;
        if (list4 != null) {
            this.f13711b.setAdapter(new e.t.a.h.f.k.x.a.a(list4.get(0)));
        }
        WheelView wheelView = this.f13711b;
        wheelView.setCurrentItem(wheelView.getCurrentItem());
        List<List<List<T>>> list5 = this.f13715f;
        if (list5 != null) {
            this.f13712c.setAdapter(new e.t.a.h.f.k.x.a.a(list5.get(0).get(0)));
        }
        WheelView wheelView2 = this.f13712c;
        wheelView2.setCurrentItem(wheelView2.getCurrentItem());
        this.f13710a.setIsOptions(true);
        this.f13711b.setIsOptions(true);
        this.f13712c.setIsOptions(true);
        if (this.f13714e == null) {
            this.f13711b.setVisibility(8);
        } else {
            this.f13711b.setVisibility(0);
        }
        if (this.f13715f == null) {
            this.f13712c.setVisibility(8);
        } else {
            this.f13712c.setVisibility(0);
        }
        this.f13718i = new a();
        this.j = new b();
        if (list != null && this.f13716g) {
            this.f13710a.setOnItemSelectedListener(this.f13718i);
        }
        if (list2 != null && this.f13716g) {
            this.f13711b.setOnItemSelectedListener(this.j);
        }
        if (list3 != null && this.f13716g && this.k != null) {
            this.f13712c.setOnItemSelectedListener(new c());
        }
    }

    public void b(int i2, int i3, int i4) {
        if (this.f13716g) {
            a(i2, i3, i4);
            return;
        }
        this.f13710a.setCurrentItem(i2);
        this.f13711b.setCurrentItem(i3);
        this.f13712c.setCurrentItem(i4);
    }

    public void c(int i2, int i3, int i4) {
        this.f13710a.setTextXOffset(i2);
        this.f13711b.setTextXOffset(i3);
        this.f13712c.setTextXOffset(i4);
    }

    public void d(int i2) {
        this.f13710a.setTextColorOut(i2);
        this.f13711b.setTextColorOut(i2);
        this.f13712c.setTextColorOut(i2);
    }

    public void e(int i2) {
        float f2 = i2;
        this.f13710a.setTextSize(f2);
        this.f13711b.setTextSize(f2);
        this.f13712c.setTextSize(f2);
    }

    public void c(int i2) {
        this.f13710a.setTextColorCenter(i2);
        this.f13711b.setTextColorCenter(i2);
        this.f13712c.setTextColorCenter(i2);
    }

    public void b(int i2) {
        this.f13710a.setItemsVisibleCount(i2);
        this.f13711b.setItemsVisibleCount(i2);
        this.f13712c.setItemsVisibleCount(i2);
    }

    public void b(boolean z) {
        this.f13710a.setAlphaGradient(z);
        this.f13711b.setAlphaGradient(z);
        this.f13712c.setAlphaGradient(z);
    }

    public void a(String str, String str2, String str3) {
        if (str != null) {
            this.f13710a.setLabel(str);
        }
        if (str2 != null) {
            this.f13711b.setLabel(str2);
        }
        if (str3 != null) {
            this.f13712c.setLabel(str3);
        }
    }

    public void a(Typeface typeface) {
        this.f13710a.setTypeface(typeface);
        this.f13711b.setTypeface(typeface);
        this.f13712c.setTypeface(typeface);
    }

    public void a(boolean z, boolean z2, boolean z3) {
        this.f13710a.setCyclic(z);
        this.f13711b.setCyclic(z2);
        this.f13712c.setCyclic(z3);
    }

    public int[] a() {
        int[] iArr = new int[3];
        int i2 = 0;
        iArr[0] = this.f13710a.getCurrentItem();
        List<List<T>> list = this.f13714e;
        if (list == null || list.size() <= 0) {
            iArr[1] = this.f13711b.getCurrentItem();
        } else {
            iArr[1] = this.f13711b.getCurrentItem() > this.f13714e.get(iArr[0]).size() - 1 ? 0 : this.f13711b.getCurrentItem();
        }
        List<List<List<T>>> list2 = this.f13715f;
        if (list2 == null || list2.size() <= 0) {
            iArr[2] = this.f13712c.getCurrentItem();
        } else {
            if (this.f13712c.getCurrentItem() <= this.f13715f.get(iArr[0]).get(iArr[1]).size() - 1) {
                i2 = this.f13712c.getCurrentItem();
            }
            iArr[2] = i2;
        }
        return iArr;
    }

    public final void a(int i2, int i3, int i4) {
        if (this.f13713d != null) {
            this.f13710a.setCurrentItem(i2);
        }
        List<List<T>> list = this.f13714e;
        if (list != null) {
            this.f13711b.setAdapter(new e.t.a.h.f.k.x.a.a(list.get(i2)));
            this.f13711b.setCurrentItem(i3);
        }
        List<List<List<T>>> list2 = this.f13715f;
        if (list2 != null) {
            this.f13712c.setAdapter(new e.t.a.h.f.k.x.a.a(list2.get(i2).get(i3)));
            this.f13712c.setCurrentItem(i4);
        }
    }

    public void a(float f2) {
        this.f13710a.setLineSpacingMultiplier(f2);
        this.f13711b.setLineSpacingMultiplier(f2);
        this.f13712c.setLineSpacingMultiplier(f2);
    }

    public void a(int i2) {
        this.f13710a.setDividerColor(i2);
        this.f13711b.setDividerColor(i2);
        this.f13712c.setDividerColor(i2);
    }

    public void a(WheelView.DividerType dividerType) {
        this.f13710a.setDividerType(dividerType);
        this.f13711b.setDividerType(dividerType);
        this.f13712c.setDividerType(dividerType);
    }

    public void a(boolean z) {
        this.f13710a.a(z);
        this.f13711b.a(z);
        this.f13712c.a(z);
    }
}
