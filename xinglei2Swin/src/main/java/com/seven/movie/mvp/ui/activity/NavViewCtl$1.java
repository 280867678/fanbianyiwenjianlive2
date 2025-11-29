package com.seven.movie.mvp.ui.activity;

import android.view.MenuItem;
import androidx.annotation.NonNull;
import com.google.android.material.bottomnavigation.BottomNavigationView.OnNavigationItemSelectedListener;

class NavViewCtl$1 implements OnNavigationItemSelectedListener {
    final /* synthetic */ NavViewCtl this$0;

    NavViewCtl$1(NavViewCtl navViewCtl) {
        this.this$0 = navViewCtl;
    }

    public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
        NavViewCtl navViewCtl = this.this$0;
        navViewCtl.showPageId(NavViewCtl.access$000(navViewCtl, menuItem.getItemId()));
        return true;
    }
}
