package com.seven.movie.net.router;

import android.content.Context;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.annotation.Interceptor;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.template.IInterceptor;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;

@Interceptor(priority = 1)
/* loaded from: classes14.dex */
public class LoginPagePermissionInterceptor implements IInterceptor {
    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }

    @Override // com.alibaba.android.arouter.facade.template.IInterceptor
    public void process(Postcard postcard, InterceptorCallback interceptorCallback) {
        if (postcard == null || postcard.getExtra() != 1 || SessionManager.getDefault().isLogin()) {
            interceptorCallback.onContinue(postcard);
            return;
        }
        StartActivityUtils.isLogin();
        interceptorCallback.onContinue(null);
    }
}
