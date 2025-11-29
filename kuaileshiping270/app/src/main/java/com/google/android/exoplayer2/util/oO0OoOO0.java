package com.google.android.exoplayer2.util;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

/* loaded from: classes3.dex */
public class oO0OoOO0 {
    @NonNull
    public final oO0o0o OooO00o;
    @NonNull
    public final oO0Ooooo OooO0O0;

    public oO0OoOO0(@NonNull oO0o0o oo0o0o, @NonNull oO0Ooooo oo0ooooo) {
        this.OooO00o = oo0o0o;
        this.OooO0O0 = oo0ooooo;
    }

    @Nullable
    @WorkerThread
    public final o000O0O0 OooO00o(@NonNull String str, @Nullable String str2) {
        Pair<oO000, InputStream> OooO00o;
        o00O000<o000O0O0> o00o000;
        if (str2 == null || (OooO00o = this.OooO00o.OooO00o(str)) == null) {
            return null;
        }
        oO000 oo000 = (oO000) OooO00o.first;
        InputStream inputStream = (InputStream) OooO00o.second;
        if (oo000 == oO000.ZIP) {
            o00o000 = o000O.OooOOoo(new ZipInputStream(inputStream), str);
        } else {
            o00o000 = o000O.OooO(inputStream, str);
        }
        if (o00o000.OooO0O0() != null) {
            return o00o000.OooO0O0();
        }
        return null;
    }

    @NonNull
    @WorkerThread
    public final o00O000<o000O0O0> OooO0O0(@NonNull String str, @Nullable String str2) {
        oO0OO0O.OooO00o("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                oO000O0 OooO00o = this.OooO0O0.OooO00o(str);
                if (OooO00o.OooOO0O()) {
                    o00O000<o000O0O0> OooO0Oo = OooO0Oo(str, OooO00o.OooO(), OooO00o.OooO0o(), str2);
                    StringBuilder sb = new StringBuilder();
                    sb.append("Completed fetch from network. Success: ");
                    sb.append(OooO0Oo.OooO0O0() != null);
                    oO0OO0O.OooO00o(sb.toString());
                    if (OooO00o != null) {
                        try {
                            OooO00o.close();
                        } catch (IOException e) {
                            oO0OO0O.OooO0Oo("LottieFetchResult close failed ", e);
                        }
                    }
                    return OooO0Oo;
                }
                o00O000<o000O0O0> o00o000 = new o00O000<>(new IllegalArgumentException(OooO00o.OooO0oO()));
                if (OooO00o != null) {
                    try {
                        OooO00o.close();
                    } catch (IOException e2) {
                        oO0OO0O.OooO0Oo("LottieFetchResult close failed ", e2);
                    }
                }
                return o00o000;
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e3) {
                        oO0OO0O.OooO0Oo("LottieFetchResult close failed ", e3);
                    }
                }
                throw th;
            }
        } catch (Exception e4) {
            o00O000<o000O0O0> o00o0002 = new o00O000<>(e4);
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException e5) {
                    oO0OO0O.OooO0Oo("LottieFetchResult close failed ", e5);
                }
            }
            return o00o0002;
        }
    }

    @NonNull
    @WorkerThread
    public o00O000<o000O0O0> OooO0OO(@NonNull String str, @Nullable String str2) {
        o000O0O0 OooO00o = OooO00o(str, str2);
        if (OooO00o != null) {
            return new o00O000<>(OooO00o);
        }
        oO0OO0O.OooO00o("Animation for " + str + " not found in cache. Fetching from network.");
        return OooO0O0(str, str2);
    }

    @NonNull
    public final o00O000<o000O0O0> OooO0Oo(@NonNull String str, @NonNull InputStream inputStream, @Nullable String str2, @Nullable String str3) throws IOException {
        oO000 oo000;
        o00O000<o000O0O0> o00o000;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str.split("\\?")[0].endsWith(".lottie")) {
            oO0OO0O.OooO00o("Handling zip response.");
            oo000 = oO000.ZIP;
            o00o000 = OooO0o(str, inputStream, str3);
        } else {
            oO0OO0O.OooO00o("Received json response.");
            oo000 = oO000.JSON;
            o00o000 = OooO0o0(str, inputStream, str3);
        }
        if (!(str3 == null || o00o000.OooO0O0() == null)) {
            this.OooO00o.OooO0o0(str, oo000);
        }
        return o00o000;
    }

    @NonNull
    public final o00O000<o000O0O0> OooO0o(@NonNull String str, @NonNull InputStream inputStream, @Nullable String str2) throws IOException {
        if (str2 == null) {
            return o000O.OooOOoo(new ZipInputStream(inputStream), null);
        }
        return o000O.OooOOoo(new ZipInputStream(new FileInputStream(this.OooO00o.OooO0o(str, inputStream, oO000.ZIP))), str);
    }

    @NonNull
    public final o00O000<o000O0O0> OooO0o0(@NonNull String str, @NonNull InputStream inputStream, @Nullable String str2) throws IOException {
        if (str2 == null) {
            return o000O.OooO(inputStream, null);
        }
        return o000O.OooO(new FileInputStream(this.OooO00o.OooO0o(str, inputStream, oO000.JSON).getAbsolutePath()), str);
    }
}
