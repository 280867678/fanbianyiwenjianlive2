package androidx.core.content;

import android.accounts.AccountManager;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.AppOpsManager;
import android.app.DownloadManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.SearchManager;
import android.app.UiModeManager;
import android.app.WallpaperManager;
import android.app.admin.DevicePolicyManager;
import android.app.job.JobScheduler;
import android.app.usage.UsageStatsManager;
import android.appwidget.AppWidgetManager;
import android.bluetooth.BluetoothManager;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.RestrictionsManager;
import android.content.pm.LauncherApps;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.hardware.ConsumerIrManager;
import android.hardware.SensorManager;
import android.hardware.camera2.CameraManager;
import android.hardware.display.DisplayManager;
import android.hardware.input.InputManager;
import android.hardware.usb.UsbManager;
import android.location.LocationManager;
import android.media.AudioManager;
import android.media.MediaRouter;
import android.media.projection.MediaProjectionManager;
import android.media.session.MediaSessionManager;
import android.media.tv.TvInputManager;
import android.net.ConnectivityManager;
import android.net.nsd.NsdManager;
import android.net.wifi.WifiManager;
import android.net.wifi.p2p.WifiP2pManager;
import android.nfc.NfcManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.DropBoxManager;
import android.os.Handler;
import android.os.PowerManager;
import android.os.Process;
import android.os.UserManager;
import android.os.Vibrator;
import android.os.storage.StorageManager;
import android.print.PrintManager;
import android.telecom.TelecomManager;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.CaptioningManager;
import android.view.inputmethod.InputMethodManager;
import android.view.textservice.TextServicesManager;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: androidx.core.content.c */
/* loaded from: classes.dex */
public class ContextCompat {

    /* renamed from: a */
    private static final String f4653a = "ContextCompat";

    /* renamed from: b */
    private static final Object f4654b = new Object();

    /* renamed from: c */
    private static TypedValue f4655c;

    /* renamed from: a */
    public static boolean m39732a(@NonNull Context context, @NonNull Intent[] intentArr) {
        return m39731a(context, intentArr, (Bundle) null);
    }

