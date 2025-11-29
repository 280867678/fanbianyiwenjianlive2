package e.a.w;

import com.amazonaws.Protocol;
import e.a.d;
import java.net.URI;
import java.net.URISyntaxException;

/* compiled from: RuntimeHttpUtils.java */
/* loaded from: classes.dex */
public class k {
    public static URI a(String str, d dVar) {
        if (dVar != null) {
            return a(str, dVar.c());
        }
        throw new IllegalArgumentException("ClientConfiguration cannot be null");
    }

    public static URI a(String str, Protocol protocol) {
        if (str != null) {
            if (!str.contains("://")) {
                str = protocol.toString() + "://" + str;
            }
            try {
                return new URI(str);
            } catch (URISyntaxException e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            throw new IllegalArgumentException("endpoint cannot be null");
        }
    }
}
