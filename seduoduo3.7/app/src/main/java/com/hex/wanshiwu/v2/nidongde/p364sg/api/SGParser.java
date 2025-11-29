package com.hex.wanshiwu.v2.nidongde.p364sg.api;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.p364sg.api.model.SGVideoDetail;
import com.hex.wanshiwu.v2.nidongde.p364sg.api.model.SGVideoDetailResponse;
import java.lang.reflect.Type;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.api.SGParser */
/* loaded from: classes2.dex */
public class SGParser implements IVideoParser {

    /* renamed from: a */
    public final String f31219a = SGService.class.getName();

    /* renamed from: b */
    public Gson f31220b = new Gson();

    /* renamed from: c */
    public final Type f31221c = new TypeToken<SGVideoDetailResponse>() { // from class: com.hex.wanshiwu.v2.nidongde.sg.api.SGParser.1
    }.getType();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        SGVideoDetail rescont = ((SGVideoDetailResponse) this.f31220b.m15431a(str2, this.f31221c)).getRescont();
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f31219a);
        video.m31573c(String.valueOf(rescont.getId()));
        video.m31571e(rescont.getTitle());
        video.m31570f(rescont.getVideopath());
        video.m31574b(RandomKeywords.m14654b());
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
        return null;
    }
}
