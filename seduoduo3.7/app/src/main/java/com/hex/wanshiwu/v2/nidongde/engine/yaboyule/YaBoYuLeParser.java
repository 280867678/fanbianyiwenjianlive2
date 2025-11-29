package com.hex.wanshiwu.v2.nidongde.engine.yaboyule;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.config.RandomKeywords;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.engine.yaboyule.model.home.Datum;
import com.hex.wanshiwu.v2.nidongde.engine.yaboyule.model.home.YaBoShiPinHomeResponse;
import com.hex.wanshiwu.v2.nidongde.engine.yaboyule.model.search.YaBoYuLeSearchResponse;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoResponse;
import com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoVideo;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.TreeMap;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.yaboyule.YaBoYuLeParser */
/* loaded from: classes2.dex */
public class YaBoYuLeParser implements IVideoParser {

    /* renamed from: a */
    public static String f29693a = "";

    /* renamed from: b */
    public static TreeMap<String, String> f29694b = new TreeMap<>();

    /* renamed from: c */
    public static Platform f29695c = Platform.Huang_Gua_Shi_Pin;

    /* renamed from: d */
    public String f29696d = YaBoYuLeService.class.getName();

    /* renamed from: e */
    public Gson f29697e = new Gson();

    /* renamed from: f */
    public Type f29698f = new TypeToken<YaBoResponse<YaBoVideo>>() { // from class: com.hex.wanshiwu.v2.nidongde.engine.yaboyule.YaBoYuLeParser.1
    }.getType();

    /* renamed from: a */
    public final String m13740a(String str, String str2, String str3) {
        return "YABOYULE:" + str + "@" + str2 + "@" + str3;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        String str3;
        YaBoResponse yaBoResponse = (YaBoResponse) this.f29697e.m15431a(str2, this.f29698f);
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f29696d);
        video.m31573c(String.valueOf(((YaBoVideo) yaBoResponse.getResult()).getId()));
        video.m31571e(((YaBoVideo) yaBoResponse.getResult()).getTitle());
        video.m31570f(((YaBoVideo) yaBoResponse.getResult()).getUrl());
        if (!((YaBoVideo) yaBoResponse.getResult()).getTag().isEmpty()) {
            str3 = ((YaBoVideo) yaBoResponse.getResult()).getTag().split(",")[0];
        } else {
            str3 = RandomKeywords.m14654b();
        }
        video.m31574b(str3);
        video.m31575a(f29694b);
        videoDetails.m31568a(video);
        videoDetails.m31566a(true);
        return videoDetails;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        String str3;
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (Datum datum : ((YaBoShiPinHomeResponse) this.f29697e.m15432a(str2, (Class<Object>) YaBoShiPinHomeResponse.class)).getResult().getData()) {
            Video video = new Video();
            video.m31572d(this.f29696d);
            video.m31573c(String.valueOf(datum.getId()));
            video.m31571e(datum.getDesc());
            video.m31576a(m13740a(datum.getImage(), datum.getImageKey(), datum.getImageIV()));
            video.m31570f(datum.getUrl());
            if (!datum.getTag().isEmpty()) {
                String[] split = datum.getTag().split(",");
                if (split.length > 0) {
                    str3 = split[0];
                    video.m31574b(str3);
                    arrayList.add(video);
                }
            }
            str3 = "";
            video.m31574b(str3);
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
        for (com.hex.wanshiwu.v2.nidongde.engine.yaboyule.model.search.Datum datum : ((YaBoYuLeSearchResponse) this.f29697e.m15432a(str2, (Class<Object>) YaBoYuLeSearchResponse.class)).getResult().getData()) {
            Video video = new Video();
            video.m31572d(this.f29696d);
            video.m31573c(String.valueOf(datum.getId()));
            video.m31571e(datum.getTitle());
            video.m31576a(m13740a(datum.getImage(), datum.getImage_key(), datum.getImage_IV()));
            video.m31574b("");
            video.m31570f("");
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
