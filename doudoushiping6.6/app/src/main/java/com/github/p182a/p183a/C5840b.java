package com.github.p182a.p183a;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.github.a.a.b */
/* loaded from: classes4.dex */
public class C5840b {

    /* renamed from: c */
    private static C5840b f16880c;

    /* renamed from: d */
    private static final Object f16881d = new Object();

    /* renamed from: a */
    private final Map<String, C5839a> f16882a = new HashMap();

    /* renamed from: b */
    private final Map<String, C5839a> f16883b = new HashMap();

    public C5840b() {
        m51429a(m51431a());
    }

    /* renamed from: a */
    public static InputStream m51431a() {
        InputStream resourceAsStream = C5840b.class.getClassLoader().getResourceAsStream("mime.types");
        if (resourceAsStream != null) {
            return resourceAsStream;
        }
        throw new IllegalStateException("Could not find the built-in mime.types definition file");
    }

    /* renamed from: b */
    public static C5840b m51427b() {
        if (f16880c == null) {
            synchronized (f16881d) {
                if (f16880c == null) {
                    f16880c = new C5840b();
                }
            }
        }
        return f16880c;
    }

    /* renamed from: a */
    public C5840b m51429a(InputStream inputStream) {
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    m51428a(readLine);
                } else {
                    bufferedReader.close();
                    inputStreamReader.close();
                    return this;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public C5840b m51428a(String str) {
        if (!str.trim().isEmpty() && !str.startsWith("#")) {
            String[] split = str.toLowerCase().split("\\s", 2);
            if (split.length >= 2) {
                m51430a(new C5839a(split[0], split[1].trim().split("\\s")));
            } else if (split.length == 1) {
                m51430a(new C5839a(split[0], new String[0]));
            }
        }
        return this;
    }

    /* renamed from: a */
    public C5840b m51430a(C5839a aVar) {
        this.f16882a.put(aVar.m51433a(), aVar);
        for (String str : aVar.m51432b()) {
            this.f16883b.put(str, aVar);
        }
        return this;
    }

    /* renamed from: b */
    public C5839a m51426b(String str) {
        return this.f16883b.get(str);
    }
}
