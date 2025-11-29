package tencent.p483op;

import com.qq.ssw.v2.nidongde.zyd.api.ZYDService;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDCommonResponse;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDResponse;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDVideo;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDVideoDetail;
import java.lang.reflect.Type;
import java.util.ArrayList;
import tencent.p081bu.Retrofit;
import tencent.p468oa.C4098j;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p596se.IVideoParser;
import tencent.p605sn.XJUtil;
import tencent.p654ua.TypeToken;

/* renamed from: tencent.op.c */
/* loaded from: classes.dex */
public class ZYDParser implements IVideoParser {

    /* renamed from: a */
    public String f16543a = ZYDService.class.getName();

    /* renamed from: b */
    public C4098j f16544b = new C4098j();

    /* renamed from: c */
    public final Type f16545c = new C4207a(this).getType();

    /* renamed from: d */
    public final Type f16546d = new C4208b(this).getType();

    /* compiled from: ZYDParser.java */
    /* renamed from: tencent.op.c$a */
    /* loaded from: classes.dex */
    public class C4207a extends TypeToken<ZYDResponse<ZYDVideoDetail>> {
        public C4207a(ZYDParser cVar) {
        }
    }

    /* compiled from: ZYDParser.java */
    /* renamed from: tencent.op.c$b */
    /* loaded from: classes.dex */
    public class C4208b extends TypeToken<ZYDResponse<ZYDCommonResponse>> {
        public C4208b(ZYDParser cVar) {
        }
    }

    @Override // tencent.p596se.IVideoParser
    public VideoDetails details(Retrofit b0Var, String str, String str2) {
        ZYDVideoDetail zYDVideoDetail = (ZYDVideoDetail) ((ZYDResponse) this.f16544b.m5368c(XJUtil.m3470h(str2, "AbpDspjkVNnnXVwg", "tSKANBW7rhGW5hN3"), this.f16545c)).getData();
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = this.f16543a;
        bVar.f17651a = String.valueOf(zYDVideoDetail.getInfo().getId());
        bVar.f17652b = zYDVideoDetail.getInfo().getTitle();
        bVar.f17654d = zYDVideoDetail.getInfo().getPath();
        bVar.f17656f = String.valueOf(zYDVideoDetail.getInfo().getId());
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
        String h = XJUtil.m3470h(str2, "AbpDspjkVNnnXVwg", "tSKANBW7rhGW5hN3");
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (ZYDVideo zYDVideo : ((ZYDCommonResponse) ((ZYDResponse) this.f16544b.m5368c(h, this.f16546d)).getData()).getVideoList()) {
            Video bVar = new Video();
            bVar.f17655e = this.f16543a;
            bVar.f17651a = String.valueOf(zYDVideo.getId());
            bVar.f17652b = zYDVideo.getTitle();
            bVar.f17653c = zYDVideo.getThumb();
            bVar.f17656f = String.valueOf(zYDVideo.getId());
            bVar.f17654d = "";
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }
}
