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
import androidx.appcompat.view.menu.AbstractC0141m;
import androidx.appcompat.view.menu.AbstractC0143n;
import androidx.appcompat.view.menu.C0126g;
import androidx.appcompat.view.menu.C0130i;
import androidx.appcompat.view.menu.SubMenuC0150r;
import androidx.recyclerview.widget.C0776q;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import p006b.p028g.p038l.C1110e0;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2579h;

/* renamed from: com.google.android.material.internal.f */
/* loaded from: classes.dex */
public class C4929f implements AbstractC0141m {

    /* renamed from: a */
    private NavigationMenuView f19051a;

    /* renamed from: b */
    LinearLayout f19052b;

    /* renamed from: c */
    private AbstractC0141m.AbstractC0142a f19053c;

    /* renamed from: d */
    C0126g f19054d;

    /* renamed from: e */
    private int f19055e;

    /* renamed from: f */
    C4932c f19056f;

    /* renamed from: g */
    LayoutInflater f19057g;

    /* renamed from: h */
    int f19058h;

    /* renamed from: i */
    boolean f19059i;

    /* renamed from: j */
    ColorStateList f19060j;

    /* renamed from: k */
    ColorStateList f19061k;

    /* renamed from: l */
    Drawable f19062l;

    /* renamed from: m */
    int f19063m;

    /* renamed from: n */
    int f19064n;

    /* renamed from: o */
    int f19065o;

    /* renamed from: p */
    boolean f19066p;

    /* renamed from: r */
    private int f19068r;

    /* renamed from: s */
    private int f19069s;

    /* renamed from: t */
    int f19070t;

    /* renamed from: q */
    boolean f19067q = true;

    /* renamed from: u */
    private int f19071u = -1;

    /* renamed from: v */
    final View.OnClickListener f19072v = new View$OnClickListenerC4930a();

