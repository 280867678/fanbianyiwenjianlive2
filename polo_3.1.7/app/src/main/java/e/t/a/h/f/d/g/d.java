package e.t.a.h.f.d.g;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.ui.view.divider.RVDividerGiftAdapter;
import com.slzhibo.library.ui.view.gift.giftpanel.GiftAdapter;
import com.slzhibo.library.ui.view.gift.giftpanel.ViewPagerAdapter;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import f.a.a0.h;
import f.a.m;
import f.a.p;
import f.a.r;
import java.util.ArrayList;
import java.util.List;

/* compiled from: GiftPanelControl.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: c  reason: collision with root package name */
    public Context f13052c;

    /* renamed from: d  reason: collision with root package name */
    public LayoutInflater f13053d;

    /* renamed from: e  reason: collision with root package name */
    public LinearLayout f13054e;

    /* renamed from: f  reason: collision with root package name */
    public ViewPager f13055f;

    /* renamed from: g  reason: collision with root package name */
    public ViewPagerAdapter f13056g;

    /* renamed from: h  reason: collision with root package name */
    public List<GiftDownloadItemEntity> f13057h;
    public volatile boolean m;
    public AbstractC0132d n;

    /* renamed from: a  reason: collision with root package name */
    public int f13050a = 4;

    /* renamed from: b  reason: collision with root package name */
    public int f13051b = 2;

    /* renamed from: i  reason: collision with root package name */
    public List<View> f13058i = new ArrayList();
    public boolean j = false;
    public int k = -1;
    public int l = 0;

    /* compiled from: GiftPanelControl.java */
    /* loaded from: classes2.dex */
    public class a implements BaseQuickAdapter.OnItemLongClickListener {
        public a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemLongClickListener
        public boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) baseQuickAdapter.getItem(i2);
            if (giftDownloadItemEntity == null || giftDownloadItemEntity.isStayTuned) {
                return true;
            }
            if (d.this.n == null) {
                return false;
            }
            d.this.n.a(giftDownloadItemEntity);
            return true;
        }
    }

    /* compiled from: GiftPanelControl.java */
    /* loaded from: classes2.dex */
    public class b extends SimpleRxObserver<GiftAdapter> {
        public b(d dVar) {
        }

        /* renamed from: a */
        public void accept(GiftAdapter giftAdapter) {
            if (giftAdapter != null) {
                giftAdapter.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: GiftPanelControl.java */
    /* loaded from: classes2.dex */
    public class c implements h<View, p<GiftAdapter>> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f13060b;

        public c(d dVar, boolean z) {
            this.f13060b = z;
        }

        /* renamed from: a */
        public p<GiftAdapter> apply(View view) throws Exception {
            if (!(view instanceof RecyclerView)) {
                return null;
            }
            GiftAdapter giftAdapter = (GiftAdapter) ((RecyclerView) view).getAdapter();
            giftAdapter.a(this.f13060b);
            return m.a(giftAdapter);
        }
    }

    /* compiled from: GiftPanelControl.java */
    /* renamed from: e.t.a.h.f.d.g.d$d  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0132d {
        void a();

        void a(GiftDownloadItemEntity giftDownloadItemEntity);

        void a(int[] iArr, GiftDownloadItemEntity giftDownloadItemEntity);
    }

    /* compiled from: GiftPanelControl.java */
    /* loaded from: classes2.dex */
    public class e implements ViewPager.OnPageChangeListener {
        public e() {
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i2) {
            d dVar = d.this;
            boolean z = true;
            if (i2 != 1) {
                z = false;
            }
            dVar.j = z;
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i2, float f2, int i3) {
            if (d.this.j && d.this.k <= i3 && d.this.k >= i3) {
                int unused = d.this.k;
            }
            d.this.k = i3;
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i2) {
            d.this.l = i2;
            for (int i3 = 0; i3 < d.this.f13054e.getChildCount(); i3++) {
                d.this.f13054e.getChildAt(i3).setSelected(false);
            }
            d.this.f13054e.getChildAt(i2).setSelected(true);
        }

        public /* synthetic */ e(d dVar, a aVar) {
            this();
        }
    }

    public d(Context context, ViewPager viewPager, LinearLayout linearLayout, List<GiftDownloadItemEntity> list, boolean z) {
        this.f13052c = context;
        this.f13057h = list;
        this.f13053d = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f13055f = viewPager;
        this.f13054e = linearLayout;
        this.m = z;
        b();
    }

    public void c() {
        a((AbstractC0132d) null);
        List<GiftDownloadItemEntity> list = this.f13057h;
        if (list != null) {
            list.clear();
        }
        List<View> list2 = this.f13058i;
        if (list2 != null) {
            list2.clear();
        }
        ViewPagerAdapter viewPagerAdapter = this.f13056g;
        if (viewPagerAdapter != null) {
            viewPagerAdapter.notifyDataSetChanged();
        }
        if (this.f13052c != null) {
            this.f13052c = null;
        }
    }

    public final void b() {
        if (this.f13057h == null) {
            this.f13057h = new ArrayList();
        }
        int a2 = a(this.f13057h.size(), this.f13050a, this.f13051b);
        if (this.f13058i == null) {
            this.f13058i = new ArrayList();
        }
        this.f13058i.clear();
        int i2 = 0;
        for (int i3 = 0; i3 < a2; i3++) {
            this.f13058i.add(a(this.f13052c, i3, this.f13057h, this.f13050a, this.f13051b));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(e.b.a.b.d.a(6.0f), e.b.a.b.d.a(6.0f));
            layoutParams.setMargins(8, 0, 8, 0);
            if (a2 > 1) {
                this.f13054e.addView(a(i3), layoutParams);
            }
        }
        this.f13056g = new ViewPagerAdapter(this.f13058i);
        this.f13055f.setAdapter(this.f13056g);
        this.f13055f.addOnPageChangeListener(new e(this, null));
        this.f13055f.setCurrentItem(this.l);
        if (a2 > 1) {
            this.f13054e.getChildAt(this.l).setSelected(true);
        }
        LinearLayout linearLayout = this.f13054e;
        if (a2 <= 1) {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
    }

    public void a(List<GiftDownloadItemEntity> list, boolean z) {
        this.f13057h = list;
        this.m = z;
        this.f13054e.removeAllViews();
        this.f13055f.removeAllViews();
        b();
    }

    @SuppressLint({"InflateParams"})
    public final ImageView a(int i2) {
        ImageView imageView = (ImageView) this.f13053d.inflate(R$layout.fq_dot_image, (ViewGroup) null).findViewById(R$id.face_dot);
        imageView.setId(i2);
        return imageView;
    }

    public final View a(Context context, int i2, List<GiftDownloadItemEntity> list, int i3, int i4) {
        RecyclerView.ItemDecoration rVDividerGiftAdapter = new RVDividerGiftAdapter(context, R$color.fq_view_divider_color66);
        RecyclerView recyclerView = (RecyclerView) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R$layout.fq_face_gridview, (ViewGroup) null).findViewById(R$id.chart_face_gv);
        recyclerView.setLayoutManager(new GridLayoutManager(context, i3));
        recyclerView.addItemDecoration(rVDividerGiftAdapter);
        int i5 = i3 * i4;
        int i6 = i2 * i5;
        int i7 = i5 * (i2 + 1);
        if (i7 > list.size()) {
            i7 = list.size();
        }
        ArrayList arrayList = new ArrayList(list.subList(i6, i7));
        ((DefaultItemAnimator) recyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        final GiftAdapter giftAdapter = new GiftAdapter(arrayList, this.m);
        recyclerView.setAdapter(giftAdapter);
        giftAdapter.bindToRecyclerView(recyclerView);
        giftAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.f.d.g.b
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i8) {
                d.this.a(giftAdapter, baseQuickAdapter, view, i8);
            }
        });
        giftAdapter.setOnItemLongClickListener(new a());
        return recyclerView;
    }

    public /* synthetic */ void a(GiftAdapter giftAdapter, BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) baseQuickAdapter.getItem(i2);
        if (giftDownloadItemEntity != null && !giftDownloadItemEntity.isStayTuned) {
            a();
            giftAdapter.b(i2);
            AbstractC0132d dVar = this.n;
            if (dVar != null) {
                dVar.a(iArr, giftDownloadItemEntity);
            }
        }
    }

    public void a(String str, boolean z) {
        try {
            GiftDownloadItemEntity a2 = a(str);
            if (a2 != null) {
                if (!z) {
                    a2.currentSendTotalNum = "0";
                }
                a2.showThermometer = z;
                int string2int = NumberUtils.string2int(a2.boomModeNum, 0);
                int string2int2 = NumberUtils.string2int(a2.currentSendTotalNum, 0) + 1;
                a2.currentSendTotalNum = String.valueOf(string2int2);
                if (string2int2 >= string2int) {
                    if (string2int2 == string2int) {
                        a2.currentSendTotalNum = String.valueOf(string2int);
                        if (this.n != null) {
                            a2.isBoom = true;
                            this.n.a();
                        }
                    } else {
                        a2.currentSendTotalNum = "1";
                    }
                }
                a(a2);
            }
        } catch (Exception unused) {
        }
    }

    public void a(boolean z) {
        this.m = z;
        List<View> list = this.f13058i;
        if (list != null && !list.isEmpty()) {
            m.a((Iterable) this.f13058i).a((h) new c(this, z)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new b(this));
        }
    }

    public final int a(int i2, int i3, int i4) {
        int i5 = i3 * i4;
        int i6 = i2 % i5;
        int i7 = i2 / i5;
        return i6 == 0 ? i7 : i7 + 1;
    }

    public void a(AbstractC0132d dVar) {
        this.n = dVar;
    }

    public final void a() {
        for (View view : this.f13058i) {
            if (view instanceof RecyclerView) {
                RecyclerView.Adapter adapter = ((RecyclerView) view).getAdapter();
                if (adapter instanceof GiftAdapter) {
                    ((GiftAdapter) adapter).a();
                }
            }
        }
    }

    public GiftDownloadItemEntity a(String str) {
        List<GiftDownloadItemEntity> list = this.f13057h;
        if (list == null) {
            return null;
        }
        for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
            if (TextUtils.equals(giftDownloadItemEntity.markId, str)) {
                return giftDownloadItemEntity;
            }
        }
        return null;
    }

    public void a(GiftDownloadItemEntity giftDownloadItemEntity) {
        List<View> list = this.f13058i;
        if (list != null) {
            for (View view : list) {
                if (view instanceof RecyclerView) {
                    RecyclerView.Adapter adapter = ((RecyclerView) view).getAdapter();
                    if (adapter instanceof GiftAdapter) {
                        GiftAdapter giftAdapter = (GiftAdapter) adapter;
                        int indexOf = giftAdapter.getData().indexOf(giftDownloadItemEntity);
                        if (indexOf > -1) {
                            giftAdapter.setData(indexOf, giftDownloadItemEntity);
                            return;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
    }
}
