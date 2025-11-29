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
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.C0072R;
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
import java.util.ArrayList;

/* loaded from: classes.dex */
public class ActionMenuPresenter extends BaseMenuPresenter implements ActionProvider.SubUiVisibilityListener {

    /* renamed from: A */
    public OpenOverflowRunnable f853A;

    /* renamed from: B */
    public ActionMenuPopupCallback f854B;

    /* renamed from: D */
    public int f856D;

    /* renamed from: k */
    public OverflowMenuButton f857k;

    /* renamed from: l */
    public Drawable f858l;

    /* renamed from: m */
    public boolean f859m;

    /* renamed from: n */
    public boolean f860n;

    /* renamed from: o */
    public boolean f861o;

    /* renamed from: p */
    public int f862p;

    /* renamed from: q */
    public int f863q;

    /* renamed from: r */
    public int f864r;

    /* renamed from: s */
    public boolean f865s;

    /* renamed from: t */
    public boolean f866t;

    /* renamed from: u */
    public boolean f867u;

    /* renamed from: v */
    public boolean f868v;

    /* renamed from: w */
    public int f869w;

    /* renamed from: y */
    public OverflowPopup f871y;

    /* renamed from: z */
    public ActionButtonSubmenu f872z;

    /* renamed from: x */
    public final SparseBooleanArray f870x = new SparseBooleanArray();