    /* renamed from: com.google.android.material.internal.f$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC4930a implements View.OnClickListener {
        View$OnClickListenerC4930a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z = true;
            C4929f.this.m10297K(true);
            C0130i itemData = ((NavigationMenuItemView) view).getItemData();
            C4929f c4929f = C4929f.this;
            boolean m27219O = c4929f.f19054d.m27219O(itemData, c4929f, 0);
            if (itemData == null || !itemData.isCheckable() || !m27219O) {
                z = false;
            } else {
                C4929f.this.f19056f.m10261j(itemData);
            }
            C4929f.this.m10297K(false);
            if (z) {
                C4929f.this.mo10293c(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$b */
    /* loaded from: classes.dex */
    public static class C4931b extends AbstractC4941l {
        public C4931b(View view) {
            super(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$c */
    /* loaded from: classes.dex */
    public class C4932c extends RecyclerView.AbstractC0679h<AbstractC4941l> {

        /* renamed from: a */
        private final ArrayList<AbstractC4934e> f19074a = new ArrayList<>();

        /* renamed from: b */
        private C0130i f19075b;

        /* renamed from: c */
        private boolean f19076c;

        C4932c() {
            m10263h();
        }

        /* renamed from: a */
        private void m10270a(int i, int i2) {
            while (i < i2) {
                ((C4936g) this.f19074a.get(i)).f19081b = true;
                i++;
            }
        }

        /* renamed from: h */
        private void m10263h() {
            if (this.f19076c) {
                return;
            }
            this.f19076c = true;
            this.f19074a.clear();
            this.f19074a.add(new C4933d());
            int i = -1;
            int size = C4929f.this.f19054d.m27223G().size();
            boolean z = false;
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                C0130i c0130i = C4929f.this.f19054d.m27223G().get(i3);
                if (c0130i.isChecked()) {
                    m10261j(c0130i);
                }
                if (c0130i.isCheckable()) {
                    c0130i.m27158t(false);
                }
                if (c0130i.hasSubMenu()) {
                    SubMenu subMenu = c0130i.getSubMenu();
                    if (subMenu.hasVisibleItems()) {
                        if (i3 != 0) {
                            this.f19074a.add(new C4935f(C4929f.this.f19070t, 0));
                        }
                        this.f19074a.add(new C4936g(c0130i));
                        int size2 = this.f19074a.size();
                        int size3 = subMenu.size();
                        boolean z2 = false;
                        for (int i4 = 0; i4 < size3; i4++) {
                            C0130i c0130i2 = (C0130i) subMenu.getItem(i4);
                            if (c0130i2.isVisible()) {
                                if (!z2 && c0130i2.getIcon() != null) {
                                    z2 = true;
                                }
                                if (c0130i2.isCheckable()) {
                                    c0130i2.m27158t(false);
                                }
                                if (c0130i.isChecked()) {
                                    m10261j(c0130i);
                                }
                                this.f19074a.add(new C4936g(c0130i2));
                            }
                        }
                        if (z2) {
                            m10270a(size2, this.f19074a.size());
                        }
                    }
                } else {
                    int groupId = c0130i.getGroupId();
                    if (groupId != i) {
                        i2 = this.f19074a.size();
                        z = c0130i.getIcon() != null;
                        if (i3 != 0) {
                            i2++;
                            ArrayList<AbstractC4934e> arrayList = this.f19074a;
                            int i5 = C4929f.this.f19070t;
                            arrayList.add(new C4935f(i5, i5));
                        }
                    } else if (!z && c0130i.getIcon() != null) {
                        m10270a(i2, this.f19074a.size());
                        z = true;
                    }
                    C4936g c4936g = new C4936g(c0130i);
                    c4936g.f19081b = z;
                    this.f19074a.add(c4936g);
                    i = groupId;
                }
            }
            this.f19076c = false;
        }

        /* renamed from: b */
        public Bundle m10269b() {
            Bundle bundle = new Bundle();
            C0130i c0130i = this.f19075b;
            if (c0130i != null) {
                bundle.putInt("android:menu:checked", c0130i.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.f19074a.size();
            for (int i = 0; i < size; i++) {
                AbstractC4934e abstractC4934e = this.f19074a.get(i);
                if (abstractC4934e instanceof C4936g) {
                    C0130i m10256a = ((C4936g) abstractC4934e).m10256a();
                    View actionView = m10256a != null ? m10256a.getActionView() : null;
                    if (actionView != null) {
                        C4943h c4943h = new C4943h();
                        actionView.saveHierarchyState(c4943h);
                        sparseArray.put(m10256a.getItemId(), c4943h);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:action_views", sparseArray);
            return bundle;
        }

        /* renamed from: c */
        public C0130i m10268c() {
            return this.f19075b;
        }

        /* renamed from: d */
        int m10267d() {
            int i = C4929f.this.f19052b.getChildCount() == 0 ? 0 : 1;
            for (int i2 = 0; i2 < C4929f.this.f19056f.getItemCount(); i2++) {
                if (C4929f.this.f19056f.getItemViewType(i2) == 0) {
                    i++;
                }
            }
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: e */
        public void onBindViewHolder(AbstractC4941l abstractC4941l, int i) {
            int itemViewType = getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    ((TextView) abstractC4941l.itemView).setText(((C4936g) this.f19074a.get(i)).m10256a().getTitle());
                    return;
                } else if (itemViewType != 2) {
                    return;
                } else {
                    C4935f c4935f = (C4935f) this.f19074a.get(i);
                    abstractC4941l.itemView.setPadding(0, c4935f.m10257b(), 0, c4935f.m10258a());
                    return;
                }
            }
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) abstractC4941l.itemView;
            navigationMenuItemView.setIconTintList(C4929f.this.f19061k);
            C4929f c4929f = C4929f.this;
            if (c4929f.f19059i) {
                navigationMenuItemView.setTextAppearance(c4929f.f19058h);
            }
            ColorStateList colorStateList = C4929f.this.f19060j;
            if (colorStateList != null) {
                navigationMenuItemView.setTextColor(colorStateList);
            }
            Drawable drawable = C4929f.this.f19062l;
            C1158w.m22566r0(navigationMenuItemView, drawable != null ? drawable.getConstantState().newDrawable() : null);
            C4936g c4936g = (C4936g) this.f19074a.get(i);
            navigationMenuItemView.setNeedsEmptyIcon(c4936g.f19081b);
            navigationMenuItemView.setHorizontalPadding(C4929f.this.f19063m);
            navigationMenuItemView.setIconPadding(C4929f.this.f19064n);
            C4929f c4929f2 = C4929f.this;
            if (c4929f2.f19066p) {
                navigationMenuItemView.setIconSize(c4929f2.f19065o);
            }
            navigationMenuItemView.setMaxLines(C4929f.this.f19068r);
            navigationMenuItemView.mo10380e(c4936g.m10256a(), 0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: f */
        public AbstractC4941l mo27673onCreateViewHolder(ViewGroup viewGroup, int i) {
            if (i == 0) {
                C4929f c4929f = C4929f.this;
                return new C4938i(c4929f.f19057g, viewGroup, c4929f.f19072v);
            } else if (i == 1) {
                return new C4940k(C4929f.this.f19057g, viewGroup);
            } else {
                if (i == 2) {
                    return new C4939j(C4929f.this.f19057g, viewGroup);
                }
                if (i == 3) {
                    return new C4931b(C4929f.this.f19052b);
                }
                return null;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: g */
        public void onViewRecycled(AbstractC4941l abstractC4941l) {
            if (abstractC4941l instanceof C4938i) {
                ((NavigationMenuItemView) abstractC4941l.itemView).m10383D();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public int getItemCount() {
            return this.f19074a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public long getItemId(int i) {
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public int getItemViewType(int i) {
            AbstractC4934e abstractC4934e = this.f19074a.get(i);
            if (abstractC4934e instanceof C4935f) {
                return 2;
            }
            if (abstractC4934e instanceof C4933d) {
                return 3;
            }
            if (!(abstractC4934e instanceof C4936g)) {
                throw new RuntimeException("Unknown item type.");
            }
            return ((C4936g) abstractC4934e).m10256a().hasSubMenu() ? 1 : 0;
        }

        /* renamed from: i */
        public void m10262i(Bundle bundle) {
            C0130i m10256a;
            View actionView;
            C4943h c4943h;
            C0130i m10256a2;
            int i = bundle.getInt("android:menu:checked", 0);
            if (i != 0) {
                this.f19076c = true;
                int size = this.f19074a.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    }
                    AbstractC4934e abstractC4934e = this.f19074a.get(i2);
                    if ((abstractC4934e instanceof C4936g) && (m10256a2 = ((C4936g) abstractC4934e).m10256a()) != null && m10256a2.getItemId() == i) {
                        m10261j(m10256a2);
                        break;
                    }
                    i2++;
                }
                this.f19076c = false;
                m10263h();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:action_views");
            if (sparseParcelableArray != null) {
                int size2 = this.f19074a.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    AbstractC4934e abstractC4934e2 = this.f19074a.get(i3);
                    if ((abstractC4934e2 instanceof C4936g) && (m10256a = ((C4936g) abstractC4934e2).m10256a()) != null && (actionView = m10256a.getActionView()) != null && (c4943h = (C4943h) sparseParcelableArray.get(m10256a.getItemId())) != null) {
                        actionView.restoreHierarchyState(c4943h);
                    }
                }
            }
        }

        /* renamed from: j */
        public void m10261j(C0130i c0130i) {
            if (this.f19075b == c0130i || !c0130i.isCheckable()) {
                return;
            }
            C0130i c0130i2 = this.f19075b;
            if (c0130i2 != null) {
                c0130i2.setChecked(false);
            }
            this.f19075b = c0130i;
            c0130i.setChecked(true);
        }

        /* renamed from: k */
        public void m10260k(boolean z) {
            this.f19076c = z;
        }

        /* renamed from: l */
        public void m10259l() {
            m10263h();
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$d */
    /* loaded from: classes.dex */
    public static class C4933d implements AbstractC4934e {
        C4933d() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$e */
    /* loaded from: classes.dex */
    public interface AbstractC4934e {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$f */
    /* loaded from: classes.dex */
    public static class C4935f implements AbstractC4934e {

        /* renamed from: a */
        private final int f19078a;

        /* renamed from: b */
        private final int f19079b;

        public C4935f(int i, int i2) {
            this.f19078a = i;
            this.f19079b = i2;
        }

        /* renamed from: a */
        public int m10258a() {
            return this.f19079b;
        }

        /* renamed from: b */
        public int m10257b() {
            return this.f19078a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$g */
    /* loaded from: classes.dex */
    public static class C4936g implements AbstractC4934e {

        /* renamed from: a */
        private final C0130i f19080a;

        /* renamed from: b */
        boolean f19081b;

        C4936g(C0130i c0130i) {
            this.f19080a = c0130i;
        }

        /* renamed from: a */
        public C0130i m10256a() {
            return this.f19080a;
        }
    }

    /* renamed from: com.google.android.material.internal.f$h */
    /* loaded from: classes.dex */
    private class C4937h extends C0776q {
        C4937h(RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // androidx.recyclerview.widget.C0776q, p006b.p028g.p038l.C1091a
        /* renamed from: g */
        public void mo9474g(View view, C1124c c1124c) {
            super.mo9474g(view, c1124c);
            c1124c.m22756e0(C1124c.C1126b.m22709a(C4929f.this.f19056f.m10267d(), 0, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$i */
    /* loaded from: classes.dex */
    public static class C4938i extends AbstractC4941l {
        public C4938i(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(C2579h.f11118g, viewGroup, false));
            this.itemView.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$j */
    /* loaded from: classes.dex */
    public static class C4939j extends AbstractC4941l {
        public C4939j(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(C2579h.f11120i, viewGroup, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$k */
    /* loaded from: classes.dex */
    public static class C4940k extends AbstractC4941l {
        public C4940k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(C2579h.f11121j, viewGroup, false));
        }
    }

    /* renamed from: com.google.android.material.internal.f$l */
    /* loaded from: classes.dex */
    private static abstract class AbstractC4941l extends RecyclerView.AbstractC0675d0 {
        public AbstractC4941l(View view) {
            super(view);
        }
    }

    /* renamed from: L */
    private void m10296L() {
        int i = (this.f19052b.getChildCount() != 0 || !this.f19067q) ? 0 : this.f19069s;
        NavigationMenuView navigationMenuView = this.f19051a;
        navigationMenuView.setPadding(0, i, 0, navigationMenuView.getPaddingBottom());
    }

    /* renamed from: A */
    public void m10307A(int i) {
        this.f19055e = i;
    }

    /* renamed from: B */
    public void m10306B(Drawable drawable) {
        this.f19062l = drawable;
        mo10293c(false);
    }

    /* renamed from: C */
    public void m10305C(int i) {
        this.f19063m = i;
        mo10293c(false);
    }

    /* renamed from: D */
    public void m10304D(int i) {
        this.f19064n = i;
        mo10293c(false);
    }

    /* renamed from: E */
    public void m10303E(int i) {
        if (this.f19065o != i) {
            this.f19065o = i;
            this.f19066p = true;
            mo10293c(false);
        }
    }

    /* renamed from: F */
    public void m10302F(ColorStateList colorStateList) {
        this.f19061k = colorStateList;
        mo10293c(false);
    }

    /* renamed from: G */
    public void m10301G(int i) {
        this.f19068r = i;
        mo10293c(false);
    }

    /* renamed from: H */
    public void m10300H(int i) {
        this.f19058h = i;
        this.f19059i = true;
        mo10293c(false);
    }

    /* renamed from: I */
    public void m10299I(ColorStateList colorStateList) {
        this.f19060j = colorStateList;
        mo10293c(false);
    }

    /* renamed from: J */
    public void m10298J(int i) {
        this.f19071u = i;
        NavigationMenuView navigationMenuView = this.f19051a;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(i);
        }
    }

    /* renamed from: K */
    public void m10297K(boolean z) {
        C4932c c4932c = this.f19056f;
        if (c4932c != null) {
            c4932c.m10260k(z);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: b */
    public void mo10294b(C0126g c0126g, boolean z) {
        AbstractC0141m.AbstractC0142a abstractC0142a = this.f19053c;
        if (abstractC0142a != null) {
            abstractC0142a.mo26798b(c0126g, z);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: c */
    public void mo10293c(boolean z) {
        C4932c c4932c = this.f19056f;
        if (c4932c != null) {
            c4932c.m10259l();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: d */
    public int mo10292d() {
        return this.f19055e;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: e */
    public boolean mo10291e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: f */
    public boolean mo10290f(C0126g c0126g, C0130i c0130i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: g */
    public boolean mo10289g(C0126g c0126g, C0130i c0130i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: i */
    public void mo10288i(Context context, C0126g c0126g) {
        this.f19057g = LayoutInflater.from(context);
        this.f19054d = c0126g;
        this.f19070t = context.getResources().getDimensionPixelOffset(C2575d.f11017n);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: j */
    public void mo10287j(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f19051a.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                this.f19056f.m10262i(bundle2);
            }
            SparseArray sparseParcelableArray2 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray2 == null) {
                return;
            }
            this.f19052b.restoreHierarchyState(sparseParcelableArray2);
        }
    }

    /* renamed from: k */
    public void m10286k(View view) {
        this.f19052b.addView(view);
        NavigationMenuView navigationMenuView = this.f19051a;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: l */
    public boolean mo10285l(SubMenuC0150r subMenuC0150r) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: m */
    public Parcelable mo10284m() {
        Bundle bundle = new Bundle();
        if (this.f19051a != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f19051a.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        C4932c c4932c = this.f19056f;
        if (c4932c != null) {
            bundle.putBundle("android:menu:adapter", c4932c.m10269b());
        }
        if (this.f19052b != null) {
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            this.f19052b.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray2);
        }
        return bundle;
    }

    /* renamed from: n */
    public void m10283n(C1110e0 c1110e0) {
        int m22834h = c1110e0.m22834h();
        if (this.f19069s != m22834h) {
            this.f19069s = m22834h;
            m10296L();
        }
        NavigationMenuView navigationMenuView = this.f19051a;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, c1110e0.m22837e());
        C1158w.m22587h(this.f19052b, c1110e0);
    }

    /* renamed from: o */
    public C0130i m10282o() {
        return this.f19056f.m10268c();
    }

    /* renamed from: p */
    public int m10281p() {
        return this.f19052b.getChildCount();
    }

    /* renamed from: q */
    public Drawable m10280q() {
        return this.f19062l;
    }

    /* renamed from: r */
    public int m10279r() {
        return this.f19063m;
    }

    /* renamed from: s */
    public int m10278s() {
        return this.f19064n;
    }

    /* renamed from: t */
    public int m10277t() {
        return this.f19068r;
    }

    /* renamed from: u */
    public ColorStateList m10276u() {
        return this.f19060j;
    }

    /* renamed from: v */
    public ColorStateList m10275v() {
        return this.f19061k;
    }

    /* renamed from: w */
    public AbstractC0143n m10274w(ViewGroup viewGroup) {
        if (this.f19051a == null) {
            NavigationMenuView navigationMenuView = (NavigationMenuView) this.f19057g.inflate(C2579h.f11122k, viewGroup, false);
            this.f19051a = navigationMenuView;
            navigationMenuView.setAccessibilityDelegateCompat(new C4937h(this.f19051a));
            if (this.f19056f == null) {
                this.f19056f = new C4932c();
            }
            int i = this.f19071u;
            if (i != -1) {
                this.f19051a.setOverScrollMode(i);
            }
            this.f19052b = (LinearLayout) this.f19057g.inflate(C2579h.f11119h, (ViewGroup) this.f19051a, false);
            this.f19051a.setAdapter(this.f19056f);
        }
        return this.f19051a;
    }

    /* renamed from: x */
    public View m10273x(int i) {
        View inflate = this.f19057g.inflate(i, (ViewGroup) this.f19052b, false);
        m10286k(inflate);
        return inflate;
    }

    /* renamed from: y */
    public void m10272y(boolean z) {
        if (this.f19067q != z) {
            this.f19067q = z;
            m10296L();
        }
    }

    /* renamed from: z */
    public void m10271z(C0130i c0130i) {
        this.f19056f.m10261j(c0130i);
    }
}
