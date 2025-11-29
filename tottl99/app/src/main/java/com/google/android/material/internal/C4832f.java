package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.AbstractC0131m;
import androidx.appcompat.view.menu.AbstractC0133n;
import androidx.appcompat.view.menu.C0116g;
import androidx.appcompat.view.menu.C0120i;
import androidx.appcompat.view.menu.SubMenuC0140r;
import androidx.recyclerview.widget.C0752q;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import p006b.p028g.p038l.C1084e0;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2537h;

/* renamed from: com.google.android.material.internal.f */
/* loaded from: classes.dex */
public class C4832f implements AbstractC0131m {

    /* renamed from: a */
    private NavigationMenuView f18865a;

    /* renamed from: b */
    LinearLayout f18866b;

    /* renamed from: c */
    private AbstractC0131m.AbstractC0132a f18867c;

    /* renamed from: d */
    C0116g f18868d;

    /* renamed from: e */
    private int f18869e;

    /* renamed from: f */
    C4835c f18870f;

    /* renamed from: g */
    LayoutInflater f18871g;

    /* renamed from: h */
    int f18872h;

    /* renamed from: i */
    boolean f18873i;

    /* renamed from: j */
    ColorStateList f18874j;

    /* renamed from: k */
    ColorStateList f18875k;

    /* renamed from: l */
    Drawable f18876l;

    /* renamed from: m */
    int f18877m;

    /* renamed from: n */
    int f18878n;

    /* renamed from: o */
    int f18879o;

    /* renamed from: p */
    boolean f18880p;

    /* renamed from: r */
    private int f18882r;

    /* renamed from: s */
    private int f18883s;

    /* renamed from: t */
    int f18884t;

    /* renamed from: q */
    boolean f18881q = true;

    /* renamed from: u */
    private int f18885u = -1;

    /* renamed from: v */
    final View.OnClickListener f18886v = new View$OnClickListenerC4833a();

