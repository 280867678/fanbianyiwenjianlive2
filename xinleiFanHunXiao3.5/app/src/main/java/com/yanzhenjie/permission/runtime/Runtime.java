package com.yanzhenjie.permission.runtime;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;
import com.yanzhenjie.permission.runtime.option.RuntimeOption;
import com.yanzhenjie.permission.runtime.setting.AllRequest;
import com.yanzhenjie.permission.runtime.setting.SettingRequest;
import com.yanzhenjie.permission.source.Source;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes10.dex */
public class Runtime implements RuntimeOption {
    private static final String ADD_VOICEMAIL_MANIFEST = "android.permission.ADD_VOICEMAIL";
    private static final PermissionRequestFactory FACTORY;
    private static List<String> sAppPermissions;
    private Source mSource;

    /* loaded from: classes10.dex */
    public interface PermissionRequestFactory {
        PermissionRequest create(Source source);
    }

    static {
        if (Build.VERSION.SDK_INT >= 23) {
            FACTORY = new MRequestFactory();
        } else {
            FACTORY = new LRequestFactory();
        }
    }

    public Runtime(Source source) {
        this.mSource = source;
    }

    @Override // com.yanzhenjie.permission.runtime.option.RuntimeOption
    public PermissionRequest permission(@NonNull String... strArr) {
        checkPermissions(strArr);
        return FACTORY.create(this.mSource).permission(strArr);
    }

    @Override // com.yanzhenjie.permission.runtime.option.RuntimeOption
    public PermissionRequest permission(@NonNull String[]... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String[] strArr2 : strArr) {
            checkPermissions(strArr2);
            arrayList.addAll(Arrays.asList(strArr2));
        }
        return permission((String[]) arrayList.toArray(new String[0]));
    }

    @Override // com.yanzhenjie.permission.runtime.option.RuntimeOption
    public SettingRequest setting() {
        return new AllRequest(this.mSource);
    }

    private void checkPermissions(String... strArr) {
        if (sAppPermissions == null) {
            sAppPermissions = new ArrayList(getManifestPermissions(this.mSource.getContext()));
            if (sAppPermissions.contains(ADD_VOICEMAIL_MANIFEST)) {
                sAppPermissions.add(Permission.ADD_VOICEMAIL);
            }
        }
        if (strArr.length != 0) {
            for (String str : strArr) {
                if (!sAppPermissions.contains(str)) {
                    throw new IllegalStateException(String.format("The permission %1$s is not registered in manifest.xml", str));
                }
            }
            return;
        }
        throw new IllegalArgumentException("Please enter at least one permission.");
    }

    public static List<String> getManifestPermissions(Context context) {
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr != null && strArr.length != 0) {
                return Arrays.asList(strArr);
            }
            throw new IllegalStateException("You did not register any permissions in the manifest.xml.");
        } catch (PackageManager.NameNotFoundException unused) {
            throw new AssertionError("Package name cannot be found.");
        }
    }
}
