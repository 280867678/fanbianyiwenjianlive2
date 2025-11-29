package com.p262mh.webappStart.util.p272f;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.util.Log;
import java.io.File;

/* renamed from: com.mh.webappStart.util.f.b */
/* loaded from: classes4.dex */
public class C8247b {
    /* renamed from: a */
    public static C8246a m43344a(Context context, String str) {
        Log.e("czxx", "getVideoInfo: " + str);
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(str);
        String extractMetadata = mediaMetadataRetriever.extractMetadata(19);
        String extractMetadata2 = mediaMetadataRetriever.extractMetadata(18);
        String extractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
        C8246a aVar = new C8246a();
        aVar.m43351a((int) (Float.parseFloat(extractMetadata3) / 1000.0f));
        aVar.m43346c(Integer.parseInt(extractMetadata2));
        aVar.m43348b(Integer.parseInt(extractMetadata));
        aVar.m43350a(new File(str).length());
        mediaMetadataRetriever.release();
        return aVar;
    }
}
