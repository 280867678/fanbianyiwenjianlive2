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

/* compiled from: ContextCompat.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f829a = "ContextCompat";

    /* renamed from: b  reason: collision with root package name */
    private static final Object f830b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private static TypedValue f831c;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ContextCompat.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final HashMap<Class<?>, String> f832a = new HashMap<>();

        static {
            if (Build.VERSION.SDK_INT >= 22) {
                f832a.put(SubscriptionManager.class, "telephony_subscription_service");
                f832a.put(UsageStatsManager.class, "usagestats");
            }
            if (Build.VERSION.SDK_INT >= 21) {
                f832a.put(AppWidgetManager.class, "appwidget");
                f832a.put(BatteryManager.class, "batterymanager");
                f832a.put(CameraManager.class, "camera");
                f832a.put(JobScheduler.class, "jobscheduler");
                f832a.put(LauncherApps.class, "launcherapps");
                f832a.put(MediaProjectionManager.class, "media_projection");
                f832a.put(MediaSessionManager.class, "media_session");
                f832a.put(RestrictionsManager.class, "restrictions");
                f832a.put(TelecomManager.class, "telecom");
                f832a.put(TvInputManager.class, "tv_input");
            }
            if (Build.VERSION.SDK_INT >= 19) {
                f832a.put(AppOpsManager.class, "appops");
                f832a.put(CaptioningManager.class, "captioning");
                f832a.put(ConsumerIrManager.class, "consumer_ir");
                f832a.put(PrintManager.class, "print");
            }
            if (Build.VERSION.SDK_INT >= 18) {
                f832a.put(BluetoothManager.class, "bluetooth");
            }
            if (Build.VERSION.SDK_INT >= 17) {
                f832a.put(DisplayManager.class, "display");
                f832a.put(UserManager.class, "user");
            }
            if (Build.VERSION.SDK_INT >= 16) {
                f832a.put(InputManager.class, "input");
                f832a.put(MediaRouter.class, "media_router");
                f832a.put(NsdManager.class, "servicediscovery");
            }
            f832a.put(AccessibilityManager.class, "accessibility");
            f832a.put(AccountManager.class, "account");
            f832a.put(ActivityManager.class, "activity");
            f832a.put(AlarmManager.class, NotificationCompat.k0);
            f832a.put(AudioManager.class, "audio");
            f832a.put(ClipboardManager.class, "clipboard");
            f832a.put(ConnectivityManager.class, "connectivity");
            f832a.put(DevicePolicyManager.class, "device_policy");
            f832a.put(DownloadManager.class, "download");
            f832a.put(DropBoxManager.class, "dropbox");
            f832a.put(InputMethodManager.class, "input_method");
            f832a.put(KeyguardManager.class, "keyguard");
            f832a.put(LayoutInflater.class, "layout_inflater");
            f832a.put(LocationManager.class, FirebaseAnalytics.b.p);
            f832a.put(NfcManager.class, "nfc");
            f832a.put(NotificationManager.class, "notification");
            f832a.put(PowerManager.class, "power");
            f832a.put(SearchManager.class, FirebaseAnalytics.a.q);
            f832a.put(SensorManager.class, "sensor");
            f832a.put(StorageManager.class, "storage");
            f832a.put(TelephonyManager.class, "phone");
            f832a.put(TextServicesManager.class, "textservices");
            f832a.put(UiModeManager.class, "uimode");
            f832a.put(UsbManager.class, "usb");
            f832a.put(Vibrator.class, "vibrator");
            f832a.put(WallpaperManager.class, "wallpaper");
            f832a.put(WifiP2pManager.class, "wifip2p");
            f832a.put(WifiManager.class, "wifi");
            f832a.put(WindowManager.class, "window");
        }

        private a() {
        }
    }

    /* compiled from: ContextCompat.java */
    /* loaded from: classes.dex */
    private static class b implements Executor {
        private final Handler o0;

        b(@NonNull Handler handler) {
            this.o0 = handler;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (!this.o0.post(runnable)) {
                throw new RejectedExecutionException(this.o0 + " is shutting down");
            }
        }
    }

    public static boolean a(@NonNull Context context, @NonNull Intent[] intentArr) {
        return a(context, intentArr, (Bundle) null);
    }

    @NonNull
    public static File[] b(@NonNull Context context, @Nullable String str) {
        return Build.VERSION.SDK_INT >= 19 ? context.getExternalFilesDirs(str) : new File[]{context.getExternalFilesDir(str)};
    }

    @Nullable
    public static File c(@NonNull Context context) {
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
    public static File[] d(@NonNull Context context) {
        return Build.VERSION.SDK_INT >= 19 ? context.getExternalCacheDirs() : new File[]{context.getExternalCacheDir()};
    }

    public static Executor e(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return context.getMainExecutor();
        }
        return new b(new Handler(context.getMainLooper()));
    }

    @Nullable
    public static File f(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 21) {
            return context.getNoBackupFilesDir();
        }
        return a(new File(context.getApplicationInfo().dataDir, "no_backup"));
    }

    @NonNull
    public static File[] g(@NonNull Context context) {
        return Build.VERSION.SDK_INT >= 19 ? context.getObbDirs() : new File[]{context.getObbDir()};
    }

    public static boolean h(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return context.isDeviceProtectedStorage();
        }
        return false;
    }

    public static boolean a(@NonNull Context context, @NonNull Intent[] intentArr, @Nullable Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            context.startActivities(intentArr, bundle);
            return true;
        }
        context.startActivities(intentArr);
        return true;
    }

    @Nullable
    public static ColorStateList b(@NonNull Context context, @ColorRes int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i);
        }
        return context.getResources().getColorStateList(i);
    }

    public static void a(@NonNull Context context, @NonNull Intent intent, @Nullable Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            context.startActivity(intent, bundle);
        } else {
            context.startActivity(intent);
        }
    }

    @Nullable
    public static Drawable c(@NonNull Context context, @DrawableRes int i) {
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 21) {
            return context.getDrawable(i);
        }
        if (i3 >= 16) {
            return context.getResources().getDrawable(i);
        }
        synchronized (f830b) {
            if (f831c == null) {
                f831c = new TypedValue();
            }
            context.getResources().getValue(i, f831c, true);
            i2 = f831c.resourceId;
        }
        return context.getResources().getDrawable(i2);
    }

    public static File b(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 21) {
            return context.getCodeCacheDir();
        }
        return a(new File(context.getApplicationInfo().dataDir, "code_cache"));
    }

    @ColorInt
    public static int a(@NonNull Context context, @ColorRes int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColor(i);
        }
        return context.getResources().getColor(i);
    }

    public static int a(@NonNull Context context, @NonNull String str) {
        if (str != null) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        throw new IllegalArgumentException("permission is null");
    }

    @Nullable
    public static String b(@NonNull Context context, @NonNull Class<?> cls) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getSystemServiceName(cls);
        }
        return a.f832a.get(cls);
    }

    private static synchronized File a(File file) {
        synchronized (c.class) {
            if (file.exists() || file.mkdirs()) {
                return file;
            }
            if (file.exists()) {
                return file;
            }
            Log.w(f829a, "Unable to create files subdir " + file.getPath());
            return null;
        }
    }

    @Nullable
    public static Context a(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return context.createDeviceProtectedStorageContext();
        }
        return null;
    }

    public static void a(@NonNull Context context, @NonNull Intent intent) {
        if (Build.VERSION.SDK_INT >= 26) {
            context.startForegroundService(intent);
        } else {
            context.startService(intent);
        }
    }

    @Nullable
    public static <T> T a(@NonNull Context context, @NonNull Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 23) {
            return (T) context.getSystemService(cls);
        }
        String b2 = b(context, (Class<?>) cls);
        if (b2 != null) {
            return (T) context.getSystemService(b2);
        }
        return null;
    }
}
