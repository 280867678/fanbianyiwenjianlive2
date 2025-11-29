package com.hex.wanshiwu.v2.nidongde.engine.maomi;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.detail.response.MaoMiDetailResponse;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.home.response.DataX;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.home.response.MaoMiHomeResponse;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMiParser */
/* loaded from: classes2.dex */
public class MaoMiParser implements IVideoParser {

    /* renamed from: a */
    public String f29629a = MaoMiService.class.getName();

    /* renamed from: b */
    public Gson f29630b = new Gson();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        MaoMiDetailResponse maoMiDetailResponse = (MaoMiDetailResponse) this.f29630b.m15432a(MaoMi.m13760a(str2), (Class<Object>) MaoMiDetailResponse.class);
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f29629a);
        video.m31573c(String.valueOf(maoMiDetailResponse.getData().getId()));
        video.m31571e(maoMiDetailResponse.getData().getName());
        video.m31570f(maoMiDetailResponse.getData().getVideos().get(0).getFile());
        video.m31574b(!maoMiDetailResponse.getData().getLabel().isEmpty() ? maoMiDetailResponse.getData().getLabel().get(0).getName() : "");
        videoDetails.m31568a(video);
        videoDetails.m31566a(true);
        return videoDetails;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        String a = MaoMi.m13760a(str2);
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (DataX dataX : ((MaoMiHomeResponse) this.f29630b.m15432a(a, (Class<Object>) MaoMiHomeResponse.class)).getData().getData()) {
            Video video = new Video();
            video.m31572d(this.f29629a);
            video.m31573c(String.valueOf(dataX.getVideo_id()));
            video.m31571e(dataX.getVideo_name());
            video.m31576a(dataX.getImage());
            video.m31570f("");
            video.m31574b("");
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome search(Retrofit retrofit, String str, String str2) {
        return null;
    }
}
