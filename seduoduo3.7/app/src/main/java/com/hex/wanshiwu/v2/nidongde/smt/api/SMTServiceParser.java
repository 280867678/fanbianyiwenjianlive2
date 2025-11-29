package com.hex.wanshiwu.v2.nidongde.smt.api;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.nidongde.engine.AbstractIVideoParserWrapper;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSResponse;
import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSResponseUtil;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTVideo;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTVideoDetailResponse;
import com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTVideosResponse;
import com.hex.wanshiwu.util.GsonUtil;
import java.lang.reflect.Type;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.api.SMTServiceParser */
/* loaded from: classes2.dex */
public class SMTServiceParser extends AbstractIVideoParserWrapper {

    /* renamed from: a */
    public String f31316a = SMTServiceParser.class.getSimpleName();

    /* renamed from: b */
    public String f31317b = SMTService.class.getName();

    /* renamed from: c */
    public Type f31318c = new TypeToken<KSResponse<SMTVideosResponse>>() { // from class: com.hex.wanshiwu.v2.nidongde.smt.api.SMTServiceParser.1
    }.getType();

    /* renamed from: d */
    public Type f31319d = new TypeToken<KSResponse<SMTVideoDetailResponse>>() { // from class: com.hex.wanshiwu.v2.nidongde.smt.api.SMTServiceParser.2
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
        VideoDetails videoDetails = new VideoDetails();
        SMTVideo detail = ((SMTVideoDetailResponse) ((KSResponse) GsonUtil.m14694a(str2, this.f31319d)).getData()).getDetail();
        Video video = new Video();
        video.m31572d(this.f31317b);
        video.m31573c(String.valueOf(detail.getId()));
        video.m31571e(detail.getTitle());
        video.m31570f(detail.getPlay_url());
        video.m31574b(String.valueOf(detail.getId()));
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
            for (SMTVideo sMTVideo : ((SMTVideosResponse) ((KSResponse) GsonUtil.m14694a(KSResponseUtil.m12791b(new JSONObject(str2).getString("data")), this.f31318c)).getData()).getList()) {
                if (sMTVideo.getCanPlay()) {
                    Video video = new Video();
                    video.m31572d(this.f31317b);
                    video.m31573c(String.valueOf(sMTVideo.getId()));
                    video.m31571e(sMTVideo.getTitle());
                    video.m31576a("KS_IMG:" + sMTVideo.getCover_thumb_full());
                    video.m31574b(String.valueOf(sMTVideo.getId()));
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
