package com.amazonaws.services.p092s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amazonaws.services.s3.model.DeleteObjectsRequest */
/* loaded from: classes2.dex */
public class DeleteObjectsRequest extends AmazonWebServiceRequest {

    /* renamed from: a */
    private String f8617a;

    /* renamed from: b */
    private boolean f8618b;

    /* renamed from: c */
    private MultiFactorAuthentication f8619c;

    /* renamed from: d */
    private final List<KeyVersion> f8620d = new ArrayList();

    /* renamed from: e */
    private boolean f8621e;

    public DeleteObjectsRequest(String str) {
        m62917a(str);
    }

    /* renamed from: a */
    public String m62919a() {
        return this.f8617a;
    }

    /* renamed from: a */
    public void m62917a(String str) {
        this.f8617a = str;
    }

    /* renamed from: b */
    public DeleteObjectsRequest m62911b(String str) {
        m62917a(str);
        return this;
    }

    /* renamed from: b */
    public MultiFactorAuthentication m62913b() {
        return this.f8619c;
    }

    /* renamed from: a */
    public void m62918a(MultiFactorAuthentication multiFactorAuthentication) {
        this.f8619c = multiFactorAuthentication;
    }

    /* renamed from: b */
    public DeleteObjectsRequest m62912b(MultiFactorAuthentication multiFactorAuthentication) {
        m62918a(multiFactorAuthentication);
        return this;
    }

    /* renamed from: a */
    public void m62915a(boolean z) {
        this.f8618b = z;
    }

    /* renamed from: c */
    public boolean m62908c() {
        return this.f8618b;
    }

    /* renamed from: b */
    public DeleteObjectsRequest m62909b(boolean z) {
        m62915a(z);
        return this;
    }

    /* renamed from: a */
    public void m62916a(List<KeyVersion> list) {
        this.f8620d.clear();
        this.f8620d.addAll(list);
    }

    /* renamed from: b */
    public DeleteObjectsRequest m62910b(List<KeyVersion> list) {
        m62916a(list);
        return this;
    }

    /* renamed from: d */
    public List<KeyVersion> m62906d() {
        return this.f8620d;
    }

    /* renamed from: a */
    public DeleteObjectsRequest m62914a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(new KeyVersion(str));
        }
        m62916a(arrayList);
        return this;
    }

    /* renamed from: e */
    public boolean m62904e() {
        return this.f8621e;
    }

    /* renamed from: c */
    public void m62907c(boolean z) {
        this.f8621e = z;
    }

    /* renamed from: d */
    public DeleteObjectsRequest m62905d(boolean z) {
        m62907c(z);
        return this;
    }

    /* renamed from: com.amazonaws.services.s3.model.DeleteObjectsRequest$KeyVersion */
    /* loaded from: classes2.dex */
    public static class KeyVersion implements Serializable {
        private final String key;
        private final String version;

        public KeyVersion(String str) {
            this(str, null);
        }

        public KeyVersion(String str, String str2) {
            this.key = str;
            this.version = str2;
        }

        public String getKey() {
            return this.key;
        }

        public String getVersion() {
            return this.version;
        }
    }
}
