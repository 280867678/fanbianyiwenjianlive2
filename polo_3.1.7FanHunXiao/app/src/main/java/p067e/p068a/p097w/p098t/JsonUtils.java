package p067e.p068a.p097w.p098t;

import com.amazonaws.AmazonClientException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: e.a.w.t.e */
/* loaded from: classes.dex */
public class JsonUtils {

    /* renamed from: a */
    public static volatile AwsJsonFactory f12107a = new GsonFactory();

    /* renamed from: a */
    public static AwsJsonReader m10418a(Reader reader) {
        if (f12107a != null) {
            return f12107a.mo10432a(reader);
        }
        throw new IllegalStateException("Json engine is unavailable.");
    }

    /* renamed from: b */
    public static Map<String, String> m10414b(Reader reader) {
        AwsJsonReader a = m10418a(reader);
        try {
            if (a.mo10423g() == null) {
                return Collections.EMPTY_MAP;
            }
            HashMap hashMap = new HashMap();
            a.mo10428b();
            while (a.hasNext()) {
                String f = a.mo10424f();
                if (a.mo10425e()) {
                    a.mo10426d();
                } else {
                    hashMap.put(f, a.mo10427c());
                }
            }
            a.mo10429a();
            a.close();
            return Collections.unmodifiableMap(hashMap);
        } catch (IOException e) {
            throw new AmazonClientException("Unable to parse JSON String.", e);
        }
    }

    /* renamed from: a */
    public static AwsJsonWriter m10417a(Writer writer) {
        if (f12107a != null) {
            return f12107a.mo10431a(writer);
        }
        throw new IllegalStateException("Json engine is unavailable.");
    }

    /* renamed from: a */
    public static Map<String, String> m10416a(String str) {
        if (str == null || str.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        return m10414b(new StringReader(str));
    }

    /* renamed from: a */
    public static String m10415a(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return "{}";
        }
        try {
            StringWriter stringWriter = new StringWriter();
            AwsJsonWriter a = m10417a(stringWriter);
            a.mo10420b();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                a.mo10419b(entry.getKey());
                a.mo10421a(entry.getValue());
            }
            a.mo10422a();
            a.close();
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AmazonClientException("Unable to serialize to JSON String.", e);
        }
    }
}
