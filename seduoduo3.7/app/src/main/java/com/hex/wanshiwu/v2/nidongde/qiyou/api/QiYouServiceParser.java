package com.hex.wanshiwu.v2.nidongde.qiyou.api;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.nidongde.engine.AbstractIVideoParserWrapper;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSResponseUtil;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouDetailResponse;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouPlayUrl;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouVideo;
import com.hex.wanshiwu.v2.nidongde.qiyou.event.QiYouUserExpiredEvent;
import com.hex.wanshiwu.util.GsonUtil;
import java.lang.reflect.Type;
import java.util.ArrayList;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.api.QiYouServiceParser */
/* loaded from: classes2.dex */
public class QiYouServiceParser extends AbstractIVideoParserWrapper {

    /* renamed from: a */
    public String f31132a = QiYouService.class.getName();

    /* renamed from: b */
    public Gson f31133b = new Gson();

    /* renamed from: c */
    public Type f31134c = new TypeToken<KSResponse<QiYouPlayUrl>>() { // from class: com.hex.wanshiwu.v2.nidongde.qiyou.api.QiYouServiceParser.1
    }.getType();

    /* renamed from: d */
    public Type f31135d = new TypeToken<KSResponse<QiYouDetailResponse>>() { // from class: com.hex.wanshiwu.v2.nidongde.qiyou.api.QiYouServiceParser.2
    }.getType();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper
    /* renamed from: a */
    public Object mo10541a(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper, com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        try {
            str2 = KSResponseUtil.m12792a(new JSONObject(str2).getString("data"), "e79465cfbb39cjdusihcuekd3b066a6e");
        } catch (Exception unused) {
        }
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f31132a);
        video.m31573c("");
        video.m31571e("");
        String playUrl = ((QiYouPlayUrl) ((KSResponse) this.f31133b.m15431a(str2, this.f31134c)).getData()).getPlayUrl();
        EventBus.m420a().m418a(new QiYouUserExpiredEvent());
        video.m31570f(playUrl);
        video.m31574b("");
        videoDetails.m31568a(video);
        videoDetails.m31566a(!playUrl.isEmpty());
        return videoDetails;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper, com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper, com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome search(Retrofit retrofit, String str, String str2) {
        try {
            VideoHome videoHome = new VideoHome();
            ArrayList arrayList = new ArrayList();
            for (QiYouVideo qiYouVideo : ((QiYouDetailResponse) ((KSResponse) GsonUtil.m14694a(KSResponseUtil.m12792a(new JSONObject(str2).getString("data"), "e79465cfbb39cjdusihcuekd3b066a6e"), this.f31135d)).getData()).getAv_list()) {
                if (qiYouVideo.getCanPlay()) {
                    Video video = new Video();
                    video.m31572d(this.f31132a);
                    video.m31573c(String.valueOf(qiYouVideo.getId()));
                    video.m31571e(qiYouVideo.getTitle());
                    video.m31576a("KS_IMG:" + qiYouVideo.getImgUrl());
                    video.m31574b(String.valueOf(qiYouVideo.getId()));
                    video.m31570f(qiYouVideo.getPlayUrl());
                    arrayList.add(video);
                }
            }
            videoHome.m31563a(arrayList);
            videoHome.m31562a(true);
            return videoHome;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }
}
