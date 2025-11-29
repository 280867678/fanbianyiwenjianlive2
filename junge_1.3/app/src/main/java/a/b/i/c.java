package a.b.i;

import a.b.h.i.g;
import a.b.h.i.i;
import a.b.h.i.k;
import a.b.h.i.l;
import a.b.h.i.m;
import a.b.h.i.n;
import a.b.h.i.p;
import a.b.h.i.r;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.junge.algorithmAide.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class c extends a.b.h.i.b {
    public int A;
    public d k;
    public Drawable l;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public boolean s;
    public int t;
    public e v;
    public a w;
    public RunnableC0008c x;
    public b y;
    public final SparseBooleanArray u = new SparseBooleanArray();
    public final f z = new f();

    /* loaded from: classes.dex */
    public class a extends l {
        public a(Context context, r rVar, View view) {
            super(context, rVar, view, false, R.attr.actionOverflowMenuStyle, 0);
            if (!rVar.A.g()) {
                View view2 = c.this.k;
                this.f277f = view2 == null ? (View) c.this.i : view2;
            }
            d(c.this.z);
        }

        @Override // a.b.h.i.l
        public void c() {
            c cVar = c.this;
            cVar.w = null;
            cVar.A = 0;
            super.c();
        }
    }

    /* loaded from: classes.dex */
    public class b extends ActionMenuItemView.b {
        public b() {
        }
    }

    /* renamed from: a.b.i.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0008c implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public e f323b;

        public RunnableC0008c(e eVar) {
            this.f323b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.a aVar;
            a.b.h.i.g gVar = c.this.f207d;
            if (!(gVar == null || (aVar = gVar.f247e) == null)) {
                aVar.b(gVar);
            }
            View view = (View) c.this.i;
            if (!(view == null || view.getWindowToken() == null || !this.f323b.f())) {
                c.this.v = this.f323b;
            }
            c.this.x = null;
        }
    }

    /* loaded from: classes.dex */
    public class d extends n implements ActionMenuView.a {

        /* loaded from: classes.dex */
        public class a extends h0 {
            public a(View view, c cVar) {
                super(view);
            }

            @Override // a.b.i.h0
            public p b() {
                e eVar = c.this.v;
                if (eVar == null) {
                    return null;
                }
                return eVar.a();
            }

            @Override // a.b.i.h0
            public boolean c() {
                c.this.q();
                return true;
            }

            @Override // a.b.i.h0
            public boolean d() {
                c cVar = c.this;
                if (cVar.x != null) {
                    return false;
                }
                cVar.k();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            a.b.a.k(this, getContentDescription());
            setOnTouchListener(new a(this, c.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            c.this.q();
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
                a.h.b.g.R(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    /* loaded from: classes.dex */
    public class e extends l {
        public e(Context context, a.b.h.i.g gVar, View view, boolean z) {
            super(context, gVar, view, z, R.attr.actionOverflowMenuStyle, 0);
            this.f278g = 8388613;
            d(c.this.z);
        }

        @Override // a.b.h.i.l
        public void c() {
            a.b.h.i.g gVar = c.this.f207d;
            if (gVar != null) {
                gVar.c(true);
            }
            c.this.v = null;
            super.c();
        }
    }

    /* loaded from: classes.dex */
    public class f implements m.a {
        public f() {
        }

        @Override // a.b.h.i.m.a
        public void a(a.b.h.i.g gVar, boolean z) {
            if (gVar instanceof r) {
                gVar.k().c(false);
            }
            m.a aVar = c.this.f209f;
            if (aVar != null) {
                aVar.a(gVar, z);
            }
        }

        @Override // a.b.h.i.m.a
        public boolean b(a.b.h.i.g gVar) {
            if (gVar == null) {
                return false;
            }
            c cVar = c.this;
            cVar.A = ((r) gVar).A.f253a;
            m.a aVar = cVar.f209f;
            if (aVar != null) {
                return aVar.b(gVar);
            }
            return false;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    /* loaded from: classes.dex */
    public static class g implements Parcelable {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* renamed from: b  reason: collision with root package name */
        public int f327b;

        /* loaded from: classes.dex */
        public static class a implements Parcelable.Creator<g> {
            @Override // android.os.Parcelable.Creator
            public g createFromParcel(Parcel parcel) {
                return new g(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public g[] newArray(int i) {
                return new g[i];
            }
        }

        public g() {
        }

        public g(Parcel parcel) {
            this.f327b = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f327b);
        }
    }

    public c(Context context) {
        super(context, R.layout.abc_action_menu_layout, R.layout.abc_action_menu_item_layout);
    }

    @Override // a.b.h.i.m
    public void a(a.b.h.i.g gVar, boolean z) {
        b();
        m.a aVar = this.f209f;
        if (aVar != null) {
            aVar.a(gVar, z);
        }
    }

    public boolean b() {
        return k() | o();
    }

    @Override // a.b.h.i.m
    public boolean d() {
        int i;
        ArrayList<i> arrayList;
        int i2;
        boolean z;
        a.b.h.i.g gVar = this.f207d;
        if (gVar != null) {
            arrayList = gVar.l();
            i = arrayList.size();
        } else {
            arrayList = null;
            i = 0;
        }
        int i3 = this.r;
        int i4 = this.q;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.i;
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
            i iVar = arrayList.get(i5);
            int i8 = iVar.y;
            if ((i8 & 2) == 2) {
                i7++;
            } else if ((i8 & 1) == 1) {
                i6++;
            } else {
                z2 = true;
            }
            if (this.s && iVar.C) {
                i3 = 0;
            }
            i5++;
        }
        if (this.n && (z2 || i6 + i7 > i3)) {
            i3--;
        }
        int i9 = i3 - i7;
        SparseBooleanArray sparseBooleanArray = this.u;
        sparseBooleanArray.clear();
        int i10 = 0;
        int i11 = 0;
        while (i10 < i) {
            i iVar2 = arrayList.get(i10);
            int i12 = iVar2.y;
            if ((i12 & 2) == i2) {
                View f2 = f(iVar2, null, viewGroup);
                f2.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = f2.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                int i13 = iVar2.f254b;
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                iVar2.l(z);
            } else if ((i12 & 1) == z) {
                int i14 = iVar2.f254b;
                boolean z3 = sparseBooleanArray.get(i14);
                boolean z4 = (i9 > 0 || z3) && i4 > 0;
                if (z4) {
                    View f3 = f(iVar2, null, viewGroup);
                    f3.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = f3.getMeasuredWidth();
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
                        i iVar3 = arrayList.get(i15);
                        if (iVar3.f254b == i14) {
                            if (iVar3.g()) {
                                i9++;
                            }
                            iVar3.l(false);
                        }
                    }
                }
                if (z4) {
                    i9--;
                }
                iVar2.l(z4);
            } else {
                iVar2.l(false);
                i10++;
                i2 = 2;
                z = true;
            }
            i10++;
            i2 = 2;
            z = true;
        }
        return true;
    }

    @Override // a.b.h.i.m
    public Parcelable e() {
        g gVar = new g();
        gVar.f327b = this.A;
        return gVar;
    }

    public View f(i iVar, View view, ViewGroup viewGroup) {
        View actionView = iVar.getActionView();
        int i = 0;
        if (actionView == null || iVar.f()) {
            n.a aVar = view instanceof n.a ? (n.a) view : (n.a) this.f208e.inflate(this.h, viewGroup, false);
            aVar.d(iVar, 0);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.i);
            if (this.y == null) {
                this.y = new b();
            }
            actionMenuItemView.setPopupCallback(this.y);
            actionView = (View) aVar;
        }
        if (iVar.C) {
            i = 8;
        }
        actionView.setVisibility(i);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.j(layoutParams));
        }
        return actionView;
    }

    @Override // a.b.h.i.m
    public void g(Context context, a.b.h.i.g gVar) {
        this.f206c = context;
        LayoutInflater.from(context);
        this.f207d = gVar;
        Resources resources = context.getResources();
        if (!this.o) {
            boolean z = true;
            if (Build.VERSION.SDK_INT < 19) {
                z = true ^ ViewConfiguration.get(context).hasPermanentMenuKey();
            }
            this.n = z;
        }
        int i = 2;
        this.p = context.getResources().getDisplayMetrics().widthPixels / 2;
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
        this.r = i;
        int i4 = this.p;
        if (this.n) {
            if (this.k == null) {
                d dVar = new d(this.f205b);
                this.k = dVar;
                if (this.m) {
                    dVar.setImageDrawable(this.l);
                    this.l = null;
                    this.m = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.k.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i4 -= this.k.getMeasuredWidth();
        } else {
            this.k = null;
        }
        this.q = i4;
        this.t = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // a.b.h.i.m
    public void h(Parcelable parcelable) {
        int i;
        MenuItem findItem;
        if ((parcelable instanceof g) && (i = ((g) parcelable).f327b) > 0 && (findItem = this.f207d.findItem(i)) != null) {
            m((r) findItem.getSubMenu());
        }
    }

    public boolean k() {
        n nVar;
        RunnableC0008c cVar = this.x;
        if (cVar == null || (nVar = this.i) == null) {
            e eVar = this.v;
            if (eVar == null) {
                return false;
            }
            if (eVar.b()) {
                eVar.j.dismiss();
            }
            return true;
        }
        ((View) nVar).removeCallbacks(cVar);
        this.x = null;
        return true;
    }

    @Override // a.b.h.i.m
    public boolean m(r rVar) {
        boolean z = false;
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        r rVar2 = rVar;
        while (true) {
            a.b.h.i.g gVar = rVar2.z;
            if (gVar == this.f207d) {
                break;
            }
            rVar2 = (r) gVar;
        }
        i iVar = rVar2.A;
        ViewGroup viewGroup = (ViewGroup) this.i;
        View view = null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof n.a) && ((n.a) childAt).getItemData() == iVar) {
                    view = childAt;
                    break;
                }
                i++;
            }
        }
        if (view == null) {
            return false;
        }
        this.A = rVar.A.f253a;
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
        a aVar = new a(this.f206c, rVar, view);
        this.w = aVar;
        aVar.h = z;
        k kVar = aVar.j;
        if (kVar != null) {
            kVar.s(z);
        }
        if (this.w.f()) {
            m.a aVar2 = this.f209f;
            if (aVar2 != null) {
                aVar2.b(rVar);
            }
            return true;
        }
        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
    }

    @Override // a.b.h.i.m
    public void n(boolean z) {
        int i;
        boolean z2;
        ViewGroup viewGroup = (ViewGroup) this.i;
        ArrayList<i> arrayList = null;
        boolean z3 = false;
        if (viewGroup != null) {
            a.b.h.i.g gVar = this.f207d;
            if (gVar != null) {
                gVar.i();
                ArrayList<i> l = this.f207d.l();
                int size = l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    i iVar = l.get(i2);
                    if (iVar.g()) {
                        View childAt = viewGroup.getChildAt(i);
                        i itemData = childAt instanceof n.a ? ((n.a) childAt).getItemData() : null;
                        View f2 = f(iVar, childAt, viewGroup);
                        if (iVar != itemData) {
                            f2.setPressed(false);
                            f2.jumpDrawablesToCurrentState();
                        }
                        if (f2 != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) f2.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(f2);
                            }
                            ((ViewGroup) this.i).addView(f2, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.k) {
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
        ((View) this.i).requestLayout();
        a.b.h.i.g gVar2 = this.f207d;
        if (gVar2 != null) {
            gVar2.i();
            ArrayList<i> arrayList2 = gVar2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                a.h.j.b bVar = arrayList2.get(i3).A;
            }
        }
        a.b.h.i.g gVar3 = this.f207d;
        if (gVar3 != null) {
            gVar3.i();
            arrayList = gVar3.j;
        }
        if (this.n && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z3 = !arrayList.get(0).C;
            } else if (size3 > 0) {
                z3 = true;
            }
        }
        d dVar = this.k;
        if (z3) {
            if (dVar == null) {
                this.k = new d(this.f205b);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.k.getParent();
            if (viewGroup3 != this.i) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.i;
                d dVar2 = this.k;
                ActionMenuView.c q = actionMenuView.h();
                q.f1614c = true;
                actionMenuView.addView(dVar2, q);
            }
        } else if (dVar != null) {
            ViewParent parent = dVar.getParent();
            n nVar = this.i;
            if (parent == nVar) {
                ((ViewGroup) nVar).removeView(this.k);
            }
        }
        ((ActionMenuView) this.i).setOverflowReserved(this.n);
    }

    public boolean o() {
        a aVar = this.w;
        if (aVar == null) {
            return false;
        }
        if (!aVar.b()) {
            return true;
        }
        aVar.j.dismiss();
        return true;
    }

    public boolean p() {
        e eVar = this.v;
        return eVar != null && eVar.b();
    }

    public boolean q() {
        a.b.h.i.g gVar;
        if (!this.n || p() || (gVar = this.f207d) == null || this.i == null || this.x != null) {
            return false;
        }
        gVar.i();
        if (gVar.j.isEmpty()) {
            return false;
        }
        RunnableC0008c cVar = new RunnableC0008c(new e(this.f206c, this.f207d, this.k, true));
        this.x = cVar;
        ((View) this.i).post(cVar);
        m.a aVar = this.f209f;
        if (aVar == null) {
            return true;
        }
        aVar.b(null);
        return true;
    }
}
