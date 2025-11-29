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
import androidx.appcompat.view.menu.AbstractC0105b;
import androidx.appcompat.view.menu.AbstractC0131m;
import androidx.appcompat.view.menu.AbstractC0133n;
import androidx.appcompat.view.menu.AbstractC0136p;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C0116g;
import androidx.appcompat.view.menu.C0120i;
import androidx.appcompat.view.menu.C0129l;
import androidx.appcompat.view.menu.SubMenuC0140r;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.graphics.drawable.C0474a;
import java.util.ArrayList;
import p006b.p007a.C0845a;
import p006b.p007a.C0851g;
import p006b.p007a.p014o.C0875a;
import p006b.p028g.p038l.AbstractC1071b;

/* renamed from: androidx.appcompat.widget.c */
/* loaded from: classes.dex */
public class C0212c extends AbstractC0105b implements AbstractC1071b.AbstractC1072a {

    /* renamed from: A */
    RunnableC0215c f1093A;

    /* renamed from: B */
    private C0214b f1094B;

    /* renamed from: D */
    int f1096D;

    /* renamed from: k */
    C0216d f1097k;

    /* renamed from: l */
    private Drawable f1098l;

    /* renamed from: m */
    private boolean f1099m;

    /* renamed from: n */
    private boolean f1100n;

    /* renamed from: o */
    private boolean f1101o;

    /* renamed from: p */
    private int f1102p;

    /* renamed from: q */
    private int f1103q;

    /* renamed from: r */
    private int f1104r;

    /* renamed from: s */
    private boolean f1105s;

    /* renamed from: t */
    private boolean f1106t;

    /* renamed from: u */
    private boolean f1107u;

    /* renamed from: v */
    private boolean f1108v;

    /* renamed from: w */
    private int f1109w;

    /* renamed from: y */
    C0218e f1111y;

    /* renamed from: z */
    C0213a f1112z;

    /* renamed from: x */
    private final SparseBooleanArray f1110x = new SparseBooleanArray();

    /* renamed from: C */
    final C0219f f1095C = new C0219f();

    /* renamed from: androidx.appcompat.widget.c$a */
    /* loaded from: classes.dex */
    public class C0213a extends C0129l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0213a(Context context, SubMenuC0140r subMenuC0140r, View view) {
            super(context, subMenuC0140r, view, false, C0845a.f4237m);
            C0212c.this = r7;
            if (!((C0120i) subMenuC0140r.getItem()).mo711l()) {
                View view2 = r7.f1097k;
                mo821f(view2 == null ? (View) ((AbstractC0105b) r7).f477i : view2);
            }
            mo825j(r7.f1095C);
        }

