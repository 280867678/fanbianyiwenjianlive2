package tencent.p240h;

import android.content.Context;
import android.content.Intent;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import tencent.p179f0.ContextCompat;
import tencent.p240h.ActivityResultContract;
import tencent.p643u.ArrayMap;

/* renamed from: tencent.h.b */
/* loaded from: classes.dex */
public final class ActivityResultContracts extends ActivityResultContract<String[], Map<String, Boolean>> {
    @Override // tencent.p240h.ActivityResultContract
    /* renamed from: a */
    public Intent mo1023a(Context context, String[] strArr) {
        return new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
    }

    @Override // tencent.p240h.ActivityResultContract
    /* renamed from: b */
    public ActivityResultContract.C2217a<Map<String, Boolean>> mo8385b(Context context, String[] strArr) {
        String[] strArr2 = strArr;
        if (strArr2 == null || strArr2.length == 0) {
            return new ActivityResultContract.C2217a<>(Collections.emptyMap());
        }
        ArrayMap aVar = new ArrayMap();
        boolean z = true;
        for (String str : strArr2) {
            boolean z2 = ContextCompat.m8849a(context, str) == 0;
            aVar.put(str, Boolean.valueOf(z2));
            if (!z2) {
                z = false;
            }
        }
        if (z) {
            return new ActivityResultContract.C2217a<>(aVar);
        }
        return null;
    }

    @Override // tencent.p240h.ActivityResultContract
    /* renamed from: c */
    public Map<String, Boolean> mo1022c(int i, Intent intent) {
        if (i != -1) {
            return Collections.emptyMap();
        }
        if (intent == null) {
            return Collections.emptyMap();
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return Collections.emptyMap();
        }
        HashMap hashMap = new HashMap();
        int length = stringArrayExtra.length;
        for (int i2 = 0; i2 < length; i2++) {
            hashMap.put(stringArrayExtra[i2], Boolean.valueOf(intArrayExtra[i2] == 0));
        }
        return hashMap;
    }
}
