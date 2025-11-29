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
import androidx.recyclerview.widget.C0774p;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.AbstractC0844a;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.AbstractC1133f;
import p006b.p028g.p038l.p039f0.C1124c;
import p006b.p062s.C1372a;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* renamed from: a */
    static boolean f4133a = true;

    /* renamed from: e */
    int f4137e;

    /* renamed from: h */
    private LinearLayoutManager f4140h;

    /* renamed from: j */
    private Parcelable f4142j;

    /* renamed from: k */
    RecyclerView f4143k;

    /* renamed from: l */
    private C0774p f4144l;

    /* renamed from: m */
    C0869e f4145m;

    /* renamed from: n */
    private C0866b f4146n;

    /* renamed from: o */
    private C0867c f4147o;

    /* renamed from: p */
    private C0868d f4148p;

    /* renamed from: u */
    AbstractC0849e f4153u;

    /* renamed from: b */
    private final Rect f4134b = new Rect();

    /* renamed from: c */
    private final Rect f4135c = new Rect();

    /* renamed from: d */
    private C0866b f4136d = new C0866b(3);

    /* renamed from: f */
    boolean f4138f = false;

    /* renamed from: g */
    private RecyclerView.AbstractC0682j f4139g = new C0845a();

    /* renamed from: i */
    private int f4141i = -1;

    /* renamed from: q */
    private RecyclerView.AbstractC0685m f4149q = null;

    /* renamed from: r */
    private boolean f4150r = false;

    /* renamed from: s */
    private boolean f4151s = true;

    /* renamed from: t */
    private int f4152t = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.viewpager2.widget.ViewPager2$a */
    /* loaded from: classes.dex */
    public class C0845a extends AbstractC0851g {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0845a() {
            super(null);
            ViewPager2.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0682j
        /* renamed from: a */
        public void mo23824a() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f4138f = true;
            viewPager2.f4145m.m23795l();
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$b */
    /* loaded from: classes.dex */
    public class C0846b extends AbstractC0853i {
        C0846b() {
            ViewPager2.this = r1;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0853i
        /* renamed from: a */
        public void mo23809a(int i) {
            if (i == 0) {
                ViewPager2.this.m23856m();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0853i
        /* renamed from: c */
        public void mo23807c(int i) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.f4137e != i) {
                viewPager2.f4137e = i;
                viewPager2.f4153u.mo23831q();
            }
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$c */
    /* loaded from: classes.dex */
    public class C0847c extends AbstractC0853i {
        C0847c() {
            ViewPager2.this = r1;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0853i
        /* renamed from: c */
        public void mo23807c(int i) {
            ViewPager2.this.clearFocus();
            if (ViewPager2.this.hasFocus()) {
                ViewPager2.this.f4143k.requestFocus(2);
            }
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$d */
    /* loaded from: classes.dex */
    public class C0848d implements RecyclerView.AbstractC0692q {
        C0848d() {
            ViewPager2.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0692q
        /* renamed from: a */
        public void mo5314a(View view) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0692q
        /* renamed from: b */
        public void mo5313b(View view) {
            RecyclerView.C0691p c0691p = (RecyclerView.C0691p) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) c0691p).width == -1 && ((ViewGroup.MarginLayoutParams) c0691p).height == -1) {
                return;
            }
            throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$e */
    /* loaded from: classes.dex */
    public abstract class AbstractC0849e {
        private AbstractC0849e() {
            ViewPager2.this = r1;
        }

        /* synthetic */ AbstractC0849e(ViewPager2 viewPager2, C0845a c0845a) {
            this();
        }

        /* renamed from: a */
        boolean mo23842a() {
            return false;
        }

        /* renamed from: b */
        boolean mo23855b(int i) {
            return false;
        }

        /* renamed from: c */
        boolean mo23841c(int i, Bundle bundle) {
            return false;
        }

        /* renamed from: d */
        boolean mo23854d() {
            return false;
        }

        /* renamed from: e */
        void mo23840e(RecyclerView.AbstractC0679h<?> abstractC0679h) {
        }

        /* renamed from: f */
        void mo23839f(RecyclerView.AbstractC0679h<?> abstractC0679h) {
        }

        /* renamed from: g */
        String mo23838g() {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: h */
        void mo23837h(C0866b c0866b, RecyclerView recyclerView) {
        }

        /* renamed from: i */
        void mo23836i(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        /* renamed from: j */
        void mo23853j(C1124c c1124c) {
        }

        /* renamed from: k */
        boolean mo23852k(int i) {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: l */
        boolean mo23835l(int i, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: m */
        void mo23834m() {
        }

        /* renamed from: n */
        CharSequence mo23851n() {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: o */
        void mo23833o(AccessibilityEvent accessibilityEvent) {
        }

        /* renamed from: p */
        void mo23832p() {
        }

        /* renamed from: q */
        void mo23831q() {
        }

        /* renamed from: r */
        void mo23830r() {
        }

        /* renamed from: s */
        void mo23829s() {
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$f */
    /* loaded from: classes.dex */
    public class C0850f extends AbstractC0849e {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0850f() {
            super(r2, null);
            ViewPager2.this = r2;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0849e
        /* renamed from: b */
        public boolean mo23855b(int i) {
            return (i == 8192 || i == 4096) && !ViewPager2.this.m23864e();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0849e
        /* renamed from: d */
        public boolean mo23854d() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0849e
        /* renamed from: j */
        public void mo23853j(C1124c c1124c) {
            if (!ViewPager2.this.m23864e()) {
                c1124c.m22772T(C1124c.C1125a.f5731n);
                c1124c.m22772T(C1124c.C1125a.f5730m);
                c1124c.m22716y0(false);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0849e
        /* renamed from: k */
        public boolean mo23852k(int i) {
            if (mo23855b(i)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0849e
        /* renamed from: n */
        public CharSequence mo23851n() {
            if (mo23854d()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.viewpager2.widget.ViewPager2$g */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0851g extends RecyclerView.AbstractC0682j {
        private AbstractC0851g() {
        }

        /* synthetic */ AbstractC0851g(C0845a c0845a) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0682j
        /* renamed from: b */
        public final void mo23850b(int i, int i2) {
            mo23824a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0682j
        /* renamed from: c */
        public final void mo23849c(int i, int i2, Object obj) {
            mo23824a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0682j
        /* renamed from: d */
        public final void mo23848d(int i, int i2) {
            mo23824a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0682j
        /* renamed from: e */
        public final void mo23847e(int i, int i2, int i3) {
            mo23824a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0682j
        /* renamed from: f */
        public final void mo23846f(int i, int i2) {
            mo23824a();
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$h */
    /* loaded from: classes.dex */
    public class C0852h extends LinearLayoutManager {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0852h(Context context) {
            super(context);
            ViewPager2.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: C1 */
        public boolean mo23845C1(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: W0 */
        public void mo23844W0(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, C1124c c1124c) {
            super.mo23844W0(c0698v, c0669a0, c1124c);
            ViewPager2.this.f4153u.mo23853j(c1124c);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.recyclerview.widget.LinearLayoutManager
        /* renamed from: X1 */
        public void mo10698X1(RecyclerView.C0669a0 c0669a0, int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.mo10698X1(c0669a0, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: q1 */
        public boolean mo23843q1(RecyclerView.C0698v c0698v, RecyclerView.C0669a0 c0669a0, int i, Bundle bundle) {
            return ViewPager2.this.f4153u.mo23855b(i) ? ViewPager2.this.f4153u.mo23852k(i) : super.mo23843q1(c0698v, c0669a0, i, bundle);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$i */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0853i {
        /* renamed from: a */
        public void mo23809a(int i) {
        }

        /* renamed from: b */
        public void mo23808b(int i, float f, int i2) {
        }

        /* renamed from: c */
        public void mo23807c(int i) {
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$j */
    /* loaded from: classes.dex */
    public class C0854j extends AbstractC0849e {

        /* renamed from: b */
        private final AbstractC1133f f4161b = new C0855a();

        /* renamed from: c */
        private final AbstractC1133f f4162c = new C0856b();

        /* renamed from: d */
        private RecyclerView.AbstractC0682j f4163d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.viewpager2.widget.ViewPager2$j$a */
        /* loaded from: classes.dex */
        public class C0855a implements AbstractC1133f {
            C0855a() {
                C0854j.this = r1;
            }

            @Override // p006b.p028g.p038l.p039f0.AbstractC1133f
            /* renamed from: a */
            public boolean mo11110a(View view, AbstractC1133f.AbstractC1134a abstractC1134a) {
                C0854j.this.m23826v(((ViewPager2) view).getCurrentItem() + 1);
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.viewpager2.widget.ViewPager2$j$b */
        /* loaded from: classes.dex */
        public class C0856b implements AbstractC1133f {
            C0856b() {
                C0854j.this = r1;
            }

            @Override // p006b.p028g.p038l.p039f0.AbstractC1133f
            /* renamed from: a */
            public boolean mo11110a(View view, AbstractC1133f.AbstractC1134a abstractC1134a) {
                C0854j.this.m23826v(((ViewPager2) view).getCurrentItem() - 1);
                return true;
            }
        }

        /* renamed from: androidx.viewpager2.widget.ViewPager2$j$c */
        /* loaded from: classes.dex */
        class C0857c extends AbstractC0851g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0857c() {
                super(null);
                C0854j.this = r1;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0682j
            /* renamed from: a */
            public void mo23824a() {
                C0854j.this.m23825w();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0854j() {
            super(r2, null);
            ViewPager2.this = r2;
        }

        /* renamed from: t */
        private void m23828t(AccessibilityNodeInfo accessibilityNodeInfo) {
            int i;
            int i2;
            if (ViewPager2.this.getAdapter() == null) {
                i = 0;
            } else if (ViewPager2.this.getOrientation() != 1) {
                i2 = ViewPager2.this.getAdapter().getItemCount();
                i = 0;
                C1124c.m22784H0(accessibilityNodeInfo).m22756e0(C1124c.C1126b.m22708b(i, i2, false, 0));
            } else {
                i = ViewPager2.this.getAdapter().getItemCount();
            }
            i2 = 0;
            C1124c.m22784H0(accessibilityNodeInfo).m22756e0(C1124c.C1126b.m22708b(i, i2, false, 0));
        }

        /* renamed from: u */
        private void m23827u(AccessibilityNodeInfo accessibilityNodeInfo) {
            int itemCount;
            RecyclerView.AbstractC0679h adapter = ViewPager2.this.getAdapter();
            if (adapter == null || (itemCount = adapter.getItemCount()) == 0 || !ViewPager2.this.m23864e()) {
                return;
            }
            if (ViewPager2.this.f4137e > 0) {
                accessibilityNodeInfo.addAction(8192);
            }
            if (ViewPager2.this.f4137e < itemCount - 1) {
                accessibilityNodeInfo.addAction(4096);
            }
            accessibilityNodeInfo.setScrollable(true);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0849e
        /* renamed from: a */
        public boolean mo23842a() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0849e
        /* renamed from: c */
        public boolean mo23841c(int i, Bundle bundle) {
            return i == 8192 || i == 4096;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0849e
        /* renamed from: e */
        public void mo23840e(RecyclerView.AbstractC0679h<?> abstractC0679h) {
            m23825w();
            if (abstractC0679h != null) {
                abstractC0679h.registerAdapterDataObserver(this.f4163d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0849e
        /* renamed from: f */
        public void mo23839f(RecyclerView.AbstractC0679h<?> abstractC0679h) {
            if (abstractC0679h != null) {
                abstractC0679h.unregisterAdapterDataObserver(this.f4163d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0849e
        /* renamed from: g */
        public String mo23838g() {
            if (mo23842a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0849e
        /* renamed from: h */
        public void mo23837h(C0866b c0866b, RecyclerView recyclerView) {
            C1158w.m22552y0(recyclerView, 2);
            this.f4163d = new C0857c();
            if (C1158w.m22551z(ViewPager2.this) == 0) {
                C1158w.m22552y0(ViewPager2.this, 1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0849e
        /* renamed from: i */
        public void mo23836i(AccessibilityNodeInfo accessibilityNodeInfo) {
            m23828t(accessibilityNodeInfo);
            if (Build.VERSION.SDK_INT >= 16) {
                m23827u(accessibilityNodeInfo);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0849e
        /* renamed from: l */
        public boolean mo23835l(int i, Bundle bundle) {
            if (mo23841c(i, bundle)) {
                m23826v(i == 8192 ? ViewPager2.this.getCurrentItem() - 1 : ViewPager2.this.getCurrentItem() + 1);
                return true;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0849e
        /* renamed from: m */
        public void mo23834m() {
            m23825w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0849e
        /* renamed from: o */
        public void mo23833o(AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName(mo23838g());
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0849e
        /* renamed from: p */
        public void mo23832p() {
            m23825w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0849e
        /* renamed from: q */
        public void mo23831q() {
            m23825w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0849e
        /* renamed from: r */
        public void mo23830r() {
            m23825w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0849e
        /* renamed from: s */
        public void mo23829s() {
            m23825w();
            if (Build.VERSION.SDK_INT < 21) {
                ViewPager2.this.sendAccessibilityEvent(IjkMediaMeta.FF_PROFILE_H264_INTRA);
            }
        }

        /* renamed from: v */
        void m23826v(int i) {
            if (ViewPager2.this.m23864e()) {
                ViewPager2.this.m23859j(i, true);
            }
        }

        /* renamed from: w */
        void m23825w() {
            int itemCount;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i = 16908360;
            C1158w.m22586h0(viewPager2, 16908360);
            C1158w.m22586h0(viewPager2, 16908361);
            C1158w.m22586h0(viewPager2, 16908358);
            C1158w.m22586h0(viewPager2, 16908359);
            if (ViewPager2.this.getAdapter() == null || (itemCount = ViewPager2.this.getAdapter().getItemCount()) == 0 || !ViewPager2.this.m23864e()) {
                return;
            }
            if (ViewPager2.this.getOrientation() != 0) {
                if (ViewPager2.this.f4137e < itemCount - 1) {
                    C1158w.m22582j0(viewPager2, new C1124c.C1125a(16908359, null), null, this.f4161b);
                }
                if (ViewPager2.this.f4137e <= 0) {
                    return;
                }
                C1158w.m22582j0(viewPager2, new C1124c.C1125a(16908358, null), null, this.f4162c);
                return;
            }
            boolean m23865d = ViewPager2.this.m23865d();
            int i2 = m23865d ? 16908360 : 16908361;
            if (m23865d) {
                i = 16908361;
            }
            if (ViewPager2.this.f4137e < itemCount - 1) {
                C1158w.m22582j0(viewPager2, new C1124c.C1125a(i2, null), null, this.f4161b);
            }
            if (ViewPager2.this.f4137e <= 0) {
                return;
            }
            C1158w.m22582j0(viewPager2, new C1124c.C1125a(i, null), null, this.f4162c);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$k */
    /* loaded from: classes.dex */
    public interface AbstractC0858k {
        /* renamed from: a */
        void m23823a(View view, float f);
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$l */
    /* loaded from: classes.dex */
    public class C0859l extends C0774p {
        C0859l() {
            ViewPager2.this = r1;
        }

        @Override // androidx.recyclerview.widget.C0774p, androidx.recyclerview.widget.AbstractC0780t
        /* renamed from: f */
        public View mo23822f(RecyclerView.LayoutManager layoutManager) {
            if (ViewPager2.this.m23866c()) {
                return null;
            }
            return super.mo23822f(layoutManager);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$m */
    /* loaded from: classes.dex */
    public class C0860m extends RecyclerView {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0860m(Context context) {
            super(context);
            ViewPager2.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            return ViewPager2.this.f4153u.mo23854d() ? ViewPager2.this.f4153u.mo23851n() : super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.f4137e);
            accessibilityEvent.setToIndex(ViewPager2.this.f4137e);
            ViewPager2.this.f4153u.mo23833o(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.m23864e() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.m23864e() && super.onTouchEvent(motionEvent);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$n */
    /* loaded from: classes.dex */
    public static class C0861n extends View.BaseSavedState {
        public static final Parcelable.Creator<C0861n> CREATOR = new C0862a();

        /* renamed from: a */
        int f4170a;

        /* renamed from: b */
        int f4171b;

        /* renamed from: c */
        Parcelable f4172c;

        /* renamed from: androidx.viewpager2.widget.ViewPager2$n$a */
        /* loaded from: classes.dex */
        static class C0862a implements Parcelable.ClassLoaderCreator<C0861n> {
            C0862a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0861n createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C0861n createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return Build.VERSION.SDK_INT >= 24 ? new C0861n(parcel, classLoader) : new C0861n(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C0861n[] newArray(int i) {
                return new C0861n[i];
            }
        }

        C0861n(Parcel parcel) {
            super(parcel);
            m23821n(parcel, null);
        }

        C0861n(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m23821n(parcel, classLoader);
        }

        C0861n(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: n */
        private void m23821n(Parcel parcel, ClassLoader classLoader) {
            this.f4170a = parcel.readInt();
            this.f4171b = parcel.readInt();
            this.f4172c = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f4170a);
            parcel.writeInt(this.f4171b);
            parcel.writeParcelable(this.f4172c, i);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$o */
    /* loaded from: classes.dex */
    public static class RunnableC0863o implements Runnable {

        /* renamed from: a */
        private final int f4173a;

        /* renamed from: b */
        private final RecyclerView f4174b;

        RunnableC0863o(int i, RecyclerView recyclerView) {
            this.f4173a = i;
            this.f4174b = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4174b.m24726u1(this.f4173a);
        }
    }

    public ViewPager2(Context context) {
        super(context);
        m23867b(context, null);
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m23867b(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m23867b(context, attributeSet);
    }

    /* renamed from: a */
    private RecyclerView.AbstractC0692q m23868a() {
        return new C0848d();
    }

    /* renamed from: b */
    private void m23867b(Context context, AttributeSet attributeSet) {
        this.f4153u = f4133a ? new C0854j() : new C0850f();
        C0860m c0860m = new C0860m(context);
        this.f4143k = c0860m;
        c0860m.setId(C1158w.m22581k());
        this.f4143k.setDescendantFocusability(131072);
        C0852h c0852h = new C0852h(context);
        this.f4140h = c0852h;
        this.f4143k.setLayoutManager(c0852h);
        this.f4143k.setScrollingTouchSlop(1);
        m23858k(context, attributeSet);
        this.f4143k.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f4143k.m24761j(m23868a());
        C0869e c0869e = new C0869e(this);
        this.f4145m = c0869e;
        this.f4147o = new C0867c(this, c0869e, this.f4143k);
        C0859l c0859l = new C0859l();
        this.f4144l = c0859l;
        c0859l.m24093b(this.f4143k);
        this.f4143k.m24755l(this.f4145m);
        C0866b c0866b = new C0866b(3);
        this.f4146n = c0866b;
        this.f4145m.m23792o(c0866b);
        C0846b c0846b = new C0846b();
        C0847c c0847c = new C0847c();
        this.f4146n.m23812d(c0846b);
        this.f4146n.m23812d(c0847c);
        this.f4153u.mo23837h(this.f4146n, this.f4143k);
        this.f4146n.m23812d(this.f4136d);
        C0868d c0868d = new C0868d(this.f4140h);
        this.f4148p = c0868d;
        this.f4146n.m23812d(c0868d);
        RecyclerView recyclerView = this.f4143k;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    /* renamed from: f */
    private void m23863f(RecyclerView.AbstractC0679h<?> abstractC0679h) {
        if (abstractC0679h != null) {
            abstractC0679h.registerAdapterDataObserver(this.f4139g);
        }
    }

    /* renamed from: h */
    private void m23861h() {
        RecyclerView.AbstractC0679h adapter;
        if (this.f4141i == -1 || (adapter = getAdapter()) == null) {
            return;
        }
        Parcelable parcelable = this.f4142j;
        if (parcelable != null) {
            if (adapter instanceof AbstractC0844a) {
                ((AbstractC0844a) adapter).m23869b(parcelable);
            }
            this.f4142j = null;
        }
        int max = Math.max(0, Math.min(this.f4141i, adapter.getItemCount() - 1));
        this.f4137e = max;
        this.f4141i = -1;
        this.f4143k.m24750m1(max);
        this.f4153u.mo23834m();
    }

    /* renamed from: k */
    private void m23858k(Context context, AttributeSet attributeSet) {
        int[] iArr = C1372a.f6412g;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, 0, 0);
        }
        try {
            setOrientation(obtainStyledAttributes.getInt(C1372a.f6413h, 0));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: l */
    private void m23857l(RecyclerView.AbstractC0679h<?> abstractC0679h) {
        if (abstractC0679h != null) {
            abstractC0679h.unregisterAdapterDataObserver(this.f4139g);
        }
    }

    /* renamed from: c */
    public boolean m23866c() {
        return this.f4147o.m23810a();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        return this.f4143k.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        return this.f4143k.canScrollVertically(i);
    }

    /* renamed from: d */
    public boolean m23865d() {
        return this.f4140h.m24647k0() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof C0861n) {
            int i = ((C0861n) parcelable).f4170a;
            sparseArray.put(this.f4143k.getId(), sparseArray.get(i));
            sparseArray.remove(i);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        m23861h();
    }

    /* renamed from: e */
    public boolean m23864e() {
        return this.f4151s;
    }

    /* renamed from: g */
    public void m23862g() {
        if (this.f4148p.m23806d() == null) {
            return;
        }
        double m23800g = this.f4145m.m23800g();
        int i = (int) m23800g;
        float f = (float) (m23800g - i);
        this.f4148p.mo23808b(i, f, Math.round(getPageSize() * f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return this.f4153u.mo23842a() ? this.f4153u.mo23838g() : super.getAccessibilityClassName();
    }

    public RecyclerView.AbstractC0679h getAdapter() {
        return this.f4143k.getAdapter();
    }

    public int getCurrentItem() {
        return this.f4137e;
    }

    public int getItemDecorationCount() {
        return this.f4143k.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f4152t;
    }

    public int getOrientation() {
        return this.f4140h.m24858y2();
    }

    int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.f4143k;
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
        return this.f4145m.m23799h();
    }

    /* renamed from: i */
    public void m23860i(int i, boolean z) {
        if (!m23866c()) {
            m23859j(i, z);
            return;
        }
        throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
    }

    /* renamed from: j */
    void m23859j(int i, boolean z) {
        RecyclerView.AbstractC0679h adapter = getAdapter();
        if (adapter == null) {
            if (this.f4141i == -1) {
                return;
            }
            this.f4141i = Math.max(i, 0);
        } else if (adapter.getItemCount() <= 0) {
        } else {
            int min = Math.min(Math.max(i, 0), adapter.getItemCount() - 1);
            if (min == this.f4137e && this.f4145m.m23797j()) {
                return;
            }
            int i2 = this.f4137e;
            if (min == i2 && z) {
                return;
            }
            double d = i2;
            this.f4137e = min;
            this.f4153u.mo23831q();
            if (!this.f4145m.m23797j()) {
                d = this.f4145m.m23800g();
            }
            this.f4145m.m23794m(min, z);
            if (!z) {
                this.f4143k.m24750m1(min);
                return;
            }
            double d2 = min;
            if (Math.abs(d2 - d) <= 3.0d) {
                this.f4143k.m24726u1(min);
                return;
            }
            this.f4143k.m24750m1(d2 > d ? min - 3 : min + 3);
            RecyclerView recyclerView = this.f4143k;
            recyclerView.post(new RunnableC0863o(min, recyclerView));
        }
    }

    /* renamed from: m */
    void m23856m() {
        C0774p c0774p = this.f4144l;
        if (c0774p != null) {
            View mo23822f = c0774p.mo23822f(this.f4140h);
            if (mo23822f == null) {
                return;
            }
            int m24639o0 = this.f4140h.m24639o0(mo23822f);
            if (m24639o0 != this.f4137e && getScrollState() == 0) {
                this.f4146n.mo23807c(m24639o0);
            }
            this.f4138f = false;
            return;
        }
        throw new IllegalStateException("Design assumption violated.");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f4153u.mo23836i(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.f4143k.getMeasuredWidth();
        int measuredHeight = this.f4143k.getMeasuredHeight();
        this.f4134b.left = getPaddingLeft();
        this.f4134b.right = (i3 - i) - getPaddingRight();
        this.f4134b.top = getPaddingTop();
        this.f4134b.bottom = (i4 - i2) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.f4134b, this.f4135c);
        RecyclerView recyclerView = this.f4143k;
        Rect rect = this.f4135c;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f4138f) {
            m23856m();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        measureChild(this.f4143k, i, i2);
        int measuredWidth = this.f4143k.getMeasuredWidth();
        int measuredHeight = this.f4143k.getMeasuredHeight();
        int measuredState = this.f4143k.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(ViewGroup.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, measuredState), ViewGroup.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, measuredState << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0861n)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0861n c0861n = (C0861n) parcelable;
        super.onRestoreInstanceState(c0861n.getSuperState());
        this.f4141i = c0861n.f4171b;
        this.f4142j = c0861n.f4172c;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0861n c0861n = new C0861n(super.onSaveInstanceState());
        c0861n.f4170a = this.f4143k.getId();
        int i = this.f4141i;
        if (i == -1) {
            i = this.f4137e;
        }
        c0861n.f4171b = i;
        Parcelable parcelable = this.f4142j;
        if (parcelable == null) {
            RecyclerView.AbstractC0679h adapter = this.f4143k.getAdapter();
            if (adapter instanceof AbstractC0844a) {
                parcelable = ((AbstractC0844a) adapter).m23870a();
            }
            return c0861n;
        }
        c0861n.f4172c = parcelable;
        return c0861n;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        return this.f4153u.mo23841c(i, bundle) ? this.f4153u.mo23835l(i, bundle) : super.performAccessibilityAction(i, bundle);
    }

    public void setAdapter(RecyclerView.AbstractC0679h abstractC0679h) {
        RecyclerView.AbstractC0679h adapter = this.f4143k.getAdapter();
        this.f4153u.mo23839f(adapter);
        m23857l(adapter);
        this.f4143k.setAdapter(abstractC0679h);
        this.f4137e = 0;
        m23861h();
        this.f4153u.mo23840e(abstractC0679h);
        m23863f(abstractC0679h);
    }

    public void setCurrentItem(int i) {
        m23860i(i, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        this.f4153u.mo23832p();
    }

    public void setOffscreenPageLimit(int i) {
        if (i >= 1 || i == -1) {
            this.f4152t = i;
            this.f4143k.requestLayout();
            return;
        }
        throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
    }

    public void setOrientation(int i) {
        this.f4140h.m24895M2(i);
        this.f4153u.mo23830r();
    }

    public void setPageTransformer(AbstractC0858k abstractC0858k) {
        boolean z = this.f4150r;
        if (abstractC0858k != null) {
            if (!z) {
                this.f4149q = this.f4143k.getItemAnimator();
                this.f4150r = true;
            }
            this.f4143k.setItemAnimator(null);
        } else if (z) {
            this.f4143k.setItemAnimator(this.f4149q);
            this.f4149q = null;
            this.f4150r = false;
        }
        if (abstractC0858k == this.f4148p.m23806d()) {
            return;
        }
        this.f4148p.m23805e(abstractC0858k);
        m23862g();
    }

    public void setUserInputEnabled(boolean z) {
        this.f4151s = z;
        this.f4153u.mo23829s();
    }
}