        @Override // androidx.appcompat.view.menu.C0129l
        /* renamed from: e */
        public void mo820e() {
            C0212c c0212c = C0212c.this;
            c0212c.f1112z = null;
            c0212c.f1096D = 0;
            super.mo820e();
        }
    }

    /* renamed from: androidx.appcompat.widget.c$b */
    /* loaded from: classes.dex */
    private class C0214b extends ActionMenuItemView.AbstractC0103b {
        C0214b() {
            C0212c.this = r1;
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.AbstractC0103b
        /* renamed from: a */
        public AbstractC0136p mo461a() {
            C0213a c0213a = C0212c.this.f1112z;
            if (c0213a != null) {
                return c0213a.mo818c();
            }
            return null;
        }
    }

    /* renamed from: androidx.appcompat.widget.c$c */
    /* loaded from: classes.dex */
    public class RunnableC0215c implements Runnable {

        /* renamed from: a */
        private C0218e f1115a;

        public RunnableC0215c(C0218e c0218e) {
            C0212c.this = r1;
            this.f1115a = c0218e;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((AbstractC0105b) C0212c.this).f471c != null) {
                ((AbstractC0105b) C0212c.this).f471c.mo645d();
            }
            View view = (View) ((AbstractC0105b) C0212c.this).f477i;
            if (view != null && view.getWindowToken() != null && this.f1115a.mo827m()) {
                C0212c.this.f1111y = this.f1115a;
            }
            C0212c.this.f1093A = null;
        }
    }

    /* renamed from: androidx.appcompat.widget.c$d */
    /* loaded from: classes.dex */
    public class C0216d extends AppCompatImageView implements ActionMenuView.AbstractC0148a {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.appcompat.widget.c$d$a */
        /* loaded from: classes.dex */
        public class C0217a extends AbstractView$OnTouchListenerC0263u {

            /* renamed from: j */
            final /* synthetic */ C0212c f1118j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0217a(View view, C0212c c0212c) {
                super(view);
                C0216d.this = r1;
                this.f1118j = c0212c;
            }

            @Override // androidx.appcompat.widget.AbstractView$OnTouchListenerC0263u
            /* renamed from: b */
            public AbstractC0136p mo459b() {
                C0218e c0218e = C0212c.this.f1111y;
                if (c0218e == null) {
                    return null;
                }
                return c0218e.mo818c();
            }

            @Override // androidx.appcompat.widget.AbstractView$OnTouchListenerC0263u
            /* renamed from: c */
            public boolean mo460c() {
                C0212c.this.mo1655O();
                return true;
            }

            @Override // androidx.appcompat.widget.AbstractView$OnTouchListenerC0263u
            /* renamed from: d */
            public boolean mo1039d() {
                C0212c c0212c = C0212c.this;
                if (c0212c.f1093A != null) {
                    return false;
                }
                c0212c.mo1646F();
                return true;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0216d(Context context) {
            super(context, null, C0845a.f4236l);
            C0212c.this = r3;
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            C0237i0.m1265a(this, getContentDescription());
            setOnTouchListener(new C0217a(this, r3));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0148a
        /* renamed from: a */
        public boolean mo440a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0148a
        /* renamed from: b */
        public boolean mo441b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            C0212c.this.mo1655O();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i, int i2, int i3, int i4) {
            boolean frame = super.setFrame(i, i2, i3, i4);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int max = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                C0474a.m2572l(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    /* renamed from: androidx.appcompat.widget.c$e */
    /* loaded from: classes.dex */
    public class C0218e extends C0129l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0218e(Context context, C0116g c0116g, View view, boolean z) {
            super(context, c0116g, view, z, C0845a.f4237m);
            C0212c.this = r7;
            mo823h(8388613);
            mo825j(r7.f1095C);
        }

        @Override // androidx.appcompat.view.menu.C0129l
        /* renamed from: e */
        public void mo820e() {
            if (((AbstractC0105b) C0212c.this).f471c != null) {
                ((AbstractC0105b) C0212c.this).f471c.close();
            }
            C0212c.this.f1111y = null;
            super.mo820e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.c$f */
    /* loaded from: classes.dex */
    public class C0219f implements AbstractC0131m.AbstractC0132a {
        C0219f() {
            C0212c.this = r1;
        }

        @Override // androidx.appcompat.view.menu.AbstractC0131m.AbstractC0132a
        /* renamed from: b */
        public void mo339b(C0116g c0116g, boolean z) {
            if (c0116g instanceof SubMenuC0140r) {
                c0116g.mo608F().mo647e(false);
            }
            AbstractC0131m.AbstractC0132a mo548q = C0212c.this.mo548q();
            if (mo548q != null) {
                mo548q.mo339b(c0116g, z);
            }
        }

        @Override // androidx.appcompat.view.menu.AbstractC0131m.AbstractC0132a
        /* renamed from: c */
        public boolean mo340c(C0116g c0116g) {
            if (c0116g == ((AbstractC0105b) C0212c.this).f471c) {
                return false;
            }
            C0212c.this.f1096D = ((SubMenuC0140r) c0116g).getItem().getItemId();
            AbstractC0131m.AbstractC0132a mo548q = C0212c.this.mo548q();
            if (mo548q == null) {
                return false;
            }
            return mo548q.mo340c(c0116g);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    /* renamed from: androidx.appcompat.widget.c$g */
    /* loaded from: classes.dex */
    public static class C0220g implements Parcelable {
        public static final Parcelable.Creator<C0220g> CREATOR = new C0221a();

        /* renamed from: a */
        public int f1122a;

        /* renamed from: androidx.appcompat.widget.c$g$a */
        /* loaded from: classes.dex */
        class C0221a implements Parcelable.Creator<C0220g> {
            C0221a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0220g createFromParcel(Parcel parcel) {
                return new C0220g(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C0220g[] newArray(int i) {
                return new C0220g[i];
            }
        }

        C0220g() {
        }

        C0220g(Parcel parcel) {
            this.f1122a = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f1122a);
        }
    }

    public C0212c(Context context) {
        super(context, C0851g.f4368c, C0851g.f4367b);
    }

    /* renamed from: D */
    private View m1105D(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f477i;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof AbstractC0133n.AbstractC0134a) && ((AbstractC0133n.AbstractC0134a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: C */
    public boolean mo1644C() {
        return mo1646F() | mo1647G();
    }

    /* renamed from: E */
    public Drawable mo1645E() {
        C0216d c0216d = this.f1097k;
        if (c0216d != null) {
            return c0216d.getDrawable();
        }
        if (!this.f1099m) {
            return null;
        }
        return this.f1098l;
    }

    /* renamed from: F */
    public boolean mo1646F() {
        AbstractC0133n abstractC0133n;
        RunnableC0215c runnableC0215c = this.f1093A;
        if (runnableC0215c != null && (abstractC0133n = this.f477i) != null) {
            ((View) abstractC0133n).removeCallbacks(runnableC0215c);
            this.f1093A = null;
            return true;
        }
        C0218e c0218e = this.f1111y;
        if (c0218e == null) {
            return false;
        }
        c0218e.mo817b();
        return true;
    }

    /* renamed from: G */
    public boolean mo1647G() {
        C0213a c0213a = this.f1112z;
        if (c0213a != null) {
            c0213a.mo817b();
            return true;
        }
        return false;
    }

    /* renamed from: H */
    public boolean mo1648H() {
        return this.f1093A != null || mo1649I();
    }

    /* renamed from: I */
    public boolean mo1649I() {
        C0218e c0218e = this.f1111y;
        return c0218e != null && c0218e.mo819d();
    }

    /* renamed from: J */
    public void mo1650J(Configuration configuration) {
        if (!this.f1105s) {
            this.f1104r = C0875a.m4945b(this.f470b).mo5151d();
        }
        C0116g c0116g = this.f471c;
        if (c0116g != null) {
            c0116g.mo615M(true);
        }
    }

    /* renamed from: K */
    public void mo1651K(boolean z) {
        this.f1108v = z;
    }

    /* renamed from: L */
    public void mo1652L(ActionMenuView actionMenuView) {
        this.f477i = actionMenuView;
        actionMenuView.mo463b(this.f471c);
    }

    /* renamed from: M */
    public void mo1653M(Drawable drawable) {
        C0216d c0216d = this.f1097k;
        if (c0216d != null) {
            c0216d.setImageDrawable(drawable);
            return;
        }
        this.f1099m = true;
        this.f1098l = drawable;
    }

    /* renamed from: N */
    public void mo1654N(boolean z) {
        this.f1100n = z;
        this.f1101o = true;
    }

    /* renamed from: O */
    public boolean mo1655O() {
        C0116g c0116g;
        if (!this.f1100n || mo1649I() || (c0116g = this.f471c) == null || this.f477i == null || this.f1093A != null || c0116g.mo605B().isEmpty()) {
            return false;
        }
        RunnableC0215c runnableC0215c = new RunnableC0215c(new C0218e(this.f470b, this.f471c, this.f1097k, true));
        this.f1093A = runnableC0215c;
        ((View) this.f477i).post(runnableC0215c);
        return true;
    }

    @Override // p006b.p028g.p038l.AbstractC1071b.AbstractC1072a
    /* renamed from: a */
    public void mo1656a(boolean z) {
        if (z) {
            super.mo544l(null);
            return;
        }
        C0116g c0116g = this.f471c;
        if (c0116g == null) {
            return;
        }
        c0116g.mo647e(false);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0105b, androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: b */
    public void mo536b(C0116g c0116g, boolean z) {
        mo1644C();
        super.mo536b(c0116g, z);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0105b, androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: c */
    public void mo537c(boolean z) {
        super.mo537c(z);
        ((View) this.f477i).requestLayout();
        C0116g c0116g = this.f471c;
        boolean z2 = false;
        if (c0116g != null) {
            ArrayList<C0120i> mo674u = c0116g.mo674u();
            int size = mo674u.size();
            for (int i = 0; i < size; i++) {
                AbstractC1071b mo478b = mo674u.get(i).mo478b();
                if (mo478b != null) {
                    mo478b.mo5941i(this);
                }
            }
        }
        C0116g c0116g2 = this.f471c;
        ArrayList<C0120i> mo605B = c0116g2 != null ? c0116g2.mo605B() : null;
        if (this.f1100n && mo605B != null) {
            int size2 = mo605B.size();
            if (size2 == 1) {
                z2 = !mo605B.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z2 = true;
            }
        }
        C0216d c0216d = this.f1097k;
        if (z2) {
            if (c0216d == null) {
                this.f1097k = new C0216d(this.f469a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f1097k.getParent();
            if (viewGroup != this.f477i) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f1097k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f477i;
                actionMenuView.addView(this.f1097k, actionMenuView.mo985F());
            }
        } else if (c0216d != null) {
            ViewParent parent = c0216d.getParent();
            AbstractC0133n abstractC0133n = this.f477i;
            if (parent == abstractC0133n) {
                ((ViewGroup) abstractC0133n).removeView(this.f1097k);
            }
        }
        ((ActionMenuView) this.f477i).setOverflowReserved(this.f1100n);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: e */
    public boolean mo560e() {
        ArrayList<C0120i> arrayList;
        int i;
        int i2;
        int i3;
        int i4;
        C0212c c0212c = this;
        C0116g c0116g = c0212c.f471c;
        View view = null;
        int i5 = 0;
        if (c0116g != null) {
            arrayList = c0116g.mo609G();
            i = arrayList.size();
        } else {
            arrayList = null;
            i = 0;
        }
        int i6 = c0212c.f1104r;
        int i7 = c0212c.f1103q;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c0212c.f477i;
        boolean z = false;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < i; i10++) {
            C0120i c0120i = arrayList.get(i10);
            if (c0120i.mo714o()) {
                i8++;
            } else if (c0120i.mo713n()) {
                i9++;
            } else {
                z = true;
            }
            if (c0212c.f1108v && c0120i.isActionViewExpanded()) {
                i6 = 0;
            }
        }
        if (c0212c.f1100n && (z || i9 + i8 > i6)) {
            i6--;
        }
        int i11 = i6 - i8;
        SparseBooleanArray sparseBooleanArray = c0212c.f1110x;
        sparseBooleanArray.clear();
        if (c0212c.f1106t) {
            int i12 = c0212c.f1109w;
            i3 = i7 / i12;
            i2 = i12 + ((i7 % i12) / i3);
        } else {
            i2 = 0;
            i3 = 0;
        }
        int i13 = 0;
        int i14 = 0;
        while (i13 < i) {
            C0120i c0120i2 = arrayList.get(i13);
            if (c0120i2.mo714o()) {
                View mo549r = c0212c.mo549r(c0120i2, view, viewGroup);
                if (c0212c.f1106t) {
                    i3 -= ActionMenuView.m804L(mo549r, i2, i3, makeMeasureSpec, i5);
                } else {
                    mo549r.measure(makeMeasureSpec, makeMeasureSpec);
                }
                int measuredWidth = mo549r.getMeasuredWidth();
                i7 -= measuredWidth;
                if (i14 == 0) {
                    i14 = measuredWidth;
                }
                int groupId = c0120i2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                c0120i2.mo737u(true);
                i4 = i;
            } else if (c0120i2.mo713n()) {
                int groupId2 = c0120i2.getGroupId();
                boolean z2 = sparseBooleanArray.get(groupId2);
                boolean z3 = (i11 > 0 || z2) && i7 > 0 && (!c0212c.f1106t || i3 > 0);
                boolean z4 = z3;
                i4 = i;
                if (z3) {
                    View mo549r2 = c0212c.mo549r(c0120i2, null, viewGroup);
                    if (c0212c.f1106t) {
                        int m804L = ActionMenuView.m804L(mo549r2, i2, i3, makeMeasureSpec, 0);
                        i3 -= m804L;
                        if (m804L == 0) {
                            z4 = false;
                        }
                    } else {
                        mo549r2.measure(makeMeasureSpec, makeMeasureSpec);
                    }
                    boolean z5 = z4;
                    int measuredWidth2 = mo549r2.getMeasuredWidth();
                    i7 -= measuredWidth2;
                    if (i14 == 0) {
                        i14 = measuredWidth2;
                    }
                    z3 = z5 & (!c0212c.f1106t ? i7 + i14 > 0 : i7 >= 0);
                }
                if (z3 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z2) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i15 = 0; i15 < i13; i15++) {
                        C0120i c0120i3 = arrayList.get(i15);
                        if (c0120i3.getGroupId() == groupId2) {
                            if (c0120i3.mo711l()) {
                                i11++;
                            }
                            c0120i3.mo737u(false);
                        }
                    }
                }
                if (z3) {
                    i11--;
                }
                c0120i2.mo737u(z3);
            } else {
                i4 = i;
                c0120i2.mo737u(false);
                i13++;
                view = null;
                c0212c = this;
                i = i4;
                i5 = 0;
            }
            i13++;
            view = null;
            c0212c = this;
            i = i4;
            i5 = 0;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0105b, androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: i */
    public void mo542i(Context context, C0116g c0116g) {
        super.mo542i(context, c0116g);
        Resources resources = context.getResources();
        C0875a m4945b = C0875a.m4945b(context);
        if (!this.f1101o) {
            this.f1100n = m4945b.mo5155h();
        }
        if (!this.f1107u) {
            this.f1102p = m4945b.mo5150c();
        }
        if (!this.f1105s) {
            this.f1104r = m4945b.mo5151d();
        }
        int i = this.f1102p;
        if (this.f1100n) {
            if (this.f1097k == null) {
                C0216d c0216d = new C0216d(this.f469a);
                this.f1097k = c0216d;
                if (this.f1099m) {
                    c0216d.setImageDrawable(this.f1098l);
                    this.f1098l = null;
                    this.f1099m = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f1097k.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i -= this.f1097k.getMeasuredWidth();
        } else {
            this.f1097k = null;
        }
        this.f1103q = i;
        this.f1109w = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: j */
    public void mo561j(Parcelable parcelable) {
        int i;
        MenuItem findItem;
        if ((parcelable instanceof C0220g) && (i = ((C0220g) parcelable).f1122a) > 0 && (findItem = this.f471c.findItem(i)) != null) {
            mo544l((SubMenuC0140r) findItem.getSubMenu());
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0105b, androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: l */
    public boolean mo544l(SubMenuC0140r subMenuC0140r) {
        boolean z = false;
        if (!subMenuC0140r.hasVisibleItems()) {
            return false;
        }
        SubMenuC0140r subMenuC0140r2 = subMenuC0140r;
        while (subMenuC0140r2.mo860i0() != this.f471c) {
            subMenuC0140r2 = (SubMenuC0140r) subMenuC0140r2.mo860i0();
        }
        View m1105D = m1105D(subMenuC0140r2.getItem());
        if (m1105D == null) {
            return false;
        }
        this.f1096D = subMenuC0140r.getItem().getItemId();
        int size = subMenuC0140r.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            MenuItem item = subMenuC0140r.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
            i++;
        }
        C0213a c0213a = new C0213a(this.f470b, subMenuC0140r, m1105D);
        this.f1112z = c0213a;
        c0213a.mo822g(z);
        this.f1112z.mo826k();
        super.mo544l(subMenuC0140r);
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0131m
    /* renamed from: m */
    public Parcelable mo563m() {
        C0220g c0220g = new C0220g();
        c0220g.f1122a = this.f1096D;
        return c0220g;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0105b
    /* renamed from: n */
    public void mo545n(C0120i c0120i, AbstractC0133n.AbstractC0134a abstractC0134a) {
        abstractC0134a.mo443e(c0120i, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) abstractC0134a;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f477i);
        if (this.f1094B == null) {
            this.f1094B = new C0214b();
        }
        actionMenuItemView.setPopupCallback(this.f1094B);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0105b
    /* renamed from: p */
    public boolean mo547p(ViewGroup viewGroup, int i) {
        if (viewGroup.getChildAt(i) == this.f1097k) {
            return false;
        }
        return super.mo547p(viewGroup, i);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0105b
    /* renamed from: r */
    public View mo549r(C0120i c0120i, View view, ViewGroup viewGroup) {
        View actionView = c0120i.getActionView();
        if (actionView == null || c0120i.mo709j()) {
            actionView = super.mo549r(c0120i, view, viewGroup);
        }
        actionView.setVisibility(c0120i.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.mo1005o(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0105b
    /* renamed from: s */
    public AbstractC0133n mo550s(ViewGroup viewGroup) {
        AbstractC0133n abstractC0133n = this.f477i;
        AbstractC0133n mo550s = super.mo550s(viewGroup);
        if (abstractC0133n != mo550s) {
            ((ActionMenuView) mo550s).setPresenter(this);
        }
        return mo550s;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0105b
    /* renamed from: u */
    public boolean mo552u(int i, C0120i c0120i) {
        return c0120i.mo711l();
    }
}
