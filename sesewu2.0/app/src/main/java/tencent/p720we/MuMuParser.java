package tencent.p720we;

import com.qq.ssw.v2.nidongde.engine.maomi.model.cartoon.response.category.MaoMiCartoonCategoryResponse;
import com.qq.ssw.v2.nidongde.engine.maomi.model.cartoon.response.detail.MaoMiCartoonDetailResponse;
import tencent.p081bu.Retrofit;
import tencent.p468oa.C4098j;
import tencent.p523q3.VideoDetails;
import tencent.p523q3.VideoHome;
import tencent.p562rb.OkHttpUtils;
import tencent.p596se.AbstractIVideoParserWrapper;

/* renamed from: tencent.we.b */
/* loaded from: classes.dex */
public class MuMuParser extends AbstractIVideoParserWrapper {

    /* renamed from: a */
    public String f23731a = MuMuService.class.getName();

    /* renamed from: b */
    public C4098j f23732b = new C4098j();

    @Override // tencent.p596se.AbstractIVideoParserWrapper
    /* renamed from: b */
    public Object mo1791b(Retrofit b0Var, String str, String str2) {
        return (MaoMiCartoonCategoryResponse) this.f23732b.m5369b(OkHttpUtils.m3782m(str2), MaoMiCartoonCategoryResponse.class);
    }

    @Override // tencent.p596se.AbstractIVideoParserWrapper
    /* renamed from: c */
    public Object mo1790c(Retrofit b0Var, String str, String str2) {
        return this.f23732b.m5369b(OkHttpUtils.m3782m(str2), MaoMiCartoonDetailResponse.class);
    }

    @Override // tencent.p596se.AbstractIVideoParserWrapper, tencent.p596se.IVideoParser
    public VideoDetails details(Retrofit b0Var, String str, String str2) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008d  */
    @Override // tencent.p596se.AbstractIVideoParserWrapper, tencent.p596se.IVideoParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public tencent.p523q3.VideoHome home(tencent.p081bu.Retrofit r9, java.lang.String r10, java.lang.String r11) {
        /*
            r8 = this;
            java.lang.String r9 = "625202f9149maomi"
            java.lang.String r10 = "5efd3f6060emaomi"
            r0 = 2
            byte[] r1 = new byte[r0]
            r2 = 0
            if (r11 != 0) goto Lb
            goto L56
        Lb:
            int r3 = r11.length()     // Catch: java.lang.Exception -> L52
            if (r3 < r0) goto L56
            java.lang.String r11 = r11.toLowerCase()     // Catch: java.lang.Exception -> L52
            int r3 = r11.length()     // Catch: java.lang.Exception -> L52
            int r3 = r3 / r0
            byte[] r4 = new byte[r3]     // Catch: java.lang.Exception -> L52
            r5 = r2
        L1d:
            if (r5 >= r3) goto L35
            int r6 = r5 * 2
            int r7 = r6 + 2
            java.lang.String r6 = r11.substring(r6, r7)     // Catch: java.lang.Exception -> L52
            r7 = 16
            int r6 = java.lang.Integer.parseInt(r6, r7)     // Catch: java.lang.Exception -> L52
            r6 = r6 & 255(0xff, float:3.57E-43)
            byte r6 = (byte) r6     // Catch: java.lang.Exception -> L52
            r4[r5] = r6     // Catch: java.lang.Exception -> L52
            int r5 = r5 + 1
            goto L1d
        L35:
            javax.crypto.spec.SecretKeySpec r9 = tencent.p720we.MuMu.m1793a(r9)     // Catch: java.lang.Exception -> L4b
            java.lang.String r11 = "AES/CBC/PKCS5Padding"
            javax.crypto.Cipher r11 = javax.crypto.Cipher.getInstance(r11)     // Catch: java.lang.Exception -> L4b
            javax.crypto.spec.IvParameterSpec r10 = tencent.p720we.MuMu.m1792b(r10)     // Catch: java.lang.Exception -> L4b
            r11.init(r0, r9, r10)     // Catch: java.lang.Exception -> L4b
            byte[] r9 = r11.doFinal(r4)     // Catch: java.lang.Exception -> L4b
            goto L50
        L4b:
            r9 = move-exception
            r9.printStackTrace()     // Catch: java.lang.Exception -> L52
            r9 = 0
        L50:
            r1 = r9
            goto L56
        L52:
            r9 = move-exception
            r9.printStackTrace()
        L56:
            java.lang.String r9 = ""
            if (r1 == 0) goto L66
            java.lang.String r10 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> L62
            java.lang.String r11 = "UTF-8"
            r10.<init>(r1, r11)     // Catch: java.io.UnsupportedEncodingException -> L62
            goto L67
        L62:
            r10 = move-exception
            r10.printStackTrace()
        L66:
            r10 = r9
        L67:
            tencent.oa.j r11 = r8.f23732b
            java.lang.Class<com.qq.ssw.v2.nidongde.engine.mumu.model.home.MuMuHomeResponse> r0 = com.p003qq.ssw.p004v2.nidongde.engine.mumu.model.home.MuMuHomeResponse.class
            java.lang.Object r10 = r11.m5369b(r10, r0)
            com.qq.ssw.v2.nidongde.engine.mumu.model.home.MuMuHomeResponse r10 = (com.p003qq.ssw.p004v2.nidongde.engine.mumu.model.home.MuMuHomeResponse) r10
            tencent.q3.d r11 = new tencent.q3.d
            r11.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.qq.ssw.v2.nidongde.engine.mumu.model.home.Data r10 = r10.getData()
            java.util.List r10 = r10.getList()
            java.util.Iterator r10 = r10.iterator()
        L87:
            boolean r1 = r10.hasNext()
            if (r1 == 0) goto Le2
            java.lang.Object r1 = r10.next()
            com.qq.ssw.v2.nidongde.engine.mumu.model.home.MuMuPic r1 = (com.p003qq.ssw.p004v2.nidongde.engine.mumu.model.home.MuMuPic) r1
            tencent.q3.b r3 = new tencent.q3.b
            r3.<init>()
            java.lang.String r4 = r8.f23731a
            r3.f17655e = r4
            java.lang.String r4 = r1.getMc_id()
            r3.f17651a = r4
            java.lang.String r4 = r1.getMp_title()
            r3.f17652b = r4
            java.util.List r4 = r1.getMp_content()
            java.lang.Object r4 = r4.get(r2)
            java.lang.String r4 = (java.lang.String) r4
            r3.f17653c = r4
            r3.f17654d = r9
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.util.List r1 = r1.getMp_content()
            java.util.Iterator r1 = r1.iterator()
        Lc3:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto Ld8
            java.lang.Object r5 = r1.next()
            java.lang.String r5 = (java.lang.String) r5
            r4.append(r5)
            java.lang.String r5 = ","
            r4.append(r5)
            goto Lc3
        Ld8:
            java.lang.String r1 = r4.toString()
            r3.f17656f = r1
            r0.add(r3)
            goto L87
        Le2:
            r11.m4734a(r0)
            r9 = 1
            r11.f17660a = r9
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p720we.MuMuParser.home(tencent.bu.b0, java.lang.String, java.lang.String):tencent.q3.d");
    }

    @Override // tencent.p596se.AbstractIVideoParserWrapper, tencent.p596se.IVideoParser
    public VideoHome search(Retrofit b0Var, String str, String str2) {
        return null;
    }
}
