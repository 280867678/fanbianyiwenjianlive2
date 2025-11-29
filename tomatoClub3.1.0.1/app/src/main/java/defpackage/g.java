package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

/* renamed from: g  reason: default package */
/* loaded from: classes.dex */
public class g {
    private static g c;
    private static final Object d = new Object();
    private final Map<String, f> a = new HashMap();
    private final Map<String, f> b = new HashMap();

    public g() {
        a(a());
    }

    public static InputStream a() {
        InputStream resourceAsStream = g.class.getClassLoader().getResourceAsStream("mime.types");
        if (resourceAsStream != null) {
            return resourceAsStream;
        }
        throw new IllegalStateException("Could not find the built-in mime.types definition file");
    }

    public static g b() {
        if (c == null) {
            synchronized (d) {
                if (c == null) {
                    c = new g();
                }
            }
        }
        return c;
    }

    public g a(f fVar) {
        this.a.put(fVar.a(), fVar);
        for (String str : fVar.b()) {
            this.b.put(str, fVar);
        }
        return this;
    }

    public g a(InputStream inputStream) {
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        a(readLine);
                    } else {
                        bufferedReader.close();
                        inputStreamReader.close();
                        return this;
                    }
                } finally {
                    try {
                        throw th;
                    } catch (Throwable th) {
                    }
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public g a(String str) {
        f fVar;
        if (!str.trim().isEmpty() && !str.startsWith("#")) {
            String[] split = str.toLowerCase().split("\\s", 2);
            if (split.length >= 2) {
                fVar = new f(split[0], split[1].trim().split("\\s"));
            } else if (split.length == 1) {
                fVar = new f(split[0], new String[0]);
            }
            a(fVar);
        }
        return this;
    }

    public f b(String str) {
        return this.b.get(str);
    }
}
