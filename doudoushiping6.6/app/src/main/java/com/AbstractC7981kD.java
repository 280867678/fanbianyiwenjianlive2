package com;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: ۢۖۢۢۖۢۖۖۖۢۢۖۢۖۖۢۢۢۖۢۢۢۖۖۢۖۢۢۢۢ */
/* renamed from: com.kD */
/* loaded from: classes6.dex */
public abstract class AbstractC7981kD {
    /* renamed from: a */
    public static boolean m43662a(List list) {
        return list == null || list.isEmpty();
    }

    /* renamed from: a */
    public static boolean m43661a(List<View> list, View view, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (list.get(i2) == view) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public abstract Object mo43658a(Object obj);

    /* renamed from: a */
    public void m43664a(View view, Rect rect) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        rect.set(iArr[0], iArr[1], view.getWidth() + iArr[0], view.getHeight() + iArr[1]);
    }

    /* renamed from: a */
    public abstract void mo43657a(Object obj, View view, ArrayList<View> arrayList);

    /* renamed from: a */
    public abstract void mo43656a(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3);

    /* renamed from: a */
    public abstract void mo43655a(Object obj, ArrayList<View> arrayList);

    /* renamed from: a */
    public abstract void mo43654a(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList<android.view.View>, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.view.View, android.view.ViewGroup] */
    /* renamed from: a */
    public void m43663a(ArrayList<View> arrayList, View view) {
        boolean z;
        if (view.getVisibility() == 0) {
            if (view instanceof ViewGroup) {
                view = (ViewGroup) view;
                if (Build.VERSION.SDK_INT >= 21) {
                    z = view.isTransitionGroup();
                } else {
                    Boolean bool = (Boolean) view.getTag(C8532nS.tag_transition_group);
                    z = ((bool == null || !bool.booleanValue()) && view.getBackground() == null && C7558hJ.m44576e(view) == null) ? false : true;
                }
                if (!z) {
                    int childCount = view.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        m43663a((ArrayList<View>) arrayList, view.getChildAt(i));
                    }
                    return;
                }
            }
            arrayList.add(view);
        }
    }

    /* renamed from: a */
    public void m43660a(Map<String, View> map, View view) {
        if (view.getVisibility() == 0) {
            String e = C7558hJ.m44576e(view);
            if (e != null) {
                map.put(e, view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    m43660a(map, viewGroup.getChildAt(i));
                }
            }
        }
    }
}
