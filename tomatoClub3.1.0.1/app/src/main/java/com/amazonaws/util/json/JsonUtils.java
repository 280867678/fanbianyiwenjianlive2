package com.amazonaws.util.json;

import com.amazonaws.AmazonClientException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class JsonUtils {
    private static volatile AwsJsonFactory a = new GsonFactory();

    public static AwsJsonReader a(Reader reader) {
        if (a != null) {
            return a.a(reader);
        }
        throw new IllegalStateException("Json engine is unavailable.");
    }

    public static Map<String, String> b(Reader reader) {
        AwsJsonReader a2 = a(reader);
        try {
            if (a2.peek() == null) {
                return Collections.EMPTY_MAP;
            }
            HashMap hashMap = new HashMap();
            a2.f();
            while (a2.hasNext()) {
                String d = a2.d();
                if (a2.c()) {
                    a2.b();
                } else {
                    hashMap.put(d, a2.a());
                }
            }
            a2.e();
            a2.close();
            return Collections.unmodifiableMap(hashMap);
        } catch (IOException e) {
            throw new AmazonClientException("Unable to parse JSON String.", e);
        }
    }

    public static Map<String, String> a(String str) {
        if (str == null || str.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        return b(new StringReader(str));
    }
}
