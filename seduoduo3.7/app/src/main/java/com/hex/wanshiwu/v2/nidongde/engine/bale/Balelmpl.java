package com.hex.wanshiwu.v2.nidongde.engine.bale;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.core.glide.p346bl.BLImageUtil;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.engine.bale.model.detail.BaleDetailResponse;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.bale.Balelmpl */
/* loaded from: classes2.dex */
public class Balelmpl implements IVideoParser {

    /* renamed from: a */
    public String f29594a = BaleService.class.getName();

    /* renamed from: b */
    public Gson f29595b = new Gson();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        BaleDetailResponse baleDetailResponse = (BaleDetailResponse) this.f29595b.m15432a(str2, (Class<Object>) BaleDetailResponse.class);
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f29594a);
        video.m31573c(String.valueOf(baleDetailResponse.getResult().getId()));
        video.m31571e(baleDetailResponse.getResult().getTitle());
        video.m31570f(baleDetailResponse.getResult().getUrl());
        String b = RandomKeywords.m14654b();
        if (!baleDetailResponse.getResult().getTag().isEmpty()) {
            b = baleDetailResponse.getResult().getTag().split(",")[0];
        }
        video.m31574b(b);
        videoDetails.m31568a(video);
        videoDetails.m31566a(true);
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
                if (jSONObject.has("result")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("result");
                    if (jSONObject2.has("data")) {
                        JSONArray jSONArray = jSONObject2.getJSONArray("data");
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                            Video video = new Video();
                            video.m31572d(this.f29594a);
                            video.m31573c(jSONObject3.has(VUserManagerService.ATTR_ID) ? jSONObject3.getString(VUserManagerService.ATTR_ID) : "");
                            video.m31571e(jSONObject3.has(NiDongDeListActivity.TITLE) ? jSONObject3.getString(NiDongDeListActivity.TITLE) : "");
                            video.m31576a(BLImageUtil.m14592a(jSONObject3.has("coverbase64") ? jSONObject3.getJSONObject("coverbase64").getString("url") : ""));
                            video.m31570f("");
                            video.m31572d(this.f29594a);
                            arrayList.add(video);
                        }
                    }
                    videoHome.m31563a(arrayList);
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
