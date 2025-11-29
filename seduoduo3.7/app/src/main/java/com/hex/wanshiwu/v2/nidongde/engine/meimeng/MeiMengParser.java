package com.hex.wanshiwu.v2.nidongde.engine.meimeng;

import android.net.Uri;
import android.util.Base64;
import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.engine.InitParser;
import com.hex.wanshiwu.v2.nidongde.engine.meimeng.model.detail.MeiMengDetailResponse;
import com.hex.wanshiwu.v2.nidongde.engine.meimeng.model.home.List;
import com.hex.wanshiwu.v2.nidongde.engine.meimeng.model.home.MeiMengHomeResponse;
import com.hex.wanshiwu.v2.nidongde.engine.meimeng.model.search.MeiMengSearchResponse;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.meimeng.MeiMengParser */
/* loaded from: classes2.dex */
public class MeiMengParser implements IVideoParser, InitParser {

    /* renamed from: a */
    public String f29641a = MeiMengService.class.getName();

    /* renamed from: b */
    public Gson f29642b = new Gson();

    /* renamed from: c */
    public String f29643c = m13756c("everydaydaygooddayday");

    /* renamed from: c */
    public static String m13756c(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            String bigInteger = new BigInteger(1, messageDigest.digest()).toString(16);
            if (bigInteger.length() >= 32) {
                return bigInteger;
            }
            return 0 + bigInteger;
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: a */
    public final String m13758a(String str) {
        return "MEIMENG:" + str;
    }

    /* renamed from: b */
    public final String m13757b(String str) {
        return new String(Base64.decode(str.replace(this.f29643c, ""), 2));
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        MeiMengDetailResponse meiMengDetailResponse = (MeiMengDetailResponse) this.f29642b.m15432a(m13757b(str2), (Class<Object>) MeiMengDetailResponse.class);
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f29641a);
        video.m31573c(String.valueOf(meiMengDetailResponse.getData().getId()));
        video.m31571e(meiMengDetailResponse.getData().getTitle());
        video.m31570f(AppConst.MeiMengConfig.f28869e + Uri.parse(meiMengDetailResponse.getData().getUrl()).getPath());
        video.m31574b(!meiMengDetailResponse.getData().getTags().isEmpty() ? meiMengDetailResponse.getData().getTags().get(0).getTitle() : "");
        videoDetails.m31568a(video);
        videoDetails.m31566a(true);
        return videoDetails;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        String b = m13757b(str2);
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (List list : ((MeiMengHomeResponse) this.f29642b.m15432a(b, (Class<Object>) MeiMengHomeResponse.class)).getData().getList()) {
            Video video = new Video();
            video.m31572d(this.f29641a);
            video.m31573c(String.valueOf(list.getId()));
            video.m31571e(list.getTitle());
            video.m31576a(m13758a(list.getCover()));
            video.m31570f("");
            video.m31574b("");
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.InitParser
    public String init(Retrofit retrofit, String str, String str2) {
        return m13757b(str2);
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome search(Retrofit retrofit, String str, String str2) {
        String b = m13757b(str2);
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (com.hex.wanshiwu.v2.nidongde.engine.meimeng.model.search.List list : ((MeiMengSearchResponse) this.f29642b.m15432a(b, (Class<Object>) MeiMengSearchResponse.class)).getData().getList()) {
            Video video = new Video();
            video.m31572d(this.f29641a);
            video.m31573c(String.valueOf(list.getId()));
            video.m31571e(list.getTitle());
            video.m31576a(m13758a(list.getCover()));
            video.m31574b("");
            video.m31570f("");
            arrayList.add(video);
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
