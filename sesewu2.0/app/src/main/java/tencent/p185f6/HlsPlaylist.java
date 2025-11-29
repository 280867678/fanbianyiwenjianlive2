package tencent.p185f6;

import java.util.Collections;
import java.util.List;
import tencent.p773y5.FilterableManifest;

/* renamed from: tencent.f6.h */
/* loaded from: classes.dex */
public abstract class HlsPlaylist implements FilterableManifest<HlsPlaylist> {

    /* renamed from: a */
    public final String f8883a;

    /* renamed from: b */
    public final List<String> f8884b;

    /* renamed from: c */
    public final boolean f8885c;

    public HlsPlaylist(String str, List<String> list, boolean z) {
        this.f8883a = str;
        this.f8884b = Collections.unmodifiableList(list);
        this.f8885c = z;
    }
}
