package tencent.p358ko;

import com.qq.ssw.v2.nidongde.xiongmao.api.XiongMaoService;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import tencent.p081bu.Retrofit;
import tencent.p468oa.C4098j;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p596se.IVideoParser;
import tencent.p654ua.TypeToken;
import tencent.p703vs.C5964j;

/* renamed from: tencent.ko.c */
/* loaded from: classes.dex */
public class XiongMaoParser implements IVideoParser {

    /* renamed from: a */
    public String f12948a = XiongMaoService.class.getName();

    /* renamed from: b */
    public C4098j f12949b = new C4098j();

    /* renamed from: c */
    public final Type f12950c = new C2981a(this).getType();

    /* compiled from: XiongMaoParser.java */
    /* renamed from: tencent.ko.c$a */
    /* loaded from: classes.dex */
    public class C2981a extends TypeToken<XiongMaoResponse<List<XiongMaoVideo>>> {
        public C2981a(XiongMaoParser cVar) {
        }
    }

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
        for (XiongMaoVideo xiongMaoVideo : (List) ((XiongMaoResponse) this.f12949b.m5368c(str2, this.f12950c)).getData()) {
            if (xiongMaoVideo.getCanPlay()) {
                Video bVar = new Video();
                bVar.f17655e = this.f12948a;
                bVar.f17651a = String.valueOf(xiongMaoVideo.getId());
                bVar.f17652b = xiongMaoVideo.getTitle();
                String img = xiongMaoVideo.getImg();
                C5964j.m2153e(img, "originalImgPath");
                bVar.f17653c = C5964j.m2149i("XIONGMAO211120:", img);
                bVar.f17656f = String.valueOf(xiongMaoVideo.getId());
                bVar.f17654d = xiongMaoVideo.getUrl();
                arrayList.add(bVar);
            }
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }
}
