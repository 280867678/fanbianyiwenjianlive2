package p067e.slzhibo.library.ui.view.custom;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.annotation.Nullable;
import android.support.p001v4.view.ViewPager;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.ui.view.dialog.LiveMoreDialog;
import com.slzhibo.library.ui.view.gift.giftpanel.ViewPagerAdapter;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;
import p067e.blankj.utilcode.util.ConvertUtils;
import p067e.slzhibo.library.utils.DBUtils;
import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.functions.Consumer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;

/* compiled from: LiveMorePanelView.java */
/* renamed from: e.t.a.h.f.a.v1 */
/* loaded from: classes2.dex */
public class C5554v1 {

    /* renamed from: c */
    public Context f18564c;

    /* renamed from: d */
    public LayoutInflater f18565d;

    /* renamed from: e */
    public LinearLayout f18566e;

    /* renamed from: f */
    public ViewPager f18567f;

    /* renamed from: g */
    public ViewPagerAdapter f18568g;

    /* renamed from: h */
    public List<MenuEntity> f18569h;

    /* renamed from: m */
    public LiveMoreDialog.AbstractC2538a f18574m;

    /* renamed from: a */
    public int f18562a = 4;

    /* renamed from: b */
    public int f18563b = 2;

    /* renamed from: i */
    public List<View> f18570i = new ArrayList();

    /* renamed from: j */
    public boolean f18571j = false;

    /* renamed from: k */
    public int f18572k = -1;

    /* renamed from: l */
    public int f18573l = 0;

    /* compiled from: LiveMorePanelView.java */
    /* renamed from: e.t.a.h.f.a.v1$a */
    /* loaded from: classes2.dex */
    public class C5555a implements Consumer<RecyclerView.Adapter> {
        public C5555a(C5554v1 v1Var) {
        }

        /* renamed from: a */
        public void accept(RecyclerView.Adapter adapter) throws Exception {
            adapter.notifyDataSetChanged();
        }
    }

    /* compiled from: LiveMorePanelView.java */
    /* renamed from: e.t.a.h.f.a.v1$b */
    /* loaded from: classes2.dex */
    public class C5556b implements Function<View, ObservableSource<RecyclerView.Adapter>> {
        public C5556b(C5554v1 v1Var) {
        }

        /* renamed from: a */
        public ObservableSource<RecyclerView.Adapter> apply(View view) throws Exception {
            return Observable.m503a(((RecyclerView) view).getAdapter());
        }
    }

