package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* loaded from: classes3.dex */
public class oO0000Oo implements oO000O0 {
    @NonNull
    public final HttpURLConnection OooO0Oo;

    public oO0000Oo(@NonNull HttpURLConnection httpURLConnection) {
        this.OooO0Oo = httpURLConnection;
    }

    @Override // com.google.android.exoplayer2.util.oO000O0
    @NonNull
    public InputStream OooO() throws IOException {
        return this.OooO0Oo.getInputStream();
    }

    public final String OooO00o(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                    sb.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
            }
        }
        return sb.toString();
    }

    @Override // com.google.android.exoplayer2.util.oO000O0
    @Nullable
    public String OooO0o() {
        return this.OooO0Oo.getContentType();
    }

    @Override // com.google.android.exoplayer2.util.oO000O0
    @Nullable
    public String OooO0oO() {
        try {
            if (OooOO0O()) {
                return null;
            }
            return "Unable to fetch " + this.OooO0Oo.getURL() + ". Failed with " + this.OooO0Oo.getResponseCode() + "\n" + OooO00o(this.OooO0Oo);
        } catch (IOException e) {
            oO0OO0O.OooO0Oo("get error failed ", e);
            return e.getMessage();
        }
    }

    @Override // com.google.android.exoplayer2.util.oO000O0
    public boolean OooOO0O() {
        try {
            return this.OooO0Oo.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.OooO0Oo.disconnect();
    }
}
