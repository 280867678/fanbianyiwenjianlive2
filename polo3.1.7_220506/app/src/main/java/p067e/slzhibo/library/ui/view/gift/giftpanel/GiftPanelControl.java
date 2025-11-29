package p067e.slzhibo.library.ui.view.gift.giftpanel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.p001v4.view.ViewPager;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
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
import java.util.ArrayList;
import java.util.List;
import p067e.blankj.utilcode.util.ConvertUtils;
import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;

/* renamed from: e.t.a.h.f.d.g.d */
/* loaded from: classes2.dex */
public class GiftPanelControl {

    /* renamed from: c */
    public Context f18946c;

    /* renamed from: d */
    public LayoutInflater f18947d;

    /* renamed from: e */
    public LinearLayout f18948e;

    /* renamed from: f */
    public ViewPager f18949f;

    /* renamed from: g */
    public ViewPagerAdapter f18950g;

    /* renamed from: h */
    public List<GiftDownloadItemEntity> f18951h;

    /* renamed from: m */
    public volatile boolean f18956m;

    /* renamed from: n */
    public AbstractC5769d f18957n;

    /* renamed from: a */
    public int f18944a = 4;

    /* renamed from: b */
    public int f18945b = 2;

    /* renamed from: i */
    public List<View> f18952i = new ArrayList();

    /* renamed from: j */
    public boolean f18953j = false;

    /* renamed from: k */
    public int f18954k = -1;

    /* renamed from: l */
    public int f18955l = 0;

