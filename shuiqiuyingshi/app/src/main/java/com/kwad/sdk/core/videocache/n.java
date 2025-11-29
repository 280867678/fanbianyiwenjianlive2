package com.kwad.sdk.core.videocache;

import android.content.Context;
import com.kwad.sdk.utils.ap;
import java.io.File;

/* loaded from: classes6.dex */
public final class n {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static File a(Context context) {
        return new File(ap.b(context), "video-cache");
    }
}
