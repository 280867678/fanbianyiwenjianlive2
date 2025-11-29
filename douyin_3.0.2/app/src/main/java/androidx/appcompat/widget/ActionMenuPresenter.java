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
public class ActionMenuPresenter extends BaseMenuPresenter implements ActionProvider.AbstractC0491a {

    /* renamed from: m */
    private static final String f963m = "ActionMenuPresenter";

    /* renamed from: A */
    private C0170b f964A;

    /* renamed from: g */
    C0172d f965g;

    /* renamed from: h */
    C0174e f966h;

    /* renamed from: i */
    C0169a f967i;

    /* renamed from: j */
    RunnableC0171c f968j;

    /* renamed from: l */
    int f970l;

    /* renamed from: n */
    private Drawable f971n;

    /* renamed from: o */
    private boolean f972o;

    /* renamed from: p */
    private boolean f973p;

    /* renamed from: q */
    private boolean f974q;

    /* renamed from: r */
    private int f975r;

    /* renamed from: s */
    private int f976s;

    /* renamed from: t */
    private int f977t;

    /* renamed from: u */
    private boolean f978u;

    /* renamed from: v */
    private boolean f979v;

    /* renamed from: w */
    private boolean f980w;

    /* renamed from: x */
    private boolean f981x;

    /* renamed from: y */
    private int f982y;

    /* renamed from: z */
    private final SparseBooleanArray f983z = new SparseBooleanArray();

    /* renamed from: k */
    final C0175f f969k = new C0175f();

