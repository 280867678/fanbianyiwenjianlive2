package p067e.p170j.p171a.p172a.p196r0.p201k0.p202q;

import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p194p0.FilterableManifest;

/* renamed from: e.j.a.a.r0.k0.q.f */
/* loaded from: classes.dex */
public abstract class HlsPlaylist implements FilterableManifest<HlsPlaylist> {

    /* renamed from: a */
    public final String f15484a;

    /* renamed from: b */
    public final List<String> f15485b;

    /* renamed from: c */
    public final boolean f15486c;

    public HlsPlaylist(String str, List<String> list, boolean z) {
        this.f15484a = str;
        this.f15485b = Collections.unmodifiableList(list);
        this.f15486c = z;
    }
}
