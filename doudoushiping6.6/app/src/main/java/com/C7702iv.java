package com;

import android.graphics.Rect;
import android.os.Build;
import android.transition.Transition;
import android.transition.TransitionSet;
import android.view.View;
import arm.g;
import arm.l1;
import arm.r0;
import arm.t1;
import arm.u0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* compiled from: ۢۖۢۖۖۖۢۢۢۢۢۢۢۢۢۢۖۖۢۢۢۢۖۖۢۖۖۖۖۖ */
/* renamed from: com.iv */
/* loaded from: classes6.dex */
public class C7702iv {

    /* renamed from: a */
    public static final int[] f25641a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8};

    /* renamed from: b */
    public static final AbstractC7981kD f25642b;

    /* renamed from: c */
    public static final AbstractC7981kD f25643c;

    static {
        AbstractC7981kD kDVar = null;
        f25642b = Build.VERSION.SDK_INT >= 21 ? new C7982kE() : null;
        try {
            kDVar = (AbstractC7981kD) Class.forName("androidx.transition.FragmentTransitionSupport").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
        }
        f25643c = kDVar;
    }

    /* renamed from: a */
    public static View m44053a(g<String, View> gVar, l1.a aVar, Object obj, boolean z) {
        ArrayList<String> arrayList;
        C8094mK mKVar = aVar.f25637c;
        if (obj == null || gVar == null || (arrayList = mKVar.f26327q) == null || arrayList.isEmpty()) {
            return null;
        }
        return (View) gVar.get((z ? mKVar.f26327q : mKVar.f26328r).get(0));
    }

    /* renamed from: a */
    public static void m44041a(ArrayList<View> arrayList, int i) {
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).setVisibility(i);
            }
        }
    }

    /* renamed from: a */
    public static void m44040a(ArrayList<View> arrayList, g<String, View> gVar, Collection<String> collection) {
        for (int i = gVar.f13289c - 1; i >= 0; i--) {
            View view = (View) gVar.m55389e(i);
            if (collection.contains(C7558hJ.m44576e(view))) {
                arrayList.add(view);
            }
        }
    }

    /* renamed from: b */
    public static g<String, View> m44039b(t1 t1Var, g<String, String> gVar, Object obj, l1.a aVar) {
        if (gVar.isEmpty() || obj == null) {
            gVar.clear();
            return null;
        }
        ComponentCallbacksC4668fJ fJVar = aVar.f25638d;
        C4569eW eWVar = new C4569eW();
        t1Var.m43660a(eWVar, fJVar.f13579I);
        C8094mK mKVar = aVar.f25640f;
        AbstractC4551eE.m55433a((Map) eWVar, (Collection<?>) (aVar.f25639e ? mKVar.f26328r : mKVar.f26327q));
        AbstractC4551eE.m55433a((Map) gVar, (Collection<?>) eWVar.keySet());
        return eWVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0038, code lost:
        if (r6.f13603k != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0074, code lost:
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0086, code lost:
        if (r6.f13571A == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0088, code lost:
        r12 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00eb A[ADDED_TO_REGION] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m44043a(arm.r0 r11, arm.r0.a r12, android.util.SparseArray<arm.l1.a> r13, boolean r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C7702iv.m44043a(com.mK, com.mI, android.util.SparseArray, boolean, boolean):void");
    }

    /* renamed from: a */
    public static void m44051a(u0 u0Var, u0 u0Var2, boolean z, g<String, View> gVar, boolean z2) {
        if (z) {
            C11232pc pcVar = u0Var2.f13583M;
        } else {
            C11232pc pcVar2 = u0Var.f13583M;
        }
    }

    /* renamed from: b */
    public static Object m44038b(AbstractC7981kD kDVar, ComponentCallbacksC4668fJ fJVar, boolean z) {
        Object obj = null;
        if (fJVar == null) {
            return null;
        }
        if (z) {
            C11232pc pcVar = fJVar.f13583M;
            if (pcVar != null && (obj = pcVar.f38414h) == ComponentCallbacksC4668fJ.f13570X) {
                obj = fJVar.m55147h();
            }
        } else {
            obj = fJVar.m55146i();
        }
        return kDVar.mo43658a(obj);
    }

    /* renamed from: a */
    public static boolean m44044a(t1 t1Var, List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            if (((C7982kE) t1Var) == null) {
                throw null;
            } else if (!(obj instanceof Transition)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static g<String, View> m44050a(t1 t1Var, g<String, String> gVar, Object obj, l1.a aVar) {
        View view = aVar.f25635a.f13579I;
        if (gVar.isEmpty() || obj == null || view == null) {
            gVar.clear();
            return null;
        }
        C4569eW eWVar = new C4569eW();
        t1Var.m43660a(eWVar, view);
        C8094mK mKVar = aVar.f25637c;
        ArrayList<String> arrayList = aVar.f25636b ? mKVar.f26327q : mKVar.f26328r;
        if (arrayList != null) {
            AbstractC4551eE.m55433a((Map) eWVar, (Collection<?>) arrayList);
            AbstractC4551eE.m55433a((Map) eWVar, (Collection<?>) gVar.values());
        }
        int i = gVar.f13289c;
        while (true) {
            i--;
            if (i < 0) {
                return eWVar;
            }
            if (!eWVar.containsKey((String) gVar.m55389e(i))) {
                gVar.m55390d(i);
            }
        }
    }

    /* renamed from: a */
    public static AbstractC7981kD m44052a(ComponentCallbacksC4668fJ fJVar, ComponentCallbacksC4668fJ fJVar2) {
        Object obj;
        Object obj2;
        Object obj3;
        ArrayList arrayList = new ArrayList();
        if (fJVar != null) {
            Object i = fJVar.m55146i();
            if (i != null) {
                arrayList.add(i);
            }
            C11232pc pcVar = fJVar.f13583M;
            if (pcVar == null) {
                obj2 = null;
            } else {
                obj2 = pcVar.f38414h;
                if (obj2 == ComponentCallbacksC4668fJ.f13570X) {
                    obj2 = fJVar.m55147h();
                }
            }
            if (obj2 != null) {
                arrayList.add(obj2);
            }
            C11232pc pcVar2 = fJVar.f13583M;
            if (pcVar2 == null) {
                obj3 = null;
            } else {
                obj3 = pcVar2.f38418l;
                if (obj3 == ComponentCallbacksC4668fJ.f13570X) {
                    obj3 = fJVar.m55142m();
                }
            }
            if (obj3 != null) {
                arrayList.add(obj3);
            }
        }
        if (fJVar2 != null) {
            Object h = fJVar2.m55147h();
            if (h != null) {
                arrayList.add(h);
            }
            C11232pc pcVar3 = fJVar2.f13583M;
            if (pcVar3 == null) {
                obj = null;
            } else {
                obj = pcVar3.f38416j;
                if (obj == ComponentCallbacksC4668fJ.f13570X) {
                    obj = fJVar2.m55146i();
                }
            }
            if (obj != null) {
                arrayList.add(obj);
            }
            Object m = fJVar2.m55142m();
            if (m != null) {
                arrayList.add(m);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        AbstractC7981kD kDVar = f25642b;
        if (kDVar != null && m44044a((t1) kDVar, (List<Object>) arrayList)) {
            return f25642b;
        }
        AbstractC7981kD kDVar2 = f25643c;
        if (kDVar2 != null && m44044a((t1) kDVar2, (List<Object>) arrayList)) {
            return f25643c;
        }
        if (f25642b == null && f25643c == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    /* renamed from: a */
    public static ArrayList<View> m44047a(t1 t1Var, Object obj, u0 u0Var, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View view2 = u0Var.f13579I;
        if (view2 != null) {
            t1Var.m43663a(arrayList2, view2);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        t1Var.mo43655a(obj, arrayList2);
        return arrayList2;
    }

    /* renamed from: a */
    public static Object m44048a(AbstractC7981kD kDVar, ComponentCallbacksC4668fJ fJVar, boolean z) {
        Object obj = null;
        if (fJVar == null) {
            return null;
        }
        if (z) {
            C11232pc pcVar = fJVar.f13583M;
            if (pcVar != null && (obj = pcVar.f38416j) == ComponentCallbacksC4668fJ.f13570X) {
                obj = fJVar.m55146i();
            }
        } else {
            obj = fJVar.m55147h();
        }
        return kDVar.mo43658a(obj);
    }

    /* renamed from: a */
    public static Object m44049a(AbstractC7981kD kDVar, ComponentCallbacksC4668fJ fJVar, ComponentCallbacksC4668fJ fJVar2, boolean z) {
        Object obj;
        if (fJVar == null || fJVar2 == null) {
            return null;
        }
        if (z) {
            C11232pc pcVar = fJVar2.f13583M;
            if (pcVar == null) {
                obj = null;
            } else {
                obj = pcVar.f38418l;
                if (obj == ComponentCallbacksC4668fJ.f13570X) {
                    obj = fJVar2.m55142m();
                }
            }
        } else {
            obj = fJVar.m55142m();
        }
        Object a = kDVar.mo43658a(obj);
        if (a == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) a);
        return transitionSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0049  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object m44045a(com.AbstractC7981kD r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, com.ComponentCallbacksC4668fJ r5, boolean r6) {
        /*
            r0 = 1
            if (r2 == 0) goto L25
            if (r3 == 0) goto L25
            if (r5 == 0) goto L25
            if (r6 == 0) goto L17
            com.pc r5 = r5.f13583M
            if (r5 == 0) goto L25
            java.lang.Boolean r5 = r5.f38419m
            if (r5 != 0) goto L12
            goto L25
        L12:
            boolean r5 = r5.booleanValue()
            goto L26
        L17:
            com.pc r5 = r5.f13583M
            if (r5 == 0) goto L25
            java.lang.Boolean r5 = r5.f38420n
            if (r5 != 0) goto L20
            goto L25
        L20:
            boolean r5 = r5.booleanValue()
            goto L26
        L25:
            r5 = 1
        L26:
            r6 = 0
            com.kE r1 = (com.C7982kE) r1
            if (r5 == 0) goto L49
            if (r1 == 0) goto L48
            android.transition.TransitionSet r1 = new android.transition.TransitionSet
            r1.<init>()
            if (r3 == 0) goto L39
            android.transition.Transition r3 = (android.transition.Transition) r3
            r1.addTransition(r3)
        L39:
            if (r2 == 0) goto L40
            android.transition.Transition r2 = (android.transition.Transition) r2
            r1.addTransition(r2)
        L40:
            if (r4 == 0) goto L7f
            android.transition.Transition r4 = (android.transition.Transition) r4
            r1.addTransition(r4)
            goto L7f
        L48:
            throw r6
        L49:
            if (r1 == 0) goto L80
            android.transition.Transition r3 = (android.transition.Transition) r3
            android.transition.Transition r2 = (android.transition.Transition) r2
            android.transition.Transition r4 = (android.transition.Transition) r4
            if (r3 == 0) goto L67
            if (r2 == 0) goto L67
            android.transition.TransitionSet r1 = new android.transition.TransitionSet
            r1.<init>()
            android.transition.TransitionSet r1 = r1.addTransition(r3)
            android.transition.TransitionSet r1 = r1.addTransition(r2)
            android.transition.TransitionSet r6 = r1.setOrdering(r0)
            goto L6e
        L67:
            if (r3 == 0) goto L6b
            r6 = r3
            goto L6e
        L6b:
            if (r2 == 0) goto L6e
            r6 = r2
        L6e:
            if (r4 == 0) goto L7e
            android.transition.TransitionSet r1 = new android.transition.TransitionSet
            r1.<init>()
            if (r6 == 0) goto L7a
            r1.addTransition(r6)
        L7a:
            r1.addTransition(r4)
            goto L7f
        L7e:
            r1 = r6
        L7f:
            return r1
        L80:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C7702iv.m44045a(com.kD, java.lang.Object, java.lang.Object, java.lang.Object, com.fJ, boolean):java.lang.Object");
    }

    /* renamed from: a */
    public static void m44046a(t1 t1Var, Object obj, Object obj2, g<String, View> gVar, boolean z, r0 r0Var) {
        ArrayList<String> arrayList = r0Var.f26327q;
        if (arrayList != null && !arrayList.isEmpty()) {
            View view = (View) gVar.get((z ? r0Var.f26328r : r0Var.f26327q).get(0));
            C7982kE kEVar = (C7982kE) t1Var;
            if (kEVar != null) {
                if (view != null) {
                    Rect rect = new Rect();
                    kEVar.m43664a(view, rect);
                    ((Transition) obj).setEpicenterCallback(new C7960jj(kEVar, rect));
                }
                if (obj2 != null && view != null) {
                    Rect rect2 = new Rect();
                    kEVar.m43664a(view, rect2);
                    ((Transition) obj2).setEpicenterCallback(new C7960jj(kEVar, rect2));
                    return;
                }
                return;
            }
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x048d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x022f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m44042a(arm.z0 r39, java.util.ArrayList<arm.r0> r40, java.util.ArrayList<java.lang.Boolean> r41, int r42, int r43, boolean r44) {
        /*
            Method dump skipped, instructions count: 1186
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C7702iv.m44042a(com.tp, java.util.ArrayList, java.util.ArrayList, int, int, boolean):void");
    }
}
