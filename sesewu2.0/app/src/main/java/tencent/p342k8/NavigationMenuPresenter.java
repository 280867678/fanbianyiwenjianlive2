package tencent.p342k8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.internal.NavigationMenuItemView;
import com.google.android.material.internal.NavigationMenuView;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p180f1.RecyclerViewAccessibilityDelegate;
import tencent.p457o.MenuBuilder;
import tencent.p457o.MenuItemImpl;
import tencent.p457o.MenuPresenter;
import tencent.p457o.SubMenuBuilder;
import tencent.p458o0.ViewCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;

/* renamed from: tencent.k8.d */
/* loaded from: classes.dex */
public class NavigationMenuPresenter implements MenuPresenter {

    /* renamed from: a */
    public NavigationMenuView f12680a;

    /* renamed from: b */
    public LinearLayout f12681b;

    /* renamed from: c */
    public MenuBuilder f12682c;

    /* renamed from: d */
    public int f12683d;

    /* renamed from: e */
    public C2854c f12684e;

    /* renamed from: f */
    public LayoutInflater f12685f;

    /* renamed from: g */
    public int f12686g;

    /* renamed from: h */
    public boolean f12687h;

    /* renamed from: i */
    public ColorStateList f12688i;

    /* renamed from: j */
    public ColorStateList f12689j;

    /* renamed from: k */
    public Drawable f12690k;

    /* renamed from: l */
    public int f12691l;

    /* renamed from: m */
    public int f12692m;

    /* renamed from: n */
    public int f12693n;

    /* renamed from: o */
    public boolean f12694o;

    /* renamed from: q */
    public int f12696q;

    /* renamed from: r */
    public int f12697r;

    /* renamed from: s */
    public int f12698s;

    /* renamed from: p */
    public boolean f12695p = true;

    /* renamed from: t */
    public int f12699t = -1;

