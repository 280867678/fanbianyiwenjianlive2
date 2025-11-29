package tencent.p445ni;

import com.qq.ssw.v2.nidongde.manmanlu.api.model.adapter.ManManLuChapterPicRequest;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuComic;
import java.util.ArrayList;
import java.util.List;
import tencent.p331js.RxJavaPlugins;
import tencent.p410me.ComicChapter;
import tencent.p583s1.outline;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ni.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C3481d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C3481d f14876a = new C3481d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List<ManManLuComic> list = (List) obj;
        C5964j.m2153e(list, "it");
        ArrayList arrayList = new ArrayList(RxJavaPlugins.m7689b(list, 10));
        for (ManManLuComic manManLuComic : list) {
            StringBuilder P = outline.m3650P((char) 31532);
            P.append(manManLuComic.getChapter());
            P.append((char) 35805);
            arrayList.add(new ComicChapter(P.toString(), new ManManLuChapterPicRequest(String.valueOf(manManLuComic.getId()), String.valueOf(manManLuComic.getPages()), String.valueOf(manManLuComic.getChapter())).packParams()));
        }
        return arrayList;
    }
}
