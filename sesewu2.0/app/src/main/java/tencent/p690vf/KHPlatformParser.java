package tencent.p690vf;

import android.net.Uri;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHCollectionContentResponse;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHResponse;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHVideo;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHVideoLabel;
import java.lang.reflect.Type;
import java.util.ArrayList;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1541m;
import tencent.p195fg.KHApiDecrypt;
import tencent.p195fg.KHM3U8Encrypt;
import tencent.p468oa.C4098j;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p596se.IVideoParser;
import tencent.p654ua.TypeToken;

/* renamed from: tencent.vf.c */
/* loaded from: classes.dex */
public class KHPlatformParser implements IVideoParser {

    /* renamed from: a */
    public final String f22605a = KHPlatformService.class.getName();

    /* renamed from: b */
    public C4098j f22606b = new C4098j();

    /* renamed from: c */
    public final Type f22607c = new C5874a(this).getType();

    /* renamed from: d */
    public final Type f22608d = new C5875b(this).getType();

    /* compiled from: KHPlatformParser.java */
    /* renamed from: tencent.vf.c$a */
    /* loaded from: classes.dex */
    public class C5874a extends TypeToken<KHResponse<KHVideo>> {
        public C5874a(KHPlatformParser cVar) {
        }
    }

    /* compiled from: KHPlatformParser.java */
    /* renamed from: tencent.vf.c$b */
    /* loaded from: classes.dex */
    public class C5875b extends TypeToken<KHResponse<KHCollectionContentResponse>> {
        public C5875b(KHPlatformParser cVar) {
        }
    }

    @Override // tencent.p596se.IVideoParser
    public VideoDetails details(Retrofit b0Var, String str, String str2) {
        KHVideo kHVideo = (KHVideo) ((KHResponse) this.f22606b.m5368c(KHApiDecrypt.m8569a(str2), this.f22607c)).getData();
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = this.f22605a;
        bVar.f17651a = kHVideo.getId();
        bVar.f17652b = kHVideo.getTitle();
        String url = kHVideo.getUrl();
        String str3 = C1541m.f7644d + Uri.parse(url).getPath();
        char[] cArr = KHM3U8Encrypt.f9278a;
        try {
            String[] split = str3.split("//");
            if (split != null && split.length > 1) {
                String str4 = split[1];
                String substring = str4.substring(str4.indexOf("/"), str4.length());
                String valueOf = String.valueOf(System.currentTimeMillis() / 1000);
                str3 = str3 + "?md5hash=" + KHM3U8Encrypt.m8566b("y3Zt2Cn3lnKUKxqtOdC7qgdqd2nG3k5C" + substring + valueOf) + "&timestamp=" + valueOf;
            }
        } catch (Exception unused) {
        }
        bVar.f17654d = str3;
        StringBuilder sb = new StringBuilder();
        sb.append(kHVideo.getId());
        sb.append(",");
        sb.append(kHVideo.getChannelId());
        sb.append(",");
        if (kHVideo.getLableList() != null) {
            for (KHVideoLabel kHVideoLabel : kHVideo.getLableList()) {
                sb.append(kHVideoLabel.getLableId());
                sb.append(",");
            }
        }
        bVar.f17656f = sb.toString();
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
        for (KHVideo kHVideo : ((KHCollectionContentResponse) ((KHResponse) this.f22606b.m5368c(KHApiDecrypt.m8569a(str2), this.f22608d)).getData()).getRecords()) {
            Video bVar = new Video();
            bVar.f17655e = this.f22605a;
            bVar.f17651a = kHVideo.getId();
            bVar.f17652b = kHVideo.getTitle();
            bVar.f17653c = kHVideo.getCover();
            bVar.f17656f = "";
            bVar.f17654d = "";
            arrayList.add(bVar);
        }
        dVar.m4734a(arrayList);
        dVar.f17660a = true;
        return dVar;
    }
}
