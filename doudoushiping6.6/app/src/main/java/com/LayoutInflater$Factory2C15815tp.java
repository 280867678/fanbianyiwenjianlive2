package com;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.support.p019v4.app.FragmentTransaction;
import android.util.AttributeSet;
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
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.ScaleAnimation;
import androidx.fragment.app.FragmentActivity;
import arm.d1;
import arm.i;
import arm.n2;
import arm.r0;
import arm.u0;
import arm.z0;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.seamless.xhtml.XHTML;

/* compiled from: ۢۢۖۢۖۖۖۢۢۖۖۢۢۖۖۢۢۖۖۖۢۢۢۖۖۢۢۖۖۢ */
/* renamed from: com.tp */
/* loaded from: classes6.dex */
public final class LayoutInflater$Factory2C15815tp extends AbstractC11483sJ implements LayoutInflater.Factory2 {

    /* renamed from: C */
    public static boolean f49039C;

    /* renamed from: D */
    public static Field f49040D;

    /* renamed from: E */
    public static final Interpolator f49041E = new DecelerateInterpolator(2.5f);

    /* renamed from: F */
    public static final Interpolator f49042F = new DecelerateInterpolator(1.5f);

    /* renamed from: A */
    public C4313cs f49043A;

    /* renamed from: a */
    public ArrayList<z0.i> f49045a;

    /* renamed from: b */
    public boolean f49046b;

    /* renamed from: e */
    public SparseArray<u0> f49049e;

    /* renamed from: f */
    public ArrayList<r0> f49050f;

    /* renamed from: g */
    public ArrayList<u0> f49051g;

    /* renamed from: h */
    public ArrayList<r0> f49052h;

    /* renamed from: i */
    public ArrayList<Integer> f49053i;

    /* renamed from: l */
    public AbstractC11472rz f49056l;

    /* renamed from: m */
    public AbstractC8592oZ f49057m;

    /* renamed from: n */
    public ComponentCallbacksC4668fJ f49058n;

    /* renamed from: o */
    public ComponentCallbacksC4668fJ f49059o;

    /* renamed from: p */
    public boolean f49060p;

    /* renamed from: q */
    public boolean f49061q;

    /* renamed from: r */
    public boolean f49062r;

    /* renamed from: s */
    public boolean f49063s;

    /* renamed from: t */
    public boolean f49064t;

    /* renamed from: u */
    public ArrayList<r0> f49065u;

    /* renamed from: v */
    public ArrayList<Boolean> f49066v;

    /* renamed from: w */
    public ArrayList<u0> f49067w;

    /* renamed from: z */
    public ArrayList<z0.j> f49070z;

    /* renamed from: c */
    public int f49047c = 0;

    /* renamed from: d */
    public final ArrayList<u0> f49048d = new ArrayList<>();

    /* renamed from: j */
    public final CopyOnWriteArrayList<z0.g> f49054j = new CopyOnWriteArrayList<>();

    /* renamed from: k */
    public int f49055k = 0;

    /* renamed from: x */
    public Bundle f49068x = null;

    /* renamed from: y */
    public SparseArray<Parcelable> f49069y = null;

    /* renamed from: B */
    public Runnable f49044B = new RunnableC13446tg(this);

    static {
        new AccelerateInterpolator(2.5f);
        new AccelerateInterpolator(1.5f);
    }

