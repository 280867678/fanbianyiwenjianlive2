package tencent.p782ye;

import com.qq.ssw.v2.nidongde.engine.xingfubao.model.home.Datum;
import com.qq.ssw.v2.nidongde.engine.xingfubao.model.home.XingFuBaoResponse;
import java.util.ArrayList;
import tencent.p081bu.Retrofit;
import tencent.p127dc.RandomKeywords;
import tencent.p468oa.C4098j;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p596se.IVideoParser;

/* renamed from: tencent.ye.b */
/* loaded from: classes.dex */
public class XingFuBaoParser implements IVideoParser {

    /* renamed from: a */
    public String f26483a = XingFuBaoService.class.getName();

    /* renamed from: b */
    public C4098j f26484b = new C4098j();

    @Override // tencent.p596se.IVideoParser
    public VideoDetails details(Retrofit b0Var, String str, String str2) {
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = this.f26483a;
        String b = RandomKeywords.m9085b();
        String substring = str2.substring(str2.indexOf("http"), str2.lastIndexOf("zhenshi1jidizhiw"));
        bVar.f17651a = "";
        bVar.f17652b = "";
        bVar.f17654d = substring;
        bVar.f17656f = b;
        bVar.f17652b = "";
        cVar.f17659b = bVar;
        cVar.f17658a = true;
        return cVar;
    }

    @Override // tencent.p596se.IVideoParser
    public VideoHome home(Retrofit b0Var, String str, String str2) {
        return null;
    }

    @Override // tencent.p596se.IVideoParser
    public VideoHome search(Retrofit b0Var, String str, String str2) {
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (Datum datum : ((XingFuBaoResponse) this.f26484b.m5369b(str2, XingFuBaoResponse.class)).getData()) {
            Video bVar = new Video();
            bVar.f17655e = this.f26483a;
            bVar.f17651a = String.valueOf(datum.getId());
            bVar.f17652b = datum.getBiaoti();
            bVar.f17653c = datum.getTupian();
            bVar.f17656f = RandomKeywords.m9085b();
            bVar.f17654d = datum.getDizhi();
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }
}
