package com.google.android.exoplayer2.util;

import android.net.Uri;
import androidx.annotation.Nullable;

/* renamed from: com.google.android.exoplayer2.util.wm */
/* loaded from: classes6.dex */
public final /* synthetic */ class ContentMetadata {
    public static long OooO00o(com.google.android.exoplayer2.upstream.cache.ContentMetadata contentMetadata) {
        return contentMetadata.get(com.google.android.exoplayer2.upstream.cache.ContentMetadata.KEY_CONTENT_LENGTH, -1L);
    }

    @Nullable
    public static Uri OooO0O0(com.google.android.exoplayer2.upstream.cache.ContentMetadata contentMetadata) {
        String str = contentMetadata.get(com.google.android.exoplayer2.upstream.cache.ContentMetadata.KEY_REDIRECTED_URI, (String) null);
        if (str == null) {
            return null;
        }
        return Uri.parse(str);
    }
}
