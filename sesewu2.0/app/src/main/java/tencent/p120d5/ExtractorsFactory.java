package tencent.p120d5;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* renamed from: tencent.d5.j */
/* loaded from: classes.dex */
public interface ExtractorsFactory {
    /* renamed from: a */
    Extractor[] mo6426a();

    /* renamed from: b */
    default Extractor[] mo9228b(Uri uri, Map<String, List<String>> map) {
        return mo6426a();
    }
}
