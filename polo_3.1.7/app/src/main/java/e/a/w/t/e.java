package e.a.w.t;

import com.amazonaws.AmazonClientException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: JsonUtils.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static volatile a f7865a = new d();

    public static b a(Reader reader) {
        if (f7865a != null) {
            return f7865a.a(reader);
        }
        throw new IllegalStateException("Json engine is unavailable.");
    }

    public static Map<String, String> b(Reader reader) {
        b a2 = a(reader);
        try {
            if (a2.g() == null) {
                return Collections.EMPTY_MAP;
            }
            HashMap hashMap = new HashMap();
            a2.b();
            while (a2.hasNext()) {
                String f2 = a2.f();
                if (a2.e()) {
                    a2.d();
                } else {
                    hashMap.put(f2, a2.c());
                }
            }
            a2.a();
            a2.close();
            return Collections.unmodifiableMap(hashMap);
        } catch (IOException e2) {
            throw new AmazonClientException("Unable to parse JSON String.", e2);
        }
    }

    public static c a(Writer writer) {
        if (f7865a != null) {
            return f7865a.a(writer);
        }
        throw new IllegalStateException("Json engine is unavailable.");
    }

    public static Map<String, String> a(String str) {
        if (str == null || str.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        return b(new StringReader(str));
    }

    public static String a(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return "{}";
        }
        try {
            StringWriter stringWriter = new StringWriter();
            c a2 = a(stringWriter);
            a2.b();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                a2.b(entry.getKey());
                a2.a(entry.getValue());
            }
            a2.a();
            a2.close();
            return stringWriter.toString();
        } catch (IOException e2) {
            throw new AmazonClientException("Unable to serialize to JSON String.", e2);
        }
    }
}
