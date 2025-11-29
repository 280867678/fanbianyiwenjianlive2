package com.duoduo.util;

import a.b.a.k;
import a.b.a.x;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.support.v4.widget.DrawerLayout;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;

/* compiled from: StatusBarUtil.java */
/* loaded from: classes.dex */
public class i0 {
    public static final int DEFAULT_STATUS_BAR_ALPHA = 112;

    /* renamed from: a  reason: collision with root package name */
    private static final int f4839a = 2131297148;

    /* renamed from: b  reason: collision with root package name */
    private static final int f4840b = 2131297149;

    /* renamed from: c  reason: collision with root package name */
    private static final int f4841c = -123;

    public static void a(Activity activity, DrawerLayout drawerLayout, @k int i2) {
        a(activity, drawerLayout, i2, 112);
    }

    public static void b(Activity activity, @k int i2, @x(from = 0, to = 255) int i3) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 21) {
            activity.getWindow().addFlags(Integer.MIN_VALUE);
            activity.getWindow().clearFlags(67108864);
            activity.getWindow().setStatusBarColor(a(i2, i3));
        } else if (i4 >= 19) {
            activity.getWindow().addFlags(67108864);
            ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
            View findViewById = viewGroup.findViewById(R.id.statusbarutil_fake_status_bar_view);
            if (findViewById != null) {
                if (findViewById.getVisibility() == 8) {
                    findViewById.setVisibility(0);
                }
                findViewById.setBackgroundColor(a(i2, i3));
            } else {
                viewGroup.addView(a(activity, i2, i3));
            }
            c(activity);
        }
    }

    public static void c(Activity activity, DrawerLayout drawerLayout, @k int i2) {
        a(activity, drawerLayout, i2, 0);
    }

    public static void d(Activity activity, @k int i2) {
        b(activity, i2, 112);
    }

    @Deprecated
    public static void e(Activity activity, @k int i2) {
        if (Build.VERSION.SDK_INT >= 19) {
            h(activity);
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(16908290);
            View findViewById = viewGroup.findViewById(R.id.statusbarutil_fake_status_bar_view);
            if (findViewById != null) {
                if (findViewById.getVisibility() == 8) {
                    findViewById.setVisibility(0);
                }
                findViewById.setBackgroundColor(i2);
            } else {
                viewGroup.addView(b(activity, i2));
            }
            c(activity);
        }
    }

    public static void f(Activity activity, @k int i2) {
        b(activity, i2, 0);
    }

    public static void g(Activity activity, @x(from = 0, to = 255) int i2) {
        if (Build.VERSION.SDK_INT >= 19) {
            f(activity);
            a(activity, i2);
        }
    }

    public static void h(Activity activity, @x(from = 0, to = 255) int i2) {
        if (Build.VERSION.SDK_INT >= 19) {
            h(activity);
            a(activity, i2);
        }
    }

    /* renamed from: ًًًًٌٍَِِّّّْْْٟٖٖٖٟٕٜٜٓٙٙٝٝٛٚٝٛٗ٘٘ٙٔٛٝ٘  reason: not valid java name and contains not printable characters */
    private static int m3947(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1838860978);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٍَََُُُُِِّّّْْٜٟٕٖٕٜٕٖٞٙٞٙٓٝٓٗٔٞ٘ٞٝٞ٘  reason: not valid java name and contains not printable characters */
    private static String m3948(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 36068));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 8395));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 48008));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static void a(Activity activity, DrawerLayout drawerLayout, @k int i2, @x(from = 0, to = 255) int i3) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 19) {
            if (i4 >= 21) {
                activity.getWindow().addFlags(Integer.MIN_VALUE);
                activity.getWindow().clearFlags(67108864);
                activity.getWindow().setStatusBarColor(0);
            } else {
                activity.getWindow().addFlags(67108864);
            }
            ViewGroup viewGroup = (ViewGroup) drawerLayout.getChildAt(0);
            View findViewById = viewGroup.findViewById(R.id.statusbarutil_fake_status_bar_view);
            if (findViewById != null) {
                if (findViewById.getVisibility() == 8) {
                    findViewById.setVisibility(0);
                }
                findViewById.setBackgroundColor(i2);
            } else {
                viewGroup.addView(b(activity, i2), 0);
            }
            if (!(viewGroup instanceof LinearLayout) && viewGroup.getChildAt(1) != null) {
                viewGroup.getChildAt(1).setPadding(viewGroup.getPaddingLeft(), a((Context) activity) + viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
            }
            a(drawerLayout, viewGroup);
            a(activity, i3);
        }
    }

    public static void c(Activity activity, DrawerLayout drawerLayout) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 19) {
            if (i2 >= 21) {
                activity.getWindow().addFlags(Integer.MIN_VALUE);
                activity.getWindow().clearFlags(67108864);
                activity.getWindow().setStatusBarColor(0);
            } else {
                activity.getWindow().addFlags(67108864);
            }
            ViewGroup viewGroup = (ViewGroup) drawerLayout.getChildAt(0);
            if (!(viewGroup instanceof LinearLayout) && viewGroup.getChildAt(1) != null) {
                viewGroup.getChildAt(1).setPadding(0, a((Context) activity), 0, 0);
            }
            a(drawerLayout, viewGroup);
        }
    }

    public static void d(Activity activity) {
        g(activity, 112);
    }

    public static void f(Activity activity) {
        if (Build.VERSION.SDK_INT >= 19) {
            h(activity);
            c(activity);
        }
    }

    public static void d(Activity activity, DrawerLayout drawerLayout, @x(from = 0, to = 255) int i2) {
        if (Build.VERSION.SDK_INT >= 19) {
            c(activity, drawerLayout);
            a(activity, i2);
        }
    }

    private static void g(Activity activity) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 21) {
            activity.getWindow().setStatusBarColor(0);
            activity.getWindow().getDecorView().setSystemUiVisibility(1280);
        } else if (i2 >= 19) {
            activity.getWindow().setFlags(67108864, 67108864);
        }
    }

    @TargetApi(19)
    private static void h(Activity activity) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.getWindow().addFlags(Integer.MIN_VALUE);
            activity.getWindow().clearFlags(67108864);
            activity.getWindow().addFlags(134217728);
            activity.getWindow().setStatusBarColor(0);
            return;
        }
        activity.getWindow().addFlags(67108864);
    }

    public static void d(Activity activity, View view) {
        b(activity, 0, view);
    }

    @Deprecated
    public static void e(Activity activity) {
        if (Build.VERSION.SDK_INT >= 19) {
            activity.getWindow().addFlags(67108864);
            c(activity);
        }
    }

    public static void c(Activity activity, View view) {
        a(activity, 0, view);
    }

    private static void c(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(16908290);
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof ViewGroup) {
                childAt.setFitsSystemWindows(true);
                ((ViewGroup) childAt).setClipToPadding(true);
            }
        }
    }

    @Deprecated
    public static void b(Activity activity, DrawerLayout drawerLayout, @k int i2) {
        if (Build.VERSION.SDK_INT >= 19) {
            activity.getWindow().addFlags(67108864);
            ViewGroup viewGroup = (ViewGroup) drawerLayout.getChildAt(0);
            View findViewById = viewGroup.findViewById(R.id.statusbarutil_fake_status_bar_view);
            if (findViewById != null) {
                if (findViewById.getVisibility() == 8) {
                    findViewById.setVisibility(0);
                }
                findViewById.setBackgroundColor(a(i2, 112));
            } else {
                viewGroup.addView(b(activity, i2), 0);
            }
            if (!(viewGroup instanceof LinearLayout) && viewGroup.getChildAt(1) != null) {
                viewGroup.getChildAt(1).setPadding(0, a((Context) activity), 0, 0);
            }
            a(drawerLayout, viewGroup);
        }
    }

    private static View c(Activity activity, int i2) {
        View view = new View(activity);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, a((Context) activity)));
        view.setBackgroundColor(Color.argb(i2, 0, 0, 0));
        view.setId(R.id.statusbarutil_translucent_view);
        return view;
    }

    private static void a(DrawerLayout drawerLayout, ViewGroup viewGroup) {
        drawerLayout.setFitsSystemWindows(false);
        viewGroup.setFitsSystemWindows(false);
        viewGroup.setClipToPadding(true);
        ((ViewGroup) drawerLayout.getChildAt(1)).setFitsSystemWindows(false);
    }

    @Deprecated
    public static void b(Activity activity, DrawerLayout drawerLayout) {
        if (Build.VERSION.SDK_INT >= 19) {
            activity.getWindow().addFlags(67108864);
            ViewGroup viewGroup = (ViewGroup) drawerLayout.getChildAt(0);
            viewGroup.setFitsSystemWindows(true);
            viewGroup.setClipToPadding(true);
            ((ViewGroup) drawerLayout.getChildAt(1)).setFitsSystemWindows(false);
            drawerLayout.setFitsSystemWindows(false);
        }
    }

    public static void a(Activity activity, DrawerLayout drawerLayout) {
        d(activity, drawerLayout, 112);
    }

    public static void a(Activity activity, View view) {
        a(activity, 112, view);
    }

    public static void a(Activity activity, @x(from = 0, to = 255) int i2, View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            g(activity);
            a(activity, i2);
            if (view != null) {
                Object tag = view.getTag(f4841c);
                if (tag == null || !((Boolean) tag).booleanValue()) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin + a((Context) activity), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                    view.setTag(f4841c, true);
                }
            }
        }
    }

    public static void b(Activity activity, View view) {
        b(activity, 112, view);
    }

    public static void b(Activity activity, @x(from = 0, to = 255) int i2, View view) {
        a(activity, i2, view);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 19 && i3 < 21) {
            a(activity);
        }
    }

    @TargetApi(19)
    private static void a(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        View findViewById = viewGroup.findViewById(R.id.statusbarutil_fake_status_bar_view);
        if (findViewById != null) {
            viewGroup.removeView(findViewById);
            ((ViewGroup) ((ViewGroup) activity.findViewById(16908290)).getChildAt(0)).setPadding(0, 0, 0, 0);
        }
    }

    public static void b(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        View findViewById = viewGroup.findViewById(R.id.statusbarutil_fake_status_bar_view);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        View findViewById2 = viewGroup.findViewById(R.id.statusbarutil_translucent_view);
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
    }

    private static void a(Activity activity, @x(from = 0, to = 255) int i2) {
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(16908290);
        View findViewById = viewGroup.findViewById(R.id.statusbarutil_translucent_view);
        if (findViewById != null) {
            if (findViewById.getVisibility() == 8) {
                findViewById.setVisibility(0);
            }
            findViewById.setBackgroundColor(Color.argb(i2, 0, 0, 0));
            return;
        }
        viewGroup.addView(c(activity, i2));
    }

    private static View b(Activity activity, @k int i2) {
        return a(activity, i2, 0);
    }

    private static View a(Activity activity, @k int i2, int i3) {
        View view = new View(activity);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, a((Context) activity)));
        view.setBackgroundColor(a(i2, i3));
        view.setId(R.id.statusbarutil_fake_status_bar_view);
        return view;
    }

    public static int a(Context context) {
        return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier(m3948("貗\u20bf믩ﾋ貑₸믗ﾝ貅₹믗ﾗ貁₢믯ﾗ貐").intern(), m3948("貀₢믥ﾚ貊").intern(), m3948("貅₥믬ﾍ貋₢믬").intern()));
    }

    private static int a(@k int i2, int i3) {
        if (i3 == 0) {
            return i2;
        }
        float f2 = 1.0f - (i3 / 255.0f);
        int i4 = (i2 >> 16) & ISdkLite.REGION_UNSET;
        int i5 = (i2 >> 8) & ISdkLite.REGION_UNSET;
        int i6 = i2 & ISdkLite.REGION_UNSET;
        double d2 = i4 * f2;
        Double.isNaN(d2);
        int i7 = (int) (d2 + 0.5d);
        double d3 = i5 * f2;
        Double.isNaN(d3);
        double d4 = i6 * f2;
        Double.isNaN(d4);
        return ((int) (d4 + 0.5d)) | (i7 << 16) | (-16777216) | (((int) (d3 + 0.5d)) << 8);
    }
}
