package me.jessyan.autosize;

import android.app.Activity;
import java.util.Locale;
import me.jessyan.autosize.external.ExternalAdaptInfo;
import me.jessyan.autosize.internal.CancelAdapt;
import me.jessyan.autosize.internal.CustomAdapt;
import me.jessyan.autosize.utils.AutoSizeLog;

public class DefaultAutoAdaptStrategy implements AutoAdaptStrategy {
    public void applyAdapt(Object obj, Activity activity) {
        String str = "%s canceled the adaptation!";
        if (AutoSizeConfig.getInstance().getExternalAdaptManager().isRun()) {
            if (AutoSizeConfig.getInstance().getExternalAdaptManager().isCancelAdapt(obj.getClass())) {
                AutoSizeLog.w(String.format(Locale.ENGLISH, str, new Object[]{obj.getClass().getName()}));
                AutoSize.cancelAdapt(activity);
                return;
            }
            ExternalAdaptInfo externalAdaptInfoOfActivity = AutoSizeConfig.getInstance().getExternalAdaptManager().getExternalAdaptInfoOfActivity(obj.getClass());
            if (externalAdaptInfoOfActivity != null) {
                AutoSizeLog.d(String.format(Locale.ENGLISH, "%s used %s for adaptation!", new Object[]{obj.getClass().getName(), ExternalAdaptInfo.class.getName()}));
                AutoSize.autoConvertDensityOfExternalAdaptInfo(activity, externalAdaptInfoOfActivity);
                return;
            }
        }
        if (obj instanceof CancelAdapt) {
            AutoSizeLog.w(String.format(Locale.ENGLISH, str, new Object[]{obj.getClass().getName()}));
            AutoSize.cancelAdapt(activity);
            return;
        }
        if (obj instanceof CustomAdapt) {
            AutoSizeLog.d(String.format(Locale.ENGLISH, "%s implemented by %s!", new Object[]{obj.getClass().getName(), CustomAdapt.class.getName()}));
            AutoSize.autoConvertDensityOfCustomAdapt(activity, (CustomAdapt) obj);
        } else {
            AutoSizeLog.d(String.format(Locale.ENGLISH, "%s used the global configuration.", new Object[]{obj.getClass().getName()}));
            AutoSize.autoConvertDensityOfGlobal(activity);
        }
    }
}
