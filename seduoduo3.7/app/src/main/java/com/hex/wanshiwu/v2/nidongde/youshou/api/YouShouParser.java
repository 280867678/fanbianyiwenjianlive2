package com.hex.wanshiwu.v2.nidongde.youshou.api;

import android.net.Uri;
import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.engine.IVideoParser;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouResponse;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouVideo;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouVideoDetail;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouVideoDetailContent;
import com.hex.wanshiwu.v2.nidongde.youshou.util.YouShouDecryptUtil;
import com.hex.wanshiwu.v2.nidongde.youshou.util.YouShouImgUtil;
import com.hex.wanshiwu.v2.nidongde.youshou.util.YouShouVideoExtractor;
import java.lang.reflect.Type;
import java.util.ArrayList;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.api.YouShouParser */
/* loaded from: classes2.dex */
public class YouShouParser implements IVideoParser {

    /* renamed from: a */
    public String f32078a = YouShouService.class.getName();

    /* renamed from: b */
    public Gson f32079b = new Gson();

    /* renamed from: c */
    public final Type f32080c = new TypeToken<YouShouResponse<YouShouVideoDetail>>() { // from class: com.hex.wanshiwu.v2.nidongde.youshou.api.YouShouParser.1
    }.getType();

    /* renamed from: d */
    public final Type f32081d = new TypeToken<YouShouResponse<YouShouVideoDetail>>() { // from class: com.hex.wanshiwu.v2.nidongde.youshou.api.YouShouParser.2
    }.getType();

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoDetails details(Retrofit retrofit, String str, String str2) {
        YouShouVideoDetailContent video = ((YouShouVideoDetail) ((YouShouResponse) this.f32079b.m15431a(YouShouDecryptUtil.m9455a(AppConst.YouShouConfig.f28995f, AppConst.YouShouConfig.f28994e, str2), this.f32080c)).getData()).getVideo();
        VideoDetails videoDetails = new VideoDetails();
        Video video2 = new Video();
        video2.m31572d(this.f32078a);
        video2.m31573c(video.getId());
        video2.m31571e(video.getTitle());
        video2.m31570f(Uri.parse(YouShouVideoExtractor.f32107a.m9438c(video.getQuality_m())).getPath());
        video2.m31574b("");
        videoDetails.m31568a(video2);
        videoDetails.m31566a(true);
        return videoDetails;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome home(Retrofit retrofit, String str, String str2) {
        return null;
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.engine.IVideoParser
    public VideoHome search(Retrofit retrofit, String str, String str2) {
        String a = YouShouDecryptUtil.m9455a(AppConst.YouShouConfig.f28995f, AppConst.YouShouConfig.f28994e, str2);
        VideoHome videoHome = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (YouShouVideo youShouVideo : ((YouShouVideoDetail) ((YouShouResponse) this.f32079b.m15431a(a, this.f32081d)).getData()).getVideo().getActor()) {
            if (youShouVideo.isNotAd()) {
                Video video = new Video();
                video.m31572d(this.f32078a);
                video.m31573c(youShouVideo.getVid());
                video.m31571e(youShouVideo.getName());
                video.m31576a(YouShouImgUtil.f32106a.m9443b(youShouVideo.getPic()));
                video.m31574b("");
                video.m31570f("");
                arrayList.add(video);
            }
        }
        videoHome.m31563a(arrayList);
        videoHome.m31562a(true);
        return videoHome;
    }
}
