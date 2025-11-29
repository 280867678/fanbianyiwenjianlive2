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
import androidx.recyclerview.widget.C0769q;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import p006b.p028g.p038l.C1102e0;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.C1116c;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2555h;

/* renamed from: com.google.android.material.internal.f */
/* loaded from: classes.dex */
public class C4856f implements AbstractC0141m {

    /* renamed from: a */
    private NavigationMenuView f18878a;

    /* renamed from: b */
    LinearLayout f18879b;

    /* renamed from: c */
    private AbstractC0141m.AbstractC0142a f18880c;

    /* renamed from: d */
    C0126g f18881d;

    /* renamed from: e */
    private int f18882e;

    /* renamed from: f */
    C4859c f18883f;

    /* renamed from: g */
    LayoutInflater f18884g;

    /* renamed from: h */
    int f18885h;

    /* renamed from: i */
    boolean f18886i;

    /* renamed from: j */
    ColorStateList f18887j;

    /* renamed from: k */
    ColorStateList f18888k;

    /* renamed from: l */
    Drawable f18889l;

    /* renamed from: m */
    int f18890m;

    /* renamed from: n */
    int f18891n;

    /* renamed from: o */
    int f18892o;

    /* renamed from: p */
    boolean f18893p;

    /* renamed from: r */
    private int f18895r;

    /* renamed from: s */
    private int f18896s;

    /* renamed from: t */
    int f18897t;

    /* renamed from: q */
    boolean f18894q = true;

    /* renamed from: u */
    private int f18898u = -1;

    /* renamed from: v */
    final View.OnClickListener f18899v = new View$OnClickListenerC4857a();

