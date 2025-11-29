package p013c.p017b.p018a.p019a.p024e.p027c;

import android.net.Uri;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.flv.FlvExtractor;
import java.util.List;
import java.util.Map;

/* compiled from: lambda */
/* renamed from: c.b.a.a.e.c.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C0876a implements ExtractorsFactory {

    /* renamed from: a */
    public static final /* synthetic */ C0876a f6759a = new C0876a();

    private /* synthetic */ C0876a() {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* renamed from: a */
    public final Extractor[] mo29362a() {
        return FlvExtractor.m29268c();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* renamed from: a */
    public /* synthetic */ Extractor[] mo29361a(Uri uri, Map<String, List<String>> map) {
        return p013c.p017b.p018a.p019a.p024e.ExtractorsFactory.m35959a(this, uri, map);
    }
}
