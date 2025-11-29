package p013c.p017b.p018a.p019a.p024e.p025a;

import android.net.Uri;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.amr.AmrExtractor;
import java.util.List;
import java.util.Map;

/* compiled from: lambda */
/* renamed from: c.b.a.a.e.a.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C0873a implements ExtractorsFactory {

    /* renamed from: a */
    public static final /* synthetic */ C0873a f6756a = new C0873a();

    private /* synthetic */ C0873a() {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* renamed from: a */
    public final Extractor[] mo29362a() {
        return AmrExtractor.m29290b();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* renamed from: a */
    public /* synthetic */ Extractor[] mo29361a(Uri uri, Map<String, List<String>> map) {
        return p013c.p017b.p018a.p019a.p024e.ExtractorsFactory.m35959a(this, uri, map);
    }
}
