package tencent.p266hp;

import android.net.Uri;
import com.qq.ssw.v2.nidongde.youshou.api.YouShouService;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouResponse;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouVideo;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouVideoDetail;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouVideoDetailContent;
import java.lang.reflect.Type;
import java.util.ArrayList;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1515a1;
import tencent.p421mp.YouShouDecryptUtil;
import tencent.p421mp.YouShouVideoExtractor;
import tencent.p468oa.C4098j;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p596se.IVideoParser;
import tencent.p654ua.TypeToken;
import tencent.p703vs.C5964j;

/* renamed from: tencent.hp.g */
/* loaded from: classes.dex */
public class YouShouParser implements IVideoParser {

    /* renamed from: a */
    public String f10411a = YouShouService.class.getName();

    /* renamed from: b */
    public C4098j f10412b = new C4098j();

    /* renamed from: c */
    public final Type f10413c = new C2344a(this).getType();

    /* renamed from: d */
    public final Type f10414d = new C2345b(this).getType();

    /* compiled from: YouShouParser.java */
    /* renamed from: tencent.hp.g$a */
    /* loaded from: classes.dex */
    public class C2344a extends TypeToken<YouShouResponse<YouShouVideoDetail>> {
        public C2344a(YouShouParser gVar) {
        }
    }

    /* compiled from: YouShouParser.java */
    /* renamed from: tencent.hp.g$b */
    /* loaded from: classes.dex */
    public class C2345b extends TypeToken<YouShouResponse<YouShouVideoDetail>> {
        public C2345b(YouShouParser gVar) {
        }
    }

    @Override // tencent.p596se.IVideoParser
    public VideoDetails details(Retrofit b0Var, String str, String str2) {
        YouShouVideoDetailContent video = ((YouShouVideoDetail) ((YouShouResponse) this.f10412b.m5368c(YouShouDecryptUtil.m6997a(C1515a1.f7523f, C1515a1.f7522e, str2), this.f10413c)).getData()).getVideo();
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = this.f10411a;
        bVar.f17651a = video.getId();
        bVar.f17652b = video.getTitle();
        bVar.f17654d = Uri.parse(YouShouVideoExtractor.m6995a(video.getQuality_m())).getPath();
        bVar.f17656f = "";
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
        String a = YouShouDecryptUtil.m6997a(C1515a1.f7523f, C1515a1.f7522e, str2);
        VideoHome dVar = new VideoHome();
        ArrayList arrayList = new ArrayList();
        for (YouShouVideo youShouVideo : ((YouShouVideoDetail) ((YouShouResponse) this.f10412b.m5368c(a, this.f10414d)).getData()).getVideo().getActor()) {
            if (youShouVideo.isNotAd()) {
                Video bVar = new Video();
                bVar.f17655e = this.f10411a;
                bVar.f17651a = youShouVideo.getVid();
                bVar.f17652b = youShouVideo.getName();
                String pic = youShouVideo.getPic();
                C5964j.m2153e(pic, "originalImgPath");
                bVar.f17653c = "YOUSHOU211110:" + ((Object) C1515a1.f7519b) + '/' + pic;
                bVar.f17656f = "";
                bVar.f17654d = "";
                arrayList.add(bVar);
            }
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }
}
