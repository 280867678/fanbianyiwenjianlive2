package mirror.android.providers;

import android.annotation.TargetApi;
import android.os.IInterface;
import android.provider.Settings;
import mirror.RefClass;
import mirror.RefObject;
import mirror.RefStaticObject;

/* loaded from: classes.dex */
public class Settings {
    public static Class<?> TYPE = android.provider.Settings.class;

    /* loaded from: classes.dex */
    public static class ContentProviderHolder {
        public static Class<?> TYPE = RefClass.load(ContentProviderHolder.class, "android.provider.Settings$ContentProviderHolder");
        public static RefObject<IInterface> mContentProvider;
    }

    @TargetApi(17)
    /* loaded from: classes.dex */
    public static class Global {
        public static Class<?> TYPE = Settings.Global.class;
        public static RefStaticObject<Object> sNameValueCache;

        static {
            RefClass.load(Global.class, Settings.Global.class);
        }
    }

    /* loaded from: classes.dex */
    public static class NameValueCache {
        public static Class<?> TYPE = RefClass.load(NameValueCache.class, "android.provider.Settings$NameValueCache");
        public static RefObject<Object> mContentProvider;
    }

    /* loaded from: classes.dex */
    public static class NameValueCacheOreo {
        public static Class<?> TYPE = RefClass.load(NameValueCacheOreo.class, "android.provider.Settings$NameValueCache");
        public static RefObject<Object> mProviderHolder;
    }

    /* loaded from: classes.dex */
    public static class Secure {
        public static Class<?> TYPE = Settings.Secure.class;
        public static RefStaticObject<Object> sNameValueCache;

        static {
            RefClass.load(Secure.class, Settings.Secure.class);
        }
    }

    /* loaded from: classes.dex */
    public static class System {
        public static Class<?> TYPE = Settings.System.class;
        public static RefStaticObject<Object> sNameValueCache;

        static {
            RefClass.load(System.class, Settings.System.class);
        }
    }

    static {
        RefClass.load(Settings.class, android.provider.Settings.class);
    }
}
