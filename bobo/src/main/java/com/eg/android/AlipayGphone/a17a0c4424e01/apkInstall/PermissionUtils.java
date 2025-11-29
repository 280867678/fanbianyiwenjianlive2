package com.eg.android.AlipayGphone.a17a0c4424e01.apkInstall;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.support.v4.app.ActivityCompat;
import android.support.v4.content.ContextCompat;
import com.facebook.react.modules.core.PermissionAwareActivity;
import com.facebook.react.modules.core.PermissionListener;
import java.util.ArrayList;

public final class PermissionUtils {
    private static OnPermissionListener mOnPermissionListener = null;
    private static int mRequestCode = -1;

    public interface OnPermissionListener {
        void onPermissionDenied(String[] strArr);

        void onPermissionGranted();
    }

    public static abstract class RationaleHandler {
        private Context context;
        private String[] permissions;
        private int requestCode;

        /* access modifiers changed from: protected */
        public abstract void showRationale();

        /* access modifiers changed from: package-private */
        public void showRationale(Context context2, int i, String[] strArr) {
            this.context = context2;
            this.requestCode = i;
            this.permissions = strArr;
            showRationale();
        }

        @TargetApi(23)
        public void requestPermissionsAgain() {
            ((Activity) this.context).requestPermissions(this.permissions, this.requestCode);
        }
    }

    @TargetApi(23)
    public static void requestPermissions(Context context, int i, String[] strArr, OnPermissionListener onPermissionListener) {
        requestPermissions(context, i, strArr, onPermissionListener, null);
    }

    @TargetApi(23)
    public static void requestPermissions(Context context, int i, String[] strArr, OnPermissionListener onPermissionListener, RationaleHandler rationaleHandler) {
        if (context instanceof Activity) {
            mRequestCode = i;
            mOnPermissionListener = onPermissionListener;
            String[] deniedPermissions = getDeniedPermissions(context, strArr);
            if (deniedPermissions.length <= 0) {
                OnPermissionListener onPermissionListener2 = mOnPermissionListener;
                if (onPermissionListener2 != null) {
                    onPermissionListener2.onPermissionGranted();
                }
            } else if (!shouldShowRequestPermissionRationale(context, deniedPermissions) || rationaleHandler == null) {
                ((Activity) context).requestPermissions(deniedPermissions, i);
            } else {
                rationaleHandler.showRationale(context, i, deniedPermissions);
            }
        } else {
            throw new RuntimeException("Context must be an Activity");
        }
    }

    public static void onRequestPermissionsResult(Activity activity, int i, String[] strArr, int[] iArr) {
        int i2 = mRequestCode;
        if (i2 != -1 && i == i2 && mOnPermissionListener != null) {
            String[] deniedPermissions = getDeniedPermissions(activity, strArr);
            if (deniedPermissions.length > 0) {
                mOnPermissionListener.onPermissionDenied(deniedPermissions);
            } else {
                mOnPermissionListener.onPermissionGranted();
            }
        }
    }

    private static String[] getDeniedPermissions(Context context, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(context, str) == -1) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean hasAlwaysDeniedPermission(Context context, String... strArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (!shouldShowRequestPermissionRationale(context, strArr[i])) {
                return true;
            }
        }
        return false;
    }

    private static boolean shouldShowRequestPermissionRationale(Context context, String... strArr) {
        if (Build.VERSION.SDK_INT < 23) {
            return false;
        }
        for (String str : strArr) {
            if (ActivityCompat.shouldShowRequestPermissionRationale((Activity) context, str)) {
                return true;
            }
        }
        return false;
    }

    public static void permissionsCheck(Activity activity, String[] strArr, final OnPermissionListener onPermissionListener) {
        final String[] deniedPermissions = getDeniedPermissions(activity, strArr);
        if (deniedPermissions.length > 0) {
            ((PermissionAwareActivity) activity).requestPermissions(deniedPermissions, 1, new PermissionListener() {
                /* class com.eg.android.AlipayGphone.a17a0c4424e01.apkInstall.PermissionUtils.AnonymousClass1 */

                @Override // com.facebook.react.modules.core.PermissionListener
                public boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
                    if (i == 1) {
                        for (int i2 : iArr) {
                            if (i2 == -1) {
                                OnPermissionListener onPermissionListener = onPermissionListener;
                                if (onPermissionListener != null) {
                                    onPermissionListener.onPermissionDenied(deniedPermissions);
                                }
                                return true;
                            }
                        }
                        OnPermissionListener onPermissionListener2 = onPermissionListener;
                        if (onPermissionListener2 != null) {
                            onPermissionListener2.onPermissionGranted();
                        }
                    }
                    return true;
                }
            });
        } else if (onPermissionListener != null) {
            onPermissionListener.onPermissionGranted();
        }
    }
}
