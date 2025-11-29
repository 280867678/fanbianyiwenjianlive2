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
/* loaded from: classes.dex */
public class StatusBarUtil {

    /* renamed from: a */
    public static final int f24519a = 112;

    /* renamed from: b */
    private static final int f24520b = C4315R.C4317id.statusbarutil_fake_status_bar_view;

    /* renamed from: c */
    private static final int f24521c = C4315R.C4317id.statusbarutil_translucent_view;

    /* renamed from: d */
    private static final int f24522d = -123;

    /* renamed from: a */
    private static int m12282a(@ColorInt int i, int i2) {
        if (i2 == 0) {
            return i;
        }
        float f = 1.0f - (i2 / 255.0f);
        return ((int) (((i & 255) * f) + 0.5d)) | (((int) ((((i >> 16) & 255) * f) + 0.5d)) << 16) | ViewCompat.f3799s | (((int) ((((i >> 8) & 255) * f) + 0.5d)) << 8);
    }

    /* renamed from: a */
    public static void m12280a(Activity activity, @ColorInt int i) {
        m12279a(activity, i, 112);
    }

    /* renamed from: a */
    public static void m12279a(Activity activity, @ColorInt int i, @IntRange(from = 0, m38905to = 255) int i2) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.getWindow().addFlags(Integer.MIN_VALUE);
            activity.getWindow().clearFlags(67108864);
            activity.getWindow().setStatusBarColor(m12282a(i, i2));
        } else if (Build.VERSION.SDK_INT >= 19) {
            activity.getWindow().addFlags(67108864);
            ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
            View findViewById = viewGroup.findViewById(f24520b);
            if (findViewById != null) {
                if (findViewById.getVisibility() == 8) {
                    findViewById.setVisibility(0);
                }
                findViewById.setBackgroundColor(m12282a(i, i2));
            } else {
                viewGroup.addView(m12262c(activity, i, i2));
            }
            m12252f(activity);
        }
    }

    /* renamed from: b */
    public static void m12270b(Activity activity, int i) {
        m12269b(activity, i, 112);
    }

    /* renamed from: b */
    public static void m12269b(Activity activity, @ColorInt int i, @IntRange(from = 0, m38905to = 255) int i2) {
        if (Build.VERSION.SDK_INT >= 19) {
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(16908290);
            View childAt = viewGroup.getChildAt(0);
            int a = m12273a((Context) activity);
            if (childAt == null || !(childAt instanceof CoordinatorLayout)) {
                viewGroup.setPadding(0, a, 0, 0);
                viewGroup.setBackgroundColor(m12282a(i, i2));
            } else {
                final CoordinatorLayout coordinatorLayout = (CoordinatorLayout) childAt;
                if (Build.VERSION.SDK_INT < 21) {
                    coordinatorLayout.setFitsSystemWindows(false);
                    viewGroup.setBackgroundColor(m12282a(i, i2));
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
                    coordinatorLayout.setStatusBarBackgroundColor(m12282a(i, i2));
                }
            }
            m12250g(activity);
        }
    }

    /* renamed from: c */
    public static void m12263c(Activity activity, @ColorInt int i) {
        m12279a(activity, i, 0);
    }

    @Deprecated
    /* renamed from: d */
    public static void m12257d(Activity activity, @ColorInt int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            m12248h(activity);
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(16908290);
            View findViewById = viewGroup.findViewById(f24520b);
            if (findViewById != null) {
                if (findViewById.getVisibility() == 8) {
                    findViewById.setVisibility(0);
                }
                findViewById.setBackgroundColor(i);
            } else {
                viewGroup.addView(m12247h(activity, i));
            }
            m12252f(activity);
        }
    }

    /* renamed from: a */
    public static void m12281a(Activity activity) {
        m12253e(activity, 112);
    }

    /* renamed from: e */
    public static void m12253e(Activity activity, @IntRange(from = 0, m38905to = 255) int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            m12271b(activity);
            m12249g(activity, i);
        }
    }

    /* renamed from: f */
    public static void m12251f(Activity activity, @IntRange(from = 0, m38905to = 255) int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            m12248h(activity);
            m12249g(activity, i);
        }
    }

    /* renamed from: b */
    public static void m12271b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 19) {
            m12248h(activity);
            m12252f(activity);
        }
    }

    @Deprecated
    /* renamed from: c */
    public static void m12264c(Activity activity) {
        if (Build.VERSION.SDK_INT >= 19) {
            activity.getWindow().addFlags(67108864);
            m12252f(activity);
        }
    }

    /* renamed from: a */
    public static void m12275a(Activity activity, DrawerLayout drawerLayout, @ColorInt int i) {
        m12274a(activity, drawerLayout, i, 112);
    }

    /* renamed from: b */
    public static void m12265b(Activity activity, DrawerLayout drawerLayout, @ColorInt int i) {
        m12274a(activity, drawerLayout, i, 0);
    }

    /* renamed from: a */
    public static void m12274a(Activity activity, DrawerLayout drawerLayout, @ColorInt int i, @IntRange(from = 0, m38905to = 255) int i2) {
        if (Build.VERSION.SDK_INT >= 19) {
            if (Build.VERSION.SDK_INT >= 21) {
                activity.getWindow().addFlags(Integer.MIN_VALUE);
                activity.getWindow().clearFlags(67108864);
                activity.getWindow().setStatusBarColor(0);
            } else {
                activity.getWindow().addFlags(67108864);
            }
            ViewGroup viewGroup = (ViewGroup) drawerLayout.getChildAt(0);
            View findViewById = viewGroup.findViewById(f24520b);
            if (findViewById != null) {
                if (findViewById.getVisibility() == 8) {
                    findViewById.setVisibility(0);
                }
                findViewById.setBackgroundColor(i);
            } else {
                viewGroup.addView(m12247h(activity, i), 0);
            }
            if (!(viewGroup instanceof LinearLayout) && viewGroup.getChildAt(1) != null) {
                viewGroup.getChildAt(1).setPadding(viewGroup.getPaddingLeft(), m12273a((Context) activity) + viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
            }
            m12272a(drawerLayout, viewGroup);
            m12249g(activity, i2);
        }
    }

    /* renamed from: a */
    private static void m12272a(DrawerLayout drawerLayout, ViewGroup viewGroup) {
        drawerLayout.setFitsSystemWindows(false);
        viewGroup.setFitsSystemWindows(false);
        viewGroup.setClipToPadding(true);
        ((ViewGroup) drawerLayout.getChildAt(1)).setFitsSystemWindows(false);
    }

    @Deprecated
    /* renamed from: c */
    public static void m12259c(Activity activity, DrawerLayout drawerLayout, @ColorInt int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            activity.getWindow().addFlags(67108864);
            ViewGroup viewGroup = (ViewGroup) drawerLayout.getChildAt(0);
            View findViewById = viewGroup.findViewById(f24520b);
            if (findViewById != null) {
                if (findViewById.getVisibility() == 8) {
                    findViewById.setVisibility(0);
                }
                findViewById.setBackgroundColor(m12282a(i, 112));
            } else {
                viewGroup.addView(m12247h(activity, i), 0);
            }
            if (!(viewGroup instanceof LinearLayout) && viewGroup.getChildAt(1) != null) {
                viewGroup.getChildAt(1).setPadding(0, m12273a((Context) activity), 0, 0);
            }
            m12272a(drawerLayout, viewGroup);
        }
    }

    /* renamed from: a */
    public static void m12276a(Activity activity, DrawerLayout drawerLayout) {
        m12255d(activity, drawerLayout, 112);
    }

    /* renamed from: d */
    public static void m12255d(Activity activity, DrawerLayout drawerLayout, @IntRange(from = 0, m38905to = 255) int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            m12266b(activity, drawerLayout);
            m12249g(activity, i);
        }
    }

    /* renamed from: b */
    public static void m12266b(Activity activity, DrawerLayout drawerLayout) {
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
                viewGroup.getChildAt(1).setPadding(0, m12273a((Context) activity), 0, 0);
            }
            m12272a(drawerLayout, viewGroup);
        }
    }

    @Deprecated
    /* renamed from: c */
    public static void m12260c(Activity activity, DrawerLayout drawerLayout) {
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
    public static void m12277a(Activity activity, View view) {
        m12278a(activity, 0, view);
    }

    /* renamed from: b */
    public static void m12267b(Activity activity, View view) {
        m12278a(activity, 112, view);
    }

    /* renamed from: a */
    public static void m12278a(Activity activity, @IntRange(from = 0, m38905to = 255) int i, View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            m12250g(activity);
            m12249g(activity, i);
            if (view != null) {
                Object tag = view.getTag(f24522d);
                if (tag == null || !((Boolean) tag).booleanValue()) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin + m12273a((Context) activity), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                    view.setTag(f24522d, true);
                }
            }
        }
    }

    /* renamed from: c */
    public static void m12261c(Activity activity, View view) {
        m12268b(activity, 112, view);
    }

    /* renamed from: d */
    public static void m12256d(Activity activity, View view) {
        m12268b(activity, 0, view);
    }

    /* renamed from: b */
    public static void m12268b(Activity activity, @IntRange(from = 0, m38905to = 255) int i, View view) {
        m12278a(activity, i, view);
        if (Build.VERSION.SDK_INT >= 19 && Build.VERSION.SDK_INT < 21) {
            m12254e(activity);
        }
    }

    /* renamed from: d */
    public static void m12258d(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        View findViewById = viewGroup.findViewById(f24520b);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        View findViewById2 = viewGroup.findViewById(f24521c);
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
    }

    @TargetApi(19)
    /* renamed from: e */
    private static void m12254e(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        View findViewById = viewGroup.findViewById(f24520b);
        if (findViewById != null) {
            viewGroup.removeView(findViewById);
            ((ViewGroup) ((ViewGroup) activity.findViewById(16908290)).getChildAt(0)).setPadding(0, 0, 0, 0);
        }
    }

    /* renamed from: g */
    private static void m12249g(Activity activity, @IntRange(from = 0, m38905to = 255) int i) {
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(16908290);
        View findViewById = viewGroup.findViewById(f24521c);
        if (findViewById != null) {
            if (findViewById.getVisibility() == 8) {
                findViewById.setVisibility(0);
            }
            findViewById.setBackgroundColor(Color.argb(i, 0, 0, 0));
            return;
        }
        viewGroup.addView(m12246i(activity, i));
    }

    /* renamed from: h */
    private static View m12247h(Activity activity, @ColorInt int i) {
        return m12262c(activity, i, 0);
    }

    /* renamed from: c */
    private static View m12262c(Activity activity, @ColorInt int i, int i2) {
        View view = new View(activity);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, m12273a((Context) activity)));
        view.setBackgroundColor(m12282a(i, i2));
        view.setId(f24520b);
        return view;
    }

    /* renamed from: f */
    private static void m12252f(Activity activity) {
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
    private static void m12250g(Activity activity) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.getWindow().setStatusBarColor(0);
            activity.getWindow().getDecorView().setSystemUiVisibility(1280);
        } else if (Build.VERSION.SDK_INT >= 19) {
            activity.getWindow().setFlags(67108864, 67108864);
        }
    }

    @TargetApi(19)
    /* renamed from: h */
    private static void m12248h(Activity activity) {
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
    private static View m12246i(Activity activity, int i) {
        View view = new View(activity);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, m12273a((Context) activity)));
        view.setBackgroundColor(Color.argb(i, 0, 0, 0));
        view.setId(f24521c);
        return view;
    }

    /* renamed from: a */
    private static int m12273a(Context context) {
        return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("status_bar_height", "dimen", "android"));
    }
}
