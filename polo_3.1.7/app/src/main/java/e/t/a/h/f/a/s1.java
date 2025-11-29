package e.t.a.h.f.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.annotation.Nullable;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.ui.view.dialog.ComponentsDialog;
import com.slzhibo.library.ui.view.gift.giftpanel.ViewPagerAdapter;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.t.a.i.b0;
import f.a.a0.h;
import f.a.m;
import f.a.p;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ComponentsPanelControl.java */
/* loaded from: classes2.dex */
public class s1 {

    /* renamed from: c  reason: collision with root package name */
    public Context f12747c;

    /* renamed from: d  reason: collision with root package name */
    public LayoutInflater f12748d;

    /* renamed from: e  reason: collision with root package name */
    public LinearLayout f12749e;

    /* renamed from: f  reason: collision with root package name */
    public ViewPager f12750f;

    /* renamed from: g  reason: collision with root package name */
    public ViewPagerAdapter f12751g;

    /* renamed from: h  reason: collision with root package name */
    public List<ComponentsEntity> f12752h;
    public ComponentsDialog.b m;

    /* renamed from: a  reason: collision with root package name */
    public int f12745a = 4;

    /* renamed from: b  reason: collision with root package name */
    public int f12746b = 2;

    /* renamed from: i  reason: collision with root package name */
    public List<View> f12753i = new ArrayList();
    public boolean j = false;
    public int k = -1;
    public int l = 0;

    /* compiled from: ComponentsPanelControl.java */
    /* loaded from: classes2.dex */
    public class a implements f.a.a0.e<RecyclerView.Adapter> {
        public a(s1 s1Var) {
        }

        /* renamed from: a */
        public void accept(RecyclerView.Adapter adapter) throws Exception {
            adapter.notifyDataSetChanged();
        }
    }

    /* compiled from: ComponentsPanelControl.java */
    /* loaded from: classes2.dex */
    public class b implements h<View, p<RecyclerView.Adapter>> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f12754b;

        public b(s1 s1Var, boolean z) {
            this.f12754b = z;
        }

        /* renamed from: a */
        public p<RecyclerView.Adapter> apply(View view) throws Exception {
            RecyclerView.Adapter adapter = ((RecyclerView) view).getAdapter();
            if (adapter instanceof d) {
                for (ComponentsEntity componentsEntity : ((d) adapter).getData()) {
                    if (componentsEntity.isCacheLotteryComponents()) {
                        componentsEntity.isRedDot = this.f12754b;
                    } else {
                        componentsEntity.isRedDot = false;
                    }
                }
            }
            return m.a(adapter);
        }
    }

    /* compiled from: ComponentsPanelControl.java */
    /* loaded from: classes2.dex */
    public class c implements BaseQuickAdapter.OnItemClickListener {
        public c() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            ComponentsEntity componentsEntity = (ComponentsEntity) baseQuickAdapter.getItem(i2);
            if (s1.this.m != null) {
                s1.this.m.a(i2, componentsEntity);
            }
        }
    }

    /* compiled from: ComponentsPanelControl.java */
    /* loaded from: classes2.dex */
    public class d extends BaseQuickAdapter<ComponentsEntity, BaseViewHolder> {
        public d(@Nullable s1 s1Var, List<ComponentsEntity> list) {
            super(R$layout.fq_item_grid_game_view, list);
        }

        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, ComponentsEntity componentsEntity) {
            baseViewHolder.setText(R$id.tv_name, b0.a(componentsEntity.name, 7));
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_img);
            ImageView imageView2 = (ImageView) baseViewHolder.getView(R$id.iv_dot);
            int i2 = 4;
            if (!componentsEntity.isCacheLotteryComponents() || !TextUtils.equals(componentsEntity.name, this.mContext.getString(R$string.fq_lottery_menu))) {
                imageView2.setVisibility(4);
                GlideUtils.loadImage(this.mContext, imageView, componentsEntity.imgUrl, R$drawable.fq_ic_live_game_placeholder);
                return;
            }
            GlideUtils.loadTargetToImage(this.mContext, imageView, R$drawable.fq_ic_lottery);
            if (componentsEntity.isRedDot) {
                i2 = 0;
            }
            imageView2.setVisibility(i2);
        }
    }

    /* compiled from: ComponentsPanelControl.java */
    /* loaded from: classes2.dex */
    public class e implements ViewPager.OnPageChangeListener {
        public e() {
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i2) {
            s1 s1Var = s1.this;
            boolean z = true;
            if (i2 != 1) {
                z = false;
            }
            s1Var.j = z;
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i2, float f2, int i3) {
            if (s1.this.j && s1.this.k <= i3 && s1.this.k >= i3) {
                int unused = s1.this.k;
            }
            s1.this.k = i3;
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i2) {
            s1.this.l = i2;
            for (int i3 = 0; i3 < s1.this.f12749e.getChildCount(); i3++) {
                s1.this.f12749e.getChildAt(i3).setSelected(false);
            }
            s1.this.f12749e.getChildAt(i2).setSelected(true);
        }

        public /* synthetic */ e(s1 s1Var, a aVar) {
            this();
        }
    }

    public s1(Context context, ViewPager viewPager, LinearLayout linearLayout, List<ComponentsEntity> list) {
        this.f12747c = context;
        this.f12752h = list;
        this.f12748d = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f12750f = viewPager;
        this.f12749e = linearLayout;
        if (list != null && !list.isEmpty()) {
            a();
        }
    }

    public void setOnItemClickListener(ComponentsDialog.b bVar) {
        this.m = bVar;
    }

    public void a(List<ComponentsEntity> list) {
        this.f12752h = list;
        this.f12749e.removeAllViews();
        this.f12750f.removeAllViews();
        a();
    }

    public void a(boolean z) {
        List<View> list = this.f12753i;
        if (list != null && !list.isEmpty()) {
            m.a((Iterable) this.f12753i).a((h) new b(this, z)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).b(new a(this));
        }
    }

    public final void a() {
        if (this.f12752h == null) {
            this.f12752h = new ArrayList();
        }
        int a2 = a(this.f12752h.size(), this.f12745a, this.f12746b);
        if (this.f12753i == null) {
            this.f12753i = new ArrayList();
        }
        this.f12753i.clear();
        int i2 = 0;
        for (int i3 = 0; i3 < a2; i3++) {
            this.f12753i.add(a(this.f12747c, i3, this.f12752h, this.f12745a, this.f12746b));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(e.b.a.b.d.a(6.0f), e.b.a.b.d.a(6.0f));
            layoutParams.setMargins(8, 0, 8, 0);
            if (a2 > 1) {
                this.f12749e.addView(a(i3), layoutParams);
            }
        }
        this.f12751g = new ViewPagerAdapter(this.f12753i);
        this.f12750f.setAdapter(this.f12751g);
        this.f12750f.addOnPageChangeListener(new e(this, null));
        this.f12750f.setCurrentItem(this.l);
        if (a2 > 1) {
            this.f12749e.getChildAt(this.l).setSelected(true);
        }
        LinearLayout linearLayout = this.f12749e;
        if (a2 <= 1) {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
    }

    @SuppressLint({"InflateParams"})
    public final ImageView a(int i2) {
        ImageView imageView = (ImageView) this.f12748d.inflate(R$layout.fq_dot_image, (ViewGroup) null).findViewById(R$id.face_dot);
        imageView.setId(i2);
        return imageView;
    }

    public final View a(Context context, int i2, List<ComponentsEntity> list, int i3, int i4) {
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
