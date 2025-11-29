package com.hex.wanshiwu.v2.nidongde.fiftygrey.api;

import com.fanchen.imovie.entity.Video;
import com.fanchen.imovie.entity.VideoDetails;
import com.fanchen.imovie.entity.VideoHome;
import com.google.gson.Gson;
import com.hex.wanshiwu.v2.core.glide.p347fg.FGImageUtil;
import com.hex.wanshiwu.v2.nidongde.engine.AbstractIVideoParserWrapper;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGDecryptResponse;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGSearchResult;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGSearchResultType;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGVideo;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.util.FGDecrypt;
import com.hex.wanshiwu.util.GsonUtil;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Retrofit;

/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.api.FGServiceParser */
/* loaded from: classes2.dex */
public class FGServiceParser extends AbstractIVideoParserWrapper {

    /* renamed from: a */
    public String f29713a = FGService.class.getName();

    /* renamed from: b */
    public Gson f29714b = new Gson();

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
        try {
            VideoHome videoHome = new VideoHome();
            ArrayList arrayList = new ArrayList();
            for (FGVideo fGVideo : ((FGSearchResult) ((FGDecryptResponse) GsonUtil.m14694a(FGDecrypt.m13584c(new JSONObject(str2).getString("data")), new FGSearchResultType().getType())).getData()).getList()) {
                if (fGVideo.getIsfree() == 1) {
                    Video video = new Video();
                    video.m31572d(this.f29713a);
                    video.m31573c(String.valueOf(fGVideo.getId()));
                    video.m31571e(fGVideo.getTitle());
                    video.m31576a(FGImageUtil.m14582b(fGVideo.getThumb_cover()));
                    video.m31574b("");
                    video.m31570f(fGVideo.getSource_240());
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
