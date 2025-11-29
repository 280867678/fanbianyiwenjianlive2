package go;

import android.app.Application;
import android.content.Context;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public class LoadJNI {
    public static final Object ctx;
    private static Logger log = Logger.getLogger("GoLoadJNI");

    static {
        System.loadLibrary("gojni");
        Context context = null;
        try {
            context = ((Application) Class.forName("android.app.AppGlobals").getMethod("getInitialApplication", new Class[0]).invoke(context, new Object[0])).getApplicationContext();
        } catch (Exception e) {
            log.warning("Global context not found: " + e);
        } finally {
            ctx = context;
        }
    }
}
