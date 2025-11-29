package com.gen.mh.webapps.build;

import java.util.Map;

public interface Builder {
    Builder addWidth(int i);

    Panel build();

    Builder buildNavigationBar(boolean z, Map map);

    Builder buildTabBar(Map map);
}
