package com.seven.movie.mvp.ui.activity;

import android.app.Activity;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import com.google.android.material.bottomnavigation.BottomNavigationView.OnNavigationItemSelectedListener;

class MainPageCtl$1 implements OnNavigationItemSelectedListener {
    final /* synthetic */ MainPageCtl this$0;
    final /* synthetic */ Activity val$context;

    MainPageCtl$1(MainPageCtl mainPageCtl, Activity activity) {
        this.this$0 = mainPageCtl;
        this.val$context = activity;
    }

    public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
        this.this$0.showPage(menuItem.getItemId());
        this.this$0.switchStatusBar(menuItem.getItemId(), this.val$context);
        return true;
    }
}
