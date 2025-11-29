package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.AbstractC0046b;
import androidx.activity.AbstractC0047c;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.C0543c;
import androidx.fragment.app.C0581s;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AbstractC0618e;
import androidx.lifecycle.AbstractC0623h;
import androidx.lifecycle.AbstractC0647v;
import androidx.lifecycle.C0646u;
import com.umeng.analytics.pro.C6922o;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p006b.p020d.C0936b;
import p006b.p028g.p034h.C1046a;
import p006b.p028g.p037k.C1083b;
import p006b.p049l.C1231b;

/* renamed from: androidx.fragment.app.j */
/* loaded from: classes.dex */
public abstract class AbstractC0557j {

    /* renamed from: a */
    private static boolean f3093a = false;

    /* renamed from: A */
    private ArrayList<C0540a> f3094A;

    /* renamed from: B */
    private ArrayList<Boolean> f3095B;

    /* renamed from: C */
    private ArrayList<Fragment> f3096C;

    /* renamed from: D */
    private ArrayList<C0567j> f3097D;

    /* renamed from: E */
    private C0571m f3098E;

    /* renamed from: c */
    private boolean f3101c;

    /* renamed from: e */
    ArrayList<C0540a> f3103e;

    /* renamed from: f */
    private ArrayList<Fragment> f3104f;

    /* renamed from: h */
    private OnBackPressedDispatcher f3106h;

    /* renamed from: k */
    private ArrayList<AbstractC0564g> f3109k;

    /* renamed from: p */
    AbstractC0553g<?> f3114p;

    /* renamed from: q */
    AbstractC0550d f3115q;

    /* renamed from: r */
    private Fragment f3116r;

    /* renamed from: s */
    Fragment f3117s;

    /* renamed from: v */
    private boolean f3120v;

    /* renamed from: w */
    private boolean f3121w;

    /* renamed from: x */
    private boolean f3122x;

    /* renamed from: y */
    private boolean f3123y;

    /* renamed from: z */
    private boolean f3124z;

    /* renamed from: b */
    private final ArrayList<AbstractC0565h> f3100b = new ArrayList<>();

    /* renamed from: d */
    private final C0578q f3102d = new C0578q();

    /* renamed from: g */
    private final LayoutInflater$Factory2C0554h f3105g = new LayoutInflater$Factory2C0554h(this);

    /* renamed from: i */
    private final AbstractC0046b f3107i = new C0558a(false);

    /* renamed from: j */
    private final AtomicInteger f3108j = new AtomicInteger();

    /* renamed from: l */
    private ConcurrentHashMap<Fragment, HashSet<C1046a>> f3110l = new ConcurrentHashMap<>();

    /* renamed from: m */
    private final C0581s.AbstractC0588g f3111m = new C0559b();

    /* renamed from: n */
    private final C0555i f3112n = new C0555i(this);

    /* renamed from: o */
    int f3113o = -1;

    /* renamed from: t */
    private C0552f f3118t = null;

    /* renamed from: u */
    private C0552f f3119u = new C0560c();

    /* renamed from: F */
    private Runnable f3099F = new RunnableC0561d();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.j$a */
    /* loaded from: classes.dex */
    public class C0558a extends AbstractC0046b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0558a(boolean z) {
            super(z);
            AbstractC0557j.this = r1;
        }