    public ActionMenuPresenter(Context context) {
        super(context, C0060R.C0063layout.abc_action_menu_layout, C0060R.C0063layout.abc_action_menu_item_layout);
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14692a(@NonNull Context context, @Nullable MenuBuilder fVar) {
        super.mo14692a(context, fVar);
        Resources resources = context.getResources();
        ActionBarPolicy a = ActionBarPolicy.m38416a(context);
        if (!this.f974q) {
            this.f973p = a.m38415b();
        }
        if (!this.f980w) {
            this.f975r = a.m38414c();
        }
        if (!this.f978u) {
            this.f977t = a.m38417a();
        }
        int i = this.f975r;
        if (this.f973p) {
            if (this.f965g == null) {
                this.f965g = new C0172d(this.f742a);
                if (this.f972o) {
                    this.f965g.setImageDrawable(this.f971n);
                    this.f971n = null;
                    this.f972o = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f965g.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i -= this.f965g.getMeasuredWidth();
        } else {
            this.f965g = null;
        }
        this.f976s = i;
        this.f982y = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    /* renamed from: a */
    public void m38155a(Configuration configuration) {
        if (!this.f978u) {
            this.f977t = ActionBarPolicy.m38416a(this.f743b).m38417a();
        }
        if (this.f744c != null) {
            this.f744c.mo14647c(true);
        }
    }

    /* renamed from: a */
    public void m38156a(int i, boolean z) {
        this.f975r = i;
        this.f979v = z;
        this.f980w = true;
    }

    /* renamed from: b */
    public void m38145b(boolean z) {
        this.f973p = z;
        this.f974q = true;
    }

    /* renamed from: b */
    public void m38147b(int i) {
        this.f977t = i;
        this.f978u = true;
    }

    /* renamed from: c */
    public void m38143c(boolean z) {
        this.f981x = z;
    }

    /* renamed from: a */
    public void m38154a(Drawable drawable) {
        C0172d dVar = this.f965g;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
            return;
        }
        this.f972o = true;
        this.f971n = drawable;
    }

    /* renamed from: d */
    public Drawable m38142d() {
        C0172d dVar = this.f965g;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f972o) {
            return this.f971n;
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public MenuView mo14687a(ViewGroup viewGroup) {
        MenuView nVar = this.f747f;
        MenuView a = super.mo14687a(viewGroup);
        if (nVar != a) {
            ((ActionMenuView) a).setPresenter(this);
        }
        return a;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* renamed from: a */
    public View mo38151a(MenuItemImpl iVar, View view, ViewGroup viewGroup) {
        View actionView = iVar.getActionView();
        if (actionView == null || iVar.m38229p()) {
            actionView = super.mo38151a(iVar, view, viewGroup);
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
    public void mo38150a(MenuItemImpl iVar, MenuView.AbstractC0160a aVar) {
        aVar.mo14768a(iVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f747f);
        if (this.f964A == null) {
            this.f964A = new C0170b();
        }
        actionMenuItemView.setPopupCallback(this.f964A);
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* renamed from: a */
    public boolean mo38157a(int i, MenuItemImpl iVar) {
        return iVar.m38232m();
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14680a(boolean z) {
        super.mo14680a(z);
        ((View) this.f747f).requestLayout();
        boolean z2 = false;
        if (this.f744c != null) {
            ArrayList<MenuItemImpl> m = this.f744c.m38265m();
            int size = m.size();
            for (int i = 0; i < size; i++) {
                ActionProvider d = m.get(i).mo35778d();
                if (d != null) {
                    d.m34766a(this);
                }
            }
        }
        ArrayList<MenuItemImpl> n = this.f744c != null ? this.f744c.m38264n() : null;
        if (this.f973p && n != null) {
            int size2 = n.size();
            if (size2 == 1) {
                z2 = !n.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z2 = true;
            }
        }
        if (z2) {
            if (this.f965g == null) {
                this.f965g = new C0172d(this.f742a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f965g.getParent();
            if (viewGroup != this.f747f) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f965g);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f747f;
                actionMenuView.addView(this.f965g, actionMenuView.m38119c());
            }
        } else {
            C0172d dVar = this.f965g;
            if (dVar != null && dVar.getParent() == this.f747f) {
                ((ViewGroup) this.f747f).removeView(this.f965g);
            }
        }
        ((ActionMenuView) this.f747f).setOverflowReserved(this.f973p);
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* renamed from: a */
    public boolean mo38152a(ViewGroup viewGroup, int i) {
        if (viewGroup.getChildAt(i) == this.f965g) {
            return false;
        }
        return super.mo38152a(viewGroup, i);
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo14682a(SubMenuBuilder rVar) {
        boolean z = false;
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        SubMenuBuilder rVar2 = rVar;
        while (rVar2.m38185u() != this.f744c) {
            rVar2 = (SubMenuBuilder) rVar2.m38185u();
        }
        View a = m38153a(rVar2.getItem());
        if (a == null) {
            return false;
        }
        this.f970l = rVar.getItem().getItemId();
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
        this.f967i = new C0169a(this.f743b, rVar, a);
        this.f967i.m38213a(z);
        this.f967i.m38210c();
        super.mo14682a(rVar);
        return true;
    }

    /* renamed from: a */
    private View m38153a(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f747f;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof MenuView.AbstractC0160a) && ((MenuView.AbstractC0160a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: e */
    public boolean m38140e() {
        if (!this.f973p || m38134j() || this.f744c == null || this.f747f == null || this.f968j != null || this.f744c.m38264n().isEmpty()) {
            return false;
        }
        this.f968j = new RunnableC0171c(new C0174e(this.f743b, this.f744c, this.f965g, true));
        ((View) this.f747f).post(this.f968j);
        super.mo14682a((SubMenuBuilder) null);
        return true;
    }

    /* renamed from: g */
    public boolean m38137g() {
        if (this.f968j == null || this.f747f == null) {
            C0174e eVar = this.f966h;
            if (eVar == null) {
                return false;
            }
            eVar.mo38220a();
            return true;
        }
        ((View) this.f747f).removeCallbacks(this.f968j);
        this.f968j = null;
        return true;
    }

    /* renamed from: h */
    public boolean m38136h() {
        return m38137g() | m38135i();
    }

    /* renamed from: i */
    public boolean m38135i() {
        C0169a aVar = this.f967i;
        if (aVar == null) {
            return false;
        }
        aVar.mo38220a();
        return true;
    }

    /* renamed from: j */
    public boolean m38134j() {
        C0174e eVar = this.f966h;
        return eVar != null && eVar.m38207g();
    }

    /* renamed from: k */
    public boolean m38133k() {
        return this.f968j != null || m38134j();
    }

    /* renamed from: l */
    public boolean m38132l() {
        return this.f973p;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo14679b() {
        int i;
        ArrayList<MenuItemImpl> arrayList;
        int i2;
        int i3;
        boolean z;
        ActionMenuPresenter actionMenuPresenter = this;
        View view = null;
        int i4 = 0;
        if (actionMenuPresenter.f744c != null) {
            arrayList = actionMenuPresenter.f744c.m38267k();
            i = arrayList.size();
        } else {
            arrayList = null;
            i = 0;
        }
        int i5 = actionMenuPresenter.f977t;
        int i6 = actionMenuPresenter.f976s;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.f747f;
        int i7 = i5;
        boolean z2 = false;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < i; i10++) {
            MenuItemImpl iVar = arrayList.get(i10);
            if (iVar.mo35781b()) {
                i8++;
            } else if (iVar.m38231n()) {
                i9++;
            } else {
                z2 = true;
            }
            if (actionMenuPresenter.f981x && iVar.isActionViewExpanded()) {
                i7 = 0;
            }
        }
        if (actionMenuPresenter.f973p && (z2 || i9 + i8 > i7)) {
            i7--;
        }
        int i11 = i7 - i8;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.f983z;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.f979v) {
            int i12 = actionMenuPresenter.f982y;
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
            if (iVar2.mo35781b()) {
                View a = actionMenuPresenter.mo38151a(iVar2, view, viewGroup);
                if (actionMenuPresenter.f979v) {
                    i2 -= ActionMenuView.m38124a(a, i3, i2, makeMeasureSpec, i4);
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
                iVar2.m38242d(z);
                i = i;
            } else if (iVar2.m38231n()) {
                int groupId2 = iVar2.getGroupId();
                boolean z3 = sparseBooleanArray.get(groupId2);
                boolean z4 = (i11 > 0 || z3) && i13 > 0 && (!actionMenuPresenter.f979v || i2 > 0);
                if (z4) {
                    boolean z5 = z4;
                    i = i;
                    View a2 = actionMenuPresenter.mo38151a(iVar2, null, viewGroup);
                    if (actionMenuPresenter.f979v) {
                        int a3 = ActionMenuView.m38124a(a2, i3, i2, makeMeasureSpec, 0);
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
                    z4 = actionMenuPresenter.f979v ? z5 & (i13 >= 0) : z5 & (i13 + i15 > 0);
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
                            if (iVar3.m38232m()) {
                                i11++;
                            }
                            iVar3.m38242d(false);
                        }
                    }
                }
                if (z4) {
                    i11--;
                }
                iVar2.m38242d(z4);
            } else {
                i = i;
                iVar2.m38242d(false);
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
    public void mo14685a(MenuBuilder fVar, boolean z) {
        m38136h();
        super.mo14685a(fVar, z);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: f */
    public Parcelable mo14667f() {
        SavedState savedState = new SavedState();
        savedState.f984a = this.f970l;
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo14689a(Parcelable parcelable) {
        MenuItem findItem;
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            if (savedState.f984a > 0 && (findItem = this.f744c.findItem(savedState.f984a)) != null) {
                mo14682a((SubMenuBuilder) findItem.getSubMenu());
            }
        }
    }

    @Override // androidx.core.view.ActionProvider.AbstractC0491a
    /* renamed from: d */
    public void mo34754d(boolean z) {
        if (z) {
            super.mo14682a((SubMenuBuilder) null);
        } else if (this.f744c != null) {
            this.f744c.m38287b(false);
        }
    }

    /* renamed from: a */
    public void m38148a(ActionMenuView actionMenuView) {
        this.f747f = actionMenuView;
        actionMenuView.mo14761a(this.f744c);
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
        public int f984a;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f984a = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f984a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$d */
    /* loaded from: classes.dex */
    public class C0172d extends AppCompatImageView implements ActionMenuView.AbstractC0176a {

        /* renamed from: b */
        private final float[] f990b = new float[2];

        @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0176a
        /* renamed from: d */
        public boolean mo38111d() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0176a
        /* renamed from: e */
        public boolean mo38110e() {
            return false;
        }

        public C0172d(Context context) {
            super(context, null, C0060R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            TooltipCompat.m37758a(this, getContentDescription());
            setOnTouchListener(new ForwardingListener(this) { // from class: androidx.appcompat.widget.ActionMenuPresenter.d.1
                @Override // androidx.appcompat.widget.ForwardingListener
                /* renamed from: a */
                public ShowableListMenu mo37473a() {
                    if (ActionMenuPresenter.this.f966h == null) {
                        return null;
                    }
                    return ActionMenuPresenter.this.f966h.m38209d();
                }

                @Override // androidx.appcompat.widget.ForwardingListener
                /* renamed from: b */
                public boolean mo37472b() {
                    ActionMenuPresenter.this.m38140e();
                    return true;
                }

                @Override // androidx.appcompat.widget.ForwardingListener
                /* renamed from: c */
                public boolean mo37471c() {
                    if (ActionMenuPresenter.this.f968j != null) {
                        return false;
                    }
                    ActionMenuPresenter.this.m38137g();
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
            ActionMenuPresenter.this.m38140e();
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
                DrawableCompat.m35689a(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$e */
    /* loaded from: classes.dex */
    public class C0174e extends MenuPopupHelper {
        public C0174e(Context context, MenuBuilder fVar, View view, boolean z) {
            super(context, fVar, view, z, C0060R.attr.actionOverflowMenuStyle);
            m38219a(GravityCompat.f4070c);
            mo38214a(ActionMenuPresenter.this.f969k);
        }

        @Override // androidx.appcompat.view.menu.MenuPopupHelper
        /* renamed from: f */
        protected void mo38128f() {
            if (ActionMenuPresenter.this.f744c != null) {
                ActionMenuPresenter.this.f744c.close();
            }
            ActionMenuPresenter.this.f966h = null;
            super.mo38128f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$a */
    /* loaded from: classes.dex */
    public class C0169a extends MenuPopupHelper {
        public C0169a(Context context, SubMenuBuilder rVar, View view) {
            super(context, rVar, view, false, C0060R.attr.actionOverflowMenuStyle);
            if (!((MenuItemImpl) rVar.getItem()).m38232m()) {
                m38216a(ActionMenuPresenter.this.f965g == null ? (View) ActionMenuPresenter.this.f747f : ActionMenuPresenter.this.f965g);
            }
            mo38214a(ActionMenuPresenter.this.f969k);
        }

        @Override // androidx.appcompat.view.menu.MenuPopupHelper
        /* renamed from: f */
        protected void mo38128f() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.f967i = null;
            actionMenuPresenter.f970l = 0;
            super.mo38128f();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$f */
    /* loaded from: classes.dex */
    private class C0175f implements MenuPresenter.AbstractC0159a {
        C0175f() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0159a
        /* renamed from: a */
        public boolean mo38109a(MenuBuilder fVar) {
            if (fVar == null) {
                return false;
            }
            ActionMenuPresenter.this.f970l = ((SubMenuBuilder) fVar).getItem().getItemId();
            MenuPresenter.AbstractC0159a a = ActionMenuPresenter.this.m38333a();
            if (a != null) {
                return a.mo38109a(fVar);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.AbstractC0159a
        /* renamed from: a */
        public void mo38108a(MenuBuilder fVar, boolean z) {
            if (fVar instanceof SubMenuBuilder) {
                fVar.mo38186r().m38287b(false);
            }
            MenuPresenter.AbstractC0159a a = ActionMenuPresenter.this.m38333a();
            if (a != null) {
                a.mo38108a(fVar, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$c */
    /* loaded from: classes.dex */
    public class RunnableC0171c implements Runnable {

        /* renamed from: b */
        private C0174e f988b;

        public RunnableC0171c(C0174e eVar) {
            this.f988b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ActionMenuPresenter.this.f744c != null) {
                ActionMenuPresenter.this.f744c.m38270h();
            }
            View view = (View) ActionMenuPresenter.this.f747f;
            if (!(view == null || view.getWindowToken() == null || !this.f988b.m38208e())) {
                ActionMenuPresenter.this.f966h = this.f988b;
            }
            ActionMenuPresenter.this.f968j = null;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$b */
    /* loaded from: classes.dex */
    private class C0170b extends ActionMenuItemView.AbstractC0143b {
        C0170b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.AbstractC0143b
        /* renamed from: a */
        public ShowableListMenu mo38129a() {
            if (ActionMenuPresenter.this.f967i != null) {
                return ActionMenuPresenter.this.f967i.m38209d();
            }
            return null;
        }
    }
}
