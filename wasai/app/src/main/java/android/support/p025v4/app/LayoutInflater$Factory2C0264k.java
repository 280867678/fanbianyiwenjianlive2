package android.support.p025v4.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.ViewModelStore;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.support.p025v4.app.Fragment;
import android.support.p025v4.app.FragmentManager;
import android.support.p025v4.p033f.ArraySet;
import android.support.p025v4.p033f.DebugUtils;
import android.support.p025v4.p033f.LogWriter;
import android.support.p025v4.view.ViewCompat;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.Transformation;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FragmentManager.java */
/* renamed from: android.support.v4.app.k */
/* loaded from: classes.dex */
public final class LayoutInflater$Factory2C0264k extends FragmentManager implements LayoutInflater.Factory2 {

    /* renamed from: F */
    static final Interpolator f1670F = new DecelerateInterpolator(2.5f);

    /* renamed from: G */
    static final Interpolator f1671G = new DecelerateInterpolator(1.5f);

    /* renamed from: H */
    static final Interpolator f1672H = new AccelerateInterpolator(2.5f);

    /* renamed from: I */
    static final Interpolator f1673I = new AccelerateInterpolator(1.5f);

    /* renamed from: a */
    static boolean f1674a = false;

    /* renamed from: q */
    static Field f1675q;

    /* renamed from: C */
    ArrayList<C0280j> f1678C;

    /* renamed from: D */
    FragmentManagerNonConfig f1679D;

    /* renamed from: b */
    ArrayList<AbstractC0278h> f1682b;

    /* renamed from: c */
    boolean f1683c;

    /* renamed from: f */
    SparseArray<Fragment> f1686f;

    /* renamed from: g */
    ArrayList<BackStackRecord> f1687g;

    /* renamed from: h */
    ArrayList<Fragment> f1688h;

    /* renamed from: i */
    ArrayList<BackStackRecord> f1689i;

    /* renamed from: j */
    ArrayList<Integer> f1690j;

    /* renamed from: k */
    ArrayList<FragmentManager.AbstractC0263b> f1691k;

    /* renamed from: m */
    FragmentHostCallback f1693m;

    /* renamed from: n */
    FragmentContainer f1694n;

    /* renamed from: o */
    Fragment f1695o;

    /* renamed from: p */
    Fragment f1696p;

    /* renamed from: r */
    boolean f1697r;

    /* renamed from: s */
    boolean f1698s;

    /* renamed from: t */
    boolean f1699t;

    /* renamed from: u */
    boolean f1700u;

    /* renamed from: v */
    String f1701v;

    /* renamed from: w */
    boolean f1702w;

    /* renamed from: x */
    ArrayList<BackStackRecord> f1703x;

    /* renamed from: y */
    ArrayList<Boolean> f1704y;

    /* renamed from: z */
    ArrayList<Fragment> f1705z;

    /* renamed from: d */
    int f1684d = 0;

    /* renamed from: e */
    final ArrayList<Fragment> f1685e = new ArrayList<>();

    /* renamed from: J */
    private final CopyOnWriteArrayList<C0276f> f1681J = new CopyOnWriteArrayList<>();

    /* renamed from: l */
    int f1692l = 0;

    /* renamed from: A */
    Bundle f1676A = null;

    /* renamed from: B */
    SparseArray<Parcelable> f1677B = null;

