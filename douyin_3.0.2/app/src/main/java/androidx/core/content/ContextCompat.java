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

/* renamed from: androidx.core.content.b */
/* loaded from: classes.dex */
public class ContextCompat {

    /* renamed from: a */
    private static final String f3296a = "ContextCompat";

    /* renamed from: b */
    private static final Object f3297b = new Object();

    /* renamed from: c */
    private static TypedValue f3298c;

    /* renamed from: a */
    public static boolean m35936a(@NonNull Context context, @NonNull Intent[] intentArr) {
        return m35935a(context, intentArr, (Bundle) null);
    }

    /* renamed from: a */
    public static boolean m35935a(@NonNull Context context, @NonNull Intent[] intentArr, @Nullable Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            context.startActivities(intentArr, bundle);
            return true;
        }
        context.startActivities(intentArr);
        return true;
    }

    /* renamed from: a */
    public static void m35939a(@NonNull Context context, @NonNull Intent intent, @Nullable Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            context.startActivity(intent, bundle);
        } else {
            context.startActivity(intent);
        }
    }

    @Nullable
    /* renamed from: a */
    public static File m35942a(@NonNull Context context) {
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
    public static File[] m35933b(@NonNull Context context) {
        return Build.VERSION.SDK_INT >= 19 ? context.getObbDirs() : new File[]{context.getObbDir()};
    }

    @NonNull
    /* renamed from: a */
    public static File[] m35937a(@NonNull Context context, @Nullable String str) {
        return Build.VERSION.SDK_INT >= 19 ? context.getExternalFilesDirs(str) : new File[]{context.getExternalFilesDir(str)};
    }

    @NonNull
    /* renamed from: c */
    public static File[] m35929c(@NonNull Context context) {
        return Build.VERSION.SDK_INT >= 19 ? context.getExternalCacheDirs() : new File[]{context.getExternalCacheDir()};
    }

    @Nullable
    /* renamed from: a */
    public static Drawable m35941a(@NonNull Context context, @DrawableRes int i) {
        int i2;
        if (Build.VERSION.SDK_INT >= 21) {
            return context.getDrawable(i);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            return context.getResources().getDrawable(i);
        }
        synchronized (f3297b) {
            if (f3298c == null) {
                f3298c = new TypedValue();
            }
            context.getResources().getValue(i, f3298c, true);
            i2 = f3298c.resourceId;
        }
        return context.getResources().getDrawable(i2);
    }

    @Nullable
    /* renamed from: b */
    public static ColorStateList m35932b(@NonNull Context context, @ColorRes int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i);
        }
        return context.getResources().getColorStateList(i);
    }

    @ColorInt
    /* renamed from: c */
    public static int m35928c(@NonNull Context context, @ColorRes int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColor(i);
        }
        return context.getResources().getColor(i);
    }

    /* renamed from: b */
    public static int m35930b(@NonNull Context context, @NonNull String str) {
        if (str != null) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        throw new IllegalArgumentException("permission is null");
    }

    @Nullable
    /* renamed from: d */
    public static File m35927d(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 21) {
            return context.getNoBackupFilesDir();
        }
        return m35934a(new File(context.getApplicationInfo().dataDir, "no_backup"));
    }

    /* renamed from: e */
    public static File m35926e(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 21) {
            return context.getCodeCacheDir();
        }
        return m35934a(new File(context.getApplicationInfo().dataDir, "code_cache"));
    }

    /* renamed from: a */
    private static synchronized File m35934a(File file) {
        synchronized (ContextCompat.class) {
            if (file.exists() || file.mkdirs()) {
                return file;
            }
            if (file.exists()) {
                return file;
            }
            Log.w(f3296a, "Unable to create files subdir " + file.getPath());
            return null;
        }
    }

    @Nullable
    /* renamed from: f */
    public static Context m35925f(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return context.createDeviceProtectedStorageContext();
        }
        return null;
    }

    /* renamed from: g */
    public static boolean m35924g(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return context.isDeviceProtectedStorage();
        }
        return false;
    }

    /* renamed from: h */
    public static Executor m35923h(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return context.getMainExecutor();
        }
        return new ExecutorC0393b(new Handler(context.getMainLooper()));
    }

    /* compiled from: ContextCompat.java */
    /* renamed from: androidx.core.content.b$b */
    /* loaded from: classes.dex */
    private static class ExecutorC0393b implements Executor {

        /* renamed from: a */
        private final Handler f3300a;

        ExecutorC0393b(@NonNull Handler handler) {
            this.f3300a = handler;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (!this.f3300a.post(runnable)) {
                throw new RejectedExecutionException(this.f3300a + " is shutting down");
            }
        }
    }

    /* renamed from: a */
    public static void m35940a(@NonNull Context context, @NonNull Intent intent) {
        if (Build.VERSION.SDK_INT >= 26) {
            context.startForegroundService(intent);
        } else {
            context.startService(intent);
        }
    }

    @Nullable
    /* renamed from: a */
    public static <T> T m35938a(@NonNull Context context, @NonNull Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 23) {
            return (T) context.getSystemService(cls);
        }
        String b = m35931b(context, (Class<?>) cls);
        if (b != null) {
            return (T) context.getSystemService(b);
        }
        return null;
    }

    @Nullable
    /* renamed from: b */
    public static String m35931b(@NonNull Context context, @NonNull Class<?> cls) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getSystemServiceName(cls);
        }
        return C0392a.f3299a.get(cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ContextCompat.java */
    /* renamed from: androidx.core.content.b$a */
    /* loaded from: classes.dex */
    public static final class C0392a {

        /* renamed from: a */
        static final HashMap<Class<?>, String> f3299a = new HashMap<>();

        private C0392a() {
        }

        static {
            if (Build.VERSION.SDK_INT >= 22) {
                f3299a.put(SubscriptionManager.class, "telephony_subscription_service");
                f3299a.put(UsageStatsManager.class, "usagestats");
            }
            if (Build.VERSION.SDK_INT >= 21) {
                f3299a.put(AppWidgetManager.class, "appwidget");
                f3299a.put(BatteryManager.class, "batterymanager");
                f3299a.put(CameraManager.class, "camera");
                f3299a.put(JobScheduler.class, "jobscheduler");
                f3299a.put(LauncherApps.class, "launcherapps");
                f3299a.put(MediaProjectionManager.class, "media_projection");
                f3299a.put(MediaSessionManager.class, "media_session");
                f3299a.put(RestrictionsManager.class, "restrictions");
                f3299a.put(TelecomManager.class, "telecom");
                f3299a.put(TvInputManager.class, "tv_input");
            }
            if (Build.VERSION.SDK_INT >= 19) {
                f3299a.put(AppOpsManager.class, "appops");
                f3299a.put(CaptioningManager.class, "captioning");
                f3299a.put(ConsumerIrManager.class, "consumer_ir");
                f3299a.put(PrintManager.class, "print");
            }
            if (Build.VERSION.SDK_INT >= 18) {
                f3299a.put(BluetoothManager.class, "bluetooth");
            }
            if (Build.VERSION.SDK_INT >= 17) {
                f3299a.put(DisplayManager.class, "display");
                f3299a.put(UserManager.class, "user");
            }
            if (Build.VERSION.SDK_INT >= 16) {
                f3299a.put(InputManager.class, "input");
                f3299a.put(MediaRouter.class, "media_router");
                f3299a.put(NsdManager.class, "servicediscovery");
            }
            f3299a.put(AccessibilityManager.class, "accessibility");
            f3299a.put(AccountManager.class, "account");
            f3299a.put(ActivityManager.class, "activity");
            f3299a.put(AlarmManager.class, NotificationCompat.f2836ai);
            f3299a.put(AudioManager.class, "audio");
            f3299a.put(ClipboardManager.class, "clipboard");
            f3299a.put(ConnectivityManager.class, "connectivity");
            f3299a.put(DevicePolicyManager.class, "device_policy");
            f3299a.put(DownloadManager.class, "download");
            f3299a.put(DropBoxManager.class, "dropbox");
            f3299a.put(InputMethodManager.class, "input_method");
            f3299a.put(KeyguardManager.class, "keyguard");
            f3299a.put(LayoutInflater.class, "layout_inflater");
            f3299a.put(LocationManager.class, FirebaseAnalytics.C4012b.f22927p);
            f3299a.put(NfcManager.class, "nfc");
            f3299a.put(NotificationManager.class, "notification");
            f3299a.put(PowerManager.class, "power");
            f3299a.put(SearchManager.class, FirebaseAnalytics.C4011a.f22877q);
            f3299a.put(SensorManager.class, "sensor");
            f3299a.put(StorageManager.class, "storage");
            f3299a.put(TelephonyManager.class, "phone");
            f3299a.put(TextServicesManager.class, "textservices");
            f3299a.put(UiModeManager.class, "uimode");
            f3299a.put(UsbManager.class, "usb");
            f3299a.put(Vibrator.class, "vibrator");
            f3299a.put(WallpaperManager.class, "wallpaper");
            f3299a.put(WifiP2pManager.class, "wifip2p");
            f3299a.put(WifiManager.class, "wifi");
            f3299a.put(WindowManager.class, "window");
        }
    }
}
