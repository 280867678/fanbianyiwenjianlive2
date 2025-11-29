package com.coloros.ocs.mediaunit;

import android.content.Context;

/* loaded from: classes7.dex */
public class MediaUnit {
    public static MediaUnitClient getMediaClient(Context context) {
        return MediaUnitClient.initialize(context);
    }
}
