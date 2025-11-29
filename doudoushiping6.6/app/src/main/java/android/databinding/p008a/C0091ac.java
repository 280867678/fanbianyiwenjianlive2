package android.databinding.p008a;

import android.databinding.AbstractC0170d;
import android.databinding.AbstractC0179l;
import android.databinding.AbstractC0180m;
import android.support.annotation.RestrictTo;
import android.widget.TabHost;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: android.databinding.a.ac */
/* loaded from: classes2.dex */
public class C0091ac {
    @AbstractC0179l(m72279a = "android:currentTab")
    /* renamed from: a */
    public static int m72438a(TabHost tabHost) {
        return tabHost.getCurrentTab();
    }

    @AbstractC0179l(m72279a = "android:currentTab")
    /* renamed from: b */
    public static String m72434b(TabHost tabHost) {
        return tabHost.getCurrentTabTag();
    }

    @AbstractC0170d(m72314a = {"android:currentTab"})
    /* renamed from: a */
    public static void m72437a(TabHost tabHost, int i) {
        if (tabHost.getCurrentTab() != i) {
            tabHost.setCurrentTab(i);
        }
    }

    @AbstractC0170d(m72314a = {"android:currentTab"})
    /* renamed from: a */
    public static void m72435a(TabHost tabHost, String str) {
        if (tabHost.getCurrentTabTag() != str) {
            tabHost.setCurrentTabByTag(str);
        }
    }

    @AbstractC0170d(m72314a = {"android:onTabChanged", "android:currentTabAttrChanged"}, m72313b = false)
    /* renamed from: a */
    public static void m72436a(TabHost tabHost, final TabHost.OnTabChangeListener onTabChangeListener, final AbstractC0180m mVar) {
        if (mVar == null) {
            tabHost.setOnTabChangedListener(onTabChangeListener);
        } else {
            tabHost.setOnTabChangedListener(new TabHost.OnTabChangeListener() { // from class: android.databinding.a.ac.1
                @Override // android.widget.TabHost.OnTabChangeListener
                public void onTabChanged(String str) {
                    TabHost.OnTabChangeListener onTabChangeListener2 = onTabChangeListener;
                    if (onTabChangeListener2 != null) {
                        onTabChangeListener2.onTabChanged(str);
                    }
                    mVar.m72277a();
                }
            });
        }
    }
}
