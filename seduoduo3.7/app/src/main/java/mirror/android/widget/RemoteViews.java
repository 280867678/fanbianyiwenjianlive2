package mirror.android.widget;

import android.content.pm.ApplicationInfo;
import java.util.ArrayList;
import mirror.RefClass;
import mirror.RefObject;

/* loaded from: classes.dex */
public class RemoteViews {
    public static Class<?> TYPE = android.widget.RemoteViews.class;
    public static RefObject<ArrayList<Object>> mActions;
    public static RefObject<ApplicationInfo> mApplication;
    public static RefObject<String> mPackage;

    static {
        RefClass.load(RemoteViews.class, android.widget.RemoteViews.class);
    }
}
