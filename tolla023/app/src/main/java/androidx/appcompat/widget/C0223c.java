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
import androidx.appcompat.view.menu.AbstractC0115b;
import androidx.appcompat.view.menu.AbstractC0141m;
import androidx.appcompat.view.menu.AbstractC0143n;
import androidx.appcompat.view.menu.AbstractC0146p;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C0126g;
import androidx.appcompat.view.menu.C0130i;
import androidx.appcompat.view.menu.C0139l;
import androidx.appcompat.view.menu.SubMenuC0150r;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.graphics.drawable.C0485a;
import java.util.ArrayList;
import p006b.p007a.C0871a;
import p006b.p007a.C0877g;
import p006b.p007a.p014o.C0901a;
import p006b.p028g.p038l.AbstractC1097b;

/* renamed from: androidx.appcompat.widget.c */
/* loaded from: classes.dex */
public class C0223c extends AbstractC0115b implements AbstractC1097b.AbstractC1098a {

    /* renamed from: A */
    RunnableC0226c f1093A;

    /* renamed from: B */
    private C0225b f1094B;

    /* renamed from: D */
    int f1096D;

    /* renamed from: k */
    C0227d f1097k;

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
    C0229e f1111y;

    /* renamed from: z */
    C0224a f1112z;

    /* renamed from: x */
    private final SparseBooleanArray f1110x = new SparseBooleanArray();

    /* renamed from: C */
    final C0230f f1095C = new C0230f();

    /* renamed from: androidx.appcompat.widget.c$a */
    /* loaded from: classes.dex */
    public class C0224a extends C0139l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0224a(Context context, SubMenuC0150r subMenuC0150r, View view) {
            super(context, subMenuC0150r, view, false, C0871a.f4228m);
            C0223c.this = r7;
            if (!((C0130i) subMenuC0150r.getItem()).m27166l()) {
                View view2 = r7.f1097k;
                m27139f(view2 == null ? (View) ((AbstractC0115b) r7).f477i : view2);
            }
            m27135j(r7.f1095C);
        }