    /* renamed from: com.google.android.material.internal.f$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC4833a implements View.OnClickListener {
        View$OnClickListenerC4833a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z = true;
            C4832f.this.mo17523K(true);
            C0120i itemData = ((NavigationMenuItemView) view).getItemData();
            C4832f c4832f = C4832f.this;
            boolean mo617O = c4832f.f18868d.mo617O(itemData, c4832f, 0);
            if (itemData == null || !itemData.isCheckable() || !mo617O) {
                z = false;
            } else {
                C4832f.this.f18870f.mo17546j(itemData);
            }
            C4832f.this.mo17523K(false);
            if (z) {
                C4832f.this.mo537c(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$b */
    /* loaded from: classes.dex */
    public static class C4834b extends AbstractC4844l {
        public C4834b(View view) {
            super(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$c */
    /* loaded from: classes.dex */
    public class C4835c extends RecyclerView.AbstractC0662h<AbstractC4844l> {

        /* renamed from: a */
        private final ArrayList<AbstractC4837e> f18888a = new ArrayList<>();

        /* renamed from: b */
        private C0120i f18889b;

        /* renamed from: c */
        private boolean f18890c;

        C4835c() {
            m21661h();
        }

        /* renamed from: a */
        private void m21660a(int i, int i2) {
            while (i < i2) {
                ((C4839g) this.f18888a.get(i)).f18895b = true;
                i++;
            }
        }

        /* renamed from: h */
        private void m21661h() {
            if (this.f18890c) {
                return;
            }
            this.f18890c = true;
            this.f18888a.clear();
            this.f18888a.add(new C4836d());
            int i = -1;
            int size = C4832f.this.f18868d.mo609G().size();
            boolean z = false;
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                C0120i c0120i = C4832f.this.f18868d.mo609G().get(i3);
                if (c0120i.isChecked()) {
                    mo17546j(c0120i);
                }
                if (c0120i.isCheckable()) {
                    c0120i.mo735t(false);
                }
                if (c0120i.hasSubMenu()) {
                    SubMenu subMenu = c0120i.getSubMenu();
                    if (subMenu.hasVisibleItems()) {
                        if (i3 != 0) {
                            this.f18888a.add(new C4838f(C4832f.this.f18884t, 0));
                        }
                        this.f18888a.add(new C4839g(c0120i));
                        int size2 = this.f18888a.size();
                        int size3 = subMenu.size();
                        boolean z2 = false;
                        for (int i4 = 0; i4 < size3; i4++) {
                            C0120i c0120i2 = (C0120i) subMenu.getItem(i4);
                            if (c0120i2.isVisible()) {
                                if (!z2 && c0120i2.getIcon() != null) {
                                    z2 = true;
                                }
                                if (c0120i2.isCheckable()) {
                                    c0120i2.mo735t(false);
                                }
                                if (c0120i.isChecked()) {
                                    mo17546j(c0120i);
                                }
                                this.f18888a.add(new C4839g(c0120i2));
                            }
                        }
                        if (z2) {
                            m21660a(size2, this.f18888a.size());
                        }
                    }
                } else {
                    int groupId = c0120i.getGroupId();
                    if (groupId != i) {
                        i2 = this.f18888a.size();
                        z = c0120i.getIcon() != null;
                        if (i3 != 0) {
                            i2++;
                            ArrayList<AbstractC4837e> arrayList = this.f18888a;
                            int i5 = C4832f.this.f18884t;
                            arrayList.add(new C4838f(i5, i5));
                        }
                    } else if (!z && c0120i.getIcon() != null) {
                        m21660a(i2, this.f18888a.size());
                        z = true;
                    }
                    C4839g c4839g = new C4839g(c0120i);
                    c4839g.f18895b = z;
                    this.f18888a.add(c4839g);
                    i = groupId;
                }
            }
            this.f18890c = false;
        }

        /* renamed from: b */
        public Bundle mo17539b() {
            Bundle bundle = new Bundle();
            C0120i c0120i = this.f18889b;
            if (c0120i != null) {
                bundle.putInt("android:menu:checked", c0120i.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.f18888a.size();
            for (int i = 0; i < size; i++) {
                AbstractC4837e abstractC4837e = this.f18888a.get(i);
                if (abstractC4837e instanceof C4839g) {
                    C0120i mo17551a = ((C4839g) abstractC4837e).mo17551a();
                    View actionView = mo17551a != null ? mo17551a.getActionView() : null;
                    if (actionView != null) {
                        C4846h c4846h = new C4846h();
                        actionView.saveHierarchyState(c4846h);
                        sparseArray.put(mo17551a.getItemId(), c4846h);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:action_views", sparseArray);
            return bundle;
        }

        /* renamed from: c */
        public C0120i mo17540c() {
            return this.f18889b;
        }

        /* renamed from: d */
        int mo17541d() {
            int i = C4832f.this.f18866b.getChildCount() == 0 ? 0 : 1;
            for (int i2 = 0; i2 < C4832f.this.f18870f.getItemCount(); i2++) {
                if (C4832f.this.f18870f.getItemViewType(i2) == 0) {
                    i++;
                }
            }
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        /* renamed from: e */
        public void onBindViewHolder(AbstractC4844l abstractC4844l, int i) {
            int itemViewType = getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    ((TextView) abstractC4844l.itemView).setText(((C4839g) this.f18888a.get(i)).mo17551a().getTitle());
                    return;
                } else if (itemViewType != 2) {
                    return;
                } else {
                    C4838f c4838f = (C4838f) this.f18888a.get(i);
                    abstractC4844l.itemView.setPadding(0, c4838f.mo17550b(), 0, c4838f.mo17549a());
                    return;
                }
            }
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) abstractC4844l.itemView;
            navigationMenuItemView.setIconTintList(C4832f.this.f18875k);
            C4832f c4832f = C4832f.this;
            if (c4832f.f18873i) {
                navigationMenuItemView.setTextAppearance(c4832f.f18872h);
            }
            ColorStateList colorStateList = C4832f.this.f18874j;
            if (colorStateList != null) {
                navigationMenuItemView.setTextColor(colorStateList);
            }
            Drawable drawable = C4832f.this.f18876l;
            C1132w.m6327r0(navigationMenuItemView, drawable != null ? drawable.getConstantState().newDrawable() : null);
            C4839g c4839g = (C4839g) this.f18888a.get(i);
            navigationMenuItemView.setNeedsEmptyIcon(c4839g.f18895b);
            navigationMenuItemView.setHorizontalPadding(C4832f.this.f18877m);
            navigationMenuItemView.setIconPadding(C4832f.this.f18878n);
            C4832f c4832f2 = C4832f.this;
            if (c4832f2.f18880p) {
                navigationMenuItemView.setIconSize(c4832f2.f18879o);
            }
            navigationMenuItemView.setMaxLines(C4832f.this.f18882r);
            navigationMenuItemView.mo443e(c4839g.mo17551a(), 0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        /* renamed from: f */
        public AbstractC4844l mo33103onCreateViewHolder(ViewGroup viewGroup, int i) {
            if (i == 0) {
                C4832f c4832f = C4832f.this;
                return new C4841i(c4832f.f18871g, viewGroup, c4832f.f18886v);
            } else if (i == 1) {
                return new C4843k(C4832f.this.f18871g, viewGroup);
            } else {
                if (i == 2) {
                    return new C4842j(C4832f.this.f18871g, viewGroup);
                }
                if (i == 3) {
                    return new C4834b(C4832f.this.f18866b);
                }
                return null;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        /* renamed from: g */
        public void onViewRecycled(AbstractC4844l abstractC4844l) {
            if (abstractC4844l instanceof C4841i) {
                ((NavigationMenuItemView) abstractC4844l.itemView).mo17452D();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        public int getItemCount() {
            return this.f18888a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        public long getItemId(int i) {
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
        public int getItemViewType(int i) {
            AbstractC4837e abstractC4837e = this.f18888a.get(i);
            if (abstractC4837e instanceof C4838f) {
                return 2;
            }
            if (abstractC4837e instanceof C4836d) {
                return 3;
            }
            if (!(abstractC4837e instanceof C4839g)) {
                throw new RuntimeException("Unknown item type.");
            }
            return ((C4839g) abstractC4837e).mo17551a().hasSubMenu() ? 1 : 0;
        }

        /* renamed from: i */
        public void mo17545i(Bundle bundle) {
            C0120i mo17551a;
            View actionView;
            C4846h c4846h;
            C0120i mo17551a2;
            int i = bundle.getInt("android:menu:checked", 0);
            if (i != 0) {
                this.f18890c = true;
                int size = this.f18888a.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    }
                    AbstractC4837e abstractC4837e = this.f18888a.get(i2);
                    if ((abstractC4837e instanceof C4839g) && (mo17551a2 = ((C4839g) abstractC4837e).mo17551a()) != null && mo17551a2.getItemId() == i) {
                        mo17546j(mo17551a2);
                        break;
                    }
                    i2++;
                }
                this.f18890c = false;
                m21661h();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:action_views");
            if (sparseParcelableArray != null) {
                int size2 = this.f18888a.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    AbstractC4837e abstractC4837e2 = this.f18888a.get(i3);
                    if ((abstractC4837e2 instanceof C4839g) && (mo17551a = ((C4839g) abstractC4837e2).mo17551a()) != null && (actionView = mo17551a.getActionView()) != null && (c4846h = (C4846h) sparseParcelableArray.get(mo17551a.getItemId())) != null) {
                        actionView.restoreHierarchyState(c4846h);
                    }
                }
            }
        }

        /* renamed from: j */
        public void mo17546j(C0120i c0120i) {
            if (this.f18889b == c0120i || !c0120i.isCheckable()) {
                return;
            }
            C0120i c0120i2 = this.f18889b;
            if (c0120i2 != null) {
                c0120i2.setChecked(false);
            }
            this.f18889b = c0120i;
            c0120i.setChecked(true);
        }

        /* renamed from: k */
        public void mo17547k(boolean z) {
            this.f18890c = z;
        }

        /* renamed from: l */
        public void mo17548l() {
            m21661h();
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$d */
    /* loaded from: classes.dex */
    public static class C4836d implements AbstractC4837e {
        C4836d() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$e */
    /* loaded from: classes.dex */
    public interface AbstractC4837e {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$f */
    /* loaded from: classes.dex */
    public static class C4838f implements AbstractC4837e {

        /* renamed from: a */
        private final int f18892a;

        /* renamed from: b */
        private final int f18893b;

        public C4838f(int i, int i2) {
            this.f18892a = i;
            this.f18893b = i2;
        }

        /* renamed from: a */
        public int mo17549a() {
            return this.f18893b;
        }

        /* renamed from: b */
        public int mo17550b() {
            return this.f18892a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$g */
    /* loaded from: classes.dex */
    public static class C4839g implements AbstractC4837e {

        /* renamed from: a */
        private final C0120i f18894a;

        /* renamed from: b */
        boolean f18895b;

        C4839g(C0120i c0120i) {
            this.f18894a = c0120i;
        }

        /* renamed from: a */
        public C0120i mo17551a() {
            return this.f18894a;
        }
    }

    /* renamed from: com.google.android.material.internal.f$h */
    /* loaded from: classes.dex */
    private class C4840h extends C0752q {
        C4840h(RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // androidx.recyclerview.widget.C0752q, p006b.p028g.p038l.C1065a
        /* renamed from: g */
        public void mo2823g(View view, C1098c c1098c) {
            super.mo2823g(view, c1098c);
            c1098c.mo6021e0(C1098c.C1100b.m6179a(C4832f.this.f18870f.mo17541d(), 0, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$i */
    /* loaded from: classes.dex */
    public static class C4841i extends AbstractC4844l {
        public C4841i(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(C2537h.f11084g, viewGroup, false));
            this.itemView.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$j */
    /* loaded from: classes.dex */
    public static class C4842j extends AbstractC4844l {
        public C4842j(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(C2537h.f11086i, viewGroup, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$k */
    /* loaded from: classes.dex */
    public static class C4843k extends AbstractC4844l {
        public C4843k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(C2537h.f11087j, viewGroup, false));
        }
    }

    /* renamed from: com.google.android.material.internal.f$l */
    /* loaded from: classes.dex */
    private static abstract class AbstractC4844l extends RecyclerView.AbstractC0658d0 {
        public AbstractC4844l(View view) {
            super(view);
        }
    }

    /* renamed from: L */
    private void m21623L() {
        int i = (this.f18866b.getChildCount() != 0 || !this.f18881q) ? 0 : this.f18883s;
        NavigationMenuView navigationMenuView = this.f18865a;
        navigationMenuView.setPadding(0, i, 0, navigationMenuView.getPaddingBottom());
    }

    /* renamed from: A */
    public void mo17513A(int i) {
        this.f18869e = i;
    }

    /* renamed from: B */
    public void mo17514B(Drawable drawable) {
        this.f18876l = drawable;
        mo537c(false);
    }

    /* renamed from: C */
    public void mo17515C(int i) {
        this.f18877m = i;
        mo537c(false);
    }

    /* renamed from: D */
    public void mo17516D(int i) {
        this.f18878n = i;
        mo537c(false);
    }

    /* renamed from: E */
    public void mo17517E(int i) {
        if (this.f18879o != i) {
            this.f18879o = i;
            this.f18880p = true;
            mo537c(false);
        }
    }

    /* renamed from: F */
    public void mo17518F(ColorStateList colorStateList) {
        this.f18875k = colorStateList;
        mo537c(false);
    }

    /* renamed from: G */
    public void mo17519G(int i) {
        this.f18882r = i;
        mo537c(false);
    }

    /* renamed from: H */
    public void mo17520H(int i) {
        this.f18872h = i;
        this.f18873i = true;
        mo537c(false);
    }

    /* renamed from: I */
    public void mo17521I(ColorStateList colorStateList) {
        this.f18874j = colorStateList;
        mo537c(false);
    }

    /* renamed from: J */
    public void mo17522J(int i) {
        this.f18885u = i;
        NavigationMenuView navigationMenuView = this.f18865a;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(i);
        }
    }

    /* renamed from: K */
    public void mo17523K(boolean z) {
        C4835c c4835c = this.f18870f;
        if (c4835c != null) {
            c4835c.mo17547k(z);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: b */
    public void mo536b(C0116g c0116g, boolean z) {
        AbstractC0131m.AbstractC0132a abstractC0132a = this.f18867c;
        if (abstractC0132a != null) {
            abstractC0132a.mo339b(c0116g, z);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: c */
    public void mo537c(boolean z) {
        C4835c c4835c = this.f18870f;
        if (c4835c != null) {
            c4835c.mo17548l();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: d */
    public int mo538d() {
        return this.f18869e;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: e */
    public boolean mo560e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: f */
    public boolean mo539f(C0116g c0116g, C0120i c0120i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: g */
    public boolean mo540g(C0116g c0116g, C0120i c0120i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: i */
    public void mo542i(Context context, C0116g c0116g) {
        this.f18871g = LayoutInflater.from(context);
        this.f18868d = c0116g;
        this.f18884t = context.getResources().getDimensionPixelOffset(C2533d.f10983n);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: j */
    public void mo561j(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f18865a.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                this.f18870f.mo17545i(bundle2);
            }
            SparseArray sparseParcelableArray2 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray2 == null) {
                return;
            }
            this.f18866b.restoreHierarchyState(sparseParcelableArray2);
        }
    }

    /* renamed from: k */
    public void mo17524k(View view) {
        this.f18866b.addView(view);
        NavigationMenuView navigationMenuView = this.f18865a;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: l */
    public boolean mo544l(SubMenuC0140r subMenuC0140r) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: m */
    public Parcelable mo563m() {
        Bundle bundle = new Bundle();
        if (this.f18865a != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f18865a.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        C4835c c4835c = this.f18870f;
        if (c4835c != null) {
            bundle.putBundle("android:menu:adapter", c4835c.mo17539b());
        }
        if (this.f18866b != null) {
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            this.f18866b.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray2);
        }
        return bundle;
    }

    /* renamed from: n */
    public void mo17525n(C1084e0 c1084e0) {
        int mo5959h = c1084e0.mo5959h();
        if (this.f18883s != mo5959h) {
            this.f18883s = mo5959h;
            m21623L();
        }
        NavigationMenuView navigationMenuView = this.f18865a;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, c1084e0.mo5955e());
        C1132w.m6306h(this.f18866b, c1084e0);
    }

    /* renamed from: o */
    public C0120i mo17526o() {
        return this.f18870f.mo17540c();
    }

    /* renamed from: p */
    public int mo17527p() {
        return this.f18866b.getChildCount();
    }

    /* renamed from: q */
    public Drawable mo17528q() {
        return this.f18876l;
    }

    /* renamed from: r */
    public int mo17529r() {
        return this.f18877m;
    }

    /* renamed from: s */
    public int mo17530s() {
        return this.f18878n;
    }

    /* renamed from: t */
    public int mo17531t() {
        return this.f18882r;
    }

    /* renamed from: u */
    public ColorStateList mo17532u() {
        return this.f18874j;
    }

    /* renamed from: v */
    public ColorStateList mo17533v() {
        return this.f18875k;
    }

    /* renamed from: w */
    public AbstractC0133n mo17534w(ViewGroup viewGroup) {
        if (this.f18865a == null) {
            NavigationMenuView navigationMenuView = (NavigationMenuView) this.f18871g.inflate(C2537h.f11088k, viewGroup, false);
            this.f18865a = navigationMenuView;
            navigationMenuView.setAccessibilityDelegateCompat(new C4840h(this.f18865a));
            if (this.f18870f == null) {
                this.f18870f = new C4835c();
            }
            int i = this.f18885u;
            if (i != -1) {
                this.f18865a.setOverScrollMode(i);
            }
            this.f18866b = (LinearLayout) this.f18871g.inflate(C2537h.f11085h, (ViewGroup) this.f18865a, false);
            this.f18865a.setAdapter(this.f18870f);
        }
        return this.f18865a;
    }

    /* renamed from: x */
    public View mo17535x(int i) {
        View inflate = this.f18871g.inflate(i, (ViewGroup) this.f18866b, false);
        mo17524k(inflate);
        return inflate;
    }

    /* renamed from: y */
    public void mo17536y(boolean z) {
        if (this.f18881q != z) {
            this.f18881q = z;
            m21623L();
        }
    }

    /* renamed from: z */
    public void mo17537z(C0120i c0120i) {
        this.f18870f.mo17546j(c0120i);
    }
}
