package p067e.p304t.p305a.p316h.p328f.p337d.p338g;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.p001v4.view.ViewPager;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.BackpackItemEntity;
import com.slzhibo.library.p018ui.view.divider.RVDividerGiftAdapter;
import com.slzhibo.library.p018ui.view.gift.giftpanel.BackpackAdapter;
import com.slzhibo.library.p018ui.view.gift.giftpanel.ViewPagerAdapter;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import p067e.p099b.p100a.p102b.ConvertUtils;

/* renamed from: e.t.a.h.f.d.g.c */
/* loaded from: classes2.dex */
public class BackpackPanelControl {

    /* renamed from: c */
    public Context f18930c;

    /* renamed from: d */
    public LayoutInflater f18931d;

    /* renamed from: e */
    public LinearLayout f18932e;

    /* renamed from: f */
    public ViewPager f18933f;

    /* renamed from: g */
    public ViewPagerAdapter f18934g;

    /* renamed from: o */
    public AbstractC5764b f18942o;

    /* renamed from: a */
    public int f18928a = 4;

    /* renamed from: b */
    public int f18929b = 2;

    /* renamed from: h */
    public List<View> f18935h = new ArrayList();

    /* renamed from: i */
    public List<BackpackItemEntity> f18936i = new ArrayList();

    /* renamed from: j */
    public boolean f18937j = false;

    /* renamed from: k */
    public int f18938k = -1;

    /* renamed from: l */
    public boolean f18939l = true;

    /* renamed from: m */
    public int f18940m = 0;

    /* renamed from: n */
    public int f18941n = -1;