    /* compiled from: GiftPanelControl.java */
    /* renamed from: e.t.a.h.f.d.g.d$a */
    /* loaded from: classes2.dex */
    public class C5766a implements BaseQuickAdapter.OnItemLongClickListener {
        public C5766a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemLongClickListener
        public boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) baseQuickAdapter.getItem(i);
            if (giftDownloadItemEntity == null || giftDownloadItemEntity.isStayTuned) {
                return true;
            }
            if (GiftPanelControl.this.f18957n == null) {
                return false;
            }
            GiftPanelControl.this.f18957n.mo3194a(giftDownloadItemEntity);
            return true;
        }
    }

    /* compiled from: GiftPanelControl.java */
    /* renamed from: e.t.a.h.f.d.g.d$b */
    /* loaded from: classes2.dex */
    public class C5767b extends SimpleRxObserver<GiftAdapter> {
        public C5767b(GiftPanelControl dVar) {
        }

        /* renamed from: a */
        public void accept(GiftAdapter giftAdapter) {
            if (giftAdapter != null) {
                giftAdapter.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: GiftPanelControl.java */
    /* renamed from: e.t.a.h.f.d.g.d$c */
    /* loaded from: classes2.dex */
    public class C5768c implements Function<View, ObservableSource<GiftAdapter>> {

        /* renamed from: b */
        public final /* synthetic */ boolean f18959b;

        public C5768c(GiftPanelControl dVar, boolean z) {
            this.f18959b = z;
        }

        /* renamed from: a */
        public ObservableSource<GiftAdapter> apply(View view) throws Exception {
            if (!(view instanceof RecyclerView)) {
                return null;
            }
            GiftAdapter giftAdapter = (GiftAdapter) ((RecyclerView) view).getAdapter();
            giftAdapter.m14561a(this.f18959b);
            return Observable.m503a(giftAdapter);
        }
    }

    /* compiled from: GiftPanelControl.java */
    /* renamed from: e.t.a.h.f.d.g.d$d */
    /* loaded from: classes2.dex */
    public interface AbstractC5769d {
        /* renamed from: a */
        void mo3195a();

        /* renamed from: a */
        void mo3194a(GiftDownloadItemEntity giftDownloadItemEntity);

        /* renamed from: a */
        void mo3193a(int[] iArr, GiftDownloadItemEntity giftDownloadItemEntity);
    }

    /* compiled from: GiftPanelControl.java */
    /* renamed from: e.t.a.h.f.d.g.d$e */
    /* loaded from: classes2.dex */
    public class C5770e implements ViewPager.OnPageChangeListener {
        public C5770e() {
        }

        @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            GiftPanelControl dVar = GiftPanelControl.this;
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            dVar.f18953j = z;
        }

        @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            if (GiftPanelControl.this.f18953j && GiftPanelControl.this.f18954k <= i2 && GiftPanelControl.this.f18954k >= i2) {
                int unused = GiftPanelControl.this.f18954k;
            }
            GiftPanelControl.this.f18954k = i2;
        }

        @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            GiftPanelControl.this.f18955l = i;
            for (int i2 = 0; i2 < GiftPanelControl.this.f18948e.getChildCount(); i2++) {
                GiftPanelControl.this.f18948e.getChildAt(i2).setSelected(false);
            }
            GiftPanelControl.this.f18948e.getChildAt(i).setSelected(true);
        }

        public /* synthetic */ C5770e(GiftPanelControl dVar, C5766a aVar) {
            this();
        }
    }

    public GiftPanelControl(Context context, ViewPager viewPager, LinearLayout linearLayout, List<GiftDownloadItemEntity> list, boolean z) {
        this.f18946c = context;
        this.f18951h = list;
        this.f18947d = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f18949f = viewPager;
        this.f18948e = linearLayout;
        this.f18956m = z;
        m3203b();
    }

    /* renamed from: c */
    public void m3200c() {
        m3211a((AbstractC5769d) null);
        List<GiftDownloadItemEntity> list = this.f18951h;
        if (list != null) {
            list.clear();
        }
        List<View> list2 = this.f18952i;
        if (list2 != null) {
            list2.clear();
        }
        ViewPagerAdapter viewPagerAdapter = this.f18950g;
        if (viewPagerAdapter != null) {
            viewPagerAdapter.notifyDataSetChanged();
        }
        if (this.f18946c != null) {
            this.f18946c = null;
        }
    }

    /* renamed from: b */
    public final void m3203b() {
        if (this.f18951h == null) {
            this.f18951h = new ArrayList();
        }
        int a = m3215a(this.f18951h.size(), this.f18944a, this.f18945b);
        if (this.f18952i == null) {
            this.f18952i = new ArrayList();
        }
        this.f18952i.clear();
        int i = 0;
        for (int i2 = 0; i2 < a; i2++) {
            this.f18952i.add(m3214a(this.f18946c, i2, this.f18951h, this.f18944a, this.f18945b));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ConvertUtils.m10356a(6.0f), ConvertUtils.m10356a(6.0f));
            layoutParams.setMargins(8, 0, 8, 0);
            if (a > 1) {
                this.f18948e.addView(m3216a(i2), layoutParams);
            }
        }
        this.f18950g = new ViewPagerAdapter(this.f18952i);
        this.f18949f.setAdapter(this.f18950g);
        this.f18949f.addOnPageChangeListener(new C5770e(this, null));
        this.f18949f.setCurrentItem(this.f18955l);
        if (a > 1) {
            this.f18948e.getChildAt(this.f18955l).setSelected(true);
        }
        LinearLayout linearLayout = this.f18948e;
        if (a <= 1) {
            i = 8;
        }
        linearLayout.setVisibility(i);
    }

    /* renamed from: a */
    public void m3205a(List<GiftDownloadItemEntity> list, boolean z) {
        this.f18951h = list;
        this.f18956m = z;
        this.f18948e.removeAllViews();
        this.f18949f.removeAllViews();
        m3203b();
    }

    @SuppressLint({"InflateParams"})
    /* renamed from: a */
    public final ImageView m3216a(int i) {
        ImageView imageView = (ImageView) this.f18947d.inflate(R$layout.fq_dot_image, (ViewGroup) null).findViewById(R$id.face_dot);
        imageView.setId(i);
        return imageView;
    }

    /* renamed from: a */
    public final View m3214a(Context context, int i, List<GiftDownloadItemEntity> list, int i2, int i3) {
        RecyclerView.ItemDecoration rVDividerGiftAdapter = new RVDividerGiftAdapter(context, R$color.fq_view_divider_color66);
        RecyclerView recyclerView = (RecyclerView) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R$layout.fq_face_gridview, (ViewGroup) null).findViewById(R$id.chart_face_gv);
        recyclerView.setLayoutManager(new GridLayoutManager(context, i2));
        recyclerView.addItemDecoration(rVDividerGiftAdapter);
        int i4 = i2 * i3;
        int i5 = i * i4;
        int i6 = i4 * (i + 1);
        if (i6 > list.size()) {
            i6 = list.size();
        }
        ArrayList arrayList = new ArrayList(list.subList(i5, i6));
        ((DefaultItemAnimator) recyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        final GiftAdapter giftAdapter = new GiftAdapter(arrayList, this.f18956m);
        recyclerView.setAdapter(giftAdapter);
        giftAdapter.bindToRecyclerView(recyclerView);
        giftAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.f.d.g.b
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                GiftPanelControl.this.m3212a(giftAdapter, baseQuickAdapter, view, i7);
            }
        });
        giftAdapter.setOnItemLongClickListener(new C5766a());
        return recyclerView;
    }

    /* renamed from: a */
    public /* synthetic */ void m3212a(GiftAdapter giftAdapter, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) baseQuickAdapter.getItem(i);
        if (giftDownloadItemEntity != null && !giftDownloadItemEntity.isStayTuned) {
            m3217a();
            giftAdapter.m14560b(i);
            AbstractC5769d dVar = this.f18957n;
            if (dVar != null) {
                dVar.mo3193a(iArr, giftDownloadItemEntity);
            }
        }
    }

    /* renamed from: a */
    public void m3206a(String str, boolean z) {
        try {
            GiftDownloadItemEntity a = m3207a(str);
            if (a != null) {
                if (!z) {
                    a.currentSendTotalNum = "0";
                }
                a.showThermometer = z;
                int string2int = NumberUtils.string2int(a.boomModeNum, 0);
                int string2int2 = NumberUtils.string2int(a.currentSendTotalNum, 0) + 1;
                a.currentSendTotalNum = String.valueOf(string2int2);
                if (string2int2 >= string2int) {
                    if (string2int2 == string2int) {
                        a.currentSendTotalNum = String.valueOf(string2int);
                        if (this.f18957n != null) {
                            a.isBoom = true;
                            this.f18957n.mo3195a();
                        }
                    } else {
                        a.currentSendTotalNum = "1";
                    }
                }
                m3213a(a);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m3204a(boolean z) {
        this.f18956m = z;
        List<View> list = this.f18952i;
        if (list != null && !list.isEmpty()) {
            Observable.m504a((Iterable) this.f18952i).m522a((Function) new C5768c(this, z)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5767b(this));
        }
    }

    /* renamed from: a */
    public final int m3215a(int i, int i2, int i3) {
        int i4 = i2 * i3;
        int i5 = i % i4;
        int i6 = i / i4;
        return i5 == 0 ? i6 : i6 + 1;
    }

    /* renamed from: a */
    public void m3211a(AbstractC5769d dVar) {
        this.f18957n = dVar;
    }

    /* renamed from: a */
    public final void m3217a() {
        for (View view : this.f18952i) {
            if (view instanceof RecyclerView) {
                RecyclerView.Adapter adapter = ((RecyclerView) view).getAdapter();
                if (adapter instanceof GiftAdapter) {
                    ((GiftAdapter) adapter).m14565a();
                }
            }
        }
    }

    /* renamed from: a */
    public GiftDownloadItemEntity m3207a(String str) {
        List<GiftDownloadItemEntity> list = this.f18951h;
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

    /* renamed from: a */
    public void m3213a(GiftDownloadItemEntity giftDownloadItemEntity) {
        List<View> list = this.f18952i;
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
