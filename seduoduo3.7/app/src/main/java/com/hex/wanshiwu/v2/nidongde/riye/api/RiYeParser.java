package com.hex.wanshiwu.v2.nidongde.riye.api;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeResponse;
import com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeTagVideoResponse;
import com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeVideo;
import com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeVideoDetail;
import com.hex.wanshiwu.v2.nidongde.riye.event.RiYeUserExpiredEvent;
import com.hex.wanshiwu.v2.nidongde.riye.util.RiYeDecryptUtil;
import com.hex.wanshiwu.v2.nidongde.riye.util.RiYeImgUtil;
import java.lang.reflect.Type;
import java.util.ArrayList;
import org.greenrobot.eventbus.EventBus;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.api.RiYeParser */
/* loaded from: classes2.dex */
public class RiYeParser implements IVideoParser {

    /* renamed from: a */
    public String f31174a = RiYeService.class.getName();

    /* renamed from: b */
    public Gson f31175b = new Gson();

    /* renamed from: c */
    public final Type f31176c = new TypeToken<RiYeResponse<RiYeVideoDetail>>() { // from class: com.hex.wanshiwu.v2.nidongde.riye.api.RiYeParser.1
    }.getType();

    /* renamed from: d */
    public final Type f31177d = new TypeToken<RiYeResponse<RiYeTagVideoResponse>>() { // from class: com.hex.wanshiwu.v2.nidongde.riye.api.RiYeParser.2
    }.getType();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        RiYeVideoDetail riYeVideoDetail = (RiYeVideoDetail) ((RiYeResponse) this.f31175b.m15431a(RiYeDecryptUtil.m11407b(str2), this.f31176c)).getData();
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f31174a);
        video.m31573c(String.valueOf(riYeVideoDetail.getId()));
        video.m31571e("");
        String playUrl = riYeVideoDetail.getPlayUrl();
        video.m31570f(playUrl);
        if (playUrl.isEmpty()) {
            EventBus.m420a().m418a(new RiYeUserExpiredEvent());
        }
        video.m31574b(riYeVideoDetail.getKw());
        videoDetails.m31568a(video);
        videoDetails.m31566a(!playUrl.isEmpty());
        return videoDetails;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome search(Retrofit retrofit, String str, String str2) {
        String b = RiYeDecryptUtil.m11407b(str2);
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (RiYeVideo riYeVideo : ((RiYeTagVideoResponse) ((RiYeResponse) this.f31175b.m15431a(b, this.f31177d)).getData()).getList()) {
            Video video = new Video();
            video.m31572d(this.f31174a);
            video.m31573c(String.valueOf(riYeVideo.getId()));
            video.m31571e(riYeVideo.getTitle());
            video.m31576a(RiYeImgUtil.f31203a.m11400b(riYeVideo.getCover()));
            video.m31574b("");
            video.m31570f("");
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