    /* renamed from: C */
    public final PopupPresenterCallback f855C = new PopupPresenterCallback();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ActionButtonSubmenu extends MenuPopupHelper {
        public ActionButtonSubmenu(Context context, SubMenuBuilder subMenuBuilder, View view) {
            super(context, subMenuBuilder, view, false, C0072R.attr.actionOverflowMenuStyle);
            if (!((MenuItemImpl) subMenuBuilder.getItem()).m42242h()) {
                View view2 = ActionMenuPresenter.this.f857k;
                m42223a(view2 == null ? (View) ActionMenuPresenter.this.f605i : view2);
            }
            m42221a(ActionMenuPresenter.this.f855C);
        }

        @Override // androidx.appcompat.view.menu.MenuPopupHelper
        /* renamed from: e */
        public void mo42136e() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.f872z = null;
            actionMenuPresenter.f856D = 0;
            super.mo42136e();
        }
    }

    /* loaded from: classes.dex */
    private class ActionMenuPopupCallback extends ActionMenuItemView.PopupCallback {
        public ActionMenuPopupCallback() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.PopupCallback
        /* renamed from: a */
        public ShowableListMenu mo42137a() {
            ActionButtonSubmenu actionButtonSubmenu = ActionMenuPresenter.this.f872z;
            if (actionButtonSubmenu != null) {
                return actionButtonSubmenu.m42218c();
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class OpenOverflowRunnable implements Runnable {

        /* renamed from: a */
        public OverflowPopup f873a;

        public OpenOverflowRunnable(OverflowPopup overflowPopup) {
            this.f873a = overflowPopup;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ActionMenuPresenter.this.f599c != null) {
                ActionMenuPresenter.this.f599c.m42309a();
            }
            View view = (View) ActionMenuPresenter.this.f605i;
            if (!(view == null || view.getWindowToken() == null || !this.f873a.m42215g())) {
                ActionMenuPresenter.this.f871y = this.f873a;
            }
            ActionMenuPresenter.this.f853A = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class OverflowMenuButton extends AppCompatImageView implements ActionMenuView.ActionMenuChildView {
        public OverflowMenuButton(Context context) {
            super(context, null, C0072R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            TooltipCompat.m41589a(this, getContentDescription());
            setOnTouchListener(new ForwardingListener(this) { // from class: androidx.appcompat.widget.ActionMenuPresenter.OverflowMenuButton.1
                @Override // androidx.appcompat.widget.ForwardingListener
                /* renamed from: b */
                public ShowableListMenu mo41832b() {
                    OverflowPopup overflowPopup = ActionMenuPresenter.this.f871y;
                    if (overflowPopup == null) {
                        return null;
                    }
                    return overflowPopup.m42218c();
                }

                @Override // androidx.appcompat.widget.ForwardingListener
                /* renamed from: c */
                public boolean mo41831c() {
                    ActionMenuPresenter.this.m42138j();
                    return true;
                }

                @Override // androidx.appcompat.widget.ForwardingListener
                /* renamed from: d */
                public boolean mo41830d() {
                    ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
                    if (actionMenuPresenter.f853A != null) {
                        return false;
                    }
                    actionMenuPresenter.m42144f();
                    return true;
                }
            });
        }

        @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
        /* renamed from: b */
        public boolean mo42122b() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
        /* renamed from: c */
        public boolean mo42121c() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.m42138j();
            return true;
        }

        @Override // android.widget.ImageView
        public boolean setFrame(int i, int i2, int i3, int i4) {
            boolean frame = super.setFrame(i, i2, i3, i4);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (!(drawable == null || background == null)) {
                int width = getWidth();
                int height = getHeight();
                int max = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                DrawableCompat.m39967a(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class OverflowPopup extends MenuPopupHelper {
        public OverflowPopup(Context context, MenuBuilder menuBuilder, View view, boolean z) {
            super(context, menuBuilder, view, z, C0072R.attr.actionOverflowMenuStyle);
            m42226a(8388613);
            m42221a(ActionMenuPresenter.this.f855C);
        }

        @Override // androidx.appcompat.view.menu.MenuPopupHelper
        /* renamed from: e */
        public void mo42136e() {
            if (ActionMenuPresenter.this.f599c != null) {
                ActionMenuPresenter.this.f599c.close();
            }
            ActionMenuPresenter.this.f871y = null;
            super.mo42136e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"BanParcelableUsage"})
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.appcompat.widget.ActionMenuPresenter.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        public int f874a;

        public SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f874a);
        }

        public SavedState(Parcel parcel) {
            this.f874a = parcel.readInt();
        }
    }

    public ActionMenuPresenter(Context context) {
        super(context, C0072R.C0078layout.abc_action_menu_layout, C0072R.C0078layout.abc_action_menu_item_layout);
    }

    /* renamed from: h */
    public boolean m42140h() {
        return this.f853A != null || m42139i();
    }

    /* renamed from: i */
    public boolean m42139i() {
        OverflowPopup overflowPopup = this.f871y;
        return overflowPopup != null && overflowPopup.m42217d();
    }

    /* renamed from: j */
    public boolean m42138j() {
        MenuBuilder menuBuilder;
        if (!this.f860n || m42139i() || (menuBuilder = this.f599c) == null || this.f605i == null || this.f853A != null || menuBuilder.m42266j().isEmpty()) {
            return false;
        }
        this.f853A = new OpenOverflowRunnable(new OverflowPopup(this.f598b, this.f599c, this.f857k, true));
        ((View) this.f605i).post(this.f853A);
        return true;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20437a(@NonNull Context context, @Nullable MenuBuilder menuBuilder) {
        super.mo20437a(context, menuBuilder);
        Resources resources = context.getResources();
        ActionBarPolicy a = ActionBarPolicy.m42401a(context);
        if (!this.f861o) {
            this.f860n = a.m42395g();
        }
        if (!this.f867u) {
            this.f862p = a.m42400b();
        }
        if (!this.f865s) {
            this.f864r = a.m42399c();
        }
        int i = this.f862p;
        if (this.f860n) {
            if (this.f857k == null) {
                this.f857k = new OverflowMenuButton(this.f597a);
                if (this.f859m) {
                    this.f857k.setImageDrawable(this.f858l);
                    this.f858l = null;
                    this.f859m = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f857k.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i -= this.f857k.getMeasuredWidth();
        } else {
            this.f857k = null;
        }
        this.f863q = i;
        this.f869w = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* renamed from: b */
    public MenuView mo42153b(ViewGroup viewGroup) {
        MenuView menuView = this.f605i;
        MenuView b = super.mo42153b(viewGroup);
        if (menuView != b) {
            ((ActionMenuView) b).setPresenter(this);
        }
        return b;
    }

    /* renamed from: c */
    public void m42150c(boolean z) {
        this.f868v = z;
    }

    /* renamed from: d */
    public void m42147d(boolean z) {
        this.f860n = z;
        this.f861o = true;
    }

    /* renamed from: e */
    public Drawable m42146e() {
        OverflowMenuButton overflowMenuButton = this.f857k;
        if (overflowMenuButton != null) {
            return overflowMenuButton.getDrawable();
        }
        if (this.f859m) {
            return this.f858l;
        }
        return null;
    }

    /* renamed from: f */
    public boolean m42144f() {
        MenuView menuView;
        OpenOverflowRunnable openOverflowRunnable = this.f853A;
        if (openOverflowRunnable == null || (menuView = this.f605i) == null) {
            OverflowPopup overflowPopup = this.f871y;
            if (overflowPopup == null) {
                return false;
            }
            overflowPopup.m42219b();
            return true;
        }
        ((View) menuView).removeCallbacks(openOverflowRunnable);
        this.f853A = null;
        return true;
    }

    /* renamed from: g */
    public boolean m42142g() {
        ActionButtonSubmenu actionButtonSubmenu = this.f872z;
        if (actionButtonSubmenu == null) {
            return false;
        }
        actionButtonSubmenu.m42219b();
        return true;
    }

    /* loaded from: classes.dex */
    private class PopupPresenterCallback implements MenuPresenter.Callback {
        public PopupPresenterCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* renamed from: a */
        public boolean mo42120a(@NonNull MenuBuilder menuBuilder) {
            if (menuBuilder == ActionMenuPresenter.this.f599c) {
                return false;
            }
            ActionMenuPresenter.this.f856D = ((SubMenuBuilder) menuBuilder).getItem().getItemId();
            MenuPresenter.Callback c = ActionMenuPresenter.this.m42337c();
            if (c != null) {
                return c.mo42120a(menuBuilder);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* renamed from: a */
        public void mo42119a(@NonNull MenuBuilder menuBuilder, boolean z) {
            if (menuBuilder instanceof SubMenuBuilder) {
                menuBuilder.mo42199m().m42290a(false);
            }
            MenuPresenter.Callback c = ActionMenuPresenter.this.m42337c();
            if (c != null) {
                c.mo42119a(menuBuilder, z);
            }
        }
    }

    /* renamed from: d */
    public boolean m42149d() {
        return m42144f() | m42142g();
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: b */
    public boolean mo20430b() {
        int i;
        ArrayList<MenuItemImpl> arrayList;
        int i2;
        int i3;
        int i4;
        boolean z;
        ActionMenuPresenter actionMenuPresenter = this;
        MenuBuilder menuBuilder = actionMenuPresenter.f599c;
        View view = null;
        int i5 = 0;
        if (menuBuilder != null) {
            arrayList = menuBuilder.m42263n();
            i = arrayList.size();
        } else {
            arrayList = null;
            i = 0;
        }
        int i6 = actionMenuPresenter.f864r;
        int i7 = actionMenuPresenter.f863q;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.f605i;
        int i8 = i6;
        boolean z2 = false;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < i; i11++) {
            MenuItemImpl menuItemImpl = arrayList.get(i11);
            if (menuItemImpl.m42239k()) {
                i9++;
            } else if (menuItemImpl.m42240j()) {
                i10++;
            } else {
                z2 = true;
            }
            if (actionMenuPresenter.f868v && menuItemImpl.isActionViewExpanded()) {
                i8 = 0;
            }
        }
        if (actionMenuPresenter.f860n && (z2 || i10 + i9 > i8)) {
            i8--;
        }
        int i12 = i8 - i9;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.f870x;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.f866t) {
            int i13 = actionMenuPresenter.f869w;
            i2 = i7 / i13;
            i3 = i13 + ((i7 % i13) / i2);
        } else {
            i3 = 0;
            i2 = 0;
        }
        int i14 = i7;
        int i15 = 0;
        int i16 = 0;
        while (i15 < i) {
            MenuItemImpl menuItemImpl2 = arrayList.get(i15);
            if (menuItemImpl2.m42239k()) {
                View a = actionMenuPresenter.mo42157a(menuItemImpl2, view, viewGroup);
                if (actionMenuPresenter.f866t) {
                    i2 -= ActionMenuView.m42132b(a, i3, i2, makeMeasureSpec, i5);
                } else {
                    a.measure(makeMeasureSpec, makeMeasureSpec);
                }
                int measuredWidth = a.getMeasuredWidth();
                i14 -= measuredWidth;
                if (i16 != 0) {
                    measuredWidth = i16;
                }
                int groupId = menuItemImpl2.getGroupId();
                if (groupId != 0) {
                    z = true;
                    sparseBooleanArray.put(groupId, true);
                } else {
                    z = true;
                }
                menuItemImpl2.m42247d(z);
                i16 = measuredWidth;
                i4 = i;
            } else if (menuItemImpl2.m42240j()) {
                int groupId2 = menuItemImpl2.getGroupId();
                boolean z3 = sparseBooleanArray.get(groupId2);
                boolean z4 = (i12 > 0 || z3) && i14 > 0 && (!actionMenuPresenter.f866t || i2 > 0);
                if (z4) {
                    boolean z5 = z4;
                    i4 = i;
                    View a2 = actionMenuPresenter.mo42157a(menuItemImpl2, null, viewGroup);
                    if (actionMenuPresenter.f866t) {
                        int b = ActionMenuView.m42132b(a2, i3, i2, makeMeasureSpec, 0);
                        i2 -= b;
                        z5 = b == 0 ? false : z5;
                    } else {
                        a2.measure(makeMeasureSpec, makeMeasureSpec);
                    }
                    int measuredWidth2 = a2.getMeasuredWidth();
                    i14 -= measuredWidth2;
                    if (i16 == 0) {
                        i16 = measuredWidth2;
                    }
                    z4 = z5 & (!actionMenuPresenter.f866t ? i14 + i16 > 0 : i14 >= 0);
                } else {
                    i4 = i;
                }
                if (z4 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z3) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i17 = 0; i17 < i15; i17++) {
                        MenuItemImpl menuItemImpl3 = arrayList.get(i17);
                        if (menuItemImpl3.getGroupId() == groupId2) {
                            if (menuItemImpl3.m42242h()) {
                                i12++;
                            }
                            menuItemImpl3.m42247d(false);
                        }
                    }
                }
                if (z4) {
                    i12--;
                }
                menuItemImpl2.m42247d(z4);
            } else {
                i4 = i;
                menuItemImpl2.m42247d(false);
                i15++;
                i = i4;
                view = null;
                i5 = 0;
                actionMenuPresenter = this;
            }
            i15++;
            i = i4;
            view = null;
            i5 = 0;
            actionMenuPresenter = this;
        }
        return true;
    }

    /* renamed from: a */
    public void m42161a(Configuration configuration) {
        if (!this.f865s) {
            this.f864r = ActionBarPolicy.m42401a(this.f598b).m42399c();
        }
        MenuBuilder menuBuilder = this.f599c;
        if (menuBuilder != null) {
            menuBuilder.mo20531c(true);
        }
    }

    /* renamed from: a */
    public void m42160a(Drawable drawable) {
        OverflowMenuButton overflowMenuButton = this.f857k;
        if (overflowMenuButton != null) {
            overflowMenuButton.setImageDrawable(drawable);
            return;
        }
        this.f859m = true;
        this.f858l = drawable;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* renamed from: a */
    public View mo42157a(MenuItemImpl menuItemImpl, View view, ViewGroup viewGroup) {
        View actionView = menuItemImpl.getActionView();
        if (actionView == null || menuItemImpl.m42244f()) {
            actionView = super.mo42157a(menuItemImpl, view, viewGroup);
        }
        actionView.setVisibility(menuItemImpl.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* renamed from: a */
    public void mo42156a(MenuItemImpl menuItemImpl, MenuView.ItemView itemView) {
        itemView.mo20458a(menuItemImpl, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) itemView;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f605i);
        if (this.f854B == null) {
            this.f854B = new ActionMenuPopupCallback();
        }
        actionMenuItemView.setPopupCallback(this.f854B);
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* renamed from: a */
    public boolean mo42162a(int i, MenuItemImpl menuItemImpl) {
        return menuItemImpl.m42242h();
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20431a(boolean z) {
        super.mo20431a(z);
        ((View) this.f605i).requestLayout();
        MenuBuilder menuBuilder = this.f599c;
        boolean z2 = false;
        if (menuBuilder != null) {
            ArrayList<MenuItemImpl> c = menuBuilder.m42284c();
            int size = c.size();
            for (int i = 0; i < size; i++) {
                ActionProvider a = c.get(i).mo39911a();
                if (a != null) {
                    a.m39767a(this);
                }
            }
        }
        MenuBuilder menuBuilder2 = this.f599c;
        ArrayList<MenuItemImpl> j = menuBuilder2 != null ? menuBuilder2.m42266j() : null;
        if (this.f860n && j != null) {
            int size2 = j.size();
            if (size2 == 1) {
                z2 = !j.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z2 = true;
            }
        }
        if (z2) {
            if (this.f857k == null) {
                this.f857k = new OverflowMenuButton(this.f597a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f857k.getParent();
            if (viewGroup != this.f605i) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f857k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f605i;
                actionMenuView.addView(this.f857k, actionMenuView.m42131c());
            }
        } else {
            OverflowMenuButton overflowMenuButton = this.f857k;
            if (overflowMenuButton != null) {
                ViewParent parent = overflowMenuButton.getParent();
                MenuView menuView = this.f605i;
                if (parent == menuView) {
                    ((ViewGroup) menuView).removeView(this.f857k);
                }
            }
        }
        ((ActionMenuView) this.f605i).setOverflowReserved(this.f860n);
    }

    @Override // androidx.core.view.ActionProvider.SubUiVisibilityListener
    /* renamed from: b */
    public void mo39759b(boolean z) {
        if (z) {
            super.mo20433a((SubMenuBuilder) null);
            return;
        }
        MenuBuilder menuBuilder = this.f599c;
        if (menuBuilder != null) {
            menuBuilder.m42290a(false);
        }
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* renamed from: a */
    public boolean mo42158a(ViewGroup viewGroup, int i) {
        if (viewGroup.getChildAt(i) == this.f857k) {
            return false;
        }
        return super.mo42158a(viewGroup, i);
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public boolean mo20433a(SubMenuBuilder subMenuBuilder) {
        boolean z = false;
        if (!subMenuBuilder.hasVisibleItems()) {
            return false;
        }
        SubMenuBuilder subMenuBuilder2 = subMenuBuilder;
        while (subMenuBuilder2.m42195t() != this.f599c) {
            subMenuBuilder2 = (SubMenuBuilder) subMenuBuilder2.m42195t();
        }
        View a = m42159a(subMenuBuilder2.getItem());
        if (a == null) {
            return false;
        }
        this.f856D = subMenuBuilder.getItem().getItemId();
        int size = subMenuBuilder.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            MenuItem item = subMenuBuilder.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
            i++;
        }
        this.f872z = new ActionButtonSubmenu(this.f598b, subMenuBuilder, a);
        this.f872z.m42220a(z);
        this.f872z.m42216f();
        super.mo20433a(subMenuBuilder);
        return true;
    }

    /* renamed from: a */
    public final View m42159a(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f605i;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof MenuView.ItemView) && ((MenuView.ItemView) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20434a(MenuBuilder menuBuilder, boolean z) {
        m42149d();
        super.mo20434a(menuBuilder, z);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public Parcelable mo20439a() {
        SavedState savedState = new SavedState();
        savedState.f874a = this.f856D;
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* renamed from: a */
    public void mo20436a(Parcelable parcelable) {
        int i;
        MenuItem findItem;
        if ((parcelable instanceof SavedState) && (i = ((SavedState) parcelable).f874a) > 0 && (findItem = this.f599c.findItem(i)) != null) {
            mo20433a((SubMenuBuilder) findItem.getSubMenu());
        }
    }

    /* renamed from: a */
    public void m42154a(ActionMenuView actionMenuView) {
        this.f605i = actionMenuView;
        actionMenuView.mo20446a(this.f599c);
    }
}
