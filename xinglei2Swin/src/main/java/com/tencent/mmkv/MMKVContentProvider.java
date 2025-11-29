package com.tencent.mmkv;

import android.app.ActivityManager;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class MMKVContentProvider extends ContentProvider {
    protected static final String FUNCTION_NAME = "mmkvFromAshmemID";
    protected static final String KEY = "KEY";
    protected static final String KEY_CRYPT = "KEY_CRYPT";
    protected static final String KEY_MODE = "KEY_MODE";
    protected static final String KEY_SIZE = "KEY_SIZE";
    private static Uri gUri;

    @Nullable
    public String getType(@NonNull Uri uri) {
        return null;
    }

    @Nullable
    protected static Uri contentUri(Context context) {
        Uri uri = gUri;
        if (uri != null) {
            return uri;
        }
        if (context == null) {
            return null;
        }
        context = queryAuthority(context);
        if (context == null) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("content://");
        stringBuilder.append(context);
        gUri = Uri.parse(stringBuilder.toString());
        return gUri;
    }

    private Bundle mmkvFromAshmemID(String str, int i, int i2, String str2) {
        i = MMKV.mmkvWithAshmemID(getContext(), str, i, i2, str2);
        if (i == 0) {
            return null;
        }
        i2 = new ParcelableMMKV(i);
        str2 = new StringBuilder();
        str2.append(str);
        str2.append(" fd = ");
        str2.append(i.ashmemFD());
        str2.append(", meta fd = ");
        str2.append(i.ashmemMetaFD());
        Log.i("MMKV", str2.toString());
        str = new Bundle();
        str.putParcelable(KEY, i2);
        return str;
    }

    private static String queryAuthority(Context context) {
        try {
            ComponentName componentName = new ComponentName(context, MMKVContentProvider.class.getName());
            context = context.getPackageManager();
            if (context != null) {
                context = context.getProviderInfo(componentName, 0);
                if (context != null) {
                    return context.authority;
                }
            }
        } catch (Context context2) {
            context2.printStackTrace();
        }
        return null;
    }

    public boolean onCreate() {
        Context context = getContext();
        if (context == null) {
            return false;
        }
        String queryAuthority = queryAuthority(context);
        if (queryAuthority == null) {
            return false;
        }
        if (gUri == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("content://");
            stringBuilder.append(queryAuthority);
            gUri = Uri.parse(stringBuilder.toString());
        }
        return true;
    }

    protected static String getProcessNameByPID(Context context, int i) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null) {
            for (RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == i) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        return "";
    }

    @Nullable
    public Bundle call(@NonNull String str, @Nullable String str2, @Nullable Bundle bundle) {
        return (str.equals(FUNCTION_NAME) == null || bundle == null) ? null : mmkvFromAshmemID(str2, bundle.getInt(KEY_SIZE), bundle.getInt(KEY_MODE), bundle.getString(KEY_CRYPT));
    }

    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        throw new UnsupportedOperationException("Not implement in MMKV");
    }

    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        throw new UnsupportedOperationException("Not implement in MMKV");
    }

    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        throw new UnsupportedOperationException("Not implement in MMKV");
    }

    @Nullable
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        throw new UnsupportedOperationException("Not implement in MMKV");
    }
}
