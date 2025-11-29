package tencent.p647u3;

import android.text.TextUtils;
import com.qq.ssw.v2.nidongde.p009hg.api.model.HGPlatformParser;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import tencent.p081bu.Retrofit;
import tencent.p261hk.QiYouServiceParser;
import tencent.p266hp.YouShouParser;
import tencent.p358ko.XiongMaoParser;
import tencent.p483op.ZYDParser;
import tencent.p492p3.JsoupSource;
import tencent.p492p3.MethodSource;
import tencent.p564rd.AVFPlatformParser;
import tencent.p596se.AbstractIVideoParserWrapper;
import tencent.p596se.IVideoParser;
import tencent.p596se.InitParser;
import tencent.p689ve.MaoMiCartoonParser;
import tencent.p689ve.MaoMiNovelParser;
import tencent.p690vf.KHPlatformParser;
import tencent.p720we.MuMuParser;
import tencent.p751xe.NanGuaShiPinParser;
import tencent.p782ye.XingFuBaoParser;

/* renamed from: tencent.u3.d */
/* loaded from: classes.dex */
public class JsoupVideoResponseCoverter extends StringResponseConverter {

    /* renamed from: d */
    public static Map<JsoupSource, IVideoParser> f21035d;

    /* renamed from: b */
    public MethodSource f21036b;

    /* renamed from: c */
    public JsoupSource f21037c;

    static {
        HashMap hashMap = new HashMap();
        f21035d = hashMap;
        hashMap.put(JsoupSource.hg, new HGPlatformParser());
        f21035d.put(JsoupSource.kh, new KHPlatformParser());
        f21035d.put(JsoupSource.zyd, new ZYDParser());
        f21035d.put(JsoupSource.maomi_novel, new MaoMiNovelParser());
        f21035d.put(JsoupSource.maomi_cartoon, new MaoMiCartoonParser());
        f21035d.put(JsoupSource.mumu, new MuMuParser());
        f21035d.put(JsoupSource.nan_gua, new NanGuaShiPinParser());
        f21035d.put(JsoupSource.xing_fu_bao, new XingFuBaoParser());
        f21035d.put(JsoupSource.avf, new AVFPlatformParser());
        f21035d.put(JsoupSource.qi_you, new QiYouServiceParser());
        f21035d.put(JsoupSource.you_shou, new YouShouParser());
        f21035d.put(JsoupSource.xiong_mao_shi_pin, new XiongMaoParser());
    }

    public JsoupVideoResponseCoverter(Retrofit b0Var, MethodSource cVar, JsoupSource aVar) {
        super(b0Var);
        this.f21036b = cVar;
        this.f21037c = aVar;
    }

    @Override // tencent.p647u3.StringResponseConverter
    /* renamed from: b */
    public Object mo3132b(String str) {
        IVideoParser bVar = f21035d.get(this.f21037c);
        if (bVar != null) {
            Retrofit b0Var = this.f21038a;
            if (b0Var != null) {
                String str2 = b0Var.f6245c.f12298i;
                if (!TextUtils.isEmpty(str2)) {
                    MethodSource cVar = this.f21036b;
                    if (cVar == MethodSource.HOME) {
                        return bVar.home(this.f21038a, str2.substring(0, str2.length() - 1), str);
                    }
                    if (cVar == MethodSource.SEARCH) {
                        return bVar.search(this.f21038a, str2.substring(0, str2.length() - 1), str);
                    }
                    if (cVar == MethodSource.DETAILS) {
                        return bVar.details(this.f21038a, str2.substring(0, str2.length() - 1), str);
                    }
                    if (cVar == MethodSource.INIT) {
                        return ((InitParser) bVar).m3514a(this.f21038a, str2.substring(0, str2.length() - 1), str);
                    }
                    if (cVar == MethodSource.EXTEND) {
                        return ((AbstractIVideoParserWrapper) bVar).mo1791b(this.f21038a, str2.substring(0, str2.length() - 1), str);
                    }
                    if (cVar == MethodSource.EXTEND1) {
                        return ((AbstractIVideoParserWrapper) bVar).mo1790c(this.f21038a, str2.substring(0, str2.length() - 1), str);
                    }
                    return null;
                }
                throw new IOException("baseUrl not null");
            }
            throw new IOException("retrofit not null");
        }
        throw new IOException("Parser not found");
    }
}
