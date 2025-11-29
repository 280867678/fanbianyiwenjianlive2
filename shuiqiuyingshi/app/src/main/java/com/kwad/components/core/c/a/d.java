package com.kwad.components.core.c.a;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.j;

/* loaded from: classes6.dex */
public final class d {
    public static boolean a(Context context, AdTemplate adTemplate) {
        AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
        if (!com.kwad.sdk.core.response.a.a.i(i) && !TextUtils.isEmpty(j.a(context, "com.tencent.mm"))) {
            Cursor cursor = null;
            try {
                cursor = context.getContentResolver().query(Uri.parse("content://com.tencent.mm.sdk.comm.provider/launchWXMiniprogram"), null, null, new String[]{i.adConversionInfo.smallAppJumpInfo.mediaSmallAppId, i.adConversionInfo.smallAppJumpInfo.originId, i.adConversionInfo.smallAppJumpInfo.smallAppJumpUrl, "0", ""}, null);
                if (cursor != null) {
                    com.kwad.sdk.crash.utils.b.a(cursor);
                }
                return true;
            } catch (Exception unused) {
                return false;
            } finally {
                com.kwad.sdk.crash.utils.b.a(cursor);
            }
        }
        return false;
    }
}
