package org.xutils;

import android.app.Application;
import android.content.Context;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import org.xutils.DbManager;
import org.xutils.common.TaskController;
import org.xutils.common.task.TaskControllerImpl;
import org.xutils.http.HttpManagerImpl;
import org.xutils.image.ImageManagerImpl;
import org.xutils.p602db.DbManagerImpl;
import org.xutils.view.ViewInjectorImpl;

/* renamed from: org.xutils.x */
/* loaded from: classes2.dex */
public final class C21620x {
    private C21620x() {
    }

    public static boolean isDebug() {
        return Ext.f67110b;
    }

    public static boolean wearefamily() {
        return Ext.f67109a;
    }

    public static Application app() {
        if (Ext.f67111c == null) {
            Application unused = Ext.f67111c = new ApplicationC21621a((Context) Class.forName("com.android.layoutlib.bridge.impl.RenderAction").getDeclaredMethod("getCurrentContext", new Class[0]).invoke(null, new Object[0]));
        }
        return Ext.f67111c;
    }

    public static TaskController task() {
        return Ext.f67112d;
    }

    public static HttpManager http() {
        if (Ext.f67113e == null) {
            HttpManagerImpl.registerInstance();
        }
        return Ext.f67113e;
    }

    public static ImageManager image() {
        if (Ext.f67114f == null) {
            ImageManagerImpl.registerInstance();
        }
        return Ext.f67114f;
    }

    public static ViewInjector view() {
        if (Ext.f67115g == null) {
            ViewInjectorImpl.registerInstance();
        }
        return Ext.f67115g;
    }

    public static DbManager getDb(DbManager.DaoConfig daoConfig) {
        return DbManagerImpl.getInstance(daoConfig);
    }

    /* renamed from: org.xutils.x$Ext */
    /* loaded from: classes3.dex */
    public static class Ext {

        /* renamed from: a */
        private static boolean f67109a;

        /* renamed from: b */
        private static boolean f67110b;

        /* renamed from: c */
        private static Application f67111c;

        /* renamed from: d */
        private static TaskController f67112d;

        /* renamed from: e */
        private static HttpManager f67113e;

        /* renamed from: f */
        private static ImageManager f67114f;

        /* renamed from: g */
        private static ViewInjector f67115g;

        private Ext() {
        }

        public static void init(Application application) {
            TaskControllerImpl.registerInstance();
            if (f67111c == null) {
                f67111c = application;
            }
        }

        public static void setDebug(boolean z) {
            f67110b = z;
        }

        public static void setWearefamily(boolean z) {
            f67109a = z;
        }

        public static void setTaskController(TaskController taskController) {
            if (f67112d == null) {
                f67112d = taskController;
            }
        }

        public static void setHttpManager(HttpManager httpManager) {
            f67113e = httpManager;
        }

        public static void setImageManager(ImageManager imageManager) {
            f67114f = imageManager;
        }

        public static void setViewInjector(ViewInjector viewInjector) {
            f67115g = viewInjector;
        }

        public static void setDefaultHostnameVerifier(HostnameVerifier hostnameVerifier) {
            HttpsURLConnection.setDefaultHostnameVerifier(hostnameVerifier);
        }
    }

    /* renamed from: org.xutils.x$a */
    /* loaded from: classes3.dex */
    private static class ApplicationC21621a extends Application {
        public ApplicationC21621a(Context context) {
            attachBaseContext(context);
        }
    }
}
