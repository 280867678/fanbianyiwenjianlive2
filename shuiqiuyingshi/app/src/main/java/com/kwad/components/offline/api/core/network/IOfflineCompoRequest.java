package com.kwad.components.offline.api.core.network;

import com.kwad.sdk.api.KsScene;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public interface IOfflineCompoRequest {
    boolean encryptDisable();

    JSONObject getBody();

    Map<String, String> getBodyMap();

    Map<String, String> getHeader();

    String getRequestHost();

    KsScene getScene();

    String getUrl();
}
