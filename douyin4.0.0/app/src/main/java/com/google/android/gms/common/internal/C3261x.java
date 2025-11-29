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
public class C3261x {

    /* renamed from: a */
    private static final C3240n f21617a = new C3240n("LibraryVersion", "");

    /* renamed from: b */
    private static C3261x f21618b = new C3261x();

    /* renamed from: c */
    private ConcurrentHashMap<String, String> f21619c = new ConcurrentHashMap<>();

    @KeepForSdk
    /* renamed from: a */
    public static C3261x m21264a() {
        return f21618b;
    }

    @VisibleForTesting
    protected C3261x() {
    }

    @KeepForSdk
    /* renamed from: a */
    public String m21263a(@NonNull String str) {
        C3156aa.m21632a(str, (Object) "Please provide a valid libraryName");
        if (this.f21619c.containsKey(str)) {
            return this.f21619c.get(str);
        }
        Properties properties = new Properties();
        String str2 = null;
        try {
            InputStream resourceAsStream = C3261x.class.getResourceAsStream(String.format("/%s.properties", str));
            if (resourceAsStream != null) {
                properties.load(resourceAsStream);
                str2 = properties.getProperty("version", null);
                C3240n nVar = f21617a;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12 + String.valueOf(str2).length());
                sb.append(str);
                sb.append(" version is ");
                sb.append(str2);
                nVar.m21436b("LibraryVersion", sb.toString());
            } else {
                C3240n nVar2 = f21617a;
                String valueOf = String.valueOf(str);
                nVar2.m21429e("LibraryVersion", valueOf.length() != 0 ? "Failed to get app version for libraryName: ".concat(valueOf) : new String("Failed to get app version for libraryName: "));
            }
        } catch (IOException e) {
            C3240n nVar3 = f21617a;
            String valueOf2 = String.valueOf(str);
            nVar3.m21428e("LibraryVersion", valueOf2.length() != 0 ? "Failed to get app version for libraryName: ".concat(valueOf2) : new String("Failed to get app version for libraryName: "), e);
        }
        if (str2 == null) {
            str2 = "UNKNOWN";
            f21617a.m21440a("LibraryVersion", ".properties file is dropped during release process. Failure to read app version isexpected druing Google internal testing where locally-built libraries are used");
        }
        this.f21619c.put(str, str2);
        return str2;
    }
}
