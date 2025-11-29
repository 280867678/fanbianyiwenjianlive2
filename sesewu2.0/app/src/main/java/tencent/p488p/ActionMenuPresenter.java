package tencent.p488p;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatImageView;
import com.qq.ssw6.R;
import java.util.ArrayList;
import tencent.p457o.BaseMenuPresenter;
import tencent.p457o.MenuBuilder;
import tencent.p457o.MenuItemImpl;
import tencent.p457o.MenuPopup;
import tencent.p457o.MenuPopupHelper;
import tencent.p457o.MenuPresenter;
import tencent.p457o.MenuView;
import tencent.p457o.ShowableListMenu;
import tencent.p457o.SubMenuBuilder;
import tencent.p458o0.ActionProvider;

/* renamed from: tencent.p.c */
/* loaded from: classes.dex */
public class ActionMenuPresenter extends BaseMenuPresenter implements ActionProvider.AbstractC3586a {

    /* renamed from: j */
    public C4231d f16643j;

    /* renamed from: k */
    public Drawable f16644k;

    /* renamed from: l */
    public boolean f16645l;

    /* renamed from: m */
    public boolean f16646m;

    /* renamed from: n */
    public boolean f16647n;

    /* renamed from: o */
    public int f16648o;

    /* renamed from: p */
    public int f16649p;

    /* renamed from: q */
    public int f16650q;

    /* renamed from: r */
    public boolean f16651r;

    /* renamed from: s */
    public int f16652s;

    /* renamed from: u */
    public C4233e f16654u;

    /* renamed from: v */
    public C4228a f16655v;

    /* renamed from: w */
    public RunnableC4230c f16656w;

    /* renamed from: x */
    public C4229b f16657x;

    /* renamed from: z */
    public int f16659z;

    /* renamed from: t */
    public final SparseBooleanArray f16653t = new SparseBooleanArray();

    /* renamed from: y */
    public final C4234f f16658y = new C4234f();

    /* compiled from: ActionMenuPresenter.java */
    /* renamed from: tencent.p.c$a */
    /* loaded from: classes.dex */
    public class C4228a extends MenuPopupHelper {
        public C4228a(Context context, SubMenuBuilder rVar, View view) {
            super(context, rVar, view, false, R.attr.actionOverflowMenuStyle, 0);
            if (!rVar.f15224A.m6645g()) {
                View view2 = ActionMenuPresenter.this.f16643j;
                this.f15196f = view2 == null ? (View) ActionMenuPresenter.this.f15075h : view2;
            }
            m6630d(ActionMenuPresenter.this.f16658y);
        }

        @Override // tencent.p457o.MenuPopupHelper
        /* renamed from: c */
        public void mo5217c() {
            ActionMenuPresenter cVar = ActionMenuPresenter.this;
            cVar.f16655v = null;
            cVar.f16659z = 0;
            super.mo5217c();
        }
    }

    /* compiled from: ActionMenuPresenter.java */
    /* renamed from: tencent.p.c$b */
    /* loaded from: classes.dex */
    public class C4229b extends ActionMenuItemView.AbstractC0025b {
        public C4229b() {
        }
    }

    /* compiled from: ActionMenuPresenter.java */
    /* renamed from: tencent.p.c$c */
    /* loaded from: classes.dex */
    public class RunnableC4230c implements Runnable {

        /* renamed from: a */
        public C4233e f16660a;

        public RunnableC4230c(C4233e eVar) {
            this.f16660a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            MenuBuilder.AbstractC3572a aVar;
            MenuBuilder gVar = ActionMenuPresenter.this.f15070c;
            if (!(gVar == null || (aVar = gVar.f15130e) == null)) {
                aVar.mo6653b(gVar);
            }
            View view = (View) ActionMenuPresenter.this.f15075h;
            if (!(view == null || view.getWindowToken() == null || !this.f16660a.m6628f())) {
                ActionMenuPresenter.this.f16654u = this.f16660a;
            }
            ActionMenuPresenter.this.f16656w = null;
        }
    }

