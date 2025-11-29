package com.slzhibo.library.utils.litepal;

import android.content.Context;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.utils.litepal.exceptions.GlobalException;

public class LitePalApplication {
    public static Context getContext() {
        Context application = SLLiveSDK.getSingleton().getApplication();
        if (application != null) {
            return application;
        }
        throw new GlobalException(GlobalException.APPLICATION_CONTEXT_IS_NULL);
    }
}
