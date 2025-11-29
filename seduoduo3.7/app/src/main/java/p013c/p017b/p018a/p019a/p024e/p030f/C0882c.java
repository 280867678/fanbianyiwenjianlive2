package p013c.p017b.p018a.p019a.p024e.p030f;

import android.net.Uri;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;
import java.util.List;
import java.util.Map;

/* compiled from: lambda */
/* renamed from: c.b.a.a.e.f.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C0882c implements ExtractorsFactory {

    /* renamed from: a */
    public static final /* synthetic */ C0882c f6765a = new C0882c();

    private /* synthetic */ C0882c() {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* renamed from: a */
    public final Extractor[] mo29362a() {
        return Mp4Extractor.m29007e();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* renamed from: a */
    public /* synthetic */ Extractor[] mo29361a(Uri uri, Map<String, List<String>> map) {
        return p013c.p017b.p018a.p019a.p024e.ExtractorsFactory.m35959a(this, uri, map);
    }
}
