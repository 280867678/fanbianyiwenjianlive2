package com.jaeger.library;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0250x;
import android.support.design.widget.CoordinatorLayout;
import android.support.p019v4.widget.DrawerLayout;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.one.cucumber.utils.C10678bc;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: com.jaeger.library.b */
/* loaded from: classes3.dex */
public class C7741b {

    /* renamed from: a */
    public static final int f25691a = 112;

    /* renamed from: b */
    private static final int f25692b = C7735R.C7738id.statusbarutil_fake_status_bar_view;

    /* renamed from: c */
    private static final int f25693c = C7735R.C7738id.statusbarutil_translucent_view;

    /* renamed from: d */
    private static final int f25694d = -123;

    /* renamed from: a */
    public static void m44001a(Activity activity, @AbstractC0237k int i) {
        m44000a(activity, i, 112);
    }

    /* renamed from: a */
    public static void m44000a(Activity activity, @AbstractC0237k int i, @AbstractC0250x(m72204a = 0, m72203b = 255) int i2) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.getWindow().addFlags(Integer.MIN_VALUE);
            activity.getWindow().clearFlags(67108864);
            activity.getWindow().setStatusBarColor(m44003a(i, i2));
        } else if (Build.VERSION.SDK_INT >= 19) {
            activity.getWindow().addFlags(67108864);
            ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
            View findViewById = viewGroup.findViewById(f25692b);
            if (findViewById != null) {
                if (findViewById.getVisibility() == 8) {
                    findViewById.setVisibility(0);
                }
                findViewById.setBackgroundColor(m44003a(i, i2));
            } else {
                viewGroup.addView(m43981c(activity, i, i2));
            }
            m43967h(activity);
        }
    }

    /* renamed from: b */
    public static void m43990b(Activity activity, int i) {
        m43989b(activity, i, 112);
    }

    /* renamed from: b */
    public static void m43989b(Activity activity, @AbstractC0237k int i, @AbstractC0250x(m72204a = 0, m72203b = 255) int i2) {
        if (Build.VERSION.SDK_INT >= 19) {
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(16908290);
            View childAt = viewGroup.getChildAt(0);
            int a = m43993a((Context) activity);
            if (childAt == null || !(childAt instanceof CoordinatorLayout)) {
                viewGroup.setPadding(0, a, 0, 0);
                viewGroup.setBackgroundColor(m44003a(i, i2));
            } else {
                final CoordinatorLayout coordinatorLayout = (CoordinatorLayout) childAt;
                if (Build.VERSION.SDK_INT < 21) {
                    coordinatorLayout.setFitsSystemWindows(false);
                    viewGroup.setBackgroundColor(m44003a(i, i2));
                    if (viewGroup.getPaddingTop() < a) {
                        viewGroup.setPadding(0, a, 0, 0);
                        coordinatorLayout.post(new Runnable() { // from class: com.jaeger.library.b.1
                            @Override // java.lang.Runnable
                            public void run() {
                                CoordinatorLayout.this.requestLayout();
                            }
                        });
                    }
                } else {
                    coordinatorLayout.setStatusBarBackgroundColor(m44003a(i, i2));
                }
            }
            m43965i(activity);
        }
    }

    /* renamed from: c */
    public static void m43982c(Activity activity, @AbstractC0237k int i) {
        m44000a(activity, i, 0);
    }

    @Deprecated
    /* renamed from: d */
    public static void m43976d(Activity activity, @AbstractC0237k int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            m43963j(activity);
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(16908290);
            View findViewById = viewGroup.findViewById(f25692b);
            if (findViewById != null) {
                if (findViewById.getVisibility() == 8) {
                    findViewById.setVisibility(0);
                }
                findViewById.setBackgroundColor(i);
            } else {
                viewGroup.addView(m43966h(activity, i));
            }
            m43967h(activity);
        }
    }

    /* renamed from: a */
    public static void m44002a(Activity activity) {
        m43972e(activity, 112);
    }

    /* renamed from: e */
    public static void m43972e(Activity activity, @AbstractC0250x(m72204a = 0, m72203b = 255) int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            m43991b(activity);
            m43968g(activity, i);
        }
    }

    /* renamed from: f */
    public static void m43970f(Activity activity, @AbstractC0250x(m72204a = 0, m72203b = 255) int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            m43963j(activity);
            m43968g(activity, i);
        }
    }

    /* renamed from: b */
    public static void m43991b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 19) {
            m43963j(activity);
            m43967h(activity);
        }
    }

    @Deprecated
    /* renamed from: c */
    public static void m43983c(Activity activity) {
        if (Build.VERSION.SDK_INT >= 19) {
            activity.getWindow().addFlags(67108864);
            m43967h(activity);
        }
    }

    /* renamed from: a */
    public static void m43997a(Activity activity, DrawerLayout drawerLayout, @AbstractC0237k int i) {
        m43996a(activity, drawerLayout, i, 112);
    }

    /* renamed from: b */
    public static void m43986b(Activity activity, DrawerLayout drawerLayout, @AbstractC0237k int i) {
        m43996a(activity, drawerLayout, i, 0);
    }

    /* renamed from: a */
    public static void m43996a(Activity activity, DrawerLayout drawerLayout, @AbstractC0237k int i, @AbstractC0250x(m72204a = 0, m72203b = 255) int i2) {
        if (Build.VERSION.SDK_INT >= 19) {
            if (Build.VERSION.SDK_INT >= 21) {
                activity.getWindow().addFlags(Integer.MIN_VALUE);
                activity.getWindow().clearFlags(67108864);
                activity.getWindow().setStatusBarColor(0);
            } else {
                activity.getWindow().addFlags(67108864);
            }
            ViewGroup viewGroup = (ViewGroup) drawerLayout.getChildAt(0);
            View findViewById = viewGroup.findViewById(f25692b);
            if (findViewById != null) {
                if (findViewById.getVisibility() == 8) {
                    findViewById.setVisibility(0);
                }
                findViewById.setBackgroundColor(i);
            } else {
                viewGroup.addView(m43966h(activity, i), 0);
            }
            if (!(viewGroup instanceof LinearLayout) && viewGroup.getChildAt(1) != null) {
                viewGroup.getChildAt(1).setPadding(viewGroup.getPaddingLeft(), m43993a((Context) activity) + viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
            }
            m43992a(drawerLayout, viewGroup);
            m43968g(activity, i2);
        }
    }

    /* renamed from: a */
    private static void m43992a(DrawerLayout drawerLayout, ViewGroup viewGroup) {
        drawerLayout.setFitsSystemWindows(false);
        viewGroup.setFitsSystemWindows(false);
        viewGroup.setClipToPadding(true);
        ((ViewGroup) drawerLayout.getChildAt(1)).setFitsSystemWindows(false);
    }

    @Deprecated
    /* renamed from: c */
    public static void m43979c(Activity activity, DrawerLayout drawerLayout, @AbstractC0237k int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            activity.getWindow().addFlags(67108864);
            ViewGroup viewGroup = (ViewGroup) drawerLayout.getChildAt(0);
            View findViewById = viewGroup.findViewById(f25692b);
            if (findViewById != null) {
                if (findViewById.getVisibility() == 8) {
                    findViewById.setVisibility(0);
                }
                findViewById.setBackgroundColor(m44003a(i, 112));
            } else {
                viewGroup.addView(m43966h(activity, i), 0);
            }
            if (!(viewGroup instanceof LinearLayout) && viewGroup.getChildAt(1) != null) {
                viewGroup.getChildAt(1).setPadding(0, m43993a((Context) activity), 0, 0);
            }
            m43992a(drawerLayout, viewGroup);
        }
    }

    /* renamed from: a */
    public static void m43998a(Activity activity, DrawerLayout drawerLayout) {
        m43975d(activity, drawerLayout, 112);
    }

    /* renamed from: d */
    public static void m43975d(Activity activity, DrawerLayout drawerLayout, @AbstractC0250x(m72204a = 0, m72203b = 255) int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            m43987b(activity, drawerLayout);
            m43968g(activity, i);
        }
    }

    /* renamed from: b */
    public static void m43987b(Activity activity, DrawerLayout drawerLayout) {
        if (Build.VERSION.SDK_INT >= 19) {
            if (Build.VERSION.SDK_INT >= 21) {
                activity.getWindow().addFlags(Integer.MIN_VALUE);
                activity.getWindow().clearFlags(67108864);
                activity.getWindow().setStatusBarColor(0);
            } else {
                activity.getWindow().addFlags(67108864);
            }
            ViewGroup viewGroup = (ViewGroup) drawerLayout.getChildAt(0);
            if (!(viewGroup instanceof LinearLayout) && viewGroup.getChildAt(1) != null) {
                viewGroup.getChildAt(1).setPadding(0, m43993a((Context) activity), 0, 0);
            }
            m43992a(drawerLayout, viewGroup);
        }
    }

    @Deprecated
    /* renamed from: c */
    public static void m43980c(Activity activity, DrawerLayout drawerLayout) {
        if (Build.VERSION.SDK_INT >= 19) {
            activity.getWindow().addFlags(67108864);
            ViewGroup viewGroup = (ViewGroup) drawerLayout.getChildAt(0);
            viewGroup.setFitsSystemWindows(true);
            viewGroup.setClipToPadding(true);
            ((ViewGroup) drawerLayout.getChildAt(1)).setFitsSystemWindows(false);
            drawerLayout.setFitsSystemWindows(false);
        }
    }

    /* renamed from: a */
    public static void m43995a(Activity activity, View view) {
        m43999a(activity, 0, view);
    }

    /* renamed from: b */
    public static void m43985b(Activity activity, View view) {
        m43999a(activity, 112, view);
    }

    /* renamed from: a */
    public static void m43999a(Activity activity, @AbstractC0250x(m72204a = 0, m72203b = 255) int i, View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            m43965i(activity);
            m43968g(activity, i);
            if (view != null) {
                Object tag = view.getTag(f25694d);
                if (tag == null || !((Boolean) tag).booleanValue()) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin + m43993a((Context) activity), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                    view.setTag(f25694d, true);
                }
            }
        }
    }

    /* renamed from: c */
    public static void m43978c(Activity activity, View view) {
        m43988b(activity, 112, view);
    }

    /* renamed from: d */
    public static void m43974d(Activity activity, View view) {
        m43988b(activity, 0, view);
    }

    /* renamed from: b */
    public static void m43988b(Activity activity, @AbstractC0250x(m72204a = 0, m72203b = 255) int i, View view) {
        m43999a(activity, i, view);
        if (Build.VERSION.SDK_INT >= 19 && Build.VERSION.SDK_INT < 21) {
            m43969g(activity);
        }
    }

    /* renamed from: d */
    public static void m43977d(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        View findViewById = viewGroup.findViewById(f25692b);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        View findViewById2 = viewGroup.findViewById(f25693c);
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
    }

    @TargetApi(23)
    /* renamed from: e */
    public static void m43973e(Activity activity) {
        m43994a(activity, true);
        m43984b(activity, true);
        if (Build.VERSION.SDK_INT >= 23) {
            activity.getWindow().getDecorView().setSystemUiVisibility(9216);
        }
    }

    @TargetApi(23)
    /* renamed from: f */
    public static void m43971f(Activity activity) {
        m43994a(activity, false);
        m43984b(activity, false);
        if (Build.VERSION.SDK_INT >= 23) {
            activity.getWindow().getDecorView().setSystemUiVisibility(1024);
        }
    }

    /* renamed from: a */
    private static void m43994a(@AbstractC0208af Activity activity, boolean z) {
        Class<?> cls = activity.getWindow().getClass();
        try {
            Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
            int i = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
            Method method = cls.getMethod("setExtraFlags", Integer.TYPE, Integer.TYPE);
            Window window = activity.getWindow();
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(z ? i : 0);
            objArr[1] = Integer.valueOf(i);
            method.invoke(window, objArr);
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    private static void m43984b(@AbstractC0208af Activity activity, boolean z) {
        try {
            WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
            Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
            Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
            declaredField.setAccessible(true);
            declaredField2.setAccessible(true);
            int i = declaredField.getInt(null);
            int i2 = declaredField2.getInt(attributes);
            declaredField2.setInt(attributes, z ? i2 | i : (i ^ (-1)) & i2);
            activity.getWindow().setAttributes(attributes);
        } catch (Exception unused) {
        }
    }

    @TargetApi(19)
    /* renamed from: g */
    private static void m43969g(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        View findViewById = viewGroup.findViewById(f25692b);
        if (findViewById != null) {
            viewGroup.removeView(findViewById);
            ((ViewGroup) ((ViewGroup) activity.findViewById(16908290)).getChildAt(0)).setPadding(0, 0, 0, 0);
        }
    }

    /* renamed from: g */
    private static void m43968g(Activity activity, @AbstractC0250x(m72204a = 0, m72203b = 255) int i) {
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(16908290);
        View findViewById = viewGroup.findViewById(f25693c);
        if (findViewById != null) {
            if (findViewById.getVisibility() == 8) {
                findViewById.setVisibility(0);
            }
            findViewById.setBackgroundColor(Color.argb(i, 0, 0, 0));
            return;
        }
        viewGroup.addView(m43964i(activity, i));
    }

    /* renamed from: h */
    private static View m43966h(Activity activity, @AbstractC0237k int i) {
        return m43981c(activity, i, 0);
    }

    /* renamed from: c */
    private static View m43981c(Activity activity, @AbstractC0237k int i, int i2) {
        View view = new View(activity);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, m43993a((Context) activity)));
        view.setBackgroundColor(m44003a(i, i2));
        view.setId(f25692b);
        return view;
    }

    /* renamed from: h */
    private static void m43967h(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(16908290);
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                childAt.setFitsSystemWindows(true);
                ((ViewGroup) childAt).setClipToPadding(true);
            }
        }
    }

    /* renamed from: i */
    private static void m43965i(Activity activity) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.getWindow().setStatusBarColor(0);
            activity.getWindow().getDecorView().setSystemUiVisibility(C10678bc.f36266a);
        } else if (Build.VERSION.SDK_INT >= 19) {
            activity.getWindow().setFlags(67108864, 67108864);
        }
    }

    @TargetApi(19)
    /* renamed from: j */
    private static void m43963j(Activity activity) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.getWindow().addFlags(Integer.MIN_VALUE);
            activity.getWindow().clearFlags(67108864);
            activity.getWindow().addFlags(134217728);
            activity.getWindow().setStatusBarColor(0);
            return;
        }
        activity.getWindow().addFlags(67108864);
    }

    /* renamed from: i */
    private static View m43964i(Activity activity, int i) {
        View view = new View(activity);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, m43993a((Context) activity)));
        view.setBackgroundColor(Color.argb(i, 0, 0, 0));
        view.setId(f25693c);
        return view;
    }

    /* renamed from: a */
    private static int m43993a(Context context) {
        return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("status_bar_height", "dimen", "android"));
    }

    /* renamed from: a */
    private static int m44003a(@AbstractC0237k int i, int i2) {
        if (i2 == 0) {
            return i;
        }
        float f = 1.0f - (i2 / 255.0f);
        double d = ((i >> 16) & 255) * f;
        Double.isNaN(d);
        int i3 = (int) (d + 0.5d);
        double d2 = ((i >> 8) & 255) * f;
        Double.isNaN(d2);
        double d3 = (i & 255) * f;
        Double.isNaN(d3);
        return ((int) (d3 + 0.5d)) | (i3 << 16) | (-16777216) | (((int) (d2 + 0.5d)) << 8);
    }
}
