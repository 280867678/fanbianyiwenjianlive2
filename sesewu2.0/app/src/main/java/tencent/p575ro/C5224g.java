package tencent.p575ro;

import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoHotWord;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoHotWordsResponse;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoHotWord;
import java.util.ArrayList;
import java.util.List;
import tencent.p331js.RxJavaPlugins;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ro.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C5224g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5224g f20031a = new C5224g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        XiongMaoResponse xiongMaoResponse = (XiongMaoResponse) obj;
        int i = C5229m.f20036n0;
        C5964j.m2153e(xiongMaoResponse, "it");
        List<XiongMaoHotWord> words = ((XiongMaoHotWordsResponse) xiongMaoResponse.getData()).getWords();
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(words, 10));
        for (XiongMaoHotWord xiongMaoHotWord : words) {
            arrayList.add(new YaBoHotWord(xiongMaoHotWord.getContent()));
        }
        return arrayList;
    }
}
