package com.hex.wanshiwu.v2.nidongde.engine.xingfubao;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.engine.xingfubao.model.home.Datum;
import com.hex.wanshiwu.v2.nidongde.engine.xingfubao.model.home.XingFuBaoResponse;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.xingfubao.XingFuBaoParser */
/* loaded from: classes2.dex */
public class XingFuBaoParser implements IVideoParser {

    /* renamed from: a */
    public String f29688a = XingFuBaoService.class.getName();

    /* renamed from: b */
    public Gson f29689b = new Gson();

    /* renamed from: a */
    public final Video m13741a(String str) {
        Video video = new Video();
        video.m31572d(this.f29688a);
        String b = RandomKeywords.m14654b();
        String substring = str.substring(str.indexOf("http"), str.lastIndexOf("zhenshi1jidizhiw"));
        video.m31573c("");
        video.m31571e("");
        video.m31570f(substring);
        video.m31574b(b);
        return video;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        VideoDetails videoDetails = new VideoDetails();
        Video a = m13741a(str2);
        a.m31571e("");
        videoDetails.m31568a(a);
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
        for (Datum datum : ((XingFuBaoResponse) this.f29689b.m15432a(str2, (Class<Object>) XingFuBaoResponse.class)).getData()) {
            Video video = new Video();
            video.m31572d(this.f29688a);
            video.m31573c(String.valueOf(datum.getId()));
            video.m31571e(datum.getBiaoti());
            video.m31576a(datum.getTupian());
            video.m31574b(RandomKeywords.m14654b());
            video.m31570f(datum.getDizhi());
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