    /* compiled from: LiveMorePanelView.java */
    /* renamed from: e.t.a.h.f.a.v1$c */
    /* loaded from: classes2.dex */
    public class C5557c implements BaseQuickAdapter.OnItemClickListener {
        public C5557c() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
            if (C5554v1.this.f18574m != null) {
                C5554v1.this.f18574m.mo15472a(i, menuEntity);
            }
        }
    }

    /* compiled from: LiveMorePanelView.java */
    /* renamed from: e.t.a.h.f.a.v1$d */
    /* loaded from: classes2.dex */
    public class C5558d extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
        public C5558d(@Nullable C5554v1 v1Var, List<MenuEntity> list) {
            super(R$layout.fq_item_grid_live_more_view, list);
        }

        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
            baseViewHolder.setText(R$id.tv_name, menuEntity.getMenuTitle());
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_img);
            ImageView imageView2 = (ImageView) baseViewHolder.getView(R$id.iv_dot);
            int i = 0;
            if (menuEntity.getMenuType() == 274) {
                if (!DBUtils.m1519j()) {
                    i = 4;
                }
                imageView2.setVisibility(i);
            } else if (menuEntity.getMenuType() == 275) {
                if (!SysConfigInfoManager.getInstance().isEnableQMInteractRedDot()) {
                    i = 4;
                }
                imageView2.setVisibility(i);
            } else {
                imageView2.setVisibility(4);
            }
            if (menuEntity.getMenuType() == 273) {
                imageView.setImageResource(menuEntity.isSelected ? R$drawable.fq_ic_live_more_translate_selected : R$drawable.fq_ic_live_more_translate_def);
            } else {
                imageView.setImageResource(menuEntity.getMenuIcon());
            }
        }
    }

    /* compiled from: LiveMorePanelView.java */
    /* renamed from: e.t.a.h.f.a.v1$e */
    /* loaded from: classes2.dex */
    public class C5559e implements ViewPager.OnPageChangeListener {
        public C5559e() {
        }

        @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            C5554v1 v1Var = C5554v1.this;
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            v1Var.f18571j = z;
        }

        @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            if (C5554v1.this.f18571j && C5554v1.this.f18572k <= i2 && C5554v1.this.f18572k >= i2) {
                int unused = C5554v1.this.f18572k;
            }
            C5554v1.this.f18572k = i2;
        }

        @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            C5554v1.this.f18573l = i;
            for (int i2 = 0; i2 < C5554v1.this.f18566e.getChildCount(); i2++) {
                C5554v1.this.f18566e.getChildAt(i2).setSelected(false);
            }
            C5554v1.this.f18566e.getChildAt(i).setSelected(true);
        }

        public /* synthetic */ C5559e(C5554v1 v1Var, LiveMorePanelView u1Var) {
            this();
        }
    }

    public C5554v1(Context context, ViewPager viewPager, LinearLayout linearLayout, List<MenuEntity> list) {
        this.f18564c = context;
        this.f18569h = list;
        this.f18565d = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f18567f = viewPager;
        this.f18566e = linearLayout;
        m3501a();
    }

    public void setOnItemClickListener(LiveMoreDialog.AbstractC2538a aVar) {
        this.f18574m = aVar;
    }

    /* renamed from: b */
    public void m3493b() {
        List<View> list = this.f18570i;
        if (list != null && !list.isEmpty()) {
            Observable.m504a((Iterable) this.f18570i).m522a((Function) new C5556b(this)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m494b(new C5555a(this));
        }
    }

    /* renamed from: a */
    public void m3494a(List<MenuEntity> list) {
        this.f18569h = list;
        this.f18566e.removeAllViews();
        this.f18567f.removeAllViews();
        m3501a();
    }

    /* renamed from: a */
    public final void m3501a() {
        if (this.f18569h == null) {
            this.f18569h = new ArrayList();
        }
        int a = m3499a(this.f18569h.size(), this.f18562a, this.f18563b);
        if (this.f18570i == null) {
            this.f18570i = new ArrayList();
        }
        this.f18570i.clear();
        int i = 0;
        for (int i2 = 0; i2 < a; i2++) {
            this.f18570i.add(m3498a(this.f18564c, i2, this.f18569h, this.f18562a, this.f18563b));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ConvertUtils.m10356a(6.0f), ConvertUtils.m10356a(6.0f));
            layoutParams.setMargins(8, 0, 8, 0);
            if (a > 1) {
                this.f18566e.addView(m3500a(i2), layoutParams);
            }
        }
        this.f18568g = new ViewPagerAdapter(this.f18570i);
        this.f18567f.setAdapter(this.f18568g);
        this.f18567f.addOnPageChangeListener(new C5559e(this, null));
        this.f18567f.setCurrentItem(this.f18573l);
        if (a > 1) {
            this.f18566e.getChildAt(this.f18573l).setSelected(true);
        }
        LinearLayout linearLayout = this.f18566e;
        if (a <= 1) {
            i = 8;
        }
        linearLayout.setVisibility(i);
    }

    @SuppressLint({"InflateParams"})
    /* renamed from: a */
    public final ImageView m3500a(int i) {
        ImageView imageView = (ImageView) this.f18565d.inflate(R$layout.fq_dot_image, (ViewGroup) null).findViewById(R$id.face_dot);
        imageView.setId(i);
        return imageView;
    }

    /* renamed from: a */
    public final View m3498a(Context context, int i, List<MenuEntity> list, int i2, int i3) {
        RecyclerView recyclerView = (RecyclerView) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R$layout.fq_face_gridview, (ViewGroup) null).findViewById(R$id.chart_face_gv);
        recyclerView.setLayoutManager(new GridLayoutManager(context, i2));
        int i4 = i2 * i3;
        int i5 = i * i4;
        int i6 = i4 * (i + 1);
        if (i6 > list.size()) {
            i6 = list.size();
        }
        C5558d dVar = new C5558d(this, new ArrayList(list.subList(i5, i6)));
        recyclerView.setAdapter(dVar);
        dVar.bindToRecyclerView(recyclerView);
        dVar.setOnItemClickListener(new C5557c());
        return recyclerView;
    }

    /* renamed from: a */
    public final int m3499a(int i, int i2, int i3) {
        int i4 = i2 * i3;
        int i5 = i % i4;
        int i6 = i / i4;
        return i5 == 0 ? i6 : i6 + 1;
    }
}
