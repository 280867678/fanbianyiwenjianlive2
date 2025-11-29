package com.hex.wanshiwu.v2.nidongde.engine.loufeng;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.nidongde.engine.AbstractIVideoParserWrapper;
import com.hex.wanshiwu.v2.nidongde.engine.loufeng.model.detail.LouFengDetailResponse;
import com.hex.wanshiwu.v2.nidongde.engine.loufeng.model.home.Data;
import com.hex.wanshiwu.v2.nidongde.engine.loufeng.model.home.LouFengHomeResponse;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.loufeng.LouFengParser */
/* loaded from: classes2.dex */
public class LouFengParser extends AbstractIVideoParserWrapper {

    /* renamed from: a */
    public String f29611a = LouFengService.class.getName();

    /* renamed from: b */
    public Gson f29612b = new Gson();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper, com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        String b = Loufeng.m13791b(str2);
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (Data data : ((LouFengHomeResponse) this.f29612b.m15432a(b, (Class<Object>) LouFengHomeResponse.class)).getData()) {
            Video video = new Video();
            video.m31572d(this.f29611a);
            video.m31573c(data.getId());
            video.m31571e(data.getArea_name() + "/" + data.getCity_name() + " - " + data.getTitle());
            video.m31576a(data.getPic());
            video.m31570f("");
            video.m31574b("");
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper
    /* renamed from: a */
    public LouFengDetailResponse mo10541a(Retrofit retrofit, String str, String str2) {
        return (LouFengDetailResponse) this.f29612b.m15432a(Loufeng.m13791b(str2), (Class<Object>) LouFengDetailResponse.class);
    }
}
