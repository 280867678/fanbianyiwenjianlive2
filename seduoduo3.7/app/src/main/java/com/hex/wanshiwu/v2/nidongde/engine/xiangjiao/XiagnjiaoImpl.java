package com.hex.wanshiwu.v2.nidongde.engine.xiangjiao;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.fanchen.imovie.entity.face.IVideo;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.xiangjiao.XiagnjiaoImpl */
/* loaded from: classes2.dex */
public class XiagnjiaoImpl implements IVideoParser {

    /* renamed from: a */
    public static String f29678a = "xxx_api_auth=6164316364363466393264323530663566373636303730346632666236643663";

    /* renamed from: b */
    public String f29679b = XiangjiaoService.class.getName();

    /* renamed from: c */
    public String f29680c = "";

    /* renamed from: a */
    public final void m13747a(JSONObject jSONObject, VideoHome videoHome, String str) {
        try {
            List<IVideo> arrayList = new ArrayList<>();
            JSONArray jSONArray = jSONObject.getJSONArray("vodrows");
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                Video video = new Video();
                video.m31572d(this.f29679b);
                video.m31573c(jSONObject2.getString("vodid"));
                video.m31576a(jSONObject2.getString("coverpic"));
                if (jSONObject2.has("play_url") && !jSONObject2.getString("play_url").equals("") && (!jSONObject2.has("isvip") || !jSONObject2.getString("isvip").equals("1"))) {
                    video.m31573c(jSONObject2.has("play_url") ? jSONObject2.getString("play_url") : "");
                    video.m31570f(this.f29680c + jSONObject2.getString("play_url"));
                    video.m31571e(jSONObject2.getString(NiDongDeListActivity.TITLE));
                    video.m31574b(RandomKeywords.m14654b());
                    video.m31572d(this.f29679b);
                    arrayList.add(video);
                }
            }
            videoHome.m31563a(arrayList);
            videoHome.m31562a(true);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        String str3 = "";
        VideoDetails videoDetails = new VideoDetails();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.has("data")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                Video video = new Video();
                video.m31572d(XiangjiaoService.class.getName());
                video.m31571e(str3);
                if (jSONObject2.has("httpurl")) {
                    video.m31570f(jSONObject2.has("httpurl") ? jSONObject2.getString("httpurl") : str3);
                }
                if (jSONObject2.has("httpurl_preview")) {
                    if (jSONObject2.has("httpurl_preview")) {
                        str3 = jSONObject2.getString("httpurl_preview");
                    }
                    video.m31570f(str3);
                }
                videoDetails.m31568a(video);
            }
            if (jSONObject.has("retcode")) {
                if (jSONObject.getInt("retcode") == 0 || jSONObject.getInt("retcode") == 3) {
                    videoDetails.m31566a(true);
                } else {
                    videoDetails.m31566a(false);
                }
            }
        } catch (Exception e) {
            videoDetails.m31566a(false);
            e.printStackTrace();
        }
        return videoDetails;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome search(Retrofit retrofit, String str, String str2) {
        VideoHome videoHome = new VideoHome();
        try {
            this.f29680c = str;
            try {
                JSONObject jSONObject = new JSONObject(str2);
                if (jSONObject.has("data")) {
                    m13747a(jSONObject.getJSONObject("data"), videoHome, str);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            videoHome.m31562a(true);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return videoHome;
    }
}
