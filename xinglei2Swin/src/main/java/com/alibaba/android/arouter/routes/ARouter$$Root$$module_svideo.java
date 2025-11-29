package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import com.seven.movie.commonservice.api.ApiConstant.SEARCH_RESULT;
import java.util.Map;

public class ARouter$$Root$$module_svideo implements IRouteRoot {
    public void loadInto(Map<String, Class<? extends IRouteGroup>> map) {
        map.put(SEARCH_RESULT.SVIDEO, ARouter$$Group$$svideo.class);
    }
}
