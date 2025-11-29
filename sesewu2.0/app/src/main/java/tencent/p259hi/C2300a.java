package tencent.p259hi;

import com.qq.ssw.v2.nidongde.manmanlu.api.model.adapter.ManManLuShouYeSection;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuComic;
import java.util.ArrayList;
import java.util.List;
import tencent.p229gj.CommonIndexSectionModel;
import tencent.p583s1.outline;
import tencent.p702vr.AbstractC5961d;

/* compiled from: lambda */
/* renamed from: tencent.hi.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C2300a implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2300a f10322a = new C2300a();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        List<ManManLuShouYeSection> list = (List) obj;
        int i = ManManLuComicsFragment.f10336q0;
        ArrayList Y = outline.m3641Y(list, "it");
        for (ManManLuShouYeSection manManLuShouYeSection : list) {
            Y.add(new CommonIndexSectionModel(true, manManLuShouYeSection));
            for (ManManLuComic manManLuComic : manManLuShouYeSection.getComics()) {
                Y.add(new CommonIndexSectionModel(false, manManLuComic));
            }
        }
        return Y;
    }
}
