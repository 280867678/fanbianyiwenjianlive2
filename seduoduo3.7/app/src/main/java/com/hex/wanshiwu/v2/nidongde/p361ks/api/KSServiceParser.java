package com.hex.wanshiwu.v2.nidongde.p361ks.api;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.nidongde.engine.AbstractIVideoParserWrapper;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSVideo;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSVideosResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSResponseUtil;
import com.hex.wanshiwu.util.GsonUtil;
import java.lang.reflect.Type;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.api.KSServiceParser */
/* loaded from: classes2.dex */
public class KSServiceParser extends AbstractIVideoParserWrapper {

    /* renamed from: a */
    public String f30164a = KSService.class.getName();

    /* renamed from: b */
    public Gson f30165b = new Gson();

    /* renamed from: c */
    public Type f30166c = new TypeToken<KSResponse<KSVideo>>() { // from class: com.hex.wanshiwu.v2.nidongde.ks.api.KSServiceParser.1
    }.getType();

    /* renamed from: d */
    public Type f30167d = new TypeToken<KSResponse<KSVideosResponse>>() { // from class: com.hex.wanshiwu.v2.nidongde.ks.api.KSServiceParser.2
    }.getType();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper
    /* renamed from: a */
    public Object mo10541a(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper, com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        try {
            str2 = KSResponseUtil.m12791b(new JSONObject(str2).getString("data"));
        } catch (Exception unused) {
        }
        KSResponse kSResponse = (KSResponse) this.f30165b.m15431a(str2, this.f30166c);
        VideoDetails videoDetails = new VideoDetails();
        Video video = new Video();
        video.m31572d(this.f30164a);
        video.m31573c(String.valueOf(((KSVideo) kSResponse.getData()).getId()));
        video.m31571e(((KSVideo) kSResponse.getData()).getTitle());
        video.m31570f(((KSVideo) kSResponse.getData()).getPlayURL());
        video.m31574b(((KSVideo) kSResponse.getData()).getKw());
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
            VideoHome videoHome = new VideoHome();
            ArrayList arrayList = new ArrayList();
            for (KSVideo kSVideo : ((KSVideosResponse) ((KSResponse) GsonUtil.m14694a(KSResponseUtil.m12791b(new JSONObject(str2).getString("data")), this.f30167d)).getData()).getList()) {
                if (kSVideo.getHasLongVideo()) {
                    Video video = new Video();
                    video.m31572d(this.f30164a);
                    video.m31573c(String.valueOf(kSVideo.getId()));
                    video.m31571e(kSVideo.getTitle());
                    video.m31576a("KS_IMG:" + kSVideo.getThumbImg());
                    video.m31574b(kSVideo.getKw());
                    video.m31570f("");
                    arrayList.add(video);
                }
            }
            videoHome.m31563a(arrayList);
            videoHome.m31562a(true);
            return videoHome;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }
}
