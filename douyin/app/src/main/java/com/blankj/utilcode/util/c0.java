package com.blankj.utilcode.util;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.annotation.AnimRes;
import androidx.annotation.AnimatorRes;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.g;
import androidx.fragment.app.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: FragmentUtils.java */
/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a  reason: collision with root package name */
    private static final int f3547a = 1;

    /* renamed from: b  reason: collision with root package name */
    private static final int f3548b = 2;

    /* renamed from: c  reason: collision with root package name */
    private static final int f3549c = 4;

    /* renamed from: d  reason: collision with root package name */
    private static final int f3550d = 8;
    private static final int e = 16;
    private static final int f = 32;
    private static final int g = 64;
    private static final String h = "args_id";
    private static final String i = "args_is_hide";
    private static final String j = "args_is_add_stack";
    private static final String k = "args_tag";

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FragmentUtils.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final int f3551a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f3552b;

        /* renamed from: c  reason: collision with root package name */
        final boolean f3553c;

        /* renamed from: d  reason: collision with root package name */
        final String f3554d;

        a(int i, boolean z, boolean z2) {
            this(i, null, z, z2);
        }

        a(int i, String str, boolean z, boolean z2) {
            this.f3551a = i;
            this.f3554d = str;
            this.f3552b = z;
            this.f3553c = z2;
        }
    }

    /* compiled from: FragmentUtils.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        final Fragment f3555a;

        /* renamed from: b  reason: collision with root package name */
        final List<b> f3556b;

        public b(Fragment fragment, List<b> list) {
            this.f3555a = fragment;
            this.f3556b = list;
        }

        public Fragment a() {
            return this.f3555a;
        }

        public List<b> b() {
            return this.f3556b;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f3555a.getClass().getSimpleName());
            sb.append("->");
            List<b> list = this.f3556b;
            sb.append((list == null || list.isEmpty()) ? "no child" : this.f3556b.toString());
            return sb.toString();
        }
    }

    /* compiled from: FragmentUtils.java */
    /* loaded from: classes.dex */
    public interface c {
        boolean a();
    }

    private c0() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static void a(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            a(gVar, fragment, i2, (String) null, false, false);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(@NonNull Fragment fragment, @NonNull Fragment fragment2) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'show' of type Fragment (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            a(fragment, Collections.singletonList(fragment2));
        } else {
            throw new NullPointerException("Argument 'hide' of type Fragment (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static List<b> c(@NonNull g gVar) {
        if (gVar != null) {
            return b(gVar, new ArrayList());
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void d(@NonNull Fragment fragment) {
        if (fragment != null) {
            a(fragment, true);
            a(4, fragment.getFragmentManager(), (Fragment) null, fragment);
            return;
        }
        throw new NullPointerException("Argument 'hide' of type Fragment (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void e(@NonNull Fragment fragment) {
        if (fragment != null) {
            a(32, fragment.getFragmentManager(), (Fragment) null, fragment);
            return;
        }
        throw new NullPointerException("Argument 'remove' of type Fragment (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void f(@NonNull Fragment fragment) {
        if (fragment != null) {
            a(fragment, false);
            a(2, fragment.getFragmentManager(), (Fragment) null, fragment);
            return;
        }
        throw new NullPointerException("Argument 'show' of type Fragment (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static Fragment g(@NonNull g gVar) {
        if (gVar != null) {
            return a(gVar, (Fragment) null, true);
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static Fragment h(@NonNull g gVar) {
        if (gVar != null) {
            return b(gVar, (Fragment) null, false);
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static Fragment i(@NonNull g gVar) {
        if (gVar != null) {
            return b(gVar, (Fragment) null, true);
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void j(@NonNull g gVar) {
        if (gVar != null) {
            List<Fragment> d2 = d(gVar);
            for (Fragment fragment : d2) {
                a(fragment, true);
            }
            a(4, gVar, (Fragment) null, (Fragment[]) d2.toArray(new Fragment[0]));
            return;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void k(@NonNull g gVar) {
        if (gVar != null) {
            a(gVar, true);
            return;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void l(@NonNull g gVar) {
        if (gVar != null) {
            b(gVar, true);
            return;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void m(@NonNull g gVar) {
        if (gVar != null) {
            a(32, gVar, (Fragment) null, (Fragment[]) d(gVar).toArray(new Fragment[0]));
            return;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void n(@NonNull g gVar) {
        if (gVar != null) {
            List<Fragment> d2 = d(gVar);
            for (Fragment fragment : d2) {
                a(fragment, false);
            }
            a(2, gVar, (Fragment) null, (Fragment[]) d2.toArray(new Fragment[0]));
            return;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static String c(Fragment fragment) {
        return fragment == null ? "null" : fragment.getClass().getSimpleName();
    }

    public static List<Fragment> e(@NonNull g gVar) {
        Bundle arguments;
        if (gVar != null) {
            List<Fragment> d2 = d(gVar);
            ArrayList arrayList = new ArrayList();
            for (Fragment fragment : d2) {
                if (!(fragment == null || (arguments = fragment.getArguments()) == null || !arguments.getBoolean(j))) {
                    arrayList.add(fragment);
                }
            }
            return arrayList;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void a(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, boolean z) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            a(gVar, fragment, i2, (String) null, z, false);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(@NonNull Fragment fragment, @NonNull Fragment fragment2, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'show' of type Fragment (#0 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            a(fragment, Collections.singletonList(fragment2), i2, i3, i4, i5);
        } else {
            throw new NullPointerException("Argument 'hide' of type Fragment (#1 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static List<Fragment> d(@NonNull g gVar) {
        if (gVar != null) {
            List<Fragment> e2 = gVar.e();
            return (e2 == null || e2.isEmpty()) ? Collections.emptyList() : e2;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static Fragment f(@NonNull g gVar) {
        if (gVar != null) {
            return a(gVar, (Fragment) null, false);
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void a(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, boolean z, boolean z2) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            a(gVar, fragment, i2, (String) null, z, z2);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            b(gVar, fragment, i2, (String) null, false);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            a(gVar, fragment, i2, null, false, i3, i4, 0, 0);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, boolean z) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            b(gVar, fragment, i2, (String) null, z);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, boolean z, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            a(gVar, fragment, i2, null, z, i3, i4, 0, 0);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            b(gVar, fragment, i2, null, false, i3, i4, 0, 0);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5, @AnimRes @AnimatorRes int i6) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 7, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            a(gVar, fragment, i2, null, false, i3, i4, i5, i6);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 7, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, boolean z, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            b(gVar, fragment, i2, null, z, i3, i4, 0, 0);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, boolean z, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5, @AnimRes @AnimatorRes int i6) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 8, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            a(gVar, fragment, i2, null, z, i3, i4, i5, i6);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 8, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5, @AnimRes @AnimatorRes int i6) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 7, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            b(gVar, fragment, i2, null, false, i3, i4, i5, i6);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 7, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, @NonNull View... viewArr) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment == null) {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (viewArr != null) {
            a(gVar, fragment, i2, (String) null, false, viewArr);
        } else {
            throw new NullPointerException("Argument 'sharedElements' of type View[] (#3 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, boolean z, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5, @AnimRes @AnimatorRes int i6) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 8, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            b(gVar, fragment, i2, null, z, i3, i4, i5, i6);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 8, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, View... viewArr) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            b(gVar, fragment, i2, (String) null, false, viewArr);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, boolean z, @NonNull View... viewArr) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment == null) {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (viewArr != null) {
            a(gVar, fragment, i2, (String) null, z, viewArr);
        } else {
            throw new NullPointerException("Argument 'sharedElements' of type View[] (#4 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, boolean z, View... viewArr) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            b(gVar, fragment, i2, (String) null, z, viewArr);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull g gVar, @NonNull List<Fragment> list, @IdRes int i2, int i3) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (list != null) {
            a(gVar, (Fragment[]) list.toArray(new Fragment[0]), i2, (String[]) null, i3);
        } else {
            throw new NullPointerException("Argument 'adds' of type List<Fragment> (#1 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, String str) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            b(gVar, fragment, i2, str, false);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull g gVar, @NonNull Fragment[] fragmentArr, @IdRes int i2, int i3) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragmentArr != null) {
            a(gVar, fragmentArr, i2, (String[]) null, i3);
        } else {
            throw new NullPointerException("Argument 'adds' of type Fragment[] (#1 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, String str, boolean z) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m a2 = gVar.a();
            a(fragment, new a(i2, str, false, z));
            a(16, gVar, a2, (Fragment) null, fragment);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, String str) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            a(gVar, fragment, i2, str, false, false);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, String str, boolean z) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            a(gVar, fragment, i2, str, z, false);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, String str, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            b(gVar, fragment, i2, str, false, i3, i4, 0, 0);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, String str, boolean z, boolean z2) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            a(fragment, new a(i2, str, z, z2));
            a(1, gVar, (Fragment) null, fragment);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, String str, boolean z, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 7, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            b(gVar, fragment, i2, str, z, i3, i4, 0, 0);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 7, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, String str, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5, @AnimRes @AnimatorRes int i6) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 8, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            b(gVar, fragment, i2, str, false, i3, i4, i5, i6);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 8, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, String str, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            a(gVar, fragment, i2, str, false, i3, i4, 0, 0);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, String str, boolean z, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5, @AnimRes @AnimatorRes int i6) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 9, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m a2 = gVar.a();
            a(fragment, new a(i2, str, false, z));
            a(a2, i3, i4, i5, i6);
            a(16, gVar, a2, (Fragment) null, fragment);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 9, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, String str, boolean z, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 7, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            a(gVar, fragment, i2, str, z, i3, i4, 0, 0);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 7, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, String str, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5, @AnimRes @AnimatorRes int i6) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 8, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            a(gVar, fragment, i2, str, false, i3, i4, i5, i6);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 8, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, String str, View... viewArr) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            b(gVar, fragment, i2, str, false, viewArr);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, String str, boolean z, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5, @AnimRes @AnimatorRes int i6) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 9, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m a2 = gVar.a();
            a(fragment, new a(i2, str, false, z));
            a(a2, i3, i4, i5, i6);
            a(1, gVar, a2, (Fragment) null, fragment);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 9, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, String str, boolean z, View... viewArr) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m a2 = gVar.a();
            a(fragment, new a(i2, str, false, z));
            a(a2, viewArr);
            a(16, gVar, a2, (Fragment) null, fragment);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, String str, @NonNull View... viewArr) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment == null) {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (viewArr != null) {
            a(gVar, fragment, i2, str, false, viewArr);
        } else {
            throw new NullPointerException("Argument 'sharedElements' of type View[] (#4 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(@NonNull g gVar, boolean z) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (gVar.c() > 0) {
            g.a b2 = gVar.b(0);
            if (z) {
                gVar.b(b2.a(), 1);
            } else {
                gVar.a(b2.a(), 1);
            }
        }
    }

    public static void a(@NonNull g gVar, @NonNull Fragment fragment, @IdRes int i2, String str, boolean z, @NonNull View... viewArr) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment == null) {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (viewArr != null) {
            m a2 = gVar.a();
            a(fragment, new a(i2, str, false, z));
            a(a2, viewArr);
            a(1, gVar, a2, (Fragment) null, fragment);
        } else {
            throw new NullPointerException("Argument 'sharedElements' of type View[] (#5 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(@NonNull Fragment fragment, boolean z) {
        if (fragment != null) {
            a(64, fragment.getFragmentManager(), z ? fragment : null, fragment);
            return;
        }
        throw new NullPointerException("Argument 'removeTo' of type Fragment (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    private static a b(Fragment fragment) {
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = Bundle.EMPTY;
        }
        return new a(arguments.getInt(h, fragment.getId()), arguments.getBoolean(i), arguments.getBoolean(j));
    }

    public static void a(@NonNull g gVar, @NonNull List<Fragment> list, @IdRes int i2, String[] strArr, int i3) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (list != null) {
            a(gVar, (Fragment[]) list.toArray(new Fragment[0]), i2, strArr, i3);
        } else {
            throw new NullPointerException("Argument 'adds' of type List<Fragment> (#1 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull g gVar, @NonNull Fragment[] fragmentArr, @IdRes int i2, String[] strArr, int i3) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragmentArr != null) {
            if (strArr == null) {
                int length = fragmentArr.length;
                int i4 = 0;
                while (i4 < length) {
                    a(fragmentArr[i4], new a(i2, null, i3 != i4, false));
                    i4++;
                }
            } else {
                int length2 = fragmentArr.length;
                int i5 = 0;
                while (i5 < length2) {
                    a(fragmentArr[i5], new a(i2, strArr[i5], i3 != i5, false));
                    i5++;
                }
            }
            a(1, gVar, (Fragment) null, fragmentArr);
        } else {
            throw new NullPointerException("Argument 'adds' of type Fragment[] (#1 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    private static Fragment b(@NonNull g gVar, Fragment fragment, boolean z) {
        if (gVar != null) {
            List<Fragment> d2 = d(gVar);
            for (int size = d2.size() - 1; size >= 0; size--) {
                Fragment fragment2 = d2.get(size);
                if (fragment2 != null && fragment2.isResumed() && fragment2.isVisible() && fragment2.getUserVisibleHint()) {
                    if (!z) {
                        return b(fragment2.getChildFragmentManager(), fragment2, false);
                    }
                    Bundle arguments = fragment2.getArguments();
                    if (arguments != null && arguments.getBoolean(j)) {
                        return b(fragment2.getChildFragmentManager(), fragment2, true);
                    }
                }
            }
            return fragment;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void a(int i2, @NonNull Fragment... fragmentArr) {
        if (fragmentArr != null) {
            a(fragmentArr[i2], fragmentArr);
            return;
        }
        throw new NullPointerException("Argument 'fragments' of type Fragment[] (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void a(@NonNull Fragment fragment, @NonNull Fragment... fragmentArr) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'show' of type Fragment (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragmentArr != null) {
            a(fragment, Arrays.asList(fragmentArr));
        } else {
            throw new NullPointerException("Argument 'hide' of type Fragment[] (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(int i2, @NonNull List<Fragment> list) {
        if (list != null) {
            a(list.get(i2), list);
            return;
        }
        throw new NullPointerException("Argument 'fragments' of type List<Fragment> (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static List<b> b(@NonNull g gVar) {
        if (gVar != null) {
            return a(gVar, new ArrayList());
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void a(@NonNull Fragment fragment, @NonNull List<Fragment> list) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'show' of type Fragment (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (list != null) {
            Iterator<Fragment> it = list.iterator();
            while (true) {
                boolean z = false;
                if (it.hasNext()) {
                    Fragment next = it.next();
                    if (next != fragment) {
                        z = true;
                    }
                    a(next, z);
                } else {
                    a(8, fragment.getFragmentManager(), fragment, (Fragment[]) list.toArray(new Fragment[0]));
                    return;
                }
            }
        } else {
            throw new NullPointerException("Argument 'hide' of type List<Fragment> (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    private static List<b> b(@NonNull g gVar, List<b> list) {
        Bundle arguments;
        if (gVar != null) {
            List<Fragment> d2 = d(gVar);
            for (int size = d2.size() - 1; size >= 0; size--) {
                Fragment fragment = d2.get(size);
                if (!(fragment == null || (arguments = fragment.getArguments()) == null || !arguments.getBoolean(j))) {
                    list.add(new b(fragment, b(fragment.getChildFragmentManager(), new ArrayList())));
                }
            }
            return list;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void a(int i2, @NonNull List<Fragment> list, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5, @AnimRes @AnimatorRes int i6) {
        if (list != null) {
            a(list.get(i2), list, i3, i4, i5, i6);
            return;
        }
        throw new NullPointerException("Argument 'fragments' of type List<Fragment> (#1 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void a(@NonNull Fragment fragment, @NonNull List<Fragment> list, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'show' of type Fragment (#0 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (list != null) {
            Iterator<Fragment> it = list.iterator();
            while (true) {
                boolean z = false;
                if (!it.hasNext()) {
                    break;
                }
                Fragment next = it.next();
                if (next != fragment) {
                    z = true;
                }
                a(next, z);
            }
            g fragmentManager = fragment.getFragmentManager();
            if (fragmentManager != null) {
                m a2 = fragmentManager.a();
                a(a2, i2, i3, i4, i5);
                a(8, fragmentManager, a2, fragment, (Fragment[]) list.toArray(new Fragment[0]));
            }
        } else {
            throw new NullPointerException("Argument 'hide' of type List<Fragment> (#1 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void b(@NonNull Fragment fragment, @DrawableRes int i2) {
        if (fragment != null) {
            View view = fragment.getView();
            if (view != null) {
                view.setBackgroundResource(i2);
                return;
            }
            return;
        }
        throw new NullPointerException("Argument 'fragment' of type Fragment (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void a(@NonNull Fragment fragment, @NonNull Fragment fragment2) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            a(fragment, fragment2, (String) null, false);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull Fragment fragment, @NonNull Fragment fragment2, boolean z) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            a(fragment, fragment2, (String) null, z);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull Fragment fragment, @NonNull Fragment fragment2, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            a(fragment, fragment2, (String) null, false, i2, i3, 0, 0);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull Fragment fragment, @NonNull Fragment fragment2, boolean z, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            a(fragment, fragment2, (String) null, z, i2, i3, 0, 0);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull Fragment fragment, @NonNull Fragment fragment2, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            a(fragment, fragment2, (String) null, false, i2, i3, i4, i5);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull Fragment fragment, @NonNull Fragment fragment2, boolean z, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 7, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            a(fragment, fragment2, (String) null, z, i2, i3, i4, i5);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 7, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull Fragment fragment, @NonNull Fragment fragment2, View... viewArr) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            a(fragment, fragment2, (String) null, false, viewArr);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull Fragment fragment, @NonNull Fragment fragment2, boolean z, View... viewArr) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            a(fragment, fragment2, (String) null, z, viewArr);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull Fragment fragment, @NonNull Fragment fragment2, String str) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            a(fragment, fragment2, str, false);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull Fragment fragment, @NonNull Fragment fragment2, String str, boolean z) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            g fragmentManager = fragment.getFragmentManager();
            if (fragmentManager != null) {
                b(fragmentManager, fragment2, b(fragment).f3551a, str, z);
            }
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull Fragment fragment, @NonNull Fragment fragment2, String str, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            a(fragment, fragment2, str, false, i2, i3, 0, 0);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull Fragment fragment, @NonNull Fragment fragment2, String str, boolean z, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            a(fragment, fragment2, str, z, i2, i3, 0, 0);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 6, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull Fragment fragment, @NonNull Fragment fragment2, String str, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 7, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            a(fragment, fragment2, str, false, i2, i3, i4, i5);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 7, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull Fragment fragment, @NonNull Fragment fragment2, String str, boolean z, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 8, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            g fragmentManager = fragment.getFragmentManager();
            if (fragmentManager != null) {
                b(fragmentManager, fragment2, b(fragment).f3551a, str, z, i2, i3, i4, i5);
            }
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 8, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull Fragment fragment, @NonNull Fragment fragment2, String str, View... viewArr) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            a(fragment, fragment2, str, false, viewArr);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull Fragment fragment, @NonNull Fragment fragment2, String str, boolean z, View... viewArr) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            g fragmentManager = fragment.getFragmentManager();
            if (fragmentManager != null) {
                b(fragmentManager, fragment2, b(fragment).f3551a, str, z, viewArr);
            }
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static void a(@NonNull g gVar, boolean z) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (z) {
            gVar.k();
        } else {
            gVar.j();
        }
    }

    public static void a(@NonNull g gVar, Class<? extends Fragment> cls, boolean z) {
        if (gVar != null) {
            a(gVar, cls, z, true);
            return;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(@NonNull g gVar, Class<? extends Fragment> cls, boolean z, boolean z2) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (z2) {
            gVar.b(cls.getName(), (int) z);
        } else {
            gVar.a(cls.getName(), z ? 1 : 0);
        }
    }

    private static void a(Fragment fragment, a aVar) {
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
            fragment.setArguments(arguments);
        }
        arguments.putInt(h, aVar.f3551a);
        arguments.putBoolean(i, aVar.f3552b);
        arguments.putBoolean(j, aVar.f3553c);
        arguments.putString(k, aVar.f3554d);
    }

    private static void a(Fragment fragment, boolean z) {
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
            fragment.setArguments(arguments);
        }
        arguments.putBoolean(i, z);
    }

    private static void a(int i2, @Nullable g gVar, Fragment fragment, Fragment... fragmentArr) {
        if (gVar != null) {
            a(i2, gVar, gVar.a(), fragment, fragmentArr);
        }
    }

    private static void a(int i2, @NonNull g gVar, m mVar, Fragment fragment, Fragment... fragmentArr) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#1 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (fragment == null || !fragment.isRemoving()) {
            int i3 = 0;
            if (i2 == 1) {
                int length = fragmentArr.length;
                while (i3 < length) {
                    Fragment fragment2 = fragmentArr[i3];
                    Bundle arguments = fragment2.getArguments();
                    if (arguments != null) {
                        String string = arguments.getString(k, fragment2.getClass().getName());
                        Fragment a2 = gVar.a(string);
                        if (a2 != null && a2.isAdded()) {
                            mVar.d(a2);
                        }
                        mVar.a(arguments.getInt(h), fragment2, string);
                        if (arguments.getBoolean(i)) {
                            mVar.c(fragment2);
                        }
                        if (arguments.getBoolean(j)) {
                            mVar.a(string);
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
            } else if (i2 == 2) {
                int length2 = fragmentArr.length;
                while (i3 < length2) {
                    mVar.f(fragmentArr[i3]);
                    i3++;
                }
            } else if (i2 == 4) {
                int length3 = fragmentArr.length;
                while (i3 < length3) {
                    mVar.c(fragmentArr[i3]);
                    i3++;
                }
            } else if (i2 == 8) {
                mVar.f(fragment);
                int length4 = fragmentArr.length;
                while (i3 < length4) {
                    Fragment fragment3 = fragmentArr[i3];
                    if (fragment3 != fragment) {
                        mVar.c(fragment3);
                    }
                    i3++;
                }
            } else if (i2 == 16) {
                Bundle arguments2 = fragmentArr[0].getArguments();
                if (arguments2 != null) {
                    String string2 = arguments2.getString(k, fragmentArr[0].getClass().getName());
                    mVar.b(arguments2.getInt(h), fragmentArr[0], string2);
                    if (arguments2.getBoolean(j)) {
                        mVar.a(string2);
                    }
                } else {
                    return;
                }
            } else if (i2 == 32) {
                int length5 = fragmentArr.length;
                while (i3 < length5) {
                    Fragment fragment4 = fragmentArr[i3];
                    if (fragment4 != fragment) {
                        mVar.d(fragment4);
                    }
                    i3++;
                }
            } else if (i2 == 64) {
                int length6 = fragmentArr.length - 1;
                while (true) {
                    if (length6 < 0) {
                        break;
                    }
                    Fragment fragment5 = fragmentArr[length6];
                    if (fragment5 != fragmentArr[0]) {
                        mVar.d(fragment5);
                        length6--;
                    } else if (fragment != null) {
                        mVar.d(fragment5);
                    }
                }
            }
            mVar.g();
            gVar.b();
        } else {
            Log.e("FragmentUtils", fragment.getClass().getName() + " is isRemoving");
        }
    }

    private static void a(m mVar, int i2, int i3, int i4, int i5) {
        mVar.a(i2, i3, i4, i5);
    }

    private static void a(m mVar, View... viewArr) {
        if (Build.VERSION.SDK_INT >= 21) {
            for (View view : viewArr) {
                mVar.a(view, view.getTransitionName());
            }
        }
    }

    private static Fragment a(@NonNull g gVar, Fragment fragment, boolean z) {
        if (gVar != null) {
            List<Fragment> d2 = d(gVar);
            for (int size = d2.size() - 1; size >= 0; size--) {
                Fragment fragment2 = d2.get(size);
                if (fragment2 != null) {
                    if (!z) {
                        return a(fragment2.getChildFragmentManager(), fragment2, false);
                    }
                    Bundle arguments = fragment2.getArguments();
                    if (arguments != null && arguments.getBoolean(j)) {
                        return a(fragment2.getChildFragmentManager(), fragment2, true);
                    }
                }
            }
            return fragment;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    private static List<b> a(@NonNull g gVar, List<b> list) {
        if (gVar != null) {
            List<Fragment> d2 = d(gVar);
            for (int size = d2.size() - 1; size >= 0; size--) {
                Fragment fragment = d2.get(size);
                if (fragment != null) {
                    list.add(new b(fragment, a(fragment.getChildFragmentManager(), new ArrayList())));
                }
            }
            return list;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static Fragment a(@NonNull g gVar, Class<? extends Fragment> cls) {
        if (gVar != null) {
            return gVar.a(cls.getName());
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static Fragment a(@NonNull g gVar, @NonNull String str) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (str != null) {
            return gVar.a(str);
        } else {
            throw new NullPointerException("Argument 'tag' of type String (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public static boolean a(@NonNull Fragment fragment) {
        if (fragment != null) {
            return fragment.isResumed() && fragment.isVisible() && fragment.getUserVisibleHint() && (fragment instanceof c) && ((c) fragment).a();
        }
        throw new NullPointerException("Argument 'fragment' of type Fragment (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static boolean a(@NonNull g gVar) {
        if (gVar != null) {
            List<Fragment> d2 = d(gVar);
            if (d2 != null && !d2.isEmpty()) {
                for (int size = d2.size() - 1; size >= 0; size--) {
                    Fragment fragment = d2.get(size);
                    if (fragment != null && fragment.isResumed() && fragment.isVisible() && fragment.getUserVisibleHint() && (fragment instanceof c) && ((c) fragment).a()) {
                        return true;
                    }
                }
            }
            return false;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void a(@NonNull Fragment fragment, @ColorInt int i2) {
        if (fragment != null) {
            View view = fragment.getView();
            if (view != null) {
                view.setBackgroundColor(i2);
                return;
            }
            return;
        }
        throw new NullPointerException("Argument 'fragment' of type Fragment (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void a(@NonNull Fragment fragment, Drawable drawable) {
        if (fragment != null) {
            View view = fragment.getView();
            if (view != null) {
                if (Build.VERSION.SDK_INT >= 16) {
                    view.setBackground(drawable);
                } else {
                    view.setBackgroundDrawable(drawable);
                }
            }
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }
}
