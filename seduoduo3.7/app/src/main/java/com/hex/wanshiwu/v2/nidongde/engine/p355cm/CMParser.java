package com.hex.wanshiwu.v2.nidongde.engine.p355cm;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.hex.wanshiwu.v2.nidongde.bale.util.BLUtil;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.cm.CMParser */
/* loaded from: classes2.dex */
public class CMParser implements IVideoParser {

    /* renamed from: a */
    public String f29599a = CMService.class.getName();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        String str3;
        VideoDetails videoDetails = new VideoDetails();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.has("rescont")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("rescont");
                Video video = new Video();
                video.m31572d(this.f29599a);
                String str4 = "";
                video.m31573c(jSONObject2.has(VUserManagerService.ATTR_ID) ? jSONObject2.getString(VUserManagerService.ATTR_ID) : str4);
                video.m31571e(jSONObject2.has(NiDongDeListActivity.TITLE) ? jSONObject2.getString(NiDongDeListActivity.TITLE) : str4);
                video.m31570f(jSONObject2.has("videopath") ? jSONObject2.getString("videopath") : str4);
                if (jSONObject2.has("labls")) {
                    try {
                        str3 = jSONObject2.getJSONArray("labls").getJSONObject(0).getString(VUserManagerService.TAG_NAME);
                    } catch (Exception unused) {
                        str3 = str4;
                    }
                    video.m31574b(str3);
                }
                if (jSONObject2.has("introduction")) {
                    str4 = jSONObject2.getString("introduction");
                }
                videoDetails.m31567a(str4);
                videoDetails.m31568a(video);
            }
            videoDetails.m31566a(true);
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
        ArrayList arrayList = new ArrayList();
        try {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                if (jSONObject.has("rescont")) {
                    JSONArray jSONArray = jSONObject.getJSONObject("rescont").getJSONArray("data");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        Video video = new Video();
                        video.m31572d(this.f29599a);
                        String str3 = "";
                        video.m31573c(jSONObject2.has(VUserManagerService.ATTR_ID) ? jSONObject2.getString(VUserManagerService.ATTR_ID) : str3);
                        video.m31571e(jSONObject2.has(NiDongDeListActivity.TITLE) ? jSONObject2.getString(NiDongDeListActivity.TITLE) : str3);
                        if (jSONObject2.has("coverbase64")) {
                            str3 = jSONObject2.getJSONObject("coverbase64").getString("url");
                        }
                        video.m31576a(BLUtil.f29521a.m13963a(str3));
                        video.m31572d(this.f29599a);
                        arrayList.add(video);
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            videoHome.m31563a(arrayList);
            videoHome.m31562a(true);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return videoHome;
    }
}