    /* renamed from: com.google.android.material.internal.f$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC4857a implements View.OnClickListener {
        View$OnClickListenerC4857a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z = true;
            C4856f.this.m9387K(true);
            C0130i itemData = ((NavigationMenuItemView) view).getItemData();
            C4856f c4856f = C4856f.this;
            boolean m26184O = c4856f.f18881d.m26184O(itemData, c4856f, 0);
            if (itemData == null || !itemData.isCheckable() || !m26184O) {
                z = false;
            } else {
                C4856f.this.f18883f.m9351j(itemData);
            }
            C4856f.this.m9387K(false);
            if (z) {
                C4856f.this.mo9383c(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$b */
    /* loaded from: classes.dex */
    public static class C4858b extends AbstractC4868l {
        public C4858b(View view) {
            super(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$c */
    /* loaded from: classes.dex */
    public class C4859c extends RecyclerView.AbstractC0679h<AbstractC4868l> {

        /* renamed from: a */
        private final ArrayList<AbstractC4861e> f18901a = new ArrayList<>();

        /* renamed from: b */
        private C0130i f18902b;

        /* renamed from: c */
        private boolean f18903c;

        C4859c() {
            m9353h();
        }

        /* renamed from: a */
        private void m9360a(int i, int i2) {
            while (i < i2) {
                ((C4863g) this.f18901a.get(i)).f18908b = true;
                i++;
            }
        }

        /* renamed from: h */
        private void m9353h() {
            if (this.f18903c) {
                return;
            }
            this.f18903c = true;
            this.f18901a.clear();
            this.f18901a.add(new C4860d());
            int i = -1;
            int size = C4856f.this.f18881d.m26188G().size();
            boolean z = false;
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                C0130i c0130i = C4856f.this.f18881d.m26188G().get(i3);
                if (c0130i.isChecked()) {
                    m9351j(c0130i);
                }
                if (c0130i.isCheckable()) {
                    c0130i.m26123t(false);
                }
                if (c0130i.hasSubMenu()) {
                    SubMenu subMenu = c0130i.getSubMenu();
                    if (subMenu.hasVisibleItems()) {
                        if (i3 != 0) {
                            this.f18901a.add(new C4862f(C4856f.this.f18897t, 0));
                        }
                        this.f18901a.add(new C4863g(c0130i));
                        int size2 = this.f18901a.size();
                        int size3 = subMenu.size();
                        boolean z2 = false;
                        for (int i4 = 0; i4 < size3; i4++) {
                            C0130i c0130i2 = (C0130i) subMenu.getItem(i4);
                            if (c0130i2.isVisible()) {
                                if (!z2 && c0130i2.getIcon() != null) {
                                    z2 = true;
                                }
                                if (c0130i2.isCheckable()) {
                                    c0130i2.m26123t(false);
                                }
                                if (c0130i.isChecked()) {
                                    m9351j(c0130i);
                                }
                                this.f18901a.add(new C4863g(c0130i2));
                            }
                        }
                        if (z2) {
                            m9360a(size2, this.f18901a.size());
                        }
                    }
                } else {
                    int groupId = c0130i.getGroupId();
                    if (groupId != i) {
                        i2 = this.f18901a.size();
                        z = c0130i.getIcon() != null;
                        if (i3 != 0) {
                            i2++;
                            ArrayList<AbstractC4861e> arrayList = this.f18901a;
                            int i5 = C4856f.this.f18897t;
                            arrayList.add(new C4862f(i5, i5));
                        }
                    } else if (!z && c0130i.getIcon() != null) {
                        m9360a(i2, this.f18901a.size());
                        z = true;
                    }
                    C4863g c4863g = new C4863g(c0130i);
                    c4863g.f18908b = z;
                    this.f18901a.add(c4863g);
                    i = groupId;
                }
            }
            this.f18903c = false;
        }

        /* renamed from: b */
        public Bundle m9359b() {
            Bundle bundle = new Bundle();
            C0130i c0130i = this.f18902b;
            if (c0130i != null) {
                bundle.putInt("android:menu:checked", c0130i.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.f18901a.size();
            for (int i = 0; i < size; i++) {
                AbstractC4861e abstractC4861e = this.f18901a.get(i);
                if (abstractC4861e instanceof C4863g) {
                    C0130i m9346a = ((C4863g) abstractC4861e).m9346a();
                    View actionView = m9346a != null ? m9346a.getActionView() : null;
                    if (actionView != null) {
                        C4870h c4870h = new C4870h();
                        actionView.saveHierarchyState(c4870h);
                        sparseArray.put(m9346a.getItemId(), c4870h);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:action_views", sparseArray);
            return bundle;
        }

        /* renamed from: c */
        public C0130i m9358c() {
            return this.f18902b;
        }

        /* renamed from: d */
        int m9357d() {
            int i = C4856f.this.f18879b.getChildCount() == 0 ? 0 : 1;
            for (int i2 = 0; i2 < C4856f.this.f18883f.getItemCount(); i2++) {
                if (C4856f.this.f18883f.getItemViewType(i2) == 0) {
                    i++;
                }
            }
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: e */
        public void onBindViewHolder(AbstractC4868l abstractC4868l, int i) {
            int itemViewType = getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    ((TextView) abstractC4868l.itemView).setText(((C4863g) this.f18901a.get(i)).m9346a().getTitle());
                    return;
                } else if (itemViewType != 2) {
                    return;
                } else {
                    C4862f c4862f = (C4862f) this.f18901a.get(i);
                    abstractC4868l.itemView.setPadding(0, c4862f.m9347b(), 0, c4862f.m9348a());
                    return;
                }
            }
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) abstractC4868l.itemView;
            navigationMenuItemView.setIconTintList(C4856f.this.f18888k);
            C4856f c4856f = C4856f.this;
            if (c4856f.f18886i) {
                navigationMenuItemView.setTextAppearance(c4856f.f18885h);
            }
            ColorStateList colorStateList = C4856f.this.f18887j;
            if (colorStateList != null) {
                navigationMenuItemView.setTextColor(colorStateList);
            }
            Drawable drawable = C4856f.this.f18889l;
            C1150w.m21521r0(navigationMenuItemView, drawable != null ? drawable.getConstantState().newDrawable() : null);
            C4863g c4863g = (C4863g) this.f18901a.get(i);
            navigationMenuItemView.setNeedsEmptyIcon(c4863g.f18908b);
            navigationMenuItemView.setHorizontalPadding(C4856f.this.f18890m);
            navigationMenuItemView.setIconPadding(C4856f.this.f18891n);
            C4856f c4856f2 = C4856f.this;
            if (c4856f2.f18893p) {
                navigationMenuItemView.setIconSize(c4856f2.f18892o);
            }
            navigationMenuItemView.setMaxLines(C4856f.this.f18895r);
            navigationMenuItemView.mo9470e(c4863g.m9346a(), 0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: f */
        public AbstractC4868l mo26638onCreateViewHolder(ViewGroup viewGroup, int i) {
            if (i == 0) {
                C4856f c4856f = C4856f.this;
                return new C4865i(c4856f.f18884g, viewGroup, c4856f.f18899v);
            } else if (i == 1) {
                return new C4867k(C4856f.this.f18884g, viewGroup);
            } else {
                if (i == 2) {
                    return new C4866j(C4856f.this.f18884g, viewGroup);
                }
                if (i == 3) {
                    return new C4858b(C4856f.this.f18879b);
                }
                return null;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        /* renamed from: g */
        public void onViewRecycled(AbstractC4868l abstractC4868l) {
            if (abstractC4868l instanceof C4865i) {
                ((NavigationMenuItemView) abstractC4868l.itemView).m9473D();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public int getItemCount() {
            return this.f18901a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public long getItemId(int i) {
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
        public int getItemViewType(int i) {
            AbstractC4861e abstractC4861e = this.f18901a.get(i);
            if (abstractC4861e instanceof C4862f) {
                return 2;
            }
            if (abstractC4861e instanceof C4860d) {
                return 3;
            }
            if (!(abstractC4861e instanceof C4863g)) {
                throw new RuntimeException("Unknown item type.");
            }
            return ((C4863g) abstractC4861e).m9346a().hasSubMenu() ? 1 : 0;
        }

        /* renamed from: i */
        public void m9352i(Bundle bundle) {
            C0130i m9346a;
            View actionView;
            C4870h c4870h;
            C0130i m9346a2;
            int i = bundle.getInt("android:menu:checked", 0);
            if (i != 0) {
                this.f18903c = true;
                int size = this.f18901a.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    }
                    AbstractC4861e abstractC4861e = this.f18901a.get(i2);
                    if ((abstractC4861e instanceof C4863g) && (m9346a2 = ((C4863g) abstractC4861e).m9346a()) != null && m9346a2.getItemId() == i) {
                        m9351j(m9346a2);
                        break;
                    }
                    i2++;
                }
                this.f18903c = false;
                m9353h();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:action_views");
            if (sparseParcelableArray != null) {
                int size2 = this.f18901a.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    AbstractC4861e abstractC4861e2 = this.f18901a.get(i3);
                    if ((abstractC4861e2 instanceof C4863g) && (m9346a = ((C4863g) abstractC4861e2).m9346a()) != null && (actionView = m9346a.getActionView()) != null && (c4870h = (C4870h) sparseParcelableArray.get(m9346a.getItemId())) != null) {
                        actionView.restoreHierarchyState(c4870h);
                    }
                }
            }
        }

        /* renamed from: j */
        public void m9351j(C0130i c0130i) {
            if (this.f18902b == c0130i || !c0130i.isCheckable()) {
                return;
            }
            C0130i c0130i2 = this.f18902b;
            if (c0130i2 != null) {
                c0130i2.setChecked(false);
            }
            this.f18902b = c0130i;
            c0130i.setChecked(true);
        }

        /* renamed from: k */
        public void m9350k(boolean z) {
            this.f18903c = z;
        }

        /* renamed from: l */
        public void m9349l() {
            m9353h();
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$d */
    /* loaded from: classes.dex */
    public static class C4860d implements AbstractC4861e {
        C4860d() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$e */
    /* loaded from: classes.dex */
    public interface AbstractC4861e {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$f */
    /* loaded from: classes.dex */
    public static class C4862f implements AbstractC4861e {

        /* renamed from: a */
        private final int f18905a;

        /* renamed from: b */
        private final int f18906b;

        public C4862f(int i, int i2) {
            this.f18905a = i;
            this.f18906b = i2;
        }

        /* renamed from: a */
        public int m9348a() {
            return this.f18906b;
        }

        /* renamed from: b */
        public int m9347b() {
            return this.f18905a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$g */
    /* loaded from: classes.dex */
    public static class C4863g implements AbstractC4861e {

        /* renamed from: a */
        private final C0130i f18907a;

        /* renamed from: b */
        boolean f18908b;

        C4863g(C0130i c0130i) {
            this.f18907a = c0130i;
        }

        /* renamed from: a */
        public C0130i m9346a() {
            return this.f18907a;
        }
    }

    /* renamed from: com.google.android.material.internal.f$h */
    /* loaded from: classes.dex */
    private class C4864h extends C0769q {
        C4864h(RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // androidx.recyclerview.widget.C0769q, p006b.p028g.p038l.C1083a
        /* renamed from: g */
        public void mo8564g(View view, C1116c c1116c) {
            super.mo8564g(view, c1116c);
            c1116c.m21711e0(C1116c.C1118b.m21664a(C4856f.this.f18883f.m9357d(), 0, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$i */
    /* loaded from: classes.dex */
    public static class C4865i extends AbstractC4868l {
        public C4865i(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(C2555h.f11090g, viewGroup, false));
            this.itemView.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$j */
    /* loaded from: classes.dex */
    public static class C4866j extends AbstractC4868l {
        public C4866j(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(C2555h.f11092i, viewGroup, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.internal.f$k */
    /* loaded from: classes.dex */
    public static class C4867k extends AbstractC4868l {
        public C4867k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(C2555h.f11093j, viewGroup, false));
        }
    }

    /* renamed from: com.google.android.material.internal.f$l */
    /* loaded from: classes.dex */
    private static abstract class AbstractC4868l extends RecyclerView.AbstractC0675d0 {
        public AbstractC4868l(View view) {
            super(view);
        }
    }

    /* renamed from: L */
    private void m9386L() {
        int i = (this.f18879b.getChildCount() != 0 || !this.f18894q) ? 0 : this.f18896s;
        NavigationMenuView navigationMenuView = this.f18878a;
        navigationMenuView.setPadding(0, i, 0, navigationMenuView.getPaddingBottom());
    }

    /* renamed from: A */
    public void m9397A(int i) {
        this.f18882e = i;
    }

    /* renamed from: B */
    public void m9396B(Drawable drawable) {
        this.f18889l = drawable;
        mo9383c(false);
    }

    /* renamed from: C */
    public void m9395C(int i) {
        this.f18890m = i;
        mo9383c(false);
    }

    /* renamed from: D */
    public void m9394D(int i) {
        this.f18891n = i;
        mo9383c(false);
    }

    /* renamed from: E */
    public void m9393E(int i) {
        if (this.f18892o != i) {
            this.f18892o = i;
            this.f18893p = true;
            mo9383c(false);
        }
    }

    /* renamed from: F */
    public void m9392F(ColorStateList colorStateList) {
        this.f18888k = colorStateList;
        mo9383c(false);
    }

    /* renamed from: G */
    public void m9391G(int i) {
        this.f18895r = i;
        mo9383c(false);
    }

    /* renamed from: H */
    public void m9390H(int i) {
        this.f18885h = i;
        this.f18886i = true;
        mo9383c(false);
    }

    /* renamed from: I */
    public void m9389I(ColorStateList colorStateList) {
        this.f18887j = colorStateList;
        mo9383c(false);
    }

    /* renamed from: J */
    public void m9388J(int i) {
        this.f18898u = i;
        NavigationMenuView navigationMenuView = this.f18878a;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(i);
        }
    }

    /* renamed from: K */
    public void m9387K(boolean z) {
        C4859c c4859c = this.f18883f;
        if (c4859c != null) {
            c4859c.m9350k(z);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: b */
    public void mo9384b(C0126g c0126g, boolean z) {
        AbstractC0141m.AbstractC0142a abstractC0142a = this.f18880c;
        if (abstractC0142a != null) {
            abstractC0142a.mo25763b(c0126g, z);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: c */
    public void mo9383c(boolean z) {
        C4859c c4859c = this.f18883f;
        if (c4859c != null) {
            c4859c.m9349l();
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: d */
    public int mo9382d() {
        return this.f18882e;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: e */
    public boolean mo9381e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: f */
    public boolean mo9380f(C0126g c0126g, C0130i c0130i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: g */
    public boolean mo9379g(C0126g c0126g, C0130i c0130i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: i */
    public void mo9378i(Context context, C0126g c0126g) {
        this.f18884g = LayoutInflater.from(context);
        this.f18881d = c0126g;
        this.f18897t = context.getResources().getDimensionPixelOffset(C2551d.f10989n);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: j */
    public void mo9377j(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f18878a.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                this.f18883f.m9352i(bundle2);
            }
            SparseArray sparseParcelableArray2 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray2 == null) {
                return;
            }
            this.f18879b.restoreHierarchyState(sparseParcelableArray2);
        }
    }

    /* renamed from: k */
    public void m9376k(View view) {
        this.f18879b.addView(view);
        NavigationMenuView navigationMenuView = this.f18878a;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: l */
    public boolean mo9375l(SubMenuC0150r subMenuC0150r) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: m */
    public Parcelable mo9374m() {
        Bundle bundle = new Bundle();
        if (this.f18878a != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f18878a.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        C4859c c4859c = this.f18883f;
        if (c4859c != null) {
            bundle.putBundle("android:menu:adapter", c4859c.m9359b());
        }
        if (this.f18879b != null) {
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            this.f18879b.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray2);
        }
        return bundle;
    }

    /* renamed from: n */
    public void m9373n(C1102e0 c1102e0) {
        int m21789h = c1102e0.m21789h();
        if (this.f18896s != m21789h) {
            this.f18896s = m21789h;
            m9386L();
        }
        NavigationMenuView navigationMenuView = this.f18878a;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, c1102e0.m21792e());
        C1150w.m21542h(this.f18879b, c1102e0);
    }

    /* renamed from: o */
    public C0130i m9372o() {
        return this.f18883f.m9358c();
    }

    /* renamed from: p */
    public int m9371p() {
        return this.f18879b.getChildCount();
    }

    /* renamed from: q */
    public Drawable m9370q() {
        return this.f18889l;
    }

    /* renamed from: r */
    public int m9369r() {
        return this.f18890m;
    }

    /* renamed from: s */
    public int m9368s() {
        return this.f18891n;
    }

    /* renamed from: t */
    public int m9367t() {
        return this.f18895r;
    }

    /* renamed from: u */
    public ColorStateList m9366u() {
        return this.f18887j;
    }

    /* renamed from: v */
    public ColorStateList m9365v() {
        return this.f18888k;
    }

    /* renamed from: w */
    public AbstractC0143n m9364w(ViewGroup viewGroup) {
        if (this.f18878a == null) {
            NavigationMenuView navigationMenuView = (NavigationMenuView) this.f18884g.inflate(C2555h.f11094k, viewGroup, false);
            this.f18878a = navigationMenuView;
            navigationMenuView.setAccessibilityDelegateCompat(new C4864h(this.f18878a));
            if (this.f18883f == null) {
                this.f18883f = new C4859c();
            }
            int i = this.f18898u;
            if (i != -1) {
                this.f18878a.setOverScrollMode(i);
            }
            this.f18879b = (LinearLayout) this.f18884g.inflate(C2555h.f11091h, (ViewGroup) this.f18878a, false);
            this.f18878a.setAdapter(this.f18883f);
        }
        return this.f18878a;
    }

    /* renamed from: x */
    public View m9363x(int i) {
        View inflate = this.f18884g.inflate(i, (ViewGroup) this.f18879b, false);
        m9376k(inflate);
        return inflate;
    }

    /* renamed from: y */
    public void m9362y(boolean z) {
        if (this.f18894q != z) {
            this.f18894q = z;
            m9386L();
        }
    }

    /* renamed from: z */
    public void m9361z(C0130i c0130i) {
        this.f18883f.m9351j(c0130i);
    }
}
