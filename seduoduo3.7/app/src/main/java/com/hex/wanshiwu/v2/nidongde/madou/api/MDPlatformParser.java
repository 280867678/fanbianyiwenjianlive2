package com.hex.wanshiwu.v2.nidongde.madou.api;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDFetchVideoUrlResponse;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDResponse;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDVideo;
import com.hex.wanshiwu.v2.nidongde.madou.util.MaDouUtil;
import com.hex.wanshiwu.util.GsonUtil;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.MDPlatformParser */
/* loaded from: classes2.dex */
public class MDPlatformParser implements IVideoParser {

    /* renamed from: a */
    public String f30792a = MDPlatformService.class.getName();

    /* renamed from: b */
    public Type f30793b = new TypeToken<MDResponse<List<MDVideo>>>() { // from class: com.hex.wanshiwu.v2.nidongde.madou.api.MDPlatformParser.1
    }.getType();

    /* renamed from: c */
    public Type f30794c = new TypeToken<MDResponse<MDFetchVideoUrlResponse>>() { // from class: com.hex.wanshiwu.v2.nidongde.madou.api.MDPlatformParser.2
    }.getType();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f30792a);
        video.m31573c("");
        video.m31571e("");
        video.m31570f(((MDFetchVideoUrlResponse) ((MDResponse) GsonUtil.m14694a(MaDouUtil.m12086a(str2), this.f30794c)).getData()).getVideoUrl());
        video.m31574b("");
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
        for (MDVideo mDVideo : (List) ((MDResponse) GsonUtil.m14694a(MaDouUtil.m12086a(str2), this.f30793b)).getData()) {
            Video video = new Video();
            video.m31572d(this.f30792a);
            video.m31573c(String.valueOf(mDVideo.getVoid_id()));
            video.m31571e(mDVideo.getVod_name());
            video.m31576a(mDVideo.getImageUrl());
            video.m31574b(mDVideo.getKeyword());
            video.m31570f(mDVideo.getVideoUrl());
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
