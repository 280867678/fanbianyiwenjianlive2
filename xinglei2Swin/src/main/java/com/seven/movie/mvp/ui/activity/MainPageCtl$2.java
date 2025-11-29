package com.seven.movie.mvp.ui.activity;

import android.view.MenuItem;
import androidx.annotation.NonNull;
import com.google.android.material.bottomnavigation.BottomNavigationView.OnNavigationItemReselectedListener;
import com.seven.movie.R;
import com.seven.movie.commonsdk.core.EventBusHub.MAIN;
import org.simple.eventbus.EventBus;

class MainPageCtl$2 implements OnNavigationItemReselectedListener {
    final /* synthetic */ MainPageCtl this$0;

    MainPageCtl$2(MainPageCtl mainPageCtl) {
        this.this$0 = mainPageCtl;
    }

    public void onNavigationItemReselected(@NonNull MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        Integer valueOf = Integer.valueOf(0);
        switch (itemId) {
            case R.id.page_main_fifth:
                EventBus.getDefault().post(valueOf, MAIN.SCROLL_TOP_MY);
                return;
            case R.id.page_main_first:
                EventBus.getDefault().post(valueOf, MAIN.SCROLL_TOP_HOME);
                return;
            case R.id.page_main_fourth:
                EventBus.getDefault().post(valueOf, MAIN.SCROLL_TOP_UPOROMOTION);
                return;
            case R.id.page_main_second:
                this.this$0.showPage(menuItem.getItemId());
                return;
            case R.id.page_main_third:
                EventBus.getDefault().post(valueOf, MAIN.SCROLL_TOP_SVIDEO);
                return;
            default:
                return;
        }
    }
}
