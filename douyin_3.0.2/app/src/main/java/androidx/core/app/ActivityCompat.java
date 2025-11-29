package androidx.core.app;

import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.DragEvent;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.app.SharedElementCallback;
import androidx.core.content.ContextCompat;
import androidx.core.view.DragAndDropPermissionsCompat;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.core.app.a */
/* loaded from: classes.dex */
public class ActivityCompat extends ContextCompat {

    /* renamed from: a */
    private static AbstractC0365b f3096a;

    /* compiled from: ActivityCompat.java */
    /* renamed from: androidx.core.app.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC0364a {
        void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr);
    }

    /* compiled from: ActivityCompat.java */
    /* renamed from: androidx.core.app.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC0365b {
        /* renamed from: a */
        boolean m36179a(@NonNull Activity activity, @IntRange(from = 0) int i, int i2, @Nullable Intent intent);

        /* renamed from: a */
        boolean m36178a(@NonNull Activity activity, @NonNull String[] strArr, @IntRange(from = 0) int i);
    }

    /* compiled from: ActivityCompat.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.core.app.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC0366c {
        void validateRequestPermissionsRequestCode(int i);
    }

    protected ActivityCompat() {
    }

    /* renamed from: a */
    public static void m36187a(@Nullable AbstractC0365b bVar) {
        f3096a = bVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static AbstractC0365b m36196a() {
        return f3096a;
    }

    @Deprecated
    /* renamed from: a */
    public static boolean m36195a(Activity activity) {
        activity.invalidateOptionsMenu();
        return true;
    }

    /* renamed from: a */
    public static void m36193a(@NonNull Activity activity, @NonNull Intent intent, int i, @Nullable Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.startActivityForResult(intent, i, bundle);
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    /* renamed from: a */
    public static void m36192a(@NonNull Activity activity, @NonNull IntentSender intentSender, int i, @Nullable Intent intent, int i2, int i3, int i4, @Nullable Bundle bundle) throws IntentSender.SendIntentException {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
        } else {
            activity.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
        }
    }

    /* renamed from: b */
    public static void m36186b(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.finishAffinity();
        } else {
            activity.finish();
        }
    }

    /* renamed from: c */
    public static void m36184c(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.finishAfterTransition();
        } else {
            activity.finish();
        }
    }

    @Nullable
    /* renamed from: d */
    public static Uri m36183d(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 22) {
            return activity.getReferrer();
        }
        Intent intent = activity.getIntent();
        Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.REFERRER");
        if (uri != null) {
            return uri;
        }
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        if (stringExtra != null) {
            return Uri.parse(stringExtra);
        }
        return null;
    }

    @NonNull
    /* renamed from: a */
    public static <T extends View> T m36194a(@NonNull Activity activity, @IdRes int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (T) activity.requireViewById(i);
        }
        T t = (T) activity.findViewById(i);
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this Activity");
    }

    /* renamed from: a */
    public static void m36190a(@NonNull Activity activity, @Nullable SharedElementCallback sVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.setEnterSharedElementCallback(sVar != null ? new SharedElementCallbackC0367d(sVar) : null);
        }
    }

    /* renamed from: b */
    public static void m36185b(@NonNull Activity activity, @Nullable SharedElementCallback sVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.setExitSharedElementCallback(sVar != null ? new SharedElementCallbackC0367d(sVar) : null);
        }
    }

    /* renamed from: e */
    public static void m36182e(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.postponeEnterTransition();
        }
    }

    /* renamed from: f */
    public static void m36181f(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.startPostponedEnterTransition();
        }
    }

    /* renamed from: a */
    public static void m36188a(@NonNull final Activity activity, @NonNull final String[] strArr, @IntRange(from = 0) final int i) {
        AbstractC0365b bVar = f3096a;
        if (bVar != null && bVar.m36178a(activity, strArr, i)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (activity instanceof AbstractC0366c) {
                ((AbstractC0366c) activity).validateRequestPermissionsRequestCode(i);
            }
            activity.requestPermissions(strArr, i);
        } else if (activity instanceof AbstractC0364a) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: androidx.core.app.a.1
                @Override // java.lang.Runnable
                public void run() {
                    int[] iArr = new int[strArr.length];
                    PackageManager packageManager = activity.getPackageManager();
                    String packageName = activity.getPackageName();
                    int length = strArr.length;
                    for (int i2 = 0; i2 < length; i2++) {
                        iArr[i2] = packageManager.checkPermission(strArr[i2], packageName);
                    }
                    ((AbstractC0364a) activity).onRequestPermissionsResult(i, strArr, iArr);
                }
            });
        }
    }

    /* renamed from: a */
    public static boolean m36189a(@NonNull Activity activity, @NonNull String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
        return false;
    }

    @Nullable
    /* renamed from: a */
    public static DragAndDropPermissionsCompat m36191a(Activity activity, DragEvent dragEvent) {
        return DragAndDropPermissionsCompat.m34722a(activity, dragEvent);
    }

    /* renamed from: g */
    public static void m36180g(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
        } else if (!ActivityRecreator.m36162a(activity)) {
            activity.recreate();
        }
    }

    /* compiled from: ActivityCompat.java */
    @RequiresApi(21)
    /* renamed from: androidx.core.app.a$d */
    /* loaded from: classes.dex */
    private static class SharedElementCallbackC0367d extends SharedElementCallback {

        /* renamed from: a */
        private final SharedElementCallback f3100a;

        SharedElementCallbackC0367d(SharedElementCallback sVar) {
            this.f3100a = sVar;
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementStart(List<String> list, List<View> list2, List<View> list3) {
            this.f3100a.m36000a(list, list2, list3);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementEnd(List<String> list, List<View> list2, List<View> list3) {
            this.f3100a.m35998b(list, list2, list3);
        }

        @Override // android.app.SharedElementCallback
        public void onRejectSharedElements(List<View> list) {
            this.f3100a.m36002a(list);
        }

        @Override // android.app.SharedElementCallback
        public void onMapSharedElements(List<String> list, Map<String, View> map) {
            this.f3100a.m35999a(list, map);
        }

        @Override // android.app.SharedElementCallback
        public Parcelable onCaptureSharedElementSnapshot(View view, Matrix matrix, RectF rectF) {
            return this.f3100a.m36003a(view, matrix, rectF);
        }

        @Override // android.app.SharedElementCallback
        public View onCreateSnapshotView(Context context, Parcelable parcelable) {
            return this.f3100a.m36005a(context, parcelable);
        }

        @Override // android.app.SharedElementCallback
        @RequiresApi(23)
        public void onSharedElementsArrived(List<String> list, List<View> list2, final SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener) {
            this.f3100a.m36001a(list, list2, new SharedElementCallback.AbstractC0384a() { // from class: androidx.core.app.a.d.1
                @Override // androidx.core.app.SharedElementCallback.AbstractC0384a
                /* renamed from: a */
                public void mo35997a() {
                    onSharedElementsReadyListener.onSharedElementsReady();
                }
            });
        }
    }
}
