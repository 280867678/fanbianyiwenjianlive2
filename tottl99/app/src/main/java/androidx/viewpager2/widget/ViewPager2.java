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
import androidx.recyclerview.widget.C0750p;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.AbstractC0818a;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.AbstractC1107f;
import p006b.p028g.p038l.p039f0.C1098c;
import p006b.p062s.C1346a;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* renamed from: a */
    static boolean f4142a = true;

    /* renamed from: e */
    int f4146e;

    /* renamed from: h */
    private LinearLayoutManager f4149h;

    /* renamed from: j */
    private Parcelable f4151j;

    /* renamed from: k */
    RecyclerView f4152k;

    /* renamed from: l */
    private C0750p f4153l;

    /* renamed from: m */
    C0843e f4154m;

    /* renamed from: n */
    private C0840b f4155n;

    /* renamed from: o */
    private C0841c f4156o;

    /* renamed from: p */
    private C0842d f4157p;

    /* renamed from: u */
    AbstractC0823e f4162u;

    /* renamed from: b */
    private final Rect f4143b = new Rect();

    /* renamed from: c */
    private final Rect f4144c = new Rect();

    /* renamed from: d */
    private C0840b f4145d = new C0840b(3);

    /* renamed from: f */
    boolean f4147f = false;

    /* renamed from: g */
    private RecyclerView.AbstractC0665j f4148g = new C0819a();

    /* renamed from: i */
    private int f4150i = -1;

    /* renamed from: q */
    private RecyclerView.AbstractC0668m f4158q = null;

    /* renamed from: r */
    private boolean f4159r = false;

    /* renamed from: s */
    private boolean f4160s = true;

    /* renamed from: t */
    private int f4161t = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.viewpager2.widget.ViewPager2$a */
    /* loaded from: classes.dex */
    public class C0819a extends AbstractC0825g {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0819a() {
            super(null);
            ViewPager2.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0665j
        /* renamed from: a */
        public void mo4149a() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f4147f = true;
            viewPager2.f4154m.mo5022l();
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$b */
    /* loaded from: classes.dex */
    public class C0820b extends AbstractC0827i {
        C0820b() {
            ViewPager2.this = r1;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0827i
        /* renamed from: a */
        public void mo4976a(int i) {
            if (i == 0) {
                ViewPager2.this.mo4961m();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0827i
        /* renamed from: c */
        public void mo4977c(int i) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.f4146e != i) {
                viewPager2.f4146e = i;
                viewPager2.f4162u.mo4994q();
            }
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$c */
    /* loaded from: classes.dex */
    public class C0821c extends AbstractC0827i {
        C0821c() {
            ViewPager2.this = r1;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0827i
        /* renamed from: c */
        public void mo4977c(int i) {
            ViewPager2.this.clearFocus();
            if (ViewPager2.this.hasFocus()) {
                ViewPager2.this.f4152k.requestFocus(2);
            }
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$d */
    /* loaded from: classes.dex */
    public class C0822d implements RecyclerView.AbstractC0675q {
        C0822d() {
            ViewPager2.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0675q
        /* renamed from: a */
        public void mo4193a(View view) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0675q
        /* renamed from: b */
        public void mo4194b(View view) {
            RecyclerView.C0674p c0674p = (RecyclerView.C0674p) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) c0674p).width == -1 && ((ViewGroup.MarginLayoutParams) c0674p).height == -1) {
                return;
            }
            throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$e */
    /* loaded from: classes.dex */
    public abstract class AbstractC0823e {
        private AbstractC0823e() {
            ViewPager2.this = r1;
        }

        /* synthetic */ AbstractC0823e(ViewPager2 viewPager2, C0819a c0819a) {
            this();
        }

        /* renamed from: a */
        boolean mo4978a() {
            return false;
        }

        /* renamed from: b */
        boolean mo4979b(int i) {
            return false;
        }

        /* renamed from: c */
        boolean mo4980c(int i, Bundle bundle) {
            return false;
        }

        /* renamed from: d */
        boolean mo4981d() {
            return false;
        }

        /* renamed from: e */
        void mo4982e(RecyclerView.AbstractC0662h<?> abstractC0662h) {
        }

        /* renamed from: f */
        void mo4983f(RecyclerView.AbstractC0662h<?> abstractC0662h) {
        }

        /* renamed from: g */
        String mo4984g() {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: h */
        void mo4985h(C0840b c0840b, RecyclerView recyclerView) {
        }

        /* renamed from: i */
        void mo4986i(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        /* renamed from: j */
        void mo4987j(C1098c c1098c) {
        }

        /* renamed from: k */
        boolean mo4988k(int i) {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: l */
        boolean mo4989l(int i, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: m */
        void mo4990m() {
        }

        /* renamed from: n */
        CharSequence mo4991n() {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: o */
        void mo4992o(AccessibilityEvent accessibilityEvent) {
        }

        /* renamed from: p */
        void mo4993p() {
        }

        /* renamed from: q */
        void mo4994q() {
        }

        /* renamed from: r */
        void mo4995r() {
        }

        /* renamed from: s */
        void mo4996s() {
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$f */
    /* loaded from: classes.dex */
    public class C0824f extends AbstractC0823e {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0824f() {
            super(r2, null);
            ViewPager2.this = r2;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823e
        /* renamed from: b */
        public boolean mo4979b(int i) {
            return (i == 8192 || i == 4096) && !ViewPager2.this.mo4949e();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823e
        /* renamed from: d */
        public boolean mo4981d() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823e
        /* renamed from: j */
        public void mo4987j(C1098c c1098c) {
            if (!ViewPager2.this.mo4949e()) {
                c1098c.mo6008T(C1098c.C1099a.f5740n);
                c1098c.mo6008T(C1098c.C1099a.f5739m);
                c1098c.mo6057y0(false);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823e
        /* renamed from: k */
        public boolean mo4988k(int i) {
            if (mo4979b(i)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823e
        /* renamed from: n */
        public CharSequence mo4991n() {
            if (mo4981d()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.viewpager2.widget.ViewPager2$g */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0825g extends RecyclerView.AbstractC0665j {
        private AbstractC0825g() {
        }

        /* synthetic */ AbstractC0825g(C0819a c0819a) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0665j
        /* renamed from: b */
        public final void mo4150b(int i, int i2) {
            mo4149a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0665j
        /* renamed from: c */
        public final void mo4151c(int i, int i2, Object obj) {
            mo4149a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0665j
        /* renamed from: d */
        public final void mo4152d(int i, int i2) {
            mo4149a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0665j
        /* renamed from: e */
        public final void mo4153e(int i, int i2, int i3) {
            mo4149a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0665j
        /* renamed from: f */
        public final void mo4154f(int i, int i2) {
            mo4149a();
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$h */
    /* loaded from: classes.dex */
    public class C0826h extends LinearLayoutManager {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0826h(Context context) {
            super(context);
            ViewPager2.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: C1 */
        public boolean mo3924C1(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: W0 */
        public void mo3961W0(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, C1098c c1098c) {
            super.mo3961W0(c0681v, c0652a0, c1098c);
            ViewPager2.this.f4162u.mo4987j(c1098c);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.recyclerview.widget.LinearLayoutManager
        /* renamed from: X1 */
        public void mo3703X1(RecyclerView.C0652a0 c0652a0, int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.mo3703X1(c0652a0, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: q1 */
        public boolean mo3999q1(RecyclerView.C0681v c0681v, RecyclerView.C0652a0 c0652a0, int i, Bundle bundle) {
            return ViewPager2.this.f4162u.mo4979b(i) ? ViewPager2.this.f4162u.mo4988k(i) : super.mo3999q1(c0681v, c0652a0, i, bundle);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$i */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0827i {
        /* renamed from: a */
        public void mo4976a(int i) {
        }

        /* renamed from: b */
        public void mo4997b(int i, float f, int i2) {
        }

        /* renamed from: c */
        public void mo4977c(int i) {
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$j */
    /* loaded from: classes.dex */
    public class C0828j extends AbstractC0823e {

        /* renamed from: b */
        private final AbstractC1107f f4170b = new C0829a();

        /* renamed from: c */
        private final AbstractC1107f f4171c = new C0830b();

        /* renamed from: d */
        private RecyclerView.AbstractC0665j f4172d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.viewpager2.widget.ViewPager2$j$a */
        /* loaded from: classes.dex */
        public class C0829a implements AbstractC1107f {
            C0829a() {
                C0828j.this = r1;
            }

            @Override // p006b.p028g.p038l.p039f0.AbstractC1107f
            /* renamed from: a */
            public boolean mo5000a(View view, AbstractC1107f.AbstractC1108a abstractC1108a) {
                C0828j.this.mo4998v(((ViewPager2) view).getCurrentItem() + 1);
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.viewpager2.widget.ViewPager2$j$b */
        /* loaded from: classes.dex */
        public class C0830b implements AbstractC1107f {
            C0830b() {
                C0828j.this = r1;
            }

            @Override // p006b.p028g.p038l.p039f0.AbstractC1107f
            /* renamed from: a */
            public boolean mo5000a(View view, AbstractC1107f.AbstractC1108a abstractC1108a) {
                C0828j.this.mo4998v(((ViewPager2) view).getCurrentItem() - 1);
                return true;
            }
        }

        /* renamed from: androidx.viewpager2.widget.ViewPager2$j$c */
        /* loaded from: classes.dex */
        class C0831c extends AbstractC0825g {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0831c() {
                super(null);
                C0828j.this = r1;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0665j
            /* renamed from: a */
            public void mo4149a() {
                C0828j.this.mo4999w();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0828j() {
            super(r2, null);
            ViewPager2.this = r2;
        }

        /* renamed from: t */
        private void m4796t(AccessibilityNodeInfo accessibilityNodeInfo) {
            int i;
            int i2;
            if (ViewPager2.this.getAdapter() == null) {
                i = 0;
            } else if (ViewPager2.this.getOrientation() != 1) {
                i2 = ViewPager2.this.getAdapter().getItemCount();
                i = 0;
                C1098c.m6090H0(accessibilityNodeInfo).mo6021e0(C1098c.C1100b.m6180b(i, i2, false, 0));
            } else {
                i = ViewPager2.this.getAdapter().getItemCount();
            }
            i2 = 0;
            C1098c.m6090H0(accessibilityNodeInfo).mo6021e0(C1098c.C1100b.m6180b(i, i2, false, 0));
        }

        /* renamed from: u */
        private void m4797u(AccessibilityNodeInfo accessibilityNodeInfo) {
            int itemCount;
            RecyclerView.AbstractC0662h adapter = ViewPager2.this.getAdapter();
            if (adapter == null || (itemCount = adapter.getItemCount()) == 0 || !ViewPager2.this.mo4949e()) {
                return;
            }
            if (ViewPager2.this.f4146e > 0) {
                accessibilityNodeInfo.addAction(8192);
            }
            if (ViewPager2.this.f4146e < itemCount - 1) {
                accessibilityNodeInfo.addAction(4096);
            }
            accessibilityNodeInfo.setScrollable(true);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823e
        /* renamed from: a */
        public boolean mo4978a() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823e
        /* renamed from: c */
        public boolean mo4980c(int i, Bundle bundle) {
            return i == 8192 || i == 4096;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823e
        /* renamed from: e */
        public void mo4982e(RecyclerView.AbstractC0662h<?> abstractC0662h) {
            mo4999w();
            if (abstractC0662h != null) {
                abstractC0662h.registerAdapterDataObserver(this.f4172d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823e
        /* renamed from: f */
        public void mo4983f(RecyclerView.AbstractC0662h<?> abstractC0662h) {
            if (abstractC0662h != null) {
                abstractC0662h.unregisterAdapterDataObserver(this.f4172d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823e
        /* renamed from: g */
        public String mo4984g() {
            if (mo4978a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823e
        /* renamed from: h */
        public void mo4985h(C0840b c0840b, RecyclerView recyclerView) {
            C1132w.m6341y0(recyclerView, 2);
            this.f4172d = new C0831c();
            if (C1132w.m6342z(ViewPager2.this) == 0) {
                C1132w.m6341y0(ViewPager2.this, 1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823e
        /* renamed from: i */
        public void mo4986i(AccessibilityNodeInfo accessibilityNodeInfo) {
            m4796t(accessibilityNodeInfo);
            if (Build.VERSION.SDK_INT >= 16) {
                m4797u(accessibilityNodeInfo);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823e
        /* renamed from: l */
        public boolean mo4989l(int i, Bundle bundle) {
            if (mo4980c(i, bundle)) {
                mo4998v(i == 8192 ? ViewPager2.this.getCurrentItem() - 1 : ViewPager2.this.getCurrentItem() + 1);
                return true;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823e
        /* renamed from: m */
        public void mo4990m() {
            mo4999w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823e
        /* renamed from: o */
        public void mo4992o(AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName(mo4984g());
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823e
        /* renamed from: p */
        public void mo4993p() {
            mo4999w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823e
        /* renamed from: q */
        public void mo4994q() {
            mo4999w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823e
        /* renamed from: r */
        public void mo4995r() {
            mo4999w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823e
        /* renamed from: s */
        public void mo4996s() {
            mo4999w();
            if (Build.VERSION.SDK_INT < 21) {
                ViewPager2.this.sendAccessibilityEvent(IjkMediaMeta.FF_PROFILE_H264_INTRA);
            }
        }

        /* renamed from: v */
        void mo4998v(int i) {
            if (ViewPager2.this.mo4949e()) {
                ViewPager2.this.mo4960j(i, true);
            }
        }

        /* renamed from: w */
        void mo4999w() {
            int itemCount;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i = 16908360;
            C1132w.m6307h0(viewPager2, 16908360);
            C1132w.m6307h0(viewPager2, 16908361);
            C1132w.m6307h0(viewPager2, 16908358);
            C1132w.m6307h0(viewPager2, 16908359);
            if (ViewPager2.this.getAdapter() == null || (itemCount = ViewPager2.this.getAdapter().getItemCount()) == 0 || !ViewPager2.this.mo4949e()) {
                return;
            }
            if (ViewPager2.this.getOrientation() != 0) {
                if (ViewPager2.this.f4146e < itemCount - 1) {
                    C1132w.m6311j0(viewPager2, new C1098c.C1099a(16908359, null), null, this.f4170b);
                }
                if (ViewPager2.this.f4146e <= 0) {
                    return;
                }
                C1132w.m6311j0(viewPager2, new C1098c.C1099a(16908358, null), null, this.f4171c);
                return;
            }
            boolean mo4947d = ViewPager2.this.mo4947d();
            int i2 = mo4947d ? 16908360 : 16908361;
            if (mo4947d) {
                i = 16908361;
            }
            if (ViewPager2.this.f4146e < itemCount - 1) {
                C1132w.m6311j0(viewPager2, new C1098c.C1099a(i2, null), null, this.f4170b);
            }
            if (ViewPager2.this.f4146e <= 0) {
                return;
            }
            C1132w.m6311j0(viewPager2, new C1098c.C1099a(i, null), null, this.f4171c);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$k */
    /* loaded from: classes.dex */
    public interface AbstractC0832k {
        /* renamed from: a */
        void mo5001a(View view, float f);
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$l */
    /* loaded from: classes.dex */
    public class C0833l extends C0750p {
        C0833l() {
            ViewPager2.this = r1;
        }

        @Override // androidx.recyclerview.widget.C0750p, androidx.recyclerview.widget.AbstractC0756t
        /* renamed from: f */
        public View mo4550f(RecyclerView.LayoutManager layoutManager) {
            if (ViewPager2.this.mo4944c()) {
                return null;
            }
            return super.mo4550f(layoutManager);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$m */
    /* loaded from: classes.dex */
    public class C0834m extends RecyclerView {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0834m(Context context) {
            super(context);
            ViewPager2.this = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            return ViewPager2.this.f4162u.mo4981d() ? ViewPager2.this.f4162u.mo4991n() : super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.f4146e);
            accessibilityEvent.setToIndex(ViewPager2.this.f4146e);
            ViewPager2.this.f4162u.mo4992o(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.mo4949e() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.mo4949e() && super.onTouchEvent(motionEvent);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$n */
    /* loaded from: classes.dex */
    public static class C0835n extends View.BaseSavedState {
        public static final Parcelable.Creator<C0835n> CREATOR = new C0836a();

        /* renamed from: a */
        int f4179a;

        /* renamed from: b */
        int f4180b;

        /* renamed from: c */
        Parcelable f4181c;

        /* renamed from: androidx.viewpager2.widget.ViewPager2$n$a */
        /* loaded from: classes.dex */
        static class C0836a implements Parcelable.ClassLoaderCreator<C0835n> {
            C0836a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0835n createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C0835n createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return Build.VERSION.SDK_INT >= 24 ? new C0835n(parcel, classLoader) : new C0835n(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C0835n[] newArray(int i) {
                return new C0835n[i];
            }
        }

        C0835n(Parcel parcel) {
            super(parcel);
            m4819l(parcel, null);
        }

        C0835n(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m4819l(parcel, classLoader);
        }

        C0835n(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: l */
        private void m4819l(Parcel parcel, ClassLoader classLoader) {
            this.f4179a = parcel.readInt();
            this.f4180b = parcel.readInt();
            this.f4181c = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f4179a);
            parcel.writeInt(this.f4180b);
            parcel.writeParcelable(this.f4181c, i);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$o */
    /* loaded from: classes.dex */
    public static class RunnableC0837o implements Runnable {

        /* renamed from: a */
        private final int f4182a;

        /* renamed from: b */
        private final RecyclerView f4183b;

        RunnableC0837o(int i, RecyclerView recyclerView) {
            this.f4182a = i;
            this.f4183b = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4183b.mo3905t1(this.f4182a);
        }
    }

    public ViewPager2(Context context) {
        super(context);
        m4742b(context, null);
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m4742b(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m4742b(context, attributeSet);
    }

    /* renamed from: a */
    private RecyclerView.AbstractC0675q m4741a() {
        return new C0822d();
    }

    /* renamed from: b */
    private void m4742b(Context context, AttributeSet attributeSet) {
        this.f4162u = f4142a ? new C0828j() : new C0824f();
        C0834m c0834m = new C0834m(context);
        this.f4152k = c0834m;
        c0834m.setId(C1132w.m6312k());
        this.f4152k.setDescendantFocusability(131072);
        C0826h c0826h = new C0826h(context);
        this.f4149h = c0826h;
        this.f4152k.setLayoutManager(c0826h);
        this.f4152k.setScrollingTouchSlop(1);
        m4745k(context, attributeSet);
        this.f4152k.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f4152k.mo3843j(m4741a());
        C0843e c0843e = new C0843e(this);
        this.f4154m = c0843e;
        this.f4156o = new C0841c(this, c0843e, this.f4152k);
        C0833l c0833l = new C0833l();
        this.f4153l = c0833l;
        c0833l.mo4577b(this.f4152k);
        this.f4152k.mo3847l(this.f4154m);
        C0840b c0840b = new C0840b(3);
        this.f4155n = c0840b;
        this.f4154m.mo5024o(c0840b);
        C0820b c0820b = new C0820b();
        C0821c c0821c = new C0821c();
        this.f4155n.mo5014d(c0820b);
        this.f4155n.mo5014d(c0821c);
        this.f4162u.mo4985h(this.f4155n, this.f4152k);
        this.f4155n.mo5014d(this.f4145d);
        C0842d c0842d = new C0842d(this.f4149h);
        this.f4157p = c0842d;
        this.f4155n.mo5014d(c0842d);
        RecyclerView recyclerView = this.f4152k;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    /* renamed from: f */
    private void m4743f(RecyclerView.AbstractC0662h<?> abstractC0662h) {
        if (abstractC0662h != null) {
            abstractC0662h.registerAdapterDataObserver(this.f4148g);
        }
    }

    /* renamed from: h */
    private void m4744h() {
        RecyclerView.AbstractC0662h adapter;
        if (this.f4150i == -1 || (adapter = getAdapter()) == null) {
            return;
        }
        Parcelable parcelable = this.f4151j;
        if (parcelable != null) {
            if (adapter instanceof AbstractC0818a) {
                ((AbstractC0818a) adapter).mo4943b(parcelable);
            }
            this.f4151j = null;
        }
        int max = Math.max(0, Math.min(this.f4150i, adapter.getItemCount() - 1));
        this.f4146e = max;
        this.f4150i = -1;
        this.f4152k.mo3848l1(max);
        this.f4162u.mo4990m();
    }

    /* renamed from: k */
    private void m4745k(Context context, AttributeSet attributeSet) {
        int[] iArr = C1346a.f6419g;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, 0, 0);
        }
        try {
            setOrientation(obtainStyledAttributes.getInt(C1346a.f6420h, 0));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: l */
    private void m4746l(RecyclerView.AbstractC0662h<?> abstractC0662h) {
        if (abstractC0662h != null) {
            abstractC0662h.unregisterAdapterDataObserver(this.f4148g);
        }
    }

    /* renamed from: c */
    public boolean mo4944c() {
        return this.f4156o.mo5015a();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        return this.f4152k.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        return this.f4152k.canScrollVertically(i);
    }

    /* renamed from: d */
    public boolean mo4947d() {
        return this.f4149h.mo3985k0() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof C0835n) {
            int i = ((C0835n) parcelable).f4179a;
            sparseArray.put(this.f4152k.getId(), sparseArray.get(i));
            sparseArray.remove(i);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        m4744h();
    }

    /* renamed from: e */
    public boolean mo4949e() {
        return this.f4160s;
    }

    /* renamed from: g */
    public void mo4950g() {
        if (this.f4157p.mo5016d() == null) {
            return;
        }
        double mo5018g = this.f4154m.mo5018g();
        int i = (int) mo5018g;
        float f = (float) (mo5018g - i);
        this.f4157p.mo4997b(i, f, Math.round(getPageSize() * f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return this.f4162u.mo4978a() ? this.f4162u.mo4984g() : super.getAccessibilityClassName();
    }

    public RecyclerView.AbstractC0662h getAdapter() {
        return this.f4152k.getAdapter();
    }

    public int getCurrentItem() {
        return this.f4146e;
    }

    public int getItemDecorationCount() {
        return this.f4152k.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f4161t;
    }

    public int getOrientation() {
        return this.f4149h.mo3724y2();
    }

    int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.f4152k;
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
        return this.f4154m.mo5019h();
    }

    /* renamed from: i */
    public void mo4959i(int i, boolean z) {
        if (!mo4944c()) {
            mo4960j(i, z);
            return;
        }
        throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
    }

    /* renamed from: j */
    void mo4960j(int i, boolean z) {
        RecyclerView.AbstractC0662h adapter = getAdapter();
        if (adapter == null) {
            if (this.f4150i == -1) {
                return;
            }
            this.f4150i = Math.max(i, 0);
        } else if (adapter.getItemCount() <= 0) {
        } else {
            int min = Math.min(Math.max(i, 0), adapter.getItemCount() - 1);
            if (min == this.f4146e && this.f4154m.mo5021j()) {
                return;
            }
            int i2 = this.f4146e;
            if (min == i2 && z) {
                return;
            }
            double d = i2;
            this.f4146e = min;
            this.f4162u.mo4994q();
            if (!this.f4154m.mo5021j()) {
                d = this.f4154m.mo5018g();
            }
            this.f4154m.mo5023m(min, z);
            if (!z) {
                this.f4152k.mo3848l1(min);
                return;
            }
            double d2 = min;
            if (Math.abs(d2 - d) <= 3.0d) {
                this.f4152k.mo3905t1(min);
                return;
            }
            this.f4152k.mo3848l1(d2 > d ? min - 3 : min + 3);
            RecyclerView recyclerView = this.f4152k;
            recyclerView.post(new RunnableC0837o(min, recyclerView));
        }
    }

    /* renamed from: m */
    void mo4961m() {
        C0750p c0750p = this.f4153l;
        if (c0750p != null) {
            View mo4550f = c0750p.mo4550f(this.f4149h);
            if (mo4550f == null) {
                return;
            }
            int mo3994o0 = this.f4149h.mo3994o0(mo4550f);
            if (mo3994o0 != this.f4146e && getScrollState() == 0) {
                this.f4155n.mo4977c(mo3994o0);
            }
            this.f4147f = false;
            return;
        }
        throw new IllegalStateException("Design assumption violated.");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f4162u.mo4986i(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.f4152k.getMeasuredWidth();
        int measuredHeight = this.f4152k.getMeasuredHeight();
        this.f4143b.left = getPaddingLeft();
        this.f4143b.right = (i3 - i) - getPaddingRight();
        this.f4143b.top = getPaddingTop();
        this.f4143b.bottom = (i4 - i2) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.f4143b, this.f4144c);
        RecyclerView recyclerView = this.f4152k;
        Rect rect = this.f4144c;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f4147f) {
            mo4961m();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        measureChild(this.f4152k, i, i2);
        int measuredWidth = this.f4152k.getMeasuredWidth();
        int measuredHeight = this.f4152k.getMeasuredHeight();
        int measuredState = this.f4152k.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(ViewGroup.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, measuredState), ViewGroup.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, measuredState << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0835n)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0835n c0835n = (C0835n) parcelable;
        super.onRestoreInstanceState(c0835n.getSuperState());
        this.f4150i = c0835n.f4180b;
        this.f4151j = c0835n.f4181c;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0835n c0835n = new C0835n(super.onSaveInstanceState());
        c0835n.f4179a = this.f4152k.getId();
        int i = this.f4150i;
        if (i == -1) {
            i = this.f4146e;
        }
        c0835n.f4180b = i;
        Parcelable parcelable = this.f4151j;
        if (parcelable == null) {
            RecyclerView.AbstractC0662h adapter = this.f4152k.getAdapter();
            if (adapter instanceof AbstractC0818a) {
                parcelable = ((AbstractC0818a) adapter).mo4942a();
            }
            return c0835n;
        }
        c0835n.f4181c = parcelable;
        return c0835n;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        return this.f4162u.mo4980c(i, bundle) ? this.f4162u.mo4989l(i, bundle) : super.performAccessibilityAction(i, bundle);
    }

    public void setAdapter(RecyclerView.AbstractC0662h abstractC0662h) {
        RecyclerView.AbstractC0662h adapter = this.f4152k.getAdapter();
        this.f4162u.mo4983f(adapter);
        m4746l(adapter);
        this.f4152k.setAdapter(abstractC0662h);
        this.f4146e = 0;
        m4744h();
        this.f4162u.mo4982e(abstractC0662h);
        m4743f(abstractC0662h);
    }

    public void setCurrentItem(int i) {
        mo4959i(i, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        this.f4162u.mo4993p();
    }

    public void setOffscreenPageLimit(int i) {
        if (i >= 1 || i == -1) {
            this.f4161t = i;
            this.f4152k.requestLayout();
            return;
        }
        throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
    }

    public void setOrientation(int i) {
        this.f4149h.mo3696M2(i);
        this.f4162u.mo4995r();
    }

    public void setPageTransformer(AbstractC0832k abstractC0832k) {
        boolean z = this.f4159r;
        if (abstractC0832k != null) {
            if (!z) {
                this.f4158q = this.f4152k.getItemAnimator();
                this.f4159r = true;
            }
            this.f4152k.setItemAnimator(null);
        } else if (z) {
            this.f4152k.setItemAnimator(this.f4158q);
            this.f4158q = null;
            this.f4159r = false;
        }
        if (abstractC0832k == this.f4157p.mo5016d()) {
            return;
        }
        this.f4157p.mo5017e(abstractC0832k);
        mo4950g();
    }

    public void setUserInputEnabled(boolean z) {
        this.f4160s = z;
        this.f4162u.mo4996s();
    }
}
