package mirror.android.view;

import java.io.File;
import mirror.MethodParams;
import mirror.RefClass;
import mirror.RefStaticMethod;

/* loaded from: classes.dex */
public class RenderScript {
    public static Class<?> TYPE = android.renderscript.RenderScript.class;
    @MethodParams({File.class})
    public static RefStaticMethod<Void> setupDiskCache;

    static {
        RefClass.load(RenderScript.class, android.renderscript.RenderScript.class);
    }
}