    /* compiled from: BackpackPanelControl.java */
    /* renamed from: e.t.a.h.f.d.g.c$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5764b {
        /* renamed from: a */
        void mo3218a(int[] iArr, BackpackItemEntity backpackItemEntity);
    }

    /* compiled from: BackpackPanelControl.java */
    /* renamed from: e.t.a.h.f.d.g.c$c */
    /* loaded from: classes2.dex */
    public class C5765c implements ViewPager.OnPageChangeListener {
        public C5765c() {
        }

        @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            BackpackPanelControl cVar = BackpackPanelControl.this;
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            cVar.f18937j = z;
        }

        @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            if (BackpackPanelControl.this.f18937j && BackpackPanelControl.this.f18938k <= i2 && BackpackPanelControl.this.f18938k >= i2) {
                int unused = BackpackPanelControl.this.f18938k;
            }
            BackpackPanelControl.this.f18938k = i2;
        }

        @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            BackpackPanelControl.this.f18940m = i;
            for (int i2 = 0; i2 < BackpackPanelControl.this.f18932e.getChildCount(); i2++) {
                BackpackPanelControl.this.f18932e.getChildAt(i2).setSelected(false);
            }
            BackpackPanelControl.this.f18932e.getChildAt(i).setSelected(true);
        }
    }

    public BackpackPanelControl(Context context, ViewPager viewPager, LinearLayout linearLayout) {
        this.f18930c = context;
        this.f18931d = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f18933f = viewPager;
        this.f18932e = linearLayout;
        m3227b();
    }

    /* renamed from: d */
    public boolean m3221d() {
        return this.f18935h.size() == 0;
    }

    /* renamed from: e */
    public void m3220e() {
        m3232a((AbstractC5764b) null);
        List<BackpackItemEntity> list = this.f18936i;
        if (list != null) {
            list.clear();
        }
        List<View> list2 = this.f18935h;
        if (list2 != null) {
            list2.clear();
        }
        ViewPagerAdapter viewPagerAdapter = this.f18934g;
        if (viewPagerAdapter != null) {
            viewPagerAdapter.notifyDataSetChanged();
        }
        if (this.f18930c != null) {
            this.f18930c = null;
        }
    }

    /* renamed from: f */
    public boolean m3219f() {
        int i = 0;
        if (this.f18935h.size() == 0) {
            return false;
        }
        View view = this.f18935h.get(this.f18940m);
        if (view instanceof RecyclerView) {
            RecyclerView.Adapter adapter = ((RecyclerView) view).getAdapter();
            if (adapter instanceof BackpackAdapter) {
                BackpackAdapter backpackAdapter = (BackpackAdapter) adapter;
                int i2 = this.f18941n;
                if (i2 >= 0) {
                    BackpackItemEntity item = backpackAdapter.getItem(i2);
                    if (!item.isNobilityTrumpetBoolean() && !item.isPropFragmentBoolean()) {
                        AtomicInteger atomicInteger = new AtomicInteger(NumberUtils.string2int(item.count));
                        atomicInteger.decrementAndGet();
                        if (atomicInteger.get() == 0) {
                            backpackAdapter.m14568b(-1);
                            backpackAdapter.remove(this.f18941n);
                            this.f18941n = -1;
                            AbstractC5764b bVar = this.f18942o;
                            if (bVar != null) {
                                bVar.mo3218a(null, null);
                            }
                            BackpackItemEntity backpackItemEntity = new BackpackItemEntity();
                            backpackItemEntity.isStayTuned = true;
                            backpackAdapter.addData(7, (int) backpackItemEntity);
                            if (m3234a(backpackAdapter)) {
                                this.f18935h.get(this.f18940m).setVisibility(8);
                                this.f18935h.remove(this.f18940m);
                                this.f18934g.notifyDataSetChanged();
                                LinearLayout linearLayout = this.f18932e;
                                if (this.f18935h.size() <= 1) {
                                    i = 8;
                                }
                                linearLayout.setVisibility(i);
                            }
                            return true;
                        }
                        item.count = String.valueOf(atomicInteger.get());
                        backpackAdapter.setData(this.f18941n, item);
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public boolean m3223c() {
        List<BackpackItemEntity> list = this.f18936i;
        return list != null && list.size() > 0;
    }

    /* renamed from: b */
    public void m3224b(List<BackpackItemEntity> list) {
        this.f18936i = m3228a(list);
        this.f18932e.removeAllViews();
        this.f18933f.removeAllViews();
        m3227b();
    }

    @SuppressLint({"InflateParams"})
    /* renamed from: a */
    public final ImageView m3237a(int i) {
        ImageView imageView = (ImageView) this.f18931d.inflate(R$layout.fq_dot_image, (ViewGroup) null).findViewById(R$id.face_dot);
        imageView.setId(i);
        return imageView;
    }

    /* renamed from: a */
    public final View m3235a(Context context, int i, List<BackpackItemEntity> list, int i2, int i3) {
        RecyclerView.ItemDecoration rVDividerGiftAdapter = new RVDividerGiftAdapter(context, R$color.fq_view_divider_color66);
        RecyclerView recyclerView = (RecyclerView) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R$layout.fq_face_gridview, (ViewGroup) null).findViewById(R$id.chart_face_gv);
        recyclerView.setLayoutManager(new GridLayoutManager(context, i2));
        recyclerView.addItemDecoration(rVDividerGiftAdapter);
        ((DefaultItemAnimator) recyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        int i4 = i2 * i3;
        int i5 = i * i4;
        int i6 = i4 * (i + 1);
        if (i6 > list.size()) {
            i6 = list.size();
        }
        final BackpackAdapter backpackAdapter = new BackpackAdapter(new ArrayList(list.subList(i5, i6)));
        recyclerView.setAdapter(backpackAdapter);
        backpackAdapter.bindToRecyclerView(recyclerView);
        backpackAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.f.d.g.a
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                BackpackPanelControl.this.m3233a(backpackAdapter, baseQuickAdapter, view, i7);
            }
        });
        return recyclerView;
    }

    /* renamed from: b */
    public final void m3227b() {
        int a = m3236a(this.f18936i.size(), this.f18928a, this.f18929b);
        if (this.f18935h == null) {
            this.f18935h = new ArrayList();
        }
        this.f18935h.clear();
        int i = 8;
        if (a != 0) {
            for (int i2 = 0; i2 < a; i2++) {
                this.f18935h.add(m3235a(this.f18930c, i2, this.f18936i, this.f18928a, this.f18929b));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ConvertUtils.m10356a(6.0f), ConvertUtils.m10356a(6.0f));
                layoutParams.setMargins(8, 0, 8, 0);
                if (a > 1) {
                    this.f18932e.addView(m3237a(i2), layoutParams);
                }
            }
        }
        this.f18934g = new ViewPagerAdapter(this.f18935h);
        this.f18933f.setAdapter(this.f18934g);
        this.f18933f.addOnPageChangeListener(new C5765c());
        this.f18933f.setCurrentItem(this.f18940m);
        if (a > 1) {
            this.f18932e.getChildAt(this.f18940m).setSelected(true);
        }
        LinearLayout linearLayout = this.f18932e;
        if (a > 1) {
            i = 0;
        }
        linearLayout.setVisibility(i);
    }

    /* renamed from: a */
    public /* synthetic */ void m3233a(BackpackAdapter backpackAdapter, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        BackpackItemEntity backpackItemEntity = (BackpackItemEntity) baseQuickAdapter.getItem(i);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        if (backpackItemEntity != null && !backpackItemEntity.isStayTuned) {
            m3238a();
            this.f18941n = i;
            backpackAdapter.m14568b(i);
            AbstractC5764b bVar = this.f18942o;
            if (bVar != null) {
                bVar.mo3218a(iArr, backpackItemEntity);
            }
        }
    }

    /* renamed from: a */
    public final int m3236a(int i, int i2, int i3) {
        int i4 = i2 * i3;
        int i5 = i % i4;
        int i6 = i / i4;
        return i5 == 0 ? i6 : i6 + 1;
    }

    /* renamed from: a */
    public final List<BackpackItemEntity> m3228a(List<BackpackItemEntity> list) {
        int size;
        ArrayList arrayList = new ArrayList(list);
        if (arrayList.size() == 0 || (size = arrayList.size() % 8) <= 0) {
            return arrayList;
        }
        int i = 8 - size;
        for (int i2 = 0; i2 < i; i2++) {
            BackpackItemEntity backpackItemEntity = new BackpackItemEntity();
            backpackItemEntity.isStayTuned = true;
            arrayList.add(backpackItemEntity);
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m3238a() {
        for (View view : this.f18935h) {
            if (view instanceof RecyclerView) {
                RecyclerView.Adapter adapter = ((RecyclerView) view).getAdapter();
                if ((adapter instanceof BackpackAdapter) && this.f18939l) {
                    ((BackpackAdapter) adapter).m14573a();
                }
            }
        }
    }

    /* renamed from: a */
    public final boolean m3234a(BackpackAdapter backpackAdapter) {
        ArrayList arrayList = new ArrayList();
        for (BackpackItemEntity backpackItemEntity : backpackAdapter.getData()) {
            boolean z = backpackItemEntity.isStayTuned;
            if (z) {
                arrayList.add(Boolean.valueOf(z));
            }
        }
        return arrayList.size() == 8;
    }

    /* renamed from: a */
    public void m3232a(AbstractC5764b bVar) {
        this.f18942o = bVar;
    }
}
