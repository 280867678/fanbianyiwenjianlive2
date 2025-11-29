package androidx.media;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings.Secure;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.util.ObjectsCompat;

class MediaSessionManagerImplBase implements MediaSessionManagerImpl {
    private static final boolean DEBUG = MediaSessionManager.DEBUG;
    private static final String ENABLED_NOTIFICATION_LISTENERS = "enabled_notification_listeners";
    private static final String PERMISSION_MEDIA_CONTENT_CONTROL = "android.permission.MEDIA_CONTENT_CONTROL";
    private static final String PERMISSION_STATUS_BAR_SERVICE = "android.permission.STATUS_BAR_SERVICE";
    private static final String TAG = "MediaSessionManager";
    ContentResolver mContentResolver = this.mContext.getContentResolver();
    Context mContext;

    static class RemoteUserInfoImplBase implements RemoteUserInfoImpl {
        private String mPackageName;
        private int mPid;
        private int mUid;

        RemoteUserInfoImplBase(String str, int i, int i2) {
            this.mPackageName = str;
            this.mPid = i;
            this.mUid = i2;
        }

        public String getPackageName() {
            return this.mPackageName;
        }

        public int getPid() {
            return this.mPid;
        }

        public int getUid() {
            return this.mUid;
        }

        public boolean equals(Object obj) {
            boolean z = true;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RemoteUserInfoImplBase)) {
                return false;
            }
            RemoteUserInfoImplBase remoteUserInfoImplBase = (RemoteUserInfoImplBase) obj;
            if (!TextUtils.equals(this.mPackageName, remoteUserInfoImplBase.mPackageName) || this.mPid != remoteUserInfoImplBase.mPid || this.mUid != remoteUserInfoImplBase.mUid) {
                z = false;
            }
            return z;
        }

        public int hashCode() {
            return ObjectsCompat.hash(this.mPackageName, Integer.valueOf(this.mPid), Integer.valueOf(this.mUid));
        }
    }

    public boolean isTrustedForMediaControl(@androidx.annotation.NonNull androidx.media.MediaSessionManager.RemoteUserInfoImpl r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: androidx.media.MediaSessionManagerImplBase.isTrustedForMediaControl(androidx.media.MediaSessionManager$RemoteUserInfoImpl):boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = "MediaSessionManager";
        r1 = 0;
        r2 = r4.mContext;
        r2 = r2.getPackageManager();
        r3 = r5.getPackageName();
        r2 = r2.getApplicationInfo(r3, r1);
        r2 = r2.uid;
        r3 = r5.getUid();
        if (r2 == r3) goto L_0x0042;
        r2 = DEBUG;
        if (r2 == 0) goto L_0x0041;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "Package name ";
        r2.append(r3);
        r3 = r5.getPackageName();
        r2.append(r3);
        r3 = " doesn't match with the uid ";
        r2.append(r3);
        r5 = r5.getUid();
        r2.append(r5);
        r5 = r2.toString();
        android.util.Log.d(r0, r5);
        return r1;
        r0 = "android.permission.STATUS_BAR_SERVICE";
        r0 = r4.isPermissionGranted(r5, r0);
        if (r0 != 0) goto L_0x0060;
        r0 = "android.permission.MEDIA_CONTENT_CONTROL";
        r0 = r4.isPermissionGranted(r5, r0);
        if (r0 != 0) goto L_0x0060;
        r0 = r5.getUid();
        r2 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
        if (r0 == r2) goto L_0x0060;
        r5 = r4.isEnabledNotificationListener(r5);
        if (r5 == 0) goto L_0x0061;
        r1 = 1;
        return r1;
        r2 = DEBUG;
        if (r2 == 0) goto L_0x0084;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "Package ";
        r2.append(r3);
        r5 = r5.getPackageName();
        r2.append(r5);
        r5 = " doesn't exist";
        r2.append(r5);
        r5 = r2.toString();
        android.util.Log.d(r0, r5);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media.MediaSessionManagerImplBase.isTrustedForMediaControl(androidx.media.MediaSessionManager$RemoteUserInfoImpl):boolean");
    }

    MediaSessionManagerImplBase(Context context) {
        this.mContext = context;
    }

    public Context getContext() {
        return this.mContext;
    }

    private boolean isPermissionGranted(RemoteUserInfoImpl remoteUserInfoImpl, String str) {
        boolean z = true;
        if (remoteUserInfoImpl.getPid() < 0) {
            if (this.mContext.getPackageManager().checkPermission(str, remoteUserInfoImpl.getPackageName()) != null) {
                z = false;
            }
            return z;
        }
        if (this.mContext.checkPermission(str, remoteUserInfoImpl.getPid(), remoteUserInfoImpl.getUid()) != null) {
            z = false;
        }
        return z;
    }

    boolean isEnabledNotificationListener(@NonNull RemoteUserInfoImpl remoteUserInfoImpl) {
        String string = Secure.getString(this.mContentResolver, ENABLED_NOTIFICATION_LISTENERS);
        if (string != null) {
            String[] split = string.split(":");
            for (String unflattenFromString : split) {
                ComponentName unflattenFromString2 = ComponentName.unflattenFromString(unflattenFromString);
                if (unflattenFromString2 != null && unflattenFromString2.getPackageName().equals(remoteUserInfoImpl.getPackageName())) {
                    return true;
                }
            }
        }
        return false;
    }
}
