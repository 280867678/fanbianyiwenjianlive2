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
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.blankj.utilcode.util.y */
/* loaded from: classes.dex */
public final class FragmentUtils {

    /* renamed from: a */
    private static final int f11144a = 1;

    /* renamed from: b */
    private static final int f11145b = 2;

    /* renamed from: c */
    private static final int f11146c = 4;

    /* renamed from: d */
    private static final int f11147d = 8;

    /* renamed from: e */
    private static final int f11148e = 16;

    /* renamed from: f */
    private static final int f11149f = 32;

    /* renamed from: g */
    private static final int f11150g = 64;

    /* renamed from: h */
    private static final String f11151h = "args_id";

    /* renamed from: i */
    private static final String f11152i = "args_is_hide";

    /* renamed from: j */
    private static final String f11153j = "args_is_add_stack";

    /* renamed from: k */
    private static final String f11154k = "args_tag";

    /* compiled from: FragmentUtils.java */
    /* renamed from: com.blankj.utilcode.util.y$c */
    /* loaded from: classes.dex */
    public interface AbstractC1730c {
        /* renamed from: a */
        boolean m25647a();
    }

    private FragmentUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m25720a(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25711a(gVar, fragment, i, (String) null, false, false);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25708a(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, boolean z) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25711a(gVar, fragment, i, (String) null, z, false);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25705a(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, boolean z, boolean z2) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25711a(gVar, fragment, i, (String) null, z, z2);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25719a(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25712a(gVar, fragment, i, null, false, i2, i3, 0, 0);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25707a(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, boolean z, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25712a(gVar, fragment, i, null, z, i2, i3, 0, 0);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25718a(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25712a(gVar, fragment, i, null, false, i2, i3, i4, i5);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25706a(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, boolean z, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 8, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25712a(gVar, fragment, i, null, z, i2, i3, i4, i5);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 8, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25703a(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, @NonNull View... viewArr) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment == null) {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (viewArr != null) {
            m25710a(gVar, fragment, i, (String) null, false, viewArr);
        } else {
            throw new NullPointerException("Argument 'sharedElements' of type View[] (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25704a(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, boolean z, @NonNull View... viewArr) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment == null) {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (viewArr != null) {
            m25710a(gVar, fragment, i, (String) null, z, viewArr);
        } else {
            throw new NullPointerException("Argument 'sharedElements' of type View[] (#4 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25697a(@NonNull FragmentManager gVar, @NonNull List<Fragment> list, @IdRes int i, int i2) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (list != null) {
            m25693a(gVar, (Fragment[]) list.toArray(new Fragment[0]), i, (String[]) null, i2);
        } else {
            throw new NullPointerException("Argument 'adds' of type List<Fragment> (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25694a(@NonNull FragmentManager gVar, @NonNull Fragment[] fragmentArr, @IdRes int i, int i2) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragmentArr != null) {
            m25693a(gVar, fragmentArr, i, (String[]) null, i2);
        } else {
            throw new NullPointerException("Argument 'adds' of type Fragment[] (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25717a(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, String str) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25711a(gVar, fragment, i, str, false, false);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25714a(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, String str, boolean z) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25711a(gVar, fragment, i, str, z, false);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25711a(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, String str, boolean z, boolean z2) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25726a(fragment, new C1728a(i, str, z, z2));
            m25721a(gVar, 1, (Fragment) null, fragment);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25716a(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, String str, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25712a(gVar, fragment, i, str, false, i2, i3, 0, 0);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25713a(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, String str, boolean z, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25712a(gVar, fragment, i, str, z, i2, i3, 0, 0);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25715a(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, String str, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 8, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25712a(gVar, fragment, i, str, false, i2, i3, i4, i5);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 8, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25712a(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, String str, boolean z, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 9, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            FragmentTransaction a = gVar.mo33999a();
            m25726a(fragment, new C1728a(i, str, false, z));
            m25692a(a, i2, i3, i4, i5);
            m25748a(1, gVar, a, (Fragment) null, fragment);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 9, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25709a(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, String str, @NonNull View... viewArr) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment == null) {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (viewArr != null) {
            m25710a(gVar, fragment, i, str, false, viewArr);
        } else {
            throw new NullPointerException("Argument 'sharedElements' of type View[] (#4 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25710a(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, String str, boolean z, @NonNull View... viewArr) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment == null) {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (viewArr != null) {
            FragmentTransaction a = gVar.mo33999a();
            m25726a(fragment, new C1728a(i, str, false, z));
            m25691a(a, viewArr);
            m25748a(1, gVar, a, (Fragment) null, fragment);
        } else {
            throw new NullPointerException("Argument 'sharedElements' of type View[] (#5 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25696a(@NonNull FragmentManager gVar, @NonNull List<Fragment> list, @IdRes int i, String[] strArr, int i2) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (list != null) {
            m25693a(gVar, (Fragment[]) list.toArray(new Fragment[0]), i, strArr, i2);
        } else {
            throw new NullPointerException("Argument 'adds' of type List<Fragment> (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25693a(@NonNull FragmentManager gVar, @NonNull Fragment[] fragmentArr, @IdRes int i, String[] strArr, int i2) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragmentArr != null) {
            if (strArr == null) {
                int length = fragmentArr.length;
                int i3 = 0;
                while (i3 < length) {
                    m25726a(fragmentArr[i3], new C1728a(i, null, i2 != i3, false));
                    i3++;
                }
            } else {
                int length2 = fragmentArr.length;
                int i4 = 0;
                while (i4 < length2) {
                    m25726a(fragmentArr[i4], new C1728a(i, strArr[i4], i2 != i4, false));
                    i4++;
                }
            }
            m25721a(gVar, 1, (Fragment) null, fragmentArr);
        } else {
            throw new NullPointerException("Argument 'adds' of type Fragment[] (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25745a(@NonNull Fragment fragment) {
        if (fragment != null) {
            m25687b(fragment, false);
            m25721a(fragment.getFragmentManager(), 2, (Fragment) null, fragment);
            return;
        }
        throw new NullPointerException("Argument 'show' of type Fragment (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m25722a(@NonNull FragmentManager gVar) {
        if (gVar != null) {
            List<Fragment> j = m25654j(gVar);
            for (Fragment fragment : j) {
                m25687b(fragment, false);
            }
            m25721a(gVar, 2, (Fragment) null, (Fragment[]) j.toArray(new Fragment[0]));
            return;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static void m25690b(@NonNull Fragment fragment) {
        if (fragment != null) {
            m25687b(fragment, true);
            m25721a(fragment.getFragmentManager(), 4, (Fragment) null, fragment);
            return;
        }
        throw new NullPointerException("Argument 'hide' of type Fragment (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static void m25686b(@NonNull FragmentManager gVar) {
        if (gVar != null) {
            List<Fragment> j = m25654j(gVar);
            for (Fragment fragment : j) {
                m25687b(fragment, true);
            }
            m25721a(gVar, 4, (Fragment) null, (Fragment[]) j.toArray(new Fragment[0]));
            return;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m25747a(int i, @NonNull List<Fragment> list) {
        if (list != null) {
            m25725a(list.get(i), list);
            return;
        }
        throw new NullPointerException("Argument 'fragments' of type List<Fragment> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m25725a(@NonNull Fragment fragment, @NonNull List<Fragment> list) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'show' of type Fragment (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (list != null) {
            Iterator<Fragment> it = list.iterator();
            while (true) {
                boolean z = false;
                if (it.hasNext()) {
                    Fragment next = it.next();
                    if (next != fragment) {
                        z = true;
                    }
                    m25687b(next, z);
                } else {
                    m25721a(fragment.getFragmentManager(), 8, fragment, (Fragment[]) list.toArray(new Fragment[0]));
                    return;
                }
            }
        } else {
            throw new NullPointerException("Argument 'hide' of type List<Fragment> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25746a(int i, @NonNull Fragment... fragmentArr) {
        if (fragmentArr != null) {
            m25723a(fragmentArr[i], fragmentArr);
            return;
        }
        throw new NullPointerException("Argument 'fragments' of type Fragment[] (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m25723a(@NonNull Fragment fragment, @NonNull Fragment... fragmentArr) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'show' of type Fragment (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragmentArr != null) {
            int length = fragmentArr.length;
            for (int i = 0; i < length; i++) {
                Fragment fragment2 = fragmentArr[i];
                m25687b(fragment2, fragment2 != fragment);
            }
            m25721a(fragment.getFragmentManager(), 8, fragment, fragmentArr);
        } else {
            throw new NullPointerException("Argument 'hide' of type Fragment[] (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25742a(@NonNull Fragment fragment, @NonNull Fragment fragment2) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'show' of type Fragment (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m25687b(fragment, false);
            m25687b(fragment2, true);
            m25721a(fragment.getFragmentManager(), 8, fragment, fragment2);
        } else {
            throw new NullPointerException("Argument 'hide' of type Fragment (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m25688b(@NonNull Fragment fragment, @NonNull Fragment fragment2) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m25736a(fragment, fragment2, (String) null, false);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25731a(@NonNull Fragment fragment, @NonNull Fragment fragment2, boolean z) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m25736a(fragment, fragment2, (String) null, z);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25741a(@NonNull Fragment fragment, @NonNull Fragment fragment2, @AnimRes @AnimatorRes int i, @AnimRes @AnimatorRes int i2) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m25734a(fragment, fragment2, (String) null, false, i, i2, 0, 0);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25730a(@NonNull Fragment fragment, @NonNull Fragment fragment2, boolean z, @AnimRes @AnimatorRes int i, @AnimRes @AnimatorRes int i2) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m25734a(fragment, fragment2, (String) null, z, i, i2, 0, 0);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25740a(@NonNull Fragment fragment, @NonNull Fragment fragment2, @AnimRes @AnimatorRes int i, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m25734a(fragment, fragment2, (String) null, false, i, i2, i3, i4);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25729a(@NonNull Fragment fragment, @NonNull Fragment fragment2, boolean z, @AnimRes @AnimatorRes int i, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m25734a(fragment, fragment2, (String) null, z, i, i2, i3, i4);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25727a(@NonNull Fragment fragment, @NonNull Fragment fragment2, View... viewArr) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m25733a(fragment, fragment2, (String) null, false, viewArr);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25728a(@NonNull Fragment fragment, @NonNull Fragment fragment2, boolean z, View... viewArr) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m25733a(fragment, fragment2, (String) null, z, viewArr);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m25685b(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25679b(gVar, fragment, i, (String) null, false);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m25674b(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, boolean z) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25679b(gVar, fragment, i, (String) null, z);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m25684b(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25677b(gVar, fragment, i, null, false, i2, i3, 0, 0);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m25673b(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, boolean z, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25677b(gVar, fragment, i, null, z, i2, i3, 0, 0);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m25683b(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25677b(gVar, fragment, i, null, false, i2, i3, i4, i5);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m25672b(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, boolean z, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 8, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25677b(gVar, fragment, i, null, z, i2, i3, i4, i5);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 8, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m25670b(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, View... viewArr) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25676b(gVar, fragment, i, (String) null, false, viewArr);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m25671b(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, boolean z, View... viewArr) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25676b(gVar, fragment, i, (String) null, z, viewArr);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25739a(@NonNull Fragment fragment, @NonNull Fragment fragment2, String str) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m25736a(fragment, fragment2, str, false);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25736a(@NonNull Fragment fragment, @NonNull Fragment fragment2, String str, boolean z) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            FragmentManager fragmentManager = fragment.getFragmentManager();
            if (fragmentManager != null) {
                m25679b(fragmentManager, fragment2, m25659f(fragment).f11155a, str, z);
            }
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25738a(@NonNull Fragment fragment, @NonNull Fragment fragment2, String str, @AnimRes @AnimatorRes int i, @AnimRes @AnimatorRes int i2) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m25734a(fragment, fragment2, str, false, i, i2, 0, 0);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25735a(@NonNull Fragment fragment, @NonNull Fragment fragment2, String str, boolean z, @AnimRes @AnimatorRes int i, @AnimRes @AnimatorRes int i2) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m25734a(fragment, fragment2, str, z, i, i2, 0, 0);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25737a(@NonNull Fragment fragment, @NonNull Fragment fragment2, String str, @AnimRes @AnimatorRes int i, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m25734a(fragment, fragment2, str, false, i, i2, i3, i4);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25734a(@NonNull Fragment fragment, @NonNull Fragment fragment2, String str, boolean z, @AnimRes @AnimatorRes int i, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 8, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            FragmentManager fragmentManager = fragment.getFragmentManager();
            if (fragmentManager != null) {
                m25677b(fragmentManager, fragment2, m25659f(fragment).f11155a, str, z, i, i2, i3, i4);
            }
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 8, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25732a(@NonNull Fragment fragment, @NonNull Fragment fragment2, String str, View... viewArr) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m25733a(fragment, fragment2, str, false, viewArr);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m25733a(@NonNull Fragment fragment, @NonNull Fragment fragment2, String str, boolean z, View... viewArr) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            FragmentManager fragmentManager = fragment.getFragmentManager();
            if (fragmentManager != null) {
                m25676b(fragmentManager, fragment2, m25659f(fragment).f11155a, str, z, viewArr);
            }
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m25682b(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, String str) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25679b(gVar, fragment, i, str, false);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m25679b(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, String str, boolean z) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            FragmentTransaction a = gVar.mo33999a();
            m25726a(fragment, new C1728a(i, str, false, z));
            m25748a(16, gVar, a, (Fragment) null, fragment);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m25681b(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, String str, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25677b(gVar, fragment, i, str, false, i2, i3, 0, 0);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m25678b(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, String str, boolean z, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25677b(gVar, fragment, i, str, z, i2, i3, 0, 0);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m25680b(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, String str, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 8, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25677b(gVar, fragment, i, str, false, i2, i3, i4, i5);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 8, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m25677b(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, String str, boolean z, @AnimRes @AnimatorRes int i2, @AnimRes @AnimatorRes int i3, @AnimRes @AnimatorRes int i4, @AnimRes @AnimatorRes int i5) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 9, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            FragmentTransaction a = gVar.mo33999a();
            m25726a(fragment, new C1728a(i, str, false, z));
            m25692a(a, i2, i3, i4, i5);
            m25748a(16, gVar, a, (Fragment) null, fragment);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 9, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m25675b(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, String str, View... viewArr) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m25676b(gVar, fragment, i, str, false, viewArr);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m25676b(@NonNull FragmentManager gVar, @NonNull Fragment fragment, @IdRes int i, String str, boolean z, View... viewArr) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            FragmentTransaction a = gVar.mo33999a();
            m25726a(fragment, new C1728a(i, str, false, z));
            m25691a(a, viewArr);
            m25748a(16, gVar, a, (Fragment) null, fragment);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: c */
    public static void m25666c(@NonNull FragmentManager gVar) {
        if (gVar != null) {
            m25695a(gVar, true);
            return;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m25695a(@NonNull FragmentManager gVar, boolean z) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            gVar.mo33927e();
        } else {
            gVar.mo33933d();
        }
    }

    /* renamed from: a */
    public static void m25701a(@NonNull FragmentManager gVar, Class<? extends Fragment> cls, boolean z) {
        if (gVar != null) {
            m25700a(gVar, cls, z, true);
            return;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m25700a(@NonNull FragmentManager gVar, Class<? extends Fragment> cls, boolean z, boolean z2) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z2) {
            gVar.mo33944b(cls.getName(), (int) z);
        } else {
            gVar.mo33965a(cls.getName(), z ? 1 : 0);
        }
    }

    /* renamed from: d */
    public static void m25663d(@NonNull FragmentManager gVar) {
        if (gVar != null) {
            m25668b(gVar, true);
            return;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static void m25668b(@NonNull FragmentManager gVar, boolean z) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (gVar.mo33923f() > 0) {
            FragmentManager.AbstractC0576a b = gVar.mo33958b(0);
            if (z) {
                gVar.mo33957b(b.mo34020a(), 1);
            } else {
                gVar.mo33995a(b.mo34020a(), 1);
            }
        }
    }

    /* renamed from: c */
    public static void m25667c(@NonNull Fragment fragment) {
        if (fragment != null) {
            m25721a(fragment.getFragmentManager(), 32, (Fragment) null, fragment);
            return;
        }
        throw new NullPointerException("Argument 'remove' of type Fragment (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m25724a(@NonNull Fragment fragment, boolean z) {
        if (fragment != null) {
            m25721a(fragment.getFragmentManager(), 64, z ? fragment : null, fragment);
            return;
        }
        throw new NullPointerException("Argument 'removeTo' of type Fragment (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public static void m25660e(@NonNull FragmentManager gVar) {
        if (gVar != null) {
            m25721a(gVar, 32, (Fragment) null, (Fragment[]) m25654j(gVar).toArray(new Fragment[0]));
            return;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    private static void m25726a(Fragment fragment, C1728a aVar) {
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
            fragment.setArguments(arguments);
        }
        arguments.putInt(f11151h, aVar.f11155a);
        arguments.putBoolean(f11152i, aVar.f11156b);
        arguments.putBoolean(f11153j, aVar.f11157c);
        arguments.putString(f11154k, aVar.f11158d);
    }

    /* renamed from: b */
    private static void m25687b(Fragment fragment, boolean z) {
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
            fragment.setArguments(arguments);
        }
        arguments.putBoolean(f11152i, z);
    }

    /* renamed from: f */
    private static C1728a m25659f(Fragment fragment) {
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = Bundle.EMPTY;
        }
        return new C1728a(arguments.getInt(f11151h, fragment.getId()), arguments.getBoolean(f11152i), arguments.getBoolean(f11153j));
    }

    /* renamed from: a */
    private static void m25721a(@Nullable FragmentManager gVar, int i, Fragment fragment, Fragment... fragmentArr) {
        if (gVar != null) {
            m25748a(i, gVar, gVar.mo33999a(), fragment, fragmentArr);
        }
    }

    /* renamed from: a */
    private static void m25748a(int i, @NonNull FragmentManager gVar, FragmentTransaction mVar, Fragment fragment, Fragment... fragmentArr) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment == null || !fragment.isRemoving()) {
            int i2 = 0;
            if (i == 4) {
                int length = fragmentArr.length;
                while (i2 < length) {
                    mVar.mo33838b(fragmentArr[i2]);
                    i2++;
                }
            } else if (i == 8) {
                mVar.mo33835c(fragment);
                int length2 = fragmentArr.length;
                while (i2 < length2) {
                    Fragment fragment2 = fragmentArr[i2];
                    if (fragment2 != fragment) {
                        mVar.mo33838b(fragment2);
                    }
                    i2++;
                }
            } else if (i == 16) {
                Bundle arguments = fragmentArr[0].getArguments();
                if (arguments != null) {
                    String string = arguments.getString(f11154k, fragmentArr[0].getClass().getName());
                    mVar.m33839b(arguments.getInt(f11151h), fragmentArr[0], string);
                    if (arguments.getBoolean(f11153j)) {
                        mVar.m33841a(string);
                    }
                } else {
                    return;
                }
            } else if (i == 32) {
                int length3 = fragmentArr.length;
                while (i2 < length3) {
                    Fragment fragment3 = fragmentArr[i2];
                    if (fragment3 != fragment) {
                        mVar.mo33847a(fragment3);
                    }
                    i2++;
                }
            } else if (i != 64) {
                switch (i) {
                    case 1:
                        int length4 = fragmentArr.length;
                        while (i2 < length4) {
                            Fragment fragment4 = fragmentArr[i2];
                            Bundle arguments2 = fragment4.getArguments();
                            if (arguments2 != null) {
                                String string2 = arguments2.getString(f11154k, fragment4.getClass().getName());
                                Fragment a = gVar.mo33966a(string2);
                                if (a != null && a.isAdded()) {
                                    mVar.mo33847a(a);
                                }
                                mVar.m33850a(arguments2.getInt(f11151h), fragment4, string2);
                                if (arguments2.getBoolean(f11152i)) {
                                    mVar.mo33838b(fragment4);
                                }
                                if (arguments2.getBoolean(f11153j)) {
                                    mVar.m33841a(string2);
                                }
                                i2++;
                            } else {
                                return;
                            }
                        }
                        break;
                    case 2:
                        int length5 = fragmentArr.length;
                        while (i2 < length5) {
                            mVar.mo33835c(fragmentArr[i2]);
                            i2++;
                        }
                        break;
                }
            } else {
                int length6 = fragmentArr.length - 1;
                while (true) {
                    if (length6 < 0) {
                        break;
                    }
                    Fragment fragment5 = fragmentArr[length6];
                    if (fragment5 != fragmentArr[0]) {
                        mVar.mo33847a(fragment5);
                        length6--;
                    } else if (fragment != null) {
                        mVar.mo33847a(fragment5);
                    }
                }
            }
            mVar.mo33825h();
        } else {
            Log.e("FragmentUtils", fragment.getClass().getName() + " is isRemoving");
        }
    }

    /* renamed from: a */
    private static void m25692a(FragmentTransaction mVar, int i, int i2, int i3, int i4) {
        mVar.m33852a(i, i2, i3, i4);
    }

    /* renamed from: a */
    private static void m25691a(FragmentTransaction mVar, View... viewArr) {
        if (Build.VERSION.SDK_INT >= 21) {
            for (View view : viewArr) {
                mVar.m33848a(view, view.getTransitionName());
            }
        }
    }

    /* renamed from: f */
    public static Fragment m25658f(@NonNull FragmentManager gVar) {
        if (gVar != null) {
            return m25665c(gVar, false);
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: g */
    public static Fragment m25657g(@NonNull FragmentManager gVar) {
        if (gVar != null) {
            return m25665c(gVar, true);
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    private static Fragment m25665c(@NonNull FragmentManager gVar, boolean z) {
        if (gVar != null) {
            List<Fragment> j = m25654j(gVar);
            for (int size = j.size() - 1; size >= 0; size--) {
                Fragment fragment = j.get(size);
                if (fragment != null) {
                    if (!z) {
                        return fragment;
                    }
                    Bundle arguments = fragment.getArguments();
                    if (arguments != null && arguments.getBoolean(f11153j)) {
                        return fragment;
                    }
                }
            }
            return null;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: h */
    public static Fragment m25656h(@NonNull FragmentManager gVar) {
        if (gVar != null) {
            return m25662d(gVar, false);
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: i */
    public static Fragment m25655i(@NonNull FragmentManager gVar) {
        if (gVar != null) {
            return m25662d(gVar, true);
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    private static Fragment m25662d(@NonNull FragmentManager gVar, boolean z) {
        if (gVar != null) {
            List<Fragment> j = m25654j(gVar);
            for (int size = j.size() - 1; size >= 0; size--) {
                Fragment fragment = j.get(size);
                if (fragment != null && fragment.isResumed() && fragment.isVisible() && fragment.getUserVisibleHint()) {
                    if (!z) {
                        return fragment;
                    }
                    Bundle arguments = fragment.getArguments();
                    if (arguments != null && arguments.getBoolean(f11153j)) {
                        return fragment;
                    }
                }
            }
            return null;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: j */
    public static List<Fragment> m25654j(@NonNull FragmentManager gVar) {
        if (gVar != null) {
            List<Fragment> g = gVar.mo33919g();
            return (g == null || g.isEmpty()) ? Collections.emptyList() : g;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: k */
    public static List<Fragment> m25653k(@NonNull FragmentManager gVar) {
        Bundle arguments;
        if (gVar != null) {
            List<Fragment> j = m25654j(gVar);
            ArrayList arrayList = new ArrayList();
            for (Fragment fragment : j) {
                if (!(fragment == null || (arguments = fragment.getArguments()) == null || !arguments.getBoolean(f11153j))) {
                    arrayList.add(fragment);
                }
            }
            return arrayList;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: l */
    public static List<C1729b> m25652l(@NonNull FragmentManager gVar) {
        if (gVar != null) {
            return m25698a(gVar, new ArrayList());
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    private static List<C1729b> m25698a(@NonNull FragmentManager gVar, List<C1729b> list) {
        if (gVar != null) {
            List<Fragment> j = m25654j(gVar);
            for (int size = j.size() - 1; size >= 0; size--) {
                Fragment fragment = j.get(size);
                if (fragment != null) {
                    list.add(new C1729b(fragment, m25698a(fragment.getChildFragmentManager(), new ArrayList())));
                }
            }
            return list;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: m */
    public static List<C1729b> m25651m(@NonNull FragmentManager gVar) {
        if (gVar != null) {
            return m25669b(gVar, new ArrayList());
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    private static List<C1729b> m25669b(@NonNull FragmentManager gVar, List<C1729b> list) {
        Bundle arguments;
        if (gVar != null) {
            List<Fragment> j = m25654j(gVar);
            for (int size = j.size() - 1; size >= 0; size--) {
                Fragment fragment = j.get(size);
                if (!(fragment == null || (arguments = fragment.getArguments()) == null || !arguments.getBoolean(f11153j))) {
                    list.add(new C1729b(fragment, m25669b(fragment.getChildFragmentManager(), new ArrayList())));
                }
            }
            return list;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static Fragment m25702a(@NonNull FragmentManager gVar, Class<? extends Fragment> cls) {
        if (gVar != null) {
            return gVar.mo33966a(cls.getName());
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static Fragment m25699a(@NonNull FragmentManager gVar, @NonNull String str) {
        if (gVar == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str != null) {
            return gVar.mo33966a(str);
        } else {
            throw new NullPointerException("Argument 'tag' of type String (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: d */
    public static boolean m25664d(@NonNull Fragment fragment) {
        if (fragment != null) {
            return fragment.isResumed() && fragment.isVisible() && fragment.getUserVisibleHint() && (fragment instanceof AbstractC1730c) && ((AbstractC1730c) fragment).m25647a();
        }
        throw new NullPointerException("Argument 'fragment' of type Fragment (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: n */
    public static boolean m25650n(@NonNull FragmentManager gVar) {
        if (gVar != null) {
            List<Fragment> j = m25654j(gVar);
            if (j == null || j.isEmpty()) {
                return false;
            }
            for (int size = j.size() - 1; size >= 0; size--) {
                Fragment fragment = j.get(size);
                if (fragment != null && fragment.isResumed() && fragment.isVisible() && fragment.getUserVisibleHint() && (fragment instanceof AbstractC1730c) && ((AbstractC1730c) fragment).m25647a()) {
                    return true;
                }
            }
            return false;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m25744a(@NonNull Fragment fragment, @ColorInt int i) {
        if (fragment != null) {
            View view = fragment.getView();
            if (view != null) {
                view.setBackgroundColor(i);
                return;
            }
            return;
        }
        throw new NullPointerException("Argument 'fragment' of type Fragment (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static void m25689b(@NonNull Fragment fragment, @DrawableRes int i) {
        if (fragment != null) {
            View view = fragment.getView();
            if (view != null) {
                view.setBackgroundResource(i);
                return;
            }
            return;
        }
        throw new NullPointerException("Argument 'fragment' of type Fragment (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m25743a(@NonNull Fragment fragment, Drawable drawable) {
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
            throw new NullPointerException("Argument 'fragment' of type Fragment (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: e */
    public static String m25661e(Fragment fragment) {
        return fragment == null ? "null" : fragment.getClass().getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FragmentUtils.java */
    /* renamed from: com.blankj.utilcode.util.y$a */
    /* loaded from: classes.dex */
    public static class C1728a {

        /* renamed from: a */
        final int f11155a;

        /* renamed from: b */
        final boolean f11156b;

        /* renamed from: c */
        final boolean f11157c;

        /* renamed from: d */
        final String f11158d;

        C1728a(int i, boolean z, boolean z2) {
            this(i, null, z, z2);
        }

        C1728a(int i, String str, boolean z, boolean z2) {
            this.f11155a = i;
            this.f11158d = str;
            this.f11156b = z;
            this.f11157c = z2;
        }
    }

    /* compiled from: FragmentUtils.java */
    /* renamed from: com.blankj.utilcode.util.y$b */
    /* loaded from: classes.dex */
    public static class C1729b {

        /* renamed from: a */
        final Fragment f11159a;

        /* renamed from: b */
        final List<C1729b> f11160b;

        public C1729b(Fragment fragment, List<C1729b> list) {
            this.f11159a = fragment;
            this.f11160b = list;
        }

        /* renamed from: a */
        public Fragment m25649a() {
            return this.f11159a;
        }

        /* renamed from: b */
        public List<C1729b> m25648b() {
            return this.f11160b;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f11159a.getClass().getSimpleName());
            sb.append("->");
            List<C1729b> list = this.f11160b;
            sb.append((list == null || list.isEmpty()) ? "no child" : this.f11160b.toString());
            return sb.toString();
        }
    }
}
