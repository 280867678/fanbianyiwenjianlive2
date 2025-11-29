package androidx.viewpager2.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.C0767p;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.AbstractC0836a;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.AbstractC1125f;
import p006b.p028g.p038l.p039f0.C1116c;
import p006b.p062s.C1364a;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* renamed from: a */
    static boolean f4148a = true;

    /* renamed from: e */
    int f4152e;

    /* renamed from: h */
    private LinearLayoutManager f4155h;

    /* renamed from: j */
    private Parcelable f4157j;

    /* renamed from: k */
    RecyclerView f4158k;

    /* renamed from: l */
    private C0767p f4159l;

    /* renamed from: m */
    C0861e f4160m;

    /* renamed from: n */
    private C0858b f4161n;

    /* renamed from: o */
    private C0859c f4162o;

    /* renamed from: p */
    private C0860d f4163p;

    /* renamed from: u */
    AbstractC0841e f4168u;

    /* renamed from: b */
    private final Rect f4149b = new Rect();

    /* renamed from: c */
    private final Rect f4150c = new Rect();

    /* renamed from: d */
    private C0858b f4151d = new C0858b(3);

    /* renamed from: f */
    boolean f4153f = false;

    /* renamed from: g */
    private RecyclerView.AbstractC0682j f4154g = new C0837a();

    /* renamed from: i */
    private int f4156i = -1;

    /* renamed from: q */
    private RecyclerView.AbstractC0685m f4164q = null;

    /* renamed from: r */
    private boolean f4165r = false;

    /* renamed from: s */
    private boolean f4166s = true;

    /* renamed from: t */
    private int f4167t = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.viewpager2.widget.ViewPager2$a */
    /* loaded from: classes.dex */
    public class C0837a extends AbstractC0843g {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0837a() {
            super(null);
            ViewPager2.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0682j
        /* renamed from: a */
        public void mo22779a() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f4153f = true;
            viewPager2.f4160m.m22750l();
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$b */
    /* loaded from: classes.dex */
    public class C0838b extends AbstractC0845i {
        C0838b() {
            ViewPager2.this = r1;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0845i
        /* renamed from: a */
        public void mo22764a(int i) {
            if (i == 0) {
                ViewPager2.this.m22811m();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0845i
        /* renamed from: c */
        public void mo22762c(int i) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.f4152e != i) {
                viewPager2.f4152e = i;
                viewPager2.f4168u.mo22786q();
            }
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$c */
    /* loaded from: classes.dex */
    public class C0839c extends AbstractC0845i {
        C0839c() {
            ViewPager2.this = r1;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0845i
        /* renamed from: c */
        public void mo22762c(int i) {
            ViewPager2.this.clearFocus();
            if (ViewPager2.this.hasFocus()) {
                ViewPager2.this.f4158k.requestFocus(2);
            }
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$d */
    /* loaded from: classes.dex */
    public class C0840d implements RecyclerView.AbstractC0692q {
        C0840d() {
            ViewPager2.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0692q
        /* renamed from: a */
        public void mo5185a(View view) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0692q
        /* renamed from: b */
        public void mo5184b(View view) {
            RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) c0691p).width == -1 && ((ViewGroup.MarginLayoutParams) c0691p).height == -1) {
                return;
            }
            throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$e */
    /* loaded from: classes.dex */
    public abstract class AbstractC0841e {
        private AbstractC0841e() {
            ViewPager2.this = r1;
        }

        /* synthetic */ AbstractC0841e(ViewPager2 viewPager2, C0837a c0837a) {
            this();
        }

        /* renamed from: a */
        boolean mo22797a() {
            return false;
        }

        /* renamed from: b */
        boolean mo22810b(int i) {
            return false;
        }

        /* renamed from: c */
        boolean mo22796c(int i, Bundle bundle) {
            return false;
        }

        /* renamed from: d */
        boolean mo22809d() {
            return false;
        }

        /* renamed from: e */
        void mo22795e(RecyclerView.AbstractC0679h<?> abstractC0679h) {
        }

        /* renamed from: f */
        void mo22794f(RecyclerView.AbstractC0679h<?> abstractC0679h) {
        }

        /* renamed from: g */
        String mo22793g() {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: h */
        void mo22792h(C0858b c0858b, RecyclerView recyclerView) {
        }

        /* renamed from: i */
        void mo22791i(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        /* renamed from: j */
        void mo22808j(C1116c c1116c) {
        }

        /* renamed from: k */
        boolean mo22807k(int i) {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: l */
        boolean mo22790l(int i, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: m */
        void mo22789m() {
        }

        /* renamed from: n */
        CharSequence mo22806n() {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: o */
        void mo22788o(AccessibilityEvent accessibilityEvent) {
        }

        /* renamed from: p */
        void mo22787p() {
        }

        /* renamed from: q */
        void mo22786q() {
        }

        /* renamed from: r */
        void mo22785r() {
        }

        /* renamed from: s */
        void mo22784s() {
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$f */
    /* loaded from: classes.dex */
    public class C0842f extends AbstractC0841e {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0842f() {
            super(r2, null);
            ViewPager2.this = r2;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0841e
        /* renamed from: b */
        public boolean mo22810b(int i) {
            return (i == 8192 || i == 4096) && !ViewPager2.this.m22819e();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0841e
        /* renamed from: d */
        public boolean mo22809d() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0841e
        /* renamed from: j */
        public void mo22808j(C1116c c1116c) {
            if (!ViewPager2.this.m22819e()) {
                c1116c.m21727T(C1116c.C1117a.f5746n);
                c1116c.m21727T(C1116c.C1117a.f5745m);
                c1116c.m21671y0(false);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0841e
        /* renamed from: k */
        public boolean mo22807k(int i) {
            if (mo22810b(i)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0841e
        /* renamed from: n */
        public CharSequence mo22806n() {
            if (mo22809d()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.viewpager2.widget.ViewPager2$g */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0843g extends RecyclerView.AbstractC0682j {
        private AbstractC0843g() {
        }

        /* synthetic */ AbstractC0843g(C0837a c0837a) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0682j
        /* renamed from: b */
        public final void mo22805b(int i, int i2) {
            mo22779a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0682j
        /* renamed from: c */
        public final void mo22804c(int i, int i2, Object obj) {
            mo22779a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0682j
        /* renamed from: d */
        public final void mo22803d(int i, int i2) {
            mo22779a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0682j
        /* renamed from: e */
        public final void mo22802e(int i, int i2, int i3) {
            mo22779a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0682j
        /* renamed from: f */
        public final void mo22801f(int i, int i2) {
            mo22779a();
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$h */
    /* loaded from: classes.dex */
    public class C0844h extends LinearLayoutManager {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0844h(Context context) {
            super(context);
            ViewPager2.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: C1 */
        public boolean mo22800C1(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: W0 */
        public void mo22799W0(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, C1116c c1116c) {
            super.mo22799W0(c0698v, c0669a0, c1116c);
            ViewPager2.this.f4168u.mo22808j(c1116c);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.recyclerview.widget.LinearLayoutManager
        /* renamed from: X1 */
        public void mo9788X1(RecyclerView.C0669a0 c0669a0, int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.mo9788X1(c0669a0, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: q1 */
        public boolean mo22798q1(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, int i, Bundle bundle) {
            return ViewPager2.this.f4168u.mo22810b(i) ? ViewPager2.this.f4168u.mo22807k(i) : super.mo22798q1(c0698v, c0669a0, i, bundle);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$i */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0845i {
        /* renamed from: a */
        public void mo22764a(int i) {
        }

        /* renamed from: b */
        public void mo22763b(int i, float f, int i2) {
        }

        /* renamed from: c */
        public void mo22762c(int i) {
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$j */
    /* loaded from: classes.dex */
    public class C0846j extends AbstractC0841e {

        /* renamed from: b */
        private final AbstractC1125f f4176b = new C0847a();

        /* renamed from: c */
        private final AbstractC1125f f4177c = new C0848b();

        /* renamed from: d */
        private RecyclerView.AbstractC0682j f4178d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.viewpager2.widget.ViewPager2$j$a */
        /* loaded from: classes.dex */
        public class C0847a implements AbstractC1125f {
            C0847a() {
                C0846j.this = r1;
            }

            @Override // p006b.p028g.p038l.p039f0.AbstractC1125f
            /* renamed from: a */
            public boolean mo10200a(View view, AbstractC1125f.AbstractC1126a abstractC1126a) {
                C0846j.this.m22781v(((ViewPager2) view).getCurrentItem() + 1);
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.viewpager2.widget.ViewPager2$j$b */
        /* loaded from: classes.dex */
        public class C0848b implements AbstractC1125f {
            C0848b() {
                C0846j.this = r1;
            }

            @Override // p006b.p028g.p038l.p039f0.AbstractC1125f
            /* renamed from: a */
            public boolean mo10200a(View view, AbstractC1125f.AbstractC1126a abstractC1126a) {
                C0846j.this.m22781v(((ViewPager2) view).getCurrentItem() - 1);
                return true;
            }
        }

        /* renamed from: androidx.viewpager2.widget.ViewPager2$j$c */
        /* loaded from: classes.dex */
        class C0849c extends AbstractC0843g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0849c() {
                super(null);
                C0846j.this = r1;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0682j
            /* renamed from: a */
            public void mo22779a() {
                C0846j.this.m22780w();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0846j() {
            super(r2, null);
            ViewPager2.this = r2;
        }

        /* renamed from: t */
        private void m22783t(AccessibilityNodeInfo accessibilityNodeInfo) {
            int i;
            int i2;
            if (ViewPager2.this.getAdapter() == null) {
                i = 0;
            } else if (ViewPager2.this.getOrientation() != 1) {
                i2 = ViewPager2.this.getAdapter().getItemCount();
                i = 0;
                C1116c.m21739H0(accessibilityNodeInfo).m21711e0(C1116c.C1118b.m21663b(i, i2, false, 0));
            } else {
                i = ViewPager2.this.getAdapter().getItemCount();
            }
            i2 = 0;
            C1116c.m21739H0(accessibilityNodeInfo).m21711e0(C1116c.C1118b.m21663b(i, i2, false, 0));
        }

        /* renamed from: u */
        private void m22782u(AccessibilityNodeInfo accessibilityNodeInfo) {
            int itemCount;
            RecyclerView.AbstractC0679h adapter = ViewPager2.this.getAdapter();
            if (adapter == null || (itemCount = adapter.getItemCount()) == 0 || !ViewPager2.this.m22819e()) {
                return;
            }
            if (ViewPager2.this.f4152e > 0) {
                accessibilityNodeInfo.addAction(8192);
            }
            if (ViewPager2.this.f4152e < itemCount - 1) {
                accessibilityNodeInfo.addAction(4096);
            }
            accessibilityNodeInfo.setScrollable(true);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0841e
        /* renamed from: a */
        public boolean mo22797a() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0841e
        /* renamed from: c */
        public boolean mo22796c(int i, Bundle bundle) {
            return i == 8192 || i == 4096;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0841e
        /* renamed from: e */
        public void mo22795e(RecyclerView.AbstractC0679h<?> abstractC0679h) {
            m22780w();
            if (abstractC0679h != null) {
                abstractC0679h.registerAdapterDataObserver(this.f4178d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0841e
        /* renamed from: f */
        public void mo22794f(RecyclerView.AbstractC0679h<?> abstractC0679h) {
            if (abstractC0679h != null) {
                abstractC0679h.unregisterAdapterDataObserver(this.f4178d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0841e
        /* renamed from: g */
        public String mo22793g() {
            if (mo22797a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0841e
        /* renamed from: h */
        public void mo22792h(C0858b c0858b, RecyclerView recyclerView) {
            C1150w.m21507y0(recyclerView, 2);
            this.f4178d = new C0849c();
            if (C1150w.m21506z(ViewPager2.this) == 0) {
                C1150w.m21507y0(ViewPager2.this, 1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0841e
        /* renamed from: i */
        public void mo22791i(AccessibilityNodeInfo accessibilityNodeInfo) {
            m22783t(accessibilityNodeInfo);
            if (Build.VERSION.SDK_INT >= 16) {
                m22782u(accessibilityNodeInfo);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0841e
        /* renamed from: l */
        public boolean mo22790l(int i, Bundle bundle) {
            if (mo22796c(i, bundle)) {
                m22781v(i == 8192 ? ViewPager2.this.getCurrentItem() - 1 : ViewPager2.this.getCurrentItem() + 1);
                return true;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0841e
        /* renamed from: m */
        public void mo22789m() {
            m22780w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0841e
        /* renamed from: o */
        public void mo22788o(AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName(mo22793g());
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0841e
        /* renamed from: p */
        public void mo22787p() {
            m22780w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0841e
        /* renamed from: q */
        public void mo22786q() {
            m22780w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0841e
        /* renamed from: r */
        public void mo22785r() {
            m22780w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0841e
        /* renamed from: s */
        public void mo22784s() {
            m22780w();
            if (Build.VERSION.SDK_INT < 21) {
                ViewPager2.this.sendAccessibilityEvent(IjkMediaMeta.FF_PROFILE_H264_INTRA);
            }
        }

        /* renamed from: v */
        void m22781v(int i) {
            if (ViewPager2.this.m22819e()) {
                ViewPager2.this.m22814j(i, true);
            }
        }

        /* renamed from: w */
        void m22780w() {
            int itemCount;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i = 16908360;
            C1150w.m21541h0(viewPager2, 16908360);
            C1150w.m21541h0(viewPager2, 16908361);
            C1150w.m21541h0(viewPager2, 16908358);
            C1150w.m21541h0(viewPager2, 16908359);
            if (ViewPager2.this.getAdapter() == null || (itemCount = ViewPager2.this.getAdapter().getItemCount()) == 0 || !ViewPager2.this.m22819e()) {
                return;
            }
            if (ViewPager2.this.getOrientation() != 0) {
                if (ViewPager2.this.f4152e < itemCount - 1) {
                    C1150w.m21537j0(viewPager2, new C1116c.C1117a(16908359, null), null, this.f4176b);
                }
                if (ViewPager2.this.f4152e <= 0) {
                    return;
                }
                C1150w.m21537j0(viewPager2, new C1116c.C1117a(16908358, null), null, this.f4177c);
                return;
            }
            boolean m22820d = ViewPager2.this.m22820d();
            int i2 = m22820d ? 16908360 : 16908361;
            if (m22820d) {
                i = 16908361;
            }
            if (ViewPager2.this.f4152e < itemCount - 1) {
                C1150w.m21537j0(viewPager2, new C1116c.C1117a(i2, null), null, this.f4176b);
            }
            if (ViewPager2.this.f4152e <= 0) {
                return;
            }
            C1150w.m21537j0(viewPager2, new C1116c.C1117a(i, null), null, this.f4177c);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$k */
    /* loaded from: classes.dex */
    public interface AbstractC0850k {
        /* renamed from: a */
        void m22778a(View view, float f);
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$l */
    /* loaded from: classes.dex */
    public class C0851l extends C0767p {
        C0851l() {
            ViewPager2.this = r1;
        }

        @Override // androidx.recyclerview.widget.C0767p, androidx.recyclerview.widget.AbstractC0773t
        /* renamed from: f */
        public View mo22777f(RecyclerView.LayoutManager layoutManager) {
            if (ViewPager2.this.m22821c()) {
                return null;
            }
            return super.mo22777f(layoutManager);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$m */
    /* loaded from: classes.dex */
    public class C0852m extends RecyclerView {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0852m(Context context) {
            super(context);
            ViewPager2.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            return ViewPager2.this.f4168u.mo22809d() ? ViewPager2.this.f4168u.mo22806n() : super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.f4152e);
            accessibilityEvent.setToIndex(ViewPager2.this.f4152e);
            ViewPager2.this.f4168u.mo22788o(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.m22819e() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.m22819e() && super.onTouchEvent(motionEvent);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$n */
    /* loaded from: classes.dex */
    public static class C0853n extends View.BaseSavedState {
        public static final Parcelable.Creator<C0853n> CREATOR = new C0854a();

        /* renamed from: a */
        int f4185a;

        /* renamed from: b */
        int f4186b;

        /* renamed from: c */
        Parcelable f4187c;

        /* renamed from: androidx.viewpager2.widget.ViewPager2$n$a */
        /* loaded from: classes.dex */
        static class C0854a implements Parcelable.ClassLoaderCreator<C0853n> {
            C0854a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0853n createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C0853n createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return Build.VERSION.SDK_INT >= 24 ? new C0853n(parcel, classLoader) : new C0853n(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C0853n[] newArray(int i) {
                return new C0853n[i];
            }
        }

        C0853n(Parcel parcel) {
            super(parcel);
            m22776l(parcel, null);
        }

        C0853n(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m22776l(parcel, classLoader);
        }

        C0853n(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: l */
        private void m22776l(Parcel parcel, ClassLoader classLoader) {
            this.f4185a = parcel.readInt();
            this.f4186b = parcel.readInt();
            this.f4187c = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f4185a);
            parcel.writeInt(this.f4186b);
            parcel.writeParcelable(this.f4187c, i);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$o */
    /* loaded from: classes.dex */
    public static class RunnableC0855o implements Runnable {

        /* renamed from: a */
        private final int f4188a;

        /* renamed from: b */
        private final RecyclerView f4189b;

        RunnableC0855o(int i, RecyclerView recyclerView) {
            this.f4188a = i;
            this.f4189b = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4189b.m23695t1(this.f4188a);
        }
    }

    public ViewPager2(Context context) {
        super(context);
        m22822b(context, null);
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m22822b(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m22822b(context, attributeSet);
    }

    /* renamed from: a */
    private RecyclerView.AbstractC0692q m22823a() {
        return new C0840d();
    }

    /* renamed from: b */
    private void m22822b(Context context, AttributeSet attributeSet) {
        this.f4168u = f4148a ? new C0846j() : new C0842f();
        C0852m c0852m = new C0852m(context);
        this.f4158k = c0852m;
        c0852m.setId(C1150w.m21536k());
        this.f4158k.setDescendantFocusability(131072);
        C0844h c0844h = new C0844h(context);
        this.f4155h = c0844h;
        this.f4158k.setLayoutManager(c0844h);
        this.f4158k.setScrollingTouchSlop(1);
        m22813k(context, attributeSet);
        this.f4158k.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f4158k.m23727j(m22823a());
        C0861e c0861e = new C0861e(this);
        this.f4160m = c0861e;
        this.f4162o = new C0859c(this, c0861e, this.f4158k);
        C0851l c0851l = new C0851l();
        this.f4159l = c0851l;
        c0851l.m23091b(this.f4158k);
        this.f4158k.m23721l(this.f4160m);
        C0858b c0858b = new C0858b(3);
        this.f4161n = c0858b;
        this.f4160m.m22747o(c0858b);
        C0838b c0838b = new C0838b();
        C0839c c0839c = new C0839c();
        this.f4161n.m22767d(c0838b);
        this.f4161n.m22767d(c0839c);
        this.f4168u.mo22792h(this.f4161n, this.f4158k);
        this.f4161n.m22767d(this.f4151d);
        C0860d c0860d = new C0860d(this.f4155h);
        this.f4163p = c0860d;
        this.f4161n.m22767d(c0860d);
        RecyclerView recyclerView = this.f4158k;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    /* renamed from: f */
    private void m22818f(RecyclerView.AbstractC0679h<?> abstractC0679h) {
        if (abstractC0679h != null) {
            abstractC0679h.registerAdapterDataObserver(this.f4154g);
        }
    }

    /* renamed from: h */
    private void m22816h() {
        RecyclerView.AbstractC0679h adapter;
        if (this.f4156i == -1 || (adapter = getAdapter()) == null) {
            return;
        }
        Parcelable parcelable = this.f4157j;
        if (parcelable != null) {
            if (adapter instanceof AbstractC0836a) {
                ((AbstractC0836a) adapter).m22824b(parcelable);
            }
            this.f4157j = null;
        }
        int max = Math.max(0, Math.min(this.f4156i, adapter.getItemCount() - 1));
        this.f4152e = max;
        this.f4156i = -1;
        this.f4158k.m23719l1(max);
        this.f4168u.mo22789m();
    }

    /* renamed from: k */
    private void m22813k(Context context, AttributeSet attributeSet) {
        int[] iArr = C1364a.f6425g;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, 0, 0);
        }
        try {
            setOrientation(obtainStyledAttributes.getInt(C1364a.f6426h, 0));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: l */
    private void m22812l(RecyclerView.AbstractC0679h<?> abstractC0679h) {
        if (abstractC0679h != null) {
            abstractC0679h.unregisterAdapterDataObserver(this.f4154g);
        }
    }

    /* renamed from: c */
    public boolean m22821c() {
        return this.f4162o.m22765a();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        return this.f4158k.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        return this.f4158k.canScrollVertically(i);
    }

    /* renamed from: d */
    public boolean m22820d() {
        return this.f4155h.m23613k0() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof C0853n) {
            int i = ((C0853n) parcelable).f4185a;
            sparseArray.put(this.f4158k.getId(), sparseArray.get(i));
            sparseArray.remove(i);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        m22816h();
    }

    /* renamed from: e */
    public boolean m22819e() {
        return this.f4166s;
    }

    /* renamed from: g */
    public void m22817g() {
        if (this.f4163p.m22761d() == null) {
            return;
        }
        double m22755g = this.f4160m.m22755g();
        int i = (int) m22755g;
        float f = (float) (m22755g - i);
        this.f4163p.mo22763b(i, f, Math.round(getPageSize() * f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return this.f4168u.mo22797a() ? this.f4168u.mo22793g() : super.getAccessibilityClassName();
    }

    public RecyclerView.AbstractC0679h getAdapter() {
        return this.f4158k.getAdapter();
    }

    public int getCurrentItem() {
        return this.f4152e;
    }

    public int getItemDecorationCount() {
        return this.f4158k.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f4167t;
    }

    public int getOrientation() {
        return this.f4155h.m23823y2();
    }

    int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.f4158k;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f4160m.m22754h();
    }

    /* renamed from: i */
    public void m22815i(int i, boolean z) {
        if (!m22821c()) {
            m22814j(i, z);
            return;
        }
        throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
    }

    /* renamed from: j */
    void m22814j(int i, boolean z) {
        RecyclerView.AbstractC0679h adapter = getAdapter();
        if (adapter == null) {
            if (this.f4156i == -1) {
                return;
            }
            this.f4156i = Math.max(i, 0);
        } else if (adapter.getItemCount() <= 0) {
        } else {
            int min = Math.min(Math.max(i, 0), adapter.getItemCount() - 1);
            if (min == this.f4152e && this.f4160m.m22752j()) {
                return;
            }
            int i2 = this.f4152e;
            if (min == i2 && z) {
                return;
            }
            double d = i2;
            this.f4152e = min;
            this.f4168u.mo22786q();
            if (!this.f4160m.m22752j()) {
                d = this.f4160m.m22755g();
            }
            this.f4160m.m22749m(min, z);
            if (!z) {
                this.f4158k.m23719l1(min);
                return;
            }
            double d2 = min;
            if (Math.abs(d2 - d) <= 3.0d) {
                this.f4158k.m23695t1(min);
                return;
            }
            this.f4158k.m23719l1(d2 > d ? min - 3 : min + 3);
            RecyclerView recyclerView = this.f4158k;
            recyclerView.post(new RunnableC0855o(min, recyclerView));
        }
    }

    /* renamed from: m */
    void m22811m() {
        C0767p c0767p = this.f4159l;
        if (c0767p != null) {
            View mo22777f = c0767p.mo22777f(this.f4155h);
            if (mo22777f == null) {
                return;
            }
            int m23605o0 = this.f4155h.m23605o0(mo22777f);
            if (m23605o0 != this.f4152e && getScrollState() == 0) {
                this.f4161n.mo22762c(m23605o0);
            }
            this.f4153f = false;
            return;
        }
        throw new IllegalStateException("Design assumption violated.");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f4168u.mo22791i(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.f4158k.getMeasuredWidth();
        int measuredHeight = this.f4158k.getMeasuredHeight();
        this.f4149b.left = getPaddingLeft();
        this.f4149b.right = (i3 - i) - getPaddingRight();
        this.f4149b.top = getPaddingTop();
        this.f4149b.bottom = (i4 - i2) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.f4149b, this.f4150c);
        RecyclerView recyclerView = this.f4158k;
        Rect rect = this.f4150c;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f4153f) {
            m22811m();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        measureChild(this.f4158k, i, i2);
        int measuredWidth = this.f4158k.getMeasuredWidth();
        int measuredHeight = this.f4158k.getMeasuredHeight();
        int measuredState = this.f4158k.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(ViewGroup.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, measuredState), ViewGroup.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, measuredState << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0853n)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0853n c0853n = (C0853n) parcelable;
        super.onRestoreInstanceState(c0853n.getSuperState());
        this.f4156i = c0853n.f4186b;
        this.f4157j = c0853n.f4187c;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0853n c0853n = new C0853n(super.onSaveInstanceState());
        c0853n.f4185a = this.f4158k.getId();
        int i = this.f4156i;
        if (i == -1) {
            i = this.f4152e;
        }
        c0853n.f4186b = i;
        Parcelable parcelable = this.f4157j;
        if (parcelable == null) {
            RecyclerView.AbstractC0679h adapter = this.f4158k.getAdapter();
            if (adapter instanceof AbstractC0836a) {
                parcelable = ((AbstractC0836a) adapter).m22825a();
            }
            return c0853n;
        }
        c0853n.f4187c = parcelable;
        return c0853n;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        return this.f4168u.mo22796c(i, bundle) ? this.f4168u.mo22790l(i, bundle) : super.performAccessibilityAction(i, bundle);
    }

    public void setAdapter(RecyclerView.AbstractC0679h abstractC0679h) {
        RecyclerView.AbstractC0679h adapter = this.f4158k.getAdapter();
        this.f4168u.mo22794f(adapter);
        m22812l(adapter);
        this.f4158k.setAdapter(abstractC0679h);
        this.f4152e = 0;
        m22816h();
        this.f4168u.mo22795e(abstractC0679h);
        m22818f(abstractC0679h);
    }

    public void setCurrentItem(int i) {
        m22815i(i, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        this.f4168u.mo22787p();
    }

    public void setOffscreenPageLimit(int i) {
        if (i >= 1 || i == -1) {
            this.f4167t = i;
            this.f4158k.requestLayout();
            return;
        }
        throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
    }

    public void setOrientation(int i) {
        this.f4155h.m23860M2(i);
        this.f4168u.mo22785r();
    }

    public void setPageTransformer(AbstractC0850k abstractC0850k) {
        boolean z = this.f4165r;
        if (abstractC0850k != null) {
            if (!z) {
                this.f4164q = this.f4158k.getItemAnimator();
                this.f4165r = true;
            }
            this.f4158k.setItemAnimator(null);
        } else if (z) {
            this.f4158k.setItemAnimator(this.f4164q);
            this.f4164q = null;
            this.f4165r = false;
        }
        if (abstractC0850k == this.f4163p.m22761d()) {
            return;
        }
        this.f4163p.m22760e(abstractC0850k);
        m22817g();
    }

    public void setUserInputEnabled(boolean z) {
        this.f4166s = z;
        this.f4168u.mo22784s();
    }
}
