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
import androidx.activity.AbstractC0036b;
import androidx.activity.AbstractC0037c;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.C0532c;
import androidx.fragment.app.C0570s;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AbstractC0605e;
import androidx.lifecycle.AbstractC0610h;
import androidx.lifecycle.AbstractC0634v;
import androidx.lifecycle.C0633u;
import com.umeng.analytics.pro.C6553o;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p006b.p020d.C0910b;
import p006b.p028g.p034h.C1020a;
import p006b.p028g.p037k.C1057b;
import p006b.p049l.C1205b;

/* renamed from: androidx.fragment.app.j */
/* loaded from: classes.dex */
public abstract class AbstractC0546j {

    /* renamed from: a */
    private static boolean f3092a = false;

    /* renamed from: A */
    private ArrayList<C0529a> f3093A;

    /* renamed from: B */
    private ArrayList<Boolean> f3094B;

    /* renamed from: C */
    private ArrayList<Fragment> f3095C;

    /* renamed from: D */
    private ArrayList<C0556j> f3096D;

    /* renamed from: E */
    private C0560m f3097E;

    /* renamed from: c */
    private boolean f3100c;

    /* renamed from: e */
    ArrayList<C0529a> f3102e;

    /* renamed from: f */
    private ArrayList<Fragment> f3103f;

    /* renamed from: h */
    private OnBackPressedDispatcher f3105h;

    /* renamed from: k */
    private ArrayList<AbstractC0553g> f3108k;

    /* renamed from: p */
    AbstractC0542g<?> f3113p;

    /* renamed from: q */
    AbstractC0539d f3114q;

    /* renamed from: r */
    private Fragment f3115r;

    /* renamed from: s */
    Fragment f3116s;

    /* renamed from: v */
    private boolean f3119v;

    /* renamed from: w */
    private boolean f3120w;

    /* renamed from: x */
    private boolean f3121x;

    /* renamed from: y */
    private boolean f3122y;

    /* renamed from: z */
    private boolean f3123z;

    /* renamed from: b */
    private final ArrayList<AbstractC0554h> f3099b = new ArrayList<>();

    /* renamed from: d */
    private final C0567q f3101d = new C0567q();

    /* renamed from: g */
    private final LayoutInflater$Factory2C0543h f3104g = new LayoutInflater$Factory2C0543h(this);

    /* renamed from: i */
    private final AbstractC0036b f3106i = new C0547a(false);

    /* renamed from: j */
    private final AtomicInteger f3107j = new AtomicInteger();

    /* renamed from: l */
    private ConcurrentHashMap<Fragment, HashSet<C1020a>> f3109l = new ConcurrentHashMap<>();

    /* renamed from: m */
    private final C0570s.AbstractC0577g f3110m = new C0548b();

    /* renamed from: n */
    private final C0544i f3111n = new C0544i(this);

    /* renamed from: o */
    int f3112o = -1;

    /* renamed from: t */
    private C0541f f3117t = null;

    /* renamed from: u */
    private C0541f f3118u = new C0549c();

    /* renamed from: F */
    private Runnable f3098F = new RunnableC0550d();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.j$a */
    /* loaded from: classes.dex */
    public class C0547a extends AbstractC0036b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0547a(boolean z) {
            super(z);
            AbstractC0546j.this = r1;
        }

