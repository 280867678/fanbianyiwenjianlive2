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
import com.umeng.analytics.pro.C6580o;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p006b.p020d.C0928b;
import p006b.p028g.p034h.C1038a;
import p006b.p028g.p037k.C1075b;
import p006b.p049l.C1223b;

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
    private ConcurrentHashMap<Fragment, HashSet<C1038a>> f3110l = new ConcurrentHashMap<>();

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
        public void mo24127b() {
            AbstractC0557j.this.m24150o0();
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
        public void mo24016a(Fragment fragment, C1038a c1038a) {
            if (!c1038a.m21942c()) {
                AbstractC0557j.this.m24211L0(fragment, c1038a);
            }
        }

        @Override // androidx.fragment.app.C0581s.AbstractC0588g
        /* renamed from: b */
        public void mo24015b(Fragment fragment, C1038a c1038a) {
            AbstractC0557j.this.m24176c(fragment, c1038a);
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
        public Fragment mo24126a(ClassLoader classLoader, String str) {
            AbstractC0553g<?> abstractC0553g = AbstractC0557j.this.f3114p;
            return abstractC0553g.m24292a(abstractC0553g.m24260f(), str, null);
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
            AbstractC0557j.this.m24202Q(true);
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
        void m24125a();
    }

    /* renamed from: androidx.fragment.app.j$h */
    /* loaded from: classes.dex */
    public interface AbstractC0565h {
        /* renamed from: a */
        boolean mo24124a(ArrayList<C0540a> arrayList, ArrayList<Boolean> arrayList2);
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
        public boolean mo24124a(ArrayList<C0540a> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = AbstractC0557j.this.f3117s;
            if (fragment == null || this.f3134b >= 0 || this.f3133a != null || !fragment.getChildFragmentManager().m24221G0()) {
                return AbstractC0557j.this.m24217I0(arrayList, arrayList2, this.f3133a, this.f3134b, this.f3135c);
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
        public void mo24123a() {
            this.f3139c++;
        }

        @Override // androidx.fragment.app.Fragment.AbstractC0531f
        /* renamed from: b */
        public void mo24122b() {
            int i = this.f3139c - 1;
            this.f3139c = i;
            if (i != 0) {
                return;
            }
            this.f3138b.f3046t.m24193U0();
        }

        /* renamed from: c */
        void m24121c() {
            C0540a c0540a = this.f3138b;
            c0540a.f3046t.m24153n(c0540a, this.f3137a, false, false);
        }

        /* renamed from: d */
        void m24120d() {
            boolean z = this.f3139c > 0;
            for (Fragment fragment : this.f3138b.f3046t.m24164h0()) {
                fragment.m24346x490a11e0(null);
                if (z && fragment.isPostponed()) {
                    fragment.startPostponedEnterTransition();
                }
            }
            C0540a c0540a = this.f3138b;
            c0540a.f3046t.m24153n(c0540a, this.f3137a, !z, true);
        }

        /* renamed from: e */
        public boolean m24119e() {
            return this.f3139c == 0;
        }
    }

    /* renamed from: C */
    private void m24230C(Fragment fragment) {
        if (fragment == null || !fragment.equals(m24190W(fragment.mWho))) {
            return;
        }
        fragment.m24348x9ab5812f();
    }

    /* renamed from: H0 */
    private boolean m24219H0(String str, int i, int i2) {
        m24202Q(false);
        m24204P(true);
        Fragment fragment = this.f3117s;
        if (fragment == null || i >= 0 || str != null || !fragment.getChildFragmentManager().m24221G0()) {
            boolean m24217I0 = m24217I0(this.f3094A, this.f3095B, str, i, i2);
            if (m24217I0) {
                this.f3101c = true;
                try {
                    m24207N0(this.f3094A, this.f3095B);
                } finally {
                    m24155m();
                }
            }
            m24174c1();
            m24212L();
            this.f3102d.m24083b();
            return m24217I0;
        }
        return true;
    }

    /* renamed from: J */
    private void m24216J(int i) {
        try {
            this.f3101c = true;
            this.f3102d.m24081d(i);
            m24233A0(i, false);
            this.f3101c = false;
            m24202Q(true);
        } catch (Throwable th) {
            this.f3101c = false;
            throw th;
        }
    }

    /* renamed from: J0 */
    private int m24215J0(ArrayList<C0540a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, C0928b<Fragment> c0928b) {
        int i3 = i2;
        for (int i4 = i2 - 1; i4 >= i; i4--) {
            C0540a c0540a = arrayList.get(i4);
            boolean booleanValue = arrayList2.get(i4).booleanValue();
            if (c0540a.m24307G() && !c0540a.m24309E(arrayList, i4 + 1, i2)) {
                if (this.f3097D == null) {
                    this.f3097D = new ArrayList<>();
                }
                C0567j c0567j = new C0567j(c0540a, booleanValue);
                this.f3097D.add(c0567j);
                c0540a.m24305I(c0567j);
                if (booleanValue) {
                    c0540a.m24299z();
                } else {
                    c0540a.m24313A(false);
                }
                i3--;
                if (i4 != i3) {
                    arrayList.remove(i4);
                    arrayList.add(i3, c0540a);
                }
                m24182a(c0928b);
            }
        }
        return i3;
    }

    /* renamed from: L */
    private void m24212L() {
        if (this.f3124z) {
            this.f3124z = false;
            m24180a1();
        }
    }

    /* renamed from: N */
    private void m24208N() {
        if (!this.f3110l.isEmpty()) {
            for (Fragment fragment : this.f3110l.keySet()) {
                m24161j(fragment);
                m24229C0(fragment, fragment.getStateAfterAnimating());
            }
        }
    }

    /* renamed from: N0 */
    private void m24207N0(ArrayList<C0540a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        m24192V(arrayList, arrayList2);
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!arrayList.get(i).f3195r) {
                if (i2 != i) {
                    m24196T(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (arrayList2.get(i).booleanValue()) {
                    while (i2 < size && arrayList2.get(i2).booleanValue() && !arrayList.get(i2).f3195r) {
                        i2++;
                    }
                }
                m24196T(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 == size) {
            return;
        }
        m24196T(arrayList, arrayList2, i2, size);
    }

    /* renamed from: P */
    private void m24204P(boolean z) {
        if (!this.f3101c) {
            if (this.f3114p == null) {
                if (!this.f3123y) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            } else if (Looper.myLooper() != this.f3114p.m24259g().getLooper()) {
                throw new IllegalStateException("Must be called from main thread of fragment host");
            } else {
                if (!z) {
                    m24157l();
                }
                if (this.f3094A == null) {
                    this.f3094A = new ArrayList<>();
                    this.f3095B = new ArrayList<>();
                }
                this.f3101c = true;
                try {
                    m24192V(null, null);
                    return;
                } finally {
                    this.f3101c = false;
                }
            }
        }
        throw new IllegalStateException("FragmentManager is already executing transactions");
    }

    /* renamed from: P0 */
    private void m24203P0() {
        if (this.f3109k != null) {
            for (int i = 0; i < this.f3109k.size(); i++) {
                this.f3109k.get(i).m24125a();
            }
        }
    }

    /* renamed from: R0 */
    public static int m24199R0(int i) {
        if (i != 4097) {
            if (i == 4099) {
                return C6580o.C6582a.f26755c;
            }
            if (i == 8194) {
                return C6580o.C6582a.f26753a;
            }
            return 0;
        }
        return C6580o.C6582a.f26769q;
    }

    /* renamed from: S */
    private static void m24198S(ArrayList<C0540a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        while (i < i2) {
            C0540a c0540a = arrayList.get(i);
            boolean z = true;
            if (arrayList2.get(i).booleanValue()) {
                c0540a.m24303v(-1);
                if (i != i2 - 1) {
                    z = false;
                }
                c0540a.m24313A(z);
            } else {
                c0540a.m24303v(1);
                c0540a.m24299z();
            }
            i++;
        }
    }

    /* renamed from: T */
    private void m24196T(ArrayList<C0540a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        int i3;
        int i4 = i;
        boolean z = arrayList.get(i4).f3195r;
        ArrayList<Fragment> arrayList3 = this.f3096C;
        if (arrayList3 == null) {
            this.f3096C = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.f3096C.addAll(this.f3102d.m24072m());
        Fragment m24156l0 = m24156l0();
        boolean z2 = false;
        for (int i5 = i4; i5 < i2; i5++) {
            C0540a c0540a = arrayList.get(i5);
            m24156l0 = !arrayList2.get(i5).booleanValue() ? c0540a.m24312B(this.f3096C, m24156l0) : c0540a.m24304J(this.f3096C, m24156l0);
            z2 = z2 || c0540a.f3186i;
        }
        this.f3096C.clear();
        if (!z) {
            C0581s.m24043B(this, arrayList, arrayList2, i, i2, false, this.f3111m);
        }
        m24198S(arrayList, arrayList2, i, i2);
        if (z) {
            C0928b<Fragment> c0928b = new C0928b<>();
            m24182a(c0928b);
            int m24215J0 = m24215J0(arrayList, arrayList2, i, i2, c0928b);
            m24130y0(c0928b);
            i3 = m24215J0;
        } else {
            i3 = i2;
        }
        if (i3 != i4 && z) {
            C0581s.m24043B(this, arrayList, arrayList2, i, i3, true, this.f3111m);
            m24233A0(this.f3113o, true);
        }
        while (i4 < i2) {
            C0540a c0540a2 = arrayList.get(i4);
            if (arrayList2.get(i4).booleanValue() && c0540a2.f3048v >= 0) {
                c0540a2.f3048v = -1;
            }
            c0540a2.m24306H();
            i4++;
        }
        if (z2) {
            m24203P0();
        }
    }

    /* renamed from: V */
    private void m24192V(ArrayList<C0540a> arrayList, ArrayList<Boolean> arrayList2) {
        int indexOf;
        int indexOf2;
        ArrayList<C0567j> arrayList3 = this.f3097D;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i = 0;
        while (i < size) {
            C0567j c0567j = this.f3097D.get(i);
            if (arrayList == null || c0567j.f3137a || (indexOf2 = arrayList.indexOf(c0567j.f3138b)) == -1 || arrayList2 == null || !arrayList2.get(indexOf2).booleanValue()) {
                if (c0567j.m24119e() || (arrayList != null && c0567j.f3138b.m24309E(arrayList, 0, arrayList.size()))) {
                    this.f3097D.remove(i);
                    i--;
                    size--;
                    if (arrayList == null || c0567j.f3137a || (indexOf = arrayList.indexOf(c0567j.f3138b)) == -1 || arrayList2 == null || !arrayList2.get(indexOf).booleanValue()) {
                        c0567j.m24120d();
                    }
                }
                i++;
            } else {
                this.f3097D.remove(i);
                i--;
                size--;
            }
            c0567j.m24121c();
            i++;
        }
    }

    /* renamed from: Y0 */
    private void m24185Y0(Fragment fragment) {
        ViewGroup m24168f0 = m24168f0(fragment);
        if (m24168f0 != null) {
            int i = C1223b.f6021b;
            if (m24168f0.getTag(i) == null) {
                m24168f0.setTag(i, fragment);
            }
            ((Fragment) m24168f0.getTag(i)).setNextAnim(fragment.getNextAnim());
        }
    }

    /* renamed from: a */
    private void m24182a(C0928b<Fragment> c0928b) {
        int i = this.f3113o;
        if (i < 1) {
            return;
        }
        int min = Math.min(i, 3);
        for (Fragment fragment : this.f3102d.m24072m()) {
            if (fragment.mState < min) {
                m24229C0(fragment, min);
                if (fragment.mView != null && !fragment.mHidden && fragment.mIsNewlyAdded) {
                    c0928b.add(fragment);
                }
            }
        }
    }

    /* renamed from: a0 */
    private void m24181a0() {
        if (this.f3097D != null) {
            while (!this.f3097D.isEmpty()) {
                this.f3097D.remove(0).m24120d();
            }
        }
    }

    /* renamed from: a1 */
    private void m24180a1() {
        for (Fragment fragment : this.f3102d.m24074k()) {
            if (fragment != null) {
                m24225E0(fragment);
            }
        }
    }

    /* renamed from: b0 */
    private boolean m24178b0(ArrayList<C0540a> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.f3100b) {
            if (this.f3100b.isEmpty()) {
                return false;
            }
            int size = this.f3100b.size();
            boolean z = false;
            for (int i = 0; i < size; i++) {
                z |= this.f3100b.get(i).mo24124a(arrayList, arrayList2);
            }
            this.f3100b.clear();
            this.f3114p.m24259g().removeCallbacks(this.f3099F);
            return z;
        }
    }

    /* renamed from: b1 */
    private void m24177b1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C1075b("FragmentManager"));
        AbstractC0553g<?> abstractC0553g = this.f3114p;
        try {
            if (abstractC0553g != null) {
                abstractC0553g.mo24257i("  ", null, printWriter, new String[0]);
            } else {
                m24210M("  ", null, printWriter, new String[0]);
            }
        } catch (Exception e) {
            Log.e("FragmentManager", "Failed dumping state", e);
        }
        throw runtimeException;
    }

    /* renamed from: c1 */
    private void m24174c1() {
        synchronized (this.f3100b) {
            boolean z = true;
            if (!this.f3100b.isEmpty()) {
                this.f3107i.m26480f(true);
                return;
            }
            AbstractC0046b abstractC0046b = this.f3107i;
            if (m24175c0() <= 0 || !m24140t0(this.f3116r)) {
                z = false;
            }
            abstractC0046b.m26480f(z);
        }
    }

    /* renamed from: d0 */
    private C0571m m24172d0(Fragment fragment) {
        return this.f3098E.m24113i(fragment);
    }

    /* renamed from: f0 */
    private ViewGroup m24168f0(Fragment fragment) {
        if (fragment.mContainerId > 0 && this.f3115q.mo24262c()) {
            View mo24263b = this.f3115q.mo24263b(fragment.mContainerId);
            if (mo24263b instanceof ViewGroup) {
                return (ViewGroup) mo24263b;
            }
        }
        return null;
    }

    /* renamed from: j */
    private void m24161j(Fragment fragment) {
        HashSet<C1038a> hashSet = this.f3110l.get(fragment);
        if (hashSet != null) {
            Iterator<C1038a> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().m21944a();
            }
            hashSet.clear();
            m24149p(fragment);
            this.f3110l.remove(fragment);
        }
    }

    /* renamed from: l */
    private void m24157l() {
        if (!m24136v0()) {
            return;
        }
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
    }

    /* renamed from: m */
    private void m24155m() {
        this.f3101c = false;
        this.f3095B.clear();
        this.f3094A.clear();
    }

    /* renamed from: m0 */
    public static Fragment m24154m0(View view) {
        Object tag = view.getTag(C1223b.f6020a);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    /* renamed from: o */
    private void m24151o(Fragment fragment) {
        Animator animator;
        if (fragment.mView != null) {
            C0543c.C0548d m24294b = C0543c.m24294b(this.f3114p.m24260f(), this.f3115q, fragment, !fragment.mHidden);
            if (m24294b == null || (animator = m24294b.f3075b) == null) {
                if (m24294b != null) {
                    fragment.mView.startAnimation(m24294b.f3074a);
                    m24294b.f3074a.start();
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
                    m24294b.f3075b.addListener(new C0562e(viewGroup, view, fragment));
                }
                m24294b.f3075b.start();
            }
        }
        if (fragment.mAdded && m24142s0(fragment)) {
            this.f3120v = true;
        }
        fragment.mHiddenChanged = false;
        fragment.onHiddenChanged(fragment.mHidden);
    }

    /* renamed from: p */
    private void m24149p(Fragment fragment) {
        fragment.performDestroyView();
        this.f3112n.m24235n(fragment, false);
        fragment.mContainer = null;
        fragment.mView = null;
        fragment.mViewLifecycleOwner = null;
        fragment.mViewLifecycleOwnerLiveData.mo21213l(null);
        fragment.mInLayout = false;
    }

    /* renamed from: r0 */
    public static boolean m24144r0(int i) {
        return f3093a || Log.isLoggable("FragmentManager", i);
    }

    /* renamed from: s0 */
    private boolean m24142s0(Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.m24159k();
    }

    /* renamed from: x0 */
    private void m24132x0(C0575o c0575o) {
        Fragment m24096i = c0575o.m24096i();
        if (!this.f3102d.m24082c(m24096i.mWho)) {
            return;
        }
        if (m24144r0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + m24096i);
        }
        this.f3102d.m24070o(c0575o);
        m24205O0(m24096i);
    }

    /* renamed from: y0 */
    private void m24130y0(C0928b<Fragment> c0928b) {
        int size = c0928b.size();
        for (int i = 0; i < size; i++) {
            Fragment m22583i = c0928b.m22583i(i);
            if (!m22583i.mAdded) {
                View requireView = m22583i.requireView();
                m22583i.mPostponedAlpha = requireView.getAlpha();
                requireView.setAlpha(0.0f);
            }
        }
    }

    /* renamed from: A */
    public boolean m24234A(MenuItem menuItem) {
        if (this.f3113o < 1) {
            return false;
        }
        for (Fragment fragment : this.f3102d.m24072m()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: A0 */
    public void m24233A0(int i, boolean z) {
        AbstractC0553g<?> abstractC0553g;
        if (this.f3114p != null || i == -1) {
            if (!z && i == this.f3113o) {
                return;
            }
            this.f3113o = i;
            for (Fragment fragment : this.f3102d.m24072m()) {
                m24128z0(fragment);
            }
            for (Fragment fragment2 : this.f3102d.m24074k()) {
                if (fragment2 != null && !fragment2.mIsNewlyAdded) {
                    m24128z0(fragment2);
                }
            }
            m24180a1();
            if (!this.f3120v || (abstractC0553g = this.f3114p) == null || this.f3113o != 4) {
                return;
            }
            abstractC0553g.mo24249q();
            this.f3120v = false;
            return;
        }
        throw new IllegalStateException("No activity");
    }

    /* renamed from: B */
    public void m24232B(Menu menu) {
        if (this.f3113o < 1) {
            return;
        }
        for (Fragment fragment : this.f3102d.m24072m()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    /* renamed from: B0 */
    public void m24231B0(Fragment fragment) {
        m24229C0(fragment, this.f3113o);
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
    public void m24229C0(Fragment fragment, int i) {
        Fragment m24190W;
        ViewGroup viewGroup;
        C0575o m24073l = this.f3102d.m24073l(fragment.mWho);
        int i2 = 1;
        if (m24073l == null) {
            m24073l = new C0575o(this.f3112n, fragment);
            m24073l.m24087r(1);
        }
        int min = Math.min(i, m24073l.m24102c());
        int i3 = fragment.mState;
        C0543c.C0548d c0548d = null;
        if (i3 <= min) {
            if (i3 < min && !this.f3110l.isEmpty()) {
                m24161j(fragment);
            }
            int i4 = fragment.mState;
            if (i4 != -1) {
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                        }
                        if (min > 2) {
                            m24073l.m24086s();
                        }
                        if (min > 3) {
                            m24073l.m24092m();
                        }
                    }
                    if (min > -1) {
                        m24073l.m24097h();
                    }
                    if (min > 1) {
                        m24073l.m24100e(this.f3115q);
                        m24073l.m24104a();
                        m24073l.m24093l();
                    }
                    if (min > 2) {
                    }
                    if (min > 3) {
                    }
                }
            } else if (min > -1) {
                if (m24144r0(3)) {
                    Log.d("FragmentManager", "moveto ATTACHED: " + fragment);
                }
                Fragment fragment2 = fragment.mTarget;
                if (fragment2 != null) {
                    if (!fragment2.equals(m24190W(fragment2.mWho))) {
                        throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTarget + " that does not belong to this FragmentManager!");
                    }
                    Fragment fragment3 = fragment.mTarget;
                    if (fragment3.mState < 1) {
                        m24229C0(fragment3, 1);
                    }
                    fragment.mTargetWho = fragment.mTarget.mWho;
                    fragment.mTarget = null;
                }
                String str = fragment.mTargetWho;
                if (str != null) {
                    Fragment m24190W2 = m24190W(str);
                    if (m24190W2 == null) {
                        throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTargetWho + " that does not belong to this FragmentManager!");
                    } else if (m24190W2.mState < 1) {
                        m24229C0(m24190W2, 1);
                    }
                }
                m24073l.m24103b(this.f3114p, this, this.f3116r);
            }
            if (min > 0) {
                m24073l.m24101d();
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
                                    m24073l.m24095j();
                                }
                            }
                        }
                        if (min < 3) {
                            m24073l.m24085t();
                        }
                    }
                    if (min < 2) {
                        if (m24144r0(3)) {
                            Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + fragment);
                        }
                        if (fragment.mView != null && this.f3114p.mo24253m(fragment) && fragment.mSavedViewState == null) {
                            m24073l.m24088q();
                        }
                        View view = fragment.mView;
                        if (view != null && (viewGroup = fragment.mContainer) != null) {
                            viewGroup.endViewTransition(view);
                            fragment.mView.clearAnimation();
                            if (!fragment.isRemovingParent()) {
                                if (this.f3113o > -1 && !this.f3123y && fragment.mView.getVisibility() == 0 && fragment.mPostponedAlpha >= 0.0f) {
                                    c0548d = C0543c.m24294b(this.f3114p.m24260f(), this.f3115q, fragment, false);
                                }
                                fragment.mPostponedAlpha = 0.0f;
                                ViewGroup viewGroup2 = fragment.mContainer;
                                View view2 = fragment.mView;
                                if (c0548d != null) {
                                    fragment.setStateAfterAnimating(min);
                                    C0543c.m24295a(fragment, c0548d, this.f3111m);
                                }
                                viewGroup2.removeView(view2);
                                if (viewGroup2 != fragment.mContainer) {
                                    return;
                                }
                            }
                        }
                        if (this.f3110l.get(fragment) == null) {
                            m24149p(fragment);
                        } else {
                            fragment.setStateAfterAnimating(min);
                        }
                    }
                }
                if (min < 1) {
                    if (fragment.mRemoving && !fragment.isInBackStack()) {
                        z = true;
                    }
                    if (z || this.f3098E.m24107o(fragment)) {
                        m24132x0(m24073l);
                    } else {
                        String str2 = fragment.mTargetWho;
                        if (str2 != null && (m24190W = m24190W(str2)) != null && m24190W.getRetainInstance()) {
                            fragment.mTarget = m24190W;
                        }
                    }
                    if (this.f3110l.get(fragment) != null) {
                        fragment.setStateAfterAnimating(min);
                        if (i2 < 0) {
                            m24073l.m24098g(this.f3098E);
                        }
                        min = i2;
                    } else {
                        m24073l.m24099f(this.f3114p, this.f3098E);
                    }
                }
            }
            i2 = min;
            if (i2 < 0) {
            }
            min = i2;
        }
        if (fragment.mState != min) {
            if (m24144r0(3)) {
                Log.d("FragmentManager", "moveToState: Fragment state for " + fragment + " not updated inline; expected state " + min + " found " + fragment.mState);
            }
            fragment.mState = min;
        }
    }

    /* renamed from: D */
    public void m24228D() {
        m24216J(3);
    }

    /* renamed from: D0 */
    public void m24227D0() {
        if (this.f3114p == null) {
            return;
        }
        this.f3121w = false;
        this.f3122x = false;
        for (Fragment fragment : this.f3102d.m24072m()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    /* renamed from: E */
    public void m24226E(boolean z) {
        for (Fragment fragment : this.f3102d.m24072m()) {
            if (fragment != null) {
                fragment.m24349xe1d54fb5(z);
            }
        }
    }

    /* renamed from: E0 */
    public void m24225E0(Fragment fragment) {
        if (fragment.mDeferStart) {
            if (this.f3101c) {
                this.f3124z = true;
                return;
            }
            fragment.mDeferStart = false;
            m24229C0(fragment, this.f3113o);
        }
    }

    /* renamed from: F */
    public boolean m24224F(Menu menu) {
        boolean z = false;
        if (this.f3113o < 1) {
            return false;
        }
        for (Fragment fragment : this.f3102d.m24072m()) {
            if (fragment != null && fragment.performPrepareOptionsMenu(menu)) {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: F0 */
    public void m24223F0(int i, int i2) {
        if (i >= 0) {
            m24206O(new C0566i(null, i, i2), false);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i);
    }

    /* renamed from: G */
    public void m24222G() {
        m24174c1();
        m24230C(this.f3117s);
    }

    /* renamed from: G0 */
    public boolean m24221G0() {
        return m24219H0(null, -1, 0);
    }

    /* renamed from: H */
    public void m24220H() {
        this.f3121w = false;
        this.f3122x = false;
        m24216J(4);
    }

    /* renamed from: I */
    public void m24218I() {
        this.f3121w = false;
        this.f3122x = false;
        m24216J(3);
    }

    /* renamed from: I0 */
    boolean m24217I0(ArrayList<C0540a> arrayList, ArrayList<Boolean> arrayList2, String str, int i, int i2) {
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
                    if ((str != null && str.equals(c0540a.m24311C())) || (i >= 0 && i == c0540a.f3048v)) {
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
                        if (str == null || !str.equals(c0540a2.m24311C())) {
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
    public void m24214K() {
        this.f3122x = true;
        m24216J(2);
    }

    /* renamed from: K0 */
    public void m24213K0(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager != this) {
            m24177b1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, fragment.mWho);
    }

    /* renamed from: L0 */
    void m24211L0(Fragment fragment, C1038a c1038a) {
        HashSet<C1038a> hashSet = this.f3110l.get(fragment);
        if (hashSet == null || !hashSet.remove(c1038a) || !hashSet.isEmpty()) {
            return;
        }
        this.f3110l.remove(fragment);
        if (fragment.mState >= 3) {
            return;
        }
        m24149p(fragment);
        m24229C0(fragment, fragment.getStateAfterAnimating());
    }

    /* renamed from: M */
    public void m24210M(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f3102d.m24080e(str, fileDescriptor, printWriter, strArr);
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
                c0540a.m24301x(str2, printWriter);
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
    public void m24209M0(Fragment fragment) {
        if (m24144r0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean z = !fragment.isInBackStack();
        if (!fragment.mDetached || z) {
            this.f3102d.m24069p(fragment);
            if (m24142s0(fragment)) {
                this.f3120v = true;
            }
            fragment.mRemoving = true;
            m24185Y0(fragment);
        }
    }

    /* renamed from: O */
    public void m24206O(AbstractC0565h abstractC0565h, boolean z) {
        if (!z) {
            if (this.f3114p == null) {
                if (!this.f3123y) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            m24157l();
        }
        synchronized (this.f3100b) {
            if (this.f3114p == null) {
                if (!z) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
                return;
            }
            this.f3100b.add(abstractC0565h);
            m24193U0();
        }
    }

    /* renamed from: O0 */
    public void m24205O0(Fragment fragment) {
        if (m24136v0()) {
            if (!m24144r0(2)) {
                return;
            }
            Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
        } else if (!this.f3098E.m24108n(fragment) || !m24144r0(2)) {
        } else {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    /* renamed from: Q */
    public boolean m24202Q(boolean z) {
        m24204P(z);
        boolean z2 = false;
        while (m24178b0(this.f3094A, this.f3095B)) {
            this.f3101c = true;
            try {
                m24207N0(this.f3094A, this.f3095B);
                m24155m();
                z2 = true;
            } catch (Throwable th) {
                m24155m();
                throw th;
            }
        }
        m24174c1();
        m24212L();
        this.f3102d.m24083b();
        return z2;
    }

    /* renamed from: Q0 */
    public void m24201Q0(Parcelable parcelable) {
        C0575o c0575o;
        if (parcelable == null) {
            return;
        }
        C0569l c0569l = (C0569l) parcelable;
        if (c0569l.f3140a == null) {
            return;
        }
        this.f3102d.m24068q();
        Iterator<C0573n> it = c0569l.f3140a.iterator();
        while (it.hasNext()) {
            C0573n next = it.next();
            if (next != null) {
                Fragment m24114h = this.f3098E.m24114h(next.f3153b);
                if (m24114h != null) {
                    if (m24144r0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + m24114h);
                    }
                    c0575o = new C0575o(this.f3112n, m24114h, next);
                } else {
                    c0575o = new C0575o(this.f3112n, this.f3114p.m24260f().getClassLoader(), m24166g0(), next);
                }
                Fragment m24096i = c0575o.m24096i();
                m24096i.mFragmentManager = this;
                if (m24144r0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + m24096i.mWho + "): " + m24096i);
                }
                c0575o.m24094k(this.f3114p.m24260f().getClassLoader());
                this.f3102d.m24071n(c0575o);
                c0575o.m24087r(this.f3113o);
            }
        }
        for (Fragment fragment : this.f3098E.m24111k()) {
            if (!this.f3102d.m24082c(fragment.mWho)) {
                if (m24144r0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + c0569l.f3140a);
                }
                m24229C0(fragment, 1);
                fragment.mRemoving = true;
                m24229C0(fragment, -1);
            }
        }
        this.f3102d.m24067r(c0569l.f3141b);
        if (c0569l.f3142c != null) {
            this.f3103e = new ArrayList<>(c0569l.f3142c.length);
            int i = 0;
            while (true) {
                C0541b[] c0541bArr = c0569l.f3142c;
                if (i >= c0541bArr.length) {
                    break;
                }
                C0540a m24298l = c0541bArr[i].m24298l(this);
                if (m24144r0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i + " (index " + m24298l.f3048v + "): " + m24298l);
                    PrintWriter printWriter = new PrintWriter(new C1075b("FragmentManager"));
                    m24298l.m24300y("  ", printWriter, false);
                    printWriter.close();
                }
                this.f3103e.add(m24298l);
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
        Fragment m24190W = m24190W(str);
        this.f3117s = m24190W;
        m24230C(m24190W);
    }

    /* renamed from: R */
    public void m24200R(AbstractC0565h abstractC0565h, boolean z) {
        if (!z || (this.f3114p != null && !this.f3123y)) {
            m24204P(z);
            if (abstractC0565h.mo24124a(this.f3094A, this.f3095B)) {
                this.f3101c = true;
                try {
                    m24207N0(this.f3094A, this.f3095B);
                } finally {
                    m24155m();
                }
            }
            m24174c1();
            m24212L();
            this.f3102d.m24083b();
        }
    }

    /* renamed from: S0 */
    public Parcelable m24197S0() {
        int size;
        m24181a0();
        m24208N();
        m24202Q(true);
        this.f3121w = true;
        ArrayList<C0573n> m24066s = this.f3102d.m24066s();
        C0541b[] c0541bArr = null;
        if (m24066s.isEmpty()) {
            if (m24144r0(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        ArrayList<String> m24065t = this.f3102d.m24065t();
        ArrayList<C0540a> arrayList = this.f3103e;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            c0541bArr = new C0541b[size];
            for (int i = 0; i < size; i++) {
                c0541bArr[i] = new C0541b(this.f3103e.get(i));
                if (m24144r0(2)) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i + ": " + this.f3103e.get(i));
                }
            }
        }
        C0569l c0569l = new C0569l();
        c0569l.f3140a = m24066s;
        c0569l.f3141b = m24065t;
        c0569l.f3142c = c0541bArr;
        c0569l.f3143d = this.f3108j.get();
        Fragment fragment = this.f3117s;
        if (fragment != null) {
            c0569l.f3144e = fragment.mWho;
        }
        return c0569l;
    }

    /* renamed from: T0 */
    public Fragment.C0532g m24195T0(Fragment fragment) {
        C0575o m24073l = this.f3102d.m24073l(fragment.mWho);
        if (m24073l == null || !m24073l.m24096i().equals(fragment)) {
            m24177b1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        return m24073l.m24090o();
    }

    /* renamed from: U */
    public boolean m24194U() {
        boolean m24202Q = m24202Q(true);
        m24181a0();
        return m24202Q;
    }

    /* renamed from: U0 */
    void m24193U0() {
        synchronized (this.f3100b) {
            ArrayList<C0567j> arrayList = this.f3097D;
            boolean z = false;
            boolean z2 = arrayList != null && !arrayList.isEmpty();
            if (this.f3100b.size() == 1) {
                z = true;
            }
            if (z2 || z) {
                this.f3114p.m24259g().removeCallbacks(this.f3099F);
                this.f3114p.m24259g().post(this.f3099F);
                m24174c1();
            }
        }
    }

    /* renamed from: V0 */
    public void m24191V0(Fragment fragment, boolean z) {
        ViewGroup m24168f0 = m24168f0(fragment);
        if (m24168f0 == null || !(m24168f0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) m24168f0).setDrawDisappearingViewsLast(!z);
    }

    /* renamed from: W */
    public Fragment m24190W(String str) {
        return this.f3102d.m24079f(str);
    }

    /* renamed from: W0 */
    public void m24189W0(Fragment fragment, AbstractC0618e.EnumC0620b enumC0620b) {
        if (fragment.equals(m24190W(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = enumC0620b;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: X */
    public Fragment m24188X(int i) {
        return this.f3102d.m24078g(i);
    }

    /* renamed from: X0 */
    public void m24187X0(Fragment fragment) {
        if (fragment == null || (fragment.equals(m24190W(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.f3117s;
            this.f3117s = fragment;
            m24230C(fragment2);
            m24230C(this.f3117s);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: Y */
    public Fragment m24186Y(String str) {
        return this.f3102d.m24077h(str);
    }

    /* renamed from: Z */
    public Fragment m24184Z(String str) {
        return this.f3102d.m24076i(str);
    }

    /* renamed from: Z0 */
    public void m24183Z0(Fragment fragment) {
        if (m24144r0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    /* renamed from: b */
    public void m24179b(C0540a c0540a) {
        if (this.f3103e == null) {
            this.f3103e = new ArrayList<>();
        }
        this.f3103e.add(c0540a);
    }

    /* renamed from: c */
    void m24176c(Fragment fragment, C1038a c1038a) {
        if (this.f3110l.get(fragment) == null) {
            this.f3110l.put(fragment, new HashSet<>());
        }
        this.f3110l.get(fragment).add(c1038a);
    }

    /* renamed from: c0 */
    public int m24175c0() {
        ArrayList<C0540a> arrayList = this.f3103e;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* renamed from: d */
    public void m24173d(Fragment fragment) {
        if (m24144r0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        m24134w0(fragment);
        if (!fragment.mDetached) {
            this.f3102d.m24084a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (!m24142s0(fragment)) {
                return;
            }
            this.f3120v = true;
        }
    }

    /* renamed from: e */
    public void m24171e(Fragment fragment) {
        if (m24136v0()) {
            if (!m24144r0(2)) {
                return;
            }
            Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
        } else if (!this.f3098E.m24116f(fragment) || !m24144r0(2)) {
        } else {
            Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
        }
    }

    /* renamed from: e0 */
    public Fragment m24170e0(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment m24190W = m24190W(string);
        if (m24190W == null) {
            m24177b1(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return m24190W;
    }

    /* renamed from: f */
    public int m24169f() {
        return this.f3108j.getAndIncrement();
    }

    /* renamed from: g */
    public void m24167g(AbstractC0553g<?> abstractC0553g, AbstractC0550d abstractC0550d, Fragment fragment) {
        if (this.f3114p == null) {
            this.f3114p = abstractC0553g;
            this.f3115q = abstractC0550d;
            this.f3116r = fragment;
            if (fragment != null) {
                m24174c1();
            }
            if (abstractC0553g instanceof AbstractC0047c) {
                AbstractC0047c abstractC0047c = (AbstractC0047c) abstractC0553g;
                OnBackPressedDispatcher mo24325d = abstractC0047c.mo24325d();
                this.f3106h = mo24325d;
                AbstractC0623h abstractC0623h = abstractC0047c;
                if (fragment != null) {
                    abstractC0623h = fragment;
                }
                mo24325d.m26487a(abstractC0623h, this.f3107i);
            }
            this.f3098E = fragment != null ? fragment.mFragmentManager.m24172d0(fragment) : abstractC0553g instanceof AbstractC0647v ? C0571m.m24112j(((AbstractC0647v) abstractC0553g).getViewModelStore()) : new C0571m(false);
            return;
        }
        throw new IllegalStateException("Already attached");
    }

    /* renamed from: g0 */
    public C0552f m24166g0() {
        C0552f c0552f = this.f3118t;
        if (c0552f != null) {
            return c0552f;
        }
        Fragment fragment = this.f3116r;
        return fragment != null ? fragment.mFragmentManager.m24166g0() : this.f3119u;
    }

    /* renamed from: h */
    public void m24165h(Fragment fragment) {
        if (m24144r0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f3102d.m24084a(fragment);
            if (m24144r0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (!m24142s0(fragment)) {
                return;
            }
            this.f3120v = true;
        }
    }

    /* renamed from: h0 */
    public List<Fragment> m24164h0() {
        return this.f3102d.m24072m();
    }

    /* renamed from: i */
    public AbstractC0579r m24163i() {
        return new C0540a(this);
    }

    /* renamed from: i0 */
    public LayoutInflater.Factory2 m24162i0() {
        return this.f3105g;
    }

    /* renamed from: j0 */
    public C0555i m24160j0() {
        return this.f3112n;
    }

    /* renamed from: k */
    boolean m24159k() {
        boolean z = false;
        for (Fragment fragment : this.f3102d.m24074k()) {
            if (fragment != null) {
                z = m24142s0(fragment);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k0 */
    public Fragment m24158k0() {
        return this.f3116r;
    }

    /* renamed from: l0 */
    public Fragment m24156l0() {
        return this.f3117s;
    }

    /* renamed from: n */
    void m24153n(C0540a c0540a, boolean z, boolean z2, boolean z3) {
        if (z) {
            c0540a.m24313A(z3);
        } else {
            c0540a.m24299z();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(c0540a);
        arrayList2.add(Boolean.valueOf(z));
        if (z2) {
            C0581s.m24043B(this, arrayList, arrayList2, 0, 1, true, this.f3111m);
        }
        if (z3) {
            m24233A0(this.f3113o, true);
        }
        for (Fragment fragment : this.f3102d.m24074k()) {
            if (fragment != null && fragment.mView != null && fragment.mIsNewlyAdded && c0540a.m24310D(fragment.mContainerId)) {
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
    public C0646u m24152n0(Fragment fragment) {
        return this.f3098E.m24110l(fragment);
    }

    /* renamed from: o0 */
    void m24150o0() {
        m24202Q(true);
        if (this.f3107i.m26483c()) {
            m24221G0();
        } else {
            this.f3106h.m26485c();
        }
    }

    /* renamed from: p0 */
    public void m24148p0(Fragment fragment) {
        if (m24144r0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (!fragment.mHidden) {
            fragment.mHidden = true;
            fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
            m24185Y0(fragment);
        }
    }

    /* renamed from: q */
    public void m24147q(Fragment fragment) {
        if (m24144r0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (!fragment.mDetached) {
            fragment.mDetached = true;
            if (!fragment.mAdded) {
                return;
            }
            if (m24144r0(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f3102d.m24069p(fragment);
            if (m24142s0(fragment)) {
                this.f3120v = true;
            }
            m24185Y0(fragment);
        }
    }

    /* renamed from: q0 */
    public boolean m24146q0() {
        return this.f3123y;
    }

    /* renamed from: r */
    public void m24145r() {
        this.f3121w = false;
        this.f3122x = false;
        m24216J(2);
    }

    /* renamed from: s */
    public void m24143s(Configuration configuration) {
        for (Fragment fragment : this.f3102d.m24072m()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
            }
        }
    }

    /* renamed from: t */
    public boolean m24141t(MenuItem menuItem) {
        if (this.f3113o < 1) {
            return false;
        }
        for (Fragment fragment : this.f3102d.m24072m()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: t0 */
    public boolean m24140t0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        AbstractC0557j abstractC0557j = fragment.mFragmentManager;
        return fragment.equals(abstractC0557j.m24156l0()) && m24140t0(abstractC0557j.f3116r);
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
    public void m24139u() {
        this.f3121w = false;
        this.f3122x = false;
        m24216J(1);
    }

    /* renamed from: u0 */
    public boolean m24138u0(int i) {
        return this.f3113o >= i;
    }

    /* renamed from: v */
    public boolean m24137v(Menu menu, MenuInflater menuInflater) {
        if (this.f3113o < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.f3102d.m24072m()) {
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
    public boolean m24136v0() {
        return this.f3121w || this.f3122x;
    }

    /* renamed from: w */
    public void m24135w() {
        this.f3123y = true;
        m24202Q(true);
        m24208N();
        m24216J(-1);
        this.f3114p = null;
        this.f3115q = null;
        this.f3116r = null;
        if (this.f3106h != null) {
            this.f3107i.m26482d();
            this.f3106h = null;
        }
    }

    /* renamed from: w0 */
    public void m24134w0(Fragment fragment) {
        if (this.f3102d.m24082c(fragment.mWho)) {
            return;
        }
        C0575o c0575o = new C0575o(this.f3112n, fragment);
        c0575o.m24094k(this.f3114p.m24260f().getClassLoader());
        this.f3102d.m24071n(c0575o);
        if (fragment.f2983xe2089496) {
            if (fragment.mRetainInstance) {
                m24171e(fragment);
            } else {
                m24205O0(fragment);
            }
            fragment.f2983xe2089496 = false;
        }
        c0575o.m24087r(this.f3113o);
        if (!m24144r0(2)) {
            return;
        }
        Log.v("FragmentManager", "Added fragment to active set " + fragment);
    }

    /* renamed from: x */
    public void m24133x() {
        m24216J(1);
    }

    /* renamed from: y */
    public void m24131y() {
        for (Fragment fragment : this.f3102d.m24072m()) {
            if (fragment != null) {
                fragment.performLowMemory();
            }
        }
    }

    /* renamed from: z */
    public void m24129z(boolean z) {
        for (Fragment fragment : this.f3102d.m24072m()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z);
            }
        }
    }

    /* renamed from: z0 */
    public void m24128z0(Fragment fragment) {
        if (!this.f3102d.m24082c(fragment.mWho)) {
            if (!m24144r0(3)) {
                return;
            }
            Log.d("FragmentManager", "Ignoring moving " + fragment + " to state " + this.f3113o + "since it is not added to " + this);
            return;
        }
        m24231B0(fragment);
        if (fragment.mView != null) {
            Fragment m24075j = this.f3102d.m24075j(fragment);
            if (m24075j != null) {
                View view = m24075j.mView;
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
                C0543c.C0548d m24294b = C0543c.m24294b(this.f3114p.m24260f(), this.f3115q, fragment, true);
                if (m24294b != null) {
                    Animation animation = m24294b.f3074a;
                    if (animation != null) {
                        fragment.mView.startAnimation(animation);
                    } else {
                        m24294b.f3075b.setTarget(fragment.mView);
                        m24294b.f3075b.start();
                    }
                }
            }
        }
        if (!fragment.mHiddenChanged) {
            return;
        }
        m24151o(fragment);
    }
}
