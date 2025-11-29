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
import androidx.appcompat.R;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.l;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.view.menu.p;
import androidx.appcompat.view.menu.r;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.b;
import androidx.core.view.h;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ActionMenuPresenter extends androidx.appcompat.view.menu.b implements b.a {
    private static final String S0 = "ActionMenuPresenter";
    private boolean A0;
    private boolean B0;
    private boolean C0;
    private int D0;
    private int E0;
    private int F0;
    private boolean G0;
    private boolean H0;
    private boolean I0;
    private boolean J0;
    private int K0;
    e M0;
    a N0;
    c O0;
    private b P0;
    int R0;
    d y0;
    private Drawable z0;
    private final SparseBooleanArray L0 = new SparseBooleanArray();
    final f Q0 = new f();

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"BanParcelableUsage"})
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int o0;

        /* loaded from: classes.dex */
        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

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
        }

        SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.o0);
        }

        SavedState(Parcel parcel) {
            this.o0 = parcel.readInt();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class a extends l {
        public a(Context context, r rVar, View view) {
            super(context, rVar, view, false, R.attr.actionOverflowMenuStyle);
            if (!((i) rVar.getItem()).k()) {
                View view2 = ActionMenuPresenter.this.y0;
                a(view2 == null ? (View) ((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).w0 : view2);
            }
            a(ActionMenuPresenter.this.Q0);
        }

        @Override // androidx.appcompat.view.menu.l
        protected void e() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.N0 = null;
            actionMenuPresenter.R0 = 0;
            super.e();
        }
    }

    /* loaded from: classes.dex */
    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public p a() {
            a aVar = ActionMenuPresenter.this.N0;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class c implements Runnable {
        private e o0;

        public c(e eVar) {
            this.o0 = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).q0 != null) {
                ((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).q0.a();
            }
            View view = (View) ((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).w0;
            if (!(view == null || view.getWindowToken() == null || !this.o0.g())) {
                ActionMenuPresenter.this.M0 = this.o0;
            }
            ActionMenuPresenter.this.O0 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class d extends AppCompatImageView implements ActionMenuView.a {

        /* loaded from: classes.dex */
        class a extends s {
            final /* synthetic */ ActionMenuPresenter x0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, ActionMenuPresenter actionMenuPresenter) {
                super(view);
                this.x0 = actionMenuPresenter;
            }

            @Override // androidx.appcompat.widget.s
            public p a() {
                e eVar = ActionMenuPresenter.this.M0;
                if (eVar == null) {
                    return null;
                }
                return eVar.c();
            }

            @Override // androidx.appcompat.widget.s
            public boolean b() {
                ActionMenuPresenter.this.l();
                return true;
            }

            @Override // androidx.appcompat.widget.s
            public boolean c() {
                ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
                if (actionMenuPresenter.O0 != null) {
                    return false;
                }
                actionMenuPresenter.g();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            h0.a(this, getContentDescription());
            setOnTouchListener(new a(this, ActionMenuPresenter.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean c() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean d() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.l();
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
                androidx.core.graphics.drawable.a.a(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class e extends l {
        public e(Context context, androidx.appcompat.view.menu.f fVar, View view, boolean z) {
            super(context, fVar, view, z, R.attr.actionOverflowMenuStyle);
            a(h.f1106c);
            a(ActionMenuPresenter.this.Q0);
        }

        @Override // androidx.appcompat.view.menu.l
        protected void e() {
            if (((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).q0 != null) {
                ((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).q0.close();
            }
            ActionMenuPresenter.this.M0 = null;
            super.e();
        }
    }

    public ActionMenuPresenter(Context context) {
        super(context, R.layout.abc_action_menu_layout, R.layout.abc_action_menu_item_layout);
    }

    public boolean h() {
        a aVar = this.N0;
        if (aVar == null) {
            return false;
        }
        aVar.dismiss();
        return true;
    }

    public boolean i() {
        return this.O0 != null || j();
    }

    public boolean j() {
        e eVar = this.M0;
        return eVar != null && eVar.d();
    }

    public boolean k() {
        return this.B0;
    }

    public boolean l() {
        androidx.appcompat.view.menu.f fVar;
        if (!this.B0 || j() || (fVar = this.q0) == null || this.w0 == null || this.O0 != null || fVar.k().isEmpty()) {
            return false;
        }
        this.O0 = new c(new e(this.p0, this.q0, this.y0, true));
        ((View) this.w0).post(this.O0);
        return true;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void a(@NonNull Context context, @Nullable androidx.appcompat.view.menu.f fVar) {
        super.a(context, fVar);
        Resources resources = context.getResources();
        androidx.appcompat.c.a a2 = androidx.appcompat.c.a.a(context);
        if (!this.C0) {
            this.B0 = a2.g();
        }
        if (!this.I0) {
            this.D0 = a2.b();
        }
        if (!this.G0) {
            this.F0 = a2.c();
        }
        int i = this.D0;
        if (this.B0) {
            if (this.y0 == null) {
                this.y0 = new d(this.o0);
                if (this.A0) {
                    this.y0.setImageDrawable(this.z0);
                    this.z0 = null;
                    this.A0 = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.y0.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i -= this.y0.getMeasuredWidth();
        } else {
            this.y0 = null;
        }
        this.E0 = i;
        this.K0 = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    public void b(int i) {
        this.F0 = i;
        this.G0 = true;
    }

    public void c(boolean z) {
        this.J0 = z;
    }

    public void d(boolean z) {
        this.B0 = z;
        this.C0 = true;
    }

    public boolean e() {
        return g() | h();
    }

    public Drawable f() {
        d dVar = this.y0;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.A0) {
            return this.z0;
        }
        return null;
    }

    public boolean g() {
        n nVar;
        c cVar = this.O0;
        if (cVar == null || (nVar = this.w0) == null) {
            e eVar = this.M0;
            if (eVar == null) {
                return false;
            }
            eVar.dismiss();
            return true;
        }
        ((View) nVar).removeCallbacks(cVar);
        this.O0 = null;
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public Parcelable c() {
        SavedState savedState = new SavedState();
        savedState.o0 = this.R0;
        return savedState;
    }

    /* loaded from: classes.dex */
    private class f implements m.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean a(@NonNull androidx.appcompat.view.menu.f fVar) {
            if (fVar == ((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).q0) {
                return false;
            }
            ActionMenuPresenter.this.R0 = ((r) fVar).getItem().getItemId();
            m.a b2 = ActionMenuPresenter.this.b();
            if (b2 != null) {
                return b2.a(fVar);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void a(@NonNull androidx.appcompat.view.menu.f fVar, boolean z) {
            if (fVar instanceof r) {
                fVar.n().a(false);
            }
            m.a b2 = ActionMenuPresenter.this.b();
            if (b2 != null) {
                b2.a(fVar, z);
            }
        }
    }

    @Override // androidx.core.view.b.a
    public void b(boolean z) {
        if (z) {
            super.a((r) null);
            return;
        }
        androidx.appcompat.view.menu.f fVar = this.q0;
        if (fVar != null) {
            fVar.a(false);
        }
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public boolean d() {
        int i;
        ArrayList<i> arrayList;
        int i2;
        int i3;
        ActionMenuPresenter actionMenuPresenter = this;
        androidx.appcompat.view.menu.f fVar = actionMenuPresenter.q0;
        View view = null;
        int i4 = 0;
        if (fVar != null) {
            arrayList = fVar.o();
            i = arrayList.size();
        } else {
            arrayList = null;
            i = 0;
        }
        int i5 = actionMenuPresenter.F0;
        int i6 = actionMenuPresenter.E0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.w0;
        int i7 = i5;
        boolean z = false;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < i; i10++) {
            i iVar = arrayList.get(i10);
            if (iVar.c()) {
                i8++;
            } else if (iVar.m()) {
                i9++;
            } else {
                z = true;
            }
            if (actionMenuPresenter.J0 && iVar.isActionViewExpanded()) {
                i7 = 0;
            }
        }
        if (actionMenuPresenter.B0 && (z || i9 + i8 > i7)) {
            i7--;
        }
        int i11 = i7 - i8;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.L0;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.H0) {
            int i12 = actionMenuPresenter.K0;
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
            i iVar2 = arrayList.get(i14);
            if (iVar2.c()) {
                View a2 = actionMenuPresenter.a(iVar2, view, viewGroup);
                if (actionMenuPresenter.H0) {
                    i2 -= ActionMenuView.a(a2, i3, i2, makeMeasureSpec, i4);
                } else {
                    a2.measure(makeMeasureSpec, makeMeasureSpec);
                }
                i15 = a2.getMeasuredWidth();
                i13 -= i15;
                if (i15 != 0) {
                    i15 = i15;
                }
                int groupId = iVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                iVar2.d(true);
                i = i;
            } else if (iVar2.m()) {
                int groupId2 = iVar2.getGroupId();
                boolean z2 = sparseBooleanArray.get(groupId2);
                boolean z3 = (i11 > 0 || z2) && i13 > 0 && (!actionMenuPresenter.H0 || i2 > 0);
                boolean z4 = z3;
                i = i;
                if (z3) {
                    View a3 = actionMenuPresenter.a(iVar2, null, viewGroup);
                    if (actionMenuPresenter.H0) {
                        int a4 = ActionMenuView.a(a3, i3, i2, makeMeasureSpec, 0);
                        i2 -= a4;
                        z4 = a4 == 0 ? false : z4;
                    } else {
                        a3.measure(makeMeasureSpec, makeMeasureSpec);
                    }
                    int measuredWidth = a3.getMeasuredWidth();
                    i13 -= measuredWidth;
                    if (i15 == 0) {
                        i15 = measuredWidth;
                    }
                    z3 = z4 & (!actionMenuPresenter.H0 ? i13 + i15 > 0 : i13 >= 0);
                }
                if (z3 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z2) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i16 = 0; i16 < i14; i16++) {
                        i iVar3 = arrayList.get(i16);
                        if (iVar3.getGroupId() == groupId2) {
                            if (iVar3.k()) {
                                i11++;
                            }
                            iVar3.d(false);
                        }
                    }
                }
                if (z3) {
                    i11--;
                }
                iVar2.d(z3);
            } else {
                i = i;
                iVar2.d(false);
                i14++;
                view = null;
                i4 = 0;
                actionMenuPresenter = this;
            }
            i14++;
            view = null;
            i4 = 0;
            actionMenuPresenter = this;
        }
        return true;
    }

    public void a(Configuration configuration) {
        if (!this.G0) {
            this.F0 = androidx.appcompat.c.a.a(this.p0).c();
        }
        androidx.appcompat.view.menu.f fVar = this.q0;
        if (fVar != null) {
            fVar.b(true);
        }
    }

    public void a(int i, boolean z) {
        this.D0 = i;
        this.H0 = z;
        this.I0 = true;
    }

    public void a(Drawable drawable) {
        d dVar = this.y0;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
            return;
        }
        this.A0 = true;
        this.z0 = drawable;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public n a(ViewGroup viewGroup) {
        n nVar = this.w0;
        n a2 = super.a(viewGroup);
        if (nVar != a2) {
            ((ActionMenuView) a2).setPresenter(this);
        }
        return a2;
    }

    @Override // androidx.appcompat.view.menu.b
    public View a(i iVar, View view, ViewGroup viewGroup) {
        View actionView = iVar.getActionView();
        if (actionView == null || iVar.i()) {
            actionView = super.a(iVar, view, viewGroup);
        }
        actionView.setVisibility(iVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.b
    public void a(i iVar, n.a aVar) {
        aVar.a(iVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.w0);
        if (this.P0 == null) {
            this.P0 = new b();
        }
        actionMenuItemView.setPopupCallback(this.P0);
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean a(int i, i iVar) {
        return iVar.k();
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void a(boolean z) {
        super.a(z);
        ((View) this.w0).requestLayout();
        androidx.appcompat.view.menu.f fVar = this.q0;
        boolean z2 = false;
        if (fVar != null) {
            ArrayList<i> d2 = fVar.d();
            int size = d2.size();
            for (int i = 0; i < size; i++) {
                androidx.core.view.b a2 = d2.get(i).a();
                if (a2 != null) {
                    a2.a(this);
                }
            }
        }
        androidx.appcompat.view.menu.f fVar2 = this.q0;
        ArrayList<i> k = fVar2 != null ? fVar2.k() : null;
        if (this.B0 && k != null) {
            int size2 = k.size();
            if (size2 == 1) {
                z2 = !k.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z2 = true;
            }
        }
        if (z2) {
            if (this.y0 == null) {
                this.y0 = new d(this.o0);
            }
            ViewGroup viewGroup = (ViewGroup) this.y0.getParent();
            if (viewGroup != this.w0) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.y0);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.w0;
                actionMenuView.addView(this.y0, actionMenuView.h());
            }
        } else {
            d dVar = this.y0;
            if (dVar != null) {
                ViewParent parent = dVar.getParent();
                n nVar = this.w0;
                if (parent == nVar) {
                    ((ViewGroup) nVar).removeView(this.y0);
                }
            }
        }
        ((ActionMenuView) this.w0).setOverflowReserved(this.B0);
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean a(ViewGroup viewGroup, int i) {
        if (viewGroup.getChildAt(i) == this.y0) {
            return false;
        }
        return super.a(viewGroup, i);
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public boolean a(r rVar) {
        boolean z = false;
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        r rVar2 = rVar;
        while (rVar2.u() != this.q0) {
            rVar2 = (r) rVar2.u();
        }
        View a2 = a(rVar2.getItem());
        if (a2 == null) {
            return false;
        }
        this.R0 = rVar.getItem().getItemId();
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
        this.N0 = new a(this.p0, rVar, a2);
        this.N0.a(z);
        this.N0.f();
        super.a(rVar);
        return true;
    }

    private View a(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.w0;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof n.a) && ((n.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void a(androidx.appcompat.view.menu.f fVar, boolean z) {
        e();
        super.a(fVar, z);
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(Parcelable parcelable) {
        int i;
        MenuItem findItem;
        if ((parcelable instanceof SavedState) && (i = ((SavedState) parcelable).o0) > 0 && (findItem = this.q0.findItem(i)) != null) {
            a((r) findItem.getSubMenu());
        }
    }

    public void a(ActionMenuView actionMenuView) {
        this.w0 = actionMenuView;
        actionMenuView.a(this.q0);
    }
}
