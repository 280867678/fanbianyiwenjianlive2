package com.p262mh.webappStart.util;

import android.app.Activity;
import java.util.Iterator;
import java.util.Stack;

/* renamed from: com.mh.webappStart.util.a */
/* loaded from: classes4.dex */
public class C8220a {

    /* renamed from: b */
    private static C8220a f26432b;

    /* renamed from: a */
    private Stack<Activity> f26433a;

    private C8220a() {
    }

    /* renamed from: a */
    public static C8220a m43414a() {
        if (f26432b == null) {
            f26432b = new C8220a();
        }
        return f26432b;
    }

    /* renamed from: a */
    public void m43413a(Activity activity) {
        if (this.f26433a == null) {
            this.f26433a = new Stack<>();
        }
        this.f26433a.add(activity);
    }

    /* renamed from: b */
    public void m43411b(Activity activity) {
        if (this.f26433a.contains(activity)) {
            this.f26433a.remove(activity);
        }
    }

    /* renamed from: c */
    public void m43409c(Activity activity) {
        if (activity != null && !activity.isFinishing()) {
            this.f26433a.remove(activity);
            activity.finish();
        }
    }

    /* renamed from: a */
    public void m43412a(Class<?> cls) {
        Iterator<Activity> it2 = this.f26433a.iterator();
        while (it2.hasNext()) {
            Activity next = it2.next();
            if (next.getClass().equals(cls)) {
                m43409c(next);
                return;
            }
        }
    }

    /* renamed from: b */
    public Activity m43410b(Class<?> cls) {
        Stack<Activity> stack = this.f26433a;
        if (stack == null) {
            return null;
        }
        Iterator<Activity> it2 = stack.iterator();
        while (it2.hasNext()) {
            Activity next = it2.next();
            if (next.getClass().equals(cls)) {
                return next;
            }
        }
        return null;
    }
}
