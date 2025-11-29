package tencent.p743x6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: tencent.x6.n */
/* loaded from: classes.dex */
public class ContentMetadataMutations {

    /* renamed from: a */
    public final Map<String, Object> f25297a = new HashMap();

    /* renamed from: b */
    public final List<String> f25298b = new ArrayList();

    /* renamed from: a */
    public static ContentMetadataMutations m1307a(ContentMetadataMutations nVar, long j) {
        Long valueOf = Long.valueOf(j);
        Map<String, Object> map = nVar.f25297a;
        Objects.requireNonNull(valueOf);
        map.put("exo_len", valueOf);
        nVar.f25298b.remove("exo_len");
        return nVar;
    }
}
