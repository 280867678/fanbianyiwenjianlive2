package b.b.a.c;

import android.net.Uri;
import com.koushikdutta.async.http.Multimap;

/* loaded from: classes2.dex */
public class e implements Multimap.a {
    @Override // com.koushikdutta.async.http.Multimap.a
    public String decode(String str) {
        return Uri.decode(str);
    }
}
