package com.google.android.material.bottomnavigation;

import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuBuilder.Callback;

class BottomNavigationView$1 implements Callback {
    final /* synthetic */ BottomNavigationView this$0;

    public void onMenuModeChange(MenuBuilder menuBuilder) {
    }

    BottomNavigationView$1(BottomNavigationView bottomNavigationView) {
        this.this$0 = bottomNavigationView;
    }

    public boolean onMenuItemSelected(MenuBuilder menuBuilder, @NonNull MenuItem menuItem) {
        boolean z = true;
        if (BottomNavigationView.access$000(this.this$0) == null || menuItem.getItemId() != this.this$0.getSelectedItemId()) {
            if (BottomNavigationView.access$100(this.this$0) == null || BottomNavigationView.access$100(this.this$0).onNavigationItemSelected(menuItem) != null) {
                z = false;
            }
            return z;
        }
        BottomNavigationView.access$000(this.this$0).onNavigationItemReselected(menuItem);
        return true;
    }
}