    /* compiled from: ActionMenuPresenter.java */
    /* renamed from: tencent.p.c$d */
    /* loaded from: classes.dex */
    public class C4231d extends AppCompatImageView implements ActionMenuView.AbstractC0032a {

        /* compiled from: ActionMenuPresenter.java */
        /* renamed from: tencent.p.c$d$a */
        /* loaded from: classes.dex */
        public class C4232a extends ForwardingListener {
            public C4232a(View view, ActionMenuPresenter cVar) {
                super(view);
            }

            @Override // tencent.p488p.ForwardingListener
            /* renamed from: b */
            public ShowableListMenu mo5075b() {
                C4233e eVar = ActionMenuPresenter.this.f16654u;
                if (eVar == null) {
                    return null;
                }
                return eVar.m6632a();
            }

            @Override // tencent.p488p.ForwardingListener
            /* renamed from: c */
            public boolean mo5074c() {
                ActionMenuPresenter.this.m5220p();
                return true;
            }

            @Override // tencent.p488p.ForwardingListener
            /* renamed from: d */
            public boolean mo5073d() {
                ActionMenuPresenter cVar = ActionMenuPresenter.this;
                if (cVar.f16656w != null) {
                    return false;
                }
                cVar.m5223m();
                return true;
            }
        }

        public C4231d(Context context) {
            super(context, null, R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            setTooltipText(getContentDescription());
            setOnTouchListener(new C4232a(this, ActionMenuPresenter.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0032a
        /* renamed from: a */
        public boolean mo5219a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0032a
        /* renamed from: b */
        public boolean mo5218b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.m5220p();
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
                background.setHotspotBounds(paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    /* compiled from: ActionMenuPresenter.java */
    /* renamed from: tencent.p.c$e */
    /* loaded from: classes.dex */
    public class C4233e extends MenuPopupHelper {
        public C4233e(Context context, MenuBuilder gVar, View view, boolean z) {
            super(context, gVar, view, z, R.attr.actionOverflowMenuStyle, 0);
            this.f15197g = 8388613;
            m6630d(ActionMenuPresenter.this.f16658y);
        }

        @Override // tencent.p457o.MenuPopupHelper
        /* renamed from: c */
        public void mo5217c() {
            MenuBuilder gVar = ActionMenuPresenter.this.f15070c;
            if (gVar != null) {
                gVar.m6670c(true);
            }
            ActionMenuPresenter.this.f16654u = null;
            super.mo5217c();
        }
    }

    /* compiled from: ActionMenuPresenter.java */
    /* renamed from: tencent.p.c$f */
    /* loaded from: classes.dex */
    public class C4234f implements MenuPresenter.AbstractC3581a {
        public C4234f() {
        }

        @Override // tencent.p457o.MenuPresenter.AbstractC3581a
        /* renamed from: a */
        public void mo5216a(MenuBuilder gVar, boolean z) {
            if (gVar instanceof SubMenuBuilder) {
                gVar.mo6610k().m6670c(false);
            }
            MenuPresenter.AbstractC3581a aVar = ActionMenuPresenter.this.f15072e;
            if (aVar != null) {
                aVar.mo5216a(gVar, z);
            }
        }

        @Override // tencent.p457o.MenuPresenter.AbstractC3581a
        /* renamed from: b */
        public boolean mo5215b(MenuBuilder gVar) {
            ActionMenuPresenter cVar = ActionMenuPresenter.this;
            if (gVar == cVar.f15070c) {
                return false;
            }
            cVar.f16659z = ((SubMenuBuilder) gVar).f15224A.f15157a;
            MenuPresenter.AbstractC3581a aVar = cVar.f15072e;
            if (aVar != null) {
                return aVar.mo5215b(gVar);
            }
            return false;
        }
    }

    /* compiled from: ActionMenuPresenter.java */
    @SuppressLint({"BanParcelableUsage"})
    /* renamed from: tencent.p.c$g */
    /* loaded from: classes.dex */
    public static class C4235g implements Parcelable {
        public static final Parcelable.Creator<C4235g> CREATOR = new C4236a();

        /* renamed from: a */
        public int f16661a;

        /* compiled from: ActionMenuPresenter.java */
        /* renamed from: tencent.p.c$g$a */
        /* loaded from: classes.dex */
        public class C4236a implements Parcelable.Creator<C4235g> {
            @Override // android.os.Parcelable.Creator
            public C4235g createFromParcel(Parcel parcel) {
                return new C4235g(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public C4235g[] newArray(int i) {
                return new C4235g[i];
            }
        }

        public C4235g() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f16661a);
        }

        public C4235g(Parcel parcel) {
            this.f16661a = parcel.readInt();
        }
    }

    public ActionMenuPresenter(Context context) {
        super(context, R.layout.abc_action_menu_layout, R.layout.abc_action_menu_item_layout);
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: a */
    public void mo5232a(MenuBuilder gVar, boolean z) {
        m5228e();
        MenuPresenter.AbstractC3581a aVar = this.f15072e;
        if (aVar != null) {
            aVar.mo5216a(gVar, z);
        }
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: b */
    public void mo5231b(Context context, MenuBuilder gVar) {
        this.f15069b = context;
        LayoutInflater.from(context);
        this.f15070c = gVar;
        Resources resources = context.getResources();
        if (!this.f16647n) {
            this.f16646m = true;
        }
        int i = 2;
        this.f16648o = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.f16650q = i;
        int i4 = this.f16648o;
        if (this.f16646m) {
            if (this.f16643j == null) {
                C4231d dVar = new C4231d(this.f15068a);
                this.f16643j = dVar;
                if (this.f16645l) {
                    dVar.setImageDrawable(this.f16644k);
                    this.f16644k = null;
                    this.f16645l = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f16643j.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i4 -= this.f16643j.getMeasuredWidth();
        } else {
            this.f16643j = null;
        }
        this.f16649p = i4;
        this.f16652s = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: c */
    public void mo5230c(Parcelable parcelable) {
        int i;
        MenuItem findItem;
        if ((parcelable instanceof C4235g) && (i = ((C4235g) parcelable).f16661a) > 0 && (findItem = this.f15070c.findItem(i)) != null) {
            mo5229d((SubMenuBuilder) findItem.getSubMenu());
        }
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: d */
    public boolean mo5229d(SubMenuBuilder rVar) {
        boolean z = false;
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        SubMenuBuilder rVar2 = rVar;
        while (true) {
            MenuBuilder gVar = rVar2.f15225z;
            if (gVar == this.f15070c) {
                break;
            }
            rVar2 = (SubMenuBuilder) gVar;
        }
        MenuItemImpl iVar = rVar2.f15224A;
        ViewGroup viewGroup = (ViewGroup) this.f15075h;
        View view = null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof MenuView.AbstractC3582a) && ((MenuView.AbstractC3582a) childAt).getItemData() == iVar) {
                    view = childAt;
                    break;
                }
                i++;
            }
        }
        if (view == null) {
            return false;
        }
        this.f16659z = rVar.f15224A.f15157a;
        int size = rVar.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            MenuItem item = rVar.getItem(i2);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
            i2++;
        }
        C4228a aVar = new C4228a(this.f15069b, rVar, view);
        this.f16655v = aVar;
        aVar.f15198h = z;
        MenuPopup kVar = aVar.f15200j;
        if (kVar != null) {
            kVar.mo6620p(z);
        }
        if (this.f16655v.m6628f()) {
            MenuPresenter.AbstractC3581a aVar2 = this.f15072e;
            if (aVar2 != null) {
                aVar2.mo5215b(rVar);
            }
            return true;
        }
        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
    }

    /* renamed from: e */
    public boolean m5228e() {
        return m5223m() | m5222n();
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: f */
    public void mo5227f(boolean z) {
        int i;
        boolean z2;
        ViewGroup viewGroup = (ViewGroup) this.f15075h;
        ArrayList<MenuItemImpl> arrayList = null;
        boolean z3 = false;
        if (viewGroup != null) {
            MenuBuilder gVar = this.f15070c;
            if (gVar != null) {
                gVar.m6667i();
                ArrayList<MenuItemImpl> l = this.f15070c.m6666l();
                int size = l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    MenuItemImpl iVar = l.get(i2);
                    if (iVar.m6645g()) {
                        View childAt = viewGroup.getChildAt(i);
                        MenuItemImpl itemData = childAt instanceof MenuView.AbstractC3582a ? ((MenuView.AbstractC3582a) childAt).getItemData() : null;
                        View l2 = m5224l(iVar, childAt, viewGroup);
                        if (iVar != itemData) {
                            l2.setPressed(false);
                            l2.jumpDrawablesToCurrentState();
                        }
                        if (l2 != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) l2.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(l2);
                            }
                            ((ViewGroup) this.f15075h).addView(l2, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.f16643j) {
                    z2 = false;
                } else {
                    viewGroup.removeViewAt(i);
                    z2 = true;
                }
                if (!z2) {
                    i++;
                }
            }
        }
        ((View) this.f15075h).requestLayout();
        MenuBuilder gVar2 = this.f15070c;
        if (gVar2 != null) {
            gVar2.m6667i();
            ArrayList<MenuItemImpl> arrayList2 = gVar2.f15134i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ActionProvider bVar = arrayList2.get(i3).f15153A;
                if (bVar != null) {
                    bVar.f15231a = this;
                }
            }
        }
        MenuBuilder gVar3 = this.f15070c;
        if (gVar3 != null) {
            gVar3.m6667i();
            arrayList = gVar3.f15135j;
        }
        if (this.f16646m && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z3 = !arrayList.get(0).f15155C;
            } else if (size3 > 0) {
                z3 = true;
            }
        }
        if (z3) {
            if (this.f16643j == null) {
                this.f16643j = new C4231d(this.f15068a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f16643j.getParent();
            if (viewGroup3 != this.f15075h) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f16643j);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f15075h;
                C4231d dVar = this.f16643j;
                ActionMenuView.C0034c q = actionMenuView.mo12500h();
                q.f218a = true;
                actionMenuView.addView(dVar, q);
            }
        } else {
            C4231d dVar2 = this.f16643j;
            if (dVar2 != null) {
                ViewParent parent = dVar2.getParent();
                MenuView nVar = this.f15075h;
                if (parent == nVar) {
                    ((ViewGroup) nVar).removeView(this.f16643j);
                }
            }
        }
        ((ActionMenuView) this.f15075h).setOverflowReserved(this.f16646m);
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: g */
    public boolean mo5226g() {
        int i;
        ArrayList<MenuItemImpl> arrayList;
        int i2;
        boolean z;
        MenuBuilder gVar = this.f15070c;
        if (gVar != null) {
            arrayList = gVar.m6666l();
            i = arrayList.size();
        } else {
            i = 0;
            arrayList = null;
        }
        int i3 = this.f16650q;
        int i4 = this.f16649p;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.f15075h;
        int i5 = 0;
        boolean z2 = false;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i2 = 2;
            z = true;
            if (i5 >= i) {
                break;
            }
            MenuItemImpl iVar = arrayList.get(i5);
            int i8 = iVar.f15181y;
            if ((i8 & 2) == 2) {
                i7++;
            } else if ((i8 & 1) == 1) {
                i6++;
            } else {
                z2 = true;
            }
            if (this.f16651r && iVar.f15155C) {
                i3 = 0;
            }
            i5++;
        }
        if (this.f16646m && (z2 || i6 + i7 > i3)) {
            i3--;
        }
        int i9 = i3 - i7;
        SparseBooleanArray sparseBooleanArray = this.f16653t;
        sparseBooleanArray.clear();
        int i10 = 0;
        int i11 = 0;
        while (i10 < i) {
            MenuItemImpl iVar2 = arrayList.get(i10);
            int i12 = iVar2.f15181y;
            if ((i12 & 2) == i2 ? z : false) {
                View l = m5224l(iVar2, null, viewGroup);
                l.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = l.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                int i13 = iVar2.f15158b;
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                iVar2.m6640l(z);
            } else if ((i12 & 1) == z ? z : false) {
                int i14 = iVar2.f15158b;
                boolean z3 = sparseBooleanArray.get(i14);
                boolean z4 = ((i9 > 0 || z3) && i4 > 0) ? z : false;
                if (z4) {
                    View l2 = m5224l(iVar2, null, viewGroup);
                    l2.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = l2.getMeasuredWidth();
                    i4 -= measuredWidth2;
                    if (i11 == 0) {
                        i11 = measuredWidth2;
                    }
                    z4 &= i4 + i11 > 0;
                }
                if (z4 && i14 != 0) {
                    sparseBooleanArray.put(i14, true);
                } else if (z3) {
                    sparseBooleanArray.put(i14, false);
                    for (int i15 = 0; i15 < i10; i15++) {
                        MenuItemImpl iVar3 = arrayList.get(i15);
                        if (iVar3.f15158b == i14) {
                            if (iVar3.m6645g()) {
                                i9++;
                            }
                            iVar3.m6640l(false);
                        }
                    }
                }
                if (z4) {
                    i9--;
                }
                iVar2.m6640l(z4);
            } else {
                iVar2.m6640l(false);
                i10++;
                i2 = 2;
                z = true;
            }
            i10++;
            i2 = 2;
            z = true;
        }
        return z;
    }

    @Override // tencent.p457o.MenuPresenter
    /* renamed from: h */
    public Parcelable mo5225h() {
        C4235g gVar = new C4235g();
        gVar.f16661a = this.f16659z;
        return gVar;
    }

    /* renamed from: l */
    public View m5224l(MenuItemImpl iVar, View view, ViewGroup viewGroup) {
        MenuView.AbstractC3582a aVar;
        View actionView = iVar.getActionView();
        int i = 0;
        if (actionView == null || iVar.m6646f()) {
            if (view instanceof MenuView.AbstractC3582a) {
                aVar = (MenuView.AbstractC3582a) view;
            } else {
                aVar = (MenuView.AbstractC3582a) this.f15071d.inflate(this.f15074g, viewGroup, false);
            }
            aVar.mo6624d(iVar, 0);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.f15075h);
            if (this.f16657x == null) {
                this.f16657x = new C4229b();
            }
            actionMenuItemView.setPopupCallback(this.f16657x);
            actionView = (View) aVar;
        }
        if (iVar.f15155C) {
            i = 8;
        }
        actionView.setVisibility(i);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.mo12498j(layoutParams));
        }
        return actionView;
    }

    /* renamed from: m */
    public boolean m5223m() {
        MenuView nVar;
        RunnableC4230c cVar = this.f16656w;
        if (cVar == null || (nVar = this.f15075h) == null) {
            C4233e eVar = this.f16654u;
            if (eVar == null) {
                return false;
            }
            if (eVar.m6631b()) {
                eVar.f15200j.dismiss();
            }
            return true;
        }
        ((View) nVar).removeCallbacks(cVar);
        this.f16656w = null;
        return true;
    }

    /* renamed from: n */
    public boolean m5222n() {
        C4228a aVar = this.f16655v;
        if (aVar == null) {
            return false;
        }
        if (!aVar.m6631b()) {
            return true;
        }
        aVar.f15200j.dismiss();
        return true;
    }

    /* renamed from: o */
    public boolean m5221o() {
        C4233e eVar = this.f16654u;
        return eVar != null && eVar.m6631b();
    }

    /* renamed from: p */
    public boolean m5220p() {
        MenuBuilder gVar;
        if (!this.f16646m || m5221o() || (gVar = this.f15070c) == null || this.f15075h == null || this.f16656w != null) {
            return false;
        }
        gVar.m6667i();
        if (gVar.f15135j.isEmpty()) {
            return false;
        }
        RunnableC4230c cVar = new RunnableC4230c(new C4233e(this.f15069b, this.f15070c, this.f16643j, true));
        this.f16656w = cVar;
        ((View) this.f15075h).post(cVar);
        return true;
    }
}
