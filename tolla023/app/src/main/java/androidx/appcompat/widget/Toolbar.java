package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AbstractC0061a;
import androidx.appcompat.view.menu.AbstractC0141m;
import androidx.appcompat.view.menu.C0126g;
import androidx.appcompat.view.menu.C0130i;
import androidx.appcompat.view.menu.SubMenuC0150r;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;
import java.util.List;
import p006b.p007a.C0871a;
import p006b.p007a.C0880j;
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p007a.p014o.AbstractC0904c;
import p006b.p007a.p014o.C0909g;
import p006b.p028g.p038l.C1109e;
import p006b.p028g.p038l.C1143h;
import p006b.p028g.p038l.C1158w;
import p006b.p042i.p043a.AbstractC1179a;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup {

    /* renamed from: A */
    private ColorStateList f997A;

    /* renamed from: B */
    private boolean f998B;

    /* renamed from: C */
    private boolean f999C;

    /* renamed from: D */
    private final ArrayList<View> f1000D;

    /* renamed from: G */
    private final ArrayList<View> f1001G;

    /* renamed from: H */
    private final int[] f1002H;

    /* renamed from: I */
    AbstractC0213f f1003I;

    /* renamed from: J */
    private final ActionMenuView.AbstractC0162e f1004J;

    /* renamed from: K */
    private C0244h0 f1005K;

    /* renamed from: L */
    private C0223c f1006L;

    /* renamed from: M */
    private C0211d f1007M;

    /* renamed from: N */
    private AbstractC0141m.AbstractC0142a f1008N;

    /* renamed from: O */
    private C0126g.AbstractC0127a f1009O;

    /* renamed from: P */
    private boolean f1010P;

    /* renamed from: Q */
    private final Runnable f1011Q;

    /* renamed from: a */
    private ActionMenuView f1012a;

    /* renamed from: b */
    private TextView f1013b;

    /* renamed from: c */
    private TextView f1014c;

    /* renamed from: d */
    private ImageButton f1015d;

    /* renamed from: e */
    private ImageView f1016e;

    /* renamed from: f */
    private Drawable f1017f;

    /* renamed from: g */
    private CharSequence f1018g;

    /* renamed from: h */
    ImageButton f1019h;

    /* renamed from: i */
    View f1020i;

    /* renamed from: j */
    private Context f1021j;

    /* renamed from: k */
    private int f1022k;

    /* renamed from: l */
    private int f1023l;

    /* renamed from: m */
    private int f1024m;

    /* renamed from: n */
    int f1025n;

    /* renamed from: o */
    private int f1026o;

    /* renamed from: p */
    private int f1027p;

    /* renamed from: q */
    private int f1028q;

    /* renamed from: r */
    private int f1029r;

    /* renamed from: s */
    private int f1030s;

    /* renamed from: t */
    private C0294z f1031t;

    /* renamed from: u */
    private int f1032u;

    /* renamed from: v */
    private int f1033v;

    /* renamed from: w */
    private int f1034w;

    /* renamed from: x */
    private CharSequence f1035x;

    /* renamed from: y */
    private CharSequence f1036y;

    /* renamed from: z */
    private ColorStateList f1037z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.Toolbar$a */
    /* loaded from: classes.dex */
    public class C0208a implements ActionMenuView.AbstractC0162e {
        C0208a() {
            Toolbar.this = r1;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.AbstractC0162e
        public boolean onMenuItemClick(MenuItem menuItem) {
            AbstractC0213f abstractC0213f = Toolbar.this.f1003I;
            if (abstractC0213f != null) {
                return abstractC0213f.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.widget.Toolbar$b */
    /* loaded from: classes.dex */
    public class RunnableC0209b implements Runnable {
        RunnableC0209b() {
            Toolbar.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.m26896O();
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$c */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0210c implements View.OnClickListener {
        View$OnClickListenerC0210c() {
            Toolbar.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.m26891e();
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$d */
    /* loaded from: classes.dex */
    public class C0211d implements AbstractC0141m {

        /* renamed from: a */
        C0126g f1041a;

        /* renamed from: b */
        C0130i f1042b;

        C0211d() {
            Toolbar.this = r1;
        }

        @Override // androidx.appcompat.view.menu.AbstractC0141m
        /* renamed from: b */
        public void mo10294b(C0126g c0126g, boolean z) {
        }

        @Override // androidx.appcompat.view.menu.AbstractC0141m
        /* renamed from: c */
        public void mo10293c(boolean z) {
            if (this.f1042b != null) {
                C0126g c0126g = this.f1041a;
                boolean z2 = false;
                if (c0126g != null) {
                    int size = c0126g.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        } else if (this.f1041a.getItem(i) == this.f1042b) {
                            z2 = true;
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                if (z2) {
                    return;
                }
                mo10290f(this.f1041a, this.f1042b);
            }
        }

        @Override // androidx.appcompat.view.menu.AbstractC0141m
        /* renamed from: d */
        public int mo10292d() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.AbstractC0141m
        /* renamed from: e */
        public boolean mo10291e() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.AbstractC0141m
        /* renamed from: f */
        public boolean mo10290f(C0126g c0126g, C0130i c0130i) {
            View view = Toolbar.this.f1020i;
            if (view instanceof AbstractC0904c) {
                ((AbstractC0904c) view).mo23704f();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f1020i);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f1019h);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f1020i = null;
            toolbar3.m26895a();
            this.f1042b = null;
            Toolbar.this.requestLayout();
            c0130i.m27160r(false);
            return true;
        }

        @Override // androidx.appcompat.view.menu.AbstractC0141m
        /* renamed from: g */
        public boolean mo10289g(C0126g c0126g, C0130i c0130i) {
            Toolbar.this.m26889g();
            ViewParent parent = Toolbar.this.f1019h.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f1019h);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f1019h);
            }
            Toolbar.this.f1020i = c0130i.getActionView();
            this.f1042b = c0130i;
            ViewParent parent2 = Toolbar.this.f1020i.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f1020i);
                }
                C0212e generateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                generateDefaultLayoutParams.f226a = 8388611 | (toolbar4.f1025n & 112);
                generateDefaultLayoutParams.f1044b = 2;
                toolbar4.f1020i.setLayoutParams(generateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f1020i);
            }
            Toolbar.this.m26904G();
            Toolbar.this.requestLayout();
            c0130i.m27160r(true);
            View view = Toolbar.this.f1020i;
            if (view instanceof AbstractC0904c) {
                ((AbstractC0904c) view).mo23705c();
            }
            return true;
        }

        @Override // androidx.appcompat.view.menu.AbstractC0141m
        /* renamed from: i */
        public void mo10288i(Context context, C0126g c0126g) {
            C0130i c0130i;
            C0126g c0126g2 = this.f1041a;
            if (c0126g2 != null && (c0130i = this.f1042b) != null) {
                c0126g2.mo27115f(c0130i);
            }
            this.f1041a = c0126g;
        }

        @Override // androidx.appcompat.view.menu.AbstractC0141m
        /* renamed from: j */
        public void mo10287j(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.AbstractC0141m
        /* renamed from: l */
        public boolean mo10285l(SubMenuC0150r subMenuC0150r) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.AbstractC0141m
        /* renamed from: m */
        public Parcelable mo10284m() {
            return null;
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$e */
    /* loaded from: classes.dex */
    public static class C0212e extends AbstractC0061a.C0062a {

        /* renamed from: b */
        int f1044b;

        public C0212e(int i, int i2) {
            super(i, i2);
            this.f1044b = 0;
            this.f226a = 8388627;
        }

        public C0212e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1044b = 0;
        }

        public C0212e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1044b = 0;
        }

        public C0212e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1044b = 0;
            m26864a(marginLayoutParams);
        }

        public C0212e(AbstractC0061a.C0062a c0062a) {
            super(c0062a);
            this.f1044b = 0;
        }

        public C0212e(C0212e c0212e) {
            super((AbstractC0061a.C0062a) c0212e);
            this.f1044b = 0;
            this.f1044b = c0212e.f1044b;
        }

        /* renamed from: a */
        void m26864a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$f */
    /* loaded from: classes.dex */
    public interface AbstractC0213f {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$g */
    /* loaded from: classes.dex */
    public static class C0214g extends AbstractC1179a {
        public static final Parcelable.Creator<C0214g> CREATOR = new C0215a();

        /* renamed from: c */
        int f1045c;

        /* renamed from: d */
        boolean f1046d;

        /* renamed from: androidx.appcompat.widget.Toolbar$g$a */
        /* loaded from: classes.dex */
        class C0215a implements Parcelable.ClassLoaderCreator<C0214g> {
            C0215a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0214g createFromParcel(Parcel parcel) {
                return new C0214g(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C0214g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0214g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C0214g[] newArray(int i) {
                return new C0214g[i];
            }
        }

        public C0214g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1045c = parcel.readInt();
            this.f1046d = parcel.readInt() != 0;
        }

        public C0214g(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // p006b.p042i.p043a.AbstractC1179a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f1045c);
            parcel.writeInt(this.f1046d ? 1 : 0);
        }
    }

    public Toolbar(Context context) {
        this(context, null);
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0871a.f4215P);
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1034w = 8388627;
        this.f1000D = new ArrayList<>();
        this.f1001G = new ArrayList<>();
        this.f1002H = new int[2];
        this.f1004J = new C0208a();
        this.f1011Q = new RunnableC0209b();
        Context context2 = getContext();
        int[] iArr = C0880j.f4593m3;
        C0242g0 m26735v = C0242g0.m26735v(context2, attributeSet, iArr, i, 0);
        C1158w.m22578l0(this, context, iArr, attributeSet, m26735v.m26739r(), i, 0);
        this.f1023l = m26735v.m26743n(C0880j.f4472O3, 0);
        this.f1024m = m26735v.m26743n(C0880j.f4427F3, 0);
        this.f1034w = m26735v.m26745l(C0880j.f4598n3, this.f1034w);
        this.f1025n = m26735v.m26745l(C0880j.f4603o3, 48);
        int m26752e = m26735v.m26752e(C0880j.f4442I3, 0);
        int i2 = C0880j.f4467N3;
        m26752e = m26735v.m26738s(i2) ? m26735v.m26752e(i2, m26752e) : m26752e;
        this.f1030s = m26752e;
        this.f1029r = m26752e;
        this.f1028q = m26752e;
        this.f1027p = m26752e;
        int m26752e2 = m26735v.m26752e(C0880j.f4457L3, -1);
        if (m26752e2 >= 0) {
            this.f1027p = m26752e2;
        }
        int m26752e3 = m26735v.m26752e(C0880j.f4452K3, -1);
        if (m26752e3 >= 0) {
            this.f1028q = m26752e3;
        }
        int m26752e4 = m26735v.m26752e(C0880j.f4462M3, -1);
        if (m26752e4 >= 0) {
            this.f1029r = m26752e4;
        }
        int m26752e5 = m26735v.m26752e(C0880j.f4447J3, -1);
        if (m26752e5 >= 0) {
            this.f1030s = m26752e5;
        }
        this.f1026o = m26735v.m26751f(C0880j.f4658z3, -1);
        int m26752e6 = m26735v.m26752e(C0880j.f4638v3, Integer.MIN_VALUE);
        int m26752e7 = m26735v.m26752e(C0880j.f4618r3, Integer.MIN_VALUE);
        int m26751f = m26735v.m26751f(C0880j.f4628t3, 0);
        int m26751f2 = m26735v.m26751f(C0880j.f4633u3, 0);
        m26886h();
        this.f1031t.m26476e(m26751f, m26751f2);
        if (m26752e6 != Integer.MIN_VALUE || m26752e7 != Integer.MIN_VALUE) {
            this.f1031t.m26474g(m26752e6, m26752e7);
        }
        this.f1032u = m26735v.m26752e(C0880j.f4643w3, Integer.MIN_VALUE);
        this.f1033v = m26735v.m26752e(C0880j.f4623s3, Integer.MIN_VALUE);
        this.f1017f = m26735v.m26750g(C0880j.f4613q3);
        this.f1018g = m26735v.m26741p(C0880j.f4608p3);
        CharSequence m26741p = m26735v.m26741p(C0880j.f4437H3);
        if (!TextUtils.isEmpty(m26741p)) {
            setTitle(m26741p);
        }
        CharSequence m26741p2 = m26735v.m26741p(C0880j.f4422E3);
        if (!TextUtils.isEmpty(m26741p2)) {
            setSubtitle(m26741p2);
        }
        this.f1021j = getContext();
        setPopupTheme(m26735v.m26743n(C0880j.f4417D3, 0));
        Drawable m26750g = m26735v.m26750g(C0880j.f4412C3);
        if (m26750g != null) {
            setNavigationIcon(m26750g);
        }
        CharSequence m26741p3 = m26735v.m26741p(C0880j.f4407B3);
        if (!TextUtils.isEmpty(m26741p3)) {
            m26872x1b45d479(m26741p3);
        }
        Drawable m26750g2 = m26735v.m26750g(C0880j.f4648x3);
        if (m26750g2 != null) {
            setLogo(m26750g2);
        }
        CharSequence m26741p4 = m26735v.m26741p(C0880j.f4653y3);
        if (!TextUtils.isEmpty(m26741p4)) {
            setLogoDescription(m26741p4);
        }
        int i3 = C0880j.f4477P3;
        if (m26735v.m26738s(i3)) {
            setTitleTextColor(m26735v.m26754c(i3));
        }
        int i4 = C0880j.f4432G3;
        if (m26735v.m26738s(i4)) {
            setSubtitleTextColor(m26735v.m26754c(i4));
        }
        int i5 = C0880j.f4402A3;
        if (m26735v.m26738s(i5)) {
            m26867x(m26735v.m26743n(i5, 0));
        }
        m26735v.m26734w();
    }

    /* renamed from: B */
    private int m26909B(View view, int i, int[] iArr, int i2) {
        C0212e c0212e = (C0212e) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) c0212e).leftMargin - iArr[0];
        int max = i + Math.max(0, i3);
        iArr[0] = Math.max(0, -i3);
        int m26877q = m26877q(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, m26877q, max + measuredWidth, view.getMeasuredHeight() + m26877q);
        return max + measuredWidth + ((ViewGroup.MarginLayoutParams) c0212e).rightMargin;
    }

    /* renamed from: C */
    private int m26908C(View view, int i, int[] iArr, int i2) {
        C0212e c0212e = (C0212e) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) c0212e).rightMargin - iArr[1];
        int max = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int m26877q = m26877q(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, m26877q, max, view.getMeasuredHeight() + m26877q);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) c0212e).leftMargin);
    }

    /* renamed from: D */
    private int m26907D(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i5) + Math.max(0, i6);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + max + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    /* renamed from: E */
    private void m26906E(View view, int i, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    /* renamed from: F */
    private void m26905F() {
        removeCallbacks(this.f1011Q);
        post(this.f1011Q);
    }

    /* renamed from: M */
    private boolean m26898M() {
        if (!this.f1010P) {
            return false;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (m26897N(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: N */
    private boolean m26897N(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* renamed from: b */
    private void m26894b(List<View> list, int i) {
        boolean z = C1158w.m22644B(this) == 1;
        int childCount = getChildCount();
        int m22842b = C1109e.m22842b(i, C1158w.m22644B(this));
        list.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                C0212e c0212e = (C0212e) childAt.getLayoutParams();
                if (c0212e.f1044b == 0 && m26897N(childAt) && m26878p(c0212e.f226a) == m22842b) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            C0212e c0212e2 = (C0212e) childAt2.getLayoutParams();
            if (c0212e2.f1044b == 0 && m26897N(childAt2) && m26878p(c0212e2.f226a) == m22842b) {
                list.add(childAt2);
            }
        }
    }

    /* renamed from: c */
    private void m26893c(View view, boolean z) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C0212e generateDefaultLayoutParams = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (C0212e) layoutParams;
        generateDefaultLayoutParams.f1044b = 1;
        if (!z || this.f1020i == null) {
            addView(view, generateDefaultLayoutParams);
            return;
        }
        view.setLayoutParams(generateDefaultLayoutParams);
        this.f1001G.add(view);
    }

    private MenuInflater getMenuInflater() {
        return new C0909g(getContext());
    }

    /* renamed from: h */
    private void m26886h() {
        if (this.f1031t == null) {
            this.f1031t = new C0294z();
        }
    }

    /* renamed from: i */
    private void m26885i() {
        if (this.f1016e == null) {
            this.f1016e = new AppCompatImageView(getContext());
        }
    }

    /* renamed from: j */
    private void m26884j() {
        m26883k();
        if (this.f1012a.m27071N() == null) {
            C0126g c0126g = (C0126g) this.f1012a.getMenu();
            if (this.f1007M == null) {
                this.f1007M = new C0211d();
            }
            this.f1012a.m27067xc7106781(true);
            c0126g.m27205c(this.f1007M, this.f1021j);
        }
    }

    /* renamed from: k */
    private void m26883k() {
        if (this.f1012a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f1012a = actionMenuView;
            actionMenuView.setPopupTheme(this.f1022k);
            this.f1012a.setOnMenuItemClickListener(this.f1004J);
            this.f1012a.m27070O(this.f1008N, this.f1009O);
            C0212e generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f226a = 8388613 | (this.f1025n & 112);
            this.f1012a.setLayoutParams(generateDefaultLayoutParams);
            m26893c(this.f1012a, false);
        }
    }

    /* renamed from: l */
    private void m26882l() {
        if (this.f1015d == null) {
            this.f1015d = new AppCompatImageButton(getContext(), null, C0871a.f4214O);
            C0212e generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f226a = 8388611 | (this.f1025n & 112);
            this.f1015d.setLayoutParams(generateDefaultLayoutParams);
        }
    }

    /* renamed from: p */
    private int m26878p(int i) {
        int m22644B = C1158w.m22644B(this);
        int m22842b = C1109e.m22842b(i, m22644B) & 7;
        return (m22842b == 1 || m22842b == 3 || m22842b == 5) ? m22842b : m22644B == 1 ? 5 : 3;
    }

    /* renamed from: q */
    private int m26877q(View view, int i) {
        C0212e c0212e = (C0212e) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int m26876r = m26876r(c0212e.f226a);
        if (m26876r != 48) {
            if (m26876r == 80) {
                return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c0212e).bottomMargin) - i2;
            }
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            int height = getHeight();
            int i3 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
            int i4 = ((ViewGroup.MarginLayoutParams) c0212e).topMargin;
            if (i3 < i4) {
                i3 = i4;
            } else {
                int i5 = (((height - paddingBottom) - measuredHeight) - i3) - paddingTop;
                int i6 = ((ViewGroup.MarginLayoutParams) c0212e).bottomMargin;
                if (i5 < i6) {
                    i3 = Math.max(0, i3 - (i6 - i5));
                }
            }
            return paddingTop + i3;
        }
        return getPaddingTop() - i2;
    }

    /* renamed from: r */
    private int m26876r(int i) {
        int i2 = i & 112;
        return (i2 == 16 || i2 == 48 || i2 == 80) ? i2 : this.f1034w & 112;
    }

    /* renamed from: s */
    private int m26875s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return C1143h.m22696b(marginLayoutParams) + C1143h.m22697a(marginLayoutParams);
    }

    /* renamed from: t */
    private int m26871t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: u */
    private int m26870u(List<View> list, int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int size = list.size();
        int i3 = 0;
        int i4 = 0;
        while (i3 < size) {
            View view = list.get(i3);
            C0212e c0212e = (C0212e) view.getLayoutParams();
            int i5 = ((ViewGroup.MarginLayoutParams) c0212e).leftMargin - i;
            int i6 = ((ViewGroup.MarginLayoutParams) c0212e).rightMargin - i2;
            int max = Math.max(0, i5);
            int max2 = Math.max(0, i6);
            int max3 = Math.max(0, -i5);
            int max4 = Math.max(0, -i6);
            i4 += max + view.getMeasuredWidth() + max2;
            i3++;
            i2 = max4;
            i = max3;
        }
        return i4;
    }

    /* renamed from: y */
    private boolean m26866y(View view) {
        return view.getParent() == this || this.f1001G.contains(view);
    }

    /* renamed from: A */
    public boolean m26910A() {
        ActionMenuView actionMenuView = this.f1012a;
        return actionMenuView != null && actionMenuView.m27075J();
    }

    /* renamed from: G */
    void m26904G() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((C0212e) childAt.getLayoutParams()).f1044b != 2 && childAt != this.f1012a) {
                removeViewAt(childCount);
                this.f1001G.add(childAt);
            }
        }
    }

    /* renamed from: H */
    public void m26903H(int i, int i2) {
        m26886h();
        this.f1031t.m26474g(i, i2);
    }

    /* renamed from: I */
    public void m26902I(C0126g c0126g, C0223c c0223c) {
        if (c0126g == null && this.f1012a == null) {
            return;
        }
        m26883k();
        C0126g m27071N = this.f1012a.m27071N();
        if (m27071N == c0126g) {
            return;
        }
        if (m27071N != null) {
            m27071N.m27217Q(this.f1006L);
            m27071N.m27217Q(this.f1007M);
        }
        if (this.f1007M == null) {
            this.f1007M = new C0211d();
        }
        c0223c.m26817K(true);
        if (c0126g != null) {
            c0126g.m27205c(c0223c, this.f1021j);
            c0126g.m27205c(this.f1007M, this.f1021j);
        } else {
            c0223c.mo10288i(this.f1021j, null);
            this.f1007M.mo10288i(this.f1021j, null);
            c0223c.mo10293c(true);
            this.f1007M.mo10293c(true);
        }
        this.f1012a.setPopupTheme(this.f1022k);
        this.f1012a.setPresenter(c0223c);
        this.f1006L = c0223c;
    }

    /* renamed from: J */
    public void m26901J(AbstractC0141m.AbstractC0142a abstractC0142a, C0126g.AbstractC0127a abstractC0127a) {
        this.f1008N = abstractC0142a;
        this.f1009O = abstractC0127a;
        ActionMenuView actionMenuView = this.f1012a;
        if (actionMenuView != null) {
            actionMenuView.m27070O(abstractC0142a, abstractC0127a);
        }
    }

    /* renamed from: K */
    public void m26900K(Context context, int i) {
        this.f1024m = i;
        TextView textView = this.f1014c;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    /* renamed from: L */
    public void m26899L(Context context, int i) {
        this.f1023l = i;
        TextView textView = this.f1013b;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    /* renamed from: O */
    public boolean m26896O() {
        ActionMenuView actionMenuView = this.f1012a;
        return actionMenuView != null && actionMenuView.m27069P();
    }

    /* renamed from: a */
    void m26895a() {
        for (int size = this.f1001G.size() - 1; size >= 0; size--) {
            addView(this.f1001G.get(size));
        }
        this.f1001G.clear();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C0212e);
    }

    /* renamed from: d */
    public boolean m26892d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f1012a) != null && actionMenuView.m27074K();
    }

    /* renamed from: e */
    public void m26891e() {
        C0211d c0211d = this.f1007M;
        C0130i c0130i = c0211d == null ? null : c0211d.f1042b;
        if (c0130i != null) {
            c0130i.collapseActionView();
        }
    }

    /* renamed from: f */
    public void m26890f() {
        ActionMenuView actionMenuView = this.f1012a;
        if (actionMenuView != null) {
            actionMenuView.m27083B();
        }
    }

    /* renamed from: g */
    void m26889g() {
        if (this.f1019h == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), null, C0871a.f4214O);
            this.f1019h = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.f1017f);
            this.f1019h.setContentDescription(this.f1018g);
            C0212e generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f226a = 8388611 | (this.f1025n & 112);
            generateDefaultLayoutParams.f1044b = 2;
            this.f1019h.setLayoutParams(generateDefaultLayoutParams);
            this.f1019h.setOnClickListener(new View$OnClickListenerC0210c());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f1019h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f1019h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C0294z c0294z = this.f1031t;
        if (c0294z != null) {
            return c0294z.m26480a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.f1033v;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C0294z c0294z = this.f1031t;
        if (c0294z != null) {
            return c0294z.m26479b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        C0294z c0294z = this.f1031t;
        if (c0294z != null) {
            return c0294z.m26478c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        C0294z c0294z = this.f1031t;
        if (c0294z != null) {
            return c0294z.m26477d();
        }
        return 0;
    }

    /* renamed from: getContentInsetStartWithNavigation */
    public int m26888xeecddf82() {
        int i = this.f1032u;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        C0126g m27071N;
        ActionMenuView actionMenuView = this.f1012a;
        return actionMenuView != null && (m27071N = actionMenuView.m27071N()) != null && m27071N.hasVisibleItems() ? Math.max(getContentInsetEnd(), Math.max(this.f1033v, 0)) : getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        return C1158w.m22644B(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return C1158w.m22644B(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f1032u, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f1016e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f1016e;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m26884j();
        return this.f1012a.getMenu();
    }

    /* renamed from: getNavigationContentDescription */
    public CharSequence m26887x205c716d() {
        ImageButton imageButton = this.f1015d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f1015d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    C0223c getOuterActionMenuPresenter() {
        return this.f1006L;
    }

    public Drawable getOverflowIcon() {
        m26884j();
        return this.f1012a.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f1021j;
    }

    public int getPopupTheme() {
        return this.f1022k;
    }

    public CharSequence getSubtitle() {
        return this.f1036y;
    }

    final TextView getSubtitleTextView() {
        return this.f1014c;
    }

    public CharSequence getTitle() {
        return this.f1035x;
    }

    public int getTitleMarginBottom() {
        return this.f1030s;
    }

    public int getTitleMarginEnd() {
        return this.f1028q;
    }

    public int getTitleMarginStart() {
        return this.f1027p;
    }

    public int getTitleMarginTop() {
        return this.f1029r;
    }

    final TextView getTitleTextView() {
        return this.f1013b;
    }

    public AbstractC0267q getWrapper() {
        if (this.f1005K == null) {
            this.f1005K = new C0244h0(this, true);
        }
        return this.f1005K;
    }

    @Override // android.view.ViewGroup
    /* renamed from: m */
    public C0212e generateDefaultLayoutParams() {
        return new C0212e(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: n */
    public C0212e generateLayoutParams(AttributeSet attributeSet) {
        return new C0212e(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* renamed from: o */
    public C0212e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0212e ? new C0212e((C0212e) layoutParams) : layoutParams instanceof AbstractC0061a.C0062a ? new C0212e((AbstractC0061a.C0062a) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0212e((ViewGroup.MarginLayoutParams) layoutParams) : new C0212e(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f1011Q);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f999C = false;
        }
        if (!this.f999C) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f999C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f999C = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0295 A[LOOP:0: B:46:0x0293->B:47:0x0295, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02b7 A[LOOP:1: B:50:0x02b5->B:51:0x02b7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02f0 A[LOOP:2: B:59:0x02ee->B:60:0x02f0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x021d  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        boolean m26897N;
        boolean m26897N2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int paddingTop;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int size;
        int i20;
        int size2;
        int i21;
        int i22;
        int size3;
        boolean z2 = C1158w.m22644B(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i23 = width - paddingRight;
        int[] iArr = this.f1002H;
        iArr[1] = 0;
        iArr[0] = 0;
        int m22642C = C1158w.m22642C(this);
        int min = m22642C >= 0 ? Math.min(m22642C, i4 - i2) : 0;
        if (m26897N(this.f1015d)) {
            ImageButton imageButton = this.f1015d;
            if (z2) {
                i6 = m26908C(imageButton, i23, iArr, min);
                i5 = paddingLeft;
                if (m26897N(this.f1019h)) {
                    ImageButton imageButton2 = this.f1019h;
                    if (z2) {
                        i6 = m26908C(imageButton2, i6, iArr, min);
                    } else {
                        i5 = m26909B(imageButton2, i5, iArr, min);
                    }
                }
                if (m26897N(this.f1012a)) {
                    ActionMenuView actionMenuView = this.f1012a;
                    if (z2) {
                        i5 = m26909B(actionMenuView, i5, iArr, min);
                    } else {
                        i6 = m26908C(actionMenuView, i6, iArr, min);
                    }
                }
                int currentContentInsetLeft = getCurrentContentInsetLeft();
                int currentContentInsetRight = getCurrentContentInsetRight();
                iArr[0] = Math.max(0, currentContentInsetLeft - i5);
                iArr[1] = Math.max(0, currentContentInsetRight - (i23 - i6));
                int max = Math.max(i5, currentContentInsetLeft);
                int min2 = Math.min(i6, i23 - currentContentInsetRight);
                if (m26897N(this.f1020i)) {
                    View view = this.f1020i;
                    if (z2) {
                        min2 = m26908C(view, min2, iArr, min);
                    } else {
                        max = m26909B(view, max, iArr, min);
                    }
                }
                if (m26897N(this.f1016e)) {
                    ImageView imageView = this.f1016e;
                    if (z2) {
                        min2 = m26908C(imageView, min2, iArr, min);
                    } else {
                        max = m26909B(imageView, max, iArr, min);
                    }
                }
                m26897N = m26897N(this.f1013b);
                m26897N2 = m26897N(this.f1014c);
                if (!m26897N) {
                    C0212e c0212e = (C0212e) this.f1013b.getLayoutParams();
                    i7 = paddingRight;
                    i8 = ((ViewGroup.MarginLayoutParams) c0212e).topMargin + this.f1013b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0212e).bottomMargin + 0;
                } else {
                    i7 = paddingRight;
                    i8 = 0;
                }
                if (!m26897N2) {
                    C0212e c0212e2 = (C0212e) this.f1014c.getLayoutParams();
                    i9 = width;
                    i8 += ((ViewGroup.MarginLayoutParams) c0212e2).topMargin + this.f1014c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0212e2).bottomMargin;
                } else {
                    i9 = width;
                }
                if (!m26897N || m26897N2) {
                    TextView textView = !m26897N ? this.f1013b : this.f1014c;
                    TextView textView2 = !m26897N2 ? this.f1014c : this.f1013b;
                    C0212e c0212e3 = (C0212e) textView.getLayoutParams();
                    C0212e c0212e4 = (C0212e) textView2.getLayoutParams();
                    boolean z3 = (!m26897N && this.f1013b.getMeasuredWidth() > 0) || (m26897N2 && this.f1014c.getMeasuredWidth() > 0);
                    i10 = this.f1034w & 112;
                    i11 = paddingLeft;
                    if (i10 != 48) {
                        i12 = max;
                        i13 = min;
                        paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0212e3).topMargin + this.f1029r;
                    } else if (i10 != 80) {
                        int i24 = (((height - paddingTop2) - paddingBottom) - i8) / 2;
                        int i25 = ((ViewGroup.MarginLayoutParams) c0212e3).topMargin;
                        i13 = min;
                        int i26 = this.f1029r;
                        i12 = max;
                        if (i24 < i25 + i26) {
                            i24 = i25 + i26;
                        } else {
                            int i27 = (((height - paddingBottom) - i8) - i24) - paddingTop2;
                            int i28 = ((ViewGroup.MarginLayoutParams) c0212e3).bottomMargin;
                            int i29 = this.f1030s;
                            if (i27 < i28 + i29) {
                                i24 = Math.max(0, i24 - ((((ViewGroup.MarginLayoutParams) c0212e4).bottomMargin + i29) - i27));
                            }
                        }
                        paddingTop = paddingTop2 + i24;
                    } else {
                        i12 = max;
                        i13 = min;
                        paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c0212e4).bottomMargin) - this.f1030s) - i8;
                    }
                    if (z2) {
                        if (z3) {
                            i15 = this.f1027p;
                            i14 = 0;
                        } else {
                            i14 = 0;
                            i15 = 0;
                        }
                        int i30 = i15 - iArr[i14];
                        max = i12 + Math.max(i14, i30);
                        iArr[i14] = Math.max(i14, -i30);
                        if (m26897N) {
                            int measuredWidth = this.f1013b.getMeasuredWidth() + max;
                            int measuredHeight = this.f1013b.getMeasuredHeight() + paddingTop;
                            this.f1013b.layout(max, paddingTop, measuredWidth, measuredHeight);
                            i16 = measuredWidth + this.f1028q;
                            paddingTop = measuredHeight + ((ViewGroup.MarginLayoutParams) ((C0212e) this.f1013b.getLayoutParams())).bottomMargin;
                        } else {
                            i16 = max;
                        }
                        if (m26897N2) {
                            int i31 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0212e) this.f1014c.getLayoutParams())).topMargin;
                            int measuredWidth2 = this.f1014c.getMeasuredWidth() + max;
                            this.f1014c.layout(max, i31, measuredWidth2, this.f1014c.getMeasuredHeight() + i31);
                            i17 = measuredWidth2 + this.f1028q;
                        } else {
                            i17 = max;
                        }
                        if (z3) {
                            max = Math.max(i16, i17);
                        }
                        m26894b(this.f1000D, 3);
                        size = this.f1000D.size();
                        for (i20 = 0; i20 < size; i20++) {
                            max = m26909B(this.f1000D.get(i20), max, iArr, i13);
                        }
                        int i32 = i13;
                        m26894b(this.f1000D, 5);
                        size2 = this.f1000D.size();
                        for (i21 = 0; i21 < size2; i21++) {
                            min2 = m26908C(this.f1000D.get(i21), min2, iArr, i32);
                        }
                        m26894b(this.f1000D, 1);
                        int m26870u = m26870u(this.f1000D, iArr);
                        i22 = (i11 + (((i9 - i11) - i7) / 2)) - (m26870u / 2);
                        int i33 = m26870u + i22;
                        if (i22 >= max) {
                            max = i33 > min2 ? i22 - (i33 - min2) : i22;
                        }
                        size3 = this.f1000D.size();
                        while (i14 < size3) {
                            max = m26909B(this.f1000D.get(i14), max, iArr, i32);
                            i14++;
                        }
                        this.f1000D.clear();
                        return;
                    }
                    int i34 = (z3 ? this.f1027p : 0) - iArr[1];
                    min2 -= Math.max(0, i34);
                    iArr[1] = Math.max(0, -i34);
                    if (m26897N) {
                        int measuredWidth3 = min2 - this.f1013b.getMeasuredWidth();
                        int measuredHeight2 = this.f1013b.getMeasuredHeight() + paddingTop;
                        this.f1013b.layout(measuredWidth3, paddingTop, min2, measuredHeight2);
                        i18 = measuredWidth3 - this.f1028q;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) ((C0212e) this.f1013b.getLayoutParams())).bottomMargin;
                    } else {
                        i18 = min2;
                    }
                    if (m26897N2) {
                        int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0212e) this.f1014c.getLayoutParams())).topMargin;
                        this.f1014c.layout(min2 - this.f1014c.getMeasuredWidth(), i35, min2, this.f1014c.getMeasuredHeight() + i35);
                        i19 = min2 - this.f1028q;
                    } else {
                        i19 = min2;
                    }
                    if (z3) {
                        min2 = Math.min(i18, i19);
                    }
                    max = i12;
                } else {
                    i11 = paddingLeft;
                    i13 = min;
                }
                i14 = 0;
                m26894b(this.f1000D, 3);
                size = this.f1000D.size();
                while (i20 < size) {
                }
                int i322 = i13;
                m26894b(this.f1000D, 5);
                size2 = this.f1000D.size();
                while (i21 < size2) {
                }
                m26894b(this.f1000D, 1);
                int m26870u2 = m26870u(this.f1000D, iArr);
                i22 = (i11 + (((i9 - i11) - i7) / 2)) - (m26870u2 / 2);
                int i332 = m26870u2 + i22;
                if (i22 >= max) {
                }
                size3 = this.f1000D.size();
                while (i14 < size3) {
                }
                this.f1000D.clear();
                return;
            }
            i5 = m26909B(imageButton, paddingLeft, iArr, min);
        } else {
            i5 = paddingLeft;
        }
        i6 = i23;
        if (m26897N(this.f1019h)) {
        }
        if (m26897N(this.f1012a)) {
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - i5);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i23 - i6));
        int max2 = Math.max(i5, currentContentInsetLeft2);
        int min22 = Math.min(i6, i23 - currentContentInsetRight2);
        if (m26897N(this.f1020i)) {
        }
        if (m26897N(this.f1016e)) {
        }
        m26897N = m26897N(this.f1013b);
        m26897N2 = m26897N(this.f1014c);
        if (!m26897N) {
        }
        if (!m26897N2) {
        }
        if (!m26897N) {
        }
        if (!m26897N) {
        }
        if (!m26897N2) {
        }
        C0212e c0212e32 = (C0212e) textView.getLayoutParams();
        C0212e c0212e42 = (C0212e) textView2.getLayoutParams();
        if (!m26897N) {
        }
        i10 = this.f1034w & 112;
        i11 = paddingLeft;
        if (i10 != 48) {
        }
        if (z2) {
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        char c;
        char c2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int[] iArr = this.f1002H;
        int i10 = 0;
        if (C0258m0.m26677b(this)) {
            c = 1;
            c2 = 0;
        } else {
            c = 0;
            c2 = 1;
        }
        if (m26897N(this.f1015d)) {
            m26906E(this.f1015d, i, 0, i2, 0, this.f1026o);
            i3 = this.f1015d.getMeasuredWidth() + m26875s(this.f1015d);
            i4 = Math.max(0, this.f1015d.getMeasuredHeight() + m26871t(this.f1015d));
            i5 = View.combineMeasuredStates(0, this.f1015d.getMeasuredState());
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        if (m26897N(this.f1019h)) {
            m26906E(this.f1019h, i, 0, i2, 0, this.f1026o);
            i3 = this.f1019h.getMeasuredWidth() + m26875s(this.f1019h);
            i4 = Math.max(i4, this.f1019h.getMeasuredHeight() + m26871t(this.f1019h));
            i5 = View.combineMeasuredStates(i5, this.f1019h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = 0 + Math.max(currentContentInsetStart, i3);
        iArr[c] = Math.max(0, currentContentInsetStart - i3);
        if (m26897N(this.f1012a)) {
            m26906E(this.f1012a, i, max, i2, 0, this.f1026o);
            i6 = this.f1012a.getMeasuredWidth() + m26875s(this.f1012a);
            i4 = Math.max(i4, this.f1012a.getMeasuredHeight() + m26871t(this.f1012a));
            i5 = View.combineMeasuredStates(i5, this.f1012a.getMeasuredState());
        } else {
            i6 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max2 = max + Math.max(currentContentInsetEnd, i6);
        iArr[c2] = Math.max(0, currentContentInsetEnd - i6);
        if (m26897N(this.f1020i)) {
            max2 += m26907D(this.f1020i, i, max2, i2, 0, iArr);
            i4 = Math.max(i4, this.f1020i.getMeasuredHeight() + m26871t(this.f1020i));
            i5 = View.combineMeasuredStates(i5, this.f1020i.getMeasuredState());
        }
        if (m26897N(this.f1016e)) {
            max2 += m26907D(this.f1016e, i, max2, i2, 0, iArr);
            i4 = Math.max(i4, this.f1016e.getMeasuredHeight() + m26871t(this.f1016e));
            i5 = View.combineMeasuredStates(i5, this.f1016e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (((C0212e) childAt.getLayoutParams()).f1044b == 0 && m26897N(childAt)) {
                max2 += m26907D(childAt, i, max2, i2, 0, iArr);
                i4 = Math.max(i4, childAt.getMeasuredHeight() + m26871t(childAt));
                i5 = View.combineMeasuredStates(i5, childAt.getMeasuredState());
            }
        }
        int i12 = this.f1029r + this.f1030s;
        int i13 = this.f1027p + this.f1028q;
        if (m26897N(this.f1013b)) {
            m26907D(this.f1013b, i, max2 + i13, i2, i12, iArr);
            int measuredWidth = this.f1013b.getMeasuredWidth() + m26875s(this.f1013b);
            i9 = this.f1013b.getMeasuredHeight() + m26871t(this.f1013b);
            i7 = View.combineMeasuredStates(i5, this.f1013b.getMeasuredState());
            i8 = measuredWidth;
        } else {
            i7 = i5;
            i8 = 0;
            i9 = 0;
        }
        if (m26897N(this.f1014c)) {
            i8 = Math.max(i8, m26907D(this.f1014c, i, max2 + i13, i2, i9 + i12, iArr));
            i9 += this.f1014c.getMeasuredHeight() + m26871t(this.f1014c);
            i7 = View.combineMeasuredStates(i7, this.f1014c.getMeasuredState());
        }
        int max3 = Math.max(i4, i9);
        int paddingLeft = max2 + i8 + getPaddingLeft() + getPaddingRight();
        int paddingTop = max3 + getPaddingTop() + getPaddingBottom();
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, (-16777216) & i7);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, i7 << 16);
        if (!m26898M()) {
            i10 = resolveSizeAndState2;
        }
        setMeasuredDimension(resolveSizeAndState, i10);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof C0214g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0214g c0214g = (C0214g) parcelable;
        super.onRestoreInstanceState(c0214g.m22495n());
        ActionMenuView actionMenuView = this.f1012a;
        C0126g m27071N = actionMenuView != null ? actionMenuView.m27071N() : null;
        int i = c0214g.f1045c;
        if (i != 0 && this.f1007M != null && m27071N != null && (findItem = m27071N.findItem(i)) != null) {
            findItem.expandActionView();
        }
        if (!c0214g.f1046d) {
            return;
        }
        m26905F();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        if (Build.VERSION.SDK_INT >= 17) {
            super.onRtlPropertiesChanged(i);
        }
        m26886h();
        C0294z c0294z = this.f1031t;
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        c0294z.m26475f(z);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0130i c0130i;
        C0214g c0214g = new C0214g(super.onSaveInstanceState());
        C0211d c0211d = this.f1007M;
        if (c0211d != null && (c0130i = c0211d.f1042b) != null) {
            c0214g.f1045c = c0130i.getItemId();
        }
        c0214g.f1046d = m26910A();
        return c0214g;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f998B = false;
        }
        if (!this.f998B) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f998B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f998B = false;
        }
        return true;
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m26889g();
        }
        ImageButton imageButton = this.f1019h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(C0881a.m23785d(getContext(), i));
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            m26889g();
            this.f1019h.setImageDrawable(drawable);
            return;
        }
        ImageButton imageButton = this.f1019h;
        if (imageButton == null) {
            return;
        }
        imageButton.setImageDrawable(this.f1017f);
    }

    public void setCollapsible(boolean z) {
        this.f1010P = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f1033v) {
            this.f1033v = i;
            if (getNavigationIcon() == null) {
                return;
            }
            requestLayout();
        }
    }

    /* renamed from: setContentInsetStartWithNavigation */
    public void m26874xcc4b10f6(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f1032u) {
            this.f1032u = i;
            if (getNavigationIcon() == null) {
                return;
            }
            requestLayout();
        }
    }

    public void setLogo(int i) {
        setLogo(C0881a.m23785d(getContext(), i));
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            m26885i();
            if (!m26866y(this.f1016e)) {
                m26893c(this.f1016e, true);
            }
        } else {
            ImageView imageView = this.f1016e;
            if (imageView != null && m26866y(imageView)) {
                removeView(this.f1016e);
                this.f1001G.remove(this.f1016e);
            }
        }
        ImageView imageView2 = this.f1016e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m26885i();
        }
        ImageView imageView = this.f1016e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    /* renamed from: setNavigationContentDescription */
    public void m26873x1b45d479(int i) {
        m26872x1b45d479(i != 0 ? getContext().getText(i) : null);
    }

    /* renamed from: setNavigationContentDescription */
    public void m26872x1b45d479(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m26882l();
        }
        ImageButton imageButton = this.f1015d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(C0881a.m23785d(getContext(), i));
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m26882l();
            if (!m26866y(this.f1015d)) {
                m26893c(this.f1015d, true);
            }
        } else {
            ImageButton imageButton = this.f1015d;
            if (imageButton != null && m26866y(imageButton)) {
                removeView(this.f1015d);
                this.f1001G.remove(this.f1015d);
            }
        }
        ImageButton imageButton2 = this.f1015d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m26882l();
        this.f1015d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(AbstractC0213f abstractC0213f) {
        this.f1003I = abstractC0213f;
    }

    public void setOverflowIcon(Drawable drawable) {
        m26884j();
        this.f1012a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.f1022k != i) {
            this.f1022k = i;
            if (i == 0) {
                this.f1021j = getContext();
            } else {
                this.f1021j = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f1014c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f1014c = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f1014c.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f1024m;
                if (i != 0) {
                    this.f1014c.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f997A;
                if (colorStateList != null) {
                    this.f1014c.setTextColor(colorStateList);
                }
            }
            if (!m26866y(this.f1014c)) {
                m26893c(this.f1014c, true);
            }
        } else {
            TextView textView = this.f1014c;
            if (textView != null && m26866y(textView)) {
                removeView(this.f1014c);
                this.f1001G.remove(this.f1014c);
            }
        }
        TextView textView2 = this.f1014c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f1036y = charSequence;
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f997A = colorStateList;
        TextView textView = this.f1014c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f1013b == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f1013b = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f1013b.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f1023l;
                if (i != 0) {
                    this.f1013b.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f1037z;
                if (colorStateList != null) {
                    this.f1013b.setTextColor(colorStateList);
                }
            }
            if (!m26866y(this.f1013b)) {
                m26893c(this.f1013b, true);
            }
        } else {
            TextView textView = this.f1013b;
            if (textView != null && m26866y(textView)) {
                removeView(this.f1013b);
                this.f1001G.remove(this.f1013b);
            }
        }
        TextView textView2 = this.f1013b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f1035x = charSequence;
    }

    public void setTitleMarginBottom(int i) {
        this.f1030s = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.f1028q = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.f1027p = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.f1029r = i;
        requestLayout();
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f1037z = colorStateList;
        TextView textView = this.f1013b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* renamed from: v */
    public boolean m26869v() {
        C0211d c0211d = this.f1007M;
        return (c0211d == null || c0211d.f1042b == null) ? false : true;
    }

    /* renamed from: w */
    public boolean m26868w() {
        ActionMenuView actionMenuView = this.f1012a;
        return actionMenuView != null && actionMenuView.m27077H();
    }

    /* renamed from: x */
    public void m26867x(int i) {
        getMenuInflater().inflate(i, getMenu());
    }

    /* renamed from: z */
    public boolean m26865z() {
        ActionMenuView actionMenuView = this.f1012a;
        return actionMenuView != null && actionMenuView.m27076I();
    }
}
