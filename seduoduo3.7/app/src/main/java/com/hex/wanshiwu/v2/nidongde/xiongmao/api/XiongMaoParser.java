package com.hex.wanshiwu.v2.nidongde.xiongmao.api;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import com.hex.wanshiwu.v2.nidongde.xiongmao.util.XiongMaoImgUtil;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.api.XiongMaoParser */
/* loaded from: classes2.dex */
public class XiongMaoParser implements IVideoParser {

    /* renamed from: a */
    public String f31884a = XiongMaoService.class.getName();

    /* renamed from: b */
    public Gson f31885b = new Gson();

    /* renamed from: c */
    public final Type f31886c = new TypeToken<XiongMaoResponse<List<XiongMaoVideo>>>() { // from class: com.hex.wanshiwu.v2.nidongde.xiongmao.api.XiongMaoParser.1
    }.getType();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome search(Retrofit retrofit, String str, String str2) {
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (XiongMaoVideo xiongMaoVideo : (List) ((XiongMaoResponse) this.f31885b.m15431a(str2, this.f31886c)).getData()) {
            if (xiongMaoVideo.getCanPlay()) {
                Video video = new Video();
                video.m31572d(this.f31884a);
                video.m31573c(String.valueOf(xiongMaoVideo.getId()));
                video.m31571e(xiongMaoVideo.getTitle());
                video.m31576a(XiongMaoImgUtil.f31973a.m9756b(xiongMaoVideo.getImg()));
                video.m31574b(String.valueOf(xiongMaoVideo.getId()));
                video.m31570f(xiongMaoVideo.getUrl());
                arrayList.add(video);
            }
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
