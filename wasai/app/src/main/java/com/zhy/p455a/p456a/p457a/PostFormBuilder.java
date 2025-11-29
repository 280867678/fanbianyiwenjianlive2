package com.zhy.p455a.p456a.p457a;

import com.zhy.p455a.p456a.p460d.PostFormRequest;
import com.zhy.p455a.p456a.p460d.RequestCall;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: com.zhy.a.a.a.c */
/* loaded from: classes2.dex */
public class PostFormBuilder extends OkHttpRequestBuilder<PostFormBuilder> {

    /* renamed from: f */
    private List<C6803a> f26154f = new ArrayList();

    /* renamed from: a */
    public RequestCall m378a() {
        return new PostFormRequest(this.f26149a, this.f26150b, this.f26152d, this.f26151c, this.f26154f, this.f26153e).m366b();
    }

    /* renamed from: a */
    public PostFormBuilder m376a(String str, String str2, File file) {
        this.f26154f.add(new C6803a(str, str2, file));
        return this;
    }

    /* compiled from: PostFormBuilder.java */
    /* renamed from: com.zhy.a.a.a.c$a */
    /* loaded from: classes2.dex */
    public static class C6803a {

        /* renamed from: a */
        public String f26155a;

        /* renamed from: b */
        public String f26156b;

        /* renamed from: c */
        public File f26157c;

        public C6803a(String str, String str2, File file) {
            this.f26155a = str;
            this.f26156b = str2;
            this.f26157c = file;
        }

        public String toString() {
            return "FileInput{key='" + this.f26155a + "', filename='" + this.f26156b + "', file=" + this.f26157c + '}';
        }
    }

    /* renamed from: a */
    public PostFormBuilder m377a(String str, String str2) {
        if (this.f26152d == null) {
            this.f26152d = new LinkedHashMap();
        }
        this.f26152d.put(str, str2);
        return this;
    }
}
