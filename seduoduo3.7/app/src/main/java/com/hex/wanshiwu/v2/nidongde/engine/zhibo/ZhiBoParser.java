package com.hex.wanshiwu.v2.nidongde.engine.zhibo;

import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.engine.zhibo.model.home.Video;
import com.hex.wanshiwu.v2.nidongde.engine.zhibo.model.home.ZhiBoHomeResponse;
import java.util.ArrayList;
import java.util.Collections;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.zhibo.ZhiBoParser */
/* loaded from: classes2.dex */
public class ZhiBoParser implements IVideoParser {

    /* renamed from: a */
    public String f29705a = ZhiBoService.class.getName();

    /* renamed from: b */
    public Gson f29706b = new Gson();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (Video video : ((ZhiBoHomeResponse) this.f29706b.m15432a(str2, (Class<Object>) ZhiBoHomeResponse.class)).getData().getInfo().get(0).getList()) {
            if (video.getPull().isEmpty() || !video.getPull().contains("rtmp")) {
                com.fanchen.imovie.entity.Video video2 = new com.fanchen.imovie.entity.Video();
                video2.m31572d(this.f29705a);
                video2.m31573c(video.getUid());
                video2.m31571e(video.getUser_nicename());
                video2.m31576a(video.getAvatar());
                video2.m31574b(RandomKeywords.m14654b());
                video2.m31570f(video.getPull());
                arrayList.add(video2);
            }
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome search(Retrofit retrofit, String str, String str2) {
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (Video video : ((ZhiBoHomeResponse) this.f29706b.m15432a(str2, (Class<Object>) ZhiBoHomeResponse.class)).getData().getInfo().get(0).getList()) {
            if (video.getPull().isEmpty() || !video.getPull().contains("rtmp")) {
                com.fanchen.imovie.entity.Video video2 = new com.fanchen.imovie.entity.Video();
                video2.m31572d(this.f29705a);
                video2.m31573c(video.getUid());
                video2.m31571e(video.getUser_nicename());
                video2.m31576a(video.getAvatar());
                video2.m31574b("");
                video2.m31570f(video.getPull());
                arrayList.add(video2);
            }
        }
        Collections.shuffle(arrayList);
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
