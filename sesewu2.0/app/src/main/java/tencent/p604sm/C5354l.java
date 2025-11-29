package tencent.p604sm;

import com.qq.ssw.v2.api.model.ADModel;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import java.util.List;
import java.util.function.Consumer;
import tencent.p173eq.ADBanner;

/* compiled from: VideoDetailsActivityV2.java */
/* renamed from: tencent.sm.l */
/* loaded from: classes.dex */
public class C5354l implements Consumer<ADModel> {

    /* renamed from: a */
    public final /* synthetic */ List f20359a;

    public C5354l(VideoDetailsActivityV2 videoDetailsActivityV2, List list) {
        this.f20359a = list;
    }

    @Override // java.util.function.Consumer
    public void accept(ADModel aDModel) {
        ADModel aDModel2 = aDModel;
        this.f20359a.add(new ADBanner(aDModel2.getIcon(), aDModel2.getHref()));
    }
}
