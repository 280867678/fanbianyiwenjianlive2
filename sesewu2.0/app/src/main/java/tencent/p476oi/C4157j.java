package tencent.p476oi;

import com.qq.ssw.v2.nidongde.manmanlu.api.model.adapter.ManManLuShouYeSection;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuComic;
import java.util.ArrayList;
import java.util.List;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p583s1.outline;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.oi.j */
/* loaded from: classes.dex */
public final /* synthetic */ class C4157j implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C4157j f16459a = new C4157j();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List<ManManLuShouYeSection> list = (List) obj;
        int i = C4163q.f16465o0;
        ArrayList Y = outline.m3641Y(list, "it");
        for (ManManLuShouYeSection manManLuShouYeSection : list) {
            for (ManManLuComic manManLuComic : manManLuShouYeSection.getComics()) {
                Y.add(new CommonIndexSectionModel(false, manManLuComic));
            }
        }
        return Y;
    }
}
