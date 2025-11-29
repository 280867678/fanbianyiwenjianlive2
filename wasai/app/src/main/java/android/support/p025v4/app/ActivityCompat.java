package android.support.p025v4.app;

import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.support.p025v4.app.SharedElementCallback;
import android.support.p025v4.content.ContextCompat;
import android.view.View;
import java.util.List;
import java.util.Map;

/* renamed from: android.support.v4.app.a */
/* loaded from: classes.dex */
public class ActivityCompat extends ContextCompat {

    /* renamed from: a */
    private static AbstractC0244b f1574a;

    /* compiled from: ActivityCompat.java */
    /* renamed from: android.support.v4.app.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC0243a {
        void onRequestPermissionsResult(int i, String[] strArr, int[] iArr);
    }

    /* compiled from: ActivityCompat.java */
    /* renamed from: android.support.v4.app.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC0244b {
        /* renamed from: a */
        boolean m24852a(Activity activity, int i, int i2, Intent intent);

        /* renamed from: a */
        boolean m24851a(Activity activity, String[] strArr, int i);
    }

    /* compiled from: ActivityCompat.java */
    /* renamed from: android.support.v4.app.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC0245c {
        void validateRequestPermissionsRequestCode(int i);
    }

    /* renamed from: a */
    public static AbstractC0244b m24863a() {
        return f1574a;
    }

    /* renamed from: a */
    public static void m24861a(Activity activity, Intent intent, int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.startActivityForResult(intent, i, bundle);
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    /* renamed from: a */
    public static void m24860a(Activity activity, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
        } else {
            activity.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
        }
    }

    /* renamed from: a */
    public static void m24862a(Activity activity) {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.finishAffinity();
        } else {
            activity.finish();
        }
    }

    /* renamed from: b */
    public static void m24856b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.finishAfterTransition();
        } else {
            activity.finish();
        }
    }

    /* renamed from: a */
    public static void m24859a(Activity activity, SharedElementCallback adVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.setEnterSharedElementCallback(adVar != null ? new SharedElementCallbackC0246d(adVar) : null);
        }
    }

    /* renamed from: b */
    public static void m24855b(Activity activity, SharedElementCallback adVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.setExitSharedElementCallback(adVar != null ? new SharedElementCallbackC0246d(adVar) : null);
        }
    }

    /* renamed from: c */
    public static void m24854c(Activity activity) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.postponeEnterTransition();
        }
    }

    /* renamed from: d */
    public static void m24853d(Activity activity) {
        if (Build.VERSION.SDK_INT >= 21) {
            activity.startPostponedEnterTransition();
        }
    }

    /* renamed from: a */
    public static void m24857a(final Activity activity, final String[] strArr, final int i) {
        AbstractC0244b bVar = f1574a;
        if (bVar != null && bVar.m24851a(activity, strArr, i)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (activity instanceof AbstractC0245c) {
                ((AbstractC0245c) activity).validateRequestPermissionsRequestCode(i);
            }
            activity.requestPermissions(strArr, i);
        } else if (activity instanceof AbstractC0243a) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: android.support.v4.app.a.1
                @Override // java.lang.Runnable
                public void run() {
                    int[] iArr = new int[strArr.length];
                    PackageManager packageManager = activity.getPackageManager();
                    String packageName = activity.getPackageName();
                    int length = strArr.length;
                    for (int i2 = 0; i2 < length; i2++) {
                        iArr[i2] = packageManager.checkPermission(strArr[i2], packageName);
                    }
                    ((AbstractC0243a) activity).onRequestPermissionsResult(i, strArr, iArr);
                }
            });
        }
    }

    /* renamed from: a */
    public static boolean m24858a(Activity activity, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ActivityCompat.java */
    /* renamed from: android.support.v4.app.a$d */
    /* loaded from: classes.dex */
    public static class SharedElementCallbackC0246d extends SharedElementCallback {

        /* renamed from: a */
        private final SharedElementCallback f1578a;

        SharedElementCallbackC0246d(SharedElementCallback adVar) {
            this.f1578a = adVar;
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementStart(List<String> list, List<View> list2, List<View> list3) {
            this.f1578a.m24833a(list, list2, list3);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementEnd(List<String> list, List<View> list2, List<View> list3) {
            this.f1578a.m24831b(list, list2, list3);
        }

        @Override // android.app.SharedElementCallback
        public void onRejectSharedElements(List<View> list) {
            this.f1578a.m24835a(list);
        }

        @Override // android.app.SharedElementCallback
        public void onMapSharedElements(List<String> list, Map<String, View> map) {
            this.f1578a.m24832a(list, map);
        }

        @Override // android.app.SharedElementCallback
        public Parcelable onCaptureSharedElementSnapshot(View view, Matrix matrix, RectF rectF) {
            return this.f1578a.m24836a(view, matrix, rectF);
        }

        @Override // android.app.SharedElementCallback
        public View onCreateSnapshotView(Context context, Parcelable parcelable) {
            return this.f1578a.m24838a(context, parcelable);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementsArrived(List<String> list, List<View> list2, final SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener) {
            this.f1578a.m24834a(list, list2, new SharedElementCallback.AbstractC0248a() { // from class: android.support.v4.app.a.d.1
                @Override // android.support.p025v4.app.SharedElementCallback.AbstractC0248a
                /* renamed from: a */
                public void mo24830a() {
                    onSharedElementsReadyListener.onSharedElementsReady();
                }
            });
        }
    }
}
