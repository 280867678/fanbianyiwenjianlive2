package me.listenzz.navigation;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.util.Log;
import android.view.View;
import com.ashokvarma.bottomnavigation.BottomNavigationBar;
import com.ashokvarma.bottomnavigation.BottomNavigationItem;
import com.ashokvarma.bottomnavigation.TextBadgeItem;
import java.util.ArrayList;
import java.util.List;

public class DefaultTabBarProvider implements TabBarProvider {
    private TabBar tabBar;
    private TabBarFragment tabBarFragment;

    @Override // me.listenzz.navigation.TabBarProvider
    public void onSaveInstanceState(@NonNull Bundle bundle) {
    }

    @Override // me.listenzz.navigation.TabBarProvider
    public void updateTabBar(@NonNull Bundle bundle) {
    }

    @Override // me.listenzz.navigation.TabBarProvider
    public View onCreateTabBar(@NonNull List<TabBarItem> list, @NonNull TabBarFragment tabBarFragment2, @Nullable Bundle bundle) {
        TabBar tabBar2 = new TabBar(tabBarFragment2.requireContext());
        this.tabBarFragment = tabBarFragment2;
        this.tabBar = tabBar2;
        initialise(list);
        return tabBar2;
    }

    @Override // me.listenzz.navigation.TabBarProvider
    public void onDestroyTabBar() {
        this.tabBar.setTabSelectedListener(null);
    }

    @Override // me.listenzz.navigation.TabBarProvider
    public void setSelectedIndex(int i) {
        this.tabBar.selectTab(i, false);
    }

    private void initialise(List<TabBarItem> list) {
        BottomNavigationItem bottomNavigationItem;
        Drawable drawable;
        this.tabBar.setMode(1);
        this.tabBar.setBackgroundStyle(1);
        this.tabBar.setTabSelectedListener(new BottomNavigationBar.OnTabSelectedListener() {
            /* class me.listenzz.navigation.DefaultTabBarProvider.AnonymousClass1 */

            @Override // com.ashokvarma.bottomnavigation.BottomNavigationBar.OnTabSelectedListener
            public void onTabUnselected(int i) {
            }

            @Override // com.ashokvarma.bottomnavigation.BottomNavigationBar.OnTabSelectedListener
            public void onTabSelected(int i) {
                Log.i("Navigation", "tab position:" + i);
                DefaultTabBarProvider.this.tabBarFragment.setSelectedIndex(i);
            }

            @Override // com.ashokvarma.bottomnavigation.BottomNavigationBar.OnTabSelectedListener
            public void onTabReselected(int i) {
                Log.i("Navigation", "tab position:" + i);
                DefaultTabBarProvider.this.tabBarFragment.setSelectedIndex(i);
            }
        });
        Context requireContext = this.tabBarFragment.requireContext();
        ArrayList<TextBadgeItem> arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            TabBarItem tabBarItem = list.get(i);
            if (tabBarItem != null) {
                Drawable colorDrawable = new ColorDrawable();
                Drawable drawable2 = null;
                if (tabBarItem.selectedIconRes == -1 && tabBarItem.selectedIconUri == null) {
                    if (tabBarItem.iconRes != -1) {
                        colorDrawable = ContextCompat.getDrawable(requireContext, tabBarItem.iconRes);
                    } else if (tabBarItem.iconUri != null) {
                        colorDrawable = DrawableUtils.fromUri(requireContext, tabBarItem.iconUri);
                    }
                    bottomNavigationItem = new BottomNavigationItem(colorDrawable, tabBarItem.title);
                } else {
                    if (tabBarItem.selectedIconRes != -1) {
                        drawable = ContextCompat.getDrawable(requireContext, tabBarItem.selectedIconRes);
                    } else {
                        drawable = DrawableUtils.fromUri(requireContext, tabBarItem.selectedIconUri);
                    }
                    BottomNavigationItem bottomNavigationItem2 = new BottomNavigationItem(drawable, tabBarItem.title);
                    if (tabBarItem.iconRes != -1) {
                        drawable2 = ContextCompat.getDrawable(requireContext, tabBarItem.iconRes);
                    } else if (tabBarItem.iconUri != null) {
                        drawable2 = DrawableUtils.fromUri(requireContext, tabBarItem.iconUri);
                    }
                    bottomNavigationItem2.setInactiveIcon(drawable2);
                    bottomNavigationItem = bottomNavigationItem2;
                }
            } else {
                bottomNavigationItem = new BottomNavigationItem(new ColorDrawable(), "Tab");
            }
            TextBadgeItem textBadgeItem = new TextBadgeItem();
            textBadgeItem.setBackgroundColor(this.tabBarFragment.style.getBadgeColor());
            arrayList.add(textBadgeItem);
            bottomNavigationItem.setBadgeItem(textBadgeItem);
            this.tabBar.addItem(bottomNavigationItem);
        }
        onInitialise(this.tabBar);
        this.tabBar.initialise();
        for (TextBadgeItem textBadgeItem2 : arrayList) {
            textBadgeItem2.hide(false);
        }
    }

    private void onInitialise(TabBar tabBar2) {
        Style style = this.tabBarFragment.style;
        tabBar2.setBarBackgroundColor(style.getTabBarBackgroundColor());
        if (style.getTabBarSelectedItemColor() != null) {
            tabBar2.setActiveColor(style.getTabBarSelectedItemColor());
            if (style.getTabBarItemColor() != null) {
                tabBar2.setInActiveColor(style.getTabBarItemColor());
            }
        } else if (style.getTabBarItemColor() != null) {
            tabBar2.setActiveColor(style.getTabBarItemColor());
        }
        tabBar2.setShadow(style.getTabBarShadow());
    }
}
