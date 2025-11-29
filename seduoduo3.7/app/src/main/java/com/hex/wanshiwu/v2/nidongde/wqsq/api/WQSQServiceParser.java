package com.hex.wanshiwu.v2.nidongde.wqsq.api;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.nidongde.engine.AbstractIVideoParserWrapper;
import com.hex.wanshiwu.v2.nidongde.smt.api.SMTService;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQCommonVideoResponse;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQResponse;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQVideo;
import com.hex.wanshiwu.v2.nidongde.wqsq.util.WQSQResponseUtil;
import com.hex.wanshiwu.util.GsonUtil;
import java.lang.reflect.Type;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.api.WQSQServiceParser */
/* loaded from: classes2.dex */
public class WQSQServiceParser extends AbstractIVideoParserWrapper {

    /* renamed from: a */
    public String f31651a = SMTService.class.getName();

    /* renamed from: b */
    public Type f31652b = new TypeToken<WQSQResponse<WQSQCommonVideoResponse>>() { // from class: com.hex.wanshiwu.v2.nidongde.wqsq.api.WQSQServiceParser.1
    }.getType();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper
    /* renamed from: a */
    public Object mo10541a(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper, com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper, com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.AbstractIVideoParserWrapper, com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome search(Retrofit retrofit, String str, String str2) {
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (WQSQVideo wQSQVideo : ((WQSQCommonVideoResponse) ((WQSQResponse) GsonUtil.m14694a(WQSQResponseUtil.m10451b(str2), this.f31652b)).getData()).getLists()) {
            if (wQSQVideo.getNick_name() != null) {
                Video video = new Video();
                video.m31572d(this.f31651a);
                video.m31573c(String.valueOf(wQSQVideo.getId()));
                video.m31571e(wQSQVideo.getName());
                video.m31576a(wQSQVideo.getLogo());
                video.m31574b(String.valueOf(wQSQVideo.getId()));
                video.m31570f(wQSQVideo.getVideo_url());
                arrayList.add(video);
            }
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
