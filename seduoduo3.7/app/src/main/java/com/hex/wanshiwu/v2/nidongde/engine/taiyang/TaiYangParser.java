package com.hex.wanshiwu.v2.nidongde.engine.taiyang;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.engine.taiyang.model.detail.TaiYangDetailResponse;
import com.hex.wanshiwu.v2.nidongde.engine.taiyang.model.home.Datum;
import com.hex.wanshiwu.v2.nidongde.engine.taiyang.model.home.TaiYangHomeResponse;
import com.hex.wanshiwu.v2.nidongde.engine.taiyang.model.search.TaiYangSearchResponse;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.taiyang.TaiYangParser */
/* loaded from: classes2.dex */
public class TaiYangParser implements IVideoParser {

    /* renamed from: a */
    public String f29669a = TaiYangService.class.getName();

    /* renamed from: b */
    public Gson f29670b = new Gson();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        TaiYangDetailResponse taiYangDetailResponse = (TaiYangDetailResponse) this.f29670b.m15432a(str2, (Class<Object>) TaiYangDetailResponse.class);
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f29669a);
        video.m31573c(String.valueOf(taiYangDetailResponse.getRescont().getId()));
        video.m31571e(taiYangDetailResponse.getRescont().getTitle());
        video.m31570f(taiYangDetailResponse.getRescont().getVideopath());
        video.m31574b(!taiYangDetailResponse.getRescont().getLabls().isEmpty() ? taiYangDetailResponse.getRescont().getLabls().get(0).getName() : "");
        videoDetails.m31568a(video);
        videoDetails.m31566a(true);
        return videoDetails;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (Datum datum : ((TaiYangHomeResponse) this.f29670b.m15432a(str2, (Class<Object>) TaiYangHomeResponse.class)).getRescont().getData()) {
            Video video = new Video();
            video.m31572d(this.f29669a);
            video.m31573c(String.valueOf(datum.getId()));
            video.m31571e(datum.getTitle());
            video.m31576a(datum.getCoverpath());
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
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (com.hex.wanshiwu.v2.nidongde.engine.taiyang.model.search.Datum datum : ((TaiYangSearchResponse) this.f29670b.m15432a(str2, (Class<Object>) TaiYangSearchResponse.class)).getRescont().getData()) {
            Video video = new Video();
            video.m31572d(this.f29669a);
            video.m31573c(String.valueOf(datum.getId()));
            video.m31571e(datum.getTitle());
            video.m31576a(datum.getCoverpath());
            video.m31574b("");
            video.m31570f("");
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
