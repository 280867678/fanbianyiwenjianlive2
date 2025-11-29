package javax.servlet;

import javax.servlet.annotation.MultipartConfig;

/* loaded from: classes.dex */
public class MultipartConfigElement {

    /* renamed from: a */
    private String f59322a;

    /* renamed from: b */
    private long f59323b;

    /* renamed from: c */
    private long f59324c;

    /* renamed from: d */
    private int f59325d;

    public MultipartConfigElement(String str) {
        if (str == null) {
            this.f59322a = "";
        } else {
            this.f59322a = str;
        }
        this.f59323b = -1L;
        this.f59324c = -1L;
        this.f59325d = 0;
    }

    public MultipartConfigElement(String str, long j, long j2, int i) {
        if (str == null) {
            this.f59322a = "";
        } else {
            this.f59322a = str;
        }
        this.f59323b = j;
        this.f59324c = j2;
        this.f59325d = i;
    }

    public MultipartConfigElement(MultipartConfig multipartConfig) {
        this.f59322a = multipartConfig.m14938a();
        this.f59325d = multipartConfig.m14935d();
        this.f59323b = multipartConfig.m14937b();
        this.f59324c = multipartConfig.m14936c();
    }

    /* renamed from: a */
    public String m14982a() {
        return this.f59322a;
    }

    /* renamed from: b */
    public long m14981b() {
        return this.f59323b;
    }

    /* renamed from: c */
    public long m14980c() {
        return this.f59324c;
    }

    /* renamed from: d */
    public int m14979d() {
        return this.f59325d;
    }
}
