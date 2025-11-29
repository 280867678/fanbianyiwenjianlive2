package tencent.p768y0;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.transition.Transition;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p334k0.CancellationSignal;
import tencent.p458o0.OneShotPreDrawListener;
import tencent.p458o0.ViewCompat;
import tencent.p583s1.outline;
import tencent.p643u.ArrayMap;
import tencent.p643u.MapCollections;
import tencent.p768y0.Fragment;
import tencent.p768y0.SpecialEffectsController;

/* renamed from: tencent.y0.c */
/* loaded from: classes.dex */
public class DefaultSpecialEffectsController extends SpecialEffectsController {

    /* compiled from: DefaultSpecialEffectsController.java */
    /* renamed from: tencent.y0.c$a */
    /* loaded from: classes.dex */
    public class RunnableC6868a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ List f25876a;

        /* renamed from: b */
        public final /* synthetic */ SpecialEffectsController.C6925d f25877b;

        public RunnableC6868a(List list, SpecialEffectsController.C6925d dVar) {
            this.f25876a = list;
            this.f25877b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f25876a.contains(this.f25877b)) {
                this.f25876a.remove(this.f25877b);
                DefaultSpecialEffectsController cVar = DefaultSpecialEffectsController.this;
                SpecialEffectsController.C6925d dVar = this.f25877b;
                Objects.requireNonNull(cVar);
                dVar.f26148a.m817a(dVar.f26150c.f25994P);
            }
        }
    }

    /* compiled from: DefaultSpecialEffectsController.java */
    /* renamed from: tencent.y0.c$b */
    /* loaded from: classes.dex */
    public static class C6869b extends C6870c {

        /* renamed from: c */
        public boolean f25878c;

        /* renamed from: d */
        public boolean f25879d = false;

        /* renamed from: e */
        public C6918t f25880e;

        public C6869b(SpecialEffectsController.C6925d dVar, CancellationSignal aVar, boolean z) {
            super(dVar, aVar);
            this.f25878c = z;
        }

        /* renamed from: c */
        public C6918t m1016c(Context context) {
            if (this.f25879d) {
                return this.f25880e;
            }
            SpecialEffectsController.C6925d dVar = this.f25881a;
            C6918t s = AppOpsManagerCompat.m8989s(context, dVar.f26150c, dVar.f26148a == SpecialEffectsController.C6925d.EnumC6928c.VISIBLE, this.f25878c);
            this.f25880e = s;
            this.f25879d = true;
            return s;
        }
    }

    /* compiled from: DefaultSpecialEffectsController.java */
    /* renamed from: tencent.y0.c$c */
    /* loaded from: classes.dex */
    public static class C6870c {

        /* renamed from: a */
        public final SpecialEffectsController.C6925d f25881a;

        /* renamed from: b */
        public final CancellationSignal f25882b;

        public C6870c(SpecialEffectsController.C6925d dVar, CancellationSignal aVar) {
            this.f25881a = dVar;
            this.f25882b = aVar;
        }

        /* renamed from: a */
        public void m1015a() {
            SpecialEffectsController.C6925d dVar = this.f25881a;
            if (dVar.f26152e.remove(this.f25882b) && dVar.f26152e.isEmpty()) {
                dVar.mo821b();
            }
        }

        /* renamed from: b */
        public boolean m1014b() {
            SpecialEffectsController.C6925d.EnumC6928c cVar;
            SpecialEffectsController.C6925d.EnumC6928c f = SpecialEffectsController.C6925d.EnumC6928c.m815f(this.f25881a.f26150c.f25994P);
            SpecialEffectsController.C6925d.EnumC6928c cVar2 = this.f25881a.f26148a;
            return f == cVar2 || !(f == (cVar = SpecialEffectsController.C6925d.EnumC6928c.VISIBLE) || cVar2 == cVar);
        }
    }

    /* compiled from: DefaultSpecialEffectsController.java */
    /* renamed from: tencent.y0.c$d */
    /* loaded from: classes.dex */
    public static class C6871d extends C6870c {

        /* renamed from: c */
        public final Object f25883c;

        /* renamed from: d */
        public final boolean f25884d;

        /* renamed from: e */
        public final Object f25885e;

        public C6871d(SpecialEffectsController.C6925d dVar, CancellationSignal aVar, boolean z, boolean z2) {
            super(dVar, aVar);
            Object obj;
            Object obj2;
            if (dVar.f26148a == SpecialEffectsController.C6925d.EnumC6928c.VISIBLE) {
                if (z) {
                    obj2 = dVar.f26150c.m941P();
                } else {
                    dVar.f26150c.m964D();
                    obj2 = null;
                }
                this.f25883c = obj2;
                if (z) {
                    Fragment.C6893b bVar = dVar.f26150c.f25997S;
                } else {
                    Fragment.C6893b bVar2 = dVar.f26150c.f25997S;
                }
                this.f25884d = true;
            } else {
                if (z) {
                    obj = dVar.f26150c.m937R();
                } else {
                    dVar.f26150c.m959G();
                    obj = null;
                }
                this.f25883c = obj;
                this.f25884d = true;
            }
            if (!z2) {
                this.f25885e = null;
            } else if (z) {
                this.f25885e = dVar.f26150c.m933T();
            } else {
                dVar.f26150c.m935S();
                this.f25885e = null;
            }
        }

        /* renamed from: c */
        public final FragmentTransitionImpl m1013c(Object obj) {
            if (obj == null) {
                return null;
            }
            FragmentTransitionImpl s0Var = C6906q0.f26089b;
            if (obj instanceof Transition) {
                return s0Var;
            }
            FragmentTransitionImpl s0Var2 = C6906q0.f26090c;
            if (s0Var2 != null && s0Var2.mo864e(obj)) {
                return s0Var2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f25881a.f26150c + " is not a valid framework Transition or AndroidX Transition");
        }
    }

    public DefaultSpecialEffectsController(ViewGroup viewGroup) {
        super(viewGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tencent.p768y0.SpecialEffectsController
    /* renamed from: b */
    public void mo830b(List<SpecialEffectsController.C6925d> list, boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        SpecialEffectsController.C6925d.EnumC6928c cVar;
        String str;
        boolean z2;
        HashMap hashMap;
        boolean z3;
        boolean z4;
        String str2;
        Iterator it;
        View view;
        SpecialEffectsController.C6925d dVar;
        Object obj;
        SpecialEffectsController.C6925d.EnumC6928c cVar2;
        SpecialEffectsController.C6925d.EnumC6928c cVar3;
        Object obj2;
        SpecialEffectsController.C6925d dVar2;
        View view2;
        Object obj3;
        String str3;
        ArrayMap aVar;
        ArrayList arrayList3;
        SpecialEffectsController.C6925d.EnumC6928c cVar4;
        ArrayList arrayList4;
        FragmentTransitionImpl s0Var;
        ArrayList<View> arrayList5;
        HashMap hashMap2;
        ArrayList<View> arrayList6;
        Rect rect;
        View view3;
        ArrayList<String> arrayList7;
        ArrayList<String> arrayList8;
        ArrayList<String> arrayList9;
        ArrayList<String> arrayList10;
        int i;
        View view4;
        boolean z5 = z;
        SpecialEffectsController.C6925d.EnumC6928c cVar5 = SpecialEffectsController.C6925d.EnumC6928c.GONE;
        SpecialEffectsController.C6925d.EnumC6928c cVar6 = SpecialEffectsController.C6925d.EnumC6928c.VISIBLE;
        SpecialEffectsController.C6925d dVar3 = null;
        SpecialEffectsController.C6925d dVar4 = null;
        for (SpecialEffectsController.C6925d dVar5 : list) {
            SpecialEffectsController.C6925d.EnumC6928c f = SpecialEffectsController.C6925d.EnumC6928c.m815f(dVar5.f26150c.f25994P);
            int ordinal = dVar5.f26148a.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (!(ordinal == 2 || ordinal == 3)) {
                    }
                } else if (f != cVar6) {
                    dVar4 = dVar5;
                }
            }
            if (f == cVar6 && dVar3 == null) {
                dVar3 = dVar5;
            }
        }
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList(list);
        Iterator<SpecialEffectsController.C6925d> it2 = list.iterator();
        while (it2.hasNext()) {
            SpecialEffectsController.C6925d next = it2.next();
            CancellationSignal aVar2 = new CancellationSignal();
            next.mo819d();
            next.f26152e.add(aVar2);
            arrayList11.add(new C6869b(next, aVar2, z5));
            CancellationSignal aVar3 = new CancellationSignal();
            next.mo819d();
            next.f26152e.add(aVar3);
            arrayList12.add(new C6871d(next, aVar3, z5, !z5 ? next == dVar4 : next == dVar3));
            next.f26151d.add(new RunnableC6868a(arrayList13, next));
        }
        HashMap hashMap3 = new HashMap();
        Iterator it3 = arrayList12.iterator();
        FragmentTransitionImpl s0Var2 = null;
        while (it3.hasNext()) {
            C6871d dVar6 = (C6871d) it3.next();
            if (!dVar6.m1014b()) {
                FragmentTransitionImpl c = dVar6.m1013c(dVar6.f25883c);
                FragmentTransitionImpl c2 = dVar6.m1013c(dVar6.f25885e);
                if (c == null || c2 == null || c == c2) {
                    if (c == null) {
                        c = c2;
                    }
                    if (s0Var2 == null) {
                        s0Var2 = c;
                    } else if (!(c == null || s0Var2 == c)) {
                        StringBuilder T = outline.m3646T("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                        T.append(dVar6.f25881a.f26150c);
                        T.append(" returned Transition ");
                        T.append(dVar6.f25883c);
                        T.append(" which uses a different Transition  type than other Fragments.");
                        throw new IllegalArgumentException(T.toString());
                    }
                } else {
                    StringBuilder T2 = outline.m3646T("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                    T2.append(dVar6.f25881a.f26150c);
                    T2.append(" returned Transition ");
                    T2.append(dVar6.f25883c);
                    T2.append(" which uses a different Transition  type than its shared element transition ");
                    T2.append(dVar6.f25885e);
                    throw new IllegalArgumentException(T2.toString());
                }
            }
        }
        if (s0Var2 == null) {
            Iterator it4 = arrayList12.iterator();
            while (it4.hasNext()) {
                C6871d dVar7 = (C6871d) it4.next();
                hashMap3.put(dVar7.f25881a, Boolean.FALSE);
                dVar7.m1015a();
            }
            z3 = false;
            z2 = true;
            str = "FragmentManager";
            cVar = cVar5;
            arrayList2 = arrayList11;
            arrayList = arrayList13;
            hashMap = hashMap3;
        } else {
            View view5 = new View(this.f26140a.getContext());
            Rect rect2 = new Rect();
            ArrayList<View> arrayList14 = new ArrayList<>();
            ArrayList<View> arrayList15 = new ArrayList<>();
            arrayList2 = arrayList11;
            ArrayMap aVar4 = new ArrayMap();
            Iterator it5 = arrayList12.iterator();
            Object obj4 = null;
            View view6 = null;
            boolean z6 = false;
            Rect rect3 = rect2;
            View view7 = view5;
            String str4 = "FragmentManager";
            SpecialEffectsController.C6925d dVar8 = dVar3;
            SpecialEffectsController.C6925d dVar9 = dVar4;
            while (it5.hasNext()) {
                cVar6 = cVar6;
                Object obj5 = ((C6871d) it5.next()).f25885e;
                if (!(obj5 != null) || dVar8 == null || dVar9 == null) {
                    arrayList6 = arrayList15;
                    cVar4 = cVar5;
                    aVar = aVar4;
                    arrayList3 = arrayList12;
                    arrayList4 = arrayList13;
                    hashMap2 = hashMap3;
                    view3 = view7;
                    str3 = str4;
                    arrayList5 = arrayList14;
                    s0Var = s0Var2;
                    rect = rect3;
                } else {
                    Object y = s0Var2.mo844y(s0Var2.mo862g(obj5));
                    Fragment.C6893b bVar = dVar9.f26150c.f25997S;
                    if (bVar == null || (arrayList7 = bVar.f26042i) == null) {
                        arrayList7 = new ArrayList<>();
                    }
                    FragmentTransitionImpl s0Var3 = s0Var2;
                    Fragment.C6893b bVar2 = dVar8.f26150c.f25997S;
                    if (bVar2 == null || (arrayList8 = bVar2.f26042i) == null) {
                        arrayList8 = new ArrayList<>();
                    }
                    arrayList4 = arrayList13;
                    Fragment.C6893b bVar3 = dVar8.f26150c.f25997S;
                    if (bVar3 == null || (arrayList9 = bVar3.f26043j) == null) {
                        arrayList9 = new ArrayList<>();
                    }
                    cVar4 = cVar5;
                    arrayList3 = arrayList12;
                    for (int i2 = 0; i2 < arrayList9.size(); i2++) {
                        int indexOf = arrayList7.indexOf(arrayList9.get(i2));
                        arrayList9 = arrayList9;
                        if (indexOf != -1) {
                            arrayList7.set(indexOf, arrayList8.get(i2));
                        }
                    }
                    Fragment.C6893b bVar4 = dVar9.f26150c.f25997S;
                    if (bVar4 == null || (arrayList10 = bVar4.f26043j) == null) {
                        arrayList10 = new ArrayList<>();
                    }
                    ArrayList<String> arrayList16 = arrayList10;
                    if (!z5) {
                        dVar8.f26150c.m957H();
                        dVar9.f26150c.m963E();
                    } else {
                        dVar8.f26150c.m963E();
                        dVar9.f26150c.m957H();
                    }
                    int size = arrayList7.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        size = size;
                        aVar4.put(arrayList7.get(i3), arrayList16.get(i3));
                    }
                    ArrayMap<String, View> aVar5 = new ArrayMap<>();
                    m1018k(aVar5, dVar8.f26150c.f25994P);
                    MapCollections.m3240k(aVar5, arrayList7);
                    MapCollections.m3240k(aVar4, aVar5.keySet());
                    ArrayMap<String, View> aVar6 = new ArrayMap<>();
                    m1018k(aVar6, dVar9.f26150c.f25994P);
                    MapCollections.m3240k(aVar6, arrayList16);
                    MapCollections.m3240k(aVar6, aVar4.values());
                    C6906q0.m873m(aVar4, aVar6);
                    m1017l(aVar5, aVar4.keySet());
                    m1017l(aVar6, aVar4.values());
                    if (aVar4.isEmpty()) {
                        arrayList14.clear();
                        arrayList15.clear();
                        obj4 = null;
                        rect = rect3;
                        arrayList6 = arrayList15;
                        aVar = aVar4;
                        hashMap2 = hashMap3;
                        view3 = view7;
                        str3 = str4;
                        s0Var = s0Var3;
                        arrayList5 = arrayList14;
                    } else {
                        C6906q0.m883c(dVar9.f26150c, dVar8.f26150c, z5, aVar5, true);
                        arrayList6 = arrayList15;
                        aVar = aVar4;
                        arrayList5 = arrayList14;
                        hashMap2 = hashMap3;
                        Rect rect4 = rect3;
                        ArrayList<String> arrayList17 = arrayList7;
                        SpecialEffectsController.C6925d dVar10 = dVar4;
                        dVar4 = dVar4;
                        view3 = view7;
                        SpecialEffectsController.C6925d dVar11 = dVar3;
                        dVar3 = dVar3;
                        str3 = str4;
                        s0Var = s0Var3;
                        OneShotPreDrawListener.m6540a(this.f26140a, new RunnableC6880h(this, dVar10, dVar11, z, aVar6));
                        arrayList5.addAll(aVar5.values());
                        if (!arrayList17.isEmpty()) {
                            i = 0;
                            View view8 = aVar5.get(arrayList17.get(0));
                            s0Var.mo849t(y, view8);
                            view6 = view8;
                        } else {
                            i = 0;
                        }
                        arrayList6.addAll(aVar6.values());
                        if (arrayList16.isEmpty() || (view4 = aVar6.get(arrayList16.get(i))) == null) {
                            rect = rect4;
                        } else {
                            rect = rect4;
                            OneShotPreDrawListener.m6540a(this.f26140a, new RunnableC6882i(this, s0Var, view4, rect));
                            z6 = true;
                        }
                        s0Var.mo846w(y, view3, arrayList5);
                        s0Var.mo851r(y, null, null, null, null, y, arrayList6);
                        Boolean bool = Boolean.TRUE;
                        hashMap2.put(dVar3, bool);
                        hashMap2.put(dVar4, bool);
                        obj4 = y;
                        dVar8 = dVar3;
                        dVar9 = dVar4;
                    }
                }
                view7 = view3;
                rect3 = rect;
                arrayList15 = arrayList6;
                arrayList14 = arrayList5;
                s0Var2 = s0Var;
                arrayList13 = arrayList4;
                arrayList12 = arrayList3;
                aVar4 = aVar;
                str4 = str3;
                z5 = z;
                hashMap3 = hashMap2;
                cVar5 = cVar4;
            }
            ArrayList<View> arrayList18 = arrayList15;
            SpecialEffectsController.C6925d.EnumC6928c cVar7 = cVar5;
            SpecialEffectsController.C6925d.EnumC6928c cVar8 = cVar6;
            ArrayMap aVar7 = aVar4;
            ArrayList arrayList19 = arrayList12;
            arrayList = arrayList13;
            hashMap = hashMap3;
            View view9 = view7;
            String str5 = str4;
            ArrayList<View> arrayList20 = arrayList14;
            FragmentTransitionImpl s0Var4 = s0Var2;
            Rect rect5 = rect3;
            ArrayList arrayList21 = new ArrayList();
            Iterator it6 = arrayList19.iterator();
            Object obj6 = null;
            Object obj7 = null;
            while (it6.hasNext()) {
                C6871d dVar12 = (C6871d) it6.next();
                if (dVar12.m1014b()) {
                    it = it6;
                    dVar = dVar4;
                    hashMap.put(dVar12.f25881a, Boolean.FALSE);
                    dVar12.m1015a();
                    view = view9;
                    obj = obj4;
                    dVar2 = dVar9;
                    obj2 = obj6;
                    view2 = view6;
                    cVar3 = cVar8;
                    cVar2 = cVar7;
                } else {
                    it = it6;
                    dVar = dVar4;
                    Object g = s0Var4.mo862g(dVar12.f25883c);
                    SpecialEffectsController.C6925d dVar13 = dVar12.f25881a;
                    boolean z7 = obj4 != null && (dVar13 == dVar8 || dVar13 == dVar9);
                    if (g == null) {
                        if (!z7) {
                            hashMap.put(dVar13, Boolean.FALSE);
                            dVar12.m1015a();
                        }
                        view = view9;
                        obj = obj4;
                        obj3 = obj6;
                        view2 = view6;
                        cVar3 = cVar8;
                        cVar2 = cVar7;
                    } else {
                        obj = obj4;
                        ArrayList<View> arrayList22 = new ArrayList<>();
                        Object obj8 = obj6;
                        m1019j(arrayList22, dVar13.f26150c.f25994P);
                        if (z7) {
                            if (dVar13 == dVar8) {
                                arrayList22.removeAll(arrayList20);
                            } else {
                                arrayList22.removeAll(arrayList18);
                            }
                        }
                        if (arrayList22.isEmpty()) {
                            s0Var4.mo868a(g, view9);
                            view = view9;
                            cVar2 = cVar7;
                        } else {
                            s0Var4.mo867b(g, arrayList22);
                            s0Var4.mo851r(g, g, arrayList22, null, null, null, null);
                            cVar2 = cVar7;
                            if (dVar13.f26148a == cVar2) {
                                arrayList.remove(dVar13);
                                view = view9;
                                ArrayList arrayList23 = new ArrayList(arrayList22);
                                arrayList23.remove(dVar13.f26150c.f25994P);
                                s0Var4.mo852q(g, dVar13.f26150c.f25994P, arrayList23);
                                OneShotPreDrawListener.m6540a(this.f26140a, new RunnableC6883j(this, arrayList22));
                            } else {
                                view = view9;
                            }
                        }
                        cVar3 = cVar8;
                        if (dVar13.f26148a == cVar3) {
                            arrayList21.addAll(arrayList22);
                            if (z6) {
                                s0Var4.mo850s(g, rect5);
                            }
                            view2 = view6;
                        } else {
                            view2 = view6;
                            s0Var4.mo849t(g, view2);
                        }
                        hashMap.put(dVar13, Boolean.TRUE);
                        if (dVar12.f25884d) {
                            obj7 = s0Var4.mo856m(obj7, g, null);
                            obj3 = obj8;
                        } else {
                            obj3 = s0Var4.mo856m(obj8, g, null);
                        }
                    }
                    obj2 = obj3;
                    dVar2 = dVar;
                }
                it6 = it;
                view6 = view2;
                cVar8 = cVar3;
                cVar7 = cVar2;
                dVar4 = dVar;
                view9 = view;
                dVar9 = dVar2;
                obj6 = obj2;
                obj4 = obj;
            }
            Object obj9 = obj4;
            SpecialEffectsController.C6925d dVar14 = dVar4;
            Object obj10 = obj6;
            cVar = cVar7;
            Object l = s0Var4.mo857l(obj7, obj10, obj9);
            Iterator it7 = arrayList19.iterator();
            while (it7.hasNext()) {
                C6871d dVar15 = (C6871d) it7.next();
                if (!dVar15.m1014b()) {
                    Object obj11 = dVar15.f25883c;
                    SpecialEffectsController.C6925d dVar16 = dVar15.f25881a;
                    SpecialEffectsController.C6925d dVar17 = dVar14;
                    boolean z8 = obj9 != null && (dVar16 == dVar8 || dVar16 == dVar17);
                    if (obj11 != null || z8) {
                        ViewGroup viewGroup = this.f26140a;
                        AtomicInteger atomicInteger = ViewCompat.f15283a;
                        if (!viewGroup.isLaidOut()) {
                            if (FragmentManager.m1076P(2)) {
                                StringBuilder T3 = outline.m3646T("SpecialEffectsController: Container ");
                                T3.append(this.f26140a);
                                T3.append(" has not been laid out. Completing operation ");
                                T3.append(dVar16);
                                str2 = str5;
                                Log.v(str2, T3.toString());
                            } else {
                                str2 = str5;
                            }
                            dVar15.m1015a();
                        } else {
                            it7 = it7;
                            s0Var4.mo848u(dVar15.f25881a.f26150c, l, dVar15.f25882b, new RunnableC6885k(this, dVar15));
                            dVar14 = dVar17;
                        }
                    } else {
                        str2 = str5;
                    }
                    str5 = str2;
                    dVar14 = dVar17;
                }
            }
            str = str5;
            ViewGroup viewGroup2 = this.f26140a;
            AtomicInteger atomicInteger2 = ViewCompat.f15283a;
            if (!viewGroup2.isLaidOut()) {
                z3 = false;
            } else {
                C6906q0.m871o(arrayList21, 4);
                ArrayList<String> n = s0Var4.m855n(arrayList18);
                s0Var4.mo866c(this.f26140a, l);
                s0Var4.m847v(this.f26140a, arrayList20, arrayList18, n, aVar7);
                z3 = false;
                C6906q0.m871o(arrayList21, 0);
                s0Var4.mo845x(obj9, arrayList20, arrayList18);
            }
            z2 = true;
        }
        boolean containsValue = hashMap.containsValue(Boolean.TRUE);
        ViewGroup viewGroup3 = this.f26140a;
        Context context = viewGroup3.getContext();
        ArrayList arrayList24 = new ArrayList();
        Iterator it8 = arrayList2.iterator();
        boolean z9 = z3;
        while (it8.hasNext()) {
            C6869b bVar5 = (C6869b) it8.next();
            if (bVar5.m1014b()) {
                bVar5.m1015a();
            } else {
                C6918t c3 = bVar5.m1016c(context);
                if (c3 == null) {
                    bVar5.m1015a();
                } else {
                    Animator animator = c3.f26123b;
                    if (animator == null) {
                        arrayList24.add(bVar5);
                    } else {
                        SpecialEffectsController.C6925d dVar18 = bVar5.f25881a;
                        Fragment mVar = dVar18.f26150c;
                        z4 = z3;
                        if (Boolean.TRUE.equals(hashMap.get(dVar18))) {
                            if (FragmentManager.m1076P(2)) {
                                Log.v(str, "Ignoring Animator set on " + mVar + " as this Fragment was involved in a Transition.");
                            }
                            bVar5.m1015a();
                            z3 = z4;
                        } else {
                            boolean z10 = dVar18.f26148a == cVar ? z2 : z4;
                            ArrayList arrayList25 = arrayList;
                            if (z10) {
                                arrayList25.remove(dVar18);
                            }
                            View view10 = mVar.f25994P;
                            viewGroup3.startViewTransition(view10);
                            hashMap = hashMap;
                            z9 = z2;
                            animator.addListener(new C6872d(this, viewGroup3, view10, z10, dVar18, bVar5));
                            animator.setTarget(view10);
                            animator.start();
                            bVar5.f25882b.m7559b(new C6874e(this, animator));
                            z3 = false;
                            z2 = z9;
                            arrayList = arrayList25;
                        }
                    }
                }
            }
            z4 = z3;
            z3 = z4;
        }
        ArrayList arrayList26 = arrayList;
        Iterator it9 = arrayList24.iterator();
        while (it9.hasNext()) {
            C6869b bVar6 = (C6869b) it9.next();
            SpecialEffectsController.C6925d dVar19 = bVar6.f25881a;
            Fragment mVar2 = dVar19.f26150c;
            if (containsValue) {
                if (FragmentManager.m1076P(2)) {
                    Log.v(str, "Ignoring Animation set on " + mVar2 + " as Animations cannot run alongside Transitions.");
                }
                bVar6.m1015a();
            } else if (z9) {
                if (FragmentManager.m1076P(2)) {
                    Log.v(str, "Ignoring Animation set on " + mVar2 + " as Animations cannot run alongside Animators.");
                }
                bVar6.m1015a();
            } else {
                View view11 = mVar2.f25994P;
                C6918t c4 = bVar6.m1016c(context);
                Objects.requireNonNull(c4);
                Animation animation = c4.f26122a;
                Objects.requireNonNull(animation);
                if (dVar19.f26148a != SpecialEffectsController.C6925d.EnumC6928c.REMOVED) {
                    view11.startAnimation(animation);
                    bVar6.m1015a();
                } else {
                    viewGroup3.startViewTransition(view11);
                    RunnableC6920u uVar = new RunnableC6920u(animation, viewGroup3, view11);
                    uVar.setAnimationListener(new animationAnimation$AnimationListenerC6876f(this, viewGroup3, view11, bVar6));
                    view11.startAnimation(uVar);
                }
                bVar6.f25882b.m7559b(new C6878g(this, view11, viewGroup3, bVar6));
            }
        }
        Iterator it10 = arrayList26.iterator();
        while (it10.hasNext()) {
            SpecialEffectsController.C6925d dVar20 = (SpecialEffectsController.C6925d) it10.next();
            dVar20.f26148a.m817a(dVar20.f26150c.f25994P);
        }
        arrayList26.clear();
    }

    /* renamed from: j */
    public void m1019j(ArrayList<View> arrayList, View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (!viewGroup.isTransitionGroup()) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        m1019j(arrayList, childAt);
                    }
                }
            } else if (!arrayList.contains(view)) {
                arrayList.add(viewGroup);
            }
        } else if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
    }

    /* renamed from: k */
    public void m1018k(Map<String, View> map, View view) {
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            map.put(transitionName, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    m1018k(map, childAt);
                }
            }
        }
    }

    /* renamed from: l */
    public void m1017l(ArrayMap<String, View> aVar, Collection<String> collection) {
        Iterator it = ((MapCollections.C5540b) aVar.entrySet()).iterator();
        while (true) {
            MapCollections.C5542d dVar = (MapCollections.C5542d) it;
            if (dVar.hasNext()) {
                dVar.next();
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                if (!collection.contains(((View) dVar.getValue()).getTransitionName())) {
                    dVar.remove();
                }
            } else {
                return;
            }
        }
    }
}
