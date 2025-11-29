package com.hex.wanshiwu.v2.nidongde.tianmei_fake.api;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.glide.tianmei_fake.TianMeiFakeImageUtil;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeResponse;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeVideo;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeVideoDetailResponse;
import com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiVideoDetailRecommendResponse;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.TianMeiFakeParser */
/* loaded from: classes2.dex */
public class TianMeiFakeParser implements IVideoParser {

    /* renamed from: a */
    public String f31369a = TianMeiFakeService.class.getName();

    /* renamed from: b */
    public Gson f31370b = new Gson();

    /* renamed from: c */
    public final Type f31371c = new TypeToken<TianMeiFakeResponse<TianMeiVideoDetailRecommendResponse>>() { // from class: com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.TianMeiFakeParser.1
    }.getType();

    /* renamed from: d */
    public final Type f31372d = new TypeToken<TianMeiFakeResponse<TianMeiFakeVideoDetailResponse>>() { // from class: com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.TianMeiFakeParser.2
    }.getType();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        TianMeiFakeResponse tianMeiFakeResponse = (TianMeiFakeResponse) this.f31370b.m15431a(str2, this.f31372d);
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f31369a);
        video.m31573c(String.valueOf(((TianMeiFakeVideoDetailResponse) tianMeiFakeResponse.getData()).getVideo().getId()));
        video.m31571e(((TianMeiFakeVideoDetailResponse) tianMeiFakeResponse.getData()).getVideo().getTitle());
        video.m31570f(((TianMeiFakeVideoDetailResponse) tianMeiFakeResponse.getData()).getVideo().getLink());
        video.m31574b(String.valueOf(((TianMeiFakeVideoDetailResponse) tianMeiFakeResponse.getData()).getVideo().getId()));
        HashMap hashMap = new HashMap();
        hashMap.put("Referer", AppConst.TianMeiFakeConfig.f28924c);
        hashMap.put("User-Agent", "Lavf/57.40.101");
        video.m31575a(hashMap);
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
        for (TianMeiFakeVideo tianMeiFakeVideo : ((TianMeiVideoDetailRecommendResponse) ((TianMeiFakeResponse) this.f31370b.m15431a(str2, this.f31371c)).getData()).getVideos()) {
            Video video = new Video();
            video.m31572d(this.f31369a);
            video.m31573c(String.valueOf(tianMeiFakeVideo.getId()));
            video.m31571e(tianMeiFakeVideo.getTitle());
            video.m31576a(TianMeiFakeImageUtil.m14541a(tianMeiFakeVideo.getImage()));
            video.m31574b("");
            video.m31570f("");
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
