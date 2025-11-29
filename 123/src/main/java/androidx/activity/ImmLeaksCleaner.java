package androidx.activity;

import android.app.Activity;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.LifecycleEventObserver;
import java.lang.reflect.Field;

@RequiresApi(19)
final class ImmLeaksCleaner implements LifecycleEventObserver {
    private static final int INIT_FAILED = 2;
    private static final int INIT_SUCCESS = 1;
    private static final int NOT_INITIALIAZED = 0;
    private static Field sHField;
    private static Field sNextServedViewField;
    private static int sReflectedFieldsInitialized;
    private static Field sServedViewField;
    private Activity mActivity;

    ImmLeaksCleaner(Activity activity) {
        this.mActivity = activity;
    }

    public void onStateChanged(@androidx.annotation.NonNull androidx.lifecycle.LifecycleOwner r3, @androidx.annotation.NonNull androidx.lifecycle.Lifecycle.Event r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:37)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:306)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler$1.run(JadxDecompiler.java:199)
*/
        /*
        r2 = this;
        r3 = androidx.lifecycle.Lifecycle.Event.ON_DESTROY;
        if (r4 == r3) goto L_0x0005;
    L_0x0004:
        return;
    L_0x0005:
        r3 = sReflectedFieldsInitialized;
        if (r3 != 0) goto L_0x000c;
    L_0x0009:
        initializeReflectiveFields();
    L_0x000c:
        r3 = sReflectedFieldsInitialized;
        r4 = 1;
        if (r3 != r4) goto L_0x004e;
    L_0x0011:
        r3 = r2.mActivity;
        r4 = "input_method";
        r3 = r3.getSystemService(r4);
        r3 = (android.view.inputmethod.InputMethodManager) r3;
        r4 = sHField;	 Catch:{ IllegalAccessException -> 0x004e }
        r4 = r4.get(r3);	 Catch:{ IllegalAccessException -> 0x004e }
        if (r4 != 0) goto L_0x0024;
    L_0x0023:
        return;
    L_0x0024:
        monitor-enter(r4);
        r0 = sServedViewField;	 Catch:{ IllegalAccessException -> 0x004a, ClassCastException -> 0x0048 }
        r0 = r0.get(r3);	 Catch:{ IllegalAccessException -> 0x004a, ClassCastException -> 0x0048 }
        r0 = (android.view.View) r0;	 Catch:{ IllegalAccessException -> 0x004a, ClassCastException -> 0x0048 }
        if (r0 != 0) goto L_0x0031;
    L_0x002f:
        monitor-exit(r4);	 Catch:{ all -> 0x0046 }
        return;	 Catch:{ all -> 0x0046 }
    L_0x0031:
        r0 = r0.isAttachedToWindow();	 Catch:{ all -> 0x0046 }
        if (r0 == 0) goto L_0x0039;	 Catch:{ all -> 0x0046 }
    L_0x0037:
        monitor-exit(r4);	 Catch:{ all -> 0x0046 }
        return;
    L_0x0039:
        r0 = sNextServedViewField;	 Catch:{ IllegalAccessException -> 0x0044 }
        r1 = 0;	 Catch:{ IllegalAccessException -> 0x0044 }
        r0.set(r3, r1);	 Catch:{ IllegalAccessException -> 0x0044 }
        monitor-exit(r4);	 Catch:{ all -> 0x0046 }
        r3.isActive();
        goto L_0x004e;
    L_0x0044:
        monitor-exit(r4);	 Catch:{ all -> 0x0046 }
        return;	 Catch:{ all -> 0x0046 }
    L_0x0046:
        r3 = move-exception;	 Catch:{ all -> 0x0046 }
        goto L_0x004c;	 Catch:{ all -> 0x0046 }
    L_0x0048:
        monitor-exit(r4);	 Catch:{ all -> 0x0046 }
        return;	 Catch:{ all -> 0x0046 }
    L_0x004a:
        monitor-exit(r4);	 Catch:{ all -> 0x0046 }
        return;	 Catch:{ all -> 0x0046 }
    L_0x004c:
        monitor-exit(r4);	 Catch:{ all -> 0x0046 }
        throw r3;
    L_0x004e:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.activity.ImmLeaksCleaner.onStateChanged(androidx.lifecycle.LifecycleOwner, androidx.lifecycle.Lifecycle$Event):void");
    }

    @androidx.annotation.MainThread
    private static void initializeReflectiveFields() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:37)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:306)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler$1.run(JadxDecompiler.java:199)
*/
        /*
        r0 = 2;
        sReflectedFieldsInitialized = r0;	 Catch:{ NoSuchFieldException -> 0x0033 }
        r0 = android.view.inputmethod.InputMethodManager.class;	 Catch:{ NoSuchFieldException -> 0x0033 }
        r1 = "mServedView";	 Catch:{ NoSuchFieldException -> 0x0033 }
        r0 = r0.getDeclaredField(r1);	 Catch:{ NoSuchFieldException -> 0x0033 }
        sServedViewField = r0;	 Catch:{ NoSuchFieldException -> 0x0033 }
        r0 = sServedViewField;	 Catch:{ NoSuchFieldException -> 0x0033 }
        r1 = 1;	 Catch:{ NoSuchFieldException -> 0x0033 }
        r0.setAccessible(r1);	 Catch:{ NoSuchFieldException -> 0x0033 }
        r0 = android.view.inputmethod.InputMethodManager.class;	 Catch:{ NoSuchFieldException -> 0x0033 }
        r2 = "mNextServedView";	 Catch:{ NoSuchFieldException -> 0x0033 }
        r0 = r0.getDeclaredField(r2);	 Catch:{ NoSuchFieldException -> 0x0033 }
        sNextServedViewField = r0;	 Catch:{ NoSuchFieldException -> 0x0033 }
        r0 = sNextServedViewField;	 Catch:{ NoSuchFieldException -> 0x0033 }
        r0.setAccessible(r1);	 Catch:{ NoSuchFieldException -> 0x0033 }
        r0 = android.view.inputmethod.InputMethodManager.class;	 Catch:{ NoSuchFieldException -> 0x0033 }
        r2 = "mH";	 Catch:{ NoSuchFieldException -> 0x0033 }
        r0 = r0.getDeclaredField(r2);	 Catch:{ NoSuchFieldException -> 0x0033 }
        sHField = r0;	 Catch:{ NoSuchFieldException -> 0x0033 }
        r0 = sHField;	 Catch:{ NoSuchFieldException -> 0x0033 }
        r0.setAccessible(r1);	 Catch:{ NoSuchFieldException -> 0x0033 }
        sReflectedFieldsInitialized = r1;	 Catch:{ NoSuchFieldException -> 0x0033 }
    L_0x0033:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.activity.ImmLeaksCleaner.initializeReflectiveFields():void");
    }
}
