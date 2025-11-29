package com.kwad.components.ad.a;

import android.content.Context;
import android.graphics.Rect;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;

/* loaded from: classes6.dex */
public interface h extends com.kwad.sdk.components.a {
    void a(Context context, String str, boolean z, Rect rect);

    void a(KsScene ksScene, KsLoadManager.SplashScreenAdListener splashScreenAdListener);
}
