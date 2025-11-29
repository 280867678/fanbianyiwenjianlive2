package tencent.p689ve;

import com.qq.ssw.v2.nidongde.engine.maomi.model.novel.Data;
import com.qq.ssw.v2.nidongde.engine.maomi.model.novel.MaoMiNovelHomeResponse;
import java.util.ArrayList;
import tencent.p081bu.Retrofit;
import tencent.p468oa.C4098j;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p562rb.OkHttpUtils;
import tencent.p596se.IVideoParser;

/* renamed from: tencent.ve.c */
/* loaded from: classes.dex */
public class MaoMiNovelParser implements IVideoParser {

    /* renamed from: a */
    public String f22595a = MaoMiNovelService.class.getName();

    /* renamed from: b */
    public C4098j f22596b = new C4098j();

    @Override // tencent.p596se.IVideoParser
    public VideoDetails details(Retrofit b0Var, String str, String str2) {
        return null;
    }

    @Override // tencent.p596se.IVideoParser
    public VideoHome home(Retrofit b0Var, String str, String str2) {
        String m = OkHttpUtils.m3782m(str2);
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (Data data : ((MaoMiNovelHomeResponse) this.f22596b.m5369b(m, MaoMiNovelHomeResponse.class)).getData()) {
            Video bVar = new Video();
            bVar.f17655e = this.f22595a;
            bVar.f17651a = String.valueOf(data.getId());
            bVar.f17652b = data.getTitle();
            bVar.f17653c = data.getThumb();
            bVar.f17654d = data.getUrl();
            bVar.f17656f = "";
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    @Override // tencent.p596se.IVideoParser
    public VideoHome search(Retrofit b0Var, String str, String str2) {
        return null;
    }
}
