package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import com.seven.movie.commonres.utils.OpenInstallDataUtils;
import java.util.Map;

public class ARouter$$Root$$module_game implements IRouteRoot {
    public void loadInto(Map<String, Class<? extends IRouteGroup>> map) {
        map.put(OpenInstallDataUtils.GAME, ARouter$$Group$$game.class);
    }
}
