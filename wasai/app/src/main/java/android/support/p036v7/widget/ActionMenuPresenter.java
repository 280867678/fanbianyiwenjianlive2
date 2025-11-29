package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.support.p025v4.graphics.drawable.DrawableCompat;
import android.support.p025v4.view.ActionProvider;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.view.ActionBarPolicy;
import android.support.p036v7.view.menu.ActionMenuItemView;
import android.support.p036v7.view.menu.BaseMenuPresenter;
import android.support.p036v7.view.menu.MenuBuilder;
import android.support.p036v7.view.menu.MenuItemImpl;
import android.support.p036v7.view.menu.MenuPopupHelper;
import android.support.p036v7.view.menu.MenuPresenter;
import android.support.p036v7.view.menu.MenuView;
import android.support.p036v7.view.menu.ShowableListMenu;
import android.support.p036v7.view.menu.SubMenuBuilder;
import android.support.p036v7.widget.ActionMenuView;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.v7.widget.c */
/* loaded from: classes.dex */
public class ActionMenuPresenter extends BaseMenuPresenter implements ActionProvider.AbstractC0483a {

    /* renamed from: A */
    private C0778b f4192A;

    /* renamed from: g */
    C0780d f4193g;

    /* renamed from: h */
    C0782e f4194h;

    /* renamed from: i */
    C0777a f4195i;

    /* renamed from: j */
    RunnableC0779c f4196j;

    /* renamed from: l */
    int f4198l;

    /* renamed from: m */
    private Drawable f4199m;

    /* renamed from: n */
    private boolean f4200n;

    /* renamed from: o */
    private boolean f4201o;

    /* renamed from: p */
    private boolean f4202p;

    /* renamed from: q */
    private int f4203q;

    /* renamed from: r */
    private int f4204r;

    /* renamed from: s */
    private int f4205s;

    /* renamed from: t */
    private boolean f4206t;

    /* renamed from: u */
    private boolean f4207u;

    /* renamed from: v */
    private boolean f4208v;

    /* renamed from: w */
    private boolean f4209w;

    /* renamed from: x */
    private int f4210x;

    /* renamed from: z */
    private View f4212z;

    /* renamed from: y */
    private final SparseBooleanArray f4211y = new SparseBooleanArray();

    /* renamed from: k */
    final C0783f f4197k = new C0783f();

    public ActionMenuPresenter(Context context) {
        super(context, C0512a.C0519g.abc_action_menu_layout, C0512a.C0519g.abc_action_menu_item_layout);
    }

    @Override // android.support.p036v7.view.menu.BaseMenuPresenter, android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo21888a(Context context, MenuBuilder hVar) {
        super.mo21888a(context, hVar);
        Resources resources = context.getResources();
        ActionBarPolicy a = ActionBarPolicy.m23111a(context);
        if (!this.f4202p) {
            this.f4201o = a.m23110b();
        }
        if (!this.f4208v) {
            this.f4203q = a.m23109c();
        }
        if (!this.f4206t) {
            this.f4205s = a.m23112a();
        }
        int i = this.f4203q;
        if (this.f4201o) {
            if (this.f4193g == null) {
                this.f4193g = new C0780d(this.f3162a);
                if (this.f4200n) {
                    this.f4193g.setImageDrawable(this.f4199m);
                    this.f4199m = null;
                    this.f4200n = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f4193g.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i -= this.f4193g.getMeasuredWidth();
        } else {
            this.f4193g = null;
        }
        this.f4204r = i;
        this.f4210x = (int) (resources.getDisplayMetrics().density * 56.0f);
        this.f4212z = null;
    }

    /* renamed from: a */
    public void m21887a(Configuration configuration) {
        if (!this.f4206t) {
            this.f4205s = ActionBarPolicy.m23111a(this.f3163b).m23112a();
        }
        if (this.f3164c != null) {
            this.f3164c.m22993b(true);
        }
    }

    /* renamed from: c */
    public void m21870c(boolean z) {
        this.f4201o = z;
        this.f4202p = true;
    }

    /* renamed from: d */
    public void m21867d(boolean z) {
        this.f4209w = z;
    }

    /* renamed from: a */
    public void m21886a(Drawable drawable) {
        C0780d dVar = this.f4193g;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
            return;
        }
        this.f4200n = true;
        this.f4199m = drawable;
    }

