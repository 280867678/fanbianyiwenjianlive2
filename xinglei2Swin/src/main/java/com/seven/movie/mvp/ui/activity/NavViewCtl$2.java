package com.seven.movie.mvp.ui.activity;

import android.view.MenuItem;
import androidx.annotation.NonNull;
import com.google.android.material.bottomnavigation.BottomNavigationView.OnNavigationItemReselectedListener;
import com.seven.movie.commonsdk.core.EventBusHub.MAIN;
import org.simple.eventbus.EventBus;

class NavViewCtl$2 implements OnNavigationItemReselectedListener {
    final /* synthetic */ NavViewCtl this$0;

    NavViewCtl$2(NavViewCtl navViewCtl) {
        this.this$0 = navViewCtl;
    }

    public void onNavigationItemReselected(@NonNull MenuItem menuItem) {
        NavViewCtl.access$100(this.this$0, menuItem);
        NavItemView navItemView = (NavItemView) NavViewCtl.access$200(this.this$0).get(NavViewCtl.access$000(this.this$0, menuItem.getItemId()));
        if (navItemView == null) {
            return;
        }
        if (navItemView.getmPageNav() != null) {
            menuItem = navItemView.getmPageNav().getTabType();
            if (menuItem == 1) {
                EventBus.getDefault().post(Integer.valueOf(0), MAIN.SCROLL_TOP_HOME);
            } else if (menuItem == 5) {
                EventBus.getDefault().post(Integer.valueOf(0), MAIN.SCROLL_TOP_UPOROMOTION);
            } else if (menuItem == 10) {
                EventBus.getDefault().post(Integer.valueOf(0), MAIN.SCROLL_TOP_MY);
            } else if (menuItem == 13) {
                EventBus.getDefault().post(Integer.valueOf(0), MAIN.SCROLL_TOP_COMMNITY);
            }
        }
    }
}
