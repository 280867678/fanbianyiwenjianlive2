package p067e.slzhibo.library.ui.view.custom;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.annotation.Nullable;
import android.support.p001v4.view.ViewPager;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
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
import java.util.ArrayList;
import java.util.List;
import p067e.blankj.utilcode.util.ConvertUtils;
import p067e.slzhibo.library.utils.C5970b0;
import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.functions.Consumer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;

/* renamed from: e.t.a.h.f.a.s1 */
/* loaded from: classes2.dex */
public class ComponentsPanelControl {

    /* renamed from: c */
    public Context f18539c;

    /* renamed from: d */
    public LayoutInflater f18540d;

    /* renamed from: e */
    public LinearLayout f18541e;

    /* renamed from: f */
    public ViewPager f18542f;

    /* renamed from: g */
    public ViewPagerAdapter f18543g;

    /* renamed from: h */
    public List<ComponentsEntity> f18544h;

    /* renamed from: m */
    public ComponentsDialog.AbstractC2439b f18549m;

    /* renamed from: a */
    public int f18537a = 4;

    /* renamed from: b */
    public int f18538b = 2;

    /* renamed from: i */
    public List<View> f18545i = new ArrayList();

    /* renamed from: j */
    public boolean f18546j = false;

    /* renamed from: k */
    public int f18547k = -1;

    /* renamed from: l */
    public int f18548l = 0;

    /* compiled from: ComponentsPanelControl.java */
    /* renamed from: e.t.a.h.f.a.s1$a */
    /* loaded from: classes2.dex */
    public class C5543a implements Consumer<RecyclerView.Adapter> {
        public C5543a(ComponentsPanelControl s1Var) {
        }

        /* renamed from: a */
        public void accept(RecyclerView.Adapter adapter) throws Exception {
            adapter.notifyDataSetChanged();
        }
    }

    /* compiled from: ComponentsPanelControl.java */
    /* renamed from: e.t.a.h.f.a.s1$b */
    /* loaded from: classes2.dex */
    public class C5544b implements Function<View, ObservableSource<RecyclerView.Adapter>> {

        /* renamed from: b */
        public final /* synthetic */ boolean f18550b;

        public C5544b(ComponentsPanelControl s1Var, boolean z) {
            this.f18550b = z;
        }

        /* renamed from: a */
        public ObservableSource<RecyclerView.Adapter> apply(View view) throws Exception {
            RecyclerView.Adapter adapter = ((RecyclerView) view).getAdapter();
            if (adapter instanceof C5546d) {
                for (ComponentsEntity componentsEntity : ((C5546d) adapter).getData()) {
                    if (componentsEntity.isCacheLotteryComponents()) {
                        componentsEntity.isRedDot = this.f18550b;
                    } else {
                        componentsEntity.isRedDot = false;
                    }
                }
            }
            return Observable.m503a(adapter);
        }
    }

