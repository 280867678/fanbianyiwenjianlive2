package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.template.IInterceptor;
import com.alibaba.android.arouter.facade.template.IInterceptorGroup;
import com.seven.movie.app.RouterInterceptor;
import java.util.Map;

public class ARouter$$Interceptors$$hlw implements IInterceptorGroup {
    public void loadInto(Map<Integer, Class<? extends IInterceptor>> map) {
        map.put(Integer.valueOf(8), RouterInterceptor.class);
    }
}
