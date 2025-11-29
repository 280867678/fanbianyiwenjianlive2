package com;

import android.transition.Transition;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ۢۢۖۖۢۢۖۢۢۢۢۖۢۖۢۖۢۖۖۢۢۖۢۖۖۢۢۢۢۖ */
/* renamed from: com.kE */
/* loaded from: classes6.dex */
public class C7982kE extends AbstractC7981kD {
    /* renamed from: a */
    public static boolean m43659a(Transition transition) {
        return !AbstractC7981kD.m43662a((List) transition.getTargetIds()) || !AbstractC7981kD.m43662a((List) transition.getTargetNames()) || !AbstractC7981kD.m43662a((List) transition.getTargetTypes());
    }

    @Override // com.AbstractC7981kD
    /* renamed from: a */
    public Object mo43658a(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // com.AbstractC7981kD
    /* renamed from: a */
    public void mo43657a(Object obj, View view, ArrayList<View> arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            View view2 = arrayList.get(i);
            int size2 = targets.size();
            if (!AbstractC7981kD.m43661a(targets, view2, size2)) {
                targets.add(view2);
                for (int i2 = size2; i2 < targets.size(); i2++) {
                    View view3 = targets.get(i2);
                    if (view3 instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) view3;
                        int childCount = viewGroup.getChildCount();
                        for (int i3 = 0; i3 < childCount; i3++) {
                            View childAt = viewGroup.getChildAt(i3);
                            if (!AbstractC7981kD.m43661a(targets, childAt, size2)) {
                                targets.add(childAt);
                            }
                        }
                    }
                }
            }
        }
        targets.add(view);
        arrayList.add(view);
        mo43655a(transitionSet, arrayList);
    }

    @Override // com.AbstractC7981kD
    /* renamed from: a */
    public void mo43656a(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((Transition) obj).addListener(new C7980kC(this, obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // com.AbstractC7981kD
    /* renamed from: a */
    public void mo43655a(Object obj, ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        if (transition != null) {
            int i = 0;
            if (transition instanceof TransitionSet) {
                TransitionSet transitionSet = (TransitionSet) transition;
                int transitionCount = transitionSet.getTransitionCount();
                while (i < transitionCount) {
                    mo43655a(transitionSet.getTransitionAt(i), arrayList);
                    i++;
                }
            } else if (!m43659a(transition) && AbstractC7981kD.m43662a((List) transition.getTargets())) {
                int size = arrayList.size();
                while (i < size) {
                    transition.addTarget(arrayList.get(i));
                    i++;
                }
            }
        }
    }

    @Override // com.AbstractC7981kD
    /* renamed from: a */
    public void mo43654a(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        List<View> targets;
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i < transitionCount) {
                mo43654a(transitionSet.getTransitionAt(i), arrayList, arrayList2);
                i++;
            }
        } else if (!m43659a(transition) && (targets = transition.getTargets()) != null && targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i < size) {
                transition.addTarget(arrayList2.get(i));
                i++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                transition.removeTarget(arrayList.get(size2));
            }
        }
    }
}
