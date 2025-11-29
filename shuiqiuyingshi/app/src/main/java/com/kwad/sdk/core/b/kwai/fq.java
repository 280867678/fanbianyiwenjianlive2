package com.kwad.sdk.core.b.kwai;

import com.kwad.sdk.core.response.model.PhotoInfo;
import com.yaoxiaowen.download.config.InnerConstant;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class fq implements com.kwad.sdk.core.d<PhotoInfo.VideoInfo> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    private static void a2(PhotoInfo.VideoInfo videoInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        videoInfo.videoUrl = jSONObject.optString("videoUrl");
        if (jSONObject.opt("videoUrl") == JSONObject.NULL) {
            videoInfo.videoUrl = "";
        }
        videoInfo.manifest = jSONObject.optString("manifest");
        if (jSONObject.opt("manifest") == JSONObject.NULL) {
            videoInfo.manifest = "";
        }
        videoInfo.firstFrame = jSONObject.optString("firstFrame");
        if (jSONObject.opt("firstFrame") == JSONObject.NULL) {
            videoInfo.firstFrame = "";
        }
        videoInfo.duration = jSONObject.optLong("duration");
        videoInfo.size = jSONObject.optInt(InnerConstant.Db.size);
        videoInfo.width = jSONObject.optInt("width");
        videoInfo.height = jSONObject.optInt("height");
        videoInfo.leftRatio = jSONObject.optDouble("leftRatio");
        videoInfo.topRatio = jSONObject.optDouble("topRatio");
        videoInfo.widthRatio = jSONObject.optDouble("widthRatio", new Double("1.0f").doubleValue());
        videoInfo.heightRatio = jSONObject.optDouble("heightRatio", new Double("1.0f").doubleValue());
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    private static JSONObject b2(PhotoInfo.VideoInfo videoInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        com.kwad.sdk.utils.r.a(jSONObject, "videoUrl", videoInfo.videoUrl);
        com.kwad.sdk.utils.r.a(jSONObject, "manifest", videoInfo.manifest);
        com.kwad.sdk.utils.r.a(jSONObject, "firstFrame", videoInfo.firstFrame);
        com.kwad.sdk.utils.r.a(jSONObject, "duration", videoInfo.duration);
        com.kwad.sdk.utils.r.a(jSONObject, InnerConstant.Db.size, videoInfo.size);
        com.kwad.sdk.utils.r.a(jSONObject, "width", videoInfo.width);
        com.kwad.sdk.utils.r.a(jSONObject, "height", videoInfo.height);
        com.kwad.sdk.utils.r.a(jSONObject, "leftRatio", videoInfo.leftRatio);
        com.kwad.sdk.utils.r.a(jSONObject, "topRatio", videoInfo.topRatio);
        com.kwad.sdk.utils.r.a(jSONObject, "widthRatio", videoInfo.widthRatio);
        com.kwad.sdk.utils.r.a(jSONObject, "heightRatio", videoInfo.heightRatio);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(PhotoInfo.VideoInfo videoInfo, JSONObject jSONObject) {
        a2(videoInfo, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(PhotoInfo.VideoInfo videoInfo, JSONObject jSONObject) {
        return b2(videoInfo, jSONObject);
    }
}
