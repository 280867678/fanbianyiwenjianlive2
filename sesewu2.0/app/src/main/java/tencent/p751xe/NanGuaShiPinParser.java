package tencent.p751xe;

import com.qq.ssw.v2.nidongde.engine.aiqu.model.response.home.AiQuHomeResponse;
import com.qq.ssw.v2.nidongde.engine.aiqu.model.response.home.Datum;
import com.qq.ssw.v2.nidongde.engine.aiqu.model.response.search.AiQuSearchResponse;
import java.util.ArrayList;
import tencent.p081bu.Retrofit;
import tencent.p127dc.RandomKeywords;
import tencent.p468oa.C4098j;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p596se.IVideoParser;

/* renamed from: tencent.xe.b */
/* loaded from: classes.dex */
public class NanGuaShiPinParser implements IVideoParser {

    /* renamed from: a */
    public String f25416a = NanGuaService.class.getName();

    /* renamed from: b */
    public C4098j f25417b = new C4098j();

    @Override // tencent.p596se.IVideoParser
    public VideoDetails details(Retrofit b0Var, String str, String str2) {
        return null;
    }

    @Override // tencent.p596se.IVideoParser
    public VideoHome home(Retrofit b0Var, String str, String str2) {
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (Datum datum : ((AiQuHomeResponse) this.f25417b.m5369b(str2, AiQuHomeResponse.class)).getData()) {
            Video bVar = new Video();
            bVar.f17655e = this.f25416a;
            bVar.f17651a = String.valueOf(datum.getId());
            bVar.f17652b = datum.getName();
            bVar.f17653c = datum.getCover();
            bVar.f17656f = RandomKeywords.m9085b();
            bVar.f17654d = datum.getVideoUrl();
            arrayList.add(bVar);
        }
        arrayList.remove(arrayList.size() - 1);
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    @Override // tencent.p596se.IVideoParser
    public VideoHome search(Retrofit b0Var, String str, String str2) {
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (com.qq.ssw.v2.nidongde.engine.aiqu.model.response.search.Datum datum : ((AiQuSearchResponse) this.f25417b.m5369b(str2, AiQuSearchResponse.class)).getData()) {
            Video bVar = new Video();
            bVar.f17655e = this.f25416a;
            bVar.f17651a = String.valueOf(datum.getId());
            bVar.f17652b = datum.getName();
            bVar.f17653c = datum.getCover();
            bVar.f17656f = RandomKeywords.m9085b();
            bVar.f17654d = datum.getVideoUrl();
            arrayList.add(bVar);
        }
        arrayList.remove(arrayList.size() - 1);
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }
}
