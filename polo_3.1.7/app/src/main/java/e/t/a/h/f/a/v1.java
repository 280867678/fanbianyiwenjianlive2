package e.t.a.h.f.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.annotation.Nullable;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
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
import f.a.a0.h;
import f.a.m;
import f.a.p;
import java.util.ArrayList;
import java.util.List;

/* compiled from: LiveMorePanelView.java */
/* loaded from: classes2.dex */
public class v1 {

    /* renamed from: c  reason: collision with root package name */
    public Context f12768c;

    /* renamed from: d  reason: collision with root package name */
    public LayoutInflater f12769d;

    /* renamed from: e  reason: collision with root package name */
    public LinearLayout f12770e;

    /* renamed from: f  reason: collision with root package name */
    public ViewPager f12771f;

    /* renamed from: g  reason: collision with root package name */
    public ViewPagerAdapter f12772g;

    /* renamed from: h  reason: collision with root package name */
    public List<MenuEntity> f12773h;
    public LiveMoreDialog.a m;

    /* renamed from: a  reason: collision with root package name */
    public int f12766a = 4;

    /* renamed from: b  reason: collision with root package name */
    public int f12767b = 2;

    /* renamed from: i  reason: collision with root package name */
    public List<View> f12774i = new ArrayList();
    public boolean j = false;
    public int k = -1;
    public int l = 0;

    /* compiled from: LiveMorePanelView.java */
    /* loaded from: classes2.dex */
    public class a implements f.a.a0.e<RecyclerView.Adapter> {
        public a(v1 v1Var) {
        }

        /* renamed from: a */
        public void accept(RecyclerView.Adapter adapter) throws Exception {
            adapter.notifyDataSetChanged();
        }
    }

    /* compiled from: LiveMorePanelView.java */
    /* loaded from: classes2.dex */
    public class b implements h<View, p<RecyclerView.Adapter>> {
        public b(v1 v1Var) {
        }

        /* renamed from: a */
        public p<RecyclerView.Adapter> apply(View view) throws Exception {
            return m.a(((RecyclerView) view).getAdapter());
        }
    }

    /* compiled from: LiveMorePanelView.java */
    /* loaded from: classes2.dex */
    public class c implements BaseQuickAdapter.OnItemClickListener {
        public c() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i2);
            if (v1.this.m != null) {
                v1.this.m.a(i2, menuEntity);
            }
        }
    }

    /* compiled from: LiveMorePanelView.java */
    /* loaded from: classes2.dex */
    public class d extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
        public d(@Nullable v1 v1Var, List<MenuEntity> list) {
            super(R$layout.fq_item_grid_live_more_view, list);
        }

        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
            baseViewHolder.setText(R$id.tv_name, menuEntity.getMenuTitle());
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_img);
            ImageView imageView2 = (ImageView) baseViewHolder.getView(R$id.iv_dot);
            int i2 = 0;
            if (menuEntity.getMenuType() == 274) {
                if (!e.t.a.i.h.j()) {
                    i2 = 4;
                }
                imageView2.setVisibility(i2);
            } else if (menuEntity.getMenuType() == 275) {
                if (!SysConfigInfoManager.getInstance().isEnableQMInteractRedDot()) {
                    i2 = 4;
                }
                imageView2.setVisibility(i2);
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
    /* loaded from: classes2.dex */
    public class e implements ViewPager.OnPageChangeListener {
        public e() {
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i2) {
            v1 v1Var = v1.this;
            boolean z = true;
            if (i2 != 1) {
                z = false;
            }
            v1Var.j = z;
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i2, float f2, int i3) {
            if (v1.this.j && v1.this.k <= i3 && v1.this.k >= i3) {
                int unused = v1.this.k;
            }
            v1.this.k = i3;
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i2) {
            v1.this.l = i2;
            for (int i3 = 0; i3 < v1.this.f12770e.getChildCount(); i3++) {
                v1.this.f12770e.getChildAt(i3).setSelected(false);
            }
            v1.this.f12770e.getChildAt(i2).setSelected(true);
        }

        public /* synthetic */ e(v1 v1Var, u1 u1Var) {
            this();
        }
    }

    public v1(Context context, ViewPager viewPager, LinearLayout linearLayout, List<MenuEntity> list) {
        this.f12768c = context;
        this.f12773h = list;
        this.f12769d = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f12771f = viewPager;
        this.f12770e = linearLayout;
        a();
    }

    public void setOnItemClickListener(LiveMoreDialog.a aVar) {
        this.m = aVar;
    }

    public void b() {
        List<View> list = this.f12774i;
        if (list != null && !list.isEmpty()) {
            m.a((Iterable) this.f12774i).a((h) new b(this)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).b(new a(this));
        }
    }

    public void a(List<MenuEntity> list) {
        this.f12773h = list;
        this.f12770e.removeAllViews();
        this.f12771f.removeAllViews();
        a();
    }

    public final void a() {
        if (this.f12773h == null) {
            this.f12773h = new ArrayList();
        }
        int a2 = a(this.f12773h.size(), this.f12766a, this.f12767b);
        if (this.f12774i == null) {
            this.f12774i = new ArrayList();
        }
        this.f12774i.clear();
        int i2 = 0;
        for (int i3 = 0; i3 < a2; i3++) {
            this.f12774i.add(a(this.f12768c, i3, this.f12773h, this.f12766a, this.f12767b));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(e.b.a.b.d.a(6.0f), e.b.a.b.d.a(6.0f));
            layoutParams.setMargins(8, 0, 8, 0);
            if (a2 > 1) {
                this.f12770e.addView(a(i3), layoutParams);
            }
        }
        this.f12772g = new ViewPagerAdapter(this.f12774i);
        this.f12771f.setAdapter(this.f12772g);
        this.f12771f.addOnPageChangeListener(new e(this, null));
        this.f12771f.setCurrentItem(this.l);
        if (a2 > 1) {
            this.f12770e.getChildAt(this.l).setSelected(true);
        }
        LinearLayout linearLayout = this.f12770e;
        if (a2 <= 1) {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
    }

    @SuppressLint({"InflateParams"})
    public final ImageView a(int i2) {
        ImageView imageView = (ImageView) this.f12769d.inflate(R$layout.fq_dot_image, (ViewGroup) null).findViewById(R$id.face_dot);
        imageView.setId(i2);
        return imageView;
    }

    public final View a(Context context, int i2, List<MenuEntity> list, int i3, int i4) {
        RecyclerView recyclerView = (RecyclerView) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R$layout.fq_face_gridview, (ViewGroup) null).findViewById(R$id.chart_face_gv);
        recyclerView.setLayoutManager(new GridLayoutManager(context, i3));
        int i5 = i3 * i4;
        int i6 = i2 * i5;
        int i7 = i5 * (i2 + 1);
        if (i7 > list.size()) {
            i7 = list.size();
        }
        d dVar = new d(this, new ArrayList(list.subList(i6, i7)));
        recyclerView.setAdapter(dVar);
        dVar.bindToRecyclerView(recyclerView);
        dVar.setOnItemClickListener(new c());
        return recyclerView;
    }

    public final int a(int i2, int i3, int i4) {
        int i5 = i3 * i4;
        int i6 = i2 % i5;
        int i7 = i2 / i5;
        return i6 == 0 ? i7 : i7 + 1;
    }
}