        @Override // androidx.appcompat.view.menu.C0139l
        /* renamed from: e */
        public void mo26799e() {
            C0223c c0223c = C0223c.this;
            c0223c.f1112z = null;
            c0223c.f1096D = 0;
            super.mo26799e();
        }
    }

    /* renamed from: androidx.appcompat.widget.c$b */
    /* loaded from: classes.dex */
    private class C0225b extends ActionMenuItemView.AbstractC0113b {
        C0225b() {
            C0223c.this = r1;
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.AbstractC0113b
        /* renamed from: a */
        public AbstractC0146p mo26802a() {
            C0224a c0224a = C0223c.this.f1112z;
            if (c0224a != null) {
                return c0224a.m27141c();
            }
            return null;
        }
    }

    /* renamed from: androidx.appcompat.widget.c$c */
    /* loaded from: classes.dex */
    public class RunnableC0226c implements Runnable {

        /* renamed from: a */
        private C0229e f1115a;

        public RunnableC0226c(C0229e c0229e) {
            C0223c.this = r1;
            this.f1115a = c0229e;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((AbstractC0115b) C0223c.this).f471c != null) {
                ((AbstractC0115b) C0223c.this).f471c.m27203d();
            }
            View view = (View) ((AbstractC0115b) C0223c.this).f477i;
            if (view != null && view.getWindowToken() != null && this.f1115a.m27132m()) {
                C0223c.this.f1111y = this.f1115a;
            }
            C0223c.this.f1093A = null;
        }
    }

    /* renamed from: androidx.appcompat.widget.c$d */
    /* loaded from: classes.dex */
    public class C0227d extends AppCompatImageView implements ActionMenuView.AbstractC0158a {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.appcompat.widget.c$d$a */
        /* loaded from: classes.dex */
        public class C0228a extends AbstractView$OnTouchListenerC0274u {

            /* renamed from: j */
            final /* synthetic */ C0223c f1118j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0228a(View view, C0223c c0223c) {
                super(view);
                C0227d.this = r1;
                this.f1118j = c0223c;
            }

            @Override // androidx.appcompat.widget.AbstractView$OnTouchListenerC0274u
            /* renamed from: b */
            public AbstractC0146p mo26560b() {
                C0229e c0229e = C0223c.this.f1111y;
                if (c0229e == null) {
                    return null;
                }
                return c0229e.m27141c();
            }

            @Override // androidx.appcompat.widget.AbstractView$OnTouchListenerC0274u
            /* renamed from: c */
            public boolean mo26559c() {
                C0223c.this.m26813O();
                return true;
            }

            @Override // androidx.appcompat.widget.AbstractView$OnTouchListenerC0274u
            /* renamed from: d */
            public boolean mo26558d() {
                C0223c c0223c = C0223c.this;
                if (c0223c.f1093A != null) {
                    return false;
                }
                c0223c.m26822F();
                return true;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0227d(Context context) {
            super(context, null, C0871a.f4227l);
            C0223c.this = r3;
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            C0248i0.m26709a(this, getContentDescription());
            setOnTouchListener(new C0228a(this, r3));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0158a
        /* renamed from: a */
        public boolean mo26801a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0158a
        /* renamed from: b */
        public boolean mo26800b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            C0223c.this.m26813O();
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
                C0485a.m25578l(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    /* renamed from: androidx.appcompat.widget.c$e */
    /* loaded from: classes.dex */
    public class C0229e extends C0139l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0229e(Context context, C0126g c0126g, View view, boolean z) {
            super(context, c0126g, view, z, C0871a.f4228m);
            C0223c.this = r7;
            m27137h(8388613);
            m27135j(r7.f1095C);
        }

        @Override // androidx.appcompat.view.menu.C0139l
        /* renamed from: e */
        public void mo26799e() {
            if (((AbstractC0115b) C0223c.this).f471c != null) {
                ((AbstractC0115b) C0223c.this).f471c.close();
            }
            C0223c.this.f1111y = null;
            super.mo26799e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.c$f */
    /* loaded from: classes.dex */
    public class C0230f implements AbstractC0141m.AbstractC0142a {
        C0230f() {
            C0223c.this = r1;
        }

        @Override // androidx.appcompat.view.menu.AbstractC0141m.AbstractC0142a
        /* renamed from: b */
        public void mo26798b(C0126g c0126g, boolean z) {
            if (c0126g instanceof SubMenuC0150r) {
                c0126g.mo27120F().m27201e(false);
            }
            AbstractC0141m.AbstractC0142a m27253q = C0223c.this.m27253q();
            if (m27253q != null) {
                m27253q.mo26798b(c0126g, z);
            }
        }

        @Override // androidx.appcompat.view.menu.AbstractC0141m.AbstractC0142a
        /* renamed from: c */
        public boolean mo26797c(C0126g c0126g) {
            if (c0126g == ((AbstractC0115b) C0223c.this).f471c) {
                return false;
            }
            C0223c.this.f1096D = ((SubMenuC0150r) c0126g).getItem().getItemId();
            AbstractC0141m.AbstractC0142a m27253q = C0223c.this.m27253q();
            if (m27253q == null) {
                return false;
            }
            return m27253q.mo26797c(c0126g);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    /* renamed from: androidx.appcompat.widget.c$g */
    /* loaded from: classes.dex */
    public static class C0231g implements Parcelable {
        public static final Parcelable.Creator<C0231g> CREATOR = new C0232a();

        /* renamed from: a */
        public int f1122a;

        /* renamed from: androidx.appcompat.widget.c$g$a */
        /* loaded from: classes.dex */
        class C0232a implements Parcelable.Creator<C0231g> {
            C0232a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0231g createFromParcel(Parcel parcel) {
                return new C0231g(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public C0231g[] newArray(int i) {
                return new C0231g[i];
            }
        }

        C0231g() {
        }

        C0231g(Parcel parcel) {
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

    public C0223c(Context context) {
        super(context, C0877g.f4359c, C0877g.f4358b);
    }

    /* renamed from: D */
    private View m26824D(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f477i;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof AbstractC0143n.AbstractC0144a) && ((AbstractC0143n.AbstractC0144a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: C */
    public boolean m26825C() {
        return m26822F() | m26821G();
    }

    /* renamed from: E */
    public Drawable m26823E() {
        C0227d c0227d = this.f1097k;
        if (c0227d != null) {
            return c0227d.getDrawable();
        }
        if (!this.f1099m) {
            return null;
        }
        return this.f1098l;
    }

    /* renamed from: F */
    public boolean m26822F() {
        AbstractC0143n abstractC0143n;
        RunnableC0226c runnableC0226c = this.f1093A;
        if (runnableC0226c != null && (abstractC0143n = this.f477i) != null) {
            ((View) abstractC0143n).removeCallbacks(runnableC0226c);
            this.f1093A = null;
            return true;
        }
        C0229e c0229e = this.f1111y;
        if (c0229e == null) {
            return false;
        }
        c0229e.m27142b();
        return true;
    }

    /* renamed from: G */
    public boolean m26821G() {
        C0224a c0224a = this.f1112z;
        if (c0224a != null) {
            c0224a.m27142b();
            return true;
        }
        return false;
    }

    /* renamed from: H */
    public boolean m26820H() {
        return this.f1093A != null || m26819I();
    }

    /* renamed from: I */
    public boolean m26819I() {
        C0229e c0229e = this.f1111y;
        return c0229e != null && c0229e.m27140d();
    }

    /* renamed from: J */
    public void m26818J(Configuration configuration) {
        if (!this.f1105s) {
            this.f1104r = C0901a.m23715b(this.f470b).m23713d();
        }
        C0126g c0126g = this.f471c;
        if (c0126g != null) {
            c0126g.mo10255M(true);
        }
    }

    /* renamed from: K */
    public void m26817K(boolean z) {
        this.f1108v = z;
    }

    /* renamed from: L */
    public void m26816L(ActionMenuView actionMenuView) {
        this.f477i = actionMenuView;
        actionMenuView.mo10379b(this.f471c);
    }

    /* renamed from: M */
    public void m26815M(Drawable drawable) {
        C0227d c0227d = this.f1097k;
        if (c0227d != null) {
            c0227d.setImageDrawable(drawable);
            return;
        }
        this.f1099m = true;
        this.f1098l = drawable;
    }

    /* renamed from: N */
    public void m26814N(boolean z) {
        this.f1100n = z;
        this.f1101o = true;
    }

    /* renamed from: O */
    public boolean m26813O() {
        C0126g c0126g;
        if (!this.f1100n || m26819I() || (c0126g = this.f471c) == null || this.f477i == null || this.f1093A != null || c0126g.m27227B().isEmpty()) {
            return false;
        }
        RunnableC0226c runnableC0226c = new RunnableC0226c(new C0229e(this.f470b, this.f471c, this.f1097k, true));
        this.f1093A = runnableC0226c;
        ((View) this.f477i).post(runnableC0226c);
        return true;
    }

    @Override // p006b.p028g.p038l.AbstractC1097b.AbstractC1098a
    /* renamed from: a */
    public void mo22858a(boolean z) {
        if (z) {
            super.mo10285l(null);
            return;
        }
        C0126g c0126g = this.f471c;
        if (c0126g == null) {
            return;
        }
        c0126g.m27201e(false);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0115b, androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: b */
    public void mo10294b(C0126g c0126g, boolean z) {
        m26825C();
        super.mo10294b(c0126g, z);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0115b, androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: c */
    public void mo10293c(boolean z) {
        super.mo10293c(z);
        ((View) this.f477i).requestLayout();
        C0126g c0126g = this.f471c;
        boolean z2 = false;
        if (c0126g != null) {
            ArrayList<C0130i> m27184u = c0126g.m27184u();
            int size = m27184u.size();
            for (int i = 0; i < size; i++) {
                AbstractC1097b mo22994b = m27184u.get(i).mo22994b();
                if (mo22994b != null) {
                    mo22994b.m22861i(this);
                }
            }
        }
        C0126g c0126g2 = this.f471c;
        ArrayList<C0130i> m27227B = c0126g2 != null ? c0126g2.m27227B() : null;
        if (this.f1100n && m27227B != null) {
            int size2 = m27227B.size();
            if (size2 == 1) {
                z2 = !m27227B.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z2 = true;
            }
        }
        C0227d c0227d = this.f1097k;
        if (z2) {
            if (c0227d == null) {
                this.f1097k = new C0227d(this.f469a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f1097k.getParent();
            if (viewGroup != this.f477i) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f1097k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f477i;
                actionMenuView.addView(this.f1097k, actionMenuView.m27079F());
            }
        } else if (c0227d != null) {
            ViewParent parent = c0227d.getParent();
            AbstractC0143n abstractC0143n = this.f477i;
            if (parent == abstractC0143n) {
                ((ViewGroup) abstractC0143n).removeView(this.f1097k);
            }
        }
        ((ActionMenuView) this.f477i).setOverflowReserved(this.f1100n);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: e */
    public boolean mo10291e() {
        ArrayList<C0130i> arrayList;
        int i;
        int i2;
        int i3;
        int i4;
        C0223c c0223c = this;
        C0126g c0126g = c0223c.f471c;
        View view = null;
        int i5 = 0;
        if (c0126g != null) {
            arrayList = c0126g.m27223G();
            i = arrayList.size();
        } else {
            arrayList = null;
            i = 0;
        }
        int i6 = c0223c.f1104r;
        int i7 = c0223c.f1103q;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c0223c.f477i;
        boolean z = false;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < i; i10++) {
            C0130i c0130i = arrayList.get(i10);
            if (c0130i.m27163o()) {
                i8++;
            } else if (c0130i.m27164n()) {
                i9++;
            } else {
                z = true;
            }
            if (c0223c.f1108v && c0130i.isActionViewExpanded()) {
                i6 = 0;
            }
        }
        if (c0223c.f1100n && (z || i9 + i8 > i6)) {
            i6--;
        }
        int i11 = i6 - i8;
        SparseBooleanArray sparseBooleanArray = c0223c.f1110x;
        sparseBooleanArray.clear();
        if (c0223c.f1106t) {
            int i12 = c0223c.f1109w;
            i3 = i7 / i12;
            i2 = i12 + ((i7 % i12) / i3);
        } else {
            i2 = 0;
            i3 = 0;
        }
        int i13 = 0;
        int i14 = 0;
        while (i13 < i) {
            C0130i c0130i2 = arrayList.get(i13);
            if (c0130i2.m27163o()) {
                View mo26810r = c0223c.mo26810r(c0130i2, view, viewGroup);
                if (c0223c.f1106t) {
                    i3 -= ActionMenuView.m27073L(mo26810r, i2, i3, makeMeasureSpec, i5);
                } else {
                    mo26810r.measure(makeMeasureSpec, makeMeasureSpec);
                }
                int measuredWidth = mo26810r.getMeasuredWidth();
                i7 -= measuredWidth;
                if (i14 == 0) {
                    i14 = measuredWidth;
                }
                int groupId = c0130i2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                c0130i2.m27157u(true);
                i4 = i;
            } else if (c0130i2.m27164n()) {
                int groupId2 = c0130i2.getGroupId();
                boolean z2 = sparseBooleanArray.get(groupId2);
                boolean z3 = (i11 > 0 || z2) && i7 > 0 && (!c0223c.f1106t || i3 > 0);
                boolean z4 = z3;
                i4 = i;
                if (z3) {
                    View mo26810r2 = c0223c.mo26810r(c0130i2, null, viewGroup);
                    if (c0223c.f1106t) {
                        int m27073L = ActionMenuView.m27073L(mo26810r2, i2, i3, makeMeasureSpec, 0);
                        i3 -= m27073L;
                        if (m27073L == 0) {
                            z4 = false;
                        }
                    } else {
                        mo26810r2.measure(makeMeasureSpec, makeMeasureSpec);
                    }
                    boolean z5 = z4;
                    int measuredWidth2 = mo26810r2.getMeasuredWidth();
                    i7 -= measuredWidth2;
                    if (i14 == 0) {
                        i14 = measuredWidth2;
                    }
                    z3 = z5 & (!c0223c.f1106t ? i7 + i14 > 0 : i7 >= 0);
                }
                if (z3 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z2) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i15 = 0; i15 < i13; i15++) {
                        C0130i c0130i3 = arrayList.get(i15);
                        if (c0130i3.getGroupId() == groupId2) {
                            if (c0130i3.m27166l()) {
                                i11++;
                            }
                            c0130i3.m27157u(false);
                        }
                    }
                }
                if (z3) {
                    i11--;
                }
                c0130i2.m27157u(z3);
            } else {
                i4 = i;
                c0130i2.m27157u(false);
                i13++;
                view = null;
                c0223c = this;
                i = i4;
                i5 = 0;
            }
            i13++;
            view = null;
            c0223c = this;
            i = i4;
            i5 = 0;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0115b, androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: i */
    public void mo10288i(Context context, C0126g c0126g) {
        super.mo10288i(context, c0126g);
        Resources resources = context.getResources();
        C0901a m23715b = C0901a.m23715b(context);
        if (!this.f1101o) {
            this.f1100n = m23715b.m23709h();
        }
        if (!this.f1107u) {
            this.f1102p = m23715b.m23714c();
        }
        if (!this.f1105s) {
            this.f1104r = m23715b.m23713d();
        }
        int i = this.f1102p;
        if (this.f1100n) {
            if (this.f1097k == null) {
                C0227d c0227d = new C0227d(this.f469a);
                this.f1097k = c0227d;
                if (this.f1099m) {
                    c0227d.setImageDrawable(this.f1098l);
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

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: j */
    public void mo10287j(Parcelable parcelable) {
        int i;
        MenuItem findItem;
        if ((parcelable instanceof C0231g) && (i = ((C0231g) parcelable).f1122a) > 0 && (findItem = this.f471c.findItem(i)) != null) {
            mo10285l((SubMenuC0150r) findItem.getSubMenu());
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0115b, androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: l */
    public boolean mo10285l(SubMenuC0150r subMenuC0150r) {
        boolean z = false;
        if (!subMenuC0150r.hasVisibleItems()) {
            return false;
        }
        SubMenuC0150r subMenuC0150r2 = subMenuC0150r;
        while (subMenuC0150r2.m27113i0() != this.f471c) {
            subMenuC0150r2 = (SubMenuC0150r) subMenuC0150r2.m27113i0();
        }
        View m26824D = m26824D(subMenuC0150r2.getItem());
        if (m26824D == null) {
            return false;
        }
        this.f1096D = subMenuC0150r.getItem().getItemId();
        int size = subMenuC0150r.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            MenuItem item = subMenuC0150r.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
            i++;
        }
        C0224a c0224a = new C0224a(this.f470b, subMenuC0150r, m26824D);
        this.f1112z = c0224a;
        c0224a.m27138g(z);
        this.f1112z.m27134k();
        super.mo10285l(subMenuC0150r);
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0141m
    /* renamed from: m */
    public Parcelable mo10284m() {
        C0231g c0231g = new C0231g();
        c0231g.f1122a = this.f1096D;
        return c0231g;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0115b
    /* renamed from: n */
    public void mo26812n(C0130i c0130i, AbstractC0143n.AbstractC0144a abstractC0144a) {
        abstractC0144a.mo10380e(c0130i, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) abstractC0144a;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f477i);
        if (this.f1094B == null) {
            this.f1094B = new C0225b();
        }
        actionMenuItemView.setPopupCallback(this.f1094B);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0115b
    /* renamed from: p */
    public boolean mo26811p(ViewGroup viewGroup, int i) {
        if (viewGroup.getChildAt(i) == this.f1097k) {
            return false;
        }
        return super.mo26811p(viewGroup, i);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0115b
    /* renamed from: r */
    public View mo26810r(C0130i c0130i, View view, ViewGroup viewGroup) {
        View actionView = c0130i.getActionView();
        if (actionView == null || c0130i.m27168j()) {
            actionView = super.mo26810r(c0130i, view, viewGroup);
        }
        actionView.setVisibility(c0130i.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.mo27005o(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0115b
    /* renamed from: s */
    public AbstractC0143n mo26809s(ViewGroup viewGroup) {
        AbstractC0143n abstractC0143n = this.f477i;
        AbstractC0143n mo26809s = super.mo26809s(viewGroup);
        if (abstractC0143n != mo26809s) {
            ((ActionMenuView) mo26809s).setPresenter(this);
        }
        return mo26809s;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0115b
    /* renamed from: u */
    public boolean mo26808u(int i, C0130i c0130i) {
        return c0130i.m27166l();
    }
}