    /* renamed from: a */
    public static Animation.AnimationListener m25240a(Animation animation) {
        try {
            if (f49040D == null) {
                Field declaredField = Animation.class.getDeclaredField("mListener");
                f49040D = declaredField;
                declaredField.setAccessible(true);
            }
            return (Animation.AnimationListener) f49040D.get(animation);
        } catch (IllegalAccessException | NoSuchFieldException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static C13449tj m25247a(Context context, float f, float f2, float f3, float f4) {
        AnimationSet animationSet = new AnimationSet(false);
        ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f, f2, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setInterpolator(f49041E);
        scaleAnimation.setDuration(220L);
        animationSet.addAnimation(scaleAnimation);
        AlphaAnimation alphaAnimation = new AlphaAnimation(f3, f4);
        alphaAnimation.setInterpolator(f49042F);
        alphaAnimation.setDuration(220L);
        animationSet.addAnimation(alphaAnimation);
        return new C13449tj(animationSet);
    }

    /* renamed from: a */
    public static boolean m25248a(Animator animator) {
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
                if (m25248a(childAnimations.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: d */
    public static int m25202d(int i) {
        if (i == 4097) {
            return 8194;
        }
        if (i == 4099) {
            return FragmentTransaction.TRANSIT_FRAGMENT_FADE;
        }
        if (i != 8194) {
            return 0;
        }
        return FragmentTransaction.TRANSIT_FRAGMENT_OPEN;
    }

    /* renamed from: a */
    public int m25229a(C8094mK mKVar) {
        synchronized (this) {
            if (this.f49053i != null && this.f49053i.size() > 0) {
                int intValue = this.f49053i.remove(this.f49053i.size() - 1).intValue();
                this.f49052h.set(intValue, mKVar);
                return intValue;
            }
            if (this.f49052h == null) {
                this.f49052h = new ArrayList<>();
            }
            int size = this.f49052h.size();
            this.f49052h.add(mKVar);
            return size;
        }
    }

    @Override // com.AbstractC11483sJ
    /* renamed from: a */
    public ComponentCallbacksC4668fJ mo25226a(String str) {
        if (str != null) {
            for (int size = this.f49048d.size() - 1; size >= 0; size--) {
                ComponentCallbacksC4668fJ fJVar = this.f49048d.get(size);
                if (fJVar != null && str.equals(fJVar.f13618z)) {
                    return fJVar;
                }
            }
        }
        SparseArray<u0> sparseArray = this.f49049e;
        if (sparseArray == null || str == null) {
            return null;
        }
        for (int size2 = sparseArray.size() - 1; size2 >= 0; size2--) {
            ComponentCallbacksC4668fJ valueAt = this.f49049e.valueAt(size2);
            if (valueAt != null && str.equals(valueAt.f13618z)) {
                return valueAt;
            }
        }
        return null;
    }

    @Override // com.AbstractC11483sJ
    /* renamed from: a */
    public List<u0> mo25252a() {
        List<u0> list;
        if (this.f49048d.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f49048d) {
            list = (List) this.f49048d.clone();
        }
        return list;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public final void m25251a(int i) {
        try {
            this.f49046b = true;
            m25249a(i, false);
            this.f49046b = false;
            m25183m();
        } catch (Throwable th) {
            this.f49046b = false;
            throw th;
        }
    }

    /* renamed from: a */
    public void m25250a(int i, C8094mK mKVar) {
        synchronized (this) {
            if (this.f49052h == null) {
                this.f49052h = new ArrayList<>();
            }
            int size = this.f49052h.size();
            if (i < size) {
                this.f49052h.set(i, mKVar);
            } else {
                while (size < i) {
                    this.f49052h.add(null);
                    if (this.f49053i == null) {
                        this.f49053i = new ArrayList<>();
                    }
                    this.f49053i.add(Integer.valueOf(size));
                    size++;
                }
                this.f49052h.add(mKVar);
            }
        }
    }

    /* renamed from: a */
    public void m25238a(ComponentCallbacksC4668fJ fJVar) {
        if (fJVar.f13572B) {
            fJVar.f13572B = false;
            if (fJVar.f13603k) {
                return;
            }
            if (!this.f49048d.contains(fJVar)) {
                synchronized (this.f49048d) {
                    this.f49048d.add(fJVar);
                }
                fJVar.f13603k = true;
                if (fJVar.f13575E && fJVar.f13576F) {
                    this.f49060p = true;
                    return;
                }
                return;
            }
            throw new IllegalStateException("Fragment already added: " + fJVar);
        }
    }

    /* renamed from: a */
    public void m25232a(ComponentCallbacksC4668fJ fJVar, boolean z) {
        m25208c(fJVar);
        if (fJVar.f13572B) {
            return;
        }
        if (!this.f49048d.contains(fJVar)) {
            synchronized (this.f49048d) {
                this.f49048d.add(fJVar);
            }
            fJVar.f13603k = true;
            fJVar.f13604l = false;
            if (fJVar.f13579I == null) {
                fJVar.f13585O = false;
            }
            if (fJVar.f13575E && fJVar.f13576F) {
                this.f49060p = true;
            }
            if (z) {
                m25237a(fJVar, this.f49055k, 0, 0, false);
                return;
            }
            return;
        }
        throw new IllegalStateException("Fragment already added: " + fJVar);
    }

    /* renamed from: a */
    public final void m25231a(i<u0> iVar) {
        int i = this.f49055k;
        if (i >= 1) {
            int min = Math.min(i, 3);
            int size = this.f49048d.size();
            for (int i2 = 0; i2 < size; i2++) {
                ComponentCallbacksC4668fJ fJVar = (ComponentCallbacksC4668fJ) this.f49048d.get(i2);
                if (fJVar.f13593a < min) {
                    m25237a(fJVar, min, fJVar.m55145j(), fJVar.m55144k(), false);
                    if (fJVar.f13579I != null && !fJVar.f13571A && fJVar.f13584N) {
                        iVar.add(fJVar);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0027, code lost:
        return;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m25230a(com.AbstractC8093mJ r2, boolean r3) {
        /*
            r1 = this;
            if (r3 != 0) goto L5
            r1.m25198e()
        L5:
            monitor-enter(r1)
            boolean r0 = r1.f49063s     // Catch: java.lang.Throwable -> L30
            if (r0 != 0) goto L24
            com.rz r0 = r1.f49056l     // Catch: java.lang.Throwable -> L30
            if (r0 != 0) goto Lf
            goto L24
        Lf:
            java.util.ArrayList<arm.z0$i> r3 = r1.f49045a     // Catch: java.lang.Throwable -> L30
            if (r3 != 0) goto L1a
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L30
            r3.<init>()     // Catch: java.lang.Throwable -> L30
            r1.f49045a = r3     // Catch: java.lang.Throwable -> L30
        L1a:
            java.util.ArrayList<arm.z0$i> r3 = r1.f49045a     // Catch: java.lang.Throwable -> L30
            r3.add(r2)     // Catch: java.lang.Throwable -> L30
            r1.m25178r()     // Catch: java.lang.Throwable -> L30
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L30
            return
        L24:
            if (r3 == 0) goto L28
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L30
            return
        L28:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L30
            java.lang.String r3 = "Activity has been destroyed"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L30
            throw r2     // Catch: java.lang.Throwable -> L30
        L30:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L30
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.LayoutInflater$Factory2C15815tp.m25230a(com.mJ, boolean):void");
    }

    /* renamed from: a */
    public void m25228a(C8094mK mKVar, boolean z, boolean z2, boolean z3) {
        if (z) {
            mKVar.m43453b(z3);
        } else {
            mKVar.m43463a();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(mKVar);
        arrayList2.add(Boolean.valueOf(z));
        if (z2) {
            C7702iv.m44042a((z0) this, (ArrayList<r0>) arrayList, (ArrayList<Boolean>) arrayList2, 0, 1, true);
        }
        if (z3) {
            m25249a(this.f49055k, true);
        }
        SparseArray<u0> sparseArray = this.f49049e;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                ComponentCallbacksC4668fJ valueAt = this.f49049e.valueAt(i);
                if (valueAt != null && valueAt.f13579I != null && valueAt.f13584N && mKVar.m43455b(valueAt.f13617y)) {
                    float f = valueAt.f13586P;
                    if (f > 0.0f) {
                        valueAt.f13579I.setAlpha(f);
                    }
                    if (z3) {
                        valueAt.f13586P = 0.0f;
                    } else {
                        valueAt.f13586P = -1.0f;
                        valueAt.f13584N = false;
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public ComponentCallbacksC4668fJ m25220b(int i) {
        for (int size = this.f49048d.size() - 1; size >= 0; size--) {
            ComponentCallbacksC4668fJ fJVar = this.f49048d.get(size);
            if (fJVar != null && fJVar.f13616x == i) {
                return fJVar;
            }
        }
        SparseArray<u0> sparseArray = this.f49049e;
        if (sparseArray == null) {
            return null;
        }
        for (int size2 = sparseArray.size() - 1; size2 >= 0; size2--) {
            ComponentCallbacksC4668fJ valueAt = this.f49049e.valueAt(size2);
            if (valueAt != null && valueAt.f13616x == i) {
                return valueAt;
            }
        }
        return null;
    }

    /* renamed from: b */
    public void m25217b(ComponentCallbacksC4668fJ fJVar) {
        if (!fJVar.f13572B) {
            fJVar.f13572B = true;
            if (fJVar.f13603k) {
                synchronized (this.f49048d) {
                    this.f49048d.remove(fJVar);
                }
                if (fJVar.f13575E && fJVar.f13576F) {
                    this.f49060p = true;
                }
                fJVar.f13603k = false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m25215b(com.ComponentCallbacksC4668fJ r3, android.os.Bundle r4, boolean r5) {
        /*
            r2 = this;
            com.fJ r0 = r2.f49058n
            if (r0 == 0) goto Le
            com.tp r0 = r0.f13610r
            boolean r1 = r0 instanceof com.LayoutInflater$Factory2C15815tp
            if (r1 == 0) goto Le
            r1 = 1
            r0.m25215b(r3, r4, r1)
        Le:
            java.util.concurrent.CopyOnWriteArrayList<arm.z0$g> r3 = r2.f49054j
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L29
            java.lang.Object r4 = r3.next()
            com.tm r4 = (com.C13452tm) r4
            if (r5 == 0) goto L27
            boolean r4 = r4.f47035a
            if (r4 != 0) goto L27
            goto L14
        L27:
            r3 = 0
            throw r3
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.LayoutInflater$Factory2C15815tp.m25215b(com.fJ, android.os.Bundle, boolean):void");
    }

    @Override // com.AbstractC11483sJ
    /* renamed from: b */
    public boolean mo25221b() {
        return this.f49061q || this.f49062r;
    }

    /* renamed from: c */
    public void m25209c(int i) {
        synchronized (this) {
            this.f49052h.set(i, null);
            if (this.f49053i == null) {
                this.f49053i = new ArrayList<>();
            }
            this.f49053i.add(Integer.valueOf(i));
        }
    }

    /* renamed from: c */
    public void m25208c(ComponentCallbacksC4668fJ fJVar) {
        if (fJVar.f13597e < 0) {
            int i = this.f49047c;
            this.f49047c = i + 1;
            fJVar.m55166a(i, this.f49058n);
            if (this.f49049e == null) {
                this.f49049e = new SparseArray<>();
            }
            this.f49049e.put(fJVar.f13597e, fJVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m25206c(com.ComponentCallbacksC4668fJ r3, boolean r4) {
        /*
            r2 = this;
            com.fJ r0 = r2.f49058n
            if (r0 == 0) goto Le
            com.tp r0 = r0.f13610r
            boolean r1 = r0 instanceof com.LayoutInflater$Factory2C15815tp
            if (r1 == 0) goto Le
            r1 = 1
            r0.m25206c(r3, r1)
        Le:
            java.util.concurrent.CopyOnWriteArrayList<arm.z0$g> r3 = r2.f49054j
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L29
            java.lang.Object r0 = r3.next()
            com.tm r0 = (com.C13452tm) r0
            if (r4 == 0) goto L27
            boolean r0 = r0.f47035a
            if (r0 != 0) goto L27
            goto L14
        L27:
            r3 = 0
            throw r3
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.LayoutInflater$Factory2C15815tp.m25206c(com.fJ, boolean):void");
    }

    /* renamed from: c */
    public final void m25205c(ArrayList<r0> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList != null && !arrayList.isEmpty()) {
            if (arrayList2 == null || arrayList.size() != arrayList2.size()) {
                throw new IllegalStateException("Internal error with the back stack records");
            }
            m25224a(arrayList, arrayList2);
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i < size) {
                if (!arrayList.get(i).f26329s) {
                    if (i2 != i) {
                        m25223a(arrayList, arrayList2, i2, i);
                    }
                    i2 = i + 1;
                    if (arrayList2.get(i).booleanValue()) {
                        while (i2 < size && arrayList2.get(i2).booleanValue() && !arrayList.get(i2).f26329s) {
                            i2++;
                        }
                    }
                    m25223a(arrayList, arrayList2, i, i2);
                    i = i2 - 1;
                }
                i++;
            }
            if (i2 != size) {
                m25223a(arrayList, arrayList2, i2, size);
            }
        }
    }

    /* renamed from: d */
    public final void m25203d() {
        SparseArray<u0> sparseArray = this.f49049e;
        if (sparseArray != null) {
            for (int size = sparseArray.size() - 1; size >= 0; size--) {
                if (this.f49049e.valueAt(size) == null) {
                    SparseArray<u0> sparseArray2 = this.f49049e;
                    sparseArray2.delete(sparseArray2.keyAt(size));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m25199d(com.ComponentCallbacksC4668fJ r3, boolean r4) {
        /*
            r2 = this;
            com.fJ r0 = r2.f49058n
            if (r0 == 0) goto Le
            com.tp r0 = r0.f13610r
            boolean r1 = r0 instanceof com.LayoutInflater$Factory2C15815tp
            if (r1 == 0) goto Le
            r1 = 1
            r0.m25199d(r3, r1)
        Le:
            java.util.concurrent.CopyOnWriteArrayList<arm.z0$g> r3 = r2.f49054j
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L29
            java.lang.Object r0 = r3.next()
            com.tm r0 = (com.C13452tm) r0
            if (r4 == 0) goto L27
            boolean r0 = r0.f47035a
            if (r0 != 0) goto L27
            goto L14
        L27:
            r3 = 0
            throw r3
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.LayoutInflater$Factory2C15815tp.m25199d(com.fJ, boolean):void");
    }

    /* renamed from: e */
    public final void m25198e() {
        if (mo25221b()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    /* renamed from: e */
    public void m25197e(ComponentCallbacksC4668fJ fJVar) {
        boolean z = !fJVar.m55138q();
        if (!fJVar.f13572B || z) {
            synchronized (this.f49048d) {
                this.f49048d.remove(fJVar);
            }
            if (fJVar.f13575E && fJVar.f13576F) {
                this.f49060p = true;
            }
            fJVar.f13603k = false;
            fJVar.f13604l = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m25196e(com.ComponentCallbacksC4668fJ r3, boolean r4) {
        /*
            r2 = this;
            com.fJ r0 = r2.f49058n
            if (r0 == 0) goto Le
            com.tp r0 = r0.f13610r
            boolean r1 = r0 instanceof com.LayoutInflater$Factory2C15815tp
            if (r1 == 0) goto Le
            r1 = 1
            r0.m25196e(r3, r1)
        Le:
            java.util.concurrent.CopyOnWriteArrayList<arm.z0$g> r3 = r2.f49054j
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L29
            java.lang.Object r0 = r3.next()
            com.tm r0 = (com.C13452tm) r0
            if (r4 == 0) goto L27
            boolean r0 = r0.f47035a
            if (r0 != 0) goto L27
            goto L14
        L27:
            r3 = 0
            throw r3
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.LayoutInflater$Factory2C15815tp.m25196e(com.fJ, boolean):void");
    }

    /* renamed from: f */
    public final void m25195f() {
        this.f49046b = false;
        this.f49066v.clear();
        this.f49065u.clear();
    }

    /* renamed from: f */
    public void m25194f(ComponentCallbacksC4668fJ fJVar) {
        if (fJVar.f13580J != null) {
            SparseArray<Parcelable> sparseArray = this.f49069y;
            if (sparseArray == null) {
                this.f49069y = new SparseArray<>();
            } else {
                sparseArray.clear();
            }
            fJVar.f13580J.saveHierarchyState(this.f49069y);
            if (this.f49069y.size() > 0) {
                fJVar.f13595c = this.f49069y;
                this.f49069y = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m25193f(com.ComponentCallbacksC4668fJ r3, boolean r4) {
        /*
            r2 = this;
            com.fJ r0 = r2.f49058n
            if (r0 == 0) goto Le
            com.tp r0 = r0.f13610r
            boolean r1 = r0 instanceof com.LayoutInflater$Factory2C15815tp
            if (r1 == 0) goto Le
            r1 = 1
            r0.m25193f(r3, r1)
        Le:
            java.util.concurrent.CopyOnWriteArrayList<arm.z0$g> r3 = r2.f49054j
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L29
            java.lang.Object r0 = r3.next()
            com.tm r0 = (com.C13452tm) r0
            if (r4 == 0) goto L27
            boolean r0 = r0.f47035a
            if (r0 != 0) goto L27
            goto L14
        L27:
            r3 = 0
            throw r3
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.LayoutInflater$Factory2C15815tp.m25193f(com.fJ, boolean):void");
    }

    /* renamed from: g */
    public void m25192g() {
        this.f49061q = false;
        this.f49062r = false;
        m25251a(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m25190g(com.ComponentCallbacksC4668fJ r3, boolean r4) {
        /*
            r2 = this;
            com.fJ r0 = r2.f49058n
            if (r0 == 0) goto Le
            com.tp r0 = r0.f13610r
            boolean r1 = r0 instanceof com.LayoutInflater$Factory2C15815tp
            if (r1 == 0) goto Le
            r1 = 1
            r0.m25190g(r3, r1)
        Le:
            java.util.concurrent.CopyOnWriteArrayList<arm.z0$g> r3 = r2.f49054j
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L29
            java.lang.Object r0 = r3.next()
            com.tm r0 = (com.C13452tm) r0
            if (r4 == 0) goto L27
            boolean r0 = r0.f47035a
            if (r0 != 0) goto L27
            goto L14
        L27:
            r3 = 0
            throw r3
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.LayoutInflater$Factory2C15815tp.m25190g(com.fJ, boolean):void");
    }

    /* renamed from: h */
    public void m25189h() {
        this.f49061q = false;
        this.f49062r = false;
        m25251a(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m25188h(com.ComponentCallbacksC4668fJ r3, boolean r4) {
        /*
            r2 = this;
            com.fJ r0 = r2.f49058n
            if (r0 == 0) goto Le
            com.tp r0 = r0.f13610r
            boolean r1 = r0 instanceof com.LayoutInflater$Factory2C15815tp
            if (r1 == 0) goto Le
            r1 = 1
            r0.m25188h(r3, r1)
        Le:
            java.util.concurrent.CopyOnWriteArrayList<arm.z0$g> r3 = r2.f49054j
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L29
            java.lang.Object r0 = r3.next()
            com.tm r0 = (com.C13452tm) r0
            if (r4 == 0) goto L27
            boolean r0 = r0.f47035a
            if (r0 != 0) goto L27
            goto L14
        L27:
            r3 = 0
            throw r3
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.LayoutInflater$Factory2C15815tp.m25188h(com.fJ, boolean):void");
    }

    /* renamed from: i */
    public void m25187i() {
        this.f49063s = true;
        m25183m();
        m25251a(0);
        this.f49056l = null;
        this.f49057m = null;
        this.f49058n = null;
    }

    /* renamed from: j */
    public void m25186j() {
        for (int i = 0; i < this.f49048d.size(); i++) {
            ComponentCallbacksC4668fJ fJVar = this.f49048d.get(i);
            if (fJVar != null) {
                fJVar.f13577G = true;
                LayoutInflater$Factory2C15815tp tpVar = fJVar.f13612t;
                if (tpVar != null) {
                    tpVar.m25186j();
                }
            }
        }
    }

    /* renamed from: k */
    public void m25185k() {
        this.f49061q = false;
        this.f49062r = false;
        m25251a(4);
    }

    /* renamed from: l */
    public void m25184l() {
        this.f49061q = false;
        this.f49062r = false;
        m25251a(3);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: m */
    public boolean m25183m() {
        m25204c(true);
        boolean z = false;
        while (m25212b(this.f49065u, this.f49066v)) {
            this.f49046b = true;
            try {
                m25205c(this.f49065u, this.f49066v);
                m25195f();
                z = true;
            } catch (Throwable th) {
                m25195f();
                throw th;
            }
        }
        if (this.f49064t) {
            this.f49064t = false;
            m25177s();
        }
        m25203d();
        return z;
    }

    /* renamed from: n */
    public final void m25182n() {
        if (this.f49070z != null) {
            while (!this.f49070z.isEmpty()) {
                this.f49070z.remove(0).m26124a();
            }
        }
    }

    /* renamed from: o */
    public void m25181o() {
        LayoutInflater$Factory2C15815tp tpVar;
        this.f49043A = null;
        this.f49061q = false;
        this.f49062r = false;
        int size = this.f49048d.size();
        for (int i = 0; i < size; i++) {
            ComponentCallbacksC4668fJ fJVar = this.f49048d.get(i);
            if (!(fJVar == null || (tpVar = fJVar.f13612t) == null)) {
                tpVar.m25181o();
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, XHTML.ATTR.CLASS);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C13453tn.f47036a);
        int i = 0;
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(0);
        }
        String str2 = attributeValue;
        int resourceId = obtainStyledAttributes.getResourceId(1, -1);
        String string = obtainStyledAttributes.getString(2);
        obtainStyledAttributes.recycle();
        if (!ComponentCallbacksC4668fJ.m55164a(this.f49056l.f39228b, str2)) {
            return null;
        }
        if (view != null) {
            i = view.getId();
        }
        if (i == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + str2);
        }
        ComponentCallbacksC4668fJ b = resourceId != -1 ? m25220b(resourceId) : null;
        if (b == null && string != null) {
            b = mo25226a(string);
        }
        if (b == null && i != -1) {
            b = m25220b(i);
        }
        if (b == null) {
            b = this.f49057m.mo34204a(context, str2, null);
            b.f13605m = true;
            b.f13616x = resourceId != 0 ? resourceId : i;
            b.f13617y = i;
            b.f13618z = string;
            b.f13606n = true;
            b.f13610r = this;
            AbstractC11472rz rzVar = this.f49056l;
            b.f13611s = rzVar;
            Context context2 = rzVar.f39228b;
            b.m55161a(attributeSet, b.f13594b);
            m25232a(b, true);
        } else if (!b.f13606n) {
            b.f13606n = true;
            AbstractC11472rz rzVar2 = this.f49056l;
            b.f13611s = rzVar2;
            if (!b.f13574D) {
                Context context3 = rzVar2.f39228b;
                b.m55161a(attributeSet, b.f13594b);
            }
        } else {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(i) + " with another fragment for " + str2);
        }
        ComponentCallbacksC4668fJ fJVar = b;
        if (this.f49055k >= 1 || !fJVar.f13605m) {
            m25237a(fJVar, this.f49055k, 0, 0, false);
        } else {
            m25237a(fJVar, 1, 0, 0, false);
        }
        View view2 = fJVar.f13579I;
        if (view2 != null) {
            if (resourceId != 0) {
                view2.setId(resourceId);
            }
            if (fJVar.f13579I.getTag() == null) {
                fJVar.f13579I.setTag(string);
            }
            return fJVar.f13579I;
        }
        throw new IllegalStateException("Fragment " + str2 + " did not create a view.");
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    /* renamed from: p */
    public Parcelable m25180p() {
        C8516nC[] nCVarArr;
        int[] iArr;
        int size;
        Bundle bundle;
        m25182n();
        SparseArray<u0> sparseArray = this.f49049e;
        int size2 = sparseArray == null ? 0 : sparseArray.size();
        int i = 0;
        while (true) {
            nCVarArr = null;
            if (i >= size2) {
                break;
            }
            ComponentCallbacksC4668fJ fJVar = (ComponentCallbacksC4668fJ) this.f49049e.valueAt(i);
            if (fJVar != null) {
                if (fJVar.m55150e() != null) {
                    int n = fJVar.m55141n();
                    View e = fJVar.m55150e();
                    Animation animation = e.getAnimation();
                    if (animation != null) {
                        animation.cancel();
                        e.clearAnimation();
                    }
                    fJVar.m55159a((View) null);
                    m25237a(fJVar, n, 0, 0, false);
                } else if (fJVar.m55149f() != null) {
                    fJVar.m55149f().end();
                }
            }
            i++;
        }
        m25183m();
        this.f49061q = true;
        this.f49043A = null;
        SparseArray<u0> sparseArray2 = this.f49049e;
        if (sparseArray2 == null || sparseArray2.size() <= 0) {
            return null;
        }
        int size3 = this.f49049e.size();
        C4575ec[] ecVarArr = new C4575ec[size3];
        boolean z = false;
        for (int i2 = 0; i2 < size3; i2++) {
            ComponentCallbacksC4668fJ fJVar2 = (ComponentCallbacksC4668fJ) this.f49049e.valueAt(i2);
            if (fJVar2 != null) {
                if (fJVar2.f13597e >= 0) {
                    C4575ec ecVar = new C4575ec(fJVar2);
                    ecVarArr[i2] = ecVar;
                    if (fJVar2.f13593a <= 0 || ecVar.f13307k != null) {
                        ecVar.f13307k = fJVar2.f13594b;
                    } else {
                        if (this.f49068x == null) {
                            this.f49068x = new Bundle();
                        }
                        fJVar2.m55155b(this.f49068x);
                        m25200d(fJVar2, this.f49068x, false);
                        if (!this.f49068x.isEmpty()) {
                            bundle = this.f49068x;
                            this.f49068x = null;
                        } else {
                            bundle = null;
                        }
                        if (fJVar2.f13579I != null) {
                            m25194f(fJVar2);
                        }
                        if (fJVar2.f13595c != null) {
                            if (bundle == null) {
                                bundle = new Bundle();
                            }
                            bundle.putSparseParcelableArray("android:view_state", fJVar2.f13595c);
                        }
                        if (!fJVar2.f13582L) {
                            if (bundle == null) {
                                bundle = new Bundle();
                            }
                            bundle.putBoolean("android:user_visible_hint", fJVar2.f13582L);
                        }
                        ecVar.f13307k = bundle;
                        ComponentCallbacksC4668fJ fJVar3 = fJVar2.f13600h;
                        if (fJVar3 != null) {
                            if (fJVar3.f13597e >= 0) {
                                if (bundle == null) {
                                    ecVar.f13307k = new Bundle();
                                }
                                Bundle bundle2 = ecVar.f13307k;
                                ComponentCallbacksC4668fJ fJVar4 = fJVar2.f13600h;
                                int i3 = fJVar4.f13597e;
                                if (i3 >= 0) {
                                    bundle2.putInt("android:target_state", i3);
                                    int i4 = fJVar2.f13602j;
                                    if (i4 != 0) {
                                        ecVar.f13307k.putInt("android:target_req_state", i4);
                                    }
                                } else {
                                    m25227a(new IllegalStateException(C7565hQ.m44561a("Fragment ", fJVar4, " is not currently in the FragmentManager")));
                                    throw null;
                                }
                            } else {
                                m25227a(new IllegalStateException("Failure saving state: " + fJVar2 + " has target not in fragment manager: " + fJVar2.f13600h));
                                throw null;
                            }
                        }
                    }
                    z = true;
                } else {
                    m25227a(new IllegalStateException("Failure saving state: active " + fJVar2 + " has cleared index: " + fJVar2.f13597e));
                    throw null;
                }
            }
        }
        if (!z) {
            return null;
        }
        int size4 = this.f49048d.size();
        if (size4 > 0) {
            iArr = new int[size4];
            for (int i5 = 0; i5 < size4; i5++) {
                iArr[i5] = this.f49048d.get(i5).f13597e;
                if (iArr[i5] < 0) {
                    StringBuilder a = C7565hQ.m44562a("Failure saving state: active ");
                    a.append(this.f49048d.get(i5));
                    a.append(" has cleared index: ");
                    a.append(iArr[i5]);
                    m25227a(new IllegalStateException(a.toString()));
                    throw null;
                }
            }
        } else {
            iArr = null;
        }
        ArrayList<r0> arrayList = this.f49050f;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            nCVarArr = new C8516nC[size];
            for (int i6 = 0; i6 < size; i6++) {
                nCVarArr[i6] = new C8516nC(this.f49050f.get(i6));
            }
        }
        C4528di diVar = new C4528di();
        diVar.f13187a = ecVarArr;
        diVar.f13188b = iArr;
        diVar.f13189c = nCVarArr;
        ComponentCallbacksC4668fJ fJVar5 = this.f49059o;
        if (fJVar5 != null) {
            diVar.f13190d = fJVar5.f13597e;
        }
        diVar.f13191e = this.f49047c;
        m25179q();
        return diVar;
    }

    /* renamed from: q */
    public void m25179q() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        C4313cs csVar;
        if (this.f49049e != null) {
            arrayList3 = null;
            arrayList2 = null;
            arrayList = null;
            for (int i = 0; i < this.f49049e.size(); i++) {
                ComponentCallbacksC4668fJ valueAt = this.f49049e.valueAt(i);
                if (valueAt != null) {
                    if (valueAt.f13573C) {
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        arrayList3.add(valueAt);
                        ComponentCallbacksC4668fJ fJVar = valueAt.f13600h;
                        valueAt.f13601i = fJVar != null ? fJVar.f13597e : -1;
                    }
                    LayoutInflater$Factory2C15815tp tpVar = valueAt.f13612t;
                    if (tpVar != null) {
                        tpVar.m25179q();
                        csVar = valueAt.f13612t.f49043A;
                    } else {
                        csVar = valueAt.f13613u;
                    }
                    if (arrayList2 == null && csVar != null) {
                        arrayList2 = new ArrayList(this.f49049e.size());
                        for (int i2 = 0; i2 < i; i2++) {
                            arrayList2.add(null);
                        }
                    }
                    if (arrayList2 != null) {
                        arrayList2.add(csVar);
                    }
                    if (arrayList == null && valueAt.f13614v != null) {
                        arrayList = new ArrayList(this.f49049e.size());
                        for (int i3 = 0; i3 < i; i3++) {
                            arrayList.add(null);
                        }
                    }
                    if (arrayList != null) {
                        arrayList.add(valueAt.f13614v);
                    }
                }
            }
        } else {
            arrayList3 = null;
            arrayList2 = null;
            arrayList = null;
        }
        if (arrayList3 == null && arrayList2 == null && arrayList == null) {
            this.f49043A = null;
        } else {
            this.f49043A = new C4313cs(arrayList3, arrayList2, arrayList);
        }
    }

    /* renamed from: r */
    public void m25178r() {
        synchronized (this) {
            boolean z = false;
            boolean z2 = this.f49070z != null && !this.f49070z.isEmpty();
            if (this.f49045a != null && this.f49045a.size() == 1) {
                z = true;
            }
            if (z2 || z) {
                this.f49056l.f39229c.removeCallbacks(this.f49044B);
                this.f49056l.f39229c.post(this.f49044B);
            }
        }
    }

    /* renamed from: s */
    public void m25177s() {
        if (this.f49049e != null) {
            for (int i = 0; i < this.f49049e.size(); i++) {
                ComponentCallbacksC4668fJ fJVar = (ComponentCallbacksC4668fJ) this.f49049e.valueAt(i);
                if (fJVar != null && fJVar.f13581K) {
                    if (this.f49046b) {
                        this.f49064t = true;
                    } else {
                        fJVar.f13581K = false;
                        m25237a(fJVar, this.f49055k, 0, 0, false);
                    }
                }
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Object obj = this.f49058n;
        if (obj == null) {
            obj = this.f49056l;
        }
        C11458rl.m33502a(obj, sb);
        sb.append("}}");
        return sb.toString();
    }

    /* renamed from: a */
    public void m25246a(Configuration configuration) {
        for (int i = 0; i < this.f49048d.size(); i++) {
            ComponentCallbacksC4668fJ fJVar = this.f49048d.get(i);
            if (fJVar != null) {
                fJVar.f13577G = true;
                LayoutInflater$Factory2C15815tp tpVar = fJVar.f13612t;
                if (tpVar != null) {
                    tpVar.m25246a(configuration);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m25214b(com.ComponentCallbacksC4668fJ r3, boolean r4) {
        /*
            r2 = this;
            com.fJ r0 = r2.f49058n
            if (r0 == 0) goto Le
            com.tp r0 = r0.f13610r
            boolean r1 = r0 instanceof com.LayoutInflater$Factory2C15815tp
            if (r1 == 0) goto Le
            r1 = 1
            r0.m25214b(r3, r1)
        Le:
            java.util.concurrent.CopyOnWriteArrayList<arm.z0$g> r3 = r2.f49054j
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L29
            java.lang.Object r0 = r3.next()
            com.tm r0 = (com.C13452tm) r0
            if (r4 == 0) goto L27
            boolean r0 = r0.f47035a
            if (r0 != 0) goto L27
            goto L14
        L27:
            r3 = 0
            throw r3
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.LayoutInflater$Factory2C15815tp.m25214b(com.fJ, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m25207c(com.ComponentCallbacksC4668fJ r3, android.os.Bundle r4, boolean r5) {
        /*
            r2 = this;
            com.fJ r0 = r2.f49058n
            if (r0 == 0) goto Le
            com.tp r0 = r0.f13610r
            boolean r1 = r0 instanceof com.LayoutInflater$Factory2C15815tp
            if (r1 == 0) goto Le
            r1 = 1
            r0.m25207c(r3, r4, r1)
        Le:
            java.util.concurrent.CopyOnWriteArrayList<arm.z0$g> r3 = r2.f49054j
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L29
            java.lang.Object r4 = r3.next()
            com.tm r4 = (com.C13452tm) r4
            if (r5 == 0) goto L27
            boolean r4 = r4.f47035a
            if (r4 != 0) goto L27
            goto L14
        L27:
            r3 = 0
            throw r3
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.LayoutInflater$Factory2C15815tp.m25207c(com.fJ, android.os.Bundle, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m25200d(com.ComponentCallbacksC4668fJ r3, android.os.Bundle r4, boolean r5) {
        /*
            r2 = this;
            com.fJ r0 = r2.f49058n
            if (r0 == 0) goto Le
            com.tp r0 = r0.f13610r
            boolean r1 = r0 instanceof com.LayoutInflater$Factory2C15815tp
            if (r1 == 0) goto Le
            r1 = 1
            r0.m25200d(r3, r4, r1)
        Le:
            java.util.concurrent.CopyOnWriteArrayList<arm.z0$g> r3 = r2.f49054j
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L29
            java.lang.Object r4 = r3.next()
            com.tm r4 = (com.C13452tm) r4
            if (r5 == 0) goto L27
            boolean r4 = r4.f47035a
            if (r4 != 0) goto L27
            goto L14
        L27:
            r3 = 0
            throw r3
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.LayoutInflater$Factory2C15815tp.m25200d(com.fJ, android.os.Bundle, boolean):void");
    }

    /* renamed from: g */
    public void m25191g(ComponentCallbacksC4668fJ fJVar) {
        if (fJVar == null || (this.f49049e.get(fJVar.f13597e) == fJVar && (fJVar.f13611s == null || fJVar.f13610r == this))) {
            this.f49059o = fJVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fJVar + " is not an active fragment of FragmentManager " + this);
    }

    /* renamed from: a */
    public boolean m25242a(MenuItem menuItem) {
        LayoutInflater$Factory2C15815tp tpVar;
        if (this.f49055k < 1) {
            return false;
        }
        for (int i = 0; i < this.f49048d.size(); i++) {
            ComponentCallbacksC4668fJ fJVar = this.f49048d.get(i);
            if (fJVar != null) {
                if (!fJVar.f13571A && (tpVar = fJVar.f13612t) != null && tpVar.m25242a(menuItem)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m25216b(com.ComponentCallbacksC4668fJ r3, android.content.Context r4, boolean r5) {
        /*
            r2 = this;
            com.fJ r0 = r2.f49058n
            if (r0 == 0) goto Le
            com.tp r0 = r0.f13610r
            boolean r1 = r0 instanceof com.LayoutInflater$Factory2C15815tp
            if (r1 == 0) goto Le
            r1 = 1
            r0.m25216b(r3, r4, r1)
        Le:
            java.util.concurrent.CopyOnWriteArrayList<arm.z0$g> r3 = r2.f49054j
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L29
            java.lang.Object r4 = r3.next()
            com.tm r4 = (com.C13452tm) r4
            if (r5 == 0) goto L27
            boolean r4 = r4.f47035a
            if (r4 != 0) goto L27
            goto L14
        L27:
            r3 = 0
            throw r3
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.LayoutInflater$Factory2C15815tp.m25216b(com.fJ, android.content.Context, boolean):void");
    }

    /* renamed from: c */
    public final void m25204c(boolean z) {
        if (this.f49046b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        } else if (this.f49056l == null) {
            throw new IllegalStateException("Fragment host has been destroyed");
        } else if (Looper.myLooper() == this.f49056l.f39229c.getLooper()) {
            if (!z) {
                m25198e();
            }
            if (this.f49065u == null) {
                this.f49065u = new ArrayList<>();
                this.f49066v = new ArrayList<>();
            }
            this.f49046b = true;
            try {
                m25224a((ArrayList<r0>) null, (ArrayList<Boolean>) null);
            } finally {
                this.f49046b = false;
            }
        } else {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
    }

    /* renamed from: d */
    public void m25201d(ComponentCallbacksC4668fJ fJVar) {
        Animator animator;
        if (fJVar != null) {
            int i = this.f49055k;
            if (fJVar.f13604l) {
                i = fJVar.m55138q() ? Math.min(i, 1) : Math.min(i, 0);
            }
            m25237a(fJVar, i, fJVar.m55144k(), fJVar.m55143l(), false);
            View view = fJVar.f13579I;
            if (view != null) {
                ViewGroup viewGroup = fJVar.f13578H;
                ComponentCallbacksC4668fJ fJVar2 = null;
                if (viewGroup != null && view != null) {
                    int indexOf = this.f49048d.indexOf(fJVar);
                    while (true) {
                        indexOf--;
                        if (indexOf < 0) {
                            break;
                        }
                        ComponentCallbacksC4668fJ fJVar3 = (ComponentCallbacksC4668fJ) this.f49048d.get(indexOf);
                        if (fJVar3.f13578H == viewGroup && fJVar3.f13579I != null) {
                            fJVar2 = fJVar3;
                            break;
                        }
                    }
                }
                if (fJVar2 != null) {
                    View view2 = fJVar2.f13579I;
                    ViewGroup viewGroup2 = fJVar.f13578H;
                    int indexOfChild = viewGroup2.indexOfChild(view2);
                    int indexOfChild2 = viewGroup2.indexOfChild(fJVar.f13579I);
                    if (indexOfChild2 < indexOfChild) {
                        viewGroup2.removeViewAt(indexOfChild2);
                        viewGroup2.addView(fJVar.f13579I, indexOfChild);
                    }
                }
                if (fJVar.f13584N && fJVar.f13578H != null) {
                    float f = fJVar.f13586P;
                    if (f > 0.0f) {
                        fJVar.f13579I.setAlpha(f);
                    }
                    fJVar.f13586P = 0.0f;
                    fJVar.f13584N = false;
                    C13449tj a = m25236a(fJVar, fJVar.m55144k(), true, fJVar.m55143l());
                    if (a != null) {
                        m25241a(fJVar.f13579I, a);
                        Animation animation = a.f47027a;
                        if (animation != null) {
                            fJVar.f13579I.startAnimation(animation);
                        } else {
                            a.f47028b.setTarget(fJVar.f13579I);
                            a.f47028b.start();
                        }
                    }
                }
            }
            if (fJVar.f13585O) {
                if (fJVar.f13579I != null) {
                    C13449tj a2 = m25236a(fJVar, fJVar.m55144k(), !fJVar.f13571A, fJVar.m55143l());
                    if (a2 == null || (animator = a2.f47028b) == null) {
                        if (a2 != null) {
                            m25241a(fJVar.f13579I, a2);
                            fJVar.f13579I.startAnimation(a2.f47027a);
                            a2.f47027a.start();
                        }
                        fJVar.f13579I.setVisibility((!fJVar.f13571A || fJVar.m55139p()) ? 0 : 8);
                        if (fJVar.m55139p()) {
                            fJVar.m55157a(false);
                        }
                    } else {
                        animator.setTarget(fJVar.f13579I);
                        if (!fJVar.f13571A) {
                            fJVar.f13579I.setVisibility(0);
                        } else if (fJVar.m55139p()) {
                            fJVar.m55157a(false);
                        } else {
                            ViewGroup viewGroup3 = fJVar.f13578H;
                            View view3 = fJVar.f13579I;
                            viewGroup3.startViewTransition(view3);
                            a2.f47028b.addListener(new C3540bk(this, viewGroup3, view3, fJVar));
                        }
                        m25241a(fJVar.f13579I, a2);
                        a2.f47028b.start();
                    }
                }
                if (fJVar.f13603k && fJVar.f13575E && fJVar.f13576F) {
                    this.f49060p = true;
                }
                fJVar.f13585O = false;
            }
        }
    }

    /* renamed from: a */
    public boolean m25243a(Menu menu, MenuInflater menuInflater) {
        LayoutInflater$Factory2C15815tp tpVar;
        if (this.f49055k < 1) {
            return false;
        }
        ArrayList<u0> arrayList = null;
        boolean z = false;
        for (int i = 0; i < this.f49048d.size(); i++) {
            ComponentCallbacksC4668fJ fJVar = this.f49048d.get(i);
            if (fJVar != null) {
                if ((fJVar.f13571A || (tpVar = fJVar.f13612t) == null) ? false : tpVar.m25243a(menu, menuInflater) | false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(fJVar);
                    z = true;
                }
            }
        }
        if (this.f49051g != null) {
            for (int i2 = 0; i2 < this.f49051g.size(); i2++) {
                ComponentCallbacksC4668fJ fJVar2 = this.f49051g.get(i2);
                if ((arrayList == null || !arrayList.contains(fJVar2)) && fJVar2 == null) {
                    throw null;
                }
            }
        }
        this.f49051g = arrayList;
        return z;
    }

    /* renamed from: b */
    public boolean m25218b(MenuItem menuItem) {
        LayoutInflater$Factory2C15815tp tpVar;
        if (this.f49055k < 1) {
            return false;
        }
        for (int i = 0; i < this.f49048d.size(); i++) {
            ComponentCallbacksC4668fJ fJVar = this.f49048d.get(i);
            if (fJVar != null) {
                if (!fJVar.f13571A && (tpVar = fJVar.f13612t) != null && tpVar.m25218b(menuItem)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.AbstractC11483sJ
    /* renamed from: c */
    public boolean mo25210c() {
        boolean z;
        int size;
        LayoutInflater$Factory2C15815tp tpVar;
        m25198e();
        m25183m();
        m25204c(true);
        ComponentCallbacksC4668fJ fJVar = this.f49059o;
        if (fJVar != null && (tpVar = fJVar.f13612t) != null && tpVar.mo25210c()) {
            return true;
        }
        ArrayList<r0> arrayList = this.f49065u;
        ArrayList<Boolean> arrayList2 = this.f49066v;
        ArrayList<r0> arrayList3 = this.f49050f;
        if (arrayList3 != null && (size = arrayList3.size() - 1) >= 0) {
            arrayList.add(this.f49050f.remove(size));
            arrayList2.add(true);
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.f49046b = true;
            try {
                m25205c(this.f49065u, this.f49066v);
            } finally {
                m25195f();
            }
        }
        if (this.f49064t) {
            this.f49064t = false;
            m25177s();
        }
        m25203d();
        return z;
    }

    /* renamed from: b */
    public void m25211b(boolean z) {
        LayoutInflater$Factory2C15815tp tpVar;
        int size = this.f49048d.size();
        while (true) {
            size--;
            if (size >= 0) {
                ComponentCallbacksC4668fJ fJVar = this.f49048d.get(size);
                if (!(fJVar == null || (tpVar = fJVar.f13612t) == null)) {
                    tpVar.m25211b(z);
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public boolean m25219b(Menu menu) {
        LayoutInflater$Factory2C15815tp tpVar;
        if (this.f49055k < 1) {
            return false;
        }
        boolean z = false;
        for (int i = 0; i < this.f49048d.size(); i++) {
            ComponentCallbacksC4668fJ fJVar = this.f49048d.get(i);
            if (fJVar != null) {
                if ((fJVar.f13571A || (tpVar = fJVar.f13612t) == null) ? false : tpVar.m25219b(menu) | false) {
                    z = true;
                }
            }
        }
        return z;
    }

    /* renamed from: a */
    public void m25222a(boolean z) {
        LayoutInflater$Factory2C15815tp tpVar;
        int size = this.f49048d.size();
        while (true) {
            size--;
            if (size >= 0) {
                ComponentCallbacksC4668fJ fJVar = this.f49048d.get(size);
                if (!(fJVar == null || (tpVar = fJVar.f13612t) == null)) {
                    tpVar.m25222a(z);
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public ComponentCallbacksC4668fJ m25213b(String str) {
        SparseArray<u0> sparseArray = this.f49049e;
        if (sparseArray != null && str != null) {
            int size = sparseArray.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                ComponentCallbacksC4668fJ valueAt = this.f49049e.valueAt(size);
                if (valueAt != null) {
                    if (!str.equals(valueAt.f13598f)) {
                        LayoutInflater$Factory2C15815tp tpVar = valueAt.f13612t;
                        valueAt = tpVar != null ? tpVar.m25213b(str) : null;
                    }
                    if (valueAt != null) {
                        return valueAt;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m25234a(com.ComponentCallbacksC4668fJ r3, android.os.Bundle r4, boolean r5) {
        /*
            r2 = this;
            com.fJ r0 = r2.f49058n
            if (r0 == 0) goto Le
            com.tp r0 = r0.f13610r
            boolean r1 = r0 instanceof com.LayoutInflater$Factory2C15815tp
            if (r1 == 0) goto Le
            r1 = 1
            r0.m25234a(r3, r4, r1)
        Le:
            java.util.concurrent.CopyOnWriteArrayList<arm.z0$g> r3 = r2.f49054j
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L29
            java.lang.Object r4 = r3.next()
            com.tm r4 = (com.C13452tm) r4
            if (r5 == 0) goto L27
            boolean r4 = r4.f47035a
            if (r4 != 0) goto L27
            goto L14
        L27:
            r3 = 0
            throw r3
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.LayoutInflater$Factory2C15815tp.m25234a(com.fJ, android.os.Bundle, boolean):void");
    }

    /* renamed from: b */
    public final boolean m25212b(ArrayList<r0> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this) {
            if (!(this.f49045a == null || this.f49045a.size() == 0)) {
                int size = this.f49045a.size();
                boolean z = false;
                for (int i = 0; i < size; i++) {
                    z |= this.f49045a.get(i).mo43457a(arrayList, arrayList2);
                }
                this.f49045a.clear();
                this.f49056l.f39229c.removeCallbacks(this.f49044B);
                return z;
            }
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m25235a(com.ComponentCallbacksC4668fJ r3, android.content.Context r4, boolean r5) {
        /*
            r2 = this;
            com.fJ r0 = r2.f49058n
            if (r0 == 0) goto Le
            com.tp r0 = r0.f13610r
            boolean r1 = r0 instanceof com.LayoutInflater$Factory2C15815tp
            if (r1 == 0) goto Le
            r1 = 1
            r0.m25235a(r3, r4, r1)
        Le:
            java.util.concurrent.CopyOnWriteArrayList<arm.z0$g> r3 = r2.f49054j
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L29
            java.lang.Object r4 = r3.next()
            com.tm r4 = (com.C13452tm) r4
            if (r5 == 0) goto L27
            boolean r4 = r4.f47035a
            if (r4 != 0) goto L27
            goto L14
        L27:
            r3 = 0
            throw r3
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.LayoutInflater$Factory2C15815tp.m25235a(com.fJ, android.content.Context, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m25233a(com.ComponentCallbacksC4668fJ r3, android.view.View r4, android.os.Bundle r5, boolean r6) {
        /*
            r2 = this;
            com.fJ r0 = r2.f49058n
            if (r0 == 0) goto Le
            com.tp r0 = r0.f13610r
            boolean r1 = r0 instanceof com.LayoutInflater$Factory2C15815tp
            if (r1 == 0) goto Le
            r1 = 1
            r0.m25233a(r3, r4, r5, r1)
        Le:
            java.util.concurrent.CopyOnWriteArrayList<arm.z0$g> r3 = r2.f49054j
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L29
            java.lang.Object r4 = r3.next()
            com.tm r4 = (com.C13452tm) r4
            if (r6 == 0) goto L27
            boolean r4 = r4.f47035a
            if (r4 != 0) goto L27
            goto L14
        L27:
            r3 = 0
            throw r3
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.LayoutInflater$Factory2C15815tp.m25233a(com.fJ, android.view.View, android.os.Bundle, boolean):void");
    }

    /* renamed from: a */
    public void m25244a(Menu menu) {
        LayoutInflater$Factory2C15815tp tpVar;
        if (this.f49055k >= 1) {
            for (int i = 0; i < this.f49048d.size(); i++) {
                ComponentCallbacksC4668fJ fJVar = this.f49048d.get(i);
                if (!(fJVar == null || fJVar.f13571A || (tpVar = fJVar.f13612t) == null)) {
                    tpVar.m25244a(menu);
                }
            }
        }
    }

    @Override // com.AbstractC11483sJ
    /* renamed from: a */
    public void mo25225a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        int size3;
        int size4;
        int size5;
        String a = C7565hQ.m44560a(str, "    ");
        SparseArray<u0> sparseArray = this.f49049e;
        if (sparseArray != null && (size5 = sparseArray.size()) > 0) {
            printWriter.print(str);
            printWriter.print("Active Fragments in ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(C16737c.f52579I);
            for (int i = 0; i < size5; i++) {
                ComponentCallbacksC4668fJ valueAt = this.f49049e.valueAt(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(valueAt);
                if (valueAt != null) {
                    printWriter.print(a);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(valueAt.f13616x));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(valueAt.f13617y));
                    printWriter.print(" mTag=");
                    printWriter.println(valueAt.f13618z);
                    printWriter.print(a);
                    printWriter.print("mState=");
                    printWriter.print(valueAt.f13593a);
                    printWriter.print(" mIndex=");
                    printWriter.print(valueAt.f13597e);
                    printWriter.print(" mWho=");
                    printWriter.print(valueAt.f13598f);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(valueAt.f13609q);
                    printWriter.print(a);
                    printWriter.print("mAdded=");
                    printWriter.print(valueAt.f13603k);
                    printWriter.print(" mRemoving=");
                    printWriter.print(valueAt.f13604l);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(valueAt.f13605m);
                    printWriter.print(" mInLayout=");
                    printWriter.println(valueAt.f13606n);
                    printWriter.print(a);
                    printWriter.print("mHidden=");
                    printWriter.print(valueAt.f13571A);
                    printWriter.print(" mDetached=");
                    printWriter.print(valueAt.f13572B);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(valueAt.f13576F);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(a);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(valueAt.f13573C);
                    printWriter.print(" mRetaining=");
                    printWriter.print(valueAt.f13574D);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(valueAt.f13582L);
                    if (valueAt.f13610r != null) {
                        printWriter.print(a);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(valueAt.f13610r);
                    }
                    if (valueAt.f13611s != null) {
                        printWriter.print(a);
                        printWriter.print("mHost=");
                        printWriter.println(valueAt.f13611s);
                    }
                    if (valueAt.f13615w != null) {
                        printWriter.print(a);
                        printWriter.print("mParentFragment=");
                        printWriter.println(valueAt.f13615w);
                    }
                    if (valueAt.f13599g != null) {
                        printWriter.print(a);
                        printWriter.print("mArguments=");
                        printWriter.println(valueAt.f13599g);
                    }
                    if (valueAt.f13594b != null) {
                        printWriter.print(a);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(valueAt.f13594b);
                    }
                    if (valueAt.f13595c != null) {
                        printWriter.print(a);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(valueAt.f13595c);
                    }
                    if (valueAt.f13600h != null) {
                        printWriter.print(a);
                        printWriter.print("mTarget=");
                        printWriter.print(valueAt.f13600h);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(valueAt.f13602j);
                    }
                    if (valueAt.m55145j() != 0) {
                        printWriter.print(a);
                        printWriter.print("mNextAnim=");
                        printWriter.println(valueAt.m55145j());
                    }
                    if (valueAt.f13578H != null) {
                        printWriter.print(a);
                        printWriter.print("mContainer=");
                        printWriter.println(valueAt.f13578H);
                    }
                    if (valueAt.f13579I != null) {
                        printWriter.print(a);
                        printWriter.print("mView=");
                        printWriter.println(valueAt.f13579I);
                    }
                    if (valueAt.f13580J != null) {
                        printWriter.print(a);
                        printWriter.print("mInnerView=");
                        printWriter.println(valueAt.f13579I);
                    }
                    if (valueAt.m55150e() != null) {
                        printWriter.print(a);
                        printWriter.print("mAnimatingAway=");
                        printWriter.println(valueAt.m55150e());
                        printWriter.print(a);
                        printWriter.print("mStateAfterAnimating=");
                        printWriter.println(valueAt.m55141n());
                    }
                    if (valueAt.m55148g() != null) {
                        AbstractC8077lu.m43472a(valueAt).mo43258a(a, fileDescriptor, printWriter, strArr);
                    }
                    if (valueAt.f13612t != null) {
                        printWriter.print(a);
                        printWriter.println("Child " + valueAt.f13612t + C16737c.f52579I);
                        valueAt.f13612t.mo25225a(C7565hQ.m44560a(a, ConstantUtils.PLACEHOLDER_STR_TWO), fileDescriptor, printWriter, strArr);
                    }
                }
            }
        }
        int size6 = this.f49048d.size();
        if (size6 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i2 = 0; i2 < size6; i2++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(this.f49048d.get(i2).toString());
            }
        }
        ArrayList<u0> arrayList = this.f49051g;
        if (arrayList != null && (size4 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i3 = 0; i3 < size4; i3++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(this.f49051g.get(i3).toString());
            }
        }
        ArrayList<r0> arrayList2 = this.f49050f;
        if (arrayList2 != null && (size3 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i4 = 0; i4 < size3; i4++) {
                C8094mK mKVar = this.f49050f.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(mKVar.toString());
                mKVar.m43459a(a, printWriter, true);
            }
        }
        synchronized (this) {
            if (this.f49052h != null && (size2 = this.f49052h.size()) > 0) {
                printWriter.print(str);
                printWriter.println("Back Stack Indices:");
                for (int i5 = 0; i5 < size2; i5++) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i5);
                    printWriter.print(": ");
                    printWriter.println((C8094mK) this.f49052h.get(i5));
                }
            }
            if (this.f49053i != null && this.f49053i.size() > 0) {
                printWriter.print(str);
                printWriter.print("mAvailBackStackIndices: ");
                printWriter.println(Arrays.toString(this.f49053i.toArray()));
            }
        }
        ArrayList<z0.i> arrayList3 = this.f49045a;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Pending Actions:");
            for (int i6 = 0; i6 < size; i6++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println((AbstractC8093mJ) this.f49045a.get(i6));
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f49056l);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f49057m);
        if (this.f49058n != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f49058n);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f49055k);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f49061q);
        printWriter.print(" mStopped=");
        printWriter.print(this.f49062r);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f49063s);
        if (this.f49060p) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f49060p);
        }
    }

    /* renamed from: a */
    public final void m25223a(ArrayList<r0> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        int i3;
        int i4;
        int i5;
        boolean z;
        int i6;
        int i7;
        ArrayList<Boolean> arrayList3 = arrayList2;
        boolean z2 = arrayList.get(i).f26329s;
        ArrayList<u0> arrayList4 = this.f49067w;
        if (arrayList4 == null) {
            this.f49067w = new ArrayList<>();
        } else {
            arrayList4.clear();
        }
        this.f49067w.addAll(this.f49048d);
        ComponentCallbacksC4668fJ fJVar = this.f49059o;
        int i8 = i;
        boolean z3 = false;
        while (true) {
            int i9 = 1;
            if (i8 < i2) {
                C8094mK mKVar = arrayList.get(i8);
                int i10 = 3;
                if (!arrayList3.get(i8).booleanValue()) {
                    ArrayList<u0> arrayList5 = this.f49067w;
                    int i11 = 0;
                    while (i11 < mKVar.f26312b.size()) {
                        C8092mI mIVar = mKVar.f26312b.get(i11);
                        int i12 = mIVar.f26305a;
                        if (i12 != i9) {
                            if (i12 == 2) {
                                ComponentCallbacksC4668fJ fJVar2 = mIVar.f26306b;
                                int i13 = fJVar2.f13617y;
                                int size = arrayList5.size() - 1;
                                boolean z4 = false;
                                while (size >= 0) {
                                    ComponentCallbacksC4668fJ fJVar3 = (ComponentCallbacksC4668fJ) arrayList5.get(size);
                                    if (fJVar3.f13617y != i13) {
                                        i7 = i13;
                                    } else if (fJVar3 == fJVar2) {
                                        i7 = i13;
                                        z4 = true;
                                    } else {
                                        if (fJVar3 == fJVar) {
                                            i7 = i13;
                                            mKVar.f26312b.add(i11, new C8092mI(9, fJVar3));
                                            i11++;
                                            fJVar = null;
                                        } else {
                                            i7 = i13;
                                        }
                                        r0.a mIVar2 = new C8092mI(3, fJVar3);
                                        mIVar2.f26307c = mIVar.f26307c;
                                        mIVar2.f26309e = mIVar.f26309e;
                                        mIVar2.f26308d = mIVar.f26308d;
                                        mIVar2.f26310f = mIVar.f26310f;
                                        mKVar.f26312b.add(i11, mIVar2);
                                        arrayList5.remove(fJVar3);
                                        i11++;
                                    }
                                    size--;
                                    i13 = i7;
                                }
                                if (z4) {
                                    mKVar.f26312b.remove(i11);
                                    i11--;
                                } else {
                                    i6 = 1;
                                    mIVar.f26305a = 1;
                                    arrayList5.add(fJVar2);
                                    i11 += i6;
                                    i10 = 3;
                                    i9 = 1;
                                }
                            } else if (i12 == i10 || i12 == 6) {
                                arrayList5.remove(mIVar.f26306b);
                                ComponentCallbacksC4668fJ fJVar4 = mIVar.f26306b;
                                if (fJVar4 == fJVar) {
                                    mKVar.f26312b.add(i11, new C8092mI(9, fJVar4));
                                    i11++;
                                    fJVar = null;
                                }
                            } else if (i12 != 7) {
                                if (i12 == 8) {
                                    mKVar.f26312b.add(i11, new C8092mI(9, fJVar));
                                    i11++;
                                    fJVar = mIVar.f26306b;
                                }
                            }
                            i6 = 1;
                            i11 += i6;
                            i10 = 3;
                            i9 = 1;
                        }
                        i6 = 1;
                        arrayList5.add(mIVar.f26306b);
                        i11 += i6;
                        i10 = 3;
                        i9 = 1;
                    }
                } else {
                    ArrayList<u0> arrayList6 = this.f49067w;
                    for (int i14 = 0; i14 < mKVar.f26312b.size(); i14++) {
                        C8092mI mIVar3 = mKVar.f26312b.get(i14);
                        int i15 = mIVar3.f26305a;
                        if (i15 != 1) {
                            if (i15 != 3) {
                                switch (i15) {
                                    case 8:
                                        fJVar = null;
                                        break;
                                    case 9:
                                        fJVar = mIVar3.f26306b;
                                        break;
                                }
                            }
                            arrayList6.add(mIVar3.f26306b);
                        }
                        arrayList6.remove(mIVar3.f26306b);
                    }
                }
                z3 = z3 || mKVar.f26319i;
                i8++;
                arrayList3 = arrayList2;
            } else {
                this.f49067w.clear();
                if (!z2) {
                    C7702iv.m44042a((z0) this, arrayList, arrayList2, i, i2, false);
                }
                int i16 = i;
                while (i16 < i2) {
                    C8094mK mKVar2 = arrayList.get(i16);
                    if (arrayList2.get(i16).booleanValue()) {
                        mKVar2.m43462a(-1);
                        mKVar2.m43453b(i16 == i2 + (-1));
                    } else {
                        mKVar2.m43462a(1);
                        mKVar2.m43463a();
                    }
                    i16++;
                }
                if (z2) {
                    C7489gr grVar = new C7489gr();
                    m25231a((i<u0>) grVar);
                    i3 = i;
                    int i17 = i2;
                    for (int i18 = i2 - 1; i18 >= i3; i18--) {
                        C8094mK mKVar3 = arrayList.get(i18);
                        boolean booleanValue = arrayList2.get(i18).booleanValue();
                        int i19 = 0;
                        while (true) {
                            if (i19 >= mKVar3.f26312b.size()) {
                                z = false;
                            } else if (C8094mK.m43454b(mKVar3.f26312b.get(i19))) {
                                z = true;
                            } else {
                                i19++;
                            }
                        }
                        if (z && !mKVar3.m43458a(arrayList, i18 + 1, i2)) {
                            if (this.f49070z == null) {
                                this.f49070z = new ArrayList<>();
                            }
                            AbstractC11234pe toVar = new C13454to(mKVar3, booleanValue);
                            this.f49070z.add(toVar);
                            for (int i20 = 0; i20 < mKVar3.f26312b.size(); i20++) {
                                C8092mI mIVar4 = mKVar3.f26312b.get(i20);
                                if (C8094mK.m43454b(mIVar4)) {
                                    mIVar4.f26306b.m55158a(toVar);
                                }
                            }
                            if (booleanValue) {
                                mKVar3.m43463a();
                            } else {
                                mKVar3.m43453b(false);
                            }
                            i17--;
                            if (i18 != i17) {
                                arrayList.remove(i18);
                                arrayList.add(i17, mKVar3);
                            }
                            m25231a((i<u0>) grVar);
                        }
                    }
                    int i21 = grVar.f24986c;
                    for (int i22 = 0; i22 < i21; i22++) {
                        ComponentCallbacksC4668fJ fJVar5 = (ComponentCallbacksC4668fJ) grVar.f24985b[i22];
                        if (!fJVar5.f13603k) {
                            View view = fJVar5.f13579I;
                            fJVar5.f13586P = view.getAlpha();
                            view.setAlpha(0.0f);
                        }
                    }
                    i4 = i17;
                } else {
                    i3 = i;
                    i4 = i2;
                }
                if (i4 != i3 && z2) {
                    C7702iv.m44042a((z0) this, arrayList, arrayList2, i, i4, true);
                    m25249a(this.f49055k, true);
                }
                while (i3 < i2) {
                    C8094mK mKVar4 = arrayList.get(i3);
                    if (arrayList2.get(i3).booleanValue() && (i5 = mKVar4.f26322l) >= 0) {
                        m25209c(i5);
                        mKVar4.f26322l = -1;
                    }
                    ArrayList<Runnable> arrayList7 = mKVar4.f26330t;
                    if (arrayList7 != null) {
                        int size2 = arrayList7.size();
                        for (int i23 = 0; i23 < size2; i23++) {
                            mKVar4.f26330t.get(i23).run();
                        }
                        mKVar4.f26330t = null;
                    }
                    i3++;
                }
                return;
            }
        }
    }

    /* renamed from: a */
    public final void m25224a(ArrayList<r0> arrayList, ArrayList<Boolean> arrayList2) {
        int indexOf;
        int indexOf2;
        ArrayList<z0.j> arrayList3 = this.f49070z;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i = 0;
        while (i < size) {
            C13454to toVar = this.f49070z.get(i);
            if (arrayList == null || toVar.f47037a || (indexOf2 = arrayList.indexOf(toVar.f47038b)) == -1 || !arrayList2.get(indexOf2).booleanValue()) {
                if ((toVar.f47039c == 0) || (arrayList != null && toVar.f47038b.m43458a(arrayList, 0, arrayList.size()))) {
                    this.f49070z.remove(i);
                    i--;
                    size--;
                    if (arrayList == null || toVar.f47037a || (indexOf = arrayList.indexOf(toVar.f47038b)) == -1 || !arrayList2.get(indexOf).booleanValue()) {
                        toVar.m26124a();
                    }
                }
                i++;
            }
            C8094mK mKVar = toVar.f47038b;
            mKVar.f26311a.m25228a(mKVar, toVar.f47037a, false, false);
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0033 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.C13449tj m25236a(com.ComponentCallbacksC4668fJ r7, int r8, boolean r9, int r10) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.LayoutInflater$Factory2C15815tp.m25236a(com.fJ, int, boolean, int):com.tj");
    }

    /* renamed from: a */
    public void m25249a(int i, boolean z) {
        FragmentActivity.b bVar;
        if (this.f49056l == null && i != 0) {
            throw new IllegalStateException("No activity");
        } else if (z || i != this.f49055k) {
            this.f49055k = i;
            if (this.f49049e != null) {
                int size = this.f49048d.size();
                for (int i2 = 0; i2 < size; i2++) {
                    m25201d((ComponentCallbacksC4668fJ) this.f49048d.get(i2));
                }
                int size2 = this.f49049e.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    ComponentCallbacksC4668fJ fJVar = (ComponentCallbacksC4668fJ) this.f49049e.valueAt(i3);
                    if (fJVar != null && ((fJVar.f13604l || fJVar.f13572B) && !fJVar.f13584N)) {
                        m25201d(fJVar);
                    }
                }
                m25177s();
                if (this.f49060p && (bVar = this.f49056l) != null && this.f49055k == 4) {
                    bVar.e.invalidateOptionsMenu();
                    this.f49060p = false;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0078, code lost:
        if (r0 != 3) goto L307;
     */
    /* JADX WARN: Removed duplicated region for block: B:172:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:314:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m25237a(com.ComponentCallbacksC4668fJ r17, int r18, int r19, int r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 1537
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.LayoutInflater$Factory2C15815tp.m25237a(com.fJ, int, int, int, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m25245a(Parcelable parcelable, C4313cs csVar) {
        List<n2> list;
        List<d1> list2;
        if (parcelable != null) {
            C4528di diVar = (C4528di) parcelable;
            if (diVar.f13187a != null) {
                C8005kb kbVar = null;
                if (csVar != null) {
                    List<u0> list3 = csVar.f12613a;
                    list2 = csVar.f12614b;
                    list = csVar.f12615c;
                    int size = list3 != null ? list3.size() : 0;
                    for (int i = 0; i < size; i++) {
                        ComponentCallbacksC4668fJ fJVar = list3.get(i);
                        int i2 = 0;
                        while (true) {
                            C4575ec[] ecVarArr = diVar.f13187a;
                            if (i2 >= ecVarArr.length || ecVarArr[i2].f13298b == fJVar.f13597e) {
                                break;
                            }
                            i2++;
                        }
                        C4575ec[] ecVarArr2 = diVar.f13187a;
                        if (i2 != ecVarArr2.length) {
                            C4575ec ecVar = ecVarArr2[i2];
                            ecVar.f13308l = fJVar;
                            fJVar.f13595c = null;
                            fJVar.f13609q = 0;
                            fJVar.f13606n = false;
                            fJVar.f13603k = false;
                            fJVar.f13600h = null;
                            Bundle bundle = ecVar.f13307k;
                            if (bundle != null) {
                                bundle.setClassLoader(this.f49056l.f39228b.getClassLoader());
                                fJVar.f13595c = ecVar.f13307k.getSparseParcelableArray("android:view_state");
                                fJVar.f13594b = ecVar.f13307k;
                            }
                        } else {
                            StringBuilder a = C7565hQ.m44562a("Could not find active fragment with index ");
                            a.append(fJVar.f13597e);
                            m25227a(new IllegalStateException(a.toString()));
                            throw null;
                        }
                    }
                } else {
                    list2 = null;
                    list = null;
                }
                this.f49049e = new SparseArray<>(diVar.f13187a.length);
                int i3 = 0;
                while (true) {
                    C4575ec[] ecVarArr3 = diVar.f13187a;
                    if (i3 >= ecVarArr3.length) {
                        break;
                    }
                    C4575ec ecVar2 = ecVarArr3[i3];
                    if (ecVar2 != null) {
                        C4313cs csVar2 = (list2 == null || i3 >= list2.size()) ? kbVar : (C4313cs) list2.get(i3);
                        if (list != null && i3 < list.size()) {
                            kbVar = (C8005kb) list.get(i3);
                        }
                        AbstractC11472rz rzVar = this.f49056l;
                        AbstractC8592oZ oZVar = this.f49057m;
                        ComponentCallbacksC4668fJ fJVar2 = this.f49058n;
                        if (ecVar2.f13308l == null) {
                            Context context = rzVar.f39228b;
                            Bundle bundle2 = ecVar2.f13305i;
                            if (bundle2 != null) {
                                bundle2.setClassLoader(context.getClassLoader());
                            }
                            String str = ecVar2.f13297a;
                            Bundle bundle3 = ecVar2.f13305i;
                            ecVar2.f13308l = oZVar != null ? oZVar.mo34204a(context, str, bundle3) : ComponentCallbacksC4668fJ.m55163a(context, str, bundle3);
                            Bundle bundle4 = ecVar2.f13307k;
                            if (bundle4 != null) {
                                bundle4.setClassLoader(context.getClassLoader());
                                ecVar2.f13308l.f13594b = ecVar2.f13307k;
                            }
                            ecVar2.f13308l.m55166a(ecVar2.f13298b, fJVar2);
                            ComponentCallbacksC4668fJ fJVar3 = ecVar2.f13308l;
                            fJVar3.f13605m = ecVar2.f13299c;
                            fJVar3.f13607o = true;
                            fJVar3.f13616x = ecVar2.f13300d;
                            fJVar3.f13617y = ecVar2.f13301e;
                            fJVar3.f13618z = ecVar2.f13302f;
                            fJVar3.f13573C = ecVar2.f13303g;
                            fJVar3.f13572B = ecVar2.f13304h;
                            fJVar3.f13571A = ecVar2.f13306j;
                            fJVar3.f13610r = rzVar.f39230d;
                        }
                        u0 u0Var = ecVar2.f13308l;
                        u0Var.f13613u = csVar2;
                        u0Var.f13614v = kbVar;
                        this.f49049e.put(u0Var.f13597e, u0Var);
                        ecVar2.f13308l = null;
                    }
                    i3++;
                    kbVar = null;
                }
                if (csVar != null) {
                    List<u0> list4 = csVar.f12613a;
                    int size2 = list4 != null ? list4.size() : 0;
                    for (int i4 = 0; i4 < size2; i4++) {
                        ComponentCallbacksC4668fJ fJVar4 = list4.get(i4);
                        int i5 = fJVar4.f13601i;
                        if (i5 >= 0) {
                            ComponentCallbacksC4668fJ fJVar5 = this.f49049e.get(i5);
                            fJVar4.f13600h = fJVar5;
                            if (fJVar5 == null) {
                                String str2 = "Re-attaching retained fragment " + fJVar4 + " target no longer exists: " + fJVar4.f13601i;
                            }
                        }
                    }
                }
                this.f49048d.clear();
                if (diVar.f13188b != null) {
                    int i6 = 0;
                    while (true) {
                        int[] iArr = diVar.f13188b;
                        if (i6 >= iArr.length) {
                            break;
                        }
                        u0 u0Var2 = (ComponentCallbacksC4668fJ) this.f49049e.get(iArr[i6]);
                        if (u0Var2 != null) {
                            u0Var2.f13603k = true;
                            if (!this.f49048d.contains(u0Var2)) {
                                synchronized (this.f49048d) {
                                    this.f49048d.add(u0Var2);
                                }
                                i6++;
                            } else {
                                throw new IllegalStateException("Already added!");
                            }
                        } else {
                            StringBuilder a2 = C7565hQ.m44562a("No instantiated fragment for index #");
                            a2.append(diVar.f13188b[i6]);
                            m25227a(new IllegalStateException(a2.toString()));
                            throw null;
                        }
                    }
                }
                if (diVar.f13189c != null) {
                    this.f49050f = new ArrayList<>(diVar.f13189c.length);
                    int i7 = 0;
                    while (true) {
                        C8516nC[] nCVarArr = diVar.f13189c;
                        if (i7 >= nCVarArr.length) {
                            break;
                        }
                        C8516nC nCVar = nCVarArr[i7];
                        if (nCVar != null) {
                            r0 mKVar = new C8094mK(this);
                            int i8 = 0;
                            while (i8 < nCVar.f27497a.length) {
                                C8092mI mIVar = new C8092mI();
                                int[] iArr2 = nCVar.f27497a;
                                int i9 = i8 + 1;
                                mIVar.f26305a = iArr2[i8];
                                int i10 = i9 + 1;
                                int i11 = iArr2[i9];
                                mIVar.f26306b = i11 >= 0 ? (ComponentCallbacksC4668fJ) this.f49049e.get(i11) : null;
                                int[] iArr3 = nCVar.f27497a;
                                int i12 = i10 + 1;
                                int i13 = iArr3[i10];
                                mIVar.f26307c = i13;
                                int i14 = i12 + 1;
                                int i15 = iArr3[i12];
                                mIVar.f26308d = i15;
                                int i16 = i14 + 1;
                                int i17 = iArr3[i14];
                                mIVar.f26309e = i17;
                                i8 = i16 + 1;
                                int i18 = iArr3[i16];
                                mIVar.f26310f = i18;
                                mKVar.f26313c = i13;
                                mKVar.f26314d = i15;
                                mKVar.f26315e = i17;
                                mKVar.f26316f = i18;
                                mKVar.m43460a(mIVar);
                            }
                            mKVar.f26317g = nCVar.f27498b;
                            mKVar.f26318h = nCVar.f27499c;
                            mKVar.f26320j = nCVar.f27500d;
                            mKVar.f26322l = nCVar.f27501e;
                            mKVar.f26319i = true;
                            mKVar.f26323m = nCVar.f27502f;
                            mKVar.f26324n = nCVar.f27503g;
                            mKVar.f26325o = nCVar.f27504h;
                            mKVar.f26326p = nCVar.f27505i;
                            mKVar.f26327q = nCVar.f27506j;
                            mKVar.f26328r = nCVar.f27507k;
                            mKVar.f26329s = nCVar.f27508l;
                            mKVar.m43462a(1);
                            this.f49050f.add(mKVar);
                            int i19 = mKVar.f26322l;
                            if (i19 >= 0) {
                                m25250a(i19, (C8094mK) mKVar);
                            }
                            i7++;
                        } else {
                            throw null;
                        }
                    }
                } else {
                    this.f49050f = null;
                }
                int i20 = diVar.f13190d;
                if (i20 >= 0) {
                    this.f49059o = this.f49049e.get(i20);
                }
                this.f49047c = diVar.f13191e;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
        if (r0 == false) goto L22;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m25241a(android.view.View r5, com.C13449tj r6) {
        /*
            if (r5 == 0) goto L68
            if (r6 != 0) goto L5
            goto L68
        L5:
            int r0 = r5.getLayerType()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L43
            boolean r0 = com.C7558hJ.m44573g(r5)
            if (r0 == 0) goto L43
            android.view.animation.Animation r0 = r6.f47027a
            boolean r3 = r0 instanceof android.view.animation.AlphaAnimation
            if (r3 == 0) goto L1a
            goto L33
        L1a:
            boolean r3 = r0 instanceof android.view.animation.AnimationSet
            if (r3 == 0) goto L3a
            android.view.animation.AnimationSet r0 = (android.view.animation.AnimationSet) r0
            java.util.List r0 = r0.getAnimations()
            r3 = 0
        L25:
            int r4 = r0.size()
            if (r3 >= r4) goto L38
            java.lang.Object r4 = r0.get(r3)
            boolean r4 = r4 instanceof android.view.animation.AlphaAnimation
            if (r4 == 0) goto L35
        L33:
            r0 = 1
            goto L40
        L35:
            int r3 = r3 + 1
            goto L25
        L38:
            r0 = 0
            goto L40
        L3a:
            android.animation.Animator r0 = r6.f47028b
            boolean r0 = m25248a(r0)
        L40:
            if (r0 == 0) goto L43
            goto L44
        L43:
            r1 = 0
        L44:
            if (r1 == 0) goto L68
            android.animation.Animator r0 = r6.f47028b
            if (r0 == 0) goto L53
            com.tk r6 = new com.tk
            r6.<init>(r5)
            r0.addListener(r6)
            goto L68
        L53:
            android.view.animation.Animation r0 = r6.f47027a
            android.view.animation.Animation$AnimationListener r0 = m25240a(r0)
            r1 = 2
            r2 = 0
            r5.setLayerType(r1, r2)
            android.view.animation.Animation r6 = r6.f47027a
            com.ti r1 = new com.ti
            r1.<init>(r5, r0)
            r6.setAnimationListener(r1)
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.LayoutInflater$Factory2C15815tp.m25241a(android.view.View, com.tj):void");
    }

    /* renamed from: a */
    public static void m25239a(C4313cs csVar) {
        if (csVar != null) {
            List<u0> list = csVar.f12613a;
            if (list != null) {
                Iterator<u0> it2 = list.iterator();
                while (it2.hasNext()) {
                    it2.next().f13574D = true;
                }
            }
            List<d1> list2 = csVar.f12614b;
            if (list2 != null) {
                Iterator<d1> it3 = list2.iterator();
                while (it3.hasNext()) {
                    m25239a(it3.next());
                }
            }
        }
    }

    /* renamed from: a */
    public final void m25227a(RuntimeException runtimeException) {
        runtimeException.getMessage();
        PrintWriter printWriter = new PrintWriter(new C11436rP("FragmentManager"));
        FragmentActivity.b bVar = this.f49056l;
        try {
            if (bVar != null) {
                bVar.e.dump(ConstantUtils.PLACEHOLDER_STR_TWO, (FileDescriptor) null, printWriter, new String[0]);
            } else {
                mo25225a(ConstantUtils.PLACEHOLDER_STR_TWO, (FileDescriptor) null, printWriter, new String[0]);
            }
        } catch (Exception unused) {
        }
        throw runtimeException;
    }
}