    /* renamed from: E */
    Runnable f1680E = new Runnable() { // from class: android.support.v4.app.k.1
        @Override // java.lang.Runnable
        public void run() {
            LayoutInflater$Factory2C0264k.this.m24649h();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FragmentManager.java */
    /* renamed from: android.support.v4.app.k$f */
    /* loaded from: classes.dex */
    public static final class C0276f {

        /* renamed from: a */
        final FragmentManager.AbstractC0262a f1730a;

        /* renamed from: b */
        final boolean f1731b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManager.java */
    /* renamed from: android.support.v4.app.k$g */
    /* loaded from: classes.dex */
    public static class C0277g {

        /* renamed from: a */
        public static final int[] f1732a = {16842755, 16842960, 16842961};
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManager.java */
    /* renamed from: android.support.v4.app.k$h */
    /* loaded from: classes.dex */
    public interface AbstractC0278h {
        /* renamed from: a */
        boolean mo24619a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2);
    }

    /* renamed from: b */
    public static int m24686b(int i, boolean z) {
        if (i == 4097) {
            return z ? 1 : 2;
        }
        if (i == 4099) {
            return z ? 5 : 6;
        }
        if (i != 8194) {
            return -1;
        }
        return z ? 3 : 4;
    }

    /* renamed from: d */
    public static int m24663d(int i) {
        if (i == 4097) {
            return 8194;
        }
        if (i != 4099) {
            return i != 8194 ? 0 : 4097;
        }
        return 4099;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: y */
    public LayoutInflater.Factory2 m24621y() {
        return this;
    }

    /* renamed from: a */
    static boolean m24706a(C0273c cVar) {
        if (cVar.f1722a instanceof AlphaAnimation) {
            return true;
        }
        if (!(cVar.f1722a instanceof AnimationSet)) {
            return m24724a(cVar.f1723b);
        }
        List<Animation> animations = ((AnimationSet) cVar.f1722a).getAnimations();
        for (int i = 0; i < animations.size(); i++) {
            if (animations.get(i) instanceof AlphaAnimation) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    static boolean m24724a(Animator animator) {
        if (animator == null) {
            return false;
        }
        if (animator instanceof ValueAnimator) {
            for (PropertyValuesHolder propertyValuesHolder : ((ValueAnimator) animator).getValues()) {
                if ("alpha".equals(propertyValuesHolder.getPropertyName())) {
                    return true;
                }
            }
        } else if (animator instanceof AnimatorSet) {
            ArrayList<Animator> childAnimations = ((AnimatorSet) animator).getChildAnimations();
            for (int i = 0; i < childAnimations.size(); i++) {
                if (m24724a(childAnimations.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    static boolean m24699a(View view, C0273c cVar) {
        return view != null && cVar != null && Build.VERSION.SDK_INT >= 19 && view.getLayerType() == 0 && ViewCompat.m23657q(view) && m24706a(cVar);
    }

    /* renamed from: a */
    private void m24697a(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new LogWriter("FragmentManager"));
        FragmentHostCallback iVar = this.f1693m;
        if (iVar != null) {
            try {
                iVar.mo24759a("  ", (FileDescriptor) null, printWriter, new String[0]);
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
            }
        } else {
            try {
                mo24694a("  ", (FileDescriptor) null, printWriter, new String[0]);
            } catch (Exception e2) {
                Log.e("FragmentManager", "Failed dumping state", e2);
            }
        }
        throw runtimeException;
    }

    @Override // android.support.p025v4.app.FragmentManager
    /* renamed from: a */
    public FragmentTransaction mo24729a() {
        return new BackStackRecord(this);
    }

    @Override // android.support.p025v4.app.FragmentManager
    /* renamed from: b */
    public boolean mo24688b() {
        boolean h = m24649h();
        m24732B();
        return h;
    }

    @Override // android.support.p025v4.app.FragmentManager
    /* renamed from: c */
    public boolean mo24671c() {
        m24620z();
        return m24695a((String) null, -1, 0);
    }

    @Override // android.support.p025v4.app.FragmentManager
    /* renamed from: a */
    public void mo24727a(int i, int i2) {
        if (i >= 0) {
            m24705a((AbstractC0278h) new C0279i(null, i, i2), false);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i);
    }

    /* renamed from: a */
    private boolean m24695a(String str, int i, int i2) {
        FragmentManager peekChildFragmentManager;
        m24649h();
        m24665c(true);
        Fragment fVar = this.f1696p;
        if (fVar != null && i < 0 && str == null && (peekChildFragmentManager = fVar.peekChildFragmentManager()) != null && peekChildFragmentManager.mo24671c()) {
            return true;
        }
        boolean a = m24690a(this.f1703x, this.f1704y, str, i, i2);
        if (a) {
            this.f1683c = true;
            try {
                m24674b(this.f1703x, this.f1704y);
            } finally {
                m24733A();
            }
        }
        m24646i();
        m24730D();
        return a;
    }

    @Override // android.support.p025v4.app.FragmentManager
    /* renamed from: a */
    public void mo24719a(Bundle bundle, String str, Fragment fVar) {
        if (fVar.mIndex < 0) {
            m24697a(new IllegalStateException("Fragment " + fVar + " is not currently in the FragmentManager"));
        }
        bundle.putInt(str, fVar.mIndex);
    }

    @Override // android.support.p025v4.app.FragmentManager
    /* renamed from: a */
    public Fragment mo24720a(Bundle bundle, String str) {
        int i = bundle.getInt(str, -1);
        if (i == -1) {
            return null;
        }
        Fragment fVar = this.f1686f.get(i);
        if (fVar == null) {
            m24697a(new IllegalStateException("Fragment no longer exists for key " + str + ": index " + i));
        }
        return fVar;
    }

    @Override // android.support.p025v4.app.FragmentManager
    /* renamed from: d */
    public List<Fragment> mo24664d() {
        List<Fragment> list;
        if (this.f1685e.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f1685e) {
            list = (List) this.f1685e.clone();
        }
        return list;
    }

    @Override // android.support.p025v4.app.FragmentManager
    /* renamed from: a */
    public Fragment.C0260d mo24715a(Fragment fVar) {
        Bundle o;
        if (fVar.mIndex < 0) {
            m24697a(new IllegalStateException("Fragment " + fVar + " is not currently in the FragmentManager"));
        }
        if (fVar.mState <= 0 || (o = m24633o(fVar)) == null) {
            return null;
        }
        return new Fragment.C0260d(o);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fVar = this.f1695o;
        if (fVar != null) {
            DebugUtils.m24311a(fVar, sb);
        } else {
            DebugUtils.m24311a(this.f1693m, sb);
        }
        sb.append("}}");
        return sb.toString();
    }

    @Override // android.support.p025v4.app.FragmentManager
    /* renamed from: a */
    public void mo24694a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        int size3;
        int size4;
        int size5;
        String str2 = str + "    ";
        SparseArray<Fragment> sparseArray = this.f1686f;
        if (sparseArray != null && (size5 = sparseArray.size()) > 0) {
            printWriter.print(str);
            printWriter.print("Active Fragments in ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(":");
            for (int i = 0; i < size5; i++) {
                Fragment valueAt = this.f1686f.valueAt(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(valueAt);
                if (valueAt != null) {
                    valueAt.dump(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }
        int size6 = this.f1685e.size();
        if (size6 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i2 = 0; i2 < size6; i2++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(this.f1685e.get(i2).toString());
            }
        }
        ArrayList<Fragment> arrayList = this.f1688h;
        if (arrayList != null && (size4 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i3 = 0; i3 < size4; i3++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(this.f1688h.get(i3).toString());
            }
        }
        ArrayList<BackStackRecord> arrayList2 = this.f1687g;
        if (arrayList2 != null && (size3 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i4 = 0; i4 < size3; i4++) {
                BackStackRecord cVar = this.f1687g.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(cVar.toString());
                cVar.m24816a(str2, fileDescriptor, printWriter, strArr);
            }
        }
        synchronized (this) {
            if (this.f1689i != null && (size2 = this.f1689i.size()) > 0) {
                printWriter.print(str);
                printWriter.println("Back Stack Indices:");
                for (int i5 = 0; i5 < size2; i5++) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i5);
                    printWriter.print(": ");
                    printWriter.println((BackStackRecord) this.f1689i.get(i5));
                }
            }
            if (this.f1690j != null && this.f1690j.size() > 0) {
                printWriter.print(str);
                printWriter.print("mAvailBackStackIndices: ");
                printWriter.println(Arrays.toString(this.f1690j.toArray()));
            }
        }
        ArrayList<AbstractC0278h> arrayList3 = this.f1682b;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Pending Actions:");
            for (int i6 = 0; i6 < size; i6++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println((AbstractC0278h) this.f1682b.get(i6));
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f1693m);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f1694n);
        if (this.f1695o != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f1695o);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f1692l);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f1698s);
        printWriter.print(" mStopped=");
        printWriter.print(this.f1699t);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f1700u);
        if (this.f1697r) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f1697r);
        }
        if (this.f1701v != null) {
            printWriter.print(str);
            printWriter.print("  mNoTransactionsBecause=");
            printWriter.println(this.f1701v);
        }
    }

    /* renamed from: a */
    static C0273c m24722a(Context context, float f, float f2, float f3, float f4) {
        AnimationSet animationSet = new AnimationSet(false);
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f, f2, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setInterpolator(f1670F);
        scaleAnimation.setDuration(220L);
        animationSet.addAnimation(scaleAnimation);
        AlphaAnimation alphaAnimation = new AlphaAnimation(f3, f4);
        alphaAnimation.setInterpolator(f1671G);
        alphaAnimation.setDuration(220L);
        animationSet.addAnimation(alphaAnimation);
        return new C0273c(animationSet);
    }

    /* renamed from: a */
    static C0273c m24723a(Context context, float f, float f2) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(f, f2);
        alphaAnimation.setInterpolator(f1671G);
        alphaAnimation.setDuration(220L);
        return new C0273c(alphaAnimation);
    }

    /* renamed from: a */
    C0273c m24713a(Fragment fVar, int i, boolean z, int i2) {
        int b;
        int nextAnim = fVar.getNextAnim();
        Animation onCreateAnimation = fVar.onCreateAnimation(i, z, nextAnim);
        if (onCreateAnimation != null) {
            return new C0273c(onCreateAnimation);
        }
        Animator onCreateAnimator = fVar.onCreateAnimator(i, z, nextAnim);
        if (onCreateAnimator != null) {
            return new C0273c(onCreateAnimator);
        }
        if (nextAnim != 0) {
            boolean equals = "anim".equals(this.f1693m.m24751i().getResources().getResourceTypeName(nextAnim));
            boolean z2 = false;
            if (equals) {
                try {
                    Animation loadAnimation = AnimationUtils.loadAnimation(this.f1693m.m24751i(), nextAnim);
                    if (loadAnimation != null) {
                        return new C0273c(loadAnimation);
                    }
                    z2 = true;
                } catch (Resources.NotFoundException e) {
                    throw e;
                } catch (RuntimeException unused) {
                }
            }
            if (!z2) {
                try {
                    Animator loadAnimator = AnimatorInflater.loadAnimator(this.f1693m.m24751i(), nextAnim);
                    if (loadAnimator != null) {
                        return new C0273c(loadAnimator);
                    }
                } catch (RuntimeException e2) {
                    if (!equals) {
                        Animation loadAnimation2 = AnimationUtils.loadAnimation(this.f1693m.m24751i(), nextAnim);
                        if (loadAnimation2 != null) {
                            return new C0273c(loadAnimation2);
                        }
                    } else {
                        throw e2;
                    }
                }
            }
        }
        if (i == 0 || (b = m24686b(i, z)) < 0) {
            return null;
        }
        switch (b) {
            case 1:
                return m24722a(this.f1693m.m24751i(), 1.125f, 1.0f, 0.0f, 1.0f);
            case 2:
                return m24722a(this.f1693m.m24751i(), 1.0f, 0.975f, 1.0f, 0.0f);
            case 3:
                return m24722a(this.f1693m.m24751i(), 0.975f, 1.0f, 0.0f, 1.0f);
            case 4:
                return m24722a(this.f1693m.m24751i(), 1.0f, 1.075f, 1.0f, 0.0f);
            case 5:
                return m24723a(this.f1693m.m24751i(), 0.0f, 1.0f);
            case 6:
                return m24723a(this.f1693m.m24751i(), 1.0f, 0.0f);
            default:
                if (i2 == 0 && this.f1693m.mo24755e()) {
                    i2 = this.f1693m.mo24754f();
                }
                return i2 == 0 ? null : null;
        }
    }

    /* renamed from: b */
    public void m24684b(Fragment fVar) {
        if (!fVar.mDeferStart) {
            return;
        }
        if (this.f1683c) {
            this.f1702w = true;
            return;
        }
        fVar.mDeferStart = false;
        m24714a(fVar, this.f1692l, 0, 0, false);
    }

    /* renamed from: b */
    private static void m24676b(View view, C0273c cVar) {
        if (view != null && cVar != null && m24699a(view, cVar)) {
            if (cVar.f1723b != null) {
                cVar.f1723b.addListener(new C0274d(view));
                return;
            }
            Animation.AnimationListener a = m24698a(cVar.f1722a);
            view.setLayerType(2, null);
            cVar.f1722a.setAnimationListener(new C0270a(view, a));
        }
    }

    /* renamed from: a */
    private static Animation.AnimationListener m24698a(Animation animation) {
        try {
            if (f1675q == null) {
                f1675q = Animation.class.getDeclaredField("mListener");
                f1675q.setAccessible(true);
            }
            return (Animation.AnimationListener) f1675q.get(animation);
        } catch (IllegalAccessException e) {
            Log.e("FragmentManager", "Cannot access Animation's mListener field", e);
            return null;
        } catch (NoSuchFieldException e2) {
            Log.e("FragmentManager", "No field with the name mListener is found in Animation class", e2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m24687b(int i) {
        return this.f1692l >= i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24714a(Fragment fVar, int i, int i2, int i3, boolean z) {
        int i4;
        ViewGroup viewGroup;
        String str;
        LayoutInflater$Factory2C0264k kVar;
        int i5 = 1;
        boolean z2 = true;
        if (!fVar.mAdded || fVar.mDetached) {
            i4 = i;
            if (i4 > 1) {
                i4 = 1;
            }
        } else {
            i4 = i;
        }
        if (fVar.mRemoving && i4 > fVar.mState) {
            i4 = (fVar.mState != 0 || !fVar.isInBackStack()) ? fVar.mState : 1;
        }
        int i6 = (!fVar.mDeferStart || fVar.mState >= 3 || i4 <= 2) ? i4 : 2;
        if (fVar.mState > i6) {
            if (fVar.mState > i6) {
                switch (fVar.mState) {
                    case 4:
                        if (i6 < 4) {
                            if (f1674a) {
                                Log.v("FragmentManager", "movefrom RESUMED: " + fVar);
                            }
                            fVar.performPause();
                            m24660d(fVar, false);
                        }
                    case 3:
                        if (i6 < 3) {
                            if (f1674a) {
                                Log.v("FragmentManager", "movefrom STARTED: " + fVar);
                            }
                            fVar.performStop();
                            m24656e(fVar, false);
                        }
                    case 2:
                        if (i6 < 2) {
                            if (f1674a) {
                                Log.v("FragmentManager", "movefrom ACTIVITY_CREATED: " + fVar);
                            }
                            if (fVar.mView != null && this.f1693m.mo24764a(fVar) && fVar.mSavedViewState == null) {
                                m24635n(fVar);
                            }
                            fVar.performDestroyView();
                            m24653f(fVar, false);
                            if (!(fVar.mView == null || fVar.mContainer == null)) {
                                fVar.mContainer.endViewTransition(fVar.mView);
                                fVar.mView.clearAnimation();
                                C0273c a = (this.f1692l <= 0 || this.f1700u || fVar.mView.getVisibility() != 0 || fVar.mPostponedAlpha < 0.0f) ? null : m24713a(fVar, i2, false, i3);
                                fVar.mPostponedAlpha = 0.0f;
                                if (a != null) {
                                    m24710a(fVar, a, i6);
                                }
                                fVar.mContainer.removeView(fVar.mView);
                            }
                            fVar.mContainer = null;
                            fVar.mView = null;
                            fVar.mViewLifecycleOwner = null;
                            fVar.mViewLifecycleOwnerLiveData.mo24871b((MutableLiveData<LifecycleOwner>) null);
                            fVar.mInnerView = null;
                            fVar.mInLayout = false;
                        }
                        break;
                    case 1:
                        if (i6 < 1) {
                            if (this.f1700u) {
                                if (fVar.getAnimatingAway() != null) {
                                    View animatingAway = fVar.getAnimatingAway();
                                    fVar.setAnimatingAway(null);
                                    animatingAway.clearAnimation();
                                } else if (fVar.getAnimator() != null) {
                                    Animator animator = fVar.getAnimator();
                                    fVar.setAnimator(null);
                                    animator.cancel();
                                }
                            }
                            if (fVar.getAnimatingAway() != null || fVar.getAnimator() != null) {
                                fVar.setStateAfterAnimating(i6);
                                break;
                            } else {
                                if (f1674a) {
                                    Log.v("FragmentManager", "movefrom CREATED: " + fVar);
                                }
                                if (!fVar.mRetaining) {
                                    fVar.performDestroy();
                                    m24650g(fVar, false);
                                } else {
                                    fVar.mState = 0;
                                }
                                fVar.performDetach();
                                m24647h(fVar, false);
                                if (!z) {
                                    if (!fVar.mRetaining) {
                                        m24648h(fVar);
                                    } else {
                                        fVar.mHost = null;
                                        fVar.mParentFragment = null;
                                        fVar.mFragmentManager = null;
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        i5 = i6;
                        break;
                }
            }
            i5 = i6;
        } else if (!fVar.mFromLayout || fVar.mInLayout) {
            if (!(fVar.getAnimatingAway() == null && fVar.getAnimator() == null)) {
                fVar.setAnimatingAway(null);
                fVar.setAnimator(null);
                m24714a(fVar, fVar.getStateAfterAnimating(), 0, 0, true);
            }
            switch (fVar.mState) {
                case 0:
                    if (i6 > 0) {
                        if (f1674a) {
                            Log.v("FragmentManager", "moveto CREATED: " + fVar);
                        }
                        if (fVar.mSavedFragmentState != null) {
                            fVar.mSavedFragmentState.setClassLoader(this.f1693m.m24751i().getClassLoader());
                            fVar.mSavedViewState = fVar.mSavedFragmentState.getSparseParcelableArray("android:view_state");
                            fVar.mTarget = mo24720a(fVar.mSavedFragmentState, "android:target_state");
                            if (fVar.mTarget != null) {
                                fVar.mTargetRequestCode = fVar.mSavedFragmentState.getInt("android:target_req_state", 0);
                            }
                            if (fVar.mSavedUserVisibleHint != null) {
                                fVar.mUserVisibleHint = fVar.mSavedUserVisibleHint.booleanValue();
                                fVar.mSavedUserVisibleHint = null;
                            } else {
                                fVar.mUserVisibleHint = fVar.mSavedFragmentState.getBoolean("android:user_visible_hint", true);
                            }
                            if (!fVar.mUserVisibleHint) {
                                fVar.mDeferStart = true;
                                if (i6 > 2) {
                                    i6 = 2;
                                }
                            }
                        }
                        FragmentHostCallback iVar = this.f1693m;
                        fVar.mHost = iVar;
                        Fragment fVar2 = this.f1695o;
                        fVar.mParentFragment = fVar2;
                        if (fVar2 != null) {
                            kVar = fVar2.mChildFragmentManager;
                        } else {
                            kVar = iVar.m24749k();
                        }
                        fVar.mFragmentManager = kVar;
                        if (fVar.mTarget != null) {
                            if (this.f1686f.get(fVar.mTarget.mIndex) != fVar.mTarget) {
                                throw new IllegalStateException("Fragment " + fVar + " declared target fragment " + fVar.mTarget + " that does not belong to this FragmentManager!");
                            } else if (fVar.mTarget.mState < 1) {
                                m24714a(fVar.mTarget, 1, 0, 0, true);
                            }
                        }
                        m24712a(fVar, this.f1693m.m24751i(), false);
                        fVar.mCalled = false;
                        fVar.onAttach(this.f1693m.m24751i());
                        if (fVar.mCalled) {
                            if (fVar.mParentFragment == null) {
                                this.f1693m.mo24757b(fVar);
                            } else {
                                fVar.mParentFragment.onAttachFragment(fVar);
                            }
                            m24683b(fVar, this.f1693m.m24751i(), false);
                            if (!fVar.mIsCreated) {
                                m24711a(fVar, fVar.mSavedFragmentState, false);
                                fVar.performCreate(fVar.mSavedFragmentState);
                                m24682b(fVar, fVar.mSavedFragmentState, false);
                            } else {
                                fVar.restoreChildFragmentState(fVar.mSavedFragmentState);
                                fVar.mState = 1;
                            }
                            fVar.mRetaining = false;
                        } else {
                            throw new SuperNotCalledException("Fragment " + fVar + " did not call through to super.onAttach()");
                        }
                    }
                case 1:
                    m24662d(fVar);
                    if (i6 > 1) {
                        if (f1674a) {
                            Log.v("FragmentManager", "moveto ACTIVITY_CREATED: " + fVar);
                        }
                        if (!fVar.mFromLayout) {
                            if (fVar.mContainerId != 0) {
                                if (fVar.mContainerId == -1) {
                                    m24697a(new IllegalArgumentException("Cannot create fragment " + fVar + " for a container view with no id"));
                                }
                                viewGroup = (ViewGroup) this.f1694n.mo24765a(fVar.mContainerId);
                                if (viewGroup == null && !fVar.mRestored) {
                                    try {
                                        str = fVar.getResources().getResourceName(fVar.mContainerId);
                                    } catch (Resources.NotFoundException unused) {
                                        str = "unknown";
                                    }
                                    m24697a(new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fVar.mContainerId) + " (" + str + ") for fragment " + fVar));
                                }
                            } else {
                                viewGroup = null;
                            }
                            fVar.mContainer = viewGroup;
                            fVar.performCreateView(fVar.performGetLayoutInflater(fVar.mSavedFragmentState), viewGroup, fVar.mSavedFragmentState);
                            if (fVar.mView != null) {
                                fVar.mInnerView = fVar.mView;
                                fVar.mView.setSaveFromParentEnabled(false);
                                if (viewGroup != null) {
                                    viewGroup.addView(fVar.mView);
                                }
                                if (fVar.mHidden) {
                                    fVar.mView.setVisibility(8);
                                }
                                fVar.onViewCreated(fVar.mView, fVar.mSavedFragmentState);
                                m24709a(fVar, fVar.mView, fVar.mSavedFragmentState, false);
                                if (fVar.mView.getVisibility() != 0 || fVar.mContainer == null) {
                                    z2 = false;
                                }
                                fVar.mIsNewlyAdded = z2;
                            } else {
                                fVar.mInnerView = null;
                            }
                        }
                        fVar.performActivityCreated(fVar.mSavedFragmentState);
                        m24668c(fVar, fVar.mSavedFragmentState, false);
                        if (fVar.mView != null) {
                            fVar.restoreViewState(fVar.mSavedFragmentState);
                        }
                        fVar.mSavedFragmentState = null;
                    }
                    break;
                case 2:
                    if (i6 > 2) {
                        if (f1674a) {
                            Log.v("FragmentManager", "moveto STARTED: " + fVar);
                        }
                        fVar.performStart();
                        m24681b(fVar, false);
                    }
                case 3:
                    if (i6 > 3) {
                        if (f1674a) {
                            Log.v("FragmentManager", "moveto RESUMED: " + fVar);
                        }
                        fVar.performResume();
                        m24667c(fVar, false);
                        fVar.mSavedFragmentState = null;
                        fVar.mSavedViewState = null;
                    }
                    i5 = i6;
                    break;
                default:
                    i5 = i6;
                    break;
            }
        } else {
            return;
        }
        if (fVar.mState != i5) {
            Log.w("FragmentManager", "moveToState: Fragment state for " + fVar + " not updated inline; expected state " + i5 + " found " + fVar.mState);
            fVar.mState = i5;
        }
    }

    /* renamed from: a */
    private void m24710a(final Fragment fVar, C0273c cVar, int i) {
        final View view = fVar.mView;
        final ViewGroup viewGroup = fVar.mContainer;
        viewGroup.startViewTransition(view);
        fVar.setStateAfterAnimating(i);
        if (cVar.f1722a != null) {
            RunnableC0275e eVar = new RunnableC0275e(cVar.f1722a, viewGroup, view);
            fVar.setAnimatingAway(fVar.mView);
            eVar.setAnimationListener(new animationAnimation$AnimationListenerC0272b(m24698a(eVar)) { // from class: android.support.v4.app.k.2
                @Override // android.support.p025v4.app.LayoutInflater$Factory2C0264k.animationAnimation$AnimationListenerC0272b, android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    super.onAnimationEnd(animation);
                    viewGroup.post(new Runnable() { // from class: android.support.v4.app.k.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (fVar.getAnimatingAway() != null) {
                                fVar.setAnimatingAway(null);
                                LayoutInflater$Factory2C0264k.this.m24714a(fVar, fVar.getStateAfterAnimating(), 0, 0, false);
                            }
                        }
                    });
                }
            });
            m24676b(view, cVar);
            fVar.mView.startAnimation(eVar);
            return;
        }
        Animator animator = cVar.f1723b;
        fVar.setAnimator(cVar.f1723b);
        animator.addListener(new AnimatorListenerAdapter() { // from class: android.support.v4.app.k.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                viewGroup.endViewTransition(view);
                Animator animator3 = fVar.getAnimator();
                fVar.setAnimator(null);
                if (animator3 != null && viewGroup.indexOfChild(view) < 0) {
                    LayoutInflater$Factory2C0264k kVar = LayoutInflater$Factory2C0264k.this;
                    Fragment fVar2 = fVar;
                    kVar.m24714a(fVar2, fVar2.getStateAfterAnimating(), 0, 0, false);
                }
            }
        });
        animator.setTarget(fVar.mView);
        m24676b(fVar.mView, cVar);
        animator.start();
    }

    /* renamed from: c */
    void m24669c(Fragment fVar) {
        m24714a(fVar, this.f1692l, 0, 0, false);
    }

    /* renamed from: d */
    void m24662d(Fragment fVar) {
        if (fVar.mFromLayout && !fVar.mPerformedCreateView) {
            fVar.performCreateView(fVar.performGetLayoutInflater(fVar.mSavedFragmentState), null, fVar.mSavedFragmentState);
            if (fVar.mView != null) {
                fVar.mInnerView = fVar.mView;
                fVar.mView.setSaveFromParentEnabled(false);
                if (fVar.mHidden) {
                    fVar.mView.setVisibility(8);
                }
                fVar.onViewCreated(fVar.mView, fVar.mSavedFragmentState);
                m24709a(fVar, fVar.mView, fVar.mSavedFragmentState, false);
                return;
            }
            fVar.mInnerView = null;
        }
    }

    /* renamed from: e */
    void m24657e(final Fragment fVar) {
        if (fVar.mView != null) {
            C0273c a = m24713a(fVar, fVar.getNextTransition(), !fVar.mHidden, fVar.getNextTransitionStyle());
            if (a == null || a.f1723b == null) {
                if (a != null) {
                    m24676b(fVar.mView, a);
                    fVar.mView.startAnimation(a.f1722a);
                    a.f1722a.start();
                }
                fVar.mView.setVisibility((!fVar.mHidden || fVar.isHideReplaced()) ? 0 : 8);
                if (fVar.isHideReplaced()) {
                    fVar.setHideReplaced(false);
                }
            } else {
                a.f1723b.setTarget(fVar.mView);
                if (!fVar.mHidden) {
                    fVar.mView.setVisibility(0);
                } else if (fVar.isHideReplaced()) {
                    fVar.setHideReplaced(false);
                } else {
                    final ViewGroup viewGroup = fVar.mContainer;
                    final View view = fVar.mView;
                    viewGroup.startViewTransition(view);
                    a.f1723b.addListener(new AnimatorListenerAdapter() { // from class: android.support.v4.app.k.4
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            viewGroup.endViewTransition(view);
                            animator.removeListener(this);
                            if (fVar.mView != null) {
                                fVar.mView.setVisibility(8);
                            }
                        }
                    });
                }
                m24676b(fVar.mView, a);
                a.f1723b.start();
            }
        }
        if (fVar.mAdded && fVar.mHasMenu && fVar.mMenuVisible) {
            this.f1697r = true;
        }
        fVar.mHiddenChanged = false;
        fVar.onHiddenChanged(fVar.mHidden);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m24654f(Fragment fVar) {
        int i;
        if (fVar != null) {
            int i2 = this.f1692l;
            if (!fVar.mRemoving) {
                i = i2;
            } else if (fVar.isInBackStack()) {
                i = Math.min(i2, 1);
            } else {
                i = Math.min(i2, 0);
            }
            m24714a(fVar, i, fVar.getNextTransition(), fVar.getNextTransitionStyle(), false);
            if (fVar.mView != null) {
                Fragment q = m24629q(fVar);
                if (q != null) {
                    View view = q.mView;
                    ViewGroup viewGroup = fVar.mContainer;
                    int indexOfChild = viewGroup.indexOfChild(view);
                    int indexOfChild2 = viewGroup.indexOfChild(fVar.mView);
                    if (indexOfChild2 < indexOfChild) {
                        viewGroup.removeViewAt(indexOfChild2);
                        viewGroup.addView(fVar.mView, indexOfChild);
                    }
                }
                if (fVar.mIsNewlyAdded && fVar.mContainer != null) {
                    if (fVar.mPostponedAlpha > 0.0f) {
                        fVar.mView.setAlpha(fVar.mPostponedAlpha);
                    }
                    fVar.mPostponedAlpha = 0.0f;
                    fVar.mIsNewlyAdded = false;
                    C0273c a = m24713a(fVar, fVar.getNextTransition(), true, fVar.getNextTransitionStyle());
                    if (a != null) {
                        m24676b(fVar.mView, a);
                        if (a.f1722a != null) {
                            fVar.mView.startAnimation(a.f1722a);
                        } else {
                            a.f1723b.setTarget(fVar.mView);
                            a.f1723b.start();
                        }
                    }
                }
            }
            if (fVar.mHiddenChanged) {
                m24657e(fVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24725a(int i, boolean z) {
        FragmentHostCallback iVar;
        if (this.f1693m == null && i != 0) {
            throw new IllegalStateException("No activity");
        } else if (z || i != this.f1692l) {
            this.f1692l = i;
            if (this.f1686f != null) {
                int size = this.f1685e.size();
                for (int i2 = 0; i2 < size; i2++) {
                    m24654f(this.f1685e.get(i2));
                }
                int size2 = this.f1686f.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    Fragment valueAt = this.f1686f.valueAt(i3);
                    if (valueAt != null && ((valueAt.mRemoving || valueAt.mDetached) && !valueAt.mIsNewlyAdded)) {
                        m24654f(valueAt);
                    }
                }
                m24655f();
                if (this.f1697r && (iVar = this.f1693m) != null && this.f1692l == 4) {
                    iVar.mo24756d();
                    this.f1697r = false;
                }
            }
        }
    }

    /* renamed from: f */
    void m24655f() {
        if (this.f1686f != null) {
            for (int i = 0; i < this.f1686f.size(); i++) {
                Fragment valueAt = this.f1686f.valueAt(i);
                if (valueAt != null) {
                    m24684b(valueAt);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m24651g(Fragment fVar) {
        if (fVar.mIndex < 0) {
            int i = this.f1684d;
            this.f1684d = i + 1;
            fVar.setIndex(i, this.f1695o);
            if (this.f1686f == null) {
                this.f1686f = new SparseArray<>();
            }
            this.f1686f.put(fVar.mIndex, fVar);
            if (f1674a) {
                Log.v("FragmentManager", "Allocated fragment index " + fVar);
            }
        }
    }

    /* renamed from: h */
    void m24648h(Fragment fVar) {
        if (fVar.mIndex >= 0) {
            if (f1674a) {
                Log.v("FragmentManager", "Freeing fragment index " + fVar);
            }
            this.f1686f.put(fVar.mIndex, null);
            fVar.initState();
        }
    }

    /* renamed from: a */
    public void m24708a(Fragment fVar, boolean z) {
        if (f1674a) {
            Log.v("FragmentManager", "add: " + fVar);
        }
        m24651g(fVar);
        if (fVar.mDetached) {
            return;
        }
        if (!this.f1685e.contains(fVar)) {
            synchronized (this.f1685e) {
                this.f1685e.add(fVar);
            }
            fVar.mAdded = true;
            fVar.mRemoving = false;
            if (fVar.mView == null) {
                fVar.mHiddenChanged = false;
            }
            if (fVar.mHasMenu && fVar.mMenuVisible) {
                this.f1697r = true;
            }
            if (z) {
                m24669c(fVar);
                return;
            }
            return;
        }
        throw new IllegalStateException("Fragment already added: " + fVar);
    }

    /* renamed from: i */
    public void m24645i(Fragment fVar) {
        if (f1674a) {
            Log.v("FragmentManager", "remove: " + fVar + " nesting=" + fVar.mBackStackNesting);
        }
        boolean z = !fVar.isInBackStack();
        if (!fVar.mDetached || z) {
            synchronized (this.f1685e) {
                this.f1685e.remove(fVar);
            }
            if (fVar.mHasMenu && fVar.mMenuVisible) {
                this.f1697r = true;
            }
            fVar.mAdded = false;
            fVar.mRemoving = true;
        }
    }

    /* renamed from: j */
    public void m24643j(Fragment fVar) {
        if (f1674a) {
            Log.v("FragmentManager", "hide: " + fVar);
        }
        if (!fVar.mHidden) {
            fVar.mHidden = true;
            fVar.mHiddenChanged = true ^ fVar.mHiddenChanged;
        }
    }

    /* renamed from: k */
    public void m24641k(Fragment fVar) {
        if (f1674a) {
            Log.v("FragmentManager", "show: " + fVar);
        }
        if (fVar.mHidden) {
            fVar.mHidden = false;
            fVar.mHiddenChanged = !fVar.mHiddenChanged;
        }
    }

    /* renamed from: l */
    public void m24639l(Fragment fVar) {
        if (f1674a) {
            Log.v("FragmentManager", "detach: " + fVar);
        }
        if (!fVar.mDetached) {
            fVar.mDetached = true;
            if (fVar.mAdded) {
                if (f1674a) {
                    Log.v("FragmentManager", "remove from detach: " + fVar);
                }
                synchronized (this.f1685e) {
                    this.f1685e.remove(fVar);
                }
                if (fVar.mHasMenu && fVar.mMenuVisible) {
                    this.f1697r = true;
                }
                fVar.mAdded = false;
            }
        }
    }

    /* renamed from: m */
    public void m24637m(Fragment fVar) {
        if (f1674a) {
            Log.v("FragmentManager", "attach: " + fVar);
        }
        if (fVar.mDetached) {
            fVar.mDetached = false;
            if (fVar.mAdded) {
                return;
            }
            if (!this.f1685e.contains(fVar)) {
                if (f1674a) {
                    Log.v("FragmentManager", "add from attach: " + fVar);
                }
                synchronized (this.f1685e) {
                    this.f1685e.add(fVar);
                }
                fVar.mAdded = true;
                if (fVar.mHasMenu && fVar.mMenuVisible) {
                    this.f1697r = true;
                    return;
                }
                return;
            }
            throw new IllegalStateException("Fragment already added: " + fVar);
        }
    }

    @Override // android.support.p025v4.app.FragmentManager
    /* renamed from: a */
    public Fragment mo24728a(int i) {
        for (int size = this.f1685e.size() - 1; size >= 0; size--) {
            Fragment fVar = this.f1685e.get(size);
            if (fVar != null && fVar.mFragmentId == i) {
                return fVar;
            }
        }
        SparseArray<Fragment> sparseArray = this.f1686f;
        if (sparseArray == null) {
            return null;
        }
        for (int size2 = sparseArray.size() - 1; size2 >= 0; size2--) {
            Fragment valueAt = this.f1686f.valueAt(size2);
            if (valueAt != null && valueAt.mFragmentId == i) {
                return valueAt;
            }
        }
        return null;
    }

    @Override // android.support.p025v4.app.FragmentManager
    /* renamed from: a */
    public Fragment mo24696a(String str) {
        if (str != null) {
            for (int size = this.f1685e.size() - 1; size >= 0; size--) {
                Fragment fVar = this.f1685e.get(size);
                if (fVar != null && str.equals(fVar.mTag)) {
                    return fVar;
                }
            }
        }
        SparseArray<Fragment> sparseArray = this.f1686f;
        if (sparseArray == null || str == null) {
            return null;
        }
        for (int size2 = sparseArray.size() - 1; size2 >= 0; size2--) {
            Fragment valueAt = this.f1686f.valueAt(size2);
            if (valueAt != null && str.equals(valueAt.mTag)) {
                return valueAt;
            }
        }
        return null;
    }

    /* renamed from: b */
    public Fragment m24675b(String str) {
        Fragment findFragmentByWho;
        SparseArray<Fragment> sparseArray = this.f1686f;
        if (sparseArray == null || str == null) {
            return null;
        }
        for (int size = sparseArray.size() - 1; size >= 0; size--) {
            Fragment valueAt = this.f1686f.valueAt(size);
            if (!(valueAt == null || (findFragmentByWho = valueAt.findFragmentByWho(str)) == null)) {
                return findFragmentByWho;
            }
        }
        return null;
    }

    /* renamed from: z */
    private void m24620z() {
        if (mo24659e()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        } else if (this.f1701v != null) {
            throw new IllegalStateException("Can not perform this action inside of " + this.f1701v);
        }
    }

    @Override // android.support.p025v4.app.FragmentManager
    /* renamed from: e */
    public boolean mo24659e() {
        return this.f1698s || this.f1699t;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0027, code lost:
        return;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m24705a(android.support.p025v4.app.LayoutInflater$Factory2C0264k.AbstractC0278h r2, boolean r3) {
        /*
            r1 = this;
            if (r3 != 0) goto L_0x0005
            r1.m24620z()
        L_0x0005:
            monitor-enter(r1)
            boolean r0 = r1.f1700u     // Catch: all -> 0x0030
            if (r0 != 0) goto L_0x0024
            android.support.v4.app.i r0 = r1.f1693m     // Catch: all -> 0x0030
            if (r0 != 0) goto L_0x000f
            goto L_0x0024
        L_0x000f:
            java.util.ArrayList<android.support.v4.app.k$h> r3 = r1.f1682b     // Catch: all -> 0x0030
            if (r3 != 0) goto L_0x001a
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: all -> 0x0030
            r3.<init>()     // Catch: all -> 0x0030
            r1.f1682b = r3     // Catch: all -> 0x0030
        L_0x001a:
            java.util.ArrayList<android.support.v4.app.k$h> r3 = r1.f1682b     // Catch: all -> 0x0030
            r3.add(r2)     // Catch: all -> 0x0030
            r1.m24652g()     // Catch: all -> 0x0030
            monitor-exit(r1)     // Catch: all -> 0x0030
            return
        L_0x0024:
            if (r3 == 0) goto L_0x0028
            monitor-exit(r1)     // Catch: all -> 0x0030
            return
        L_0x0028:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: all -> 0x0030
            java.lang.String r3 = "Activity has been destroyed"
            r2.<init>(r3)     // Catch: all -> 0x0030
            throw r2     // Catch: all -> 0x0030
        L_0x0030:
            r2 = move-exception
            monitor-exit(r1)     // Catch: all -> 0x0030
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p025v4.app.LayoutInflater$Factory2C0264k.m24705a(android.support.v4.app.k$h, boolean):void");
    }

    /* renamed from: g */
    void m24652g() {
        synchronized (this) {
            boolean z = false;
            boolean z2 = this.f1678C != null && !this.f1678C.isEmpty();
            if (this.f1682b != null && this.f1682b.size() == 1) {
                z = true;
            }
            if (z2 || z) {
                this.f1693m.m24750j().removeCallbacks(this.f1680E);
                this.f1693m.m24750j().post(this.f1680E);
            }
        }
    }

    /* renamed from: a */
    public int m24717a(BackStackRecord cVar) {
        synchronized (this) {
            if (this.f1690j != null && this.f1690j.size() > 0) {
                int intValue = this.f1690j.remove(this.f1690j.size() - 1).intValue();
                if (f1674a) {
                    Log.v("FragmentManager", "Adding back stack index " + intValue + " with " + cVar);
                }
                this.f1689i.set(intValue, cVar);
                return intValue;
            }
            if (this.f1689i == null) {
                this.f1689i = new ArrayList<>();
            }
            int size = this.f1689i.size();
            if (f1674a) {
                Log.v("FragmentManager", "Setting back stack index " + size + " to " + cVar);
            }
            this.f1689i.add(cVar);
            return size;
        }
    }

    /* renamed from: a */
    public void m24726a(int i, BackStackRecord cVar) {
        synchronized (this) {
            if (this.f1689i == null) {
                this.f1689i = new ArrayList<>();
            }
            int size = this.f1689i.size();
            if (i < size) {
                if (f1674a) {
                    Log.v("FragmentManager", "Setting back stack index " + i + " to " + cVar);
                }
                this.f1689i.set(i, cVar);
            } else {
                while (size < i) {
                    this.f1689i.add(null);
                    if (this.f1690j == null) {
                        this.f1690j = new ArrayList<>();
                    }
                    if (f1674a) {
                        Log.v("FragmentManager", "Adding available back stack index " + size);
                    }
                    this.f1690j.add(Integer.valueOf(size));
                    size++;
                }
                if (f1674a) {
                    Log.v("FragmentManager", "Adding back stack index " + i + " with " + cVar);
                }
                this.f1689i.add(cVar);
            }
        }
    }

    /* renamed from: c */
    public void m24670c(int i) {
        synchronized (this) {
            this.f1689i.set(i, null);
            if (this.f1690j == null) {
                this.f1690j = new ArrayList<>();
            }
            if (f1674a) {
                Log.v("FragmentManager", "Freeing back stack index " + i);
            }
            this.f1690j.add(Integer.valueOf(i));
        }
    }

    /* renamed from: c */
    private void m24665c(boolean z) {
        if (this.f1683c) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        } else if (this.f1693m == null) {
            throw new IllegalStateException("Fragment host has been destroyed");
        } else if (Looper.myLooper() == this.f1693m.m24750j().getLooper()) {
            if (!z) {
                m24620z();
            }
            if (this.f1703x == null) {
                this.f1703x = new ArrayList<>();
                this.f1704y = new ArrayList<>();
            }
            this.f1683c = true;
            try {
                m24693a((ArrayList<BackStackRecord>) null, (ArrayList<Boolean>) null);
            } finally {
                this.f1683c = false;
            }
        } else {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
    }

    /* renamed from: b */
    public void m24680b(AbstractC0278h hVar, boolean z) {
        if (!z || (this.f1693m != null && !this.f1700u)) {
            m24665c(z);
            if (hVar.mo24619a(this.f1703x, this.f1704y)) {
                this.f1683c = true;
                try {
                    m24674b(this.f1703x, this.f1704y);
                } finally {
                    m24733A();
                }
            }
            m24646i();
            m24730D();
        }
    }

    /* renamed from: A */
    private void m24733A() {
        this.f1683c = false;
        this.f1704y.clear();
        this.f1703x.clear();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: h */
    public boolean m24649h() {
        m24665c(true);
        boolean z = false;
        while (m24666c(this.f1703x, this.f1704y)) {
            this.f1683c = true;
            try {
                m24674b(this.f1703x, this.f1704y);
                m24733A();
                z = true;
            } catch (Throwable th) {
                m24733A();
                throw th;
            }
        }
        m24646i();
        m24730D();
        return z;
    }

    /* renamed from: a */
    private void m24693a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
        int indexOf;
        int indexOf2;
        ArrayList<C0280j> arrayList3 = this.f1678C;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i = 0;
        while (i < size) {
            C0280j jVar = this.f1678C.get(i);
            if (arrayList != null && !jVar.f1737a && (indexOf2 = arrayList.indexOf(jVar.f1738b)) != -1 && arrayList2.get(indexOf2).booleanValue()) {
                jVar.m24614e();
            } else if (jVar.m24616c() || (arrayList != null && jVar.f1738b.m24814a(arrayList, 0, arrayList.size()))) {
                this.f1678C.remove(i);
                i--;
                size--;
                if (arrayList == null || jVar.f1737a || (indexOf = arrayList.indexOf(jVar.f1738b)) == -1 || !arrayList2.get(indexOf).booleanValue()) {
                    jVar.m24615d();
                } else {
                    jVar.m24614e();
                }
            }
            i++;
        }
    }

    /* renamed from: b */
    private void m24674b(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList != null && !arrayList.isEmpty()) {
            if (arrayList2 == null || arrayList.size() != arrayList2.size()) {
                throw new IllegalStateException("Internal error with the back stack records");
            }
            m24693a(arrayList, arrayList2);
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i < size) {
                if (!arrayList.get(i).f1617t) {
                    if (i2 != i) {
                        m24692a(arrayList, arrayList2, i2, i);
                    }
                    i2 = i + 1;
                    if (arrayList2.get(i).booleanValue()) {
                        while (i2 < size && arrayList2.get(i2).booleanValue() && !arrayList.get(i2).f1617t) {
                            i2++;
                        }
                    }
                    m24692a(arrayList, arrayList2, i, i2);
                    i = i2 - 1;
                }
                i++;
            }
            if (i2 != size) {
                m24692a(arrayList, arrayList2, i2, size);
            }
        }
    }

    /* renamed from: a */
    private void m24692a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        int i3;
        int i4 = i;
        boolean z = arrayList.get(i4).f1617t;
        ArrayList<Fragment> arrayList3 = this.f1705z;
        if (arrayList3 == null) {
            this.f1705z = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.f1705z.addAll(this.f1685e);
        Fragment x = m24622x();
        boolean z2 = false;
        for (int i5 = i4; i5 < i2; i5++) {
            BackStackRecord cVar = arrayList.get(i5);
            if (!arrayList2.get(i5).booleanValue()) {
                x = cVar.m24813a(this.f1705z, x);
            } else {
                x = cVar.m24808b(this.f1705z, x);
            }
            z2 = z2 || cVar.f1606i;
        }
        this.f1705z.clear();
        if (!z) {
            FragmentTransition.m24586a(this, arrayList, arrayList2, i, i2, false);
        }
        m24673b(arrayList, arrayList2, i, i2);
        if (z) {
            ArraySet<Fragment> bVar = new ArraySet<>();
            m24679b(bVar);
            int a = m24691a(arrayList, arrayList2, i, i2, bVar);
            m24703a(bVar);
            i3 = a;
        } else {
            i3 = i2;
        }
        if (i3 != i4 && z) {
            FragmentTransition.m24586a(this, arrayList, arrayList2, i, i3, true);
            m24725a(this.f1692l, true);
        }
        while (i4 < i2) {
            BackStackRecord cVar2 = arrayList.get(i4);
            if (arrayList2.get(i4).booleanValue() && cVar2.f1610m >= 0) {
                m24670c(cVar2.f1610m);
                cVar2.f1610m = -1;
            }
            cVar2.m24811b();
            i4++;
        }
        if (z2) {
            m24644j();
        }
    }

    /* renamed from: a */
    private void m24703a(ArraySet<Fragment> bVar) {
        int size = bVar.size();
        for (int i = 0; i < size; i++) {
            Fragment b = bVar.m24320b(i);
            if (!b.mAdded) {
                View view = b.getView();
                b.mPostponedAlpha = view.getAlpha();
                view.setAlpha(0.0f);
            }
        }
    }

    /* renamed from: a */
    private int m24691a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, ArraySet<Fragment> bVar) {
        int i3 = i2;
        for (int i4 = i2 - 1; i4 >= i; i4--) {
            BackStackRecord cVar = arrayList.get(i4);
            boolean booleanValue = arrayList2.get(i4).booleanValue();
            if (cVar.m24805h() && !cVar.m24814a(arrayList, i4 + 1, i2)) {
                if (this.f1678C == null) {
                    this.f1678C = new ArrayList<>();
                }
                C0280j jVar = new C0280j(cVar, booleanValue);
                this.f1678C.add(jVar);
                cVar.m24817a(jVar);
                if (booleanValue) {
                    cVar.m24806g();
                } else {
                    cVar.m24807b(false);
                }
                i3--;
                if (i4 != i3) {
                    arrayList.remove(i4);
                    arrayList.add(i3, cVar);
                }
                m24679b(bVar);
            }
        }
        return i3;
    }

    /* renamed from: a */
    void m24716a(BackStackRecord cVar, boolean z, boolean z2, boolean z3) {
        if (z) {
            cVar.m24807b(z3);
        } else {
            cVar.m24806g();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(cVar);
        arrayList2.add(Boolean.valueOf(z));
        if (z2) {
            FragmentTransition.m24586a(this, (ArrayList<BackStackRecord>) arrayList, (ArrayList<Boolean>) arrayList2, 0, 1, true);
        }
        if (z3) {
            m24725a(this.f1692l, true);
        }
        SparseArray<Fragment> sparseArray = this.f1686f;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                Fragment valueAt = this.f1686f.valueAt(i);
                if (valueAt != null && valueAt.mView != null && valueAt.mIsNewlyAdded && cVar.m24810b(valueAt.mContainerId)) {
                    if (valueAt.mPostponedAlpha > 0.0f) {
                        valueAt.mView.setAlpha(valueAt.mPostponedAlpha);
                    }
                    if (z3) {
                        valueAt.mPostponedAlpha = 0.0f;
                    } else {
                        valueAt.mPostponedAlpha = -1.0f;
                        valueAt.mIsNewlyAdded = false;
                    }
                }
            }
        }
    }

    /* renamed from: q */
    private Fragment m24629q(Fragment fVar) {
        ViewGroup viewGroup = fVar.mContainer;
        View view = fVar.mView;
        if (viewGroup == null || view == null) {
            return null;
        }
        for (int indexOf = this.f1685e.indexOf(fVar) - 1; indexOf >= 0; indexOf--) {
            Fragment fVar2 = this.f1685e.get(indexOf);
            if (fVar2.mContainer == viewGroup && fVar2.mView != null) {
                return fVar2;
            }
        }
        return null;
    }

    /* renamed from: b */
    private static void m24673b(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        while (i < i2) {
            BackStackRecord cVar = arrayList.get(i);
            boolean z = true;
            if (arrayList2.get(i).booleanValue()) {
                cVar.m24820a(-1);
                if (i != i2 - 1) {
                    z = false;
                }
                cVar.m24807b(z);
            } else {
                cVar.m24820a(1);
                cVar.m24806g();
            }
            i++;
        }
    }

    /* renamed from: b */
    private void m24679b(ArraySet<Fragment> bVar) {
        int i = this.f1692l;
        if (i >= 1) {
            int min = Math.min(i, 3);
            int size = this.f1685e.size();
            for (int i2 = 0; i2 < size; i2++) {
                Fragment fVar = this.f1685e.get(i2);
                if (fVar.mState < min) {
                    m24714a(fVar, min, fVar.getNextAnim(), fVar.getNextTransition(), false);
                    if (fVar.mView != null && !fVar.mHidden && fVar.mIsNewlyAdded) {
                        bVar.add(fVar);
                    }
                }
            }
        }
    }

    /* renamed from: B */
    private void m24732B() {
        if (this.f1678C != null) {
            while (!this.f1678C.isEmpty()) {
                this.f1678C.remove(0).m24615d();
            }
        }
    }

    /* renamed from: C */
    private void m24731C() {
        SparseArray<Fragment> sparseArray = this.f1686f;
        int size = sparseArray == null ? 0 : sparseArray.size();
        for (int i = 0; i < size; i++) {
            Fragment valueAt = this.f1686f.valueAt(i);
            if (valueAt != null) {
                if (valueAt.getAnimatingAway() != null) {
                    int stateAfterAnimating = valueAt.getStateAfterAnimating();
                    View animatingAway = valueAt.getAnimatingAway();
                    Animation animation = animatingAway.getAnimation();
                    if (animation != null) {
                        animation.cancel();
                        animatingAway.clearAnimation();
                    }
                    valueAt.setAnimatingAway(null);
                    m24714a(valueAt, stateAfterAnimating, 0, 0, false);
                } else if (valueAt.getAnimator() != null) {
                    valueAt.getAnimator().end();
                }
            }
        }
    }

    /* renamed from: c */
    private boolean m24666c(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this) {
            if (!(this.f1682b == null || this.f1682b.size() == 0)) {
                int size = this.f1682b.size();
                boolean z = false;
                for (int i = 0; i < size; i++) {
                    z |= this.f1682b.get(i).mo24619a(arrayList, arrayList2);
                }
                this.f1682b.clear();
                this.f1693m.m24750j().removeCallbacks(this.f1680E);
                return z;
            }
            return false;
        }
    }

    /* renamed from: i */
    void m24646i() {
        if (this.f1702w) {
            this.f1702w = false;
            m24655f();
        }
    }

    /* renamed from: j */
    void m24644j() {
        if (this.f1691k != null) {
            for (int i = 0; i < this.f1691k.size(); i++) {
                this.f1691k.get(i).m24734a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m24685b(BackStackRecord cVar) {
        if (this.f1687g == null) {
            this.f1687g = new ArrayList<>();
        }
        this.f1687g.add(cVar);
    }

    /* renamed from: a */
    boolean m24690a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2, String str, int i, int i2) {
        int i3;
        ArrayList<BackStackRecord> arrayList3 = this.f1687g;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i < 0 && (i2 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f1687g.remove(size));
            arrayList2.add(true);
        } else {
            if (str != null || i >= 0) {
                i3 = this.f1687g.size() - 1;
                while (i3 >= 0) {
                    BackStackRecord cVar = this.f1687g.get(i3);
                    if ((str != null && str.equals(cVar.m24804i())) || (i >= 0 && i == cVar.f1610m)) {
                        break;
                    }
                    i3--;
                }
                if (i3 < 0) {
                    return false;
                }
                if ((i2 & 1) != 0) {
                    i3--;
                    while (i3 >= 0) {
                        BackStackRecord cVar2 = this.f1687g.get(i3);
                        if ((str == null || !str.equals(cVar2.m24804i())) && (i < 0 || i != cVar2.f1610m)) {
                            break;
                        }
                        i3--;
                    }
                }
            } else {
                i3 = -1;
            }
            if (i3 == this.f1687g.size() - 1) {
                return false;
            }
            for (int size2 = this.f1687g.size() - 1; size2 > i3; size2--) {
                arrayList.add(this.f1687g.remove(size2));
                arrayList2.add(true);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public FragmentManagerNonConfig m24642k() {
        m24704a(this.f1679D);
        return this.f1679D;
    }

    /* renamed from: a */
    private static void m24704a(FragmentManagerNonConfig lVar) {
        if (lVar != null) {
            List<Fragment> a = lVar.m24613a();
            if (a != null) {
                for (Fragment fVar : a) {
                    fVar.mRetaining = true;
                }
            }
            List<FragmentManagerNonConfig> b = lVar.m24612b();
            if (b != null) {
                for (FragmentManagerNonConfig lVar2 : b) {
                    m24704a(lVar2);
                }
            }
        }
    }

    /* renamed from: l */
    void m24640l() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        FragmentManagerNonConfig lVar;
        if (this.f1686f != null) {
            arrayList3 = null;
            arrayList2 = null;
            arrayList = null;
            for (int i = 0; i < this.f1686f.size(); i++) {
                Fragment valueAt = this.f1686f.valueAt(i);
                if (valueAt != null) {
                    if (valueAt.mRetainInstance) {
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        arrayList3.add(valueAt);
                        valueAt.mTargetIndex = valueAt.mTarget != null ? valueAt.mTarget.mIndex : -1;
                        if (f1674a) {
                            Log.v("FragmentManager", "retainNonConfig: keeping retained " + valueAt);
                        }
                    }
                    if (valueAt.mChildFragmentManager != null) {
                        valueAt.mChildFragmentManager.m24640l();
                        lVar = valueAt.mChildFragmentManager.f1679D;
                    } else {
                        lVar = valueAt.mChildNonConfig;
                    }
                    if (arrayList2 == null && lVar != null) {
                        arrayList2 = new ArrayList(this.f1686f.size());
                        for (int i2 = 0; i2 < i; i2++) {
                            arrayList2.add(null);
                        }
                    }
                    if (arrayList2 != null) {
                        arrayList2.add(lVar);
                    }
                    if (arrayList == null && valueAt.mViewModelStore != null) {
                        arrayList = new ArrayList(this.f1686f.size());
                        for (int i3 = 0; i3 < i; i3++) {
                            arrayList.add(null);
                        }
                    }
                    if (arrayList != null) {
                        arrayList.add(valueAt.mViewModelStore);
                    }
                }
            }
        } else {
            arrayList3 = null;
            arrayList2 = null;
            arrayList = null;
        }
        if (arrayList3 == null && arrayList2 == null && arrayList == null) {
            this.f1679D = null;
        } else {
            this.f1679D = new FragmentManagerNonConfig(arrayList3, arrayList2, arrayList);
        }
    }

    /* renamed from: n */
    void m24635n(Fragment fVar) {
        if (fVar.mInnerView != null) {
            SparseArray<Parcelable> sparseArray = this.f1677B;
            if (sparseArray == null) {
                this.f1677B = new SparseArray<>();
            } else {
                sparseArray.clear();
            }
            fVar.mInnerView.saveHierarchyState(this.f1677B);
            if (this.f1677B.size() > 0) {
                fVar.mSavedViewState = this.f1677B;
                this.f1677B = null;
            }
        }
    }

    /* renamed from: o */
    Bundle m24633o(Fragment fVar) {
        Bundle bundle;
        if (this.f1676A == null) {
            this.f1676A = new Bundle();
        }
        fVar.performSaveInstanceState(this.f1676A);
        m24661d(fVar, this.f1676A, false);
        if (!this.f1676A.isEmpty()) {
            bundle = this.f1676A;
            this.f1676A = null;
        } else {
            bundle = null;
        }
        if (fVar.mView != null) {
            m24635n(fVar);
        }
        if (fVar.mSavedViewState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", fVar.mSavedViewState);
        }
        if (!fVar.mUserVisibleHint) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", fVar.mUserVisibleHint);
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public Parcelable m24638m() {
        int[] iArr;
        int size;
        m24732B();
        m24731C();
        m24649h();
        this.f1698s = true;
        C0251d[] dVarArr = null;
        this.f1679D = null;
        SparseArray<Fragment> sparseArray = this.f1686f;
        if (sparseArray == null || sparseArray.size() <= 0) {
            return null;
        }
        int size2 = this.f1686f.size();
        FragmentState[] oVarArr = new FragmentState[size2];
        boolean z = false;
        for (int i = 0; i < size2; i++) {
            Fragment valueAt = this.f1686f.valueAt(i);
            if (valueAt != null) {
                if (valueAt.mIndex < 0) {
                    m24697a(new IllegalStateException("Failure saving state: active " + valueAt + " has cleared index: " + valueAt.mIndex));
                }
                FragmentState oVar = new FragmentState(valueAt);
                oVarArr[i] = oVar;
                if (valueAt.mState <= 0 || oVar.f1758k != null) {
                    oVar.f1758k = valueAt.mSavedFragmentState;
                } else {
                    oVar.f1758k = m24633o(valueAt);
                    if (valueAt.mTarget != null) {
                        if (valueAt.mTarget.mIndex < 0) {
                            m24697a(new IllegalStateException("Failure saving state: " + valueAt + " has target not in fragment manager: " + valueAt.mTarget));
                        }
                        if (oVar.f1758k == null) {
                            oVar.f1758k = new Bundle();
                        }
                        mo24719a(oVar.f1758k, "android:target_state", valueAt.mTarget);
                        if (valueAt.mTargetRequestCode != 0) {
                            oVar.f1758k.putInt("android:target_req_state", valueAt.mTargetRequestCode);
                        }
                    }
                }
                if (f1674a) {
                    Log.v("FragmentManager", "Saved state of " + valueAt + ": " + oVar.f1758k);
                }
                z = true;
            }
        }
        if (!z) {
            if (f1674a) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        int size3 = this.f1685e.size();
        if (size3 > 0) {
            iArr = new int[size3];
            for (int i2 = 0; i2 < size3; i2++) {
                iArr[i2] = this.f1685e.get(i2).mIndex;
                if (iArr[i2] < 0) {
                    m24697a(new IllegalStateException("Failure saving state: active " + this.f1685e.get(i2) + " has cleared index: " + iArr[i2]));
                }
                if (f1674a) {
                    Log.v("FragmentManager", "saveAllState: adding fragment #" + i2 + ": " + this.f1685e.get(i2));
                }
            }
        } else {
            iArr = null;
        }
        ArrayList<BackStackRecord> arrayList = this.f1687g;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            dVarArr = new C0251d[size];
            for (int i3 = 0; i3 < size; i3++) {
                dVarArr[i3] = new C0251d(this.f1687g.get(i3));
                if (f1674a) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i3 + ": " + this.f1687g.get(i3));
                }
            }
        }
        C0281m mVar = new C0281m();
        mVar.f1743a = oVarArr;
        mVar.f1744b = iArr;
        mVar.f1745c = dVarArr;
        Fragment fVar = this.f1696p;
        if (fVar != null) {
            mVar.f1746d = fVar.mIndex;
        }
        mVar.f1747e = this.f1684d;
        m24640l();
        return mVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24718a(Parcelable parcelable, FragmentManagerNonConfig lVar) {
        List<ViewModelStore> list;
        List<FragmentManagerNonConfig> list2;
        if (parcelable != null) {
            C0281m mVar = (C0281m) parcelable;
            if (mVar.f1743a != null) {
                if (lVar != null) {
                    List<Fragment> a = lVar.m24613a();
                    list2 = lVar.m24612b();
                    list = lVar.m24611c();
                    int size = a != null ? a.size() : 0;
                    for (int i = 0; i < size; i++) {
                        Fragment fVar = a.get(i);
                        if (f1674a) {
                            Log.v("FragmentManager", "restoreAllState: re-attaching retained " + fVar);
                        }
                        int i2 = 0;
                        while (i2 < mVar.f1743a.length && mVar.f1743a[i2].f1749b != fVar.mIndex) {
                            i2++;
                        }
                        if (i2 == mVar.f1743a.length) {
                            m24697a(new IllegalStateException("Could not find active fragment with index " + fVar.mIndex));
                        }
                        FragmentState oVar = mVar.f1743a[i2];
                        oVar.f1759l = fVar;
                        fVar.mSavedViewState = null;
                        fVar.mBackStackNesting = 0;
                        fVar.mInLayout = false;
                        fVar.mAdded = false;
                        fVar.mTarget = null;
                        if (oVar.f1758k != null) {
                            oVar.f1758k.setClassLoader(this.f1693m.m24751i().getClassLoader());
                            fVar.mSavedViewState = oVar.f1758k.getSparseParcelableArray("android:view_state");
                            fVar.mSavedFragmentState = oVar.f1758k;
                        }
                    }
                } else {
                    list2 = null;
                    list = null;
                }
                this.f1686f = new SparseArray<>(mVar.f1743a.length);
                int i3 = 0;
                while (i3 < mVar.f1743a.length) {
                    FragmentState oVar2 = mVar.f1743a[i3];
                    if (oVar2 != null) {
                        Fragment a2 = oVar2.m24608a(this.f1693m, this.f1694n, this.f1695o, (list2 == null || i3 >= list2.size()) ? null : list2.get(i3), (list == null || i3 >= list.size()) ? null : list.get(i3));
                        if (f1674a) {
                            Log.v("FragmentManager", "restoreAllState: active #" + i3 + ": " + a2);
                        }
                        this.f1686f.put(a2.mIndex, a2);
                        oVar2.f1759l = null;
                    }
                    i3++;
                }
                if (lVar != null) {
                    List<Fragment> a3 = lVar.m24613a();
                    int size2 = a3 != null ? a3.size() : 0;
                    for (int i4 = 0; i4 < size2; i4++) {
                        Fragment fVar2 = a3.get(i4);
                        if (fVar2.mTargetIndex >= 0) {
                            fVar2.mTarget = this.f1686f.get(fVar2.mTargetIndex);
                            if (fVar2.mTarget == null) {
                                Log.w("FragmentManager", "Re-attaching retained fragment " + fVar2 + " target no longer exists: " + fVar2.mTargetIndex);
                            }
                        }
                    }
                }
                this.f1685e.clear();
                if (mVar.f1744b != null) {
                    for (int i5 = 0; i5 < mVar.f1744b.length; i5++) {
                        Fragment fVar3 = this.f1686f.get(mVar.f1744b[i5]);
                        if (fVar3 == null) {
                            m24697a(new IllegalStateException("No instantiated fragment for index #" + mVar.f1744b[i5]));
                        }
                        fVar3.mAdded = true;
                        if (f1674a) {
                            Log.v("FragmentManager", "restoreAllState: added #" + i5 + ": " + fVar3);
                        }
                        if (!this.f1685e.contains(fVar3)) {
                            synchronized (this.f1685e) {
                                this.f1685e.add(fVar3);
                            }
                        } else {
                            throw new IllegalStateException("Already added!");
                        }
                    }
                }
                if (mVar.f1745c != null) {
                    this.f1687g = new ArrayList<>(mVar.f1745c.length);
                    for (int i6 = 0; i6 < mVar.f1745c.length; i6++) {
                        BackStackRecord a4 = mVar.f1745c[i6].m24803a(this);
                        if (f1674a) {
                            Log.v("FragmentManager", "restoreAllState: back stack #" + i6 + " (index " + a4.f1610m + "): " + a4);
                            PrintWriter printWriter = new PrintWriter(new LogWriter("FragmentManager"));
                            a4.m24815a("  ", printWriter, false);
                            printWriter.close();
                        }
                        this.f1687g.add(a4);
                        if (a4.f1610m >= 0) {
                            m24726a(a4.f1610m, a4);
                        }
                    }
                } else {
                    this.f1687g = null;
                }
                if (mVar.f1746d >= 0) {
                    this.f1696p = this.f1686f.get(mVar.f1746d);
                }
                this.f1684d = mVar.f1747e;
            }
        }
    }

    /* renamed from: D */
    private void m24730D() {
        SparseArray<Fragment> sparseArray = this.f1686f;
        if (sparseArray != null) {
            for (int size = sparseArray.size() - 1; size >= 0; size--) {
                if (this.f1686f.valueAt(size) == null) {
                    SparseArray<Fragment> sparseArray2 = this.f1686f;
                    sparseArray2.delete(sparseArray2.keyAt(size));
                }
            }
        }
    }

    /* renamed from: a */
    public void m24707a(FragmentHostCallback iVar, FragmentContainer gVar, Fragment fVar) {
        if (this.f1693m == null) {
            this.f1693m = iVar;
            this.f1694n = gVar;
            this.f1695o = fVar;
            return;
        }
        throw new IllegalStateException("Already attached");
    }

    /* renamed from: n */
    public void m24636n() {
        this.f1679D = null;
        this.f1698s = false;
        this.f1699t = false;
        int size = this.f1685e.size();
        for (int i = 0; i < size; i++) {
            Fragment fVar = this.f1685e.get(i);
            if (fVar != null) {
                fVar.noteStateNotSaved();
            }
        }
    }

    /* renamed from: o */
    public void m24634o() {
        this.f1698s = false;
        this.f1699t = false;
        m24658e(1);
    }

    /* renamed from: p */
    public void m24632p() {
        this.f1698s = false;
        this.f1699t = false;
        m24658e(2);
    }

    /* renamed from: q */
    public void m24630q() {
        this.f1698s = false;
        this.f1699t = false;
        m24658e(3);
    }

    /* renamed from: r */
    public void m24628r() {
        this.f1698s = false;
        this.f1699t = false;
        m24658e(4);
    }

    /* renamed from: s */
    public void m24627s() {
        m24658e(3);
    }

    /* renamed from: t */
    public void m24626t() {
        this.f1699t = true;
        m24658e(2);
    }

    /* renamed from: u */
    public void m24625u() {
        m24658e(1);
    }

    /* renamed from: v */
    public void m24624v() {
        this.f1700u = true;
        m24649h();
        m24658e(0);
        this.f1693m = null;
        this.f1694n = null;
        this.f1695o = null;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: e */
    private void m24658e(int i) {
        try {
            this.f1683c = true;
            m24725a(i, false);
            this.f1683c = false;
            m24649h();
        } catch (Throwable th) {
            this.f1683c = false;
            throw th;
        }
    }

    /* renamed from: a */
    public void m24689a(boolean z) {
        for (int size = this.f1685e.size() - 1; size >= 0; size--) {
            Fragment fVar = this.f1685e.get(size);
            if (fVar != null) {
                fVar.performMultiWindowModeChanged(z);
            }
        }
    }

    /* renamed from: b */
    public void m24672b(boolean z) {
        for (int size = this.f1685e.size() - 1; size >= 0; size--) {
            Fragment fVar = this.f1685e.get(size);
            if (fVar != null) {
                fVar.performPictureInPictureModeChanged(z);
            }
        }
    }

    /* renamed from: a */
    public void m24721a(Configuration configuration) {
        for (int i = 0; i < this.f1685e.size(); i++) {
            Fragment fVar = this.f1685e.get(i);
            if (fVar != null) {
                fVar.performConfigurationChanged(configuration);
            }
        }
    }

    /* renamed from: w */
    public void m24623w() {
        for (int i = 0; i < this.f1685e.size(); i++) {
            Fragment fVar = this.f1685e.get(i);
            if (fVar != null) {
                fVar.performLowMemory();
            }
        }
    }

    /* renamed from: a */
    public boolean m24701a(Menu menu, MenuInflater menuInflater) {
        if (this.f1692l < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z = false;
        for (int i = 0; i < this.f1685e.size(); i++) {
            Fragment fVar = this.f1685e.get(i);
            if (fVar != null && fVar.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fVar);
                z = true;
            }
        }
        if (this.f1688h != null) {
            for (int i2 = 0; i2 < this.f1688h.size(); i2++) {
                Fragment fVar2 = this.f1688h.get(i2);
                if (arrayList == null || !arrayList.contains(fVar2)) {
                    fVar2.onDestroyOptionsMenu();
                }
            }
        }
        this.f1688h = arrayList;
        return z;
    }

    /* renamed from: a */
    public boolean m24702a(Menu menu) {
        if (this.f1692l < 1) {
            return false;
        }
        boolean z = false;
        for (int i = 0; i < this.f1685e.size(); i++) {
            Fragment fVar = this.f1685e.get(i);
            if (fVar != null && fVar.performPrepareOptionsMenu(menu)) {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: a */
    public boolean m24700a(MenuItem menuItem) {
        if (this.f1692l < 1) {
            return false;
        }
        for (int i = 0; i < this.f1685e.size(); i++) {
            Fragment fVar = this.f1685e.get(i);
            if (fVar != null && fVar.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public boolean m24677b(MenuItem menuItem) {
        if (this.f1692l < 1) {
            return false;
        }
        for (int i = 0; i < this.f1685e.size(); i++) {
            Fragment fVar = this.f1685e.get(i);
            if (fVar != null && fVar.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public void m24678b(Menu menu) {
        if (this.f1692l >= 1) {
            for (int i = 0; i < this.f1685e.size(); i++) {
                Fragment fVar = this.f1685e.get(i);
                if (fVar != null) {
                    fVar.performOptionsMenuClosed(menu);
                }
            }
        }
    }

    /* renamed from: p */
    public void m24631p(Fragment fVar) {
        if (fVar == null || (this.f1686f.get(fVar.mIndex) == fVar && (fVar.mHost == null || fVar.getFragmentManager() == this))) {
            this.f1696p = fVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fVar + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: x */
    public Fragment m24622x() {
        return this.f1696p;
    }

    /* renamed from: a */
    void m24712a(Fragment fVar, Context context, boolean z) {
        Fragment fVar2 = this.f1695o;
        if (fVar2 != null) {
            FragmentManager fragmentManager = fVar2.getFragmentManager();
            if (fragmentManager instanceof LayoutInflater$Factory2C0264k) {
                ((LayoutInflater$Factory2C0264k) fragmentManager).m24712a(fVar, context, true);
            }
        }
        Iterator<C0276f> it2 = this.f1681J.iterator();
        while (it2.hasNext()) {
            C0276f next = it2.next();
            if (!z || next.f1731b) {
                next.f1730a.m24747a(this, fVar, context);
            }
        }
    }

    /* renamed from: b */
    void m24683b(Fragment fVar, Context context, boolean z) {
        Fragment fVar2 = this.f1695o;
        if (fVar2 != null) {
            FragmentManager fragmentManager = fVar2.getFragmentManager();
            if (fragmentManager instanceof LayoutInflater$Factory2C0264k) {
                ((LayoutInflater$Factory2C0264k) fragmentManager).m24683b(fVar, context, true);
            }
        }
        Iterator<C0276f> it2 = this.f1681J.iterator();
        while (it2.hasNext()) {
            C0276f next = it2.next();
            if (!z || next.f1731b) {
                next.f1730a.m24743b(this, fVar, context);
            }
        }
    }

    /* renamed from: a */
    void m24711a(Fragment fVar, Bundle bundle, boolean z) {
        Fragment fVar2 = this.f1695o;
        if (fVar2 != null) {
            FragmentManager fragmentManager = fVar2.getFragmentManager();
            if (fragmentManager instanceof LayoutInflater$Factory2C0264k) {
                ((LayoutInflater$Factory2C0264k) fragmentManager).m24711a(fVar, bundle, true);
            }
        }
        Iterator<C0276f> it2 = this.f1681J.iterator();
        while (it2.hasNext()) {
            C0276f next = it2.next();
            if (!z || next.f1731b) {
                next.f1730a.m24746a(this, fVar, bundle);
            }
        }
    }

    /* renamed from: b */
    void m24682b(Fragment fVar, Bundle bundle, boolean z) {
        Fragment fVar2 = this.f1695o;
        if (fVar2 != null) {
            FragmentManager fragmentManager = fVar2.getFragmentManager();
            if (fragmentManager instanceof LayoutInflater$Factory2C0264k) {
                ((LayoutInflater$Factory2C0264k) fragmentManager).m24682b(fVar, bundle, true);
            }
        }
        Iterator<C0276f> it2 = this.f1681J.iterator();
        while (it2.hasNext()) {
            C0276f next = it2.next();
            if (!z || next.f1731b) {
                next.f1730a.m24742b(this, fVar, bundle);
            }
        }
    }

    /* renamed from: c */
    void m24668c(Fragment fVar, Bundle bundle, boolean z) {
        Fragment fVar2 = this.f1695o;
        if (fVar2 != null) {
            FragmentManager fragmentManager = fVar2.getFragmentManager();
            if (fragmentManager instanceof LayoutInflater$Factory2C0264k) {
                ((LayoutInflater$Factory2C0264k) fragmentManager).m24668c(fVar, bundle, true);
            }
        }
        Iterator<C0276f> it2 = this.f1681J.iterator();
        while (it2.hasNext()) {
            C0276f next = it2.next();
            if (!z || next.f1731b) {
                next.f1730a.m24740c(this, fVar, bundle);
            }
        }
    }

    /* renamed from: a */
    void m24709a(Fragment fVar, View view, Bundle bundle, boolean z) {
        Fragment fVar2 = this.f1695o;
        if (fVar2 != null) {
            FragmentManager fragmentManager = fVar2.getFragmentManager();
            if (fragmentManager instanceof LayoutInflater$Factory2C0264k) {
                ((LayoutInflater$Factory2C0264k) fragmentManager).m24709a(fVar, view, bundle, true);
            }
        }
        Iterator<C0276f> it2 = this.f1681J.iterator();
        while (it2.hasNext()) {
            C0276f next = it2.next();
            if (!z || next.f1731b) {
                next.f1730a.m24745a(this, fVar, view, bundle);
            }
        }
    }

    /* renamed from: b */
    void m24681b(Fragment fVar, boolean z) {
        Fragment fVar2 = this.f1695o;
        if (fVar2 != null) {
            FragmentManager fragmentManager = fVar2.getFragmentManager();
            if (fragmentManager instanceof LayoutInflater$Factory2C0264k) {
                ((LayoutInflater$Factory2C0264k) fragmentManager).m24681b(fVar, true);
            }
        }
        Iterator<C0276f> it2 = this.f1681J.iterator();
        while (it2.hasNext()) {
            C0276f next = it2.next();
            if (!z || next.f1731b) {
                next.f1730a.m24748a(this, fVar);
            }
        }
    }

    /* renamed from: c */
    void m24667c(Fragment fVar, boolean z) {
        Fragment fVar2 = this.f1695o;
        if (fVar2 != null) {
            FragmentManager fragmentManager = fVar2.getFragmentManager();
            if (fragmentManager instanceof LayoutInflater$Factory2C0264k) {
                ((LayoutInflater$Factory2C0264k) fragmentManager).m24667c(fVar, true);
            }
        }
        Iterator<C0276f> it2 = this.f1681J.iterator();
        while (it2.hasNext()) {
            C0276f next = it2.next();
            if (!z || next.f1731b) {
                next.f1730a.m24744b(this, fVar);
            }
        }
    }

    /* renamed from: d */
    void m24660d(Fragment fVar, boolean z) {
        Fragment fVar2 = this.f1695o;
        if (fVar2 != null) {
            FragmentManager fragmentManager = fVar2.getFragmentManager();
            if (fragmentManager instanceof LayoutInflater$Factory2C0264k) {
                ((LayoutInflater$Factory2C0264k) fragmentManager).m24660d(fVar, true);
            }
        }
        Iterator<C0276f> it2 = this.f1681J.iterator();
        while (it2.hasNext()) {
            C0276f next = it2.next();
            if (!z || next.f1731b) {
                next.f1730a.m24741c(this, fVar);
            }
        }
    }

    /* renamed from: e */
    void m24656e(Fragment fVar, boolean z) {
        Fragment fVar2 = this.f1695o;
        if (fVar2 != null) {
            FragmentManager fragmentManager = fVar2.getFragmentManager();
            if (fragmentManager instanceof LayoutInflater$Factory2C0264k) {
                ((LayoutInflater$Factory2C0264k) fragmentManager).m24656e(fVar, true);
            }
        }
        Iterator<C0276f> it2 = this.f1681J.iterator();
        while (it2.hasNext()) {
            C0276f next = it2.next();
            if (!z || next.f1731b) {
                next.f1730a.m24739d(this, fVar);
            }
        }
    }

    /* renamed from: d */
    void m24661d(Fragment fVar, Bundle bundle, boolean z) {
        Fragment fVar2 = this.f1695o;
        if (fVar2 != null) {
            FragmentManager fragmentManager = fVar2.getFragmentManager();
            if (fragmentManager instanceof LayoutInflater$Factory2C0264k) {
                ((LayoutInflater$Factory2C0264k) fragmentManager).m24661d(fVar, bundle, true);
            }
        }
        Iterator<C0276f> it2 = this.f1681J.iterator();
        while (it2.hasNext()) {
            C0276f next = it2.next();
            if (!z || next.f1731b) {
                next.f1730a.m24738d(this, fVar, bundle);
            }
        }
    }

    /* renamed from: f */
    void m24653f(Fragment fVar, boolean z) {
        Fragment fVar2 = this.f1695o;
        if (fVar2 != null) {
            FragmentManager fragmentManager = fVar2.getFragmentManager();
            if (fragmentManager instanceof LayoutInflater$Factory2C0264k) {
                ((LayoutInflater$Factory2C0264k) fragmentManager).m24653f(fVar, true);
            }
        }
        Iterator<C0276f> it2 = this.f1681J.iterator();
        while (it2.hasNext()) {
            C0276f next = it2.next();
            if (!z || next.f1731b) {
                next.f1730a.m24737e(this, fVar);
            }
        }
    }

    /* renamed from: g */
    void m24650g(Fragment fVar, boolean z) {
        Fragment fVar2 = this.f1695o;
        if (fVar2 != null) {
            FragmentManager fragmentManager = fVar2.getFragmentManager();
            if (fragmentManager instanceof LayoutInflater$Factory2C0264k) {
                ((LayoutInflater$Factory2C0264k) fragmentManager).m24650g(fVar, true);
            }
        }
        Iterator<C0276f> it2 = this.f1681J.iterator();
        while (it2.hasNext()) {
            C0276f next = it2.next();
            if (!z || next.f1731b) {
                next.f1730a.m24736f(this, fVar);
            }
        }
    }

    /* renamed from: h */
    void m24647h(Fragment fVar, boolean z) {
        Fragment fVar2 = this.f1695o;
        if (fVar2 != null) {
            FragmentManager fragmentManager = fVar2.getFragmentManager();
            if (fragmentManager instanceof LayoutInflater$Factory2C0264k) {
                ((LayoutInflater$Factory2C0264k) fragmentManager).m24647h(fVar, true);
            }
        }
        Iterator<C0276f> it2 = this.f1681J.iterator();
        while (it2.hasNext()) {
            C0276f next = it2.next();
            if (!z || next.f1731b) {
                next.f1730a.m24735g(this, fVar);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        Fragment fVar;
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0277g.f1732a);
        int i = 0;
        String string = attributeValue == null ? obtainStyledAttributes.getString(0) : attributeValue;
        int resourceId = obtainStyledAttributes.getResourceId(1, -1);
        String string2 = obtainStyledAttributes.getString(2);
        obtainStyledAttributes.recycle();
        if (!Fragment.isSupportFragmentClass(this.f1693m.m24751i(), string)) {
            return null;
        }
        if (view != null) {
            i = view.getId();
        }
        if (i == -1 && resourceId == -1 && string2 == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + string);
        }
        Fragment a = resourceId != -1 ? mo24728a(resourceId) : null;
        if (a == null && string2 != null) {
            a = mo24696a(string2);
        }
        if (a == null && i != -1) {
            a = mo24728a(i);
        }
        if (f1674a) {
            Log.v("FragmentManager", "onCreateView: id=0x" + Integer.toHexString(resourceId) + " fname=" + string + " existing=" + a);
        }
        if (a == null) {
            Fragment a2 = this.f1694n.mo24793a(context, string, null);
            a2.mFromLayout = true;
            a2.mFragmentId = resourceId != 0 ? resourceId : i;
            a2.mContainerId = i;
            a2.mTag = string2;
            a2.mInLayout = true;
            a2.mFragmentManager = this;
            FragmentHostCallback iVar = this.f1693m;
            a2.mHost = iVar;
            a2.onInflate(iVar.m24751i(), attributeSet, a2.mSavedFragmentState);
            m24708a(a2, true);
            fVar = a2;
        } else if (!a.mInLayout) {
            a.mInLayout = true;
            a.mHost = this.f1693m;
            if (!a.mRetaining) {
                a.onInflate(this.f1693m.m24751i(), attributeSet, a.mSavedFragmentState);
            }
            fVar = a;
        } else {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string2 + ", or parent id 0x" + Integer.toHexString(i) + " with another fragment for " + string);
        }
        if (this.f1692l >= 1 || !fVar.mFromLayout) {
            m24669c(fVar);
        } else {
            m24714a(fVar, 1, 0, 0, false);
        }
        if (fVar.mView != null) {
            if (resourceId != 0) {
                fVar.mView.setId(resourceId);
            }
            if (fVar.mView.getTag() == null) {
                fVar.mView.setTag(string2);
            }
            return fVar.mView;
        }
        throw new IllegalStateException("Fragment " + string + " did not create a view.");
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    /* compiled from: FragmentManager.java */
    /* renamed from: android.support.v4.app.k$i */
    /* loaded from: classes.dex */
    private class C0279i implements AbstractC0278h {

        /* renamed from: a */
        final String f1733a;

        /* renamed from: b */
        final int f1734b;

        /* renamed from: c */
        final int f1735c;

        C0279i(String str, int i, int i2) {
            this.f1733a = str;
            this.f1734b = i;
            this.f1735c = i2;
        }

        @Override // android.support.p025v4.app.LayoutInflater$Factory2C0264k.AbstractC0278h
        /* renamed from: a */
        public boolean mo24619a(ArrayList<BackStackRecord> arrayList, ArrayList<Boolean> arrayList2) {
            FragmentManager peekChildFragmentManager;
            if (LayoutInflater$Factory2C0264k.this.f1696p == null || this.f1734b >= 0 || this.f1733a != null || (peekChildFragmentManager = LayoutInflater$Factory2C0264k.this.f1696p.peekChildFragmentManager()) == null || !peekChildFragmentManager.mo24671c()) {
                return LayoutInflater$Factory2C0264k.this.m24690a(arrayList, arrayList2, this.f1733a, this.f1734b, this.f1735c);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FragmentManager.java */
    /* renamed from: android.support.v4.app.k$j */
    /* loaded from: classes.dex */
    public static class C0280j implements Fragment.AbstractC0259c {

        /* renamed from: a */
        final boolean f1737a;

        /* renamed from: b */
        final BackStackRecord f1738b;

        /* renamed from: c */
        private int f1739c;

        C0280j(BackStackRecord cVar, boolean z) {
            this.f1737a = z;
            this.f1738b = cVar;
        }

        @Override // android.support.p025v4.app.Fragment.AbstractC0259c
        /* renamed from: a */
        public void mo24618a() {
            this.f1739c--;
            if (this.f1739c == 0) {
                this.f1738b.f1598a.m24652g();
            }
        }

        @Override // android.support.p025v4.app.Fragment.AbstractC0259c
        /* renamed from: b */
        public void mo24617b() {
            this.f1739c++;
        }

        /* renamed from: c */
        public boolean m24616c() {
            return this.f1739c == 0;
        }

        /* renamed from: d */
        public void m24615d() {
            boolean z = this.f1739c > 0;
            LayoutInflater$Factory2C0264k kVar = this.f1738b.f1598a;
            int size = kVar.f1685e.size();
            for (int i = 0; i < size; i++) {
                Fragment fVar = kVar.f1685e.get(i);
                fVar.setOnStartEnterTransitionListener(null);
                if (z && fVar.isPostponed()) {
                    fVar.startPostponedEnterTransition();
                }
            }
            this.f1738b.f1598a.m24716a(this.f1738b, this.f1737a, !z, true);
        }

        /* renamed from: e */
        public void m24614e() {
            this.f1738b.f1598a.m24716a(this.f1738b, this.f1737a, false, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FragmentManager.java */
    /* renamed from: android.support.v4.app.k$c */
    /* loaded from: classes.dex */
    public static class C0273c {

        /* renamed from: a */
        public final Animation f1722a;

        /* renamed from: b */
        public final Animator f1723b;

        C0273c(Animation animation) {
            this.f1722a = animation;
            this.f1723b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        C0273c(Animator animator) {
            this.f1722a = null;
            this.f1723b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* compiled from: FragmentManager.java */
    /* renamed from: android.support.v4.app.k$b  reason: invalid class name */
    /* loaded from: classes.dex */
    private static class animationAnimation$AnimationListenerC0272b implements Animation.AnimationListener {

        /* renamed from: a */
        private final Animation.AnimationListener f1721a;

        animationAnimation$AnimationListenerC0272b(Animation.AnimationListener animationListener) {
            this.f1721a = animationListener;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            Animation.AnimationListener animationListener = this.f1721a;
            if (animationListener != null) {
                animationListener.onAnimationStart(animation);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            Animation.AnimationListener animationListener = this.f1721a;
            if (animationListener != null) {
                animationListener.onAnimationEnd(animation);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            Animation.AnimationListener animationListener = this.f1721a;
            if (animationListener != null) {
                animationListener.onAnimationRepeat(animation);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FragmentManager.java */
    /* renamed from: android.support.v4.app.k$a */
    /* loaded from: classes.dex */
    public static class C0270a extends animationAnimation$AnimationListenerC0272b {

        /* renamed from: a */
        View f1719a;

        C0270a(View view, Animation.AnimationListener animationListener) {
            super(animationListener);
            this.f1719a = view;
        }

        @Override // android.support.p025v4.app.LayoutInflater$Factory2C0264k.animationAnimation$AnimationListenerC0272b, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (ViewCompat.m23648z(this.f1719a) || Build.VERSION.SDK_INT >= 24) {
                this.f1719a.post(new Runnable() { // from class: android.support.v4.app.k.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C0270a.this.f1719a.setLayerType(0, null);
                    }
                });
            } else {
                this.f1719a.setLayerType(0, null);
            }
            super.onAnimationEnd(animation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FragmentManager.java */
    /* renamed from: android.support.v4.app.k$d */
    /* loaded from: classes.dex */
    public static class C0274d extends AnimatorListenerAdapter {

        /* renamed from: a */
        View f1724a;

        C0274d(View view) {
            this.f1724a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f1724a.setLayerType(2, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f1724a.setLayerType(0, null);
            animator.removeListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FragmentManager.java */
    /* renamed from: android.support.v4.app.k$e */
    /* loaded from: classes.dex */
    public static class RunnableC0275e extends AnimationSet implements Runnable {

        /* renamed from: a */
        private final ViewGroup f1725a;

        /* renamed from: b */
        private final View f1726b;

        /* renamed from: c */
        private boolean f1727c;

        /* renamed from: d */
        private boolean f1728d;

        /* renamed from: e */
        private boolean f1729e = true;

        RunnableC0275e(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f1725a = viewGroup;
            this.f1726b = view;
            addAnimation(animation);
            this.f1725a.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation) {
            this.f1729e = true;
            if (this.f1727c) {
                return !this.f1728d;
            }
            if (!super.getTransformation(j, transformation)) {
                this.f1727c = true;
                OneShotPreDrawListener.m24847a(this.f1725a, this);
            }
            return true;
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation, float f) {
            this.f1729e = true;
            if (this.f1727c) {
                return !this.f1728d;
            }
            if (!super.getTransformation(j, transformation, f)) {
                this.f1727c = true;
                OneShotPreDrawListener.m24847a(this.f1725a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1727c || !this.f1729e) {
                this.f1725a.endViewTransition(this.f1726b);
                this.f1728d = true;
                return;
            }
            this.f1729e = false;
            this.f1725a.post(this);
        }
    }
}
