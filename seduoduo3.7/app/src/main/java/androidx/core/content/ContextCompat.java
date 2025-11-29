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
import com.lody.virtual.client.ipc.ServiceManagerNative;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public class ContextCompat {

    /* renamed from: a */
    public static final Object f3194a = new Object();

    /* renamed from: b */
    public static TypedValue f3195b;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class LegacyServiceMapHolder {

        /* renamed from: a */
        public static final HashMap<Class<?>, String> f3196a = new HashMap<>();

        static {
            if (Build.VERSION.SDK_INT >= 22) {
                f3196a.put(SubscriptionManager.class, "telephony_subscription_service");
                f3196a.put(UsageStatsManager.class, "usagestats");
            }
            if (Build.VERSION.SDK_INT >= 21) {
                f3196a.put(AppWidgetManager.class, "appwidget");
                f3196a.put(BatteryManager.class, "batterymanager");
                f3196a.put(CameraManager.class, "camera");
                f3196a.put(JobScheduler.class, "jobscheduler");
                f3196a.put(LauncherApps.class, "launcherapps");
                f3196a.put(MediaProjectionManager.class, "media_projection");
                f3196a.put(MediaSessionManager.class, "media_session");
                f3196a.put(RestrictionsManager.class, "restrictions");
                f3196a.put(TelecomManager.class, "telecom");
                f3196a.put(TvInputManager.class, "tv_input");
            }
            if (Build.VERSION.SDK_INT >= 19) {
                f3196a.put(AppOpsManager.class, "appops");
                f3196a.put(CaptioningManager.class, "captioning");
                f3196a.put(ConsumerIrManager.class, "consumer_ir");
                f3196a.put(PrintManager.class, "print");
            }
            if (Build.VERSION.SDK_INT >= 18) {
                f3196a.put(BluetoothManager.class, "bluetooth");
            }
            if (Build.VERSION.SDK_INT >= 17) {
                f3196a.put(DisplayManager.class, "display");
                f3196a.put(UserManager.class, "user");
            }
            if (Build.VERSION.SDK_INT >= 16) {
                f3196a.put(InputManager.class, "input");
                f3196a.put(MediaRouter.class, "media_router");
                f3196a.put(NsdManager.class, "servicediscovery");
            }
            f3196a.put(AccessibilityManager.class, "accessibility");
            f3196a.put(AccountManager.class, ServiceManagerNative.ACCOUNT);
            f3196a.put(ActivityManager.class, ServiceManagerNative.ACTIVITY);
            f3196a.put(AlarmManager.class, "alarm");
            f3196a.put(AudioManager.class, "audio");
            f3196a.put(ClipboardManager.class, "clipboard");
            f3196a.put(ConnectivityManager.class, "connectivity");
            f3196a.put(DevicePolicyManager.class, "device_policy");
            f3196a.put(DownloadManager.class, "download");
            f3196a.put(DropBoxManager.class, "dropbox");
            f3196a.put(InputMethodManager.class, "input_method");
            f3196a.put(KeyguardManager.class, "keyguard");
            f3196a.put(LayoutInflater.class, "layout_inflater");
            f3196a.put(LocationManager.class, "location");
            f3196a.put(NfcManager.class, "nfc");
            f3196a.put(NotificationManager.class, ServiceManagerNative.NOTIFICATION);
            f3196a.put(PowerManager.class, "power");
            f3196a.put(SearchManager.class, "search");
            f3196a.put(SensorManager.class, "sensor");
            f3196a.put(StorageManager.class, "storage");
            f3196a.put(TelephonyManager.class, "phone");
            f3196a.put(TextServicesManager.class, "textservices");
            f3196a.put(UiModeManager.class, "uimode");
            f3196a.put(UsbManager.class, "usb");
            f3196a.put(Vibrator.class, "vibrator");
            f3196a.put(WallpaperManager.class, "wallpaper");
            f3196a.put(WifiP2pManager.class, "wifip2p");
            f3196a.put(WifiManager.class, "wifi");
            f3196a.put(WindowManager.class, "window");
        }
    }

    /* loaded from: classes.dex */
    private static class MainHandlerExecutor implements Executor {

        /* renamed from: a */
        public final Handler f3197a;

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (!this.f3197a.post(runnable)) {
                throw new RejectedExecutionException(this.f3197a + " is shutting down");
            }
        }
    }

    /* renamed from: a */
    public static boolean m40145a(@NonNull Context context, @NonNull Intent[] intentArr, @Nullable Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            context.startActivities(intentArr, bundle);
            return true;
        }
        context.startActivities(intentArr);
        return true;
    }

    @NonNull
    /* renamed from: b */
    public static File[] m40141b(@NonNull Context context, @Nullable String str) {
        return Build.VERSION.SDK_INT >= 19 ? context.getExternalFilesDirs(str) : new File[]{context.getExternalFilesDir(str)};
    }

    @Nullable
    /* renamed from: c */
    public static Drawable m40140c(@NonNull Context context, @DrawableRes int i) {
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 21) {
            return context.getDrawable(i);
        }
        if (i3 >= 16) {
            return context.getResources().getDrawable(i);
        }
        synchronized (f3194a) {
            if (f3195b == null) {
                f3195b = new TypedValue();
            }
            context.getResources().getValue(i, f3195b, true);
            i2 = f3195b.resourceId;
        }
        return context.getResources().getDrawable(i2);
    }

    /* renamed from: a */
    public static void m40148a(@NonNull Context context, @NonNull Intent intent, @Nullable Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            context.startActivity(intent, bundle);
        } else {
            context.startActivity(intent);
        }
    }

    @NonNull
    /* renamed from: b */
    public static File[] m40144b(@NonNull Context context) {
        return Build.VERSION.SDK_INT >= 19 ? context.getExternalCacheDirs() : new File[]{context.getExternalCacheDir()};
    }

    @ColorInt
    /* renamed from: a */
    public static int m40149a(@NonNull Context context, @ColorRes int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColor(i);
        }
        return context.getResources().getColor(i);
    }

    @Nullable
    /* renamed from: b */
    public static ColorStateList m40143b(@NonNull Context context, @ColorRes int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i);
        }
        return context.getResources().getColorStateList(i);
    }

    /* renamed from: a */
    public static int m40146a(@NonNull Context context, @NonNull String str) {
        if (str != null) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        throw new IllegalArgumentException("permission is null");
    }

    @Nullable
    /* renamed from: b */
    public static String m40142b(@NonNull Context context, @NonNull Class<?> cls) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getSystemServiceName(cls);
        }
        return LegacyServiceMapHolder.f3196a.get(cls);
    }

    @Nullable
    /* renamed from: a */
    public static Context m40150a(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return context.createDeviceProtectedStorageContext();
        }
        return null;
    }

    @Nullable
    /* renamed from: a */
    public static <T> T m40147a(@NonNull Context context, @NonNull Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 23) {
            return (T) context.getSystemService(cls);
        }
        String b = m40142b(context, (Class<?>) cls);
        if (b != null) {
            return (T) context.getSystemService(b);
        }
        return null;
    }
}
