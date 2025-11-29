package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

@KeepForSdk
/* renamed from: com.google.android.gms.common.internal.x */
/* loaded from: classes.dex */
public class C2898x {

    /* renamed from: a */
    private static final C2877n f19591a = new C2877n("LibraryVersion", "");

    /* renamed from: b */
    private static C2898x f19592b = new C2898x();

    /* renamed from: c */
    private ConcurrentHashMap<String, String> f19593c = new ConcurrentHashMap<>();

    @KeepForSdk
    /* renamed from: a */
    public static C2898x m18679a() {
        return f19592b;
    }

    @VisibleForTesting
    protected C2898x() {
    }

    @KeepForSdk
    /* renamed from: a */
    public String m18678a(@NonNull String str) {
        C2793aa.m19047a(str, (Object) "Please provide a valid libraryName");
        if (this.f19593c.containsKey(str)) {
            return this.f19593c.get(str);
        }
        Properties properties = new Properties();
        String str2 = null;
        try {
            InputStream resourceAsStream = C2898x.class.getResourceAsStream(String.format("/%s.properties", str));
            if (resourceAsStream != null) {
                properties.load(resourceAsStream);
                str2 = properties.getProperty("version", null);
                C2877n nVar = f19591a;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12 + String.valueOf(str2).length());
                sb.append(str);
                sb.append(" version is ");
                sb.append(str2);
                nVar.m18851b("LibraryVersion", sb.toString());
            } else {
                C2877n nVar2 = f19591a;
                String valueOf = String.valueOf(str);
                nVar2.m18844e("LibraryVersion", valueOf.length() != 0 ? "Failed to get app version for libraryName: ".concat(valueOf) : new String("Failed to get app version for libraryName: "));
            }
        } catch (IOException e) {
            C2877n nVar3 = f19591a;
            String valueOf2 = String.valueOf(str);
            nVar3.m18843e("LibraryVersion", valueOf2.length() != 0 ? "Failed to get app version for libraryName: ".concat(valueOf2) : new String("Failed to get app version for libraryName: "), e);
        }
        if (str2 == null) {
            str2 = "UNKNOWN";
            f19591a.m18855a("LibraryVersion", ".properties file is dropped during release process. Failure to read app version isexpected druing Google internal testing where locally-built libraries are used");
        }
        this.f19593c.put(str, str2);
        return str2;
    }
}
