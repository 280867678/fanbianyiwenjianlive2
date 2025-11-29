package p067e.p068a.p097w;

import com.amazonaws.Protocol;
import java.net.URI;
import java.net.URISyntaxException;
import p067e.p068a.ClientConfiguration;

/* renamed from: e.a.w.k */
/* loaded from: classes.dex */
public class RuntimeHttpUtils {
    /* renamed from: a */
    public static URI m10467a(String str, ClientConfiguration dVar) {
        if (dVar != null) {
            return m10468a(str, dVar.m10997c());
        }
        throw new IllegalArgumentException("ClientConfiguration cannot be null");
    }

    /* renamed from: a */
    public static URI m10468a(String str, Protocol protocol) {
        if (str != null) {
            if (!str.contains("://")) {
                str = protocol.toString() + "://" + str;
            }
            try {
                return new URI(str);
            } catch (URISyntaxException e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            throw new IllegalArgumentException("endpoint cannot be null");
        }
    }
}
