package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.template.IInterceptor;
import com.alibaba.android.arouter.facade.template.IInterceptorGroup;
import com.seven.movie.net.router.LoginPagePermissionInterceptor;
import java.util.Map;

public class ARouter$$Interceptors$$module_net implements IInterceptorGroup {
    public void loadInto(Map<Integer, Class<? extends IInterceptor>> map) {
        map.put(Integer.valueOf(1), LoginPagePermissionInterceptor.class);
    }
}
