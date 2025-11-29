package com.hex.wanshiwu.v2.nidongde.engine.maomi;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.nidongde.engine.AbstractIVideoParserWrapper;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.category.MaoMiCartoonCategoryResponse;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.detail.MaoMiCartoonDetailResponse;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.home.DataX;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.home.MaoMiCartoonHomeResponse;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMiCartoonParser */
/* loaded from: classes2.dex */
public class MaoMiCartoonParser extends AbstractIVideoParserWrapper {

    /* renamed from: a */
    public String f29625a = MaoMiCartoonService.class.getName();

    /* renamed from: b */
    public Gson f29626b = new Gson();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper
    /* renamed from: b */
    public Object mo13748b(Retrofit retrofit, String str, String str2) {
        return this.f29626b.m15432a(MaoMi.m13760a(str2), (Class<Object>) MaoMiCartoonDetailResponse.class);
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper, com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper, com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        String a = MaoMi.m13760a(str2);
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (DataX dataX : ((MaoMiCartoonHomeResponse) this.f29626b.m15432a(a, (Class<Object>) MaoMiCartoonHomeResponse.class)).getData().getData()) {
            Video video = new Video();
            video.m31572d(this.f29625a);
            video.m31573c(String.valueOf(dataX.getId()));
            video.m31571e(dataX.getTitle());
            video.m31576a(dataX.getThumb());
            video.m31570f("");
            video.m31574b("");
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper, com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome search(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper
    /* renamed from: a */
    public MaoMiCartoonCategoryResponse mo10541a(Retrofit retrofit, String str, String str2) {
        return (MaoMiCartoonCategoryResponse) this.f29626b.m15432a(MaoMi.m13760a(str2), (Class<Object>) MaoMiCartoonCategoryResponse.class);
    }
}
