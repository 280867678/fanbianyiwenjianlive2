package tencent.p216g6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import tencent.p092c9.ImmutableList;
import tencent.p092c9.ImmutableListMultimap;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.g6.r */
/* loaded from: classes.dex */
public final class RtspHeaders {

    /* renamed from: a */
    public final ImmutableListMultimap<String, String> f9791a;

    /* compiled from: RtspHeaders.java */
    /* renamed from: tencent.g6.r$b */
    /* loaded from: classes.dex */
    public static final class C2124b {

        /* renamed from: a */
        public final ImmutableListMultimap.C1325a<String, String> f9792a = new ImmutableListMultimap.C1325a<>();

        /* renamed from: a */
        public C2124b m8456a(String str, String str2) {
            ImmutableListMultimap.C1325a<String, String> aVar = this.f9792a;
            String w0 = AnimatorSetCompat.m2309w0(str.trim());
            String trim = str2.trim();
            Objects.requireNonNull(aVar);
            AnimatorSetCompat.m2336j(w0, trim);
            Collection<String> collection = aVar.f6761a.get(w0);
            if (collection == null) {
                Map<String, Collection<String>> map = aVar.f6761a;
                collection = new ArrayList<>();
                map.put(w0, collection);
            }
            collection.add(trim);
            return this;
        }
    }

    public RtspHeaders(C2124b bVar, C2123a aVar) {
        this.f9791a = bVar.f9792a.m9413a();
    }

    /* renamed from: a */
    public String m8457a(String str) {
        ImmutableList<String> g = this.f9791a.m9414g(AnimatorSetCompat.m2309w0(str));
        if (g.isEmpty()) {
            return null;
        }
        return (String) AnimatorSetCompat.m2361T(g);
    }
}