    /* renamed from: c */
    public Drawable m21872c() {
        C0780d dVar = this.f4193g;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f4200n) {
            return this.f4199m;
        }
        return null;
    }

    @Override // android.support.p036v7.view.menu.BaseMenuPresenter
    /* renamed from: a */
    public MenuView mo21878a(ViewGroup viewGroup) {
        MenuView pVar = this.f3167f;
        MenuView a = super.mo21878a(viewGroup);
        if (pVar != a) {
            ((ActionMenuView) a).setPresenter(this);
        }
        return a;
    }

    @Override // android.support.p036v7.view.menu.BaseMenuPresenter
    /* renamed from: a */
    public View mo21883a(MenuItemImpl jVar, View view, ViewGroup viewGroup) {
        View actionView = jVar.getActionView();
        if (actionView == null || jVar.m22940n()) {
            actionView = super.mo21883a(jVar, view, viewGroup);
        }
        actionView.setVisibility(jVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // android.support.p036v7.view.menu.BaseMenuPresenter
    /* renamed from: a */
    public void mo21884a(MenuItemImpl jVar, MenuView.AbstractC0615a aVar) {
        aVar.mo22907a(jVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f3167f);
        if (this.f4192A == null) {
            this.f4192A = new C0778b();
        }
        actionMenuItemView.setPopupCallback(this.f4192A);
    }

    @Override // android.support.p036v7.view.menu.BaseMenuPresenter
    /* renamed from: a */
    public boolean mo21889a(int i, MenuItemImpl jVar) {
        return jVar.m22944j();
    }

    @Override // android.support.p036v7.view.menu.BaseMenuPresenter, android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: b */
    public void mo21873b(boolean z) {
        super.mo21873b(z);
        ((View) this.f3167f).requestLayout();
        boolean z2 = false;
        if (this.f3164c != null) {
            ArrayList<MenuItemImpl> l = this.f3164c.m22978l();
            int size = l.size();
            for (int i = 0; i < size; i++) {
                ActionProvider a = l.get(i).mo22969a();
                if (a != null) {
                    a.m23756a(this);
                }
            }
        }
        ArrayList<MenuItemImpl> m = this.f3164c != null ? this.f3164c.m22977m() : null;
        if (this.f4201o && m != null) {
            int size2 = m.size();
            if (size2 == 1) {
                z2 = !m.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z2 = true;
            }
        }
        if (z2) {
            if (this.f4193g == null) {
                this.f4193g = new C0780d(this.f3162a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f4193g.getParent();
            if (viewGroup != this.f3167f) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f4193g);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f3167f;
                actionMenuView.addView(this.f4193g, actionMenuView.m22848c());
            }
        } else {
            C0780d dVar = this.f4193g;
            if (dVar != null && dVar.getParent() == this.f3167f) {
                ((ViewGroup) this.f3167f).removeView(this.f4193g);
            }
        }
        ((ActionMenuView) this.f3167f).setOverflowReserved(this.f4201o);
    }

    @Override // android.support.p036v7.view.menu.BaseMenuPresenter
    /* renamed from: a */
    public boolean mo21877a(ViewGroup viewGroup, int i) {
        if (viewGroup.getChildAt(i) == this.f4193g) {
            return false;
        }
        return super.mo21877a(viewGroup, i);
    }

    @Override // android.support.p036v7.view.menu.BaseMenuPresenter, android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo21882a(SubMenuBuilder uVar) {
        boolean z = false;
        if (!uVar.hasVisibleItems()) {
            return false;
        }
        SubMenuBuilder uVar2 = uVar;
        while (uVar2.m22885t() != this.f3164c) {
            uVar2 = (SubMenuBuilder) uVar2.m22885t();
        }
        View a = m21879a(uVar2.getItem());
        if (a == null) {
            return false;
        }
        this.f4198l = uVar.getItem().getItemId();
        int size = uVar.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            MenuItem item = uVar.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
            i++;
        }
        this.f4195i = new C0777a(this.f3163b, uVar, a);
        this.f4195i.m22914a(z);
        this.f4195i.m22921a();
        super.mo21882a(uVar);
        return true;
    }

    /* renamed from: a */
    private View m21879a(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f3167f;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof MenuView.AbstractC0615a) && ((MenuView.AbstractC0615a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: d */
    public boolean m21869d() {
        if (!this.f4201o || m21861h() || this.f3164c == null || this.f3167f == null || this.f4196j != null || this.f3164c.m22977m().isEmpty()) {
            return false;
        }
        this.f4196j = new RunnableC0779c(new C0782e(this.f3163b, this.f3164c, this.f4193g, true));
        ((View) this.f3167f).post(this.f4196j);
        super.mo21882a((SubMenuBuilder) null);
        return true;
    }

    /* renamed from: e */
    public boolean m21866e() {
        if (this.f4196j == null || this.f3167f == null) {
            C0782e eVar = this.f4194h;
            if (eVar == null) {
                return false;
            }
            eVar.m22911d();
            return true;
        }
        ((View) this.f3167f).removeCallbacks(this.f4196j);
        this.f4196j = null;
        return true;
    }

    /* renamed from: f */
    public boolean m21864f() {
        return m21866e() | m21862g();
    }

    /* renamed from: g */
    public boolean m21862g() {
        C0777a aVar = this.f4195i;
        if (aVar == null) {
            return false;
        }
        aVar.m22911d();
        return true;
    }

    /* renamed from: h */
    public boolean m21861h() {
        C0782e eVar = this.f4194h;
        return eVar != null && eVar.m22910f();
    }

    /* renamed from: i */
    public boolean m21860i() {
        return this.f4196j != null || m21861h();
    }

    @Override // android.support.p036v7.view.menu.BaseMenuPresenter, android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo21875b() {
        int i;
        ArrayList<MenuItemImpl> arrayList;
        int i2;
        int i3;
        boolean z;
        ActionMenuPresenter cVar = this;
        int i4 = 0;
        if (cVar.f3164c != null) {
            arrayList = cVar.f3164c.m22980j();
            i = arrayList.size();
        } else {
            arrayList = null;
            i = 0;
        }
        int i5 = cVar.f4205s;
        int i6 = cVar.f4204r;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) cVar.f3167f;
        int i7 = i5;
        boolean z2 = false;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < i; i10++) {
            MenuItemImpl jVar = arrayList.get(i10);
            if (jVar.m22942l()) {
                i8++;
            } else if (jVar.m22943k()) {
                i9++;
            } else {
                z2 = true;
            }
            if (cVar.f4209w && jVar.isActionViewExpanded()) {
                i7 = 0;
            }
        }
        if (cVar.f4201o && (z2 || i9 + i8 > i7)) {
            i7--;
        }
        int i11 = i7 - i8;
        SparseBooleanArray sparseBooleanArray = cVar.f4211y;
        sparseBooleanArray.clear();
        if (cVar.f4207u) {
            int i12 = cVar.f4210x;
            i2 = i6 / i12;
            i3 = i12 + ((i6 % i12) / i2);
        } else {
            i3 = 0;
            i2 = 0;
        }
        int i13 = i6;
        int i14 = 0;
        int i15 = 0;
        while (i14 < i) {
            MenuItemImpl jVar2 = arrayList.get(i14);
            if (jVar2.m22942l()) {
                View a = cVar.mo21883a(jVar2, cVar.f4212z, viewGroup);
                if (cVar.f4212z == null) {
                    cVar.f4212z = a;
                }
                if (cVar.f4207u) {
                    i2 -= ActionMenuView.m22851a(a, i3, i2, makeMeasureSpec, i4);
                } else {
                    a.measure(makeMeasureSpec, makeMeasureSpec);
                }
                i15 = a.getMeasuredWidth();
                i13 -= i15;
                if (i15 != 0) {
                    i15 = i15;
                }
                int groupId = jVar2.getGroupId();
                if (groupId != 0) {
                    z = true;
                    sparseBooleanArray.put(groupId, true);
                } else {
                    z = true;
                }
                jVar2.m22951d(z);
                i = i;
            } else if (jVar2.m22943k()) {
                int groupId2 = jVar2.getGroupId();
                boolean z3 = sparseBooleanArray.get(groupId2);
                boolean z4 = (i11 > 0 || z3) && i13 > 0 && (!cVar.f4207u || i2 > 0);
                if (z4) {
                    boolean z5 = z4;
                    View a2 = cVar.mo21883a(jVar2, cVar.f4212z, viewGroup);
                    i = i;
                    if (cVar.f4212z == null) {
                        cVar.f4212z = a2;
                    }
                    if (cVar.f4207u) {
                        int a3 = ActionMenuView.m22851a(a2, i3, i2, makeMeasureSpec, 0);
                        i2 -= a3;
                        if (a3 == 0) {
                            z5 = false;
                        }
                    } else {
                        a2.measure(makeMeasureSpec, makeMeasureSpec);
                    }
                    int measuredWidth = a2.getMeasuredWidth();
                    i13 -= measuredWidth;
                    if (i15 == 0) {
                        i15 = measuredWidth;
                    }
                    z4 = cVar.f4207u ? z5 & (i13 >= 0) : z5 & (i13 + i15 > 0);
                } else {
                    i = i;
                }
                if (z4 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z3) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i16 = 0; i16 < i14; i16++) {
                        MenuItemImpl jVar3 = arrayList.get(i16);
                        if (jVar3.getGroupId() == groupId2) {
                            if (jVar3.m22944j()) {
                                i11++;
                            }
                            jVar3.m22951d(false);
                        }
                    }
                }
                if (z4) {
                    i11--;
                }
                jVar2.m22951d(z4);
            } else {
                i = i;
                jVar2.m22951d(false);
            }
            i14++;
            cVar = this;
            i4 = 0;
        }
        return true;
    }

    @Override // android.support.p036v7.view.menu.BaseMenuPresenter, android.support.p036v7.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo21885a(MenuBuilder hVar, boolean z) {
        m21864f();
        super.mo21885a(hVar, z);
    }

    @Override // android.support.p025v4.view.ActionProvider.AbstractC0483a
    /* renamed from: a */
    public void mo21876a(boolean z) {
        if (z) {
            super.mo21882a((SubMenuBuilder) null);
        } else if (this.f3164c != null) {
            this.f3164c.m22998a(false);
        }
    }

    /* renamed from: a */
    public void m21881a(ActionMenuView actionMenuView) {
        this.f3167f = actionMenuView;
        actionMenuView.mo22855a(this.f3164c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ActionMenuPresenter.java */
    /* renamed from: android.support.v7.widget.c$d */
    /* loaded from: classes.dex */
    public class C0780d extends AppCompatImageView implements ActionMenuView.AbstractC0624a {

        /* renamed from: b */
        private final float[] f4218b = new float[2];

        @Override // android.support.p036v7.widget.ActionMenuView.AbstractC0624a
        /* renamed from: c */
        public boolean mo21858c() {
            return false;
        }

        @Override // android.support.p036v7.widget.ActionMenuView.AbstractC0624a
        /* renamed from: d */
        public boolean mo21857d() {
            return false;
        }

        public C0780d(Context context) {
            super(context, null, C0512a.C0513a.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            TooltipCompat.m21946a(this, getContentDescription());
            setOnTouchListener(new ForwardingListener(this) { // from class: android.support.v7.widget.c.d.1
                @Override // android.support.p036v7.widget.ForwardingListener
                /* renamed from: a */
                public ShowableListMenu mo21722a() {
                    if (ActionMenuPresenter.this.f4194h == null) {
                        return null;
                    }
                    return ActionMenuPresenter.this.f4194h.m22913b();
                }

                @Override // android.support.p036v7.widget.ForwardingListener
                /* renamed from: b */
                public boolean mo21721b() {
                    ActionMenuPresenter.this.m21869d();
                    return true;
                }

                @Override // android.support.p036v7.widget.ForwardingListener
                /* renamed from: c */
                public boolean mo21856c() {
                    if (ActionMenuPresenter.this.f4196j != null) {
                        return false;
                    }
                    ActionMenuPresenter.this.m21866e();
                    return true;
                }
            });
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.m21869d();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i, int i2, int i3, int i4) {
            boolean frame = super.setFrame(i, i2, i3, i4);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (!(drawable == null || background == null)) {
                int width = getWidth();
                int height = getHeight();
                int max = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                DrawableCompat.m24200a(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ActionMenuPresenter.java */
    /* renamed from: android.support.v7.widget.c$e */
    /* loaded from: classes.dex */
    public class C0782e extends MenuPopupHelper {
        public C0782e(Context context, MenuBuilder hVar, View view, boolean z) {
            super(context, hVar, view, z, C0512a.C0513a.actionOverflowMenuStyle);
            m22920a(8388613);
            m22917a(ActionMenuPresenter.this.f4197k);
        }

        @Override // android.support.p036v7.view.menu.MenuPopupHelper
        /* renamed from: e */
        protected void mo21855e() {
            if (ActionMenuPresenter.this.f3164c != null) {
                ActionMenuPresenter.this.f3164c.close();
            }
            ActionMenuPresenter.this.f4194h = null;
            super.mo21855e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ActionMenuPresenter.java */
    /* renamed from: android.support.v7.widget.c$a */
    /* loaded from: classes.dex */
    public class C0777a extends MenuPopupHelper {
        public C0777a(Context context, SubMenuBuilder uVar, View view) {
            super(context, uVar, view, false, C0512a.C0513a.actionOverflowMenuStyle);
            if (!((MenuItemImpl) uVar.getItem()).m22944j()) {
                m22916a(ActionMenuPresenter.this.f4193g == null ? (View) ActionMenuPresenter.this.f3167f : ActionMenuPresenter.this.f4193g);
            }
            m22917a(ActionMenuPresenter.this.f4197k);
        }

        @Override // android.support.p036v7.view.menu.MenuPopupHelper
        /* renamed from: e */
        protected void mo21855e() {
            ActionMenuPresenter cVar = ActionMenuPresenter.this;
            cVar.f4195i = null;
            cVar.f4198l = 0;
            super.mo21855e();
        }
    }

    /* compiled from: ActionMenuPresenter.java */
    /* renamed from: android.support.v7.widget.c$f */
    /* loaded from: classes.dex */
    private class C0783f implements MenuPresenter.AbstractC0614a {
        C0783f() {
        }

        @Override // android.support.p036v7.view.menu.MenuPresenter.AbstractC0614a
        /* renamed from: a */
        public boolean mo21854a(MenuBuilder hVar) {
            if (hVar == null) {
                return false;
            }
            ActionMenuPresenter.this.f4198l = ((SubMenuBuilder) hVar).getItem().getItemId();
            MenuPresenter.AbstractC0614a a = ActionMenuPresenter.this.m23043a();
            if (a != null) {
                return a.mo21854a(hVar);
            }
            return false;
        }

        @Override // android.support.p036v7.view.menu.MenuPresenter.AbstractC0614a
        /* renamed from: a */
        public void mo21853a(MenuBuilder hVar, boolean z) {
            if (hVar instanceof SubMenuBuilder) {
                hVar.mo22886q().m22998a(false);
            }
            MenuPresenter.AbstractC0614a a = ActionMenuPresenter.this.m23043a();
            if (a != null) {
                a.mo21853a(hVar, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ActionMenuPresenter.java */
    /* renamed from: android.support.v7.widget.c$c */
    /* loaded from: classes.dex */
    public class RunnableC0779c implements Runnable {

        /* renamed from: b */
        private C0782e f4216b;

        public RunnableC0779c(C0782e eVar) {
            this.f4216b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ActionMenuPresenter.this.f3164c != null) {
                ActionMenuPresenter.this.f3164c.m22983g();
            }
            View view = (View) ActionMenuPresenter.this.f3167f;
            if (!(view == null || view.getWindowToken() == null || !this.f4216b.m22912c())) {
                ActionMenuPresenter.this.f4194h = this.f4216b;
            }
            ActionMenuPresenter.this.f4196j = null;
        }
    }

    /* compiled from: ActionMenuPresenter.java */
    /* renamed from: android.support.v7.widget.c$b */
    /* loaded from: classes.dex */
    private class C0778b extends ActionMenuItemView.AbstractC0598b {
        C0778b() {
        }

        @Override // android.support.p036v7.view.menu.ActionMenuItemView.AbstractC0598b
        /* renamed from: a */
        public ShowableListMenu mo21859a() {
            if (ActionMenuPresenter.this.f4195i != null) {
                return ActionMenuPresenter.this.f4195i.m22913b();
            }
            return null;
        }
    }
}
