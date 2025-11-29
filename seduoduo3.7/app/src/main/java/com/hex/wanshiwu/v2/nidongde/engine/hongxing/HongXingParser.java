package com.hex.wanshiwu.v2.nidongde.engine.hongxing;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.nidongde.engine.AbstractIVideoParserWrapper;
import com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.response.detail.HongXingDetailResponse;
import com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.response.detail.HongXingLiveDetailResponse;
import com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.response.search.Datum;
import com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.response.search.HongXingSearchResponse;
import com.hex.wanshiwu.v2.nidongde.hongxing.util.HXAesUtil;
import com.hex.wanshiwu.v2.nidongde.hongxing.util.HXImgUtil;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.hongxing.HongXingParser */
/* loaded from: classes2.dex */
public class HongXingParser extends AbstractIVideoParserWrapper {

    /* renamed from: a */
    public String f29604a = HongXingService.class.getName();

    /* renamed from: b */
    public Gson f29605b = new Gson();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper, com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        try {
            str2 = HXAesUtil.m13301a(str2);
        } catch (Exception unused) {
        }
        HongXingDetailResponse hongXingDetailResponse = (HongXingDetailResponse) this.f29605b.m15432a(str2, (Class<Object>) HongXingDetailResponse.class);
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f29604a);
        video.m31573c(String.valueOf(hongXingDetailResponse.getData().getVideoInfo().getId()));
        video.m31571e(hongXingDetailResponse.getData().getVideoInfo().getTitle());
        video.m31570f(hongXingDetailResponse.getData().getVideoInfo().getPlayUrl());
        video.m31574b(!hongXingDetailResponse.getData().getVideoInfo().getVideoTag().isEmpty() ? hongXingDetailResponse.getData().getVideoInfo().getVideoTag().get(0) : "");
        videoDetails.m31568a(video);
        videoDetails.m31566a(true);
        return videoDetails;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper, com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper, com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome search(Retrofit retrofit, String str, String str2) {
        try {
            str2 = HXAesUtil.m13301a(str2);
        } catch (Exception unused) {
        }
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (Datum datum : ((HongXingSearchResponse) this.f29605b.m15432a(str2, (Class<Object>) HongXingSearchResponse.class)).getData()) {
            Video video = new Video();
            video.m31572d(this.f29604a);
            video.m31573c(String.valueOf(datum.getId()));
            video.m31571e(datum.getTitle());
            video.m31576a(HXImgUtil.m13296d(datum.getThumb()));
            video.m31574b("");
            video.m31570f("");
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper
    /* renamed from: a */
    public VideoDetails mo10541a(Retrofit retrofit, String str, String str2) {
        try {
            str2 = HXAesUtil.m13301a(str2);
        } catch (Exception unused) {
        }
        HongXingLiveDetailResponse hongXingLiveDetailResponse = (HongXingLiveDetailResponse) this.f29605b.m15432a(str2, (Class<Object>) HongXingLiveDetailResponse.class);
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f29604a);
        video.m31573c(String.valueOf(hongXingLiveDetailResponse.getData().f29606id));
        video.m31571e(hongXingLiveDetailResponse.getData().desc);
        video.m31570f(hongXingLiveDetailResponse.getData().play_url);
        video.m31574b(RandomKeywords.m14654b());
        videoDetails.m31568a(video);
        videoDetails.m31566a(true);
        return videoDetails;
    }
}
