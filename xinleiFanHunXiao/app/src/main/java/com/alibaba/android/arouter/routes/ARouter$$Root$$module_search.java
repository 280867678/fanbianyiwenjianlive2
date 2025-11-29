package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Root$$module_search implements IRouteRoot {
    @Override // com.alibaba.android.arouter.facade.template.IRouteRoot
    public void loadInto(Map<String, Class<? extends IRouteGroup>> map) {
        map.put(ConstantUtils.ROUTER_TYPE_SEARCH, ARouter$$Group$$search.class);
    }
}