    /* compiled from: ComponentsPanelControl.java */
    /* renamed from: e.t.a.h.f.a.s1$c */
    /* loaded from: classes2.dex */
    public class C5545c implements BaseQuickAdapter.OnItemClickListener {
        public C5545c() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            ComponentsEntity componentsEntity = (ComponentsEntity) baseQuickAdapter.getItem(i);
            if (ComponentsPanelControl.this.f18549m != null) {
                ComponentsPanelControl.this.f18549m.mo15841a(i, componentsEntity);
            }
        }
    }

    /* compiled from: ComponentsPanelControl.java */
    /* renamed from: e.t.a.h.f.a.s1$d */
    /* loaded from: classes2.dex */
    public class C5546d extends BaseQuickAdapter<ComponentsEntity, BaseViewHolder> {
        public C5546d(@Nullable ComponentsPanelControl s1Var, List<ComponentsEntity> list) {
            super(R$layout.fq_item_grid_game_view, list);
        }

        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, ComponentsEntity componentsEntity) {
            baseViewHolder.setText(R$id.tv_name, C5970b0.m1622a(componentsEntity.name, 7));
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_img);
            ImageView imageView2 = (ImageView) baseViewHolder.getView(R$id.iv_dot);
            int i = 4;
            if (!componentsEntity.isCacheLotteryComponents() || !TextUtils.equals(componentsEntity.name, this.mContext.getString(R$string.fq_lottery_menu))) {
                imageView2.setVisibility(4);
                GlideUtils.loadImage(this.mContext, imageView, componentsEntity.imgUrl, R$drawable.fq_ic_live_game_placeholder);
                return;
            }
            GlideUtils.loadTargetToImage(this.mContext, imageView, R$drawable.fq_ic_lottery);
            if (componentsEntity.isRedDot) {
                i = 0;
            }
            imageView2.setVisibility(i);
        }
    }

    /* compiled from: ComponentsPanelControl.java */
    /* renamed from: e.t.a.h.f.a.s1$e */
    /* loaded from: classes2.dex */
    public class C5547e implements ViewPager.OnPageChangeListener {
        public C5547e() {
        }

        @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            ComponentsPanelControl s1Var = ComponentsPanelControl.this;
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            s1Var.f18546j = z;
        }

        @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            if (ComponentsPanelControl.this.f18546j && ComponentsPanelControl.this.f18547k <= i2 && ComponentsPanelControl.this.f18547k >= i2) {
                int unused = ComponentsPanelControl.this.f18547k;
            }
            ComponentsPanelControl.this.f18547k = i2;
        }

        @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            ComponentsPanelControl.this.f18548l = i;
            for (int i2 = 0; i2 < ComponentsPanelControl.this.f18541e.getChildCount(); i2++) {
                ComponentsPanelControl.this.f18541e.getChildAt(i2).setSelected(false);
            }
            ComponentsPanelControl.this.f18541e.getChildAt(i).setSelected(true);
        }

        public /* synthetic */ C5547e(ComponentsPanelControl s1Var, C5543a aVar) {
            this();
        }
    }

    public ComponentsPanelControl(Context context, ViewPager viewPager, LinearLayout linearLayout, List<ComponentsEntity> list) {
        this.f18539c = context;
        this.f18544h = list;
        this.f18540d = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f18542f = viewPager;
        this.f18541e = linearLayout;
        if (list != null && !list.isEmpty()) {
            m3517a();
        }
    }

    public void setOnItemClickListener(ComponentsDialog.AbstractC2439b bVar) {
        this.f18549m = bVar;
    }

    /* renamed from: a */
    public void m3510a(List<ComponentsEntity> list) {
        this.f18544h = list;
        this.f18541e.removeAllViews();
        this.f18542f.removeAllViews();
        m3517a();
    }

    /* renamed from: a */
    public void m3509a(boolean z) {
        List<View> list = this.f18545i;
        if (list != null && !list.isEmpty()) {
            Observable.m504a((Iterable) this.f18545i).m522a((Function) new C5544b(this, z)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m494b(new C5543a(this));
        }
    }

    /* renamed from: a */
    public final void m3517a() {
        if (this.f18544h == null) {
            this.f18544h = new ArrayList();
        }
        int a = m3515a(this.f18544h.size(), this.f18537a, this.f18538b);
        if (this.f18545i == null) {
            this.f18545i = new ArrayList();
        }
        this.f18545i.clear();
        int i = 0;
        for (int i2 = 0; i2 < a; i2++) {
            this.f18545i.add(m3514a(this.f18539c, i2, this.f18544h, this.f18537a, this.f18538b));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ConvertUtils.m10356a(6.0f), ConvertUtils.m10356a(6.0f));
            layoutParams.setMargins(8, 0, 8, 0);
            if (a > 1) {
                this.f18541e.addView(m3516a(i2), layoutParams);
            }
        }
        this.f18543g = new ViewPagerAdapter(this.f18545i);
        this.f18542f.setAdapter(this.f18543g);
        this.f18542f.addOnPageChangeListener(new C5547e(this, null));
        this.f18542f.setCurrentItem(this.f18548l);
        if (a > 1) {
            this.f18541e.getChildAt(this.f18548l).setSelected(true);
        }
        LinearLayout linearLayout = this.f18541e;
        if (a <= 1) {
            i = 8;
        }
        linearLayout.setVisibility(i);
    }

    @SuppressLint({"InflateParams"})
    /* renamed from: a */
    public final ImageView m3516a(int i) {
        ImageView imageView = (ImageView) this.f18540d.inflate(R$layout.fq_dot_image, (ViewGroup) null).findViewById(R$id.face_dot);
        imageView.setId(i);
        return imageView;
    }

    /* renamed from: a */
    public final View m3514a(Context context, int i, List<ComponentsEntity> list, int i2, int i3) {
        RecyclerView recyclerView = (RecyclerView) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R$layout.fq_face_gridview, (ViewGroup) null).findViewById(R$id.chart_face_gv);
        recyclerView.setLayoutManager(new GridLayoutManager(context, i2));
        int i4 = i2 * i3;
        int i5 = i * i4;
        int i6 = i4 * (i + 1);
        if (i6 > list.size()) {
            i6 = list.size();
        }
        C5546d dVar = new C5546d(this, new ArrayList(list.subList(i5, i6)));
        recyclerView.setAdapter(dVar);
        dVar.bindToRecyclerView(recyclerView);
        dVar.setOnItemClickListener(new C5545c());
        return recyclerView;
    }

    /* renamed from: a */
    public final int m3515a(int i, int i2, int i3) {
        int i4 = i2 * i3;
        int i5 = i % i4;
        int i6 = i / i4;
        return i5 == 0 ? i6 : i6 + 1;
    }
}
