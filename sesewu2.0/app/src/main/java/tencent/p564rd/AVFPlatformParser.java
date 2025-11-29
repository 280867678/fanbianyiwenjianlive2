package tencent.p564rd;

import com.qq.ssw.v2.nidongde.avfan.api.AVFService;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFEncryptResponse;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFSearchVideosResponse;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFSearchVideosResponseType;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFVideo;
import java.util.ArrayList;
import tencent.p081bu.Retrofit;
import tencent.p468oa.C4098j;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p596se.IVideoParser;

/* renamed from: tencent.rd.c */
/* loaded from: classes.dex */
public class AVFPlatformParser implements IVideoParser {

    /* renamed from: a */
    public String f19872a = AVFService.class.getName();

    /* renamed from: b */
    public C4098j f19873b = new C4098j();

    @Override // tencent.p596se.IVideoParser
    public VideoDetails details(Retrofit b0Var, String str, String str2) {
        return null;
    }

    @Override // tencent.p596se.IVideoParser
    public VideoHome home(Retrofit b0Var, String str, String str2) {
        return null;
    }

    @Override // tencent.p596se.IVideoParser
    public VideoHome search(Retrofit b0Var, String str, String str2) {
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (AVFVideo aVFVideo : ((AVFSearchVideosResponse) ((AVFEncryptResponse) this.f19873b.m5369b(str2, AVFEncryptResponse.class)).deserialization(new AVFSearchVideosResponseType())).getList()) {
            Video bVar = new Video();
            bVar.f17655e = this.f19872a;
            bVar.f17651a = aVFVideo.getId();
            bVar.f17652b = aVFVideo.getTitle();
            bVar.f17653c = aVFVideo.getVideoImg();
            bVar.f17656f = aVFVideo.getKw();
            bVar.f17654d = aVFVideo.getPlayUrl();
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }
}