    /* renamed from: u */
    public final View.OnClickListener f12700u = new View$OnClickListenerC2852a();

    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: tencent.k8.d$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC2852a implements View.OnClickListener {
        public View$OnClickListenerC2852a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z = true;
            NavigationMenuPresenter.this.m7412m(true);
            MenuItemImpl itemData = ((NavigationMenuItemView) view).getItemData();
            NavigationMenuPresenter dVar = NavigationMenuPresenter.this;
            boolean s = dVar.f12682c.m6662s(itemData, dVar, 0);
            if (itemData == null || !itemData.isCheckable() || !s) {
                z = false;
            } else {
                NavigationMenuPresenter.this.f12684e.m7409b(itemData);
            }
            NavigationMenuPresenter.this.m7412m(false);
            if (z) {
                NavigationMenuPresenter.this.mo5227f(false);
            }
        }
    }

    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: tencent.k8.d$b */
    /* loaded from: classes.dex */
    public static class C2853b extends AbstractC2863l {
        public C2853b(View view) {
            super(view);
        }
    }

    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: tencent.k8.d$c */
    /* loaded from: classes.dex */
    public class C2854c extends RecyclerView.AbstractC0158g<AbstractC2863l> {

        /* renamed from: a */
        public final ArrayList<AbstractC2856e> f12701a = new ArrayList<>();

        /* renamed from: b */
        public MenuItemImpl f12702b;

        /* renamed from: c */
        public boolean f12703c;

        public C2854c() {
            m7410a();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v1, types: [int] */
        /* JADX WARN: Type inference failed for: r12v5 */
        /* JADX WARN: Type inference failed for: r9v7, types: [tencent.o.r, tencent.o.g] */
        /* renamed from: a */
        public final void m7410a() {
            if (!this.f12703c) {
                this.f12703c = true;
                this.f12701a.clear();
                this.f12701a.add(new C2855d());
                int i = -1;
                int size = NavigationMenuPresenter.this.f12682c.m6666l().size();
                boolean z = false;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 0;
                while (i2 < size) {
                    MenuItemImpl iVar = NavigationMenuPresenter.this.f12682c.m6666l().get(i2);
                    if (iVar.isChecked()) {
                        m7409b(iVar);
                    }
                    if (iVar.isCheckable()) {
                        iVar.m6641k(z);
                    }
                    if (iVar.hasSubMenu()) {
                        ?? r9 = iVar.f15171o;
                        if (r9.hasVisibleItems()) {
                            if (i2 != 0) {
                                ArrayList<AbstractC2856e> arrayList = this.f12701a;
                                int i4 = NavigationMenuPresenter.this.f12698s;
                                int i5 = z ? 1 : 0;
                                int i6 = z ? 1 : 0;
                                int i7 = z ? 1 : 0;
                                int i8 = z ? 1 : 0;
                                arrayList.add(new C2857f(i4, i5));
                            }
                            this.f12701a.add(new C2858g(iVar));
                            int size2 = r9.size();
                            boolean z3 = z;
                            boolean z4 = z3;
                            int i9 = z3;
                            while (i9 < size2) {
                                MenuItemImpl iVar2 = (MenuItemImpl) r9.getItem(i9);
                                z4 = z4;
                                if (iVar2.isVisible()) {
                                    if (!z4) {
                                        z4 = z4;
                                        if (iVar2.getIcon() != null) {
                                            z4 = true;
                                        }
                                    }
                                    if (iVar2.isCheckable()) {
                                        iVar2.m6641k(z);
                                    }
                                    if (iVar.isChecked()) {
                                        m7409b(iVar);
                                    }
                                    this.f12701a.add(new C2858g(iVar2));
                                }
                                z = false;
                                i9++;
                                z4 = z4;
                            }
                            if (z4) {
                                int size3 = this.f12701a.size();
                                for (int size4 = this.f12701a.size(); size4 < size3; size4++) {
                                    ((C2858g) this.f12701a.get(size4)).f12707b = true;
                                }
                            }
                        }
                    } else {
                        int i10 = iVar.f15158b;
                        if (i10 != i) {
                            i3 = this.f12701a.size();
                            z2 = iVar.getIcon() != null;
                            if (i2 != 0) {
                                i3++;
                                ArrayList<AbstractC2856e> arrayList2 = this.f12701a;
                                int i11 = NavigationMenuPresenter.this.f12698s;
                                arrayList2.add(new C2857f(i11, i11));
                            }
                        } else if (!z2 && iVar.getIcon() != null) {
                            int size5 = this.f12701a.size();
                            for (int i12 = i3; i12 < size5; i12++) {
                                ((C2858g) this.f12701a.get(i12)).f12707b = true;
                            }
                            z2 = true;
                        }
                        C2858g gVar = new C2858g(iVar);
                        gVar.f12707b = z2;
                        this.f12701a.add(gVar);
                        i = i10;
                    }
                    i2++;
                    z = false;
                }
                boolean z5 = z ? 1 : 0;
                boolean z6 = z ? 1 : 0;
                boolean z7 = z ? 1 : 0;
                boolean z8 = z ? 1 : 0;
                this.f12703c = z5;
            }
        }

        /* renamed from: b */
        public void m7409b(MenuItemImpl iVar) {
            if (this.f12702b != iVar && iVar.isCheckable()) {
                MenuItemImpl iVar2 = this.f12702b;
                if (iVar2 != null) {
                    iVar2.setChecked(false);
                }
                this.f12702b = iVar;
                iVar.setChecked(true);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
        public int getItemCount() {
            return this.f12701a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
        public long getItemId(int i) {
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
        public int getItemViewType(int i) {
            AbstractC2856e eVar = this.f12701a.get(i);
            if (eVar instanceof C2857f) {
                return 2;
            }
            if (eVar instanceof C2855d) {
                return 3;
            }
            if (eVar instanceof C2858g) {
                return ((C2858g) eVar).f12706a.hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
        public void onBindViewHolder(AbstractC2863l lVar, int i) {
            AbstractC2863l lVar2 = lVar;
            int itemViewType = getItemViewType(i);
            if (itemViewType == 0) {
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) lVar2.itemView;
                navigationMenuItemView.setIconTintList(NavigationMenuPresenter.this.f12689j);
                NavigationMenuPresenter dVar = NavigationMenuPresenter.this;
                if (dVar.f12687h) {
                    navigationMenuItemView.setTextAppearance(dVar.f12686g);
                }
                ColorStateList colorStateList = NavigationMenuPresenter.this.f12688i;
                if (colorStateList != null) {
                    navigationMenuItemView.setTextColor(colorStateList);
                }
                Drawable drawable = NavigationMenuPresenter.this.f12690k;
                Drawable newDrawable = drawable != null ? drawable.getConstantState().newDrawable() : null;
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                navigationMenuItemView.setBackground(newDrawable);
                C2858g gVar = (C2858g) this.f12701a.get(i);
                navigationMenuItemView.setNeedsEmptyIcon(gVar.f12707b);
                navigationMenuItemView.setHorizontalPadding(NavigationMenuPresenter.this.f12691l);
                navigationMenuItemView.setIconPadding(NavigationMenuPresenter.this.f12692m);
                NavigationMenuPresenter dVar2 = NavigationMenuPresenter.this;
                if (dVar2.f12694o) {
                    navigationMenuItemView.setIconSize(dVar2.f12693n);
                }
                navigationMenuItemView.setMaxLines(NavigationMenuPresenter.this.f12696q);
                navigationMenuItemView.mo6624d(gVar.f12706a, 0);
            } else if (itemViewType == 1) {
                ((TextView) lVar2.itemView).setText(((C2858g) this.f12701a.get(i)).f12706a.f15161e);
            } else if (itemViewType == 2) {
                C2857f fVar = (C2857f) this.f12701a.get(i);
                lVar2.itemView.setPadding(0, fVar.f12704a, 0, fVar.f12705b);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
        public AbstractC2863l onCreateViewHolder(ViewGroup viewGroup, int i) {
            AbstractC2863l lVar;
            if (i == 0) {
                NavigationMenuPresenter dVar = NavigationMenuPresenter.this;
                lVar = new C2860i(dVar.f12685f, viewGroup, dVar.f12700u);
            } else if (i == 1) {
                lVar = new C2862k(NavigationMenuPresenter.this.f12685f, viewGroup);
            } else if (i == 2) {
                lVar = new C2861j(NavigationMenuPresenter.this.f12685f, viewGroup);
            } else if (i != 3) {
                return null;
            } else {
                return new C2853b(NavigationMenuPresenter.this.f12681b);
            }
            return lVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
        public void onViewRecycled(AbstractC2863l lVar) {
            AbstractC2863l lVar2 = lVar;
            if (lVar2 instanceof C2860i) {
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) lVar2.itemView;
                FrameLayout frameLayout = navigationMenuItemView.f2277z;
                if (frameLayout != null) {
                    frameLayout.removeAllViews();
                }
                navigationMenuItemView.f2276y.setCompoundDrawables(null, null, null, null);
            }
        }
    }

    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: tencent.k8.d$d */
    /* loaded from: classes.dex */
    public static class C2855d implements AbstractC2856e {
    }

    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: tencent.k8.d$e */
    /* loaded from: classes.dex */
    public interface AbstractC2856e {
    }

    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: tencent.k8.d$f */
    /* loaded from: classes.dex */
    public static class C2857f implements AbstractC2856e {

        /* renamed from: a */
        public final int f12704a;

        /* renamed from: b */
        public final int f12705b;

        public C2857f(int i, int i2) {
            this.f12704a = i;
            this.f12705b = i2;
        }
    }

    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: tencent.k8.d$g */
    /* loaded from: classes.dex */
    public static class C2858g implements AbstractC2856e {

        /* renamed from: a */
        public final MenuItemImpl f12706a;

        /* renamed from: b */
        public boolean f12707b;

        public C2858g(MenuItemImpl iVar) {
            this.f12706a = iVar;
        }
    }

    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: tencent.k8.d$h */
    /* loaded from: classes.dex */
    public class C2859h extends RecyclerViewAccessibilityDelegate {
        public C2859h(RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // tencent.p180f1.RecyclerViewAccessibilityDelegate, tencent.p458o0.AccessibilityDelegateCompat
        /* renamed from: d */
        public void mo557d(View view, AccessibilityNodeInfoCompat bVar) {
            int i;
            int i2;
            super.mo557d(view, bVar);
            C2854c cVar = NavigationMenuPresenter.this.f12684e;
            if (NavigationMenuPresenter.this.f12681b.getChildCount() == 0) {
                i2 = 0;
                i = 0;
            } else {
                i2 = 1;
                i = 0;
            }
            while (i < NavigationMenuPresenter.this.f12684e.getItemCount()) {
                if (NavigationMenuPresenter.this.f12684e.getItemViewType(i) == 0) {
                    i2++;
                }
                i++;
            }
            bVar.m5041s(new AccessibilityNodeInfoCompat.C4258b(AccessibilityNodeInfo.CollectionInfo.obtain(i2, 0, false)));
        }
    }

    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: tencent.k8.d$i */
    /* loaded from: classes.dex */
    public static class C2860i extends AbstractC2863l {
        public C2860i(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(R.layout.design_navigation_item, viewGroup, false));
            this.itemView.setOnClickListener(onClickListener);
        }
    }

    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: tencent.k8.d$j */
    /* loaded from: classes.dex */
    public static class C2861j extends AbstractC2863l {
        public C2861j(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R.layout.design_navigation_item_separator, viewGroup, false));
        }
    }

    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: tencent.k8.d$k */
    /* loaded from: classes.dex */
    public static class C2862k extends AbstractC2863l {
        public C2862k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R.layout.design_navigation_item_subheader, viewGroup, false));
        }
    }

    /* compiled from: NavigationMenuPresenter.java */
    /* renamed from: tencent.k8.d$l */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2863l extends RecyclerView.AbstractC0155d0 {
        public AbstractC2863l(View view) {
            super(view);
        }
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: a */
    public void mo5232a(MenuBuilder gVar, boolean z) {
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: b */
    public void mo5231b(Context context, MenuBuilder gVar) {
        this.f12685f = LayoutInflater.from(context);
        this.f12682c = gVar;
        this.f12698s = context.getResources().getDimensionPixelOffset(R.dimen.design_navigation_separator_vertical_padding);
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: c */
    public void mo5230c(Parcelable parcelable) {
        MenuItemImpl iVar;
        View actionView;
        ParcelableSparseArray fVar;
        MenuItemImpl iVar2;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f12680a.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                C2854c cVar = this.f12684e;
                Objects.requireNonNull(cVar);
                int i = bundle2.getInt("android:menu:checked", 0);
                if (i != 0) {
                    cVar.f12703c = true;
                    int size = cVar.f12701a.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            break;
                        }
                        AbstractC2856e eVar = cVar.f12701a.get(i2);
                        if ((eVar instanceof C2858g) && (iVar2 = ((C2858g) eVar).f12706a) != null && iVar2.f15157a == i) {
                            cVar.m7409b(iVar2);
                            break;
                        }
                        i2++;
                    }
                    cVar.f12703c = false;
                    cVar.m7410a();
                }
                SparseArray sparseParcelableArray2 = bundle2.getSparseParcelableArray("android:menu:action_views");
                if (sparseParcelableArray2 != null) {
                    int size2 = cVar.f12701a.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        AbstractC2856e eVar2 = cVar.f12701a.get(i3);
                        if (!(!(eVar2 instanceof C2858g) || (iVar = ((C2858g) eVar2).f12706a) == null || (actionView = iVar.getActionView()) == null || (fVar = (ParcelableSparseArray) sparseParcelableArray2.get(iVar.f15157a)) == null)) {
                            actionView.restoreHierarchyState(fVar);
                        }
                    }
                }
            }
            SparseArray sparseParcelableArray3 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray3 != null) {
                this.f12681b.restoreHierarchyState(sparseParcelableArray3);
            }
        }
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: d */
    public boolean mo5229d(SubMenuBuilder rVar) {
        return false;
    }

    /* renamed from: e */
    public void m7414e(int i) {
        this.f12691l = i;
        mo5227f(false);
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: f */
    public void mo5227f(boolean z) {
        C2854c cVar = this.f12684e;
        if (cVar != null) {
            cVar.m7410a();
            cVar.notifyDataSetChanged();
        }
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: g */
    public boolean mo5226g() {
        return false;
    }

    @Override // tencent.p457o.MenuPresenter
    public int getId() {
        return this.f12683d;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: h */
    public Parcelable mo5225h() {
        Bundle bundle = new Bundle();
        if (this.f12680a != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f12680a.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        C2854c cVar = this.f12684e;
        if (cVar != null) {
            Objects.requireNonNull(cVar);
            Bundle bundle2 = new Bundle();
            MenuItemImpl iVar = cVar.f12702b;
            if (iVar != null) {
                bundle2.putInt("android:menu:checked", iVar.f15157a);
            }
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            int size = cVar.f12701a.size();
            for (int i = 0; i < size; i++) {
                AbstractC2856e eVar = cVar.f12701a.get(i);
                if (eVar instanceof C2858g) {
                    MenuItemImpl iVar2 = ((C2858g) eVar).f12706a;
                    View actionView = iVar2 != null ? iVar2.getActionView() : null;
                    if (actionView != null) {
                        ParcelableSparseArray fVar = new ParcelableSparseArray();
                        actionView.saveHierarchyState(fVar);
                        sparseArray2.put(iVar2.f15157a, fVar);
                    }
                }
            }
            bundle2.putSparseParcelableArray("android:menu:action_views", sparseArray2);
            bundle.putBundle("android:menu:adapter", bundle2);
        }
        if (this.f12681b != null) {
            SparseArray<? extends Parcelable> sparseArray3 = new SparseArray<>();
            this.f12681b.saveHierarchyState(sparseArray3);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray3);
        }
        return bundle;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: i */
    public boolean mo6627i(MenuBuilder gVar, MenuItemImpl iVar) {
        return false;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: j */
    public boolean mo6626j(MenuBuilder gVar, MenuItemImpl iVar) {
        return false;
    }

    /* renamed from: l */
    public void m7413l(int i) {
        this.f12692m = i;
        mo5227f(false);
    }

    /* renamed from: m */
    public void m7412m(boolean z) {
        C2854c cVar = this.f12684e;
        if (cVar != null) {
            cVar.f12703c = z;
        }
    }

    /* renamed from: n */
    public final void m7411n() {
        int i = (this.f12681b.getChildCount() != 0 || !this.f12695p) ? 0 : this.f12697r;
        NavigationMenuView navigationMenuView = this.f12680a;
        navigationMenuView.setPadding(0, i, 0, navigationMenuView.getPaddingBottom());
    }
}
