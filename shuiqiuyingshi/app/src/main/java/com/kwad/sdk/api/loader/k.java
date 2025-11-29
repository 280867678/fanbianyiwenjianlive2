package com.kwad.sdk.api.loader;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.kwad.sdk.api.core.IKsAdSDK;
import java.io.File;

/* loaded from: classes6.dex */
public final class k {

    /* renamed from: a */
    Resources f3082a;

    /* renamed from: b */
    ClassLoader f3083b;
    IKsAdSDK c;
    private final String d;
    private final String e;
    private final String f;

    private k(String str, String str2, String str3) {
        this.d = str;
        this.e = str2;
        this.f = str3;
    }

    public static synchronized k a(Context context, String str) {
        k a2;
        synchronized (k.class) {
            try {
                a2 = a(context, h.c(context, str), h.d(context, str), h.e(context, str));
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        return a2;
    }

    public static k a(Context context, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (!file.exists() || !file.isFile()) {
                throw new RuntimeException("mApk not a file");
            }
            k kVar = new k(str, str2, str3);
            kVar.a(context);
            return kVar;
        }
        throw new RuntimeException("mApk is null");
    }

    private void a() {
        if (!TextUtils.isEmpty(this.d)) {
            File file = new File(this.d);
            if (file.isFile() && file.exists()) {
                return;
            }
            throw new RuntimeException("mApk not a file");
        }
        throw new RuntimeException("mApk is null");
    }

    private void a(Context context) {
        a();
        Resources a2 = p.a(context, context.getResources(), this.d);
        ClassLoader a3 = e.a(context, this.d, this.e, this.f);
        IKsAdSDK a4 = Loader.a(a3);
        this.f3082a = a2;
        this.f3083b = a3;
        this.c = a4;
        int sDKType = a4.getSDKType();
        if (sDKType == 1) {
            return;
        }
        throw new RuntimeException("sdkType error apiType: 1 , sdkType:".concat(String.valueOf(sDKType)));
    }

    public final String toString() {
        return "ExternalPackage{mApk='" + this.d + "', mDexDir='" + this.e + "', mNativeLibDir='" + this.f + "', mResource=" + this.f3082a + ", mClassLoader=" + this.f3083b + ", mKsSdk=" + this.c + '}';
    }
}
