package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import com.alipay.sdk.app.statistic.c;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Root$$module_net implements IRouteRoot {
    @Override // com.alibaba.android.arouter.facade.template.IRouteRoot
    public void loadInto(Map<String, Class<? extends IRouteGroup>> map) {
        map.put(c.a, ARouter$$Group$$net.class);
    }
}
