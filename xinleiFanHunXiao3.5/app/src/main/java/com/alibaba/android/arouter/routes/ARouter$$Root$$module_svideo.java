package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import com.seven.movie.commonservice.api.ApiConstant;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Root$$module_svideo implements IRouteRoot {
    @Override // com.alibaba.android.arouter.facade.template.IRouteRoot
    public void loadInto(Map<String, Class<? extends IRouteGroup>> map) {
        map.put(ApiConstant.SEARCH_RESULT.SVIDEO, ARouter$$Group$$svideo.class);
    }
}
