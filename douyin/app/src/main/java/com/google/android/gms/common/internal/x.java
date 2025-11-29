package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

@KeepForSdk
/* loaded from: classes.dex */
public class x {

    /* renamed from: b  reason: collision with root package name */
    private static final n f6040b = new n("LibraryVersion", "");

    /* renamed from: c  reason: collision with root package name */
    private static x f6041c = new x();

    /* renamed from: a  reason: collision with root package name */
    private ConcurrentHashMap<String, String> f6042a = new ConcurrentHashMap<>();

    @VisibleForTesting
    protected x() {
    }

    @KeepForSdk
    public static x a() {
        return f6041c;
    }

    @KeepForSdk
    public String a(@NonNull String str) {
        a0.a(str, (Object) "Please provide a valid libraryName");
        if (this.f6042a.containsKey(str)) {
            return this.f6042a.get(str);
        }
        Properties properties = new Properties();
        String str2 = null;
        try {
            InputStream resourceAsStream = x.class.getResourceAsStream(String.format("/%s.properties", str));
            if (resourceAsStream != null) {
                properties.load(resourceAsStream);
                str2 = properties.getProperty("version", null);
                n nVar = f6040b;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12 + String.valueOf(str2).length());
                sb.append(str);
                sb.append(" version is ");
                sb.append(str2);
                nVar.e("LibraryVersion", sb.toString());
            } else {
                n nVar2 = f6040b;
                String valueOf = String.valueOf(str);
                nVar2.b("LibraryVersion", valueOf.length() != 0 ? "Failed to get app version for libraryName: ".concat(valueOf) : new String("Failed to get app version for libraryName: "));
            }
        } catch (IOException e) {
            n nVar3 = f6040b;
            String valueOf2 = String.valueOf(str);
            nVar3.b("LibraryVersion", valueOf2.length() != 0 ? "Failed to get app version for libraryName: ".concat(valueOf2) : new String("Failed to get app version for libraryName: "), e);
        }
        if (str2 == null) {
            f6040b.a("LibraryVersion", ".properties file is dropped during release process. Failure to read app version isexpected druing Google internal testing where locally-built libraries are used");
            str2 = "UNKNOWN";
        }
        this.f6042a.put(str, str2);
        return str2;
    }
}
