package com.jaeger.library;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.drawerlayout.widget.DrawerLayout;

/* renamed from: com.jaeger.library.b */
/* loaded from: classes2.dex */
public class StatusBarUtil {

    /* renamed from: a */
    public static final int f26703a = 112;

    /* renamed from: b */
    private static final int f26704b = C4704R.C4706id.statusbarutil_fake_status_bar_view;

    /* renamed from: c */
    private static final int f26705c = C4704R.C4706id.statusbarutil_translucent_view;

    /* renamed from: d */
    private static final int f26706d = -123;

    /* renamed from: a */
    private static int m14658a(@ColorInt int i, int i2) {
        if (i2 == 0) {
            return i;
        }
        float f = 1.0f - (i2 / 255.0f);
        return ((int) (((i & 255) * f) + 0.5d)) | (((int) ((((i >> 16) & 255) * f) + 0.5d)) << 16) | ViewCompat.f5179s | (((int) ((((i >> 8) & 255) * f) + 0.5d)) << 8);
    }

    /* renamed from: a */
    public static void m14656a(Activity activity, @ColorInt int i) {
        m14655a(activity, i, 112);
    }

    /* renamed from: a */
    public static void m14655a(Activity activity, @ColorInt int i, @IntRange(from = 0, m43838to = 255) int i2) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.getWindow().addFlags(Integer.MIN_VALUE);
            activity.getWindow().clearFlags(67108864);
            activity.getWindow().setStatusBarColor(m14658a(i, i2));
        } else if (Build.VERSION.SDK_INT >= 19) {
            activity.getWindow().addFlags(67108864);
            ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
            View findViewById = viewGroup.findViewById(f26704b);
            if (findViewById != null) {
                if (findViewById.getVisibility() == 8) {
                    findViewById.setVisibility(0);
                }
                findViewById.setBackgroundColor(m14658a(i, i2));
            } else {
                viewGroup.addView(m14638c(activity, i, i2));
            }
            m14628f(activity);
        }
    }

    /* renamed from: b */
    public static void m14646b(Activity activity, int i) {
        m14645b(activity, i, 112);
    }

    /* renamed from: b */
    public static void m14645b(Activity activity, @ColorInt int i, @IntRange(from = 0, m43838to = 255) int i2) {
        if (Build.VERSION.SDK_INT >= 19) {
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(16908290);
            View childAt = viewGroup.getChildAt(0);
            int a = m14649a((Context) activity);
            if (childAt == null || !(childAt instanceof CoordinatorLayout)) {
                viewGroup.setPadding(0, a, 0, 0);
                viewGroup.setBackgroundColor(m14658a(i, i2));
            } else {
                final CoordinatorLayout coordinatorLayout = (CoordinatorLayout) childAt;
                if (Build.VERSION.SDK_INT < 21) {
                    coordinatorLayout.setFitsSystemWindows(false);
                    viewGroup.setBackgroundColor(m14658a(i, i2));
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
                    coordinatorLayout.setStatusBarBackgroundColor(m14658a(i, i2));
                }
            }
            m14626g(activity);
        }
    }

    /* renamed from: c */
    public static void m14639c(Activity activity, @ColorInt int i) {
        m14655a(activity, i, 0);
    }

    @Deprecated
    /* renamed from: d */
    public static void m14633d(Activity activity, @ColorInt int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            m14624h(activity);
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(16908290);
            View findViewById = viewGroup.findViewById(f26704b);
            if (findViewById != null) {
                if (findViewById.getVisibility() == 8) {
                    findViewById.setVisibility(0);
                }
                findViewById.setBackgroundColor(i);
            } else {
                viewGroup.addView(m14623h(activity, i));
            }
            m14628f(activity);
        }
    }

    /* renamed from: a */
    public static void m14657a(Activity activity) {
        m14629e(activity, 112);
    }

    /* renamed from: e */
    public static void m14629e(Activity activity, @IntRange(from = 0, m43838to = 255) int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            m14647b(activity);
            m14625g(activity, i);
        }
    }

    /* renamed from: f */
    public static void m14627f(Activity activity, @IntRange(from = 0, m43838to = 255) int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            m14624h(activity);
            m14625g(activity, i);
        }
    }

    /* renamed from: b */
    public static void m14647b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 19) {
            m14624h(activity);
            m14628f(activity);
        }
    }

    @Deprecated
    /* renamed from: c */
    public static void m14640c(Activity activity) {
        if (Build.VERSION.SDK_INT >= 19) {
            activity.getWindow().addFlags(67108864);
            m14628f(activity);
        }
    }

    /* renamed from: a */
    public static void m14651a(Activity activity, DrawerLayout drawerLayout, @ColorInt int i) {
        m14650a(activity, drawerLayout, i, 112);
    }

    /* renamed from: b */
    public static void m14641b(Activity activity, DrawerLayout drawerLayout, @ColorInt int i) {
        m14650a(activity, drawerLayout, i, 0);
    }

    /* renamed from: a */
    public static void m14650a(Activity activity, DrawerLayout drawerLayout, @ColorInt int i, @IntRange(from = 0, m43838to = 255) int i2) {
        if (Build.VERSION.SDK_INT >= 19) {
            if (Build.VERSION.SDK_INT >= 21) {
                activity.getWindow().addFlags(Integer.MIN_VALUE);
                activity.getWindow().clearFlags(67108864);
                activity.getWindow().setStatusBarColor(0);
            } else {
                activity.getWindow().addFlags(67108864);
            }
            ViewGroup viewGroup = (ViewGroup) drawerLayout.getChildAt(0);
            View findViewById = viewGroup.findViewById(f26704b);
            if (findViewById != null) {
                if (findViewById.getVisibility() == 8) {
                    findViewById.setVisibility(0);
                }
                findViewById.setBackgroundColor(i);
            } else {
                viewGroup.addView(m14623h(activity, i), 0);
            }
            if (!(viewGroup instanceof LinearLayout) && viewGroup.getChildAt(1) != null) {
                viewGroup.getChildAt(1).setPadding(viewGroup.getPaddingLeft(), m14649a((Context) activity) + viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
            }
            m14648a(drawerLayout, viewGroup);
            m14625g(activity, i2);
        }
    }

    /* renamed from: a */
    private static void m14648a(DrawerLayout drawerLayout, ViewGroup viewGroup) {
        drawerLayout.setFitsSystemWindows(false);
        viewGroup.setFitsSystemWindows(false);
        viewGroup.setClipToPadding(true);
        ((ViewGroup) drawerLayout.getChildAt(1)).setFitsSystemWindows(false);
    }

    @Deprecated
    /* renamed from: c */
    public static void m14635c(Activity activity, DrawerLayout drawerLayout, @ColorInt int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            activity.getWindow().addFlags(67108864);
            ViewGroup viewGroup = (ViewGroup) drawerLayout.getChildAt(0);
            View findViewById = viewGroup.findViewById(f26704b);
            if (findViewById != null) {
                if (findViewById.getVisibility() == 8) {
                    findViewById.setVisibility(0);
                }
                findViewById.setBackgroundColor(m14658a(i, 112));
            } else {
                viewGroup.addView(m14623h(activity, i), 0);
            }
            if (!(viewGroup instanceof LinearLayout) && viewGroup.getChildAt(1) != null) {
                viewGroup.getChildAt(1).setPadding(0, m14649a((Context) activity), 0, 0);
            }
            m14648a(drawerLayout, viewGroup);
        }
    }

    /* renamed from: a */
    public static void m14652a(Activity activity, DrawerLayout drawerLayout) {
        m14631d(activity, drawerLayout, 112);
    }

    /* renamed from: d */
    public static void m14631d(Activity activity, DrawerLayout drawerLayout, @IntRange(from = 0, m43838to = 255) int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            m14642b(activity, drawerLayout);
            m14625g(activity, i);
        }
    }

    /* renamed from: b */
    public static void m14642b(Activity activity, DrawerLayout drawerLayout) {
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
                viewGroup.getChildAt(1).setPadding(0, m14649a((Context) activity), 0, 0);
            }
            m14648a(drawerLayout, viewGroup);
        }
    }

    @Deprecated
    /* renamed from: c */
    public static void m14636c(Activity activity, DrawerLayout drawerLayout) {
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
    public static void m14653a(Activity activity, View view) {
        m14654a(activity, 0, view);
    }

    /* renamed from: b */
    public static void m14643b(Activity activity, View view) {
        m14654a(activity, 112, view);
    }

    /* renamed from: a */
    public static void m14654a(Activity activity, @IntRange(from = 0, m43838to = 255) int i, View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            m14626g(activity);
            m14625g(activity, i);
            if (view != null) {
                Object tag = view.getTag(f26706d);
                if (tag == null || !((Boolean) tag).booleanValue()) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin + m14649a((Context) activity), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                    view.setTag(f26706d, true);
                }
            }
        }
    }

    /* renamed from: c */
    public static void m14637c(Activity activity, View view) {
        m14644b(activity, 112, view);
    }

    /* renamed from: d */
    public static void m14632d(Activity activity, View view) {
        m14644b(activity, 0, view);
    }

    /* renamed from: b */
    public static void m14644b(Activity activity, @IntRange(from = 0, m43838to = 255) int i, View view) {
        m14654a(activity, i, view);
        if (Build.VERSION.SDK_INT >= 19 && Build.VERSION.SDK_INT < 21) {
            m14630e(activity);
        }
    }

    /* renamed from: d */
    public static void m14634d(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        View findViewById = viewGroup.findViewById(f26704b);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        View findViewById2 = viewGroup.findViewById(f26705c);
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
    }

    @TargetApi(19)
    /* renamed from: e */
    private static void m14630e(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        View findViewById = viewGroup.findViewById(f26704b);
        if (findViewById != null) {
            viewGroup.removeView(findViewById);
            ((ViewGroup) ((ViewGroup) activity.findViewById(16908290)).getChildAt(0)).setPadding(0, 0, 0, 0);
        }
    }

    /* renamed from: g */
    private static void m14625g(Activity activity, @IntRange(from = 0, m43838to = 255) int i) {
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(16908290);
        View findViewById = viewGroup.findViewById(f26705c);
        if (findViewById != null) {
            if (findViewById.getVisibility() == 8) {
                findViewById.setVisibility(0);
            }
            findViewById.setBackgroundColor(Color.argb(i, 0, 0, 0));
            return;
        }
        viewGroup.addView(m14622i(activity, i));
    }

    /* renamed from: h */
    private static View m14623h(Activity activity, @ColorInt int i) {
        return m14638c(activity, i, 0);
    }

    /* renamed from: c */
    private static View m14638c(Activity activity, @ColorInt int i, int i2) {
        View view = new View(activity);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, m14649a((Context) activity)));
        view.setBackgroundColor(m14658a(i, i2));
        view.setId(f26704b);
        return view;
    }

    /* renamed from: f */
    private static void m14628f(Activity activity) {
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

    /* renamed from: g */
    private static void m14626g(Activity activity) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.getWindow().setStatusBarColor(0);
            activity.getWindow().getDecorView().setSystemUiVisibility(1280);
        } else if (Build.VERSION.SDK_INT >= 19) {
            activity.getWindow().setFlags(67108864, 67108864);
        }
    }

    @TargetApi(19)
    /* renamed from: h */
    private static void m14624h(Activity activity) {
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
    private static View m14622i(Activity activity, int i) {
        View view = new View(activity);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, m14649a((Context) activity)));
        view.setBackgroundColor(Color.argb(i, 0, 0, 0));
        view.setId(f26705c);
        return view;
    }

    /* renamed from: a */
    private static int m14649a(Context context) {
        return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("status_bar_height", "dimen", "android"));
    }
}
