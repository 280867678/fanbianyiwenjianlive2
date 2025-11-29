package com.seven.movie.net.router;

import android.content.Context;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.annotation.Interceptor;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.template.IInterceptor;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;

@Interceptor(priority = 1)
public class LoginPagePermissionInterceptor implements IInterceptor {
    public void init(Context context) {
    }

    public void process(Postcard postcard, InterceptorCallback interceptorCallback) {
        if (postcard == null || postcard.getExtra() != 1 || SessionManager.getDefault().isLogin()) {
            interceptorCallback.onContinue(postcard);
            return;
        }
        StartActivityUtils.isLogin();
        interceptorCallback.onContinue(null);
    }
}