        @Override // androidx.activity.AbstractC0046b
        /* renamed from: b */
        public void mo25162b() {
            AbstractC0557j.this.m25185o0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.j$b */
    /* loaded from: classes.dex */
    public class C0559b implements C0581s.AbstractC0588g {
        C0559b() {
            AbstractC0557j.this = r1;
        }

        @Override // androidx.fragment.app.C0581s.AbstractC0588g
        /* renamed from: a */
        public void mo25051a(Fragment fragment, C1046a c1046a) {
            if (!c1046a.m22987c()) {
                AbstractC0557j.this.m25246L0(fragment, c1046a);
            }
        }

        @Override // androidx.fragment.app.C0581s.AbstractC0588g
        /* renamed from: b */
        public void mo25050b(Fragment fragment, C1046a c1046a) {
            AbstractC0557j.this.m25211c(fragment, c1046a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.j$c */
    /* loaded from: classes.dex */
    public class C0560c extends C0552f {
        C0560c() {
            AbstractC0557j.this = r1;
        }

        @Override // androidx.fragment.app.C0552f
        /* renamed from: a */
        public Fragment mo25161a(ClassLoader classLoader, String str) {
            AbstractC0553g<?> abstractC0553g = AbstractC0557j.this.f3114p;
            return abstractC0553g.m25327a(abstractC0553g.m25295f(), str, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.j$d */
    /* loaded from: classes.dex */
    public class RunnableC0561d implements Runnable {
        RunnableC0561d() {
            AbstractC0557j.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC0557j.this.m25237Q(true);
        }
    }

    /* renamed from: androidx.fragment.app.j$e */
    /* loaded from: classes.dex */
    public class C0562e extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ ViewGroup f3129a;

        /* renamed from: b */
        final /* synthetic */ View f3130b;

        /* renamed from: c */
        final /* synthetic */ Fragment f3131c;

        C0562e(ViewGroup viewGroup, View view, Fragment fragment) {
            AbstractC0557j.this = r1;
            this.f3129a = viewGroup;
            this.f3130b = view;
            this.f3131c = fragment;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3129a.endViewTransition(this.f3130b);
            animator.removeListener(this);
            Fragment fragment = this.f3131c;
            View view = fragment.mView;
            if (view == null || !fragment.mHidden) {
                return;
            }
            view.setVisibility(8);
        }
    }

    /* renamed from: androidx.fragment.app.j$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0563f {
    }

    /* renamed from: androidx.fragment.app.j$g */
    /* loaded from: classes.dex */
    public interface AbstractC0564g {
        /* renamed from: a */
        void m25160a();
    }

    /* renamed from: androidx.fragment.app.j$h */
    /* loaded from: classes.dex */
    public interface AbstractC0565h {
        /* renamed from: a */
        boolean mo25159a(ArrayList<C0540a> arrayList, ArrayList<Boolean> arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.fragment.app.j$i */
    /* loaded from: classes.dex */
    public class C0566i implements AbstractC0565h {

        /* renamed from: a */
        final String f3133a;

        /* renamed from: b */
        final int f3134b;

        /* renamed from: c */
        final int f3135c;

        C0566i(String str, int i, int i2) {
            AbstractC0557j.this = r1;
            this.f3133a = str;
            this.f3134b = i;
            this.f3135c = i2;
        }

        @Override // androidx.fragment.app.AbstractC0557j.AbstractC0565h
        /* renamed from: a */
        public boolean mo25159a(ArrayList<C0540a> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = AbstractC0557j.this.f3117s;
            if (fragment == null || this.f3134b >= 0 || this.f3133a != null || !fragment.getChildFragmentManager().m25256G0()) {
                return AbstractC0557j.this.m25252I0(arrayList, arrayList2, this.f3133a, this.f3134b, this.f3135c);
            }
            return false;
        }
    }

    /* renamed from: androidx.fragment.app.j$j */
    /* loaded from: classes.dex */
    public static class C0567j implements Fragment.AbstractC0531f {

        /* renamed from: a */
        final boolean f3137a;

        /* renamed from: b */
        final C0540a f3138b;

        /* renamed from: c */
        private int f3139c;

        C0567j(C0540a c0540a, boolean z) {
            this.f3137a = z;
            this.f3138b = c0540a;
        }

        @Override // androidx.fragment.app.Fragment.AbstractC0531f
        /* renamed from: a */
        public void mo25158a() {
            this.f3139c++;
        }

        @Override // androidx.fragment.app.Fragment.AbstractC0531f
        /* renamed from: b */
        public void mo25157b() {
            int i = this.f3139c - 1;
            this.f3139c = i;
            if (i != 0) {
                return;
            }
            this.f3138b.f3046t.m25228U0();
        }

        /* renamed from: c */
        void m25156c() {
            C0540a c0540a = this.f3138b;
            c0540a.f3046t.m25188n(c0540a, this.f3137a, false, false);
        }

        /* renamed from: d */
        void m25155d() {
            boolean z = this.f3139c > 0;
            for (Fragment fragment : this.f3138b.f3046t.m25199h0()) {
                fragment.m25381x490a11e0(null);
                if (z && fragment.isPostponed()) {
                    fragment.startPostponedEnterTransition();
                }
            }
            C0540a c0540a = this.f3138b;
            c0540a.f3046t.m25188n(c0540a, this.f3137a, !z, true);
        }

        /* renamed from: e */
        public boolean m25154e() {
            return this.f3139c == 0;
        }
    }

    /* renamed from: C */
    private void m25265C(Fragment fragment) {
        if (fragment == null || !fragment.equals(m25225W(fragment.mWho))) {
            return;
        }
        fragment.m25383x9ab5812f();
    }

    /* renamed from: H0 */
    private boolean m25254H0(String str, int i, int i2) {
        m25237Q(false);
        m25239P(true);
        Fragment fragment = this.f3117s;
        if (fragment == null || i >= 0 || str != null || !fragment.getChildFragmentManager().m25256G0()) {
            boolean m25252I0 = m25252I0(this.f3094A, this.f3095B, str, i, i2);
            if (m25252I0) {
                this.f3101c = true;
                try {
                    m25242N0(this.f3094A, this.f3095B);
                } finally {
                    m25190m();
                }
            }
            m25209c1();
            m25247L();
            this.f3102d.m25118b();
            return m25252I0;
        }
        return true;
    }

    /* renamed from: J */
    private void m25251J(int i) {
        try {
            this.f3101c = true;
            this.f3102d.m25116d(i);
            m25268A0(i, false);
            this.f3101c = false;
            m25237Q(true);
        } catch (Throwable th) {
            this.f3101c = false;
            throw th;
        }
    }

    /* renamed from: J0 */
    private int m25250J0(ArrayList<C0540a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, C0936b<Fragment> c0936b) {
        int i3 = i2;
        for (int i4 = i2 - 1; i4 >= i; i4--) {
            C0540a c0540a = arrayList.get(i4);
            boolean booleanValue = arrayList2.get(i4).booleanValue();
            if (c0540a.m25342G() && !c0540a.m25344E(arrayList, i4 + 1, i2)) {
                if (this.f3097D == null) {
                    this.f3097D = new ArrayList<>();
                }
                C0567j c0567j = new C0567j(c0540a, booleanValue);
                this.f3097D.add(c0567j);
                c0540a.m25340I(c0567j);
                if (booleanValue) {
                    c0540a.m25334z();
                } else {
                    c0540a.m25348A(false);
                }
                i3--;
                if (i4 != i3) {
                    arrayList.remove(i4);
                    arrayList.add(i3, c0540a);
                }
                m25217a(c0936b);
            }
        }
        return i3;
    }

    /* renamed from: L */
    private void m25247L() {
        if (this.f3124z) {
            this.f3124z = false;
            m25215a1();
        }
    }

    /* renamed from: N */
    private void m25243N() {
        if (!this.f3110l.isEmpty()) {
            for (Fragment fragment : this.f3110l.keySet()) {
                m25196j(fragment);
                m25264C0(fragment, fragment.getStateAfterAnimating());
            }
        }
    }

    /* renamed from: N0 */
    private void m25242N0(ArrayList<C0540a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        m25227V(arrayList, arrayList2);
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!arrayList.get(i).f3195r) {
                if (i2 != i) {
                    m25231T(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (arrayList2.get(i).booleanValue()) {
                    while (i2 < size && arrayList2.get(i2).booleanValue() && !arrayList.get(i2).f3195r) {
                        i2++;
                    }
                }
                m25231T(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 == size) {
            return;
        }
        m25231T(arrayList, arrayList2, i2, size);
    }

    /* renamed from: P */
    private void m25239P(boolean z) {
        if (!this.f3101c) {
            if (this.f3114p == null) {
                if (!this.f3123y) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            } else if (Looper.myLooper() != this.f3114p.m25294g().getLooper()) {
                throw new IllegalStateException("Must be called from main thread of fragment host");
            } else {
                if (!z) {
                    m25192l();
                }
                if (this.f3094A == null) {
                    this.f3094A = new ArrayList<>();
                    this.f3095B = new ArrayList<>();
                }
                this.f3101c = true;
                try {
                    m25227V(null, null);
                    return;
                } finally {
                    this.f3101c = false;
                }
            }
        }
        throw new IllegalStateException("FragmentManager is already executing transactions");
    }

    /* renamed from: P0 */
    private void m25238P0() {
        if (this.f3109k != null) {
            for (int i = 0; i < this.f3109k.size(); i++) {
                this.f3109k.get(i).m25160a();
            }
        }
    }

    /* renamed from: R0 */
    public static int m25234R0(int i) {
        if (i != 4097) {
            if (i == 4099) {
                return C6922o.C6924a.f27513c;
            }
            if (i == 8194) {
                return C6922o.C6924a.f27511a;
            }
            return 0;
        }
        return C6922o.C6924a.f27527q;
    }

    /* renamed from: S */
    private static void m25233S(ArrayList<C0540a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        while (i < i2) {
            C0540a c0540a = arrayList.get(i);
            boolean z = true;
            if (arrayList2.get(i).booleanValue()) {
                c0540a.m25338v(-1);
                if (i != i2 - 1) {
                    z = false;
                }
                c0540a.m25348A(z);
            } else {
                c0540a.m25338v(1);
                c0540a.m25334z();
            }
            i++;
        }
    }

    /* renamed from: T */
    private void m25231T(ArrayList<C0540a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        int i3;
        int i4 = i;
        boolean z = arrayList.get(i4).f3195r;
        ArrayList<Fragment> arrayList3 = this.f3096C;
        if (arrayList3 == null) {
            this.f3096C = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.f3096C.addAll(this.f3102d.m25107m());
        Fragment m25191l0 = m25191l0();
        boolean z2 = false;
        for (int i5 = i4; i5 < i2; i5++) {
            C0540a c0540a = arrayList.get(i5);
            m25191l0 = !arrayList2.get(i5).booleanValue() ? c0540a.m25347B(this.f3096C, m25191l0) : c0540a.m25339J(this.f3096C, m25191l0);
            z2 = z2 || c0540a.f3186i;
        }
        this.f3096C.clear();
        if (!z) {
            C0581s.m25078B(this, arrayList, arrayList2, i, i2, false, this.f3111m);
        }
        m25233S(arrayList, arrayList2, i, i2);
        if (z) {
            C0936b<Fragment> c0936b = new C0936b<>();
            m25217a(c0936b);
            int m25250J0 = m25250J0(arrayList, arrayList2, i, i2, c0936b);
            m25165y0(c0936b);
            i3 = m25250J0;
        } else {
            i3 = i2;
        }
        if (i3 != i4 && z) {
            C0581s.m25078B(this, arrayList, arrayList2, i, i3, true, this.f3111m);
            m25268A0(this.f3113o, true);
        }
        while (i4 < i2) {
            C0540a c0540a2 = arrayList.get(i4);
            if (arrayList2.get(i4).booleanValue() && c0540a2.f3048v >= 0) {
                c0540a2.f3048v = -1;
            }
            c0540a2.m25341H();
            i4++;
        }
        if (z2) {
            m25238P0();
        }
    }

    /* renamed from: V */
    private void m25227V(ArrayList<C0540a> arrayList, ArrayList<Boolean> arrayList2) {
        int indexOf;
        int indexOf2;
        ArrayList<C0567j> arrayList3 = this.f3097D;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i = 0;
        while (i < size) {
            C0567j c0567j = this.f3097D.get(i);
            if (arrayList == null || c0567j.f3137a || (indexOf2 = arrayList.indexOf(c0567j.f3138b)) == -1 || arrayList2 == null || !arrayList2.get(indexOf2).booleanValue()) {
                if (c0567j.m25154e() || (arrayList != null && c0567j.f3138b.m25344E(arrayList, 0, arrayList.size()))) {
                    this.f3097D.remove(i);
                    i--;
                    size--;
                    if (arrayList == null || c0567j.f3137a || (indexOf = arrayList.indexOf(c0567j.f3138b)) == -1 || arrayList2 == null || !arrayList2.get(indexOf).booleanValue()) {
                        c0567j.m25155d();
                    }
                }
                i++;
            } else {
                this.f3097D.remove(i);
                i--;
                size--;
            }
            c0567j.m25156c();
            i++;
        }
    }

    /* renamed from: Y0 */
    private void m25220Y0(Fragment fragment) {
        ViewGroup m25203f0 = m25203f0(fragment);
        if (m25203f0 != null) {
            int i = C1231b.f6006b;
            if (m25203f0.getTag(i) == null) {
                m25203f0.setTag(i, fragment);
            }
            ((Fragment) m25203f0.getTag(i)).setNextAnim(fragment.getNextAnim());
        }
    }

    /* renamed from: a */
    private void m25217a(C0936b<Fragment> c0936b) {
        int i = this.f3113o;
        if (i < 1) {
            return;
        }
        int min = Math.min(i, 3);
        for (Fragment fragment : this.f3102d.m25107m()) {
            if (fragment.mState < min) {
                m25264C0(fragment, min);
                if (fragment.mView != null && !fragment.mHidden && fragment.mIsNewlyAdded) {
                    c0936b.add(fragment);
                }
            }
        }
    }

    /* renamed from: a0 */
    private void m25216a0() {
        if (this.f3097D != null) {
            while (!this.f3097D.isEmpty()) {
                this.f3097D.remove(0).m25155d();
            }
        }
    }

    /* renamed from: a1 */
    private void m25215a1() {
        for (Fragment fragment : this.f3102d.m25109k()) {
            if (fragment != null) {
                m25260E0(fragment);
            }
        }
    }

    /* renamed from: b0 */
    private boolean m25213b0(ArrayList<C0540a> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.f3100b) {
            if (this.f3100b.isEmpty()) {
                return false;
            }
            int size = this.f3100b.size();
            boolean z = false;
            for (int i = 0; i < size; i++) {
                z |= this.f3100b.get(i).mo25159a(arrayList, arrayList2);
            }
            this.f3100b.clear();
            this.f3114p.m25294g().removeCallbacks(this.f3099F);
            return z;
        }
    }

    /* renamed from: b1 */
    private void m25212b1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C1083b("FragmentManager"));
        AbstractC0553g<?> abstractC0553g = this.f3114p;
        try {
            if (abstractC0553g != null) {
                abstractC0553g.mo25292i("  ", null, printWriter, new String[0]);
            } else {
                m25245M("  ", null, printWriter, new String[0]);
            }
        } catch (Exception e) {
            Log.e("FragmentManager", "Failed dumping state", e);
        }
        throw runtimeException;
    }

    /* renamed from: c1 */
    private void m25209c1() {
        synchronized (this.f3100b) {
            boolean z = true;
            if (!this.f3100b.isEmpty()) {
                this.f3107i.m27515f(true);
                return;
            }
            AbstractC0046b abstractC0046b = this.f3107i;
            if (m25210c0() <= 0 || !m25175t0(this.f3116r)) {
                z = false;
            }
            abstractC0046b.m27515f(z);
        }
    }

    /* renamed from: d0 */
    private C0571m m25207d0(Fragment fragment) {
        return this.f3098E.m25148i(fragment);
    }

    /* renamed from: f0 */
    private ViewGroup m25203f0(Fragment fragment) {
        if (fragment.mContainerId > 0 && this.f3115q.mo25297c()) {
            View mo25298b = this.f3115q.mo25298b(fragment.mContainerId);
            if (mo25298b instanceof ViewGroup) {
                return (ViewGroup) mo25298b;
            }
        }
        return null;
    }

    /* renamed from: j */
    private void m25196j(Fragment fragment) {
        HashSet<C1046a> hashSet = this.f3110l.get(fragment);
        if (hashSet != null) {
            Iterator<C1046a> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().m22989a();
            }
            hashSet.clear();
            m25184p(fragment);
            this.f3110l.remove(fragment);
        }
    }

    /* renamed from: l */
    private void m25192l() {
        if (!m25171v0()) {
            return;
        }
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
    }

    /* renamed from: m */
    private void m25190m() {
        this.f3101c = false;
        this.f3095B.clear();
        this.f3094A.clear();
    }

    /* renamed from: m0 */
    public static Fragment m25189m0(View view) {
        Object tag = view.getTag(C1231b.f6005a);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    /* renamed from: o */
    private void m25186o(Fragment fragment) {
        Animator animator;
        if (fragment.mView != null) {
            C0543c.C0548d m25329b = C0543c.m25329b(this.f3114p.m25295f(), this.f3115q, fragment, !fragment.mHidden);
            if (m25329b == null || (animator = m25329b.f3075b) == null) {
                if (m25329b != null) {
                    fragment.mView.startAnimation(m25329b.f3074a);
                    m25329b.f3074a.start();
                }
                fragment.mView.setVisibility((!fragment.mHidden || fragment.isHideReplaced()) ? 0 : 8);
                if (fragment.isHideReplaced()) {
                    fragment.setHideReplaced(false);
                }
            } else {
                animator.setTarget(fragment.mView);
                if (!fragment.mHidden) {
                    fragment.mView.setVisibility(0);
                } else if (fragment.isHideReplaced()) {
                    fragment.setHideReplaced(false);
                } else {
                    ViewGroup viewGroup = fragment.mContainer;
                    View view = fragment.mView;
                    viewGroup.startViewTransition(view);
                    m25329b.f3075b.addListener(new C0562e(viewGroup, view, fragment));
                }
                m25329b.f3075b.start();
            }
        }
        if (fragment.mAdded && m25177s0(fragment)) {
            this.f3120v = true;
        }
        fragment.mHiddenChanged = false;
        fragment.onHiddenChanged(fragment.mHidden);
    }

    /* renamed from: p */
    private void m25184p(Fragment fragment) {
        fragment.performDestroyView();
        this.f3112n.m25270n(fragment, false);
        fragment.mContainer = null;
        fragment.mView = null;
        fragment.mViewLifecycleOwner = null;
        fragment.mViewLifecycleOwnerLiveData.mo22258l(null);
        fragment.mInLayout = false;
    }

    /* renamed from: r0 */
    public static boolean m25179r0(int i) {
        return f3093a || Log.isLoggable("FragmentManager", i);
    }

    /* renamed from: s0 */
    private boolean m25177s0(Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.m25194k();
    }

    /* renamed from: x0 */
    private void m25167x0(C0575o c0575o) {
        Fragment m25131i = c0575o.m25131i();
        if (!this.f3102d.m25117c(m25131i.mWho)) {
            return;
        }
        if (m25179r0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + m25131i);
        }
        this.f3102d.m25105o(c0575o);
        m25240O0(m25131i);
    }

    /* renamed from: y0 */
    private void m25165y0(C0936b<Fragment> c0936b) {
        int size = c0936b.size();
        for (int i = 0; i < size; i++) {
            Fragment m23628i = c0936b.m23628i(i);
            if (!m23628i.mAdded) {
                View requireView = m23628i.requireView();
                m23628i.mPostponedAlpha = requireView.getAlpha();
                requireView.setAlpha(0.0f);
            }
        }
    }

    /* renamed from: A */
    public boolean m25269A(MenuItem menuItem) {
        if (this.f3113o < 1) {
            return false;
        }
        for (Fragment fragment : this.f3102d.m25107m()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: A0 */
    public void m25268A0(int i, boolean z) {
        AbstractC0553g<?> abstractC0553g;
        if (this.f3114p != null || i == -1) {
            if (!z && i == this.f3113o) {
                return;
            }
            this.f3113o = i;
            for (Fragment fragment : this.f3102d.m25107m()) {
                m25163z0(fragment);
            }
            for (Fragment fragment2 : this.f3102d.m25109k()) {
                if (fragment2 != null && !fragment2.mIsNewlyAdded) {
                    m25163z0(fragment2);
                }
            }
            m25215a1();
            if (!this.f3120v || (abstractC0553g = this.f3114p) == null || this.f3113o != 4) {
                return;
            }
            abstractC0553g.mo25284q();
            this.f3120v = false;
            return;
        }
        throw new IllegalStateException("No activity");
    }

    /* renamed from: B */
    public void m25267B(Menu menu) {
        if (this.f3113o < 1) {
            return;
        }
        for (Fragment fragment : this.f3102d.m25107m()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    /* renamed from: B0 */
    public void m25266B0(Fragment fragment) {
        m25264C0(fragment, this.f3113o);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
        if (r2 != 3) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00eb  */
    /* renamed from: C0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m25264C0(Fragment fragment, int i) {
        Fragment m25225W;
        ViewGroup viewGroup;
        C0575o m25108l = this.f3102d.m25108l(fragment.mWho);
        int i2 = 1;
        if (m25108l == null) {
            m25108l = new C0575o(this.f3112n, fragment);
            m25108l.m25122r(1);
        }
        int min = Math.min(i, m25108l.m25137c());
        int i3 = fragment.mState;
        C0543c.C0548d c0548d = null;
        if (i3 <= min) {
            if (i3 < min && !this.f3110l.isEmpty()) {
                m25196j(fragment);
            }
            int i4 = fragment.mState;
            if (i4 != -1) {
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                        }
                        if (min > 2) {
                            m25108l.m25121s();
                        }
                        if (min > 3) {
                            m25108l.m25127m();
                        }
                    }
                    if (min > -1) {
                        m25108l.m25132h();
                    }
                    if (min > 1) {
                        m25108l.m25135e(this.f3115q);
                        m25108l.m25139a();
                        m25108l.m25128l();
                    }
                    if (min > 2) {
                    }
                    if (min > 3) {
                    }
                }
            } else if (min > -1) {
                if (m25179r0(3)) {
                    Log.d("FragmentManager", "moveto ATTACHED: " + fragment);
                }
                Fragment fragment2 = fragment.mTarget;
                if (fragment2 != null) {
                    if (!fragment2.equals(m25225W(fragment2.mWho))) {
                        throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTarget + " that does not belong to this FragmentManager!");
                    }
                    Fragment fragment3 = fragment.mTarget;
                    if (fragment3.mState < 1) {
                        m25264C0(fragment3, 1);
                    }
                    fragment.mTargetWho = fragment.mTarget.mWho;
                    fragment.mTarget = null;
                }
                String str = fragment.mTargetWho;
                if (str != null) {
                    Fragment m25225W2 = m25225W(str);
                    if (m25225W2 == null) {
                        throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTargetWho + " that does not belong to this FragmentManager!");
                    } else if (m25225W2.mState < 1) {
                        m25264C0(m25225W2, 1);
                    }
                }
                m25108l.m25138b(this.f3114p, this, this.f3116r);
            }
            if (min > 0) {
                m25108l.m25136d();
            }
            if (min > -1) {
            }
            if (min > 1) {
            }
            if (min > 2) {
            }
            if (min > 3) {
            }
        } else if (i3 > min) {
            if (i3 != 0) {
                boolean z = false;
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 == 4) {
                                if (min < 4) {
                                    m25108l.m25130j();
                                }
                            }
                        }
                        if (min < 3) {
                            m25108l.m25120t();
                        }
                    }
                    if (min < 2) {
                        if (m25179r0(3)) {
                            Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + fragment);
                        }
                        if (fragment.mView != null && this.f3114p.mo25288m(fragment) && fragment.mSavedViewState == null) {
                            m25108l.m25123q();
                        }
                        View view = fragment.mView;
                        if (view != null && (viewGroup = fragment.mContainer) != null) {
                            viewGroup.endViewTransition(view);
                            fragment.mView.clearAnimation();
                            if (!fragment.isRemovingParent()) {
                                if (this.f3113o > -1 && !this.f3123y && fragment.mView.getVisibility() == 0 && fragment.mPostponedAlpha >= 0.0f) {
                                    c0548d = C0543c.m25329b(this.f3114p.m25295f(), this.f3115q, fragment, false);
                                }
                                fragment.mPostponedAlpha = 0.0f;
                                ViewGroup viewGroup2 = fragment.mContainer;
                                View view2 = fragment.mView;
                                if (c0548d != null) {
                                    fragment.setStateAfterAnimating(min);
                                    C0543c.m25330a(fragment, c0548d, this.f3111m);
                                }
                                viewGroup2.removeView(view2);
                                if (viewGroup2 != fragment.mContainer) {
                                    return;
                                }
                            }
                        }
                        if (this.f3110l.get(fragment) == null) {
                            m25184p(fragment);
                        } else {
                            fragment.setStateAfterAnimating(min);
                        }
                    }
                }
                if (min < 1) {
                    if (fragment.mRemoving && !fragment.isInBackStack()) {
                        z = true;
                    }
                    if (z || this.f3098E.m25142o(fragment)) {
                        m25167x0(m25108l);
                    } else {
                        String str2 = fragment.mTargetWho;
                        if (str2 != null && (m25225W = m25225W(str2)) != null && m25225W.getRetainInstance()) {
                            fragment.mTarget = m25225W;
                        }
                    }
                    if (this.f3110l.get(fragment) != null) {
                        fragment.setStateAfterAnimating(min);
                        if (i2 < 0) {
                            m25108l.m25133g(this.f3098E);
                        }
                        min = i2;
                    } else {
                        m25108l.m25134f(this.f3114p, this.f3098E);
                    }
                }
            }
            i2 = min;
            if (i2 < 0) {
            }
            min = i2;
        }
        if (fragment.mState != min) {
            if (m25179r0(3)) {
                Log.d("FragmentManager", "moveToState: Fragment state for " + fragment + " not updated inline; expected state " + min + " found " + fragment.mState);
            }
            fragment.mState = min;
        }
    }

    /* renamed from: D */
    public void m25263D() {
        m25251J(3);
    }

    /* renamed from: D0 */
    public void m25262D0() {
        if (this.f3114p == null) {
            return;
        }
        this.f3121w = false;
        this.f3122x = false;
        for (Fragment fragment : this.f3102d.m25107m()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    /* renamed from: E */
    public void m25261E(boolean z) {
        for (Fragment fragment : this.f3102d.m25107m()) {
            if (fragment != null) {
                fragment.m25384xe1d54fb5(z);
            }
        }
    }

    /* renamed from: E0 */
    public void m25260E0(Fragment fragment) {
        if (fragment.mDeferStart) {
            if (this.f3101c) {
                this.f3124z = true;
                return;
            }
            fragment.mDeferStart = false;
            m25264C0(fragment, this.f3113o);
        }
    }

    /* renamed from: F */
    public boolean m25259F(Menu menu) {
        boolean z = false;
        if (this.f3113o < 1) {
            return false;
        }
        for (Fragment fragment : this.f3102d.m25107m()) {
            if (fragment != null && fragment.performPrepareOptionsMenu(menu)) {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: F0 */
    public void m25258F0(int i, int i2) {
        if (i >= 0) {
            m25241O(new C0566i(null, i, i2), false);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i);
    }

    /* renamed from: G */
    public void m25257G() {
        m25209c1();
        m25265C(this.f3117s);
    }

    /* renamed from: G0 */
    public boolean m25256G0() {
        return m25254H0(null, -1, 0);
    }

    /* renamed from: H */
    public void m25255H() {
        this.f3121w = false;
        this.f3122x = false;
        m25251J(4);
    }

    /* renamed from: I */
    public void m25253I() {
        this.f3121w = false;
        this.f3122x = false;
        m25251J(3);
    }

    /* renamed from: I0 */
    boolean m25252I0(ArrayList<C0540a> arrayList, ArrayList<Boolean> arrayList2, String str, int i, int i2) {
        int i3;
        ArrayList<C0540a> arrayList3 = this.f3103e;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i < 0 && (i2 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f3103e.remove(size));
            arrayList2.add(Boolean.TRUE);
        } else {
            if (str != null || i >= 0) {
                int size2 = arrayList3.size() - 1;
                while (size2 >= 0) {
                    C0540a c0540a = this.f3103e.get(size2);
                    if ((str != null && str.equals(c0540a.m25346C())) || (i >= 0 && i == c0540a.f3048v)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    return false;
                }
                if ((i2 & 1) != 0) {
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        C0540a c0540a2 = this.f3103e.get(size2);
                        if (str == null || !str.equals(c0540a2.m25346C())) {
                            if (i < 0 || i != c0540a2.f3048v) {
                                break;
                            }
                        }
                    }
                }
                i3 = size2;
            } else {
                i3 = -1;
            }
            if (i3 == this.f3103e.size() - 1) {
                return false;
            }
            for (int size3 = this.f3103e.size() - 1; size3 > i3; size3--) {
                arrayList.add(this.f3103e.remove(size3));
                arrayList2.add(Boolean.TRUE);
            }
        }
        return true;
    }

    /* renamed from: K */
    public void m25249K() {
        this.f3122x = true;
        m25251J(2);
    }

    /* renamed from: K0 */
    public void m25248K0(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager != this) {
            m25212b1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, fragment.mWho);
    }

    /* renamed from: L0 */
    void m25246L0(Fragment fragment, C1046a c1046a) {
        HashSet<C1046a> hashSet = this.f3110l.get(fragment);
        if (hashSet == null || !hashSet.remove(c1046a) || !hashSet.isEmpty()) {
            return;
        }
        this.f3110l.remove(fragment);
        if (fragment.mState >= 3) {
            return;
        }
        m25184p(fragment);
        m25264C0(fragment, fragment.getStateAfterAnimating());
    }

    /* renamed from: M */
    public void m25245M(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f3102d.m25115e(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.f3104f;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i = 0; i < size2; i++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(this.f3104f.get(i).toString());
            }
        }
        ArrayList<C0540a> arrayList2 = this.f3103e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i2 = 0; i2 < size; i2++) {
                C0540a c0540a = this.f3103e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(c0540a.toString());
                c0540a.m25336x(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f3108j.get());
        synchronized (this.f3100b) {
            int size3 = this.f3100b.size();
            if (size3 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i3 = 0; i3 < size3; i3++) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i3);
                    printWriter.print(": ");
                    printWriter.println(this.f3100b.get(i3));
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f3114p);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f3115q);
        if (this.f3116r != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f3116r);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f3113o);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f3121w);
        printWriter.print(" mStopped=");
        printWriter.print(this.f3122x);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f3123y);
        if (this.f3120v) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f3120v);
        }
    }

    /* renamed from: M0 */
    public void m25244M0(Fragment fragment) {
        if (m25179r0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean z = !fragment.isInBackStack();
        if (!fragment.mDetached || z) {
            this.f3102d.m25104p(fragment);
            if (m25177s0(fragment)) {
                this.f3120v = true;
            }
            fragment.mRemoving = true;
            m25220Y0(fragment);
        }
    }

    /* renamed from: O */
    public void m25241O(AbstractC0565h abstractC0565h, boolean z) {
        if (!z) {
            if (this.f3114p == null) {
                if (!this.f3123y) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            m25192l();
        }
        synchronized (this.f3100b) {
            if (this.f3114p == null) {
                if (!z) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
                return;
            }
            this.f3100b.add(abstractC0565h);
            m25228U0();
        }
    }

    /* renamed from: O0 */
    public void m25240O0(Fragment fragment) {
        if (m25171v0()) {
            if (!m25179r0(2)) {
                return;
            }
            Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
        } else if (!this.f3098E.m25143n(fragment) || !m25179r0(2)) {
        } else {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    /* renamed from: Q */
    public boolean m25237Q(boolean z) {
        m25239P(z);
        boolean z2 = false;
        while (m25213b0(this.f3094A, this.f3095B)) {
            this.f3101c = true;
            try {
                m25242N0(this.f3094A, this.f3095B);
                m25190m();
                z2 = true;
            } catch (Throwable th) {
                m25190m();
                throw th;
            }
        }
        m25209c1();
        m25247L();
        this.f3102d.m25118b();
        return z2;
    }

    /* renamed from: Q0 */
    public void m25236Q0(Parcelable parcelable) {
        C0575o c0575o;
        if (parcelable == null) {
            return;
        }
        C0569l c0569l = (C0569l) parcelable;
        if (c0569l.f3140a == null) {
            return;
        }
        this.f3102d.m25103q();
        Iterator<C0573n> it = c0569l.f3140a.iterator();
        while (it.hasNext()) {
            C0573n next = it.next();
            if (next != null) {
                Fragment m25149h = this.f3098E.m25149h(next.f3153b);
                if (m25149h != null) {
                    if (m25179r0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + m25149h);
                    }
                    c0575o = new C0575o(this.f3112n, m25149h, next);
                } else {
                    c0575o = new C0575o(this.f3112n, this.f3114p.m25295f().getClassLoader(), m25201g0(), next);
                }
                Fragment m25131i = c0575o.m25131i();
                m25131i.mFragmentManager = this;
                if (m25179r0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + m25131i.mWho + "): " + m25131i);
                }
                c0575o.m25129k(this.f3114p.m25295f().getClassLoader());
                this.f3102d.m25106n(c0575o);
                c0575o.m25122r(this.f3113o);
            }
        }
        for (Fragment fragment : this.f3098E.m25146k()) {
            if (!this.f3102d.m25117c(fragment.mWho)) {
                if (m25179r0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + c0569l.f3140a);
                }
                m25264C0(fragment, 1);
                fragment.mRemoving = true;
                m25264C0(fragment, -1);
            }
        }
        this.f3102d.m25102r(c0569l.f3141b);
        if (c0569l.f3142c != null) {
            this.f3103e = new ArrayList<>(c0569l.f3142c.length);
            int i = 0;
            while (true) {
                C0541b[] c0541bArr = c0569l.f3142c;
                if (i >= c0541bArr.length) {
                    break;
                }
                C0540a m25333n = c0541bArr[i].m25333n(this);
                if (m25179r0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i + " (index " + m25333n.f3048v + "): " + m25333n);
                    PrintWriter printWriter = new PrintWriter(new C1083b("FragmentManager"));
                    m25333n.m25335y("  ", printWriter, false);
                    printWriter.close();
                }
                this.f3103e.add(m25333n);
                i++;
            }
        } else {
            this.f3103e = null;
        }
        this.f3108j.set(c0569l.f3143d);
        String str = c0569l.f3144e;
        if (str == null) {
            return;
        }
        Fragment m25225W = m25225W(str);
        this.f3117s = m25225W;
        m25265C(m25225W);
    }

    /* renamed from: R */
    public void m25235R(AbstractC0565h abstractC0565h, boolean z) {
        if (!z || (this.f3114p != null && !this.f3123y)) {
            m25239P(z);
            if (abstractC0565h.mo25159a(this.f3094A, this.f3095B)) {
                this.f3101c = true;
                try {
                    m25242N0(this.f3094A, this.f3095B);
                } finally {
                    m25190m();
                }
            }
            m25209c1();
            m25247L();
            this.f3102d.m25118b();
        }
    }

    /* renamed from: S0 */
    public Parcelable m25232S0() {
        int size;
        m25216a0();
        m25243N();
        m25237Q(true);
        this.f3121w = true;
        ArrayList<C0573n> m25101s = this.f3102d.m25101s();
        C0541b[] c0541bArr = null;
        if (m25101s.isEmpty()) {
            if (m25179r0(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        ArrayList<String> m25100t = this.f3102d.m25100t();
        ArrayList<C0540a> arrayList = this.f3103e;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            c0541bArr = new C0541b[size];
            for (int i = 0; i < size; i++) {
                c0541bArr[i] = new C0541b(this.f3103e.get(i));
                if (m25179r0(2)) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i + ": " + this.f3103e.get(i));
                }
            }
        }
        C0569l c0569l = new C0569l();
        c0569l.f3140a = m25101s;
        c0569l.f3141b = m25100t;
        c0569l.f3142c = c0541bArr;
        c0569l.f3143d = this.f3108j.get();
        Fragment fragment = this.f3117s;
        if (fragment != null) {
            c0569l.f3144e = fragment.mWho;
        }
        return c0569l;
    }

    /* renamed from: T0 */
    public Fragment.C0532g m25230T0(Fragment fragment) {
        C0575o m25108l = this.f3102d.m25108l(fragment.mWho);
        if (m25108l == null || !m25108l.m25131i().equals(fragment)) {
            m25212b1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        return m25108l.m25125o();
    }

    /* renamed from: U */
    public boolean m25229U() {
        boolean m25237Q = m25237Q(true);
        m25216a0();
        return m25237Q;
    }

    /* renamed from: U0 */
    void m25228U0() {
        synchronized (this.f3100b) {
            ArrayList<C0567j> arrayList = this.f3097D;
            boolean z = false;
            boolean z2 = arrayList != null && !arrayList.isEmpty();
            if (this.f3100b.size() == 1) {
                z = true;
            }
            if (z2 || z) {
                this.f3114p.m25294g().removeCallbacks(this.f3099F);
                this.f3114p.m25294g().post(this.f3099F);
                m25209c1();
            }
        }
    }

    /* renamed from: V0 */
    public void m25226V0(Fragment fragment, boolean z) {
        ViewGroup m25203f0 = m25203f0(fragment);
        if (m25203f0 == null || !(m25203f0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) m25203f0).setDrawDisappearingViewsLast(!z);
    }

    /* renamed from: W */
    public Fragment m25225W(String str) {
        return this.f3102d.m25114f(str);
    }

    /* renamed from: W0 */
    public void m25224W0(Fragment fragment, AbstractC0618e.EnumC0620b enumC0620b) {
        if (fragment.equals(m25225W(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = enumC0620b;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: X */
    public Fragment m25223X(int i) {
        return this.f3102d.m25113g(i);
    }

    /* renamed from: X0 */
    public void m25222X0(Fragment fragment) {
        if (fragment == null || (fragment.equals(m25225W(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.f3117s;
            this.f3117s = fragment;
            m25265C(fragment2);
            m25265C(this.f3117s);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: Y */
    public Fragment m25221Y(String str) {
        return this.f3102d.m25112h(str);
    }

    /* renamed from: Z */
    public Fragment m25219Z(String str) {
        return this.f3102d.m25111i(str);
    }

    /* renamed from: Z0 */
    public void m25218Z0(Fragment fragment) {
        if (m25179r0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    /* renamed from: b */
    public void m25214b(C0540a c0540a) {
        if (this.f3103e == null) {
            this.f3103e = new ArrayList<>();
        }
        this.f3103e.add(c0540a);
    }

    /* renamed from: c */
    void m25211c(Fragment fragment, C1046a c1046a) {
        if (this.f3110l.get(fragment) == null) {
            this.f3110l.put(fragment, new HashSet<>());
        }
        this.f3110l.get(fragment).add(c1046a);
    }

    /* renamed from: c0 */
    public int m25210c0() {
        ArrayList<C0540a> arrayList = this.f3103e;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* renamed from: d */
    public void m25208d(Fragment fragment) {
        if (m25179r0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        m25169w0(fragment);
        if (!fragment.mDetached) {
            this.f3102d.m25119a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (!m25177s0(fragment)) {
                return;
            }
            this.f3120v = true;
        }
    }

    /* renamed from: e */
    public void m25206e(Fragment fragment) {
        if (m25171v0()) {
            if (!m25179r0(2)) {
                return;
            }
            Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
        } else if (!this.f3098E.m25151f(fragment) || !m25179r0(2)) {
        } else {
            Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
        }
    }

    /* renamed from: e0 */
    public Fragment m25205e0(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment m25225W = m25225W(string);
        if (m25225W == null) {
            m25212b1(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return m25225W;
    }

    /* renamed from: f */
    public int m25204f() {
        return this.f3108j.getAndIncrement();
    }

    /* renamed from: g */
    public void m25202g(AbstractC0553g<?> abstractC0553g, AbstractC0550d abstractC0550d, Fragment fragment) {
        if (this.f3114p == null) {
            this.f3114p = abstractC0553g;
            this.f3115q = abstractC0550d;
            this.f3116r = fragment;
            if (fragment != null) {
                m25209c1();
            }
            if (abstractC0553g instanceof AbstractC0047c) {
                AbstractC0047c abstractC0047c = (AbstractC0047c) abstractC0553g;
                OnBackPressedDispatcher mo25360d = abstractC0047c.mo25360d();
                this.f3106h = mo25360d;
                AbstractC0623h abstractC0623h = abstractC0047c;
                if (fragment != null) {
                    abstractC0623h = fragment;
                }
                mo25360d.m27522a(abstractC0623h, this.f3107i);
            }
            this.f3098E = fragment != null ? fragment.mFragmentManager.m25207d0(fragment) : abstractC0553g instanceof AbstractC0647v ? C0571m.m25147j(((AbstractC0647v) abstractC0553g).getViewModelStore()) : new C0571m(false);
            return;
        }
        throw new IllegalStateException("Already attached");
    }

    /* renamed from: g0 */
    public C0552f m25201g0() {
        C0552f c0552f = this.f3118t;
        if (c0552f != null) {
            return c0552f;
        }
        Fragment fragment = this.f3116r;
        return fragment != null ? fragment.mFragmentManager.m25201g0() : this.f3119u;
    }

    /* renamed from: h */
    public void m25200h(Fragment fragment) {
        if (m25179r0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f3102d.m25119a(fragment);
            if (m25179r0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (!m25177s0(fragment)) {
                return;
            }
            this.f3120v = true;
        }
    }

    /* renamed from: h0 */
    public List<Fragment> m25199h0() {
        return this.f3102d.m25107m();
    }

    /* renamed from: i */
    public AbstractC0579r m25198i() {
        return new C0540a(this);
    }

    /* renamed from: i0 */
    public LayoutInflater.Factory2 m25197i0() {
        return this.f3105g;
    }

    /* renamed from: j0 */
    public C0555i m25195j0() {
        return this.f3112n;
    }

    /* renamed from: k */
    boolean m25194k() {
        boolean z = false;
        for (Fragment fragment : this.f3102d.m25109k()) {
            if (fragment != null) {
                z = m25177s0(fragment);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k0 */
    public Fragment m25193k0() {
        return this.f3116r;
    }

    /* renamed from: l0 */
    public Fragment m25191l0() {
        return this.f3117s;
    }

    /* renamed from: n */
    void m25188n(C0540a c0540a, boolean z, boolean z2, boolean z3) {
        if (z) {
            c0540a.m25348A(z3);
        } else {
            c0540a.m25334z();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(c0540a);
        arrayList2.add(Boolean.valueOf(z));
        if (z2) {
            C0581s.m25078B(this, arrayList, arrayList2, 0, 1, true, this.f3111m);
        }
        if (z3) {
            m25268A0(this.f3113o, true);
        }
        for (Fragment fragment : this.f3102d.m25109k()) {
            if (fragment != null && fragment.mView != null && fragment.mIsNewlyAdded && c0540a.m25345D(fragment.mContainerId)) {
                float f = fragment.mPostponedAlpha;
                if (f > 0.0f) {
                    fragment.mView.setAlpha(f);
                }
                if (z3) {
                    fragment.mPostponedAlpha = 0.0f;
                } else {
                    fragment.mPostponedAlpha = -1.0f;
                    fragment.mIsNewlyAdded = false;
                }
            }
        }
    }

    /* renamed from: n0 */
    public C0646u m25187n0(Fragment fragment) {
        return this.f3098E.m25145l(fragment);
    }

    /* renamed from: o0 */
    void m25185o0() {
        m25237Q(true);
        if (this.f3107i.m27518c()) {
            m25256G0();
        } else {
            this.f3106h.m27520c();
        }
    }

    /* renamed from: p0 */
    public void m25183p0(Fragment fragment) {
        if (m25179r0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (!fragment.mHidden) {
            fragment.mHidden = true;
            fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
            m25220Y0(fragment);
        }
    }

    /* renamed from: q */
    public void m25182q(Fragment fragment) {
        if (m25179r0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (!fragment.mDetached) {
            fragment.mDetached = true;
            if (!fragment.mAdded) {
                return;
            }
            if (m25179r0(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f3102d.m25104p(fragment);
            if (m25177s0(fragment)) {
                this.f3120v = true;
            }
            m25220Y0(fragment);
        }
    }

    /* renamed from: q0 */
    public boolean m25181q0() {
        return this.f3123y;
    }

    /* renamed from: r */
    public void m25180r() {
        this.f3121w = false;
        this.f3122x = false;
        m25251J(2);
    }

    /* renamed from: s */
    public void m25178s(Configuration configuration) {
        for (Fragment fragment : this.f3102d.m25107m()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
            }
        }
    }

    /* renamed from: t */
    public boolean m25176t(MenuItem menuItem) {
        if (this.f3113o < 1) {
            return false;
        }
        for (Fragment fragment : this.f3102d.m25107m()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: t0 */
    public boolean m25175t0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        AbstractC0557j abstractC0557j = fragment.mFragmentManager;
        return fragment.equals(abstractC0557j.m25191l0()) && m25175t0(abstractC0557j.f3116r);
    }

    public String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f3116r;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            obj = this.f3116r;
        } else {
            AbstractC0553g<?> abstractC0553g = this.f3114p;
            if (abstractC0553g == null) {
                sb.append("null");
                sb.append("}}");
                return sb.toString();
            }
            sb.append(abstractC0553g.getClass().getSimpleName());
            sb.append("{");
            obj = this.f3114p;
        }
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        sb.append("}");
        sb.append("}}");
        return sb.toString();
    }

    /* renamed from: u */
    public void m25174u() {
        this.f3121w = false;
        this.f3122x = false;
        m25251J(1);
    }

    /* renamed from: u0 */
    public boolean m25173u0(int i) {
        return this.f3113o >= i;
    }

    /* renamed from: v */
    public boolean m25172v(Menu menu, MenuInflater menuInflater) {
        if (this.f3113o < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.f3102d.m25107m()) {
            if (fragment != null && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.f3104f != null) {
            for (int i = 0; i < this.f3104f.size(); i++) {
                Fragment fragment2 = this.f3104f.get(i);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f3104f = arrayList;
        return z;
    }

    /* renamed from: v0 */
    public boolean m25171v0() {
        return this.f3121w || this.f3122x;
    }

    /* renamed from: w */
    public void m25170w() {
        this.f3123y = true;
        m25237Q(true);
        m25243N();
        m25251J(-1);
        this.f3114p = null;
        this.f3115q = null;
        this.f3116r = null;
        if (this.f3106h != null) {
            this.f3107i.m27517d();
            this.f3106h = null;
        }
    }

    /* renamed from: w0 */
    public void m25169w0(Fragment fragment) {
        if (this.f3102d.m25117c(fragment.mWho)) {
            return;
        }
        C0575o c0575o = new C0575o(this.f3112n, fragment);
        c0575o.m25129k(this.f3114p.m25295f().getClassLoader());
        this.f3102d.m25106n(c0575o);
        if (fragment.f2983xe2089496) {
            if (fragment.mRetainInstance) {
                m25206e(fragment);
            } else {
                m25240O0(fragment);
            }
            fragment.f2983xe2089496 = false;
        }
        c0575o.m25122r(this.f3113o);
        if (!m25179r0(2)) {
            return;
        }
        Log.v("FragmentManager", "Added fragment to active set " + fragment);
    }

    /* renamed from: x */
    public void m25168x() {
        m25251J(1);
    }

    /* renamed from: y */
    public void m25166y() {
        for (Fragment fragment : this.f3102d.m25107m()) {
            if (fragment != null) {
                fragment.performLowMemory();
            }
        }
    }

    /* renamed from: z */
    public void m25164z(boolean z) {
        for (Fragment fragment : this.f3102d.m25107m()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z);
            }
        }
    }

    /* renamed from: z0 */
    public void m25163z0(Fragment fragment) {
        if (!this.f3102d.m25117c(fragment.mWho)) {
            if (!m25179r0(3)) {
                return;
            }
            Log.d("FragmentManager", "Ignoring moving " + fragment + " to state " + this.f3113o + "since it is not added to " + this);
            return;
        }
        m25266B0(fragment);
        if (fragment.mView != null) {
            Fragment m25110j = this.f3102d.m25110j(fragment);
            if (m25110j != null) {
                View view = m25110j.mView;
                ViewGroup viewGroup = fragment.mContainer;
                int indexOfChild = viewGroup.indexOfChild(view);
                int indexOfChild2 = viewGroup.indexOfChild(fragment.mView);
                if (indexOfChild2 < indexOfChild) {
                    viewGroup.removeViewAt(indexOfChild2);
                    viewGroup.addView(fragment.mView, indexOfChild);
                }
            }
            if (fragment.mIsNewlyAdded && fragment.mContainer != null) {
                float f = fragment.mPostponedAlpha;
                if (f > 0.0f) {
                    fragment.mView.setAlpha(f);
                }
                fragment.mPostponedAlpha = 0.0f;
                fragment.mIsNewlyAdded = false;
                C0543c.C0548d m25329b = C0543c.m25329b(this.f3114p.m25295f(), this.f3115q, fragment, true);
                if (m25329b != null) {
                    Animation animation = m25329b.f3074a;
                    if (animation != null) {
                        fragment.mView.startAnimation(animation);
                    } else {
                        m25329b.f3075b.setTarget(fragment.mView);
                        m25329b.f3075b.start();
                    }
                }
            }
        }
        if (!fragment.mHiddenChanged) {
            return;
        }
        m25186o(fragment);
    }
}
