package mirror.android.app;

import mirror.MethodReflectParams;
import mirror.RefClass;
import mirror.RefMethod;

/* loaded from: classes.dex */
public class IApplicationThreadJBMR1 {
    public static Class<?> TYPE = RefClass.load(IApplicationThreadJBMR1.class, "android.app.IApplicationThread");
    @MethodReflectParams({"android.content.Intent", "android.content.pm.ActivityInfo", "android.content.res.CompatibilityInfo", com.swift.sandhook.annotation.MethodReflectParams.INT, "java.lang.String", "android.os.Bundle", com.swift.sandhook.annotation.MethodReflectParams.BOOLEAN, com.swift.sandhook.annotation.MethodReflectParams.INT})
    public static RefMethod<Void> scheduleReceiver;
}
