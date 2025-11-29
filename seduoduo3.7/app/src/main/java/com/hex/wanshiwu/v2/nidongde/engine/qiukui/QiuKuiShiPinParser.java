package com.hex.wanshiwu.v2.nidongde.engine.qiukui;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.engine.qiukui.model.detail.QiuKuiDetailResponse;
import com.hex.wanshiwu.v2.nidongde.engine.qiukui.model.home.Datum;
import com.hex.wanshiwu.v2.nidongde.engine.qiukui.model.home.QiuKuiShiPinHomeResponse;
import com.hex.wanshiwu.v2.nidongde.engine.qiukui.model.search.QiuKuiSearchResponse;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.qiukui.QiuKuiShiPinParser */
/* loaded from: classes2.dex */
public class QiuKuiShiPinParser implements IVideoParser {

    /* renamed from: a */
    public String f29657a = QiuKuiShiPinService.class.getName();

    /* renamed from: b */
    public Gson f29658b = new Gson();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        QiuKuiDetailResponse qiuKuiDetailResponse = (QiuKuiDetailResponse) this.f29658b.m15432a(str2, (Class<Object>) QiuKuiDetailResponse.class);
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f29657a);
        video.m31573c(String.valueOf(qiuKuiDetailResponse.getRescont().getId()));
        video.m31571e(qiuKuiDetailResponse.getRescont().getTitle());
        video.m31570f(qiuKuiDetailResponse.getRescont().getVideopath());
        video.m31574b(qiuKuiDetailResponse.getRescont().getAuthername());
        videoDetails.m31568a(video);
        videoDetails.m31566a(true);
        return videoDetails;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (Datum datum : ((QiuKuiShiPinHomeResponse) this.f29658b.m15432a(str2, (Class<Object>) QiuKuiShiPinHomeResponse.class)).getRescont().getData()) {
            Video video = new Video();
            video.m31572d(this.f29657a);
            video.m31573c(String.valueOf(datum.getId()));
            video.m31571e(datum.getTitle());
            video.m31576a(datum.getCoverpath());
            video.m31574b(RandomKeywords.m14654b());
            video.m31570f("");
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
        for (com.hex.wanshiwu.v2.nidongde.engine.qiukui.model.search.Datum datum : ((QiuKuiSearchResponse) this.f29658b.m15432a(str2, (Class<Object>) QiuKuiSearchResponse.class)).getRescont().getData()) {
            Video video = new Video();
            video.m31572d(this.f29657a);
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
