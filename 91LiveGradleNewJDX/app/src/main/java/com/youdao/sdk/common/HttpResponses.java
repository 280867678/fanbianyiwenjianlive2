package com.youdao.sdk.common;

import com.bumptech.glide.load.Key;

/* loaded from: classes3.dex */
public final class HttpResponses {
    public static String asResponseString(DownloadResponse downloadResponse) {
        if (downloadResponse == null) {
            return null;
        }
        try {
            return new String(downloadResponse.getByteArray(), Key.STRING_CHARSET_NAME);
        } catch (Exception unused) {
            return null;
        }
    }
}
