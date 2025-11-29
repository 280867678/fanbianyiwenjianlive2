package com.yanzhenjie.permission;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.yanzhenjie.permission.PermissionActivity;
import com.yanzhenjie.permission.target.Target;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes6.dex */
class DefaultRequest implements Request, Rationale, PermissionActivity.RationaleListener, PermissionActivity.PermissionListener {
    private static final String TAG = "AndPermission";
    private Object mCallback;
    private String[] mDeniedPermissions;
    private String[] mPermissions;
    private RationaleListener mRationaleListener;
    private int mRequestCode;
    private Target target;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DefaultRequest(Target target) {
        if (target == null) {
            throw new IllegalArgumentException("The target can not be null.");
        }
        this.target = target;
    }

    @Override // com.yanzhenjie.permission.Request
    public Request permission(String... strArr) {
        this.mPermissions = strArr;
        return this;
    }

    @Override // com.yanzhenjie.permission.Request
    public Request permission(String[]... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String[] strArr2 : strArr) {
            for (String str : strArr2) {
                arrayList.add(str);
            }
        }
        this.mPermissions = (String[]) arrayList.toArray(new String[arrayList.size()]);
        return this;
    }

    @Override // com.yanzhenjie.permission.Request
    public Request requestCode(int i) {
        this.mRequestCode = i;
        return this;
    }

    @Override // com.yanzhenjie.permission.Request
    public Request callback(Object obj) {
        this.mCallback = obj;
        return this;
    }

    @Override // com.yanzhenjie.permission.Request
    public Request rationale(RationaleListener rationaleListener) {
        this.mRationaleListener = rationaleListener;
        return this;
    }

    @Override // com.yanzhenjie.permission.Request
    @Deprecated
    public void send() {
        start();
    }

    @Override // com.yanzhenjie.permission.Request
    public void start() {
        if (Build.VERSION.SDK_INT < 23) {
            callbackSucceed();
            return;
        }
        String[] deniedPermissions = getDeniedPermissions(this.target.getContext(), this.mPermissions);
        this.mDeniedPermissions = deniedPermissions;
        if (deniedPermissions.length > 0) {
            PermissionActivity.setRationaleListener(this);
            Intent intent = new Intent(this.target.getContext(), PermissionActivity.class);
            intent.putExtra("KEY_INPUT_PERMISSIONS", this.mDeniedPermissions);
            intent.setFlags(268435456);
            this.target.startActivity(intent);
            return;
        }
        callbackSucceed();
    }

    private static String[] getDeniedPermissions(Context context, String... strArr) {
        ArrayList arrayList = new ArrayList(1);
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(context, str) != 0) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    @Override // com.yanzhenjie.permission.PermissionActivity.RationaleListener
    public void onRationaleResult(boolean z) {
        RationaleListener rationaleListener;
        if (z && (rationaleListener = this.mRationaleListener) != null) {
            rationaleListener.showRequestPermissionRationale(this.mRequestCode, this);
        } else {
            resume();
        }
    }

    @Override // com.yanzhenjie.permission.Cancelable
    public void cancel() {
        int[] iArr = new int[this.mPermissions.length];
        int i = 0;
        while (true) {
            String[] strArr = this.mPermissions;
            if (i < strArr.length) {
                iArr[i] = ContextCompat.checkSelfPermission(this.target.getContext(), this.mPermissions[i]);
                i++;
            } else {
                onRequestPermissionsResult(strArr, iArr);
                return;
            }
        }
    }

    @Override // com.yanzhenjie.permission.Rationale
    public void resume() {
        PermissionActivity.setPermissionListener(this);
        Intent intent = new Intent(this.target.getContext(), PermissionActivity.class);
        intent.putExtra("KEY_INPUT_PERMISSIONS", this.mDeniedPermissions);
        intent.setFlags(268435456);
        this.target.startActivity(intent);
    }

    @Override // com.yanzhenjie.permission.PermissionActivity.PermissionListener
    public void onRequestPermissionsResult(String[] strArr, int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < strArr.length; i++) {
            if (iArr[i] != 0) {
                arrayList.add(strArr[i]);
            }
        }
        if (arrayList.isEmpty()) {
            callbackSucceed();
        } else {
            callbackFailed(arrayList);
        }
    }

    private void callbackSucceed() {
        Object obj = this.mCallback;
        if (obj != null) {
            if (obj instanceof PermissionListener) {
                ((PermissionListener) obj).onSucceed(this.mRequestCode, Arrays.asList(this.mPermissions));
            } else {
                callbackAnnotation(obj, this.mRequestCode, PermissionYes.class, Arrays.asList(this.mPermissions));
            }
        }
    }

    private void callbackFailed(List<String> list) {
        Object obj = this.mCallback;
        if (obj != null) {
            if (obj instanceof PermissionListener) {
                ((PermissionListener) obj).onFailed(this.mRequestCode, list);
            } else {
                callbackAnnotation(obj, this.mRequestCode, PermissionNo.class, list);
            }
        }
    }

    private static void callbackAnnotation(Object obj, int i, Class<? extends Annotation> cls, List<String> list) {
        Method[] findMethodForRequestCode = findMethodForRequestCode(obj.getClass(), cls, i);
        if (findMethodForRequestCode.length == 0) {
            Log.e(TAG, "Do you forget @PermissionYes or @PermissionNo for callback method ?");
            return;
        }
        try {
            for (Method method : findMethodForRequestCode) {
                if (!method.isAccessible()) {
                    method.setAccessible(true);
                }
                method.invoke(obj, list);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static Method[] findMethodForRequestCode(Class<?> cls, Class<? extends Annotation> cls2, int i) {
        Method[] declaredMethods;
        ArrayList arrayList = new ArrayList(1);
        for (Method method : cls.getDeclaredMethods()) {
            if (method.getAnnotation(cls2) != null && isSameRequestCode(method, cls2, i)) {
                arrayList.add(method);
            }
        }
        return (Method[]) arrayList.toArray(new Method[arrayList.size()]);
    }

    private static boolean isSameRequestCode(Method method, Class<? extends Annotation> cls, int i) {
        return PermissionYes.class.equals(cls) ? ((PermissionYes) method.getAnnotation(PermissionYes.class)).value() == i : PermissionNo.class.equals(cls) && ((PermissionNo) method.getAnnotation(PermissionNo.class)).value() == i;
    }
}
