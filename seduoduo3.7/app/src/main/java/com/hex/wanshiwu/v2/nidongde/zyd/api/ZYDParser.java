package com.hex.wanshiwu.v2.nidongde.zyd.api;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDCommonResponse;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDResponse;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDVideo;
import com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDVideoDetail;
import com.hex.wanshiwu.v2.nidongde.zyd.util.ZYDDecrypt;
import java.lang.reflect.Type;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.ZYDParser */
/* loaded from: classes2.dex */
public class ZYDParser implements IVideoParser {

    /* renamed from: a */
    public String f32177a = ZYDService.class.getName();

    /* renamed from: b */
    public Gson f32178b = new Gson();

    /* renamed from: c */
    public final Type f32179c = new TypeToken<ZYDResponse<ZYDVideoDetail>>() { // from class: com.hex.wanshiwu.v2.nidongde.zyd.api.ZYDParser.1
    }.getType();

    /* renamed from: d */
    public final Type f32180d = new TypeToken<ZYDResponse<ZYDCommonResponse>>() { // from class: com.hex.wanshiwu.v2.nidongde.zyd.api.ZYDParser.2
    }.getType();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        ZYDVideoDetail zYDVideoDetail = (ZYDVideoDetail) ((ZYDResponse) this.f32178b.m15431a(ZYDDecrypt.m9186a(str2, "AbpDspjkVNnnXVwg", "tSKANBW7rhGW5hN3"), this.f32179c)).getData();
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f32177a);
        video.m31573c(String.valueOf(zYDVideoDetail.getInfo().getId()));
        video.m31571e(zYDVideoDetail.getInfo().getTitle());
        video.m31570f(zYDVideoDetail.getInfo().getPath());
        video.m31574b(String.valueOf(zYDVideoDetail.getInfo().getId()));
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
        String a = ZYDDecrypt.m9186a(str2, "AbpDspjkVNnnXVwg", "tSKANBW7rhGW5hN3");
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (ZYDVideo zYDVideo : ((ZYDCommonResponse) ((ZYDResponse) this.f32178b.m15431a(a, this.f32180d)).getData()).getVideoList()) {
            Video video = new Video();
            video.m31572d(this.f32177a);
            video.m31573c(String.valueOf(zYDVideo.getId()));
            video.m31571e(zYDVideo.getTitle());
            video.m31576a(zYDVideo.getThumb());
            video.m31574b(String.valueOf(zYDVideo.getId()));
            video.m31570f("");
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
