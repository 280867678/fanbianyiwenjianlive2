package tencent.p044ao;

import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuHotWord;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuHotWordsResponse;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuResponse;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoHotWord;
import java.util.ArrayList;
import java.util.List;
import tencent.p331js.RxJavaPlugins;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ao.k */
/* loaded from: classes.dex */
public final /* synthetic */ class C0952k implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C0952k f5610a = new C0952k();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        XiaoHuangShuResponse xiaoHuangShuResponse = (XiaoHuangShuResponse) obj;
        int i = C0953m.f5611n0;
        C5964j.m2153e(xiaoHuangShuResponse, "it");
        List<XiaoHuangShuHotWord> list = ((XiaoHuangShuHotWordsResponse) xiaoHuangShuResponse.getData()).getList();
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(list, 10));
        for (XiaoHuangShuHotWord xiaoHuangShuHotWord : list) {
            arrayList.add(new YaBoHotWord(xiaoHuangShuHotWord.getTitle()));
        }
        return arrayList;
    }
}
