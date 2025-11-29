package com.blankj.utilcode.util;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.AbstractC0202a;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.ActivityOptionsCompat;
import android.support.p019v4.util.Pair;
import android.util.Log;
import android.view.View;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.blankj.utilcode.util.a */
/* loaded from: classes2.dex */
public final class C3607a {
    private C3607a() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static Activity m59694a(@AbstractC0208af View view) {
        if (view != null) {
            return m59724a(view.getContext());
        }
        throw new NullPointerException("Argument 'view' of type View (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static Activity m59724a(@AbstractC0208af Context context) {
        if (context == null) {
            throw new NullPointerException("Argument 'context' of type Context (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (context instanceof Activity) {
            return (Activity) context;
        } else {
            while (context instanceof ContextWrapper) {
                if (context instanceof Activity) {
                    return (Activity) context;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m59686a(@AbstractC0208af String str, @AbstractC0208af String str2) {
        if (str == null) {
            throw new NullPointerException("Argument 'pkg' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str2 != null) {
            Intent intent = new Intent();
            intent.setClassName(str, str2);
            return (Utils.m59791a().getPackageManager().resolveActivity(intent, 0) == null || intent.resolveActivity(Utils.m59791a().getPackageManager()) == null || Utils.m59791a().getPackageManager().queryIntentActivities(intent, 0).size() == 0) ? false : true;
        } else {
            throw new NullPointerException("Argument 'cls' of type String (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59693a(@AbstractC0208af Class<? extends Activity> cls) {
        if (cls != null) {
            Context d = Utils.m59783d();
            m59722a(d, (Bundle) null, d.getPackageName(), cls.getName(), (Bundle) null);
            return;
        }
        throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m59691a(@AbstractC0208af Class<? extends Activity> cls, @AbstractC0209ag Bundle bundle) {
        if (cls != null) {
            Context d = Utils.m59783d();
            m59722a(d, (Bundle) null, d.getPackageName(), cls.getName(), bundle);
            return;
        }
        throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m59692a(@AbstractC0208af Class<? extends Activity> cls, @AbstractC0202a int i, @AbstractC0202a int i2) {
        if (cls != null) {
            Context d = Utils.m59783d();
            m59722a(d, (Bundle) null, d.getPackageName(), cls.getName(), m59723a(d, i, i2));
            if (Build.VERSION.SDK_INT < 16 && (d instanceof Activity)) {
                ((Activity) d).overridePendingTransition(i, i2);
                return;
            }
            return;
        }
        throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m59744a(@AbstractC0208af Activity activity, @AbstractC0208af Class<? extends Activity> cls) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            m59722a(activity, (Bundle) null, activity.getPackageName(), cls.getName(), (Bundle) null);
        } else {
            throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59738a(@AbstractC0208af Activity activity, @AbstractC0208af Class<? extends Activity> cls, @AbstractC0209ag Bundle bundle) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            m59722a(activity, (Bundle) null, activity.getPackageName(), cls.getName(), bundle);
        } else {
            throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59737a(@AbstractC0208af Activity activity, @AbstractC0208af Class<? extends Activity> cls, View... viewArr) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            m59722a(activity, (Bundle) null, activity.getPackageName(), cls.getName(), m59726a(activity, viewArr));
        } else {
            throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59742a(@AbstractC0208af Activity activity, @AbstractC0208af Class<? extends Activity> cls, @AbstractC0202a int i, @AbstractC0202a int i2) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            m59722a(activity, (Bundle) null, activity.getPackageName(), cls.getName(), m59723a((Context) activity, i, i2));
            if (Build.VERSION.SDK_INT < 16) {
                activity.overridePendingTransition(i, i2);
            }
        } else {
            throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59700a(@AbstractC0208af Bundle bundle, @AbstractC0208af Class<? extends Activity> cls) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            Context d = Utils.m59783d();
            m59722a(d, bundle, d.getPackageName(), cls.getName(), (Bundle) null);
        } else {
            throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59698a(@AbstractC0208af Bundle bundle, @AbstractC0208af Class<? extends Activity> cls, @AbstractC0209ag Bundle bundle2) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            Context d = Utils.m59783d();
            m59722a(d, bundle, d.getPackageName(), cls.getName(), bundle2);
        } else {
            throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59699a(@AbstractC0208af Bundle bundle, @AbstractC0208af Class<? extends Activity> cls, @AbstractC0202a int i, @AbstractC0202a int i2) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            Context d = Utils.m59783d();
            m59722a(d, bundle, d.getPackageName(), cls.getName(), m59723a(d, i, i2));
            if (Build.VERSION.SDK_INT < 16 && (d instanceof Activity)) {
                ((Activity) d).overridePendingTransition(i, i2);
            }
        } else {
            throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59716a(@AbstractC0208af Bundle bundle, @AbstractC0208af Activity activity, @AbstractC0208af Class<? extends Activity> cls) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            m59722a(activity, bundle, activity.getPackageName(), cls.getName(), (Bundle) null);
        } else {
            throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59710a(@AbstractC0208af Bundle bundle, @AbstractC0208af Activity activity, @AbstractC0208af Class<? extends Activity> cls, @AbstractC0209ag Bundle bundle2) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            m59722a(activity, bundle, activity.getPackageName(), cls.getName(), bundle2);
        } else {
            throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#2 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59709a(@AbstractC0208af Bundle bundle, @AbstractC0208af Activity activity, @AbstractC0208af Class<? extends Activity> cls, View... viewArr) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            m59722a(activity, bundle, activity.getPackageName(), cls.getName(), m59726a(activity, viewArr));
        } else {
            throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#2 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59714a(@AbstractC0208af Bundle bundle, @AbstractC0208af Activity activity, @AbstractC0208af Class<? extends Activity> cls, @AbstractC0202a int i, @AbstractC0202a int i2) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            m59722a(activity, bundle, activity.getPackageName(), cls.getName(), m59723a((Context) activity, i, i2));
            if (Build.VERSION.SDK_INT < 16) {
                activity.overridePendingTransition(i, i2);
            }
        } else {
            throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#2 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    public static void m59667b(@AbstractC0208af String str, @AbstractC0208af String str2) {
        if (str == null) {
            throw new NullPointerException("Argument 'pkg' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str2 != null) {
            m59722a(Utils.m59783d(), (Bundle) null, str, str2, (Bundle) null);
        } else {
            throw new NullPointerException("Argument 'cls' of type String (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59684a(@AbstractC0208af String str, @AbstractC0208af String str2, @AbstractC0209ag Bundle bundle) {
        if (str == null) {
            throw new NullPointerException("Argument 'pkg' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str2 != null) {
            m59722a(Utils.m59783d(), (Bundle) null, str, str2, bundle);
        } else {
            throw new NullPointerException("Argument 'cls' of type String (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59685a(@AbstractC0208af String str, @AbstractC0208af String str2, @AbstractC0202a int i, @AbstractC0202a int i2) {
        if (str == null) {
            throw new NullPointerException("Argument 'pkg' of type String (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str2 != null) {
            Context d = Utils.m59783d();
            m59722a(d, (Bundle) null, str, str2, m59723a(d, i, i2));
            if (Build.VERSION.SDK_INT < 16 && (d instanceof Activity)) {
                ((Activity) d).overridePendingTransition(i, i2);
            }
        } else {
            throw new NullPointerException("Argument 'cls' of type String (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59736a(@AbstractC0208af Activity activity, @AbstractC0208af String str, @AbstractC0208af String str2) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str == null) {
            throw new NullPointerException("Argument 'pkg' of type String (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str2 != null) {
            m59722a(activity, (Bundle) null, str, str2, (Bundle) null);
        } else {
            throw new NullPointerException("Argument 'cls' of type String (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59734a(@AbstractC0208af Activity activity, @AbstractC0208af String str, @AbstractC0208af String str2, @AbstractC0209ag Bundle bundle) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str == null) {
            throw new NullPointerException("Argument 'pkg' of type String (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str2 != null) {
            m59722a(activity, (Bundle) null, str, str2, bundle);
        } else {
            throw new NullPointerException("Argument 'cls' of type String (#2 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59733a(@AbstractC0208af Activity activity, @AbstractC0208af String str, @AbstractC0208af String str2, View... viewArr) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str == null) {
            throw new NullPointerException("Argument 'pkg' of type String (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str2 != null) {
            m59722a(activity, (Bundle) null, str, str2, m59726a(activity, viewArr));
        } else {
            throw new NullPointerException("Argument 'cls' of type String (#2 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59735a(@AbstractC0208af Activity activity, @AbstractC0208af String str, @AbstractC0208af String str2, @AbstractC0202a int i, @AbstractC0202a int i2) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str == null) {
            throw new NullPointerException("Argument 'pkg' of type String (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str2 != null) {
            m59722a(activity, (Bundle) null, str, str2, m59723a((Context) activity, i, i2));
            if (Build.VERSION.SDK_INT < 16) {
                activity.overridePendingTransition(i, i2);
            }
        } else {
            throw new NullPointerException("Argument 'cls' of type String (#2 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59697a(@AbstractC0208af Bundle bundle, @AbstractC0208af String str, @AbstractC0208af String str2) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str == null) {
            throw new NullPointerException("Argument 'pkg' of type String (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str2 != null) {
            m59722a(Utils.m59783d(), bundle, str, str2, (Bundle) null);
        } else {
            throw new NullPointerException("Argument 'cls' of type String (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59695a(@AbstractC0208af Bundle bundle, @AbstractC0208af String str, @AbstractC0208af String str2, @AbstractC0209ag Bundle bundle2) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str == null) {
            throw new NullPointerException("Argument 'pkg' of type String (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str2 != null) {
            m59722a(Utils.m59783d(), bundle, str, str2, bundle2);
        } else {
            throw new NullPointerException("Argument 'cls' of type String (#2 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59696a(@AbstractC0208af Bundle bundle, @AbstractC0208af String str, @AbstractC0208af String str2, @AbstractC0202a int i, @AbstractC0202a int i2) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str == null) {
            throw new NullPointerException("Argument 'pkg' of type String (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str2 != null) {
            Context d = Utils.m59783d();
            m59722a(d, bundle, str, str2, m59723a(d, i, i2));
            if (Build.VERSION.SDK_INT < 16 && (d instanceof Activity)) {
                ((Activity) d).overridePendingTransition(i, i2);
            }
        } else {
            throw new NullPointerException("Argument 'cls' of type String (#2 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59708a(@AbstractC0208af Bundle bundle, @AbstractC0208af Activity activity, @AbstractC0208af String str, @AbstractC0208af String str2) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str == null) {
            throw new NullPointerException("Argument 'pkg' of type String (#2 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str2 != null) {
            m59722a(activity, bundle, str, str2, (Bundle) null);
        } else {
            throw new NullPointerException("Argument 'cls' of type String (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59702a(@AbstractC0208af Bundle bundle, @AbstractC0208af Activity activity, @AbstractC0208af String str, @AbstractC0208af String str2, @AbstractC0209ag Bundle bundle2) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str == null) {
            throw new NullPointerException("Argument 'pkg' of type String (#2 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str2 != null) {
            m59722a(activity, bundle, str, str2, bundle2);
        } else {
            throw new NullPointerException("Argument 'cls' of type String (#3 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59701a(@AbstractC0208af Bundle bundle, @AbstractC0208af Activity activity, @AbstractC0208af String str, @AbstractC0208af String str2, View... viewArr) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str == null) {
            throw new NullPointerException("Argument 'pkg' of type String (#2 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str2 != null) {
            m59722a(activity, bundle, str, str2, m59726a(activity, viewArr));
        } else {
            throw new NullPointerException("Argument 'cls' of type String (#3 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59706a(@AbstractC0208af Bundle bundle, @AbstractC0208af Activity activity, @AbstractC0208af String str, @AbstractC0208af String str2, @AbstractC0202a int i, @AbstractC0202a int i2) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str == null) {
            throw new NullPointerException("Argument 'pkg' of type String (#2 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str2 != null) {
            m59722a(activity, bundle, str, str2, m59723a((Context) activity, i, i2));
            if (Build.VERSION.SDK_INT < 16) {
                activity.overridePendingTransition(i, i2);
            }
        } else {
            throw new NullPointerException("Argument 'cls' of type String (#3 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static boolean m59721a(@AbstractC0208af Intent intent) {
        if (intent != null) {
            return m59718a(intent, Utils.m59783d(), (Bundle) null);
        }
        throw new NullPointerException("Argument 'intent' of type Intent (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static boolean m59717a(@AbstractC0208af Intent intent, @AbstractC0209ag Bundle bundle) {
        if (intent != null) {
            return m59718a(intent, Utils.m59783d(), bundle);
        }
        throw new NullPointerException("Argument 'intent' of type Intent (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static boolean m59720a(@AbstractC0208af Intent intent, @AbstractC0202a int i, @AbstractC0202a int i2) {
        if (intent != null) {
            Context d = Utils.m59783d();
            boolean a = m59718a(intent, d, m59723a(d, i, i2));
            if (a && Build.VERSION.SDK_INT < 16 && (d instanceof Activity)) {
                ((Activity) d).overridePendingTransition(i, i2);
            }
            return a;
        }
        throw new NullPointerException("Argument 'intent' of type Intent (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m59753a(@AbstractC0208af Activity activity, @AbstractC0208af Intent intent) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (intent != null) {
            m59718a(intent, activity, (Bundle) null);
        } else {
            throw new NullPointerException("Argument 'intent' of type Intent (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59747a(@AbstractC0208af Activity activity, @AbstractC0208af Intent intent, @AbstractC0209ag Bundle bundle) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (intent != null) {
            m59718a(intent, activity, bundle);
        } else {
            throw new NullPointerException("Argument 'intent' of type Intent (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59746a(@AbstractC0208af Activity activity, @AbstractC0208af Intent intent, View... viewArr) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (intent != null) {
            m59718a(intent, activity, m59726a(activity, viewArr));
        } else {
            throw new NullPointerException("Argument 'intent' of type Intent (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59751a(@AbstractC0208af Activity activity, @AbstractC0208af Intent intent, @AbstractC0202a int i, @AbstractC0202a int i2) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (intent != null) {
            m59718a(intent, activity, m59723a((Context) activity, i, i2));
            if (Build.VERSION.SDK_INT < 16) {
                activity.overridePendingTransition(i, i2);
            }
        } else {
            throw new NullPointerException("Argument 'intent' of type Intent (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59743a(@AbstractC0208af Activity activity, @AbstractC0208af Class<? extends Activity> cls, int i) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            m59745a(activity, (Bundle) null, activity.getPackageName(), cls.getName(), i, (Bundle) null);
        } else {
            throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59740a(@AbstractC0208af Activity activity, @AbstractC0208af Class<? extends Activity> cls, int i, @AbstractC0209ag Bundle bundle) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            m59745a(activity, (Bundle) null, activity.getPackageName(), cls.getName(), i, bundle);
        } else {
            throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59739a(@AbstractC0208af Activity activity, @AbstractC0208af Class<? extends Activity> cls, int i, View... viewArr) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            m59745a(activity, (Bundle) null, activity.getPackageName(), cls.getName(), i, m59726a(activity, viewArr));
        } else {
            throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59741a(@AbstractC0208af Activity activity, @AbstractC0208af Class<? extends Activity> cls, int i, @AbstractC0202a int i2, @AbstractC0202a int i3) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            m59745a(activity, (Bundle) null, activity.getPackageName(), cls.getName(), i, m59723a((Context) activity, i2, i3));
            if (Build.VERSION.SDK_INT < 16) {
                activity.overridePendingTransition(i2, i3);
            }
        } else {
            throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59715a(@AbstractC0208af Bundle bundle, @AbstractC0208af Activity activity, @AbstractC0208af Class<? extends Activity> cls, int i) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            m59745a(activity, bundle, activity.getPackageName(), cls.getName(), i, (Bundle) null);
        } else {
            throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#2 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59712a(@AbstractC0208af Bundle bundle, @AbstractC0208af Activity activity, @AbstractC0208af Class<? extends Activity> cls, int i, @AbstractC0209ag Bundle bundle2) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            m59745a(activity, bundle, activity.getPackageName(), cls.getName(), i, bundle2);
        } else {
            throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#2 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59711a(@AbstractC0208af Bundle bundle, @AbstractC0208af Activity activity, @AbstractC0208af Class<? extends Activity> cls, int i, View... viewArr) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            m59745a(activity, bundle, activity.getPackageName(), cls.getName(), i, m59726a(activity, viewArr));
        } else {
            throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#2 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59713a(@AbstractC0208af Bundle bundle, @AbstractC0208af Activity activity, @AbstractC0208af Class<? extends Activity> cls, int i, @AbstractC0202a int i2, @AbstractC0202a int i3) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls != null) {
            m59745a(activity, bundle, activity.getPackageName(), cls.getName(), i, m59723a((Context) activity, i2, i3));
            if (Build.VERSION.SDK_INT < 16) {
                activity.overridePendingTransition(i2, i3);
            }
        } else {
            throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#2 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59707a(@AbstractC0208af Bundle bundle, @AbstractC0208af Activity activity, @AbstractC0208af String str, @AbstractC0208af String str2, int i) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str == null) {
            throw new NullPointerException("Argument 'pkg' of type String (#2 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str2 != null) {
            m59745a(activity, bundle, str, str2, i, (Bundle) null);
        } else {
            throw new NullPointerException("Argument 'cls' of type String (#3 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59704a(@AbstractC0208af Bundle bundle, @AbstractC0208af Activity activity, @AbstractC0208af String str, @AbstractC0208af String str2, int i, @AbstractC0209ag Bundle bundle2) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str == null) {
            throw new NullPointerException("Argument 'pkg' of type String (#2 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str2 != null) {
            m59745a(activity, bundle, str, str2, i, bundle2);
        } else {
            throw new NullPointerException("Argument 'cls' of type String (#3 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59703a(@AbstractC0208af Bundle bundle, @AbstractC0208af Activity activity, @AbstractC0208af String str, @AbstractC0208af String str2, int i, View... viewArr) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#1 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str == null) {
            throw new NullPointerException("Argument 'pkg' of type String (#2 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str2 != null) {
            m59745a(activity, bundle, str, str2, i, m59726a(activity, viewArr));
        } else {
            throw new NullPointerException("Argument 'cls' of type String (#3 out of 6, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59705a(@AbstractC0208af Bundle bundle, @AbstractC0208af Activity activity, @AbstractC0208af String str, @AbstractC0208af String str2, int i, @AbstractC0202a int i2, @AbstractC0202a int i3) {
        if (bundle == null) {
            throw new NullPointerException("Argument 'extras' of type Bundle (#0 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#1 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str == null) {
            throw new NullPointerException("Argument 'pkg' of type String (#2 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (str2 != null) {
            m59745a(activity, bundle, str, str2, i, m59723a((Context) activity, i2, i3));
            if (Build.VERSION.SDK_INT < 16) {
                activity.overridePendingTransition(i2, i3);
            }
        } else {
            throw new NullPointerException("Argument 'cls' of type String (#3 out of 7, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59752a(@AbstractC0208af Activity activity, @AbstractC0208af Intent intent, int i) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (intent != null) {
            m59719a(intent, activity, i, (Bundle) null);
        } else {
            throw new NullPointerException("Argument 'intent' of type Intent (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59749a(@AbstractC0208af Activity activity, @AbstractC0208af Intent intent, int i, @AbstractC0209ag Bundle bundle) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (intent != null) {
            m59719a(intent, activity, i, bundle);
        } else {
            throw new NullPointerException("Argument 'intent' of type Intent (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59748a(@AbstractC0208af Activity activity, @AbstractC0208af Intent intent, int i, View... viewArr) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (intent != null) {
            m59719a(intent, activity, i, m59726a(activity, viewArr));
        } else {
            throw new NullPointerException("Argument 'intent' of type Intent (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59750a(@AbstractC0208af Activity activity, @AbstractC0208af Intent intent, int i, @AbstractC0202a int i2, @AbstractC0202a int i3) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (intent != null) {
            m59719a(intent, activity, i, m59723a((Context) activity, i2, i3));
            if (Build.VERSION.SDK_INT < 16) {
                activity.overridePendingTransition(i2, i3);
            }
        } else {
            throw new NullPointerException("Argument 'intent' of type Intent (#1 out of 5, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59682a(@AbstractC0208af Intent[] intentArr) {
        if (intentArr != null) {
            m59680a(intentArr, Utils.m59783d(), (Bundle) null);
            return;
        }
        throw new NullPointerException("Argument 'intents' of type Intent[] (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m59679a(@AbstractC0208af Intent[] intentArr, @AbstractC0209ag Bundle bundle) {
        if (intentArr != null) {
            m59680a(intentArr, Utils.m59783d(), bundle);
            return;
        }
        throw new NullPointerException("Argument 'intents' of type Intent[] (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m59681a(@AbstractC0208af Intent[] intentArr, @AbstractC0202a int i, @AbstractC0202a int i2) {
        if (intentArr != null) {
            Context d = Utils.m59783d();
            m59680a(intentArr, d, m59723a(d, i, i2));
            if (Build.VERSION.SDK_INT < 16 && (d instanceof Activity)) {
                ((Activity) d).overridePendingTransition(i, i2);
                return;
            }
            return;
        }
        throw new NullPointerException("Argument 'intents' of type Intent[] (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m59729a(@AbstractC0208af Activity activity, @AbstractC0208af Intent[] intentArr) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (intentArr != null) {
            m59680a(intentArr, activity, (Bundle) null);
        } else {
            throw new NullPointerException("Argument 'intents' of type Intent[] (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59727a(@AbstractC0208af Activity activity, @AbstractC0208af Intent[] intentArr, @AbstractC0209ag Bundle bundle) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (intentArr != null) {
            m59680a(intentArr, activity, bundle);
        } else {
            throw new NullPointerException("Argument 'intents' of type Intent[] (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59728a(@AbstractC0208af Activity activity, @AbstractC0208af Intent[] intentArr, @AbstractC0202a int i, @AbstractC0202a int i2) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (intentArr != null) {
            m59680a(intentArr, activity, m59723a((Context) activity, i, i2));
            if (Build.VERSION.SDK_INT < 16) {
                activity.overridePendingTransition(i, i2);
            }
        } else {
            throw new NullPointerException("Argument 'intents' of type Intent[] (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59757a() throws SecurityException {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        intent.setFlags(C16398a.f51297ad);
        m59721a(intent);
    }

    /* renamed from: b */
    public static void m59678b() {
        m59687a(Utils.m59791a().getPackageName());
    }

    /* renamed from: a */
    public static void m59687a(@AbstractC0208af String str) {
        if (str != null) {
            m59667b(str, m59668b(str));
            return;
        }
        throw new NullPointerException("Argument 'pkg' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static List<Activity> m59665c() {
        return Utils.m59784c();
    }

    /* renamed from: d */
    public static String m59660d() {
        return m59668b(Utils.m59791a().getPackageName());
    }

    /* renamed from: b */
    public static String m59668b(@AbstractC0208af String str) {
        if (str != null) {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.setPackage(str);
            ResolveInfo next = Utils.m59791a().getPackageManager().queryIntentActivities(intent, 0).iterator().next();
            if (next != null) {
                return next.activityInfo.name;
            }
            return "no launcher activity of " + str;
        }
        throw new NullPointerException("Argument 'pkg' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public static Activity m59657e() {
        return Utils.m59785b().m59774a();
    }

    /* renamed from: b */
    public static boolean m59673b(Context context) {
        return m59755a(m59724a(context));
    }

    /* renamed from: a */
    public static boolean m59755a(Activity activity) {
        return activity != null && !activity.isFinishing() && (Build.VERSION.SDK_INT < 17 || !activity.isDestroyed());
    }

    /* renamed from: b */
    public static boolean m59676b(@AbstractC0208af Activity activity) {
        if (activity != null) {
            for (Activity activity2 : Utils.m59784c()) {
                if (activity2.equals(activity)) {
                    return true;
                }
            }
            return false;
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static boolean m59671b(@AbstractC0208af Class<? extends Activity> cls) {
        if (cls != null) {
            for (Activity activity : Utils.m59784c()) {
                if (activity.getClass().equals(cls)) {
                    return true;
                }
            }
            return false;
        }
        throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static void m59664c(@AbstractC0208af Activity activity) {
        if (activity != null) {
            m59732a(activity, false);
            return;
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m59732a(@AbstractC0208af Activity activity, boolean z) {
        if (activity != null) {
            activity.finish();
            if (!z) {
                activity.overridePendingTransition(0, 0);
                return;
            }
            return;
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m59754a(@AbstractC0208af Activity activity, @AbstractC0202a int i, @AbstractC0202a int i2) {
        if (activity != null) {
            activity.finish();
            activity.overridePendingTransition(i, i2);
            return;
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static void m59663c(@AbstractC0208af Class<? extends Activity> cls) {
        if (cls != null) {
            m59690a(cls, false);
            return;
        }
        throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m59690a(@AbstractC0208af Class<? extends Activity> cls, boolean z) {
        if (cls != null) {
            for (Activity activity : Utils.m59784c()) {
                if (activity.getClass().equals(cls)) {
                    activity.finish();
                    if (!z) {
                        activity.overridePendingTransition(0, 0);
                    }
                }
            }
            return;
        }
        throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static void m59670b(@AbstractC0208af Class<? extends Activity> cls, @AbstractC0202a int i, @AbstractC0202a int i2) {
        if (cls != null) {
            for (Activity activity : Utils.m59784c()) {
                if (activity.getClass().equals(cls)) {
                    activity.finish();
                    activity.overridePendingTransition(i, i2);
                }
            }
            return;
        }
        throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static boolean m59675b(@AbstractC0208af Activity activity, boolean z) {
        if (activity != null) {
            return m59730a(activity, z, false);
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static boolean m59730a(@AbstractC0208af Activity activity, boolean z, boolean z2) {
        if (activity != null) {
            LinkedList<Activity> c = Utils.m59784c();
            for (int size = c.size() - 1; size >= 0; size--) {
                Activity activity2 = c.get(size);
                if (activity2.equals(activity)) {
                    if (z) {
                        m59732a(activity2, z2);
                    }
                    return true;
                }
                m59732a(activity2, z2);
            }
            return false;
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static boolean m59731a(@AbstractC0208af Activity activity, boolean z, @AbstractC0202a int i, @AbstractC0202a int i2) {
        if (activity != null) {
            LinkedList<Activity> c = Utils.m59784c();
            for (int size = c.size() - 1; size >= 0; size--) {
                Activity activity2 = c.get(size);
                if (activity2.equals(activity)) {
                    if (z) {
                        m59754a(activity2, i, i2);
                    }
                    return true;
                }
                m59754a(activity2, i, i2);
            }
            return false;
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static boolean m59669b(@AbstractC0208af Class<? extends Activity> cls, boolean z) {
        if (cls != null) {
            return m59688a(cls, z, false);
        }
        throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static boolean m59688a(@AbstractC0208af Class<? extends Activity> cls, boolean z, boolean z2) {
        if (cls != null) {
            LinkedList<Activity> c = Utils.m59784c();
            for (int size = c.size() - 1; size >= 0; size--) {
                Activity activity = c.get(size);
                if (activity.getClass().equals(cls)) {
                    if (z) {
                        m59732a(activity, z2);
                    }
                    return true;
                }
                m59732a(activity, z2);
            }
            return false;
        }
        throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static boolean m59689a(@AbstractC0208af Class<? extends Activity> cls, boolean z, @AbstractC0202a int i, @AbstractC0202a int i2) {
        if (cls != null) {
            LinkedList<Activity> c = Utils.m59784c();
            for (int size = c.size() - 1; size >= 0; size--) {
                Activity activity = c.get(size);
                if (activity.getClass().equals(cls)) {
                    if (z) {
                        m59754a(activity, i, i2);
                    }
                    return true;
                }
                m59754a(activity, i, i2);
            }
            return false;
        }
        throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    public static void m59658d(@AbstractC0208af Class<? extends Activity> cls) {
        if (cls != null) {
            m59661c(cls, false);
            return;
        }
        throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static void m59661c(@AbstractC0208af Class<? extends Activity> cls, boolean z) {
        if (cls != null) {
            LinkedList<Activity> c = Utils.m59784c();
            for (int size = c.size() - 1; size >= 0; size--) {
                Activity activity = c.get(size);
                if (!activity.getClass().equals(cls)) {
                    m59732a(activity, z);
                }
            }
            return;
        }
        throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static void m59662c(@AbstractC0208af Class<? extends Activity> cls, @AbstractC0202a int i, @AbstractC0202a int i2) {
        if (cls != null) {
            LinkedList<Activity> c = Utils.m59784c();
            for (int size = c.size() - 1; size >= 0; size--) {
                Activity activity = c.get(size);
                if (!activity.getClass().equals(cls)) {
                    m59754a(activity, i, i2);
                }
            }
            return;
        }
        throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: f */
    public static void m59654f() {
        m59683a(false);
    }

    /* renamed from: a */
    public static void m59683a(boolean z) {
        LinkedList<Activity> c = Utils.m59784c();
        for (int size = c.size() - 1; size >= 0; size--) {
            Activity activity = c.get(size);
            activity.finish();
            if (!z) {
                activity.overridePendingTransition(0, 0);
            }
        }
    }

    /* renamed from: a */
    public static void m59756a(@AbstractC0202a int i, @AbstractC0202a int i2) {
        LinkedList<Activity> c = Utils.m59784c();
        for (int size = c.size() - 1; size >= 0; size--) {
            Activity activity = c.get(size);
            activity.finish();
            activity.overridePendingTransition(i, i2);
        }
    }

    /* renamed from: g */
    public static void m59652g() {
        m59666b(false);
    }

    /* renamed from: b */
    public static void m59666b(boolean z) {
        LinkedList<Activity> c = Utils.m59784c();
        for (int size = c.size() - 2; size >= 0; size--) {
            m59732a(c.get(size), z);
        }
    }

    /* renamed from: b */
    public static void m59677b(@AbstractC0202a int i, @AbstractC0202a int i2) {
        LinkedList<Activity> c = Utils.m59784c();
        for (int size = c.size() - 2; size >= 0; size--) {
            m59754a(c.get(size), i, i2);
        }
    }

    /* renamed from: d */
    public static Drawable m59659d(@AbstractC0208af Activity activity) {
        if (activity != null) {
            return m59725a(activity.getComponentName());
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public static Drawable m59655e(@AbstractC0208af Class<? extends Activity> cls) {
        if (cls != null) {
            return m59725a(new ComponentName(Utils.m59791a(), cls));
        }
        throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static Drawable m59725a(@AbstractC0208af ComponentName componentName) {
        if (componentName != null) {
            try {
                return Utils.m59791a().getPackageManager().getActivityIcon(componentName);
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                return null;
            }
        } else {
            throw new NullPointerException("Argument 'activityName' of type ComponentName (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: e */
    public static Drawable m59656e(@AbstractC0208af Activity activity) {
        if (activity != null) {
            return m59674b(activity.getComponentName());
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: f */
    public static Drawable m59653f(@AbstractC0208af Class<? extends Activity> cls) {
        if (cls != null) {
            return m59674b(new ComponentName(Utils.m59791a(), cls));
        }
        throw new NullPointerException("Argument 'clz' of type Class<? extends Activity> (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static Drawable m59674b(@AbstractC0208af ComponentName componentName) {
        if (componentName != null) {
            try {
                return Utils.m59791a().getPackageManager().getActivityLogo(componentName);
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                return null;
            }
        } else {
            throw new NullPointerException("Argument 'activityName' of type ComponentName (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    private static void m59722a(Context context, Bundle bundle, String str, String str2, @AbstractC0209ag Bundle bundle2) {
        Intent intent = new Intent("android.intent.action.VIEW");
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        intent.setComponent(new ComponentName(str, str2));
        m59718a(intent, context, bundle2);
    }

    /* renamed from: a */
    private static boolean m59718a(Intent intent, Context context, Bundle bundle) {
        if (!m59672b(intent)) {
            Log.e("ActivityUtils", "intent is unavailable");
            return false;
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(C16398a.f51297ad);
        }
        if (bundle == null || Build.VERSION.SDK_INT < 16) {
            context.startActivity(intent);
            return true;
        }
        context.startActivity(intent, bundle);
        return true;
    }

    /* renamed from: b */
    private static boolean m59672b(Intent intent) {
        return Utils.m59791a().getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    /* renamed from: a */
    private static boolean m59745a(Activity activity, Bundle bundle, String str, String str2, int i, @AbstractC0209ag Bundle bundle2) {
        Intent intent = new Intent("android.intent.action.VIEW");
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        intent.setComponent(new ComponentName(str, str2));
        return m59719a(intent, activity, i, bundle2);
    }

    /* renamed from: a */
    private static boolean m59719a(Intent intent, Activity activity, int i, @AbstractC0209ag Bundle bundle) {
        if (!m59672b(intent)) {
            Log.e("ActivityUtils", "intent is unavailable");
            return false;
        } else if (bundle == null || Build.VERSION.SDK_INT < 16) {
            activity.startActivityForResult(intent, i);
            return true;
        } else {
            activity.startActivityForResult(intent, i, bundle);
            return true;
        }
    }

    /* renamed from: a */
    private static void m59680a(Intent[] intentArr, Context context, @AbstractC0209ag Bundle bundle) {
        if (!(context instanceof Activity)) {
            for (Intent intent : intentArr) {
                intent.addFlags(C16398a.f51297ad);
            }
        }
        if (bundle == null || Build.VERSION.SDK_INT < 16) {
            context.startActivities(intentArr);
        } else {
            context.startActivities(intentArr, bundle);
        }
    }

    /* renamed from: a */
    private static Bundle m59723a(Context context, int i, int i2) {
        return ActivityOptionsCompat.makeCustomAnimation(context, i, i2).toBundle();
    }

    /* renamed from: a */
    private static Bundle m59726a(Activity activity, View[] viewArr) {
        int length;
        if (Build.VERSION.SDK_INT < 21 || viewArr == null || (length = viewArr.length) <= 0) {
            return null;
        }
        Pair[] pairArr = new Pair[length];
        for (int i = 0; i < length; i++) {
            pairArr[i] = Pair.create(viewArr[i], viewArr[i].getTransitionName());
        }
        return ActivityOptionsCompat.makeSceneTransitionAnimation(activity, pairArr).toBundle();
    }
}
