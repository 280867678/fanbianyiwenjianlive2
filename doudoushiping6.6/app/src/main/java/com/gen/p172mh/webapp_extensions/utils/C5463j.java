package com.gen.p172mh.webapp_extensions.utils;

import android.app.Activity;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentManager;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.fragments.WebAppFragment;
import com.gen.p172mh.webapps.WebViewLaunchFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.gen.mh.webapp_extensions.utils.j */
/* loaded from: classes4.dex */
public class C5463j {

    /* renamed from: a */
    private static Pattern f15907a = Pattern.compile("_(\\w)");

    /* renamed from: b */
    private static Pattern f15908b = Pattern.compile("[A-Z]");

    /* renamed from: a */
    public static String m52075a(char c, String str) {
        String lowerCase = str.toLowerCase();
        f15907a = Pattern.compile(c + "(\\w)");
        Matcher matcher = f15907a.matcher(lowerCase);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, matcher.group(1).toUpperCase());
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static void m52070a(String str, Activity activity) {
        if (activity != null) {
            char c = 65535;
            int hashCode = str.hashCode();
            if (hashCode != 3005871) {
                if (hashCode != 729267099) {
                    if (hashCode == 1430647483 && str.equals("landscape")) {
                        c = 0;
                    }
                } else if (str.equals("portrait")) {
                    c = 1;
                }
            } else if (str.equals("auto")) {
                c = 2;
            }
            if (c == 0) {
                activity.setRequestedOrientation(0);
            } else if (c == 1) {
                activity.setRequestedOrientation(1);
            } else if (c == 2) {
                activity.setRequestedOrientation(4);
            }
        }
    }

    /* renamed from: a */
    public static List<WebAppFragment> m52074a(FragmentManager fragmentManager) {
        ArrayList arrayList = new ArrayList();
        if (fragmentManager != null) {
            for (Fragment fragment : fragmentManager.getFragments()) {
                if (fragment != null && (fragment instanceof WebAppFragment)) {
                    arrayList.add((WebAppFragment) fragment);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static WebAppFragment m52069b(FragmentManager fragmentManager) {
        List<WebAppFragment> a = m52074a(fragmentManager);
        return a.get(a.size() - 1);
    }

    /* renamed from: a */
    public static void m52071a(WebAppFragment webAppFragment, FragmentManager fragmentManager, int i) {
        if (fragmentManager != null) {
            fragmentManager.beginTransaction().setCustomAnimations(C5201R.C5202anim.web_sdk_translate_right_to_center, C5201R.C5202anim.web_sdk_translate_center_to_left, C5201R.C5202anim.web_sdk_translate_left_to_center, C5201R.C5202anim.web_sdk_translate_center_to_right).add(i, webAppFragment).addToBackStack("web_app_back").commitAllowingStateLoss();
        }
    }

    /* renamed from: c */
    public static void m52068c(FragmentManager fragmentManager) {
        if (fragmentManager != null) {
            fragmentManager.popBackStackImmediate();
            m52069b(fragmentManager).processConfigs();
        }
    }

    /* renamed from: a */
    public static void m52073a(FragmentManager fragmentManager, Fragment fragment, WebViewLaunchFragment webViewLaunchFragment) {
        fragmentManager.beginTransaction().hide(fragment).commitAllowingStateLoss();
        webViewLaunchFragment.processConfigs();
    }

    /* renamed from: a */
    public static void m52072a(FragmentManager fragmentManager, WebViewLaunchFragment webViewLaunchFragment) {
        fragmentManager.beginTransaction().show(webViewLaunchFragment).commitAllowingStateLoss();
        webViewLaunchFragment.processConfigs();
    }
}
