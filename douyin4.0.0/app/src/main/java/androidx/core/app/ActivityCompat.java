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
    private static AbstractC0481b f4453a;

    /* compiled from: ActivityCompat.java */
    /* renamed from: androidx.core.app.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC0480a {
        void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr);
    }

    /* compiled from: ActivityCompat.java */
    /* renamed from: androidx.core.app.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC0481b {
        /* renamed from: a */
        boolean m39980a(@NonNull Activity activity, @IntRange(from = 0) int i, int i2, @Nullable Intent intent);

        /* renamed from: a */
        boolean m39979a(@NonNull Activity activity, @NonNull String[] strArr, @IntRange(from = 0) int i);
    }

    /* compiled from: ActivityCompat.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.core.app.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC0482c {
        void validateRequestPermissionsRequestCode(int i);
    }

    protected ActivityCompat() {
    }

    /* renamed from: a */
    public static void m39988a(@Nullable AbstractC0481b bVar) {
        f4453a = bVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public static AbstractC0481b m39997a() {
        return f4453a;
    }

    @Deprecated
    /* renamed from: a */
    public static boolean m39996a(Activity activity) {
        activity.invalidateOptionsMenu();
        return true;
    }

    /* renamed from: a */
    public static void m39994a(@NonNull Activity activity, @NonNull Intent intent, int i, @Nullable Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.startActivityForResult(intent, i, bundle);
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    /* renamed from: a */
    public static void m39993a(@NonNull Activity activity, @NonNull IntentSender intentSender, int i, @Nullable Intent intent, int i2, int i3, int i4, @Nullable Bundle bundle) throws IntentSender.SendIntentException {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
        } else {
            activity.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
        }
    }

    /* renamed from: b */
    public static void m39987b(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.finishAffinity();
        } else {
            activity.finish();
        }
    }

    /* renamed from: c */
    public static void m39985c(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.finishAfterTransition();
        } else {
            activity.finish();
        }
    }

    @Nullable
    /* renamed from: d */
    public static Uri m39984d(@NonNull Activity activity) {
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
    public static <T extends View> T m39995a(@NonNull Activity activity, @IdRes int i) {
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
    public static void m39991a(@NonNull Activity activity, @Nullable SharedElementCallback sVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.setEnterSharedElementCallback(sVar != null ? new SharedElementCallbackC0483d(sVar) : null);
        }
    }

    /* renamed from: b */
    public static void m39986b(@NonNull Activity activity, @Nullable SharedElementCallback sVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.setExitSharedElementCallback(sVar != null ? new SharedElementCallbackC0483d(sVar) : null);
        }
    }

    /* renamed from: e */
    public static void m39983e(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.postponeEnterTransition();
        }
    }

    /* renamed from: f */
    public static void m39982f(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.startPostponedEnterTransition();
        }
    }

    /* renamed from: a */
    public static void m39989a(@NonNull final Activity activity, @NonNull final String[] strArr, @IntRange(from = 0) final int i) {
        AbstractC0481b bVar = f4453a;
        if (bVar != null && bVar.m39979a(activity, strArr, i)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (activity instanceof AbstractC0482c) {
                ((AbstractC0482c) activity).validateRequestPermissionsRequestCode(i);
            }
            activity.requestPermissions(strArr, i);
        } else if (activity instanceof AbstractC0480a) {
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
                    ((AbstractC0480a) activity).onRequestPermissionsResult(i, strArr, iArr);
                }
            });
        }
    }

    /* renamed from: a */
    public static boolean m39990a(@NonNull Activity activity, @NonNull String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
        return false;
    }

    @Nullable
    /* renamed from: a */
    public static DragAndDropPermissionsCompat m39992a(Activity activity, DragEvent dragEvent) {
        return DragAndDropPermissionsCompat.m38426a(activity, dragEvent);
    }

    /* renamed from: g */
    public static void m39981g(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
        } else if (!ActivityRecreator.m39963a(activity)) {
            activity.recreate();
        }
    }

    /* compiled from: ActivityCompat.java */
    @RequiresApi(21)
    /* renamed from: androidx.core.app.a$d */
    /* loaded from: classes.dex */
    private static class SharedElementCallbackC0483d extends SharedElementCallback {

        /* renamed from: a */
        private final SharedElementCallback f4457a;

        SharedElementCallbackC0483d(SharedElementCallback sVar) {
            this.f4457a = sVar;
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementStart(List<String> list, List<View> list2, List<View> list3) {
            this.f4457a.m39797a(list, list2, list3);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementEnd(List<String> list, List<View> list2, List<View> list3) {
            this.f4457a.m39795b(list, list2, list3);
        }

        @Override // android.app.SharedElementCallback
        public void onRejectSharedElements(List<View> list) {
            this.f4457a.m39799a(list);
        }

        @Override // android.app.SharedElementCallback
        public void onMapSharedElements(List<String> list, Map<String, View> map) {
            this.f4457a.m39796a(list, map);
        }

        @Override // android.app.SharedElementCallback
        public Parcelable onCaptureSharedElementSnapshot(View view, Matrix matrix, RectF rectF) {
            return this.f4457a.m39800a(view, matrix, rectF);
        }

        @Override // android.app.SharedElementCallback
        public View onCreateSnapshotView(Context context, Parcelable parcelable) {
            return this.f4457a.m39802a(context, parcelable);
        }

        @Override // android.app.SharedElementCallback
        @RequiresApi(23)
        public void onSharedElementsArrived(List<String> list, List<View> list2, final SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener) {
            this.f4457a.m39798a(list, list2, new SharedElementCallback.AbstractC0500a() { // from class: androidx.core.app.a.d.1
                @Override // androidx.core.app.SharedElementCallback.AbstractC0500a
                /* renamed from: a */
                public void mo39794a() {
                    onSharedElementsReadyListener.onSharedElementsReady();
                }
            });
        }
    }
}
