package com.google.android.exoplayer2.util;

import android.media.MediaDescription;
import android.net.Uri;
import androidx.annotation.RequiresApi;

@RequiresApi(23)
/* loaded from: classes3.dex */
public class OooOOOO {

    /* loaded from: classes3.dex */
    public static class OooO00o {
        public static void OooO00o(Object obj, Uri uri) {
            ((MediaDescription.Builder) obj).setMediaUri(uri);
        }
    }

    public static Uri OooO00o(Object obj) {
        return ((MediaDescription) obj).getMediaUri();
    }
}
