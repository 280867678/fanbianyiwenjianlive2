package com.trend.lazyinject.lib;

import android.content.Context;
import com.trend.lazyinject.lib.weave.FieldGetHook;

/* loaded from: classes2.dex */
public class LazyInject {

    /* renamed from: a */
    public static Context f33957a;

    /* renamed from: a */
    public static void m7439a(Context context) {
        f33957a = context;
        FieldGetHook.m7391a(new FieldGetHook.HookInter() { // from class: com.trend.lazyinject.lib.LazyInject.1
        });
    }

    /* renamed from: a */
    public static Context m7440a() {
        return f33957a;
    }
}
