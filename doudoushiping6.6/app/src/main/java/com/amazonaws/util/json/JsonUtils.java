package com.amazonaws.util.json;

import com.amazonaws.AmazonClientException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class JsonUtils {

    /* renamed from: a */
    private static volatile AwsJsonFactory f9238a = new GsonFactory();

    /* loaded from: classes2.dex */
    public enum JsonEngine {
        Gson,
        Jackson
    }

    /* renamed from: com.amazonaws.util.json.JsonUtils$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C30811 {

        /* renamed from: a */
        static final /* synthetic */ int[] f9239a = new int[JsonEngine.values().length];

        static {
            try {
                f9239a[JsonEngine.Gson.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9239a[JsonEngine.Jackson.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public static void m61774a(JsonEngine jsonEngine) {
        int i = C30811.f9239a[jsonEngine.ordinal()];
        if (i == 1) {
            f9238a = new GsonFactory();
        } else if (i == 2) {
            f9238a = new JacksonFactory();
        } else {
            throw new RuntimeException("Unsupported json engine");
        }
    }

    /* renamed from: a */
    static void m61775a(AwsJsonFactory awsJsonFactory) {
        if (awsJsonFactory != null) {
            f9238a = awsJsonFactory;
            return;
        }
        throw new IllegalArgumentException("factory can't be null");
    }

    /* renamed from: a */
    public static AwsJsonReader m61773a(Reader reader) {
        if (f9238a != null) {
            return f9238a.mo61807a(reader);
        }
        throw new IllegalStateException("Json engine is unavailable.");
    }

    /* renamed from: a */
    public static AwsJsonWriter m61772a(Writer writer) {
        if (f9238a != null) {
            return f9238a.mo61806a(writer);
        }
        throw new IllegalStateException("Json engine is unavailable.");
    }

    /* renamed from: b */
    public static Map<String, String> m61769b(Reader reader) {
        AwsJsonReader a = m61773a(reader);
        try {
            if (a.mo61795i() == null) {
                return Collections.EMPTY_MAP;
            }
            HashMap hashMap = new HashMap();
            a.mo61801c();
            while (a.mo61798f()) {
                String g = a.mo61797g();
                if (a.mo61799e()) {
                    a.mo61794j();
                } else {
                    hashMap.put(g, a.mo61796h());
                }
            }
            a.mo61800d();
            a.mo61793k();
            return Collections.unmodifiableMap(hashMap);
        } catch (IOException e) {
            throw new AmazonClientException("Unable to parse JSON String.", e);
        }
    }

    /* renamed from: a */
    public static Map<String, String> m61771a(String str) {
        if (str == null || str.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        return m61769b(new StringReader(str));
    }

    /* renamed from: a */
    public static String m61770a(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return "{}";
        }
        try {
            StringWriter stringWriter = new StringWriter();
            AwsJsonWriter a = m61772a(stringWriter);
            a.mo61780c();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                a.mo61786a(entry.getKey()).mo61781b(entry.getValue());
            }
            a.mo61779d();
            a.mo61776g();
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AmazonClientException("Unable to serialize to JSON String.", e);
        }
    }

    /* renamed from: b */
    private static boolean m61768b(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