        @Override // androidx.activity.AbstractC0036b
        /* renamed from: b */
        public void mo147b() {
            AbstractC0546j.this.mo3367o0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.j$b */
    /* loaded from: classes.dex */
    public class C0548b implements C0570s.AbstractC0577g {
        C0548b() {
            AbstractC0546j.this = r1;
        }

        @Override // androidx.fragment.app.C0570s.AbstractC0577g
        /* renamed from: a */
        public void mo3386a(Fragment fragment, C1020a c1020a) {
            if (!c1020a.mo5838c()) {
                AbstractC0546j.this.mo3328L0(fragment, c1020a);
            }
        }

        @Override // androidx.fragment.app.C0570s.AbstractC0577g
        /* renamed from: b */
        public void mo3387b(Fragment fragment, C1020a c1020a) {
            AbstractC0546j.this.mo3349c(fragment, c1020a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.j$c */
    /* loaded from: classes.dex */
    public class C0549c extends C0541f {
        C0549c() {
            AbstractC0546j.this = r1;
        }

        @Override // androidx.fragment.app.C0541f
        /* renamed from: a */
        public Fragment mo3290a(ClassLoader classLoader, String str) {
            AbstractC0542g<?> abstractC0542g = AbstractC0546j.this.f3113p;
            return abstractC0542g.mo3265a(abstractC0542g.mo3292f(), str, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.fragment.app.j$d */
    /* loaded from: classes.dex */
    public class RunnableC0550d implements Runnable {
        RunnableC0550d() {
            AbstractC0546j.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC0546j.this.mo3333Q(true);
        }
    }

    /* renamed from: androidx.fragment.app.j$e */
    /* loaded from: classes.dex */
    public class C0551e extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ ViewGroup f3128a;

        /* renamed from: b */
        final /* synthetic */ View f3129b;

        /* renamed from: c */
        final /* synthetic */ Fragment f3130c;

        C0551e(ViewGroup viewGroup, View view, Fragment fragment) {
            AbstractC0546j.this = r1;
            this.f3128a = viewGroup;
            this.f3129b = view;
            this.f3130c = fragment;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3128a.endViewTransition(this.f3129b);
            animator.removeListener(this);
            Fragment fragment = this.f3130c;
            View view = fragment.mView;
            if (view == null || !fragment.mHidden) {
                return;
            }
            view.setVisibility(8);
        }
    }

    /* renamed from: androidx.fragment.app.j$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0552f {
    }

    /* renamed from: androidx.fragment.app.j$g */
    /* loaded from: classes.dex */
    public interface AbstractC0553g {
        /* renamed from: a */
        void mo3390a();
    }

    /* renamed from: androidx.fragment.app.j$h */
    /* loaded from: classes.dex */
    public interface AbstractC0554h {
        /* renamed from: a */
        boolean mo3232a(ArrayList<C0529a> arrayList, ArrayList<Boolean> arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.fragment.app.j$i */
    /* loaded from: classes.dex */
    public class C0555i implements AbstractC0554h {

        /* renamed from: a */
        final String f3132a;

        /* renamed from: b */
        final int f3133b;

        /* renamed from: c */
        final int f3134c;

        C0555i(String str, int i, int i2) {
            AbstractC0546j.this = r1;
            this.f3132a = str;
            this.f3133b = i;
            this.f3134c = i2;
        }

        @Override // androidx.fragment.app.AbstractC0546j.AbstractC0554h
        /* renamed from: a */
        public boolean mo3232a(ArrayList<C0529a> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = AbstractC0546j.this.f3116s;
            if (fragment == null || this.f3133b >= 0 || this.f3132a != null || !fragment.getChildFragmentManager().mo3322G0()) {
                return AbstractC0546j.this.mo3325I0(arrayList, arrayList2, this.f3132a, this.f3133b, this.f3134c);
            }
            return false;
        }
    }

    /* renamed from: androidx.fragment.app.j$j */
    /* loaded from: classes.dex */
    public static class C0556j implements Fragment.AbstractC0520f {

        /* renamed from: a */
        final boolean f3136a;

        /* renamed from: b */
        final C0529a f3137b;

        /* renamed from: c */
        private int f3138c;

        C0556j(C0529a c0529a, boolean z) {
            this.f3136a = z;
            this.f3137b = c0529a;
        }

        @Override // androidx.fragment.app.Fragment.AbstractC0520f
        /* renamed from: a */
        public void mo3144a() {
            this.f3138c++;
        }

        @Override // androidx.fragment.app.Fragment.AbstractC0520f
        /* renamed from: b */
        public void mo3145b() {
            int i = this.f3138c - 1;
            this.f3138c = i;
            if (i != 0) {
                return;
            }
            this.f3137b.f3045t.mo3339U0();
        }

        /* renamed from: c */
        void mo3391c() {
            C0529a c0529a = this.f3137b;
            c0529a.f3045t.mo3365n(c0529a, this.f3136a, false, false);
        }

        /* renamed from: d */
        void mo3392d() {
            boolean z = this.f3138c > 0;
            for (Fragment fragment : this.f3137b.f3045t.mo3358h0()) {
                fragment.m33001x490a11e0(null);
                if (z && fragment.isPostponed()) {
                    fragment.startPostponedEnterTransition();
                }
            }
            C0529a c0529a = this.f3137b;
            c0529a.f3045t.mo3365n(c0529a, this.f3136a, !z, true);
        }

        /* renamed from: e */
        public boolean mo3393e() {
            return this.f3138c == 0;
        }
    }

    /* renamed from: C */
    private void m2934C(Fragment fragment) {
        if (fragment == null || !fragment.equals(mo3341W(fragment.mWho))) {
            return;
        }
        fragment.m33003x9ab5812f();
    }

    /* renamed from: H0 */
    private boolean m2935H0(String str, int i, int i2) {
        mo3333Q(false);
        m2941P(true);
        Fragment fragment = this.f3116s;
        if (fragment == null || i >= 0 || str != null || !fragment.getChildFragmentManager().mo3322G0()) {
            boolean mo3325I0 = mo3325I0(this.f3093A, this.f3094B, str, i, i2);
            if (mo3325I0) {
                this.f3100c = true;
                try {
                    m2940N0(this.f3093A, this.f3094B);
                } finally {
                    m2958m();
                }
            }
            m2953c1();
            m2938L();
            this.f3101d.mo3450b();
            return mo3325I0;
        }
        return true;
    }

    /* renamed from: J */
    private void m2936J(int i) {
        try {
            this.f3100c = true;
            this.f3101d.mo3452d(i);
            mo3311A0(i, false);
            this.f3100c = false;
            mo3333Q(true);
        } catch (Throwable th) {
            this.f3100c = false;
            throw th;
        }
    }

    /* renamed from: J0 */
    private int m2937J0(ArrayList<C0529a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, C0910b<Fragment> c0910b) {
        int i3 = i2;
        for (int i4 = i2 - 1; i4 >= i; i4--) {
            C0529a c0529a = arrayList.get(i4);
            boolean booleanValue = arrayList2.get(i4).booleanValue();
            if (c0529a.mo3228G() && !c0529a.mo3227E(arrayList, i4 + 1, i2)) {
                if (this.f3096D == null) {
                    this.f3096D = new ArrayList<>();
                }
                C0556j c0556j = new C0556j(c0529a, booleanValue);
                this.f3096D.add(c0556j);
                c0529a.mo3230I(c0556j);
                if (booleanValue) {
                    c0529a.mo3248z();
                } else {
                    c0529a.mo3223A(false);
                }
                i3--;
                if (i4 != i3) {
                    arrayList.remove(i4);
                    arrayList.add(i3, c0529a);
                }
                m2948a(c0910b);
            }
        }
        return i3;
    }

    /* renamed from: L */
    private void m2938L() {
        if (this.f3123z) {
            this.f3123z = false;
            m2950a1();
        }
    }

    /* renamed from: N */
    private void m2939N() {
        if (!this.f3109l.isEmpty()) {
            for (Fragment fragment : this.f3109l.keySet()) {
                m2956j(fragment);
                mo3314C0(fragment, fragment.getStateAfterAnimating());
            }
        }
    }

    /* renamed from: N0 */
    private void m2940N0(ArrayList<C0529a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        m2946V(arrayList, arrayList2);
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!arrayList.get(i).f3194r) {
                if (i2 != i) {
                    m2945T(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (arrayList2.get(i).booleanValue()) {
                    while (i2 < size && arrayList2.get(i2).booleanValue() && !arrayList.get(i2).f3194r) {
                        i2++;
                    }
                }
                m2945T(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 == size) {
            return;
        }
        m2945T(arrayList, arrayList2, i2, size);
    }

    /* renamed from: P */
    private void m2941P(boolean z) {
        if (!this.f3100c) {
            if (this.f3113p == null) {
                if (!this.f3122y) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            } else if (Looper.myLooper() != this.f3113p.mo3293g().getLooper()) {
                throw new IllegalStateException("Must be called from main thread of fragment host");
            } else {
                if (!z) {
                    m2957l();
                }
                if (this.f3093A == null) {
                    this.f3093A = new ArrayList<>();
                    this.f3094B = new ArrayList<>();
                }
                this.f3100c = true;
                try {
                    m2946V(null, null);
                    return;
                } finally {
                    this.f3100c = false;
                }
            }
        }
        throw new IllegalStateException("FragmentManager is already executing transactions");
    }

    /* renamed from: P0 */
    private void m2942P0() {
        if (this.f3108k != null) {
            for (int i = 0; i < this.f3108k.size(); i++) {
                this.f3108k.get(i).mo3390a();
            }
        }
    }

    /* renamed from: R0 */
    public static int m2943R0(int i) {
        if (i != 4097) {
            if (i == 4099) {
                return C6553o.C6555a.f24594c;
            }
            if (i == 8194) {
                return C6553o.C6555a.f24592a;
            }
            return 0;
        }
        return C6553o.C6555a.f24608q;
    }

    /* renamed from: S */
    private static void m2944S(ArrayList<C0529a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        while (i < i2) {
            C0529a c0529a = arrayList.get(i);
            boolean z = true;
            if (arrayList2.get(i).booleanValue()) {
                c0529a.mo3244v(-1);
                if (i != i2 - 1) {
                    z = false;
                }
                c0529a.mo3223A(z);
            } else {
                c0529a.mo3244v(1);
                c0529a.mo3248z();
            }
            i++;
        }
    }

    /* renamed from: T */
    private void m2945T(ArrayList<C0529a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        int i3;
        int i4 = i;
        boolean z = arrayList.get(i4).f3194r;
        ArrayList<Fragment> arrayList3 = this.f3095C;
        if (arrayList3 == null) {
            this.f3095C = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.f3095C.addAll(this.f3101d.mo3461m());
        Fragment mo3364l0 = mo3364l0();
        boolean z2 = false;
        for (int i5 = i4; i5 < i2; i5++) {
            C0529a c0529a = arrayList.get(i5);
            mo3364l0 = !arrayList2.get(i5).booleanValue() ? c0529a.mo3224B(this.f3095C, mo3364l0) : c0529a.mo3231J(this.f3095C, mo3364l0);
            z2 = z2 || c0529a.f3185i;
        }
        this.f3095C.clear();
        if (!z) {
            C0570s.m3139B(this, arrayList, arrayList2, i, i2, false, this.f3110m);
        }
        m2944S(arrayList, arrayList2, i, i2);
        if (z) {
            C0910b<Fragment> c0910b = new C0910b<>();
            m2948a(c0910b);
            int m2937J0 = m2937J0(arrayList, arrayList2, i, i2, c0910b);
            m2965y0(c0910b);
            i3 = m2937J0;
        } else {
            i3 = i2;
        }
        if (i3 != i4 && z) {
            C0570s.m3139B(this, arrayList, arrayList2, i, i3, true, this.f3110m);
            mo3311A0(this.f3112o, true);
        }
        while (i4 < i2) {
            C0529a c0529a2 = arrayList.get(i4);
            if (arrayList2.get(i4).booleanValue() && c0529a2.f3047v >= 0) {
                c0529a2.f3047v = -1;
            }
            c0529a2.mo3229H();
            i4++;
        }
        if (z2) {
            m2942P0();
        }
    }

    /* renamed from: V */
    private void m2946V(ArrayList<C0529a> arrayList, ArrayList<Boolean> arrayList2) {
        int indexOf;
        int indexOf2;
        ArrayList<C0556j> arrayList3 = this.f3096D;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i = 0;
        while (i < size) {
            C0556j c0556j = this.f3096D.get(i);
            if (arrayList == null || c0556j.f3136a || (indexOf2 = arrayList.indexOf(c0556j.f3137b)) == -1 || arrayList2 == null || !arrayList2.get(indexOf2).booleanValue()) {
                if (c0556j.mo3393e() || (arrayList != null && c0556j.f3137b.mo3227E(arrayList, 0, arrayList.size()))) {
                    this.f3096D.remove(i);
                    i--;
                    size--;
                    if (arrayList == null || c0556j.f3136a || (indexOf = arrayList.indexOf(c0556j.f3137b)) == -1 || arrayList2 == null || !arrayList2.get(indexOf).booleanValue()) {
                        c0556j.mo3392d();
                    }
                }
                i++;
            } else {
                this.f3096D.remove(i);
                i--;
                size--;
            }
            c0556j.mo3391c();
            i++;
        }
    }

    /* renamed from: Y0 */
    private void m2947Y0(Fragment fragment) {
        ViewGroup m2955f0 = m2955f0(fragment);
        if (m2955f0 != null) {
            int i = C1205b.f6015b;
            if (m2955f0.getTag(i) == null) {
                m2955f0.setTag(i, fragment);
            }
            ((Fragment) m2955f0.getTag(i)).setNextAnim(fragment.getNextAnim());
        }
    }

    /* renamed from: a */
    private void m2948a(C0910b<Fragment> c0910b) {
        int i = this.f3112o;
        if (i < 1) {
            return;
        }
        int min = Math.min(i, 3);
        for (Fragment fragment : this.f3101d.mo3461m()) {
            if (fragment.mState < min) {
                mo3314C0(fragment, min);
                if (fragment.mView != null && !fragment.mHidden && fragment.mIsNewlyAdded) {
                    c0910b.add(fragment);
                }
            }
        }
    }

    /* renamed from: a0 */
    private void m2949a0() {
        if (this.f3096D != null) {
            while (!this.f3096D.isEmpty()) {
                this.f3096D.remove(0).mo3392d();
            }
        }
    }

    /* renamed from: a1 */
    private void m2950a1() {
        for (Fragment fragment : this.f3101d.mo3459k()) {
            if (fragment != null) {
                mo3318E0(fragment);
            }
        }
    }

    /* renamed from: b0 */
    private boolean m2951b0(ArrayList<C0529a> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.f3099b) {
            if (this.f3099b.isEmpty()) {
                return false;
            }
            int size = this.f3099b.size();
            boolean z = false;
            for (int i = 0; i < size; i++) {
                z |= this.f3099b.get(i).mo3232a(arrayList, arrayList2);
            }
            this.f3099b.clear();
            this.f3113p.mo3293g().removeCallbacks(this.f3098F);
            return z;
        }
    }

    /* renamed from: b1 */
    private void m2952b1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C1057b("FragmentManager"));
        AbstractC0542g<?> abstractC0542g = this.f3113p;
        try {
            if (abstractC0542g != null) {
                abstractC0542g.mo3180i("  ", null, printWriter, new String[0]);
            } else {
                mo3329M("  ", null, printWriter, new String[0]);
            }
        } catch (Exception e) {
            Log.e("FragmentManager", "Failed dumping state", e);
        }
        throw runtimeException;
    }

    /* renamed from: c1 */
    private void m2953c1() {
        synchronized (this.f3099b) {
            boolean z = true;
            if (!this.f3099b.isEmpty()) {
                this.f3106i.mo151f(true);
                return;
            }
            AbstractC0036b abstractC0036b = this.f3106i;
            if (mo3350c0() <= 0 || !mo3374t0(this.f3115r)) {
                z = false;
            }
            abstractC0036b.mo151f(z);
        }
    }

    /* renamed from: d0 */
    private C0560m m2954d0(Fragment fragment) {
        return this.f3097E.mo3406i(fragment);
    }

    /* renamed from: f0 */
    private ViewGroup m2955f0(Fragment fragment) {
        if (fragment.mContainerId > 0 && this.f3114q.mo3143c()) {
            View mo3142b = this.f3114q.mo3142b(fragment.mContainerId);
            if (mo3142b instanceof ViewGroup) {
                return (ViewGroup) mo3142b;
            }
        }
        return null;
    }

    /* renamed from: j */
    private void m2956j(Fragment fragment) {
        HashSet<C1020a> hashSet = this.f3109l.get(fragment);
        if (hashSet != null) {
            Iterator<C1020a> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().mo5836a();
            }
            hashSet.clear();
            m2961p(fragment);
            this.f3109l.remove(fragment);
        }
    }

    /* renamed from: l */
    private void m2957l() {
        if (!mo3379v0()) {
            return;
        }
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
    }

    /* renamed from: m */
    private void m2958m() {
        this.f3100c = false;
        this.f3094B.clear();
        this.f3093A.clear();
    }

    /* renamed from: m0 */
    public static Fragment m2959m0(View view) {
        Object tag = view.getTag(C1205b.f6014a);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    /* renamed from: o */
    private void m2960o(Fragment fragment) {
        Animator animator;
        if (fragment.mView != null) {
            C0532c.C0537d m2871b = C0532c.m2871b(this.f3113p.mo3292f(), this.f3114q, fragment, !fragment.mHidden);
            if (m2871b == null || (animator = m2871b.f3074b) == null) {
                if (m2871b != null) {
                    fragment.mView.startAnimation(m2871b.f3073a);
                    m2871b.f3073a.start();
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
                    m2871b.f3074b.addListener(new C0551e(viewGroup, view, fragment));
                }
                m2871b.f3074b.start();
            }
        }
        if (fragment.mAdded && m2963s0(fragment)) {
            this.f3119v = true;
        }
        fragment.mHiddenChanged = false;
        fragment.onHiddenChanged(fragment.mHidden);
    }

    /* renamed from: p */
    private void m2961p(Fragment fragment) {
        fragment.performDestroyView();
        this.f3111n.mo3309n(fragment, false);
        fragment.mContainer = null;
        fragment.mView = null;
        fragment.mViewLifecycleOwner = null;
        fragment.mViewLifecycleOwnerLiveData.mo3555l(null);
        fragment.mInLayout = false;
    }

    /* renamed from: r0 */
    public static boolean m2962r0(int i) {
        return f3092a || Log.isLoggable("FragmentManager", i);
    }

    /* renamed from: s0 */
    private boolean m2963s0(Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.mo3362k();
    }

    /* renamed from: x0 */
    private void m2964x0(C0564o c0564o) {
        Fragment mo3429i = c0564o.mo3429i();
        if (!this.f3101d.mo3451c(mo3429i.mWho)) {
            return;
        }
        if (m2962r0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + mo3429i);
        }
        this.f3101d.mo3463o(c0564o);
        mo3332O0(mo3429i);
    }

    /* renamed from: y0 */
    private void m2965y0(C0910b<Fragment> c0910b) {
        int size = c0910b.size();
        for (int i = 0; i < size; i++) {
            Fragment mo5278i = c0910b.mo5278i(i);
            if (!mo5278i.mAdded) {
                View requireView = mo5278i.requireView();
                mo5278i.mPostponedAlpha = requireView.getAlpha();
                requireView.setAlpha(0.0f);
            }
        }
    }

    /* renamed from: A */
    public boolean mo3310A(MenuItem menuItem) {
        if (this.f3112o < 1) {
            return false;
        }
        for (Fragment fragment : this.f3101d.mo3461m()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: A0 */
    public void mo3311A0(int i, boolean z) {
        AbstractC0542g<?> abstractC0542g;
        if (this.f3113p != null || i == -1) {
            if (!z && i == this.f3112o) {
                return;
            }
            this.f3112o = i;
            for (Fragment fragment : this.f3101d.mo3461m()) {
                mo3385z0(fragment);
            }
            for (Fragment fragment2 : this.f3101d.mo3459k()) {
                if (fragment2 != null && !fragment2.mIsNewlyAdded) {
                    mo3385z0(fragment2);
                }
            }
            m2950a1();
            if (!this.f3119v || (abstractC0542g = this.f3113p) == null || this.f3112o != 4) {
                return;
            }
            abstractC0542g.mo3188q();
            this.f3119v = false;
            return;
        }
        throw new IllegalStateException("No activity");
    }

    /* renamed from: B */
    public void mo3312B(Menu menu) {
        if (this.f3112o < 1) {
            return;
        }
        for (Fragment fragment : this.f3101d.mo3461m()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    /* renamed from: B0 */
    public void mo3313B0(Fragment fragment) {
        mo3314C0(fragment, this.f3112o);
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
    public void mo3314C0(Fragment fragment, int i) {
        Fragment mo3341W;
        ViewGroup viewGroup;
        C0564o mo3460l = this.f3101d.mo3460l(fragment.mWho);
        int i2 = 1;
        if (mo3460l == null) {
            mo3460l = new C0564o(this.f3111n, fragment);
            mo3460l.mo3437r(1);
        }
        int min = Math.min(i, mo3460l.mo3423c());
        int i3 = fragment.mState;
        C0532c.C0537d c0537d = null;
        if (i3 <= min) {
            if (i3 < min && !this.f3109l.isEmpty()) {
                m2956j(fragment);
            }
            int i4 = fragment.mState;
            if (i4 != -1) {
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                        }
                        if (min > 2) {
                            mo3460l.mo3438s();
                        }
                        if (min > 3) {
                            mo3460l.mo3433m();
                        }
                    }
                    if (min > -1) {
                        mo3460l.mo3428h();
                    }
                    if (min > 1) {
                        mo3460l.mo3425e(this.f3114q);
                        mo3460l.mo3421a();
                        mo3460l.mo3432l();
                    }
                    if (min > 2) {
                    }
                    if (min > 3) {
                    }
                }
            } else if (min > -1) {
                if (m2962r0(3)) {
                    Log.d("FragmentManager", "moveto ATTACHED: " + fragment);
                }
                Fragment fragment2 = fragment.mTarget;
                if (fragment2 != null) {
                    if (!fragment2.equals(mo3341W(fragment2.mWho))) {
                        throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTarget + " that does not belong to this FragmentManager!");
                    }
                    Fragment fragment3 = fragment.mTarget;
                    if (fragment3.mState < 1) {
                        mo3314C0(fragment3, 1);
                    }
                    fragment.mTargetWho = fragment.mTarget.mWho;
                    fragment.mTarget = null;
                }
                String str = fragment.mTargetWho;
                if (str != null) {
                    Fragment mo3341W2 = mo3341W(str);
                    if (mo3341W2 == null) {
                        throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTargetWho + " that does not belong to this FragmentManager!");
                    } else if (mo3341W2.mState < 1) {
                        mo3314C0(mo3341W2, 1);
                    }
                }
                mo3460l.mo3422b(this.f3113p, this, this.f3115r);
            }
            if (min > 0) {
                mo3460l.mo3424d();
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
                                    mo3460l.mo3430j();
                                }
                            }
                        }
                        if (min < 3) {
                            mo3460l.mo3439t();
                        }
                    }
                    if (min < 2) {
                        if (m2962r0(3)) {
                            Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + fragment);
                        }
                        if (fragment.mView != null && this.f3113p.mo3184m(fragment) && fragment.mSavedViewState == null) {
                            mo3460l.mo3436q();
                        }
                        View view = fragment.mView;
                        if (view != null && (viewGroup = fragment.mContainer) != null) {
                            viewGroup.endViewTransition(view);
                            fragment.mView.clearAnimation();
                            if (!fragment.isRemovingParent()) {
                                if (this.f3112o > -1 && !this.f3122y && fragment.mView.getVisibility() == 0 && fragment.mPostponedAlpha >= 0.0f) {
                                    c0537d = C0532c.m2871b(this.f3113p.mo3292f(), this.f3114q, fragment, false);
                                }
                                fragment.mPostponedAlpha = 0.0f;
                                ViewGroup viewGroup2 = fragment.mContainer;
                                View view2 = fragment.mView;
                                if (c0537d != null) {
                                    fragment.setStateAfterAnimating(min);
                                    C0532c.m2870a(fragment, c0537d, this.f3110m);
                                }
                                viewGroup2.removeView(view2);
                                if (viewGroup2 != fragment.mContainer) {
                                    return;
                                }
                            }
                        }
                        if (this.f3109l.get(fragment) == null) {
                            m2961p(fragment);
                        } else {
                            fragment.setStateAfterAnimating(min);
                        }
                    }
                }
                if (min < 1) {
                    if (fragment.mRemoving && !fragment.isInBackStack()) {
                        z = true;
                    }
                    if (z || this.f3097E.mo3411o(fragment)) {
                        m2964x0(mo3460l);
                    } else {
                        String str2 = fragment.mTargetWho;
                        if (str2 != null && (mo3341W = mo3341W(str2)) != null && mo3341W.getRetainInstance()) {
                            fragment.mTarget = mo3341W;
                        }
                    }
                    if (this.f3109l.get(fragment) != null) {
                        fragment.setStateAfterAnimating(min);
                        if (i2 < 0) {
                            mo3460l.mo3427g(this.f3097E);
                        }
                        min = i2;
                    } else {
                        mo3460l.mo3426f(this.f3113p, this.f3097E);
                    }
                }
            }
            i2 = min;
            if (i2 < 0) {
            }
            min = i2;
        }
        if (fragment.mState != min) {
            if (m2962r0(3)) {
                Log.d("FragmentManager", "moveToState: Fragment state for " + fragment + " not updated inline; expected state " + min + " found " + fragment.mState);
            }
            fragment.mState = min;
        }
    }

    /* renamed from: D */
    public void mo3315D() {
        m2936J(3);
    }

    /* renamed from: D0 */
    public void mo3316D0() {
        if (this.f3113p == null) {
            return;
        }
        this.f3120w = false;
        this.f3121x = false;
        for (Fragment fragment : this.f3101d.mo3461m()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    /* renamed from: E */
    public void mo3317E(boolean z) {
        for (Fragment fragment : this.f3101d.mo3461m()) {
            if (fragment != null) {
                fragment.m33004xe1d54fb5(z);
            }
        }
    }

    /* renamed from: E0 */
    public void mo3318E0(Fragment fragment) {
        if (fragment.mDeferStart) {
            if (this.f3100c) {
                this.f3123z = true;
                return;
            }
            fragment.mDeferStart = false;
            mo3314C0(fragment, this.f3112o);
        }
    }

    /* renamed from: F */
    public boolean mo3319F(Menu menu) {
        boolean z = false;
        if (this.f3112o < 1) {
            return false;
        }
        for (Fragment fragment : this.f3101d.mo3461m()) {
            if (fragment != null && fragment.performPrepareOptionsMenu(menu)) {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: F0 */
    public void mo3320F0(int i, int i2) {
        if (i >= 0) {
            mo3331O(new C0555i(null, i, i2), false);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i);
    }

    /* renamed from: G */
    public void mo3321G() {
        m2953c1();
        m2934C(this.f3116s);
    }

    /* renamed from: G0 */
    public boolean mo3322G0() {
        return m2935H0(null, -1, 0);
    }

    /* renamed from: H */
    public void mo3323H() {
        this.f3120w = false;
        this.f3121x = false;
        m2936J(4);
    }

    /* renamed from: I */
    public void mo3324I() {
        this.f3120w = false;
        this.f3121x = false;
        m2936J(3);
    }

    /* renamed from: I0 */
    boolean mo3325I0(ArrayList<C0529a> arrayList, ArrayList<Boolean> arrayList2, String str, int i, int i2) {
        int i3;
        ArrayList<C0529a> arrayList3 = this.f3102e;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i < 0 && (i2 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f3102e.remove(size));
            arrayList2.add(Boolean.TRUE);
        } else {
            if (str != null || i >= 0) {
                int size2 = arrayList3.size() - 1;
                while (size2 >= 0) {
                    C0529a c0529a = this.f3102e.get(size2);
                    if ((str != null && str.equals(c0529a.mo3225C())) || (i >= 0 && i == c0529a.f3047v)) {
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
                        C0529a c0529a2 = this.f3102e.get(size2);
                        if (str == null || !str.equals(c0529a2.mo3225C())) {
                            if (i < 0 || i != c0529a2.f3047v) {
                                break;
                            }
                        }
                    }
                }
                i3 = size2;
            } else {
                i3 = -1;
            }
            if (i3 == this.f3102e.size() - 1) {
                return false;
            }
            for (int size3 = this.f3102e.size() - 1; size3 > i3; size3--) {
                arrayList.add(this.f3102e.remove(size3));
                arrayList2.add(Boolean.TRUE);
            }
        }
        return true;
    }

    /* renamed from: K */
    public void mo3326K() {
        this.f3121x = true;
        m2936J(2);
    }

    /* renamed from: K0 */
    public void mo3327K0(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager != this) {
            m2952b1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, fragment.mWho);
    }

    /* renamed from: L0 */
    void mo3328L0(Fragment fragment, C1020a c1020a) {
        HashSet<C1020a> hashSet = this.f3109l.get(fragment);
        if (hashSet == null || !hashSet.remove(c1020a) || !hashSet.isEmpty()) {
            return;
        }
        this.f3109l.remove(fragment);
        if (fragment.mState >= 3) {
            return;
        }
        m2961p(fragment);
        mo3314C0(fragment, fragment.getStateAfterAnimating());
    }

    /* renamed from: M */
    public void mo3329M(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f3101d.mo3453e(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.f3103f;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i = 0; i < size2; i++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(this.f3103f.get(i).toString());
            }
        }
        ArrayList<C0529a> arrayList2 = this.f3102e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i2 = 0; i2 < size; i2++) {
                C0529a c0529a = this.f3102e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(c0529a.toString());
                c0529a.mo3246x(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f3107j.get());
        synchronized (this.f3099b) {
            int size3 = this.f3099b.size();
            if (size3 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i3 = 0; i3 < size3; i3++) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i3);
                    printWriter.print(": ");
                    printWriter.println(this.f3099b.get(i3));
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f3113p);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f3114q);
        if (this.f3115r != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f3115r);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f3112o);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f3120w);
        printWriter.print(" mStopped=");
        printWriter.print(this.f3121x);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f3122y);
        if (this.f3119v) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f3119v);
        }
    }

    /* renamed from: M0 */
    public void mo3330M0(Fragment fragment) {
        if (m2962r0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean z = !fragment.isInBackStack();
        if (!fragment.mDetached || z) {
            this.f3101d.mo3464p(fragment);
            if (m2963s0(fragment)) {
                this.f3119v = true;
            }
            fragment.mRemoving = true;
            m2947Y0(fragment);
        }
    }

    /* renamed from: O */
    public void mo3331O(AbstractC0554h abstractC0554h, boolean z) {
        if (!z) {
            if (this.f3113p == null) {
                if (!this.f3122y) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            m2957l();
        }
        synchronized (this.f3099b) {
            if (this.f3113p == null) {
                if (!z) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
                return;
            }
            this.f3099b.add(abstractC0554h);
            mo3339U0();
        }
    }

    /* renamed from: O0 */
    public void mo3332O0(Fragment fragment) {
        if (mo3379v0()) {
            if (!m2962r0(2)) {
                return;
            }
            Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
        } else if (!this.f3097E.mo3410n(fragment) || !m2962r0(2)) {
        } else {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    /* renamed from: Q */
    public boolean mo3333Q(boolean z) {
        m2941P(z);
        boolean z2 = false;
        while (m2951b0(this.f3093A, this.f3094B)) {
            this.f3100c = true;
            try {
                m2940N0(this.f3093A, this.f3094B);
                m2958m();
                z2 = true;
            } catch (Throwable th) {
                m2958m();
                throw th;
            }
        }
        m2953c1();
        m2938L();
        this.f3101d.mo3450b();
        return z2;
    }

    /* renamed from: Q0 */
    public void mo3334Q0(Parcelable parcelable) {
        C0564o c0564o;
        if (parcelable == null) {
            return;
        }
        C0558l c0558l = (C0558l) parcelable;
        if (c0558l.f3139a == null) {
            return;
        }
        this.f3101d.mo3465q();
        Iterator<C0562n> it = c0558l.f3139a.iterator();
        while (it.hasNext()) {
            C0562n next = it.next();
            if (next != null) {
                Fragment mo3404h = this.f3097E.mo3404h(next.f3152b);
                if (mo3404h != null) {
                    if (m2962r0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + mo3404h);
                    }
                    c0564o = new C0564o(this.f3111n, mo3404h, next);
                } else {
                    c0564o = new C0564o(this.f3111n, this.f3113p.mo3292f().getClassLoader(), mo3356g0(), next);
                }
                Fragment mo3429i = c0564o.mo3429i();
                mo3429i.mFragmentManager = this;
                if (m2962r0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + mo3429i.mWho + "): " + mo3429i);
                }
                c0564o.mo3431k(this.f3113p.mo3292f().getClassLoader());
                this.f3101d.mo3462n(c0564o);
                c0564o.mo3437r(this.f3112o);
            }
        }
        for (Fragment fragment : this.f3097E.mo3407k()) {
            if (!this.f3101d.mo3451c(fragment.mWho)) {
                if (m2962r0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + c0558l.f3139a);
                }
                mo3314C0(fragment, 1);
                fragment.mRemoving = true;
                mo3314C0(fragment, -1);
            }
        }
        this.f3101d.mo3466r(c0558l.f3140b);
        if (c0558l.f3141c != null) {
            this.f3102e = new ArrayList<>(c0558l.f3141c.length);
            int i = 0;
            while (true) {
                C0530b[] c0530bArr = c0558l.f3141c;
                if (i >= c0530bArr.length) {
                    break;
                }
                C0529a mo3250l = c0530bArr[i].mo3250l(this);
                if (m2962r0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i + " (index " + mo3250l.f3047v + "): " + mo3250l);
                    PrintWriter printWriter = new PrintWriter(new C1057b("FragmentManager"));
                    mo3250l.mo3247y("  ", printWriter, false);
                    printWriter.close();
                }
                this.f3102e.add(mo3250l);
                i++;
            }
        } else {
            this.f3102e = null;
        }
        this.f3107j.set(c0558l.f3142d);
        String str = c0558l.f3143e;
        if (str == null) {
            return;
        }
        Fragment mo3341W = mo3341W(str);
        this.f3116s = mo3341W;
        m2934C(mo3341W);
    }

    /* renamed from: R */
    public void mo3335R(AbstractC0554h abstractC0554h, boolean z) {
        if (!z || (this.f3113p != null && !this.f3122y)) {
            m2941P(z);
            if (abstractC0554h.mo3232a(this.f3093A, this.f3094B)) {
                this.f3100c = true;
                try {
                    m2940N0(this.f3093A, this.f3094B);
                } finally {
                    m2958m();
                }
            }
            m2953c1();
            m2938L();
            this.f3101d.mo3450b();
        }
    }

    /* renamed from: S0 */
    public Parcelable mo3336S0() {
        int size;
        m2949a0();
        m2939N();
        mo3333Q(true);
        this.f3120w = true;
        ArrayList<C0562n> mo3467s = this.f3101d.mo3467s();
        C0530b[] c0530bArr = null;
        if (mo3467s.isEmpty()) {
            if (m2962r0(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        ArrayList<String> mo3468t = this.f3101d.mo3468t();
        ArrayList<C0529a> arrayList = this.f3102e;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            c0530bArr = new C0530b[size];
            for (int i = 0; i < size; i++) {
                c0530bArr[i] = new C0530b(this.f3102e.get(i));
                if (m2962r0(2)) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i + ": " + this.f3102e.get(i));
                }
            }
        }
        C0558l c0558l = new C0558l();
        c0558l.f3139a = mo3467s;
        c0558l.f3140b = mo3468t;
        c0558l.f3141c = c0530bArr;
        c0558l.f3142d = this.f3107j.get();
        Fragment fragment = this.f3116s;
        if (fragment != null) {
            c0558l.f3143e = fragment.mWho;
        }
        return c0558l;
    }

    /* renamed from: T0 */
    public Fragment.C0521g mo3337T0(Fragment fragment) {
        C0564o mo3460l = this.f3101d.mo3460l(fragment.mWho);
        if (mo3460l == null || !mo3460l.mo3429i().equals(fragment)) {
            m2952b1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        return mo3460l.mo3434o();
    }

    /* renamed from: U */
    public boolean mo3338U() {
        boolean mo3333Q = mo3333Q(true);
        m2949a0();
        return mo3333Q;
    }

    /* renamed from: U0 */
    void mo3339U0() {
        synchronized (this.f3099b) {
            ArrayList<C0556j> arrayList = this.f3096D;
            boolean z = false;
            boolean z2 = arrayList != null && !arrayList.isEmpty();
            if (this.f3099b.size() == 1) {
                z = true;
            }
            if (z2 || z) {
                this.f3113p.mo3293g().removeCallbacks(this.f3098F);
                this.f3113p.mo3293g().post(this.f3098F);
                m2953c1();
            }
        }
    }

    /* renamed from: V0 */
    public void mo3340V0(Fragment fragment, boolean z) {
        ViewGroup m2955f0 = m2955f0(fragment);
        if (m2955f0 == null || !(m2955f0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) m2955f0).setDrawDisappearingViewsLast(!z);
    }

    /* renamed from: W */
    public Fragment mo3341W(String str) {
        return this.f3101d.mo3454f(str);
    }

    /* renamed from: W0 */
    public void mo3342W0(Fragment fragment, AbstractC0605e.EnumC0607b enumC0607b) {
        if (fragment.equals(mo3341W(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = enumC0607b;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: X */
    public Fragment mo3343X(int i) {
        return this.f3101d.mo3455g(i);
    }

    /* renamed from: X0 */
    public void mo3344X0(Fragment fragment) {
        if (fragment == null || (fragment.equals(mo3341W(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.f3116s;
            this.f3116s = fragment;
            m2934C(fragment2);
            m2934C(this.f3116s);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: Y */
    public Fragment mo3345Y(String str) {
        return this.f3101d.mo3456h(str);
    }

    /* renamed from: Z */
    public Fragment mo3346Z(String str) {
        return this.f3101d.mo3457i(str);
    }

    /* renamed from: Z0 */
    public void mo3347Z0(Fragment fragment) {
        if (m2962r0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    /* renamed from: b */
    public void mo3348b(C0529a c0529a) {
        if (this.f3102e == null) {
            this.f3102e = new ArrayList<>();
        }
        this.f3102e.add(c0529a);
    }

    /* renamed from: c */
    void mo3349c(Fragment fragment, C1020a c1020a) {
        if (this.f3109l.get(fragment) == null) {
            this.f3109l.put(fragment, new HashSet<>());
        }
        this.f3109l.get(fragment).add(c1020a);
    }

    /* renamed from: c0 */
    public int mo3350c0() {
        ArrayList<C0529a> arrayList = this.f3102e;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* renamed from: d */
    public void mo3351d(Fragment fragment) {
        if (m2962r0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        mo3381w0(fragment);
        if (!fragment.mDetached) {
            this.f3101d.mo3449a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (!m2963s0(fragment)) {
                return;
            }
            this.f3119v = true;
        }
    }

    /* renamed from: e */
    public void mo3352e(Fragment fragment) {
        if (mo3379v0()) {
            if (!m2962r0(2)) {
                return;
            }
            Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
        } else if (!this.f3097E.mo3402f(fragment) || !m2962r0(2)) {
        } else {
            Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
        }
    }

    /* renamed from: e0 */
    public Fragment mo3353e0(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment mo3341W = mo3341W(string);
        if (mo3341W == null) {
            m2952b1(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return mo3341W;
    }

    /* renamed from: f */
    public int mo3354f() {
        return this.f3107j.getAndIncrement();
    }

    /* renamed from: g */
    public void mo3355g(AbstractC0542g<?> abstractC0542g, AbstractC0539d abstractC0539d, Fragment fragment) {
        if (this.f3113p == null) {
            this.f3113p = abstractC0542g;
            this.f3114q = abstractC0539d;
            this.f3115r = fragment;
            if (fragment != null) {
                m2953c1();
            }
            if (abstractC0542g instanceof AbstractC0037c) {
                AbstractC0037c abstractC0037c = (AbstractC0037c) abstractC0542g;
                OnBackPressedDispatcher mo132d = abstractC0037c.mo132d();
                this.f3105h = mo132d;
                AbstractC0610h abstractC0610h = abstractC0037c;
                if (fragment != null) {
                    abstractC0610h = fragment;
                }
                mo132d.mo142a(abstractC0610h, this.f3106i);
            }
            this.f3097E = fragment != null ? fragment.mFragmentManager.m2954d0(fragment) : abstractC0542g instanceof AbstractC0634v ? C0560m.m3055j(((AbstractC0634v) abstractC0542g).getViewModelStore()) : new C0560m(false);
            return;
        }
        throw new IllegalStateException("Already attached");
    }

    /* renamed from: g0 */
    public C0541f mo3356g0() {
        C0541f c0541f = this.f3117t;
        if (c0541f != null) {
            return c0541f;
        }
        Fragment fragment = this.f3115r;
        return fragment != null ? fragment.mFragmentManager.mo3356g0() : this.f3118u;
    }

    /* renamed from: h */
    public void mo3357h(Fragment fragment) {
        if (m2962r0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f3101d.mo3449a(fragment);
            if (m2962r0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (!m2963s0(fragment)) {
                return;
            }
            this.f3119v = true;
        }
    }

    /* renamed from: h0 */
    public List<Fragment> mo3358h0() {
        return this.f3101d.mo3461m();
    }

    /* renamed from: i */
    public AbstractC0568r mo3359i() {
        return new C0529a(this);
    }

    /* renamed from: i0 */
    public LayoutInflater.Factory2 mo3360i0() {
        return this.f3104g;
    }

    /* renamed from: j0 */
    public C0544i mo3361j0() {
        return this.f3111n;
    }

    /* renamed from: k */
    boolean mo3362k() {
        boolean z = false;
        for (Fragment fragment : this.f3101d.mo3459k()) {
            if (fragment != null) {
                z = m2963s0(fragment);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k0 */
    public Fragment mo3363k0() {
        return this.f3115r;
    }

    /* renamed from: l0 */
    public Fragment mo3364l0() {
        return this.f3116s;
    }

    /* renamed from: n */
    void mo3365n(C0529a c0529a, boolean z, boolean z2, boolean z3) {
        if (z) {
            c0529a.mo3223A(z3);
        } else {
            c0529a.mo3248z();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(c0529a);
        arrayList2.add(Boolean.valueOf(z));
        if (z2) {
            C0570s.m3139B(this, arrayList, arrayList2, 0, 1, true, this.f3110m);
        }
        if (z3) {
            mo3311A0(this.f3112o, true);
        }
        for (Fragment fragment : this.f3101d.mo3459k()) {
            if (fragment != null && fragment.mView != null && fragment.mIsNewlyAdded && c0529a.mo3226D(fragment.mContainerId)) {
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
    public C0633u mo3366n0(Fragment fragment) {
        return this.f3097E.mo3408l(fragment);
    }

    /* renamed from: o0 */
    void mo3367o0() {
        mo3333Q(true);
        if (this.f3106i.mo148c()) {
            mo3322G0();
        } else {
            this.f3105h.mo144c();
        }
    }

    /* renamed from: p0 */
    public void mo3368p0(Fragment fragment) {
        if (m2962r0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (!fragment.mHidden) {
            fragment.mHidden = true;
            fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
            m2947Y0(fragment);
        }
    }

    /* renamed from: q */
    public void mo3369q(Fragment fragment) {
        if (m2962r0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (!fragment.mDetached) {
            fragment.mDetached = true;
            if (!fragment.mAdded) {
                return;
            }
            if (m2962r0(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f3101d.mo3464p(fragment);
            if (m2963s0(fragment)) {
                this.f3119v = true;
            }
            m2947Y0(fragment);
        }
    }

    /* renamed from: q0 */
    public boolean mo3370q0() {
        return this.f3122y;
    }

    /* renamed from: r */
    public void mo3371r() {
        this.f3120w = false;
        this.f3121x = false;
        m2936J(2);
    }

    /* renamed from: s */
    public void mo3372s(Configuration configuration) {
        for (Fragment fragment : this.f3101d.mo3461m()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
            }
        }
    }

    /* renamed from: t */
    public boolean mo3373t(MenuItem menuItem) {
        if (this.f3112o < 1) {
            return false;
        }
        for (Fragment fragment : this.f3101d.mo3461m()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: t0 */
    public boolean mo3374t0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        AbstractC0546j abstractC0546j = fragment.mFragmentManager;
        return fragment.equals(abstractC0546j.mo3364l0()) && mo3374t0(abstractC0546j.f3115r);
    }

    public String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f3115r;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            obj = this.f3115r;
        } else {
            AbstractC0542g<?> abstractC0542g = this.f3113p;
            if (abstractC0542g == null) {
                sb.append("null");
                sb.append("}}");
                return sb.toString();
            }
            sb.append(abstractC0542g.getClass().getSimpleName());
            sb.append("{");
            obj = this.f3113p;
        }
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        sb.append("}");
        sb.append("}}");
        return sb.toString();
    }

    /* renamed from: u */
    public void mo3376u() {
        this.f3120w = false;
        this.f3121x = false;
        m2936J(1);
    }

    /* renamed from: u0 */
    public boolean mo3377u0(int i) {
        return this.f3112o >= i;
    }

    /* renamed from: v */
    public boolean mo3378v(Menu menu, MenuInflater menuInflater) {
        if (this.f3112o < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.f3101d.mo3461m()) {
            if (fragment != null && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.f3103f != null) {
            for (int i = 0; i < this.f3103f.size(); i++) {
                Fragment fragment2 = this.f3103f.get(i);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f3103f = arrayList;
        return z;
    }

    /* renamed from: v0 */
    public boolean mo3379v0() {
        return this.f3120w || this.f3121x;
    }

    /* renamed from: w */
    public void mo3380w() {
        this.f3122y = true;
        mo3333Q(true);
        m2939N();
        m2936J(-1);
        this.f3113p = null;
        this.f3114q = null;
        this.f3115r = null;
        if (this.f3105h != null) {
            this.f3106i.mo149d();
            this.f3105h = null;
        }
    }

    /* renamed from: w0 */
    public void mo3381w0(Fragment fragment) {
        if (this.f3101d.mo3451c(fragment.mWho)) {
            return;
        }
        C0564o c0564o = new C0564o(this.f3111n, fragment);
        c0564o.mo3431k(this.f3113p.mo3292f().getClassLoader());
        this.f3101d.mo3462n(c0564o);
        if (fragment.f28094xe2089496) {
            if (fragment.mRetainInstance) {
                mo3352e(fragment);
            } else {
                mo3332O0(fragment);
            }
            fragment.f28094xe2089496 = false;
        }
        c0564o.mo3437r(this.f3112o);
        if (!m2962r0(2)) {
            return;
        }
        Log.v("FragmentManager", "Added fragment to active set " + fragment);
    }

    /* renamed from: x */
    public void mo3382x() {
        m2936J(1);
    }

    /* renamed from: y */
    public void mo3383y() {
        for (Fragment fragment : this.f3101d.mo3461m()) {
            if (fragment != null) {
                fragment.performLowMemory();
            }
        }
    }

    /* renamed from: z */
    public void mo3384z(boolean z) {
        for (Fragment fragment : this.f3101d.mo3461m()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z);
            }
        }
    }

    /* renamed from: z0 */
    public void mo3385z0(Fragment fragment) {
        if (!this.f3101d.mo3451c(fragment.mWho)) {
            if (!m2962r0(3)) {
                return;
            }
            Log.d("FragmentManager", "Ignoring moving " + fragment + " to state " + this.f3112o + "since it is not added to " + this);
            return;
        }
        mo3313B0(fragment);
        if (fragment.mView != null) {
            Fragment mo3458j = this.f3101d.mo3458j(fragment);
            if (mo3458j != null) {
                View view = mo3458j.mView;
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
                C0532c.C0537d m2871b = C0532c.m2871b(this.f3113p.mo3292f(), this.f3114q, fragment, true);
                if (m2871b != null) {
                    Animation animation = m2871b.f3073a;
                    if (animation != null) {
                        fragment.mView.startAnimation(animation);
                    } else {
                        m2871b.f3074b.setTarget(fragment.mView);
                        m2871b.f3074b.start();
                    }
                }
            }
        }
        if (!fragment.mHiddenChanged) {
            return;
        }
        m2960o(fragment);
    }
}
