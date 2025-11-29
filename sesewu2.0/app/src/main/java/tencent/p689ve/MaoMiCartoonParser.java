package tencent.p689ve;

import com.qq.ssw.v2.nidongde.engine.maomi.model.cartoon.response.category.MaoMiCartoonCategoryResponse;
import com.qq.ssw.v2.nidongde.engine.maomi.model.cartoon.response.detail.MaoMiCartoonDetailResponse;
import com.qq.ssw.v2.nidongde.engine.maomi.model.cartoon.response.home.DataX;
import com.qq.ssw.v2.nidongde.engine.maomi.model.cartoon.response.home.MaoMiCartoonHomeResponse;
import java.util.ArrayList;
import tencent.p081bu.Retrofit;
import tencent.p468oa.C4098j;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p562rb.OkHttpUtils;
import tencent.p596se.AbstractIVideoParserWrapper;

/* renamed from: tencent.ve.a */
/* loaded from: classes.dex */
public class MaoMiCartoonParser extends AbstractIVideoParserWrapper {

    /* renamed from: a */
    public String f22593a = MaoMiCartoonService.class.getName();

    /* renamed from: b */
    public C4098j f22594b = new C4098j();

    @Override // tencent.p596se.AbstractIVideoParserWrapper
    /* renamed from: b */
    public Object mo1791b(Retrofit b0Var, String str, String str2) {
        return (MaoMiCartoonCategoryResponse) this.f22594b.m5369b(OkHttpUtils.m3782m(str2), MaoMiCartoonCategoryResponse.class);
    }

    @Override // tencent.p596se.AbstractIVideoParserWrapper
    /* renamed from: c */
    public Object mo1790c(Retrofit b0Var, String str, String str2) {
        return this.f22594b.m5369b(OkHttpUtils.m3782m(str2), MaoMiCartoonDetailResponse.class);
    }

    @Override // tencent.p596se.AbstractIVideoParserWrapper, tencent.p596se.IVideoParser
    public VideoDetails details(Retrofit b0Var, String str, String str2) {
        return null;
    }

    @Override // tencent.p596se.AbstractIVideoParserWrapper, tencent.p596se.IVideoParser
    public VideoHome home(Retrofit b0Var, String str, String str2) {
        String m = OkHttpUtils.m3782m(str2);
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (DataX dataX : ((MaoMiCartoonHomeResponse) this.f22594b.m5369b(m, MaoMiCartoonHomeResponse.class)).getData().getData()) {
            Video bVar = new Video();
            bVar.f17655e = this.f22593a;
            bVar.f17651a = String.valueOf(dataX.getId());
            bVar.f17652b = dataX.getTitle();
            bVar.f17653c = dataX.getThumb();
            bVar.f17654d = "";
            bVar.f17656f = "";
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }

    @Override // tencent.p596se.AbstractIVideoParserWrapper, tencent.p596se.IVideoParser
    public VideoHome search(Retrofit b0Var, String str, String str2) {
        return null;
    }
}
