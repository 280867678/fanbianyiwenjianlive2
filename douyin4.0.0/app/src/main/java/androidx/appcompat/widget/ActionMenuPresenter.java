package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.C0060R;
import androidx.appcompat.view.ActionBarPolicy;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.BaseMenuPresenter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ActionProvider;
import androidx.core.view.GravityCompat;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ActionMenuPresenter extends BaseMenuPresenter implements ActionProvider.AbstractC0624a {

    /* renamed from: m */
    private static final String f959m = "ActionMenuPresenter";

    /* renamed from: A */
    private C0174b f960A;

    /* renamed from: g */
    C0176d f961g;

    /* renamed from: h */
    C0178e f962h;

    /* renamed from: i */
    C0173a f963i;

    /* renamed from: j */
    RunnableC0175c f964j;

    /* renamed from: l */
    int f966l;

    /* renamed from: n */
    private Drawable f967n;

    /* renamed from: o */
    private boolean f968o;

    /* renamed from: p */
    private boolean f969p;

    /* renamed from: q */
    private boolean f970q;

    /* renamed from: r */
    private int f971r;

    /* renamed from: s */
    private int f972s;

    /* renamed from: t */
    private int f973t;

    /* renamed from: u */
    private boolean f974u;

    /* renamed from: v */
    private boolean f975v;

    /* renamed from: w */
    private boolean f976w;

    /* renamed from: x */
    private boolean f977x;

    /* renamed from: y */
    private int f978y;

    /* renamed from: z */
    private final SparseBooleanArray f979z = new SparseBooleanArray();

    /* renamed from: k */
    final C0179f f965k = new C0179f();

    public ActionMenuPresenter(Context context) {
        super(context, C0060R.C0063layout.abc_action_menu_layout, C0060R.C0063layout.abc_action_menu_item_layout);
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17277a(@NonNull Context context, @Nullable MenuBuilder fVar) {
        super.mo17277a(context, fVar);
        Resources resources = context.getResources();
        ActionBarPolicy a = ActionBarPolicy.m43340a(context);
        if (!this.f970q) {
            this.f969p = a.m43339b();
        }
        if (!this.f976w) {
            this.f971r = a.m43338c();
        }
        if (!this.f974u) {
            this.f973t = a.m43341a();
        }
        int i = this.f971r;
        if (this.f969p) {
            if (this.f961g == null) {
                this.f961g = new C0176d(this.f736a);
                if (this.f968o) {
                    this.f961g.setImageDrawable(this.f967n);
                    this.f967n = null;
                    this.f968o = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f961g.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i -= this.f961g.getMeasuredWidth();
        } else {
            this.f961g = null;
        }
        this.f972s = i;
        this.f978y = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    /* renamed from: a */
    public void m43079a(Configuration configuration) {
        if (!this.f974u) {
            this.f973t = ActionBarPolicy.m43340a(this.f737b).m43341a();
        }
        if (this.f738c != null) {
            this.f738c.mo17232c(true);
        }
    }

    /* renamed from: a */
    public void m43080a(int i, boolean z) {
        this.f971r = i;
        this.f975v = z;
        this.f976w = true;
    }

    /* renamed from: b */
    public void m43069b(boolean z) {
        this.f969p = z;
        this.f970q = true;
    }

    /* renamed from: b */
    public void m43071b(int i) {
        this.f973t = i;
        this.f974u = true;
    }

    /* renamed from: c */
    public void m43067c(boolean z) {
        this.f977x = z;
    }

    /* renamed from: a */
    public void m43078a(Drawable drawable) {
        C0176d dVar = this.f961g;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
            return;
        }
        this.f968o = true;
        this.f967n = drawable;
    }

    /* renamed from: d */
    public Drawable m43066d() {
        C0176d dVar = this.f961g;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f968o) {
            return this.f967n;
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public MenuView mo17272a(ViewGroup viewGroup) {
        MenuView nVar = this.f741f;
        MenuView a = super.mo17272a(viewGroup);
        if (nVar != a) {
            ((ActionMenuView) a).setPresenter(this);
        }
        return a;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* renamed from: a */
    public View mo43075a(MenuItemImpl iVar, View view, ViewGroup viewGroup) {
        View actionView = iVar.getActionView();
        if (actionView == null || iVar.m43153p()) {
            actionView = super.mo43075a(iVar, view, viewGroup);
        }
        actionView.setVisibility(iVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* renamed from: a */
    public void mo43074a(MenuItemImpl iVar, MenuView.AbstractC0164a aVar) {
        aVar.mo17353a(iVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f741f);
        if (this.f960A == null) {
            this.f960A = new C0174b();
        }
        actionMenuItemView.setPopupCallback(this.f960A);
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* renamed from: a */
    public boolean mo43081a(int i, MenuItemImpl iVar) {
        return iVar.m43156m();
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17265a(boolean z) {
        super.mo17265a(z);
        ((View) this.f741f).requestLayout();
        boolean z2 = false;
        if (this.f738c != null) {
            ArrayList<MenuItemImpl> m = this.f738c.m43189m();
            int size = m.size();
            for (int i = 0; i < size; i++) {
                ActionProvider d = m.get(i).mo39568d();
                if (d != null) {
                    d.m38483a(this);
                }
            }
        }
        ArrayList<MenuItemImpl> n = this.f738c != null ? this.f738c.m43188n() : null;
        if (this.f969p && n != null) {
            int size2 = n.size();
            if (size2 == 1) {
                z2 = !n.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z2 = true;
            }
        }
        if (z2) {
            if (this.f961g == null) {
                this.f961g = new C0176d(this.f736a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f961g.getParent();
            if (viewGroup != this.f741f) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f961g);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f741f;
                actionMenuView.addView(this.f961g, actionMenuView.m43042c());
            }
        } else {
            C0176d dVar = this.f961g;
            if (dVar != null && dVar.getParent() == this.f741f) {
                ((ViewGroup) this.f741f).removeView(this.f961g);
            }
        }
        ((ActionMenuView) this.f741f).setOverflowReserved(this.f969p);
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* renamed from: a */
    public boolean mo43076a(ViewGroup viewGroup, int i) {
        if (viewGroup.getChildAt(i) == this.f961g) {
            return false;
        }
        return super.mo43076a(viewGroup, i);
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo17267a(SubMenuBuilder rVar) {
        boolean z = false;
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        SubMenuBuilder rVar2 = rVar;
        while (rVar2.m43109u() != this.f738c) {
            rVar2 = (SubMenuBuilder) rVar2.m43109u();
        }
        View a = m43077a(rVar2.getItem());
        if (a == null) {
            return false;
        }
        this.f966l = rVar.getItem().getItemId();
        int size = rVar.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            MenuItem item = rVar.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
            i++;
        }
        this.f963i = new C0173a(this.f737b, rVar, a);
        this.f963i.m43137a(z);
        this.f963i.m43134c();
        super.mo17267a(rVar);
        return true;
    }

    /* renamed from: a */
    private View m43077a(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f741f;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof MenuView.AbstractC0164a) && ((MenuView.AbstractC0164a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: e */
    public boolean m43064e() {
        if (!this.f969p || m43057j() || this.f738c == null || this.f741f == null || this.f964j != null || this.f738c.m43188n().isEmpty()) {
            return false;
        }
        this.f964j = new RunnableC0175c(new C0178e(this.f737b, this.f738c, this.f961g, true));
        ((View) this.f741f).post(this.f964j);
        return true;
    }

    /* renamed from: g */
    public boolean m43061g() {
        if (this.f964j == null || this.f741f == null) {
            C0178e eVar = this.f962h;
            if (eVar == null) {
                return false;
            }
            eVar.mo43144a();
            return true;
        }
        ((View) this.f741f).removeCallbacks(this.f964j);
        this.f964j = null;
        return true;
    }

    /* renamed from: h */
    public boolean m43059h() {
        return m43061g() | m43058i();
    }

    /* renamed from: i */
    public boolean m43058i() {
        C0173a aVar = this.f963i;
        if (aVar == null) {
            return false;
        }
        aVar.mo43144a();
        return true;
    }

    /* renamed from: j */
    public boolean m43057j() {
        C0178e eVar = this.f962h;
        return eVar != null && eVar.m43131g();
    }

    /* renamed from: k */
    public boolean m43056k() {
        return this.f964j != null || m43057j();
    }

    /* renamed from: l */
    public boolean m43055l() {
        return this.f969p;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo17264b() {
        int i;
        ArrayList<MenuItemImpl> arrayList;
        int i2;
        int i3;
        boolean z;
        ActionMenuPresenter actionMenuPresenter = this;
        View view = null;
        int i4 = 0;
        if (actionMenuPresenter.f738c != null) {
            arrayList = actionMenuPresenter.f738c.m43191k();
            i = arrayList.size();
        } else {
            arrayList = null;
            i = 0;
        }
        int i5 = actionMenuPresenter.f973t;
        int i6 = actionMenuPresenter.f972s;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.f741f;
        int i7 = i5;
        boolean z2 = false;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < i; i10++) {
            MenuItemImpl iVar = arrayList.get(i10);
            if (iVar.mo39571b()) {
                i8++;
            } else if (iVar.m43155n()) {
                i9++;
            } else {
                z2 = true;
            }
            if (actionMenuPresenter.f977x && iVar.isActionViewExpanded()) {
                i7 = 0;
            }
        }
        if (actionMenuPresenter.f969p && (z2 || i9 + i8 > i7)) {
            i7--;
        }
        int i11 = i7 - i8;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.f979z;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.f975v) {
            int i12 = actionMenuPresenter.f978y;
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
            MenuItemImpl iVar2 = arrayList.get(i14);
            if (iVar2.mo39571b()) {
                View a = actionMenuPresenter.mo43075a(iVar2, view, viewGroup);
                if (actionMenuPresenter.f975v) {
                    i2 -= ActionMenuView.m43047a(a, i3, i2, makeMeasureSpec, i4);
                } else {
                    a.measure(makeMeasureSpec, makeMeasureSpec);
                }
                i15 = a.getMeasuredWidth();
                i13 -= i15;
                if (i15 != 0) {
                    i15 = i15;
                }
                int groupId = iVar2.getGroupId();
                if (groupId != 0) {
                    z = true;
                    sparseBooleanArray.put(groupId, true);
                } else {
                    z = true;
                }
                iVar2.m43166d(z);
                i = i;
            } else if (iVar2.m43155n()) {
                int groupId2 = iVar2.getGroupId();
                boolean z3 = sparseBooleanArray.get(groupId2);
                boolean z4 = (i11 > 0 || z3) && i13 > 0 && (!actionMenuPresenter.f975v || i2 > 0);
                if (z4) {
                    boolean z5 = z4;
                    i = i;
                    View a2 = actionMenuPresenter.mo43075a(iVar2, null, viewGroup);
                    if (actionMenuPresenter.f975v) {
                        int a3 = ActionMenuView.m43047a(a2, i3, i2, makeMeasureSpec, 0);
                        i2 -= a3;
                        z5 = a3 == 0 ? false : z5;
                    } else {
                        a2.measure(makeMeasureSpec, makeMeasureSpec);
                    }
                    int measuredWidth = a2.getMeasuredWidth();
                    i13 -= measuredWidth;
                    if (i15 == 0) {
                        i15 = measuredWidth;
                    }
                    z4 = actionMenuPresenter.f975v ? z5 & (i13 >= 0) : z5 & (i13 + i15 > 0);
                } else {
                    i = i;
                }
                if (z4 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z3) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i16 = 0; i16 < i14; i16++) {
                        MenuItemImpl iVar3 = arrayList.get(i16);
                        if (iVar3.getGroupId() == groupId2) {
                            if (iVar3.m43156m()) {
                                i11++;
                            }
                            iVar3.m43166d(false);
                        }
                    }
                }
                if (z4) {
                    i11--;
                }
                iVar2.m43166d(z4);
            } else {
                i = i;
                iVar2.m43166d(false);
            }
            i14++;
            actionMenuPresenter = this;
            view = null;
            i4 = 0;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17270a(MenuBuilder fVar, boolean z) {
        m43059h();
        super.mo17270a(fVar, z);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: f */
    public Parcelable mo17252f() {
        SavedState savedState = new SavedState();
        savedState.f980a = this.f966l;
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo17274a(Parcelable parcelable) {
        MenuItem findItem;
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            if (savedState.f980a > 0 && (findItem = this.f738c.findItem(savedState.f980a)) != null) {
                mo17267a((SubMenuBuilder) findItem.getSubMenu());
            }
        }
    }

    @Override // androidx.core.view.ActionProvider.AbstractC0624a
    /* renamed from: d */
    public void mo38471d(boolean z) {
        if (z) {
            super.mo17267a((SubMenuBuilder) null);
        } else if (this.f738c != null) {
            this.f738c.m43211b(false);
        }
    }

    /* renamed from: a */
    public void m43072a(ActionMenuView actionMenuView) {
        this.f741f = actionMenuView;
        actionMenuView.mo17346a(this.f738c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"BanParcelableUsage"})
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.appcompat.widget.ActionMenuPresenter.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        public int f980a;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f980a = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f980a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$d */
    /* loaded from: classes.dex */
    public class C0176d extends AppCompatImageView implements ActionMenuView.AbstractC0180a {
        @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0180a
        /* renamed from: d */
        public boolean mo43034d() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0180a
        /* renamed from: e */
        public boolean mo43033e() {
            return false;
        }

        public C0176d(Context context) {
            super(context, null, C0060R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            TooltipCompat.m42678a(this, getContentDescription());
            setOnTouchListener(new ForwardingListener(this) { // from class: androidx.appcompat.widget.ActionMenuPresenter.d.1
                @Override // androidx.appcompat.widget.ForwardingListener
                /* renamed from: a */
                public ShowableListMenu mo42393a() {
                    if (ActionMenuPresenter.this.f962h == null) {
                        return null;
                    }
                    return ActionMenuPresenter.this.f962h.m43133d();
                }

                @Override // androidx.appcompat.widget.ForwardingListener
                /* renamed from: b */
                public boolean mo42392b() {
                    ActionMenuPresenter.this.m43064e();
                    return true;
                }

                @Override // androidx.appcompat.widget.ForwardingListener
                /* renamed from: c */
                public boolean mo42391c() {
                    if (ActionMenuPresenter.this.f964j != null) {
                        return false;
                    }
                    ActionMenuPresenter.this.m43061g();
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
            ActionMenuPresenter.this.m43064e();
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
                DrawableCompat.m39488a(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$e */
    /* loaded from: classes.dex */
    public class C0178e extends MenuPopupHelper {
        public C0178e(Context context, MenuBuilder fVar, View view, boolean z) {
            super(context, fVar, view, z, C0060R.attr.actionOverflowMenuStyle);
            m43143a(GravityCompat.f5498c);
            mo43138a(ActionMenuPresenter.this.f965k);
        }

        @Override // androidx.appcompat.view.menu.MenuPopupHelper
        /* renamed from: f */
        protected void mo43051f() {
            if (ActionMenuPresenter.this.f738c != null) {
                ActionMenuPresenter.this.f738c.close();
            }
            ActionMenuPresenter.this.f962h = null;
            super.mo43051f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$a */
    /* loaded from: classes.dex */
    public class C0173a extends MenuPopupHelper {
        public C0173a(Context context, SubMenuBuilder rVar, View view) {
            super(context, rVar, view, false, C0060R.attr.actionOverflowMenuStyle);
            if (!((MenuItemImpl) rVar.getItem()).m43156m()) {
                m43140a(ActionMenuPresenter.this.f961g == null ? (View) ActionMenuPresenter.this.f741f : ActionMenuPresenter.this.f961g);
            }
            mo43138a(ActionMenuPresenter.this.f965k);
        }

        @Override // androidx.appcompat.view.menu.MenuPopupHelper
        /* renamed from: f */
        protected void mo43051f() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.f963i = null;
            actionMenuPresenter.f966l = 0;
            super.mo43051f();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$f */
    /* loaded from: classes.dex */
    private class C0179f implements MenuPresenter.AbstractC0163a {
        C0179f() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0163a
        /* renamed from: a */
        public boolean mo43032a(@NonNull MenuBuilder fVar) {
            if (fVar == ActionMenuPresenter.this.f738c) {
                return false;
            }
            ActionMenuPresenter.this.f966l = ((SubMenuBuilder) fVar).getItem().getItemId();
            MenuPresenter.AbstractC0163a a = ActionMenuPresenter.this.m43257a();
            if (a != null) {
                return a.mo43032a(fVar);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0163a
        /* renamed from: a */
        public void mo43031a(@NonNull MenuBuilder fVar, boolean z) {
            if (fVar instanceof SubMenuBuilder) {
                fVar.mo43110r().m43211b(false);
            }
            MenuPresenter.AbstractC0163a a = ActionMenuPresenter.this.m43257a();
            if (a != null) {
                a.mo43031a(fVar, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$c */
    /* loaded from: classes.dex */
    public class RunnableC0175c implements Runnable {

        /* renamed from: b */
        private C0178e f984b;

        public RunnableC0175c(C0178e eVar) {
            this.f984b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ActionMenuPresenter.this.f738c != null) {
                ActionMenuPresenter.this.f738c.m43194h();
            }
            View view = (View) ActionMenuPresenter.this.f741f;
            if (!(view == null || view.getWindowToken() == null || !this.f984b.m43132e())) {
                ActionMenuPresenter.this.f962h = this.f984b;
            }
            ActionMenuPresenter.this.f964j = null;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$b */
    /* loaded from: classes.dex */
    private class C0174b extends ActionMenuItemView.AbstractC0147b {
        C0174b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.AbstractC0147b
        /* renamed from: a */
        public ShowableListMenu mo43052a() {
            if (ActionMenuPresenter.this.f963i != null) {
                return ActionMenuPresenter.this.f963i.m43133d();
            }
            return null;
        }
    }
}
