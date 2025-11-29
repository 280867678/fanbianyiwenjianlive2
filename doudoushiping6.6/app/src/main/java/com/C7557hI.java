package com;

import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: ۢۖۖۢۢۢۢۢۢۖۖۢۢۖۖۖۖۢۖۢۖۢۢۖۢۢۖۖۖۢ */
/* renamed from: com.hI */
/* loaded from: classes6.dex */
public class C7557hI {

    /* renamed from: d */
    public static final ArrayList<WeakReference<View>> f25273d = new ArrayList<>();

    /* renamed from: a */
    public WeakHashMap<View, Boolean> f25274a = null;

    /* renamed from: b */
    public SparseArray<WeakReference<View>> f25275b = null;

    /* renamed from: c */
    public WeakReference<KeyEvent> f25276c = null;

    /* renamed from: a */
    public static C7557hI m44598a(View view) {
        C7557hI hIVar = (C7557hI) view.getTag(C8532nS.tag_unhandled_key_event_manager);
        if (hIVar != null) {
            return hIVar;
        }
        C7557hI hIVar2 = new C7557hI();
        view.setTag(C8532nS.tag_unhandled_key_event_manager, hIVar2);
        return hIVar2;
    }

    /* renamed from: a */
    public final View m44597a(View view, KeyEvent keyEvent) {
        WeakHashMap<View, Boolean> weakHashMap = this.f25274a;
        if (weakHashMap != null && weakHashMap.containsKey(view)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View a = m44597a(viewGroup.getChildAt(childCount), keyEvent);
                    if (a != null) {
                        return a;
                    }
                }
            }
            if (m44596b(view, keyEvent)) {
                return view;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final void m44599a() {
        WeakHashMap<View, Boolean> weakHashMap = this.f25274a;
        if (weakHashMap != null) {
            weakHashMap.clear();
        }
        if (!f25273d.isEmpty()) {
            synchronized (f25273d) {
                if (this.f25274a == null) {
                    this.f25274a = new WeakHashMap<>();
                }
                for (int size = f25273d.size() - 1; size >= 0; size--) {
                    View view = f25273d.get(size).get();
                    if (view == null) {
                        f25273d.remove(size);
                    } else {
                        this.f25274a.put(view, Boolean.TRUE);
                        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                            this.f25274a.put((View) parent, Boolean.TRUE);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final boolean m44596b(View view, KeyEvent keyEvent) {
        ArrayList arrayList = (ArrayList) view.getTag(C8532nS.tag_unhandled_key_listeners);
        if (arrayList == null) {
            return false;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((AbstractC7556hH) arrayList.get(size)).m44600a(view, keyEvent)) {
                return true;
            }
        }
        return false;
    }
}
