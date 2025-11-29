package com.alibaba.android.arouter.core;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.Intent;
import com.alibaba.android.arouter.facade.template.ILogger;
import com.alibaba.android.arouter.launcher.ARouter;
import com.alibaba.android.arouter.utils.TextUtils;
import java.lang.reflect.Field;

@Deprecated
public class InstrumentationHook extends Instrumentation {
    public Activity newActivity(ClassLoader classLoader, String str, Intent intent) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        classLoader = classLoader.loadClass(str);
        str = classLoader.newInstance();
        if (ARouter.canAutoInject()) {
            String[] stringArrayExtra = intent.getStringArrayExtra(ARouter.AUTO_INJECT);
            if (stringArrayExtra != null && stringArrayExtra.length > 0) {
                for (String str2 : stringArrayExtra) {
                    Object obj = intent.getExtras().get(TextUtils.getLeft(str2));
                    if (obj != null) {
                        try {
                            Field declaredField = classLoader.getDeclaredField(TextUtils.getLeft(str2));
                            declaredField.setAccessible(true);
                            declaredField.set(str, obj);
                        } catch (Exception e) {
                            ILogger iLogger = ARouter.logger;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Inject values for activity error! [");
                            stringBuilder.append(e.getMessage());
                            stringBuilder.append("]");
                            iLogger.error("ARouter::", stringBuilder.toString());
                        }
                    }
                }
            }
        }
        return (Activity) str;
    }
}
