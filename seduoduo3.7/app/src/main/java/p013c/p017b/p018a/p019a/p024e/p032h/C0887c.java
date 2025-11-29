package p013c.p017b.p018a.p019a.p024e.p032h;

import android.net.Uri;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.p337ts.AdtsExtractor;
import java.util.List;
import java.util.Map;

/* compiled from: lambda */
/* renamed from: c.b.a.a.e.h.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C0887c implements ExtractorsFactory {

    /* renamed from: a */
    public static final /* synthetic */ C0887c f6770a = new C0887c();

    private /* synthetic */ C0887c() {
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* renamed from: a */
    public final Extractor[] mo29362a() {
        return AdtsExtractor.m28913a();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* renamed from: a */
    public /* synthetic */ Extractor[] mo29361a(Uri uri, Map<String, List<String>> map) {
        return p013c.p017b.p018a.p019a.p024e.ExtractorsFactory.m35959a(this, uri, map);
    }
}