    /* renamed from: a */
    public static boolean m39731a(@NonNull Context context, @NonNull Intent[] intentArr, @Nullable Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            context.startActivities(intentArr, bundle);
            return true;
        }
        context.startActivities(intentArr);
        return true;
    }

    /* renamed from: a */
    public static void m39735a(@NonNull Context context, @NonNull Intent intent, @Nullable Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            context.startActivity(intent, bundle);
        } else {
            context.startActivity(intent);
        }
    }

    @Nullable
    /* renamed from: a */
    public static File m39738a(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return context.getDataDir();
        }
        String str = context.getApplicationInfo().dataDir;
        if (str != null) {
            return new File(str);
        }
        return null;
    }

    @NonNull
    /* renamed from: b */
    public static File[] m39729b(@NonNull Context context) {
        return Build.VERSION.SDK_INT >= 19 ? context.getObbDirs() : new File[]{context.getObbDir()};
    }

    @NonNull
    /* renamed from: a */
    public static File[] m39733a(@NonNull Context context, @Nullable String str) {
        return Build.VERSION.SDK_INT >= 19 ? context.getExternalFilesDirs(str) : new File[]{context.getExternalFilesDir(str)};
    }

    @NonNull
    /* renamed from: c */
    public static File[] m39725c(@NonNull Context context) {
        return Build.VERSION.SDK_INT >= 19 ? context.getExternalCacheDirs() : new File[]{context.getExternalCacheDir()};
    }

    @Nullable
    /* renamed from: a */
    public static Drawable m39737a(@NonNull Context context, @DrawableRes int i) {
        int i2;
        if (Build.VERSION.SDK_INT >= 21) {
            return context.getDrawable(i);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return context.getResources().getDrawable(i);
        }
        synchronized (f4654b) {
            if (f4655c == null) {
                f4655c = new TypedValue();
            }
            context.getResources().getValue(i, f4655c, true);
            i2 = f4655c.resourceId;
        }
        return context.getResources().getDrawable(i2);
    }

    @Nullable
    /* renamed from: b */
    public static ColorStateList m39728b(@NonNull Context context, @ColorRes int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i);
        }
        return context.getResources().getColorStateList(i);
    }

    @ColorInt
    /* renamed from: c */
    public static int m39724c(@NonNull Context context, @ColorRes int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColor(i);
        }
        return context.getResources().getColor(i);
    }

    /* renamed from: b */
    public static int m39726b(@NonNull Context context, @NonNull String str) {
        if (str != null) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        throw new IllegalArgumentException("permission is null");
    }

    @Nullable
    /* renamed from: d */
    public static File m39723d(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 21) {
            return context.getNoBackupFilesDir();
        }
        return m39730a(new File(context.getApplicationInfo().dataDir, "no_backup"));
    }

    /* renamed from: e */
    public static File m39722e(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 21) {
            return context.getCodeCacheDir();
        }
        return m39730a(new File(context.getApplicationInfo().dataDir, "code_cache"));
    }

    /* renamed from: a */
    private static synchronized File m39730a(File file) {
        synchronized (ContextCompat.class) {
            if (file.exists() || file.mkdirs()) {
                return file;
            }
            if (file.exists()) {
                return file;
            }
            Log.w(f4653a, "Unable to create files subdir " + file.getPath());
            return null;
        }
    }

    @Nullable
    /* renamed from: f */
    public static Context m39721f(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return context.createDeviceProtectedStorageContext();
        }
        return null;
    }

    /* renamed from: g */
    public static boolean m39720g(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return context.isDeviceProtectedStorage();
        }
        return false;
    }

    /* renamed from: h */
    public static Executor m39719h(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return context.getMainExecutor();
        }
        return new ExecutorC0509b(new Handler(context.getMainLooper()));
    }

    /* compiled from: ContextCompat.java */
    /* renamed from: androidx.core.content.c$b */
    /* loaded from: classes.dex */
    private static class ExecutorC0509b implements Executor {

        /* renamed from: a */
        private final Handler f4657a;

        ExecutorC0509b(@NonNull Handler handler) {
            this.f4657a = handler;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (!this.f4657a.post(runnable)) {
                throw new RejectedExecutionException(this.f4657a + " is shutting down");
            }
        }
    }

    /* renamed from: a */
    public static void m39736a(@NonNull Context context, @NonNull Intent intent) {
        if (Build.VERSION.SDK_INT >= 26) {
            context.startForegroundService(intent);
        } else {
            context.startService(intent);
        }
    }

    @Nullable
    /* renamed from: a */
    public static <T> T m39734a(@NonNull Context context, @NonNull Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 23) {
            return (T) context.getSystemService(cls);
        }
        String b = m39727b(context, (Class<?>) cls);
        if (b != null) {
            return (T) context.getSystemService(b);
        }
        return null;
    }

    @Nullable
    /* renamed from: b */
    public static String m39727b(@NonNull Context context, @NonNull Class<?> cls) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getSystemServiceName(cls);
        }
        return C0508a.f4656a.get(cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ContextCompat.java */
    /* renamed from: androidx.core.content.c$a */
    /* loaded from: classes.dex */
    public static final class C0508a {

        /* renamed from: a */
        static final HashMap<Class<?>, String> f4656a = new HashMap<>();

        private C0508a() {
        }

        static {
            if (Build.VERSION.SDK_INT >= 22) {
                f4656a.put(SubscriptionManager.class, "telephony_subscription_service");
                f4656a.put(UsageStatsManager.class, "usagestats");
            }
            if (Build.VERSION.SDK_INT >= 21) {
                f4656a.put(AppWidgetManager.class, "appwidget");
                f4656a.put(BatteryManager.class, "batterymanager");
                f4656a.put(CameraManager.class, "camera");
                f4656a.put(JobScheduler.class, "jobscheduler");
                f4656a.put(LauncherApps.class, "launcherapps");
                f4656a.put(MediaProjectionManager.class, "media_projection");
                f4656a.put(MediaSessionManager.class, "media_session");
                f4656a.put(RestrictionsManager.class, "restrictions");
                f4656a.put(TelecomManager.class, "telecom");
                f4656a.put(TvInputManager.class, "tv_input");
            }
            if (Build.VERSION.SDK_INT >= 19) {
                f4656a.put(AppOpsManager.class, "appops");
                f4656a.put(CaptioningManager.class, "captioning");
                f4656a.put(ConsumerIrManager.class, "consumer_ir");
                f4656a.put(PrintManager.class, "print");
            }
            if (Build.VERSION.SDK_INT >= 18) {
                f4656a.put(BluetoothManager.class, "bluetooth");
            }
            if (Build.VERSION.SDK_INT >= 17) {
                f4656a.put(DisplayManager.class, "display");
                f4656a.put(UserManager.class, "user");
            }
            if (Build.VERSION.SDK_INT >= 16) {
                f4656a.put(InputManager.class, "input");
                f4656a.put(MediaRouter.class, "media_router");
                f4656a.put(NsdManager.class, "servicediscovery");
            }
            f4656a.put(AccessibilityManager.class, "accessibility");
            f4656a.put(AccountManager.class, "account");
            f4656a.put(ActivityManager.class, "activity");
            f4656a.put(AlarmManager.class, NotificationCompat.f4167ak);
            f4656a.put(AudioManager.class, "audio");
            f4656a.put(ClipboardManager.class, "clipboard");
            f4656a.put(ConnectivityManager.class, "connectivity");
            f4656a.put(DevicePolicyManager.class, "device_policy");
            f4656a.put(DownloadManager.class, "download");
            f4656a.put(DropBoxManager.class, "dropbox");
            f4656a.put(InputMethodManager.class, "input_method");
            f4656a.put(KeyguardManager.class, "keyguard");
            f4656a.put(LayoutInflater.class, "layout_inflater");
            f4656a.put(LocationManager.class, FirebaseAnalytics.C4375b.f24953p);
            f4656a.put(NfcManager.class, "nfc");
            f4656a.put(NotificationManager.class, "notification");
            f4656a.put(PowerManager.class, "power");
            f4656a.put(SearchManager.class, FirebaseAnalytics.C4374a.f24903q);
            f4656a.put(SensorManager.class, "sensor");
            f4656a.put(StorageManager.class, "storage");
            f4656a.put(TelephonyManager.class, "phone");
            f4656a.put(TextServicesManager.class, "textservices");
            f4656a.put(UiModeManager.class, "uimode");
            f4656a.put(UsbManager.class, "usb");
            f4656a.put(Vibrator.class, "vibrator");
            f4656a.put(WallpaperManager.class, "wallpaper");
            f4656a.put(WifiP2pManager.class, "wifip2p");
            f4656a.put(WifiManager.class, "wifi");
            f4656a.put(WindowManager.class, "window");
        }
    }
}
