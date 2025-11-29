package me.listenzz.navigation;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import java.util.List;

public interface TabBarProvider {
    View onCreateTabBar(@NonNull List<TabBarItem> list, @NonNull TabBarFragment tabBarFragment, @Nullable Bundle bundle);

    void onDestroyTabBar();

    void onSaveInstanceState(@NonNull Bundle bundle);

    void setSelectedIndex(int i);

    void updateTabBar(@NonNull Bundle bundle);
}
