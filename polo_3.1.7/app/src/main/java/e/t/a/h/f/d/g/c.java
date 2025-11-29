package e.t.a.h.f.d.g;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.BackpackItemEntity;
import com.slzhibo.library.ui.view.divider.RVDividerGiftAdapter;
import com.slzhibo.library.ui.view.gift.giftpanel.BackpackAdapter;
import com.slzhibo.library.ui.view.gift.giftpanel.ViewPagerAdapter;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.b.a.b.d;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: BackpackPanelControl.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: c  reason: collision with root package name */
    public Context f13042c;

    /* renamed from: d  reason: collision with root package name */
    public LayoutInflater f13043d;

    /* renamed from: e  reason: collision with root package name */
    public LinearLayout f13044e;

    /* renamed from: f  reason: collision with root package name */
    public ViewPager f13045f;

    /* renamed from: g  reason: collision with root package name */
    public ViewPagerAdapter f13046g;
    public b o;

    /* renamed from: a  reason: collision with root package name */
    public int f13040a = 4;

    /* renamed from: b  reason: collision with root package name */
    public int f13041b = 2;

    /* renamed from: h  reason: collision with root package name */
    public List<View> f13047h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public List<BackpackItemEntity> f13048i = new ArrayList();
    public boolean j = false;
    public int k = -1;
    public boolean l = true;
    public int m = 0;
    public int n = -1;

    /* compiled from: BackpackPanelControl.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(int[] iArr, BackpackItemEntity backpackItemEntity);
    }

    /* compiled from: BackpackPanelControl.java */
    /* renamed from: e.t.a.h.f.d.g.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0131c implements ViewPager.OnPageChangeListener {
        public C0131c() {
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i2) {
            c cVar = c.this;
            boolean z = true;
            if (i2 != 1) {
                z = false;
            }
            cVar.j = z;
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i2, float f2, int i3) {
            if (c.this.j && c.this.k <= i3 && c.this.k >= i3) {
                int unused = c.this.k;
            }
            c.this.k = i3;
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i2) {
            c.this.m = i2;
            for (int i3 = 0; i3 < c.this.f13044e.getChildCount(); i3++) {
                c.this.f13044e.getChildAt(i3).setSelected(false);
            }
            c.this.f13044e.getChildAt(i2).setSelected(true);
        }
    }

    public c(Context context, ViewPager viewPager, LinearLayout linearLayout) {
        this.f13042c = context;
        this.f13043d = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f13045f = viewPager;
        this.f13044e = linearLayout;
        b();
    }

    public boolean d() {
        return this.f13047h.size() == 0;
    }

    public void e() {
        a((b) null);
        List<BackpackItemEntity> list = this.f13048i;
        if (list != null) {
            list.clear();
        }
        List<View> list2 = this.f13047h;
        if (list2 != null) {
            list2.clear();
        }
        ViewPagerAdapter viewPagerAdapter = this.f13046g;
        if (viewPagerAdapter != null) {
            viewPagerAdapter.notifyDataSetChanged();
        }
        if (this.f13042c != null) {
            this.f13042c = null;
        }
    }

    public boolean f() {
        int i2 = 0;
        if (this.f13047h.size() == 0) {
            return false;
        }
        View view = this.f13047h.get(this.m);
        if (view instanceof RecyclerView) {
            RecyclerView.Adapter adapter = ((RecyclerView) view).getAdapter();
            if (adapter instanceof BackpackAdapter) {
                BackpackAdapter backpackAdapter = (BackpackAdapter) adapter;
                int i3 = this.n;
                if (i3 >= 0) {
                    BackpackItemEntity item = backpackAdapter.getItem(i3);
                    if (!item.isNobilityTrumpetBoolean() && !item.isPropFragmentBoolean()) {
                        AtomicInteger atomicInteger = new AtomicInteger(NumberUtils.string2int(item.count));
                        atomicInteger.decrementAndGet();
                        if (atomicInteger.get() == 0) {
                            backpackAdapter.b(-1);
                            backpackAdapter.remove(this.n);
                            this.n = -1;
                            b bVar = this.o;
                            if (bVar != null) {
                                bVar.a(null, null);
                            }
                            BackpackItemEntity backpackItemEntity = new BackpackItemEntity();
                            backpackItemEntity.isStayTuned = true;
                            backpackAdapter.addData(7, (int) backpackItemEntity);
                            if (a(backpackAdapter)) {
                                this.f13047h.get(this.m).setVisibility(8);
                                this.f13047h.remove(this.m);
                                this.f13046g.notifyDataSetChanged();
                                LinearLayout linearLayout = this.f13044e;
                                if (this.f13047h.size() <= 1) {
                                    i2 = 8;
                                }
                                linearLayout.setVisibility(i2);
                            }
                            return true;
                        }
                        item.count = String.valueOf(atomicInteger.get());
                        backpackAdapter.setData(this.n, item);
                    }
                }
            }
        }
        return false;
    }

    public boolean c() {
        List<BackpackItemEntity> list = this.f13048i;
        return list != null && list.size() > 0;
    }

    public void b(List<BackpackItemEntity> list) {
        this.f13048i = a(list);
        this.f13044e.removeAllViews();
        this.f13045f.removeAllViews();
        b();
    }

    @SuppressLint({"InflateParams"})
    public final ImageView a(int i2) {
        ImageView imageView = (ImageView) this.f13043d.inflate(R$layout.fq_dot_image, (ViewGroup) null).findViewById(R$id.face_dot);
        imageView.setId(i2);
        return imageView;
    }

    public final View a(Context context, int i2, List<BackpackItemEntity> list, int i3, int i4) {
        RecyclerView.ItemDecoration rVDividerGiftAdapter = new RVDividerGiftAdapter(context, R$color.fq_view_divider_color66);
        RecyclerView recyclerView = (RecyclerView) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R$layout.fq_face_gridview, (ViewGroup) null).findViewById(R$id.chart_face_gv);
        recyclerView.setLayoutManager(new GridLayoutManager(context, i3));
        recyclerView.addItemDecoration(rVDividerGiftAdapter);
        ((DefaultItemAnimator) recyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        int i5 = i3 * i4;
        int i6 = i2 * i5;
        int i7 = i5 * (i2 + 1);
        if (i7 > list.size()) {
            i7 = list.size();
        }
        final BackpackAdapter backpackAdapter = new BackpackAdapter(new ArrayList(list.subList(i6, i7)));
        recyclerView.setAdapter(backpackAdapter);
        backpackAdapter.bindToRecyclerView(recyclerView);
        backpackAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.f.d.g.a
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i8) {
                c.this.a(backpackAdapter, baseQuickAdapter, view, i8);
            }
        });
        return recyclerView;
    }

    public final void b() {
        int a2 = a(this.f13048i.size(), this.f13040a, this.f13041b);
        if (this.f13047h == null) {
            this.f13047h = new ArrayList();
        }
        this.f13047h.clear();
        int i2 = 8;
        if (a2 != 0) {
            for (int i3 = 0; i3 < a2; i3++) {
                this.f13047h.add(a(this.f13042c, i3, this.f13048i, this.f13040a, this.f13041b));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(d.a(6.0f), d.a(6.0f));
                layoutParams.setMargins(8, 0, 8, 0);
                if (a2 > 1) {
                    this.f13044e.addView(a(i3), layoutParams);
                }
            }
        }
        this.f13046g = new ViewPagerAdapter(this.f13047h);
        this.f13045f.setAdapter(this.f13046g);
        this.f13045f.addOnPageChangeListener(new C0131c());
        this.f13045f.setCurrentItem(this.m);
        if (a2 > 1) {
            this.f13044e.getChildAt(this.m).setSelected(true);
        }
        LinearLayout linearLayout = this.f13044e;
        if (a2 > 1) {
            i2 = 0;
        }
        linearLayout.setVisibility(i2);
    }

    public /* synthetic */ void a(BackpackAdapter backpackAdapter, BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        BackpackItemEntity backpackItemEntity = (BackpackItemEntity) baseQuickAdapter.getItem(i2);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        if (backpackItemEntity != null && !backpackItemEntity.isStayTuned) {
            a();
            this.n = i2;
            backpackAdapter.b(i2);
            b bVar = this.o;
            if (bVar != null) {
                bVar.a(iArr, backpackItemEntity);
            }
        }
    }

    public final int a(int i2, int i3, int i4) {
        int i5 = i3 * i4;
        int i6 = i2 % i5;
        int i7 = i2 / i5;
        return i6 == 0 ? i7 : i7 + 1;
    }

    public final List<BackpackItemEntity> a(List<BackpackItemEntity> list) {
        int size;
        ArrayList arrayList = new ArrayList(list);
        if (arrayList.size() == 0 || (size = arrayList.size() % 8) <= 0) {
            return arrayList;
        }
        int i2 = 8 - size;
        for (int i3 = 0; i3 < i2; i3++) {
            BackpackItemEntity backpackItemEntity = new BackpackItemEntity();
            backpackItemEntity.isStayTuned = true;
            arrayList.add(backpackItemEntity);
        }
        return arrayList;
    }

    public final void a() {
        for (View view : this.f13047h) {
            if (view instanceof RecyclerView) {
                RecyclerView.Adapter adapter = ((RecyclerView) view).getAdapter();
                if ((adapter instanceof BackpackAdapter) && this.l) {
                    ((BackpackAdapter) adapter).a();
                }
            }
        }
    }

    public final boolean a(BackpackAdapter backpackAdapter) {
        ArrayList arrayList = new ArrayList();
        for (BackpackItemEntity backpackItemEntity : backpackAdapter.getData()) {
            boolean z = backpackItemEntity.isStayTuned;
            if (z) {
                arrayList.add(Boolean.valueOf(z));
            }
        }
        return arrayList.size() == 8;
    }

    public void a(b bVar) {
        this.o = bVar;
    }
}
