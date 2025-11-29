package com.blankj.utilcode.util;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.AbstractC0202a;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0228b;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0242p;
import android.support.annotation.AbstractC0248v;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentTransaction;
import android.util.Log;
import android.view.View;
import com.amazonaws.services.p092s3.internal.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.blankj.utilcode.util.y */
/* loaded from: classes2.dex */
public final class C3714y {

    /* renamed from: a */
    private static final int f11103a = 1;

    /* renamed from: b */
    private static final int f11104b = 2;

    /* renamed from: c */
    private static final int f11105c = 4;

    /* renamed from: d */
    private static final int f11106d = 8;

    /* renamed from: e */
    private static final int f11107e = 16;

    /* renamed from: f */
    private static final int f11108f = 32;

    /* renamed from: g */
    private static final int f11109g = 64;

    /* renamed from: h */
    private static final String f11110h = "args_id";

    /* renamed from: i */
    private static final String f11111i = "args_is_hide";

    /* renamed from: j */
    private static final String f11112j = "args_is_add_stack";

    /* renamed from: k */
    private static final String f11113k = "args_tag";

    /* renamed from: com.blankj.utilcode.util.y$c */
    /* loaded from: classes2.dex */
    public interface AbstractC3717c {
        /* renamed from: a */
        boolean m57900a();
    }

