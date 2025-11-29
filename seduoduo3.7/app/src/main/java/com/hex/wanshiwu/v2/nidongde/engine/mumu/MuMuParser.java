package com.hex.wanshiwu.v2.nidongde.engine.mumu;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.nidongde.engine.AbstractIVideoParserWrapper;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.MaoMi;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.category.MaoMiCartoonCategoryResponse;
import com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.detail.MaoMiCartoonDetailResponse;
import com.hex.wanshiwu.v2.nidongde.engine.mumu.model.home.MuMuHomeResponse;
import com.hex.wanshiwu.v2.nidongde.engine.mumu.model.home.MuMuPic;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.mumu.MuMuParser */
/* loaded from: classes2.dex */
public class MuMuParser extends AbstractIVideoParserWrapper {

    /* renamed from: a */
    public String f29653a = MuMuService.class.getName();

    /* renamed from: b */
    public Gson f29654b = new Gson();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper
    /* renamed from: b */
    public Object mo13748b(Retrofit retrofit, String str, String str2) {
        return this.f29654b.m15432a(MaoMi.m13760a(str2), (Class<Object>) MaoMiCartoonDetailResponse.class);
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper, com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper, com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        String e = MuMu.m13750e(str2);
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (MuMuPic muMuPic : ((MuMuHomeResponse) this.f29654b.m15432a(e, (Class<Object>) MuMuHomeResponse.class)).getData().getList()) {
            Video video = new Video();
            video.m31572d(this.f29653a);
            video.m31573c(muMuPic.getMc_id());
            video.m31571e(muMuPic.getMp_title());
            video.m31576a(muMuPic.getMp_content().get(0));
            video.m31570f("");
            StringBuilder sb = new StringBuilder();
            for (String str3 : muMuPic.getMp_content()) {
                sb.append(str3);
                sb.append(",");
            }
            video.m31574b(sb.toString());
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
        return (MaoMiCartoonCategoryResponse) this.f29654b.m15432a(MaoMi.m13760a(str2), (Class<Object>) MaoMiCartoonCategoryResponse.class);
    }
}
