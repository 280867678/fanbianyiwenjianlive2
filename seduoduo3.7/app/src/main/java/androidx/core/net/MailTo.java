package androidx.core.net;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.tencent.smtt.sdk.WebView;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class MailTo {

    /* renamed from: a */
    public HashMap<String, String> f3369a = new HashMap<>();

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder(WebView.SCHEME_MAILTO);
        sb.append('?');
        for (Map.Entry<String, String> entry : this.f3369a.entrySet()) {
            sb.append(Uri.encode(entry.getKey()));
            sb.append('=');
            sb.append(Uri.encode(entry.getValue()));
            sb.append('&');
        }
        return sb.toString();
    }
}
