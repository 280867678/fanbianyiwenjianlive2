package tencent.p261hk;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.qiyou.api.QiYouService;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouDetailResponse;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouPlayUrl;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouVideo;
import java.lang.reflect.Type;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import tencent.p081bu.Retrofit;
import tencent.p292ik.QiYouUserExpiredEvent;
import tencent.p468oa.C4098j;
import tencent.p523q3.Video;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p562rb.OkHttpUtils;
import tencent.p596se.AbstractIVideoParserWrapper;
import tencent.p654ua.TypeToken;
import tencent.p686vb.GsonUtil;
import tencent.p735wt.C6308c;

/* renamed from: tencent.hk.b */
/* loaded from: classes.dex */
public class QiYouServiceParser extends AbstractIVideoParserWrapper {

    /* renamed from: a */
    public String f10359a = QiYouService.class.getName();

    /* renamed from: b */
    public C4098j f10360b = new C4098j();

    /* renamed from: c */
    public Type f10361c = new C2320a(this).getType();

    /* renamed from: d */
    public Type f10362d = new C2321b(this).getType();

    /* compiled from: QiYouServiceParser.java */
    /* renamed from: tencent.hk.b$a */
    /* loaded from: classes.dex */
    public class C2320a extends TypeToken<KSResponse<QiYouPlayUrl>> {
        public C2320a(QiYouServiceParser bVar) {
        }
    }

    /* compiled from: QiYouServiceParser.java */
    /* renamed from: tencent.hk.b$b */
    /* loaded from: classes.dex */
    public class C2321b extends TypeToken<KSResponse<QiYouDetailResponse>> {
        public C2321b(QiYouServiceParser bVar) {
        }
    }

    @Override // tencent.p596se.AbstractIVideoParserWrapper
    /* renamed from: b */
    public Object mo1791b(Retrofit b0Var, String str, String str2) {
        return null;
    }

    @Override // tencent.p596se.AbstractIVideoParserWrapper, tencent.p596se.IVideoParser
    public VideoDetails details(Retrofit b0Var, String str, String str2) {
        try {
            str2 = OkHttpUtils.m3781n(new JSONObject(str2).getString("data"), "e79465cfbb39cjdusihcuekd3b066a6e");
        } catch (Exception unused) {
        }
        VideoDetails cVar = new VideoDetails();
        Video bVar = new Video();
        bVar.f17655e = this.f10359a;
        bVar.f17651a = "";
        bVar.f17652b = "";
        String playUrl = ((QiYouPlayUrl) ((KSResponse) this.f10360b.m5368c(str2, this.f10361c)).getData()).getPlayUrl();
        C6308c.m1725b().m1721f(new QiYouUserExpiredEvent());
        bVar.f17654d = playUrl;
        bVar.f17656f = "";
        cVar.f17659b = bVar;
        cVar.f17658a = !playUrl.isEmpty();
        return cVar;
    }

    @Override // tencent.p596se.AbstractIVideoParserWrapper, tencent.p596se.IVideoParser
    public VideoHome home(Retrofit b0Var, String str, String str2) {
        return null;
    }

    @Override // tencent.p596se.AbstractIVideoParserWrapper, tencent.p596se.IVideoParser
    public VideoHome search(Retrofit b0Var, String str, String str2) {
        try {
            VideoHome dVar = new VideoHome();
            ArrayList arrayList = new ArrayList();
            for (QiYouVideo qiYouVideo : ((QiYouDetailResponse) ((KSResponse) GsonUtil.m2230b(OkHttpUtils.m3781n(new JSONObject(str2).getString("data"), "e79465cfbb39cjdusihcuekd3b066a6e"), this.f10362d)).getData()).getAv_list()) {
                if (qiYouVideo.getCanPlay()) {
                    Video bVar = new Video();
                    bVar.f17655e = this.f10359a;
                    bVar.f17651a = String.valueOf(qiYouVideo.getId());
                    bVar.f17652b = qiYouVideo.getTitle();
                    bVar.f17653c = "KS_IMG:" + qiYouVideo.getImgUrl();
                    bVar.f17656f = String.valueOf(qiYouVideo.getId());
                    bVar.f17654d = qiYouVideo.getPlayUrl();
                    arrayList.add(bVar);
                }
            }
            dVar.m4734a(arrayList);
            dVar.f17660a = true;
            return dVar;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }
}