    private C3714y() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m57973a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57964a(fragmentManager, fragment, i, (String) null, false, false);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57961a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, boolean z) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57964a(fragmentManager, fragment, i, (String) null, z, false);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57958a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, boolean z, boolean z2) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57964a(fragmentManager, fragment, i, (String) null, z, z2);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57972a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, @AbstractC0202a @AbstractC0228b int i2, @AbstractC0202a @AbstractC0228b int i3) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57965a(fragmentManager, fragment, i, null, false, i2, i3, 0, 0);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57960a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, boolean z, @AbstractC0202a @AbstractC0228b int i2, @AbstractC0202a @AbstractC0228b int i3) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57965a(fragmentManager, fragment, i, null, z, i2, i3, 0, 0);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57971a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, @AbstractC0202a @AbstractC0228b int i2, @AbstractC0202a @AbstractC0228b int i3, @AbstractC0202a @AbstractC0228b int i4, @AbstractC0202a @AbstractC0228b int i5) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57965a(fragmentManager, fragment, i, null, false, i2, i3, i4, i5);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57959a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, boolean z, @AbstractC0202a @AbstractC0228b int i2, @AbstractC0202a @AbstractC0228b int i3, @AbstractC0202a @AbstractC0228b int i4, @AbstractC0202a @AbstractC0228b int i5) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 8, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57965a(fragmentManager, fragment, i, null, z, i2, i3, i4, i5);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 8, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57956a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, @AbstractC0208af View... viewArr) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment == null) {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (viewArr != null) {
            m57963a(fragmentManager, fragment, i, (String) null, false, viewArr);
        } else {
            throw new NullPointerException("Argument 'sharedElements' of type View[] (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57957a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, boolean z, @AbstractC0208af View... viewArr) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment == null) {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (viewArr != null) {
            m57963a(fragmentManager, fragment, i, (String) null, z, viewArr);
        } else {
            throw new NullPointerException("Argument 'sharedElements' of type View[] (#4 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57950a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af List<Fragment> list, @AbstractC0248v int i, int i2) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (list != null) {
            m57946a(fragmentManager, (Fragment[]) list.toArray(new Fragment[0]), i, (String[]) null, i2);
        } else {
            throw new NullPointerException("Argument 'adds' of type List<Fragment> (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57947a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment[] fragmentArr, @AbstractC0248v int i, int i2) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragmentArr != null) {
            m57946a(fragmentManager, fragmentArr, i, (String[]) null, i2);
        } else {
            throw new NullPointerException("Argument 'adds' of type Fragment[] (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57970a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, String str) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57964a(fragmentManager, fragment, i, str, false, false);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57967a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, String str, boolean z) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57964a(fragmentManager, fragment, i, str, z, false);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57964a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, String str, boolean z, boolean z2) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57979a(fragment, new C3715a(i, str, z, z2));
            m57974a(fragmentManager, 1, (Fragment) null, fragment);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57969a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, String str, @AbstractC0202a @AbstractC0228b int i2, @AbstractC0202a @AbstractC0228b int i3) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57965a(fragmentManager, fragment, i, str, false, i2, i3, 0, 0);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57966a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, String str, boolean z, @AbstractC0202a @AbstractC0228b int i2, @AbstractC0202a @AbstractC0228b int i3) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57965a(fragmentManager, fragment, i, str, z, i2, i3, 0, 0);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57968a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, String str, @AbstractC0202a @AbstractC0228b int i2, @AbstractC0202a @AbstractC0228b int i3, @AbstractC0202a @AbstractC0228b int i4, @AbstractC0202a @AbstractC0228b int i5) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 8, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57965a(fragmentManager, fragment, i, str, false, i2, i3, i4, i5);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 8, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57965a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, String str, boolean z, @AbstractC0202a @AbstractC0228b int i2, @AbstractC0202a @AbstractC0228b int i3, @AbstractC0202a @AbstractC0228b int i4, @AbstractC0202a @AbstractC0228b int i5) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 9, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
            m57979a(fragment, new C3715a(i, str, false, z));
            m57945a(beginTransaction, i2, i3, i4, i5);
            m58001a(1, fragmentManager, beginTransaction, (Fragment) null, fragment);
        } else {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 9, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57962a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, String str, @AbstractC0208af View... viewArr) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment == null) {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (viewArr != null) {
            m57963a(fragmentManager, fragment, i, str, false, viewArr);
        } else {
            throw new NullPointerException("Argument 'sharedElements' of type View[] (#4 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57963a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, String str, boolean z, @AbstractC0208af View... viewArr) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment == null) {
            throw new NullPointerException("Argument 'add' of type Fragment (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (viewArr != null) {
            FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
            m57979a(fragment, new C3715a(i, str, false, z));
            m57944a(beginTransaction, viewArr);
            m58001a(1, fragmentManager, beginTransaction, (Fragment) null, fragment);
        } else {
            throw new NullPointerException("Argument 'sharedElements' of type View[] (#5 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57949a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af List<Fragment> list, @AbstractC0248v int i, String[] strArr, int i2) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (list != null) {
            m57946a(fragmentManager, (Fragment[]) list.toArray(new Fragment[0]), i, strArr, i2);
        } else {
            throw new NullPointerException("Argument 'adds' of type List<Fragment> (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57946a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment[] fragmentArr, @AbstractC0248v int i, String[] strArr, int i2) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragmentArr != null) {
            if (strArr == null) {
                int length = fragmentArr.length;
                int i3 = 0;
                while (i3 < length) {
                    m57979a(fragmentArr[i3], new C3715a(i, null, i2 != i3, false));
                    i3++;
                }
            } else {
                int length2 = fragmentArr.length;
                int i4 = 0;
                while (i4 < length2) {
                    m57979a(fragmentArr[i4], new C3715a(i, strArr[i4], i2 != i4, false));
                    i4++;
                }
            }
            m57974a(fragmentManager, 1, (Fragment) null, fragmentArr);
        } else {
            throw new NullPointerException("Argument 'adds' of type Fragment[] (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57998a(@AbstractC0208af Fragment fragment) {
        if (fragment != null) {
            m57940b(fragment, false);
            m57974a(fragment.getFragmentManager(), 2, (Fragment) null, fragment);
            return;
        }
        throw new NullPointerException("Argument 'show' of type Fragment (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m57975a(@AbstractC0208af FragmentManager fragmentManager) {
        if (fragmentManager != null) {
            List<Fragment> j = m57907j(fragmentManager);
            for (Fragment fragment : j) {
                m57940b(fragment, false);
            }
            m57974a(fragmentManager, 2, (Fragment) null, (Fragment[]) j.toArray(new Fragment[0]));
            return;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static void m57943b(@AbstractC0208af Fragment fragment) {
        if (fragment != null) {
            m57940b(fragment, true);
            m57974a(fragment.getFragmentManager(), 4, (Fragment) null, fragment);
            return;
        }
        throw new NullPointerException("Argument 'hide' of type Fragment (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static void m57939b(@AbstractC0208af FragmentManager fragmentManager) {
        if (fragmentManager != null) {
            List<Fragment> j = m57907j(fragmentManager);
            for (Fragment fragment : j) {
                m57940b(fragment, true);
            }
            m57974a(fragmentManager, 4, (Fragment) null, (Fragment[]) j.toArray(new Fragment[0]));
            return;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58000a(int i, @AbstractC0208af List<Fragment> list) {
        if (list != null) {
            m57978a(list.get(i), list);
            return;
        }
        throw new NullPointerException("Argument 'fragments' of type List<Fragment> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m57978a(@AbstractC0208af Fragment fragment, @AbstractC0208af List<Fragment> list) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'show' of type Fragment (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (list != null) {
            Iterator<Fragment> it2 = list.iterator();
            while (true) {
                boolean z = false;
                if (it2.hasNext()) {
                    Fragment next = it2.next();
                    if (next != fragment) {
                        z = true;
                    }
                    m57940b(next, z);
                } else {
                    m57974a(fragment.getFragmentManager(), 8, fragment, (Fragment[]) list.toArray(new Fragment[0]));
                    return;
                }
            }
        } else {
            throw new NullPointerException("Argument 'hide' of type List<Fragment> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57999a(int i, @AbstractC0208af Fragment... fragmentArr) {
        if (fragmentArr != null) {
            m57976a(fragmentArr[i], fragmentArr);
            return;
        }
        throw new NullPointerException("Argument 'fragments' of type Fragment[] (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m57976a(@AbstractC0208af Fragment fragment, @AbstractC0208af Fragment... fragmentArr) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'show' of type Fragment (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragmentArr != null) {
            int length = fragmentArr.length;
            for (int i = 0; i < length; i++) {
                Fragment fragment2 = fragmentArr[i];
                m57940b(fragment2, fragment2 != fragment);
            }
            m57974a(fragment.getFragmentManager(), 8, fragment, fragmentArr);
        } else {
            throw new NullPointerException("Argument 'hide' of type Fragment[] (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57995a(@AbstractC0208af Fragment fragment, @AbstractC0208af Fragment fragment2) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'show' of type Fragment (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m57940b(fragment, false);
            m57940b(fragment2, true);
            m57974a(fragment.getFragmentManager(), 8, fragment, fragment2);
        } else {
            throw new NullPointerException("Argument 'hide' of type Fragment (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m57941b(@AbstractC0208af Fragment fragment, @AbstractC0208af Fragment fragment2) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m57989a(fragment, fragment2, (String) null, false);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57984a(@AbstractC0208af Fragment fragment, @AbstractC0208af Fragment fragment2, boolean z) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m57989a(fragment, fragment2, (String) null, z);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57994a(@AbstractC0208af Fragment fragment, @AbstractC0208af Fragment fragment2, @AbstractC0202a @AbstractC0228b int i, @AbstractC0202a @AbstractC0228b int i2) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m57987a(fragment, fragment2, (String) null, false, i, i2, 0, 0);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57983a(@AbstractC0208af Fragment fragment, @AbstractC0208af Fragment fragment2, boolean z, @AbstractC0202a @AbstractC0228b int i, @AbstractC0202a @AbstractC0228b int i2) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m57987a(fragment, fragment2, (String) null, z, i, i2, 0, 0);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57993a(@AbstractC0208af Fragment fragment, @AbstractC0208af Fragment fragment2, @AbstractC0202a @AbstractC0228b int i, @AbstractC0202a @AbstractC0228b int i2, @AbstractC0202a @AbstractC0228b int i3, @AbstractC0202a @AbstractC0228b int i4) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m57987a(fragment, fragment2, (String) null, false, i, i2, i3, i4);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57982a(@AbstractC0208af Fragment fragment, @AbstractC0208af Fragment fragment2, boolean z, @AbstractC0202a @AbstractC0228b int i, @AbstractC0202a @AbstractC0228b int i2, @AbstractC0202a @AbstractC0228b int i3, @AbstractC0202a @AbstractC0228b int i4) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m57987a(fragment, fragment2, (String) null, z, i, i2, i3, i4);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57980a(@AbstractC0208af Fragment fragment, @AbstractC0208af Fragment fragment2, View... viewArr) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m57986a(fragment, fragment2, (String) null, false, viewArr);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57981a(@AbstractC0208af Fragment fragment, @AbstractC0208af Fragment fragment2, boolean z, View... viewArr) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m57986a(fragment, fragment2, (String) null, z, viewArr);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m57938b(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57932b(fragmentManager, fragment, i, (String) null, false);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m57927b(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, boolean z) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57932b(fragmentManager, fragment, i, (String) null, z);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m57937b(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, @AbstractC0202a @AbstractC0228b int i2, @AbstractC0202a @AbstractC0228b int i3) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57930b(fragmentManager, fragment, i, null, false, i2, i3, 0, 0);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m57926b(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, boolean z, @AbstractC0202a @AbstractC0228b int i2, @AbstractC0202a @AbstractC0228b int i3) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57930b(fragmentManager, fragment, i, null, z, i2, i3, 0, 0);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m57936b(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, @AbstractC0202a @AbstractC0228b int i2, @AbstractC0202a @AbstractC0228b int i3, @AbstractC0202a @AbstractC0228b int i4, @AbstractC0202a @AbstractC0228b int i5) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57930b(fragmentManager, fragment, i, null, false, i2, i3, i4, i5);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m57925b(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, boolean z, @AbstractC0202a @AbstractC0228b int i2, @AbstractC0202a @AbstractC0228b int i3, @AbstractC0202a @AbstractC0228b int i4, @AbstractC0202a @AbstractC0228b int i5) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 8, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57930b(fragmentManager, fragment, i, null, z, i2, i3, i4, i5);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 8, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m57923b(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, View... viewArr) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57929b(fragmentManager, fragment, i, (String) null, false, viewArr);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m57924b(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, boolean z, View... viewArr) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57929b(fragmentManager, fragment, i, (String) null, z, viewArr);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57992a(@AbstractC0208af Fragment fragment, @AbstractC0208af Fragment fragment2, String str) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m57989a(fragment, fragment2, str, false);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57989a(@AbstractC0208af Fragment fragment, @AbstractC0208af Fragment fragment2, String str, boolean z) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            FragmentManager fragmentManager = fragment.getFragmentManager();
            if (fragmentManager != null) {
                m57932b(fragmentManager, fragment2, m57912f(fragment).f11114a, str, z);
            }
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57991a(@AbstractC0208af Fragment fragment, @AbstractC0208af Fragment fragment2, String str, @AbstractC0202a @AbstractC0228b int i, @AbstractC0202a @AbstractC0228b int i2) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m57987a(fragment, fragment2, str, false, i, i2, 0, 0);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57988a(@AbstractC0208af Fragment fragment, @AbstractC0208af Fragment fragment2, String str, boolean z, @AbstractC0202a @AbstractC0228b int i, @AbstractC0202a @AbstractC0228b int i2) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m57987a(fragment, fragment2, str, z, i, i2, 0, 0);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57990a(@AbstractC0208af Fragment fragment, @AbstractC0208af Fragment fragment2, String str, @AbstractC0202a @AbstractC0228b int i, @AbstractC0202a @AbstractC0228b int i2, @AbstractC0202a @AbstractC0228b int i3, @AbstractC0202a @AbstractC0228b int i4) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m57987a(fragment, fragment2, str, false, i, i2, i3, i4);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57987a(@AbstractC0208af Fragment fragment, @AbstractC0208af Fragment fragment2, String str, boolean z, @AbstractC0202a @AbstractC0228b int i, @AbstractC0202a @AbstractC0228b int i2, @AbstractC0202a @AbstractC0228b int i3, @AbstractC0202a @AbstractC0228b int i4) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 8, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            FragmentManager fragmentManager = fragment.getFragmentManager();
            if (fragmentManager != null) {
                m57930b(fragmentManager, fragment2, m57912f(fragment).f11114a, str, z, i, i2, i3, i4);
            }
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 8, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57985a(@AbstractC0208af Fragment fragment, @AbstractC0208af Fragment fragment2, String str, View... viewArr) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            m57986a(fragment, fragment2, str, false, viewArr);
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m57986a(@AbstractC0208af Fragment fragment, @AbstractC0208af Fragment fragment2, String str, boolean z, View... viewArr) {
        if (fragment == null) {
            throw new NullPointerException("Argument 'srcFragment' of type Fragment (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment2 != null) {
            FragmentManager fragmentManager = fragment.getFragmentManager();
            if (fragmentManager != null) {
                m57929b(fragmentManager, fragment2, m57912f(fragment).f11114a, str, z, viewArr);
            }
        } else {
            throw new NullPointerException("Argument 'destFragment' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m57935b(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, String str) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57932b(fragmentManager, fragment, i, str, false);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m57932b(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, String str, boolean z) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
            m57979a(fragment, new C3715a(i, str, false, z));
            m58001a(16, fragmentManager, beginTransaction, (Fragment) null, fragment);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m57934b(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, String str, @AbstractC0202a @AbstractC0228b int i2, @AbstractC0202a @AbstractC0228b int i3) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57930b(fragmentManager, fragment, i, str, false, i2, i3, 0, 0);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m57931b(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, String str, boolean z, @AbstractC0202a @AbstractC0228b int i2, @AbstractC0202a @AbstractC0228b int i3) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57930b(fragmentManager, fragment, i, str, z, i2, i3, 0, 0);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m57933b(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, String str, @AbstractC0202a @AbstractC0228b int i2, @AbstractC0202a @AbstractC0228b int i3, @AbstractC0202a @AbstractC0228b int i4, @AbstractC0202a @AbstractC0228b int i5) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 8, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57930b(fragmentManager, fragment, i, str, false, i2, i3, i4, i5);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 8, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m57930b(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, String str, boolean z, @AbstractC0202a @AbstractC0228b int i2, @AbstractC0202a @AbstractC0228b int i3, @AbstractC0202a @AbstractC0228b int i4, @AbstractC0202a @AbstractC0228b int i5) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 9, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
            m57979a(fragment, new C3715a(i, str, false, z));
            m57945a(beginTransaction, i2, i3, i4, i5);
            m58001a(16, fragmentManager, beginTransaction, (Fragment) null, fragment);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 9, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m57928b(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, String str, View... viewArr) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            m57929b(fragmentManager, fragment, i, str, false, viewArr);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m57929b(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af Fragment fragment, @AbstractC0248v int i, String str, boolean z, View... viewArr) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment != null) {
            FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
            m57979a(fragment, new C3715a(i, str, false, z));
            m57944a(beginTransaction, viewArr);
            m58001a(16, fragmentManager, beginTransaction, (Fragment) null, fragment);
        } else {
            throw new NullPointerException("Argument 'fragment' of type Fragment (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: c */
    public static void m57919c(@AbstractC0208af FragmentManager fragmentManager) {
        if (fragmentManager != null) {
            m57948a(fragmentManager, true);
            return;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m57948a(@AbstractC0208af FragmentManager fragmentManager, boolean z) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            fragmentManager.popBackStackImmediate();
        } else {
            fragmentManager.popBackStack();
        }
    }

    /* renamed from: a */
    public static void m57954a(@AbstractC0208af FragmentManager fragmentManager, Class<? extends Fragment> cls, boolean z) {
        if (fragmentManager != null) {
            m57953a(fragmentManager, cls, z, true);
            return;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m57953a(@AbstractC0208af FragmentManager fragmentManager, Class<? extends Fragment> cls, boolean z, boolean z2) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z2) {
            fragmentManager.popBackStackImmediate(cls.getName(), (int) z);
        } else {
            fragmentManager.popBackStack(cls.getName(), z ? 1 : 0);
        }
    }

    /* renamed from: d */
    public static void m57916d(@AbstractC0208af FragmentManager fragmentManager) {
        if (fragmentManager != null) {
            m57921b(fragmentManager, true);
            return;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static void m57921b(@AbstractC0208af FragmentManager fragmentManager, boolean z) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragmentManager.getBackStackEntryCount() > 0) {
            FragmentManager.BackStackEntry backStackEntryAt = fragmentManager.getBackStackEntryAt(0);
            if (z) {
                fragmentManager.popBackStackImmediate(backStackEntryAt.getId(), 1);
            } else {
                fragmentManager.popBackStack(backStackEntryAt.getId(), 1);
            }
        }
    }

    /* renamed from: c */
    public static void m57920c(@AbstractC0208af Fragment fragment) {
        if (fragment != null) {
            m57974a(fragment.getFragmentManager(), 32, (Fragment) null, fragment);
            return;
        }
        throw new NullPointerException("Argument 'remove' of type Fragment (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m57977a(@AbstractC0208af Fragment fragment, boolean z) {
        if (fragment != null) {
            m57974a(fragment.getFragmentManager(), 64, z ? fragment : null, fragment);
            return;
        }
        throw new NullPointerException("Argument 'removeTo' of type Fragment (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public static void m57913e(@AbstractC0208af FragmentManager fragmentManager) {
        if (fragmentManager != null) {
            m57974a(fragmentManager, 32, (Fragment) null, (Fragment[]) m57907j(fragmentManager).toArray(new Fragment[0]));
            return;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    private static void m57979a(Fragment fragment, C3715a aVar) {
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
            fragment.setArguments(arguments);
        }
        arguments.putInt(f11110h, aVar.f11114a);
        arguments.putBoolean(f11111i, aVar.f11115b);
        arguments.putBoolean(f11112j, aVar.f11116c);
        arguments.putString(f11113k, aVar.f11117d);
    }

    /* renamed from: b */
    private static void m57940b(Fragment fragment, boolean z) {
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
            fragment.setArguments(arguments);
        }
        arguments.putBoolean(f11111i, z);
    }

    /* renamed from: f */
    private static C3715a m57912f(Fragment fragment) {
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = Bundle.EMPTY;
        }
        return new C3715a(arguments.getInt(f11110h, fragment.getId()), arguments.getBoolean(f11111i), arguments.getBoolean(f11112j));
    }

    /* renamed from: a */
    private static void m57974a(@AbstractC0209ag FragmentManager fragmentManager, int i, Fragment fragment, Fragment... fragmentArr) {
        if (fragmentManager != null) {
            m58001a(i, fragmentManager, fragmentManager.beginTransaction(), fragment, fragmentArr);
        }
    }

    /* renamed from: a */
    private static void m58001a(int i, @AbstractC0208af FragmentManager fragmentManager, FragmentTransaction fragmentTransaction, Fragment fragment, Fragment... fragmentArr) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (fragment == null || !fragment.isRemoving()) {
            int i2 = 0;
            if (i == 1) {
                int length = fragmentArr.length;
                while (i2 < length) {
                    Fragment fragment2 = fragmentArr[i2];
                    Bundle arguments = fragment2.getArguments();
                    if (arguments != null) {
                        String string = arguments.getString(f11113k, fragment2.getClass().getName());
                        Fragment findFragmentByTag = fragmentManager.findFragmentByTag(string);
                        if (findFragmentByTag != null && findFragmentByTag.isAdded()) {
                            fragmentTransaction.remove(findFragmentByTag);
                        }
                        fragmentTransaction.add(arguments.getInt(f11110h), fragment2, string);
                        if (arguments.getBoolean(f11111i)) {
                            fragmentTransaction.hide(fragment2);
                        }
                        if (arguments.getBoolean(f11112j)) {
                            fragmentTransaction.addToBackStack(string);
                        }
                        i2++;
                    } else {
                        return;
                    }
                }
            } else if (i == 2) {
                int length2 = fragmentArr.length;
                while (i2 < length2) {
                    fragmentTransaction.show(fragmentArr[i2]);
                    i2++;
                }
            } else if (i == 4) {
                int length3 = fragmentArr.length;
                while (i2 < length3) {
                    fragmentTransaction.hide(fragmentArr[i2]);
                    i2++;
                }
            } else if (i == 8) {
                fragmentTransaction.show(fragment);
                int length4 = fragmentArr.length;
                while (i2 < length4) {
                    Fragment fragment3 = fragmentArr[i2];
                    if (fragment3 != fragment) {
                        fragmentTransaction.hide(fragment3);
                    }
                    i2++;
                }
            } else if (i == 16) {
                Bundle arguments2 = fragmentArr[0].getArguments();
                if (arguments2 != null) {
                    String string2 = arguments2.getString(f11113k, fragmentArr[0].getClass().getName());
                    fragmentTransaction.replace(arguments2.getInt(f11110h), fragmentArr[0], string2);
                    if (arguments2.getBoolean(f11112j)) {
                        fragmentTransaction.addToBackStack(string2);
                    }
                } else {
                    return;
                }
            } else if (i == 32) {
                int length5 = fragmentArr.length;
                while (i2 < length5) {
                    Fragment fragment4 = fragmentArr[i2];
                    if (fragment4 != fragment) {
                        fragmentTransaction.remove(fragment4);
                    }
                    i2++;
                }
            } else if (i == 64) {
                int length6 = fragmentArr.length - 1;
                while (true) {
                    if (length6 < 0) {
                        break;
                    }
                    Fragment fragment5 = fragmentArr[length6];
                    if (fragment5 != fragmentArr[0]) {
                        fragmentTransaction.remove(fragment5);
                        length6--;
                    } else if (fragment != null) {
                        fragmentTransaction.remove(fragment5);
                    }
                }
            }
            fragmentTransaction.commitAllowingStateLoss();
        } else {
            Log.e("FragmentUtils", fragment.getClass().getName() + " is isRemoving");
        }
    }

    /* renamed from: a */
    private static void m57945a(FragmentTransaction fragmentTransaction, int i, int i2, int i3, int i4) {
        fragmentTransaction.setCustomAnimations(i, i2, i3, i4);
    }

    /* renamed from: a */
    private static void m57944a(FragmentTransaction fragmentTransaction, View... viewArr) {
        if (Build.VERSION.SDK_INT >= 21) {
            for (View view : viewArr) {
                fragmentTransaction.addSharedElement(view, view.getTransitionName());
            }
        }
    }

    /* renamed from: f */
    public static Fragment m57911f(@AbstractC0208af FragmentManager fragmentManager) {
        if (fragmentManager != null) {
            return m57918c(fragmentManager, false);
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: g */
    public static Fragment m57910g(@AbstractC0208af FragmentManager fragmentManager) {
        if (fragmentManager != null) {
            return m57918c(fragmentManager, true);
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    private static Fragment m57918c(@AbstractC0208af FragmentManager fragmentManager, boolean z) {
        Bundle arguments;
        if (fragmentManager != null) {
            List<Fragment> j = m57907j(fragmentManager);
            for (int size = j.size() - 1; size >= 0; size--) {
                Fragment fragment = j.get(size);
                if (fragment != null && (!z || ((arguments = fragment.getArguments()) != null && arguments.getBoolean(f11112j)))) {
                    return fragment;
                }
            }
            return null;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: h */
    public static Fragment m57909h(@AbstractC0208af FragmentManager fragmentManager) {
        if (fragmentManager != null) {
            return m57915d(fragmentManager, false);
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: i */
    public static Fragment m57908i(@AbstractC0208af FragmentManager fragmentManager) {
        if (fragmentManager != null) {
            return m57915d(fragmentManager, true);
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    private static Fragment m57915d(@AbstractC0208af FragmentManager fragmentManager, boolean z) {
        Bundle arguments;
        if (fragmentManager != null) {
            List<Fragment> j = m57907j(fragmentManager);
            for (int size = j.size() - 1; size >= 0; size--) {
                Fragment fragment = j.get(size);
                if (fragment != null && fragment.isResumed() && fragment.isVisible() && fragment.getUserVisibleHint() && (!z || ((arguments = fragment.getArguments()) != null && arguments.getBoolean(f11112j)))) {
                    return fragment;
                }
            }
            return null;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: j */
    public static List<Fragment> m57907j(@AbstractC0208af FragmentManager fragmentManager) {
        if (fragmentManager != null) {
            List<Fragment> fragments = fragmentManager.getFragments();
            return (fragments == null || fragments.isEmpty()) ? Collections.emptyList() : fragments;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: k */
    public static List<Fragment> m57906k(@AbstractC0208af FragmentManager fragmentManager) {
        Bundle arguments;
        if (fragmentManager != null) {
            List<Fragment> j = m57907j(fragmentManager);
            ArrayList arrayList = new ArrayList();
            for (Fragment fragment : j) {
                if (!(fragment == null || (arguments = fragment.getArguments()) == null || !arguments.getBoolean(f11112j))) {
                    arrayList.add(fragment);
                }
            }
            return arrayList;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: l */
    public static List<C3716b> m57905l(@AbstractC0208af FragmentManager fragmentManager) {
        if (fragmentManager != null) {
            return m57951a(fragmentManager, new ArrayList());
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    private static List<C3716b> m57951a(@AbstractC0208af FragmentManager fragmentManager, List<C3716b> list) {
        if (fragmentManager != null) {
            List<Fragment> j = m57907j(fragmentManager);
            for (int size = j.size() - 1; size >= 0; size--) {
                Fragment fragment = j.get(size);
                if (fragment != null) {
                    list.add(new C3716b(fragment, m57951a(fragment.getChildFragmentManager(), new ArrayList())));
                }
            }
            return list;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: m */
    public static List<C3716b> m57904m(@AbstractC0208af FragmentManager fragmentManager) {
        if (fragmentManager != null) {
            return m57922b(fragmentManager, new ArrayList());
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    private static List<C3716b> m57922b(@AbstractC0208af FragmentManager fragmentManager, List<C3716b> list) {
        Bundle arguments;
        if (fragmentManager != null) {
            List<Fragment> j = m57907j(fragmentManager);
            for (int size = j.size() - 1; size >= 0; size--) {
                Fragment fragment = j.get(size);
                if (!(fragment == null || (arguments = fragment.getArguments()) == null || !arguments.getBoolean(f11112j))) {
                    list.add(new C3716b(fragment, m57922b(fragment.getChildFragmentManager(), new ArrayList())));
                }
            }
            return list;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static Fragment m57955a(@AbstractC0208af FragmentManager fragmentManager, Class<? extends Fragment> cls) {
        if (fragmentManager != null) {
            return fragmentManager.findFragmentByTag(cls.getName());
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static Fragment m57952a(@AbstractC0208af FragmentManager fragmentManager, @AbstractC0208af String str) {
        if (fragmentManager == null) {
            throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str != null) {
            return fragmentManager.findFragmentByTag(str);
        } else {
            throw new NullPointerException("Argument 'tag' of type String (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: d */
    public static boolean m57917d(@AbstractC0208af Fragment fragment) {
        if (fragment != null) {
            return fragment.isResumed() && fragment.isVisible() && fragment.getUserVisibleHint() && (fragment instanceof AbstractC3717c) && ((AbstractC3717c) fragment).m57900a();
        }
        throw new NullPointerException("Argument 'fragment' of type Fragment (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: n */
    public static boolean m57903n(@AbstractC0208af FragmentManager fragmentManager) {
        if (fragmentManager != null) {
            List<Fragment> j = m57907j(fragmentManager);
            if (j != null && !j.isEmpty()) {
                for (int size = j.size() - 1; size >= 0; size--) {
                    Fragment fragment = j.get(size);
                    if (fragment != null && fragment.isResumed() && fragment.isVisible() && fragment.getUserVisibleHint() && (fragment instanceof AbstractC3717c) && ((AbstractC3717c) fragment).m57900a()) {
                        return true;
                    }
                }
            }
            return false;
        }
        throw new NullPointerException("Argument 'fm' of type FragmentManager (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m57997a(@AbstractC0208af Fragment fragment, @AbstractC0237k int i) {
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
    public static void m57942b(@AbstractC0208af Fragment fragment, @AbstractC0242p int i) {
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
    public static void m57996a(@AbstractC0208af Fragment fragment, Drawable drawable) {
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
    public static String m57914e(Fragment fragment) {
        return fragment == null ? Constants.f8361n : fragment.getClass().getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.y$a */
    /* loaded from: classes2.dex */
    public static class C3715a {

        /* renamed from: a */
        final int f11114a;

        /* renamed from: b */
        final boolean f11115b;

        /* renamed from: c */
        final boolean f11116c;

        /* renamed from: d */
        final String f11117d;

        C3715a(int i, boolean z, boolean z2) {
            this(i, null, z, z2);
        }

        C3715a(int i, String str, boolean z, boolean z2) {
            this.f11114a = i;
            this.f11117d = str;
            this.f11115b = z;
            this.f11116c = z2;
        }
    }

    /* renamed from: com.blankj.utilcode.util.y$b */
    /* loaded from: classes2.dex */
    public static class C3716b {

        /* renamed from: a */
        final Fragment f11118a;

        /* renamed from: b */
        final List<C3716b> f11119b;

        public C3716b(Fragment fragment, List<C3716b> list) {
            this.f11118a = fragment;
            this.f11119b = list;
        }

        /* renamed from: a */
        public Fragment m57902a() {
            return this.f11118a;
        }

        /* renamed from: b */
        public List<C3716b> m57901b() {
            return this.f11119b;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f11118a.getClass().getSimpleName());
            sb.append("->");
            List<C3716b> list = this.f11119b;
            sb.append((list == null || list.isEmpty()) ? "no child" : this.f11119b.toString());
            return sb.toString();
        }
    }
}
