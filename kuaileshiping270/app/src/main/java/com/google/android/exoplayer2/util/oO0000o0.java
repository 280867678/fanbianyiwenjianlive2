package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes3.dex */
public class oO0000o0 implements oO0Ooooo {
    @Override // com.google.android.exoplayer2.util.oO0Ooooo
    @NonNull
    public oO000O0 OooO00o(@NonNull String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new oO0000Oo(httpURLConnection);
    }
}
