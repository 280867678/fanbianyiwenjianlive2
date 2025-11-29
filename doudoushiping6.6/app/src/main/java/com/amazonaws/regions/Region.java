package com.amazonaws.regions;

import com.amazonaws.AmazonWebServiceClient;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.auth.AWSCredentialsProvider;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class Region {

    /* renamed from: a */
    private static final String f7735a = "amazonaws.com";

    /* renamed from: b */
    private final String f7736b;

    /* renamed from: c */
    private final String f7737c;

    /* renamed from: d */
    private final Map<String, String> f7738d = new HashMap();

    /* renamed from: e */
    private final Map<String, Boolean> f7739e = new HashMap();

    /* renamed from: f */
    private final Map<String, Boolean> f7740f = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public Region(String str, String str2) {
        this.f7736b = str;
        if (str2 == null || str2.isEmpty()) {
            this.f7737c = f7735a;
        } else {
            this.f7737c = str2;
        }
    }

    /* renamed from: a */
    public static Region m64599a(Regions regions) {
        return RegionUtils.m64569b(regions.getName());
    }

    /* renamed from: a */
    public static Region m64597a(String str) {
        return RegionUtils.m64569b(str);
    }

    /* renamed from: a */
    public String m64600a() {
        return this.f7736b;
    }

    /* renamed from: b */
    public String m64596b() {
        return this.f7737c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Map<String, String> m64594c() {
        return this.f7738d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public Map<String, Boolean> m64592d() {
        return this.f7739e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public Map<String, Boolean> m64590e() {
        return this.f7740f;
    }

    /* renamed from: b */
    public String m64595b(String str) {
        return this.f7738d.get(str);
    }

    /* renamed from: c */
    public boolean m64593c(String str) {
        return this.f7738d.containsKey(str);
    }

    /* renamed from: d */
    public boolean m64591d(String str) {
        return this.f7740f.containsKey(str) && this.f7740f.get(str).booleanValue();
    }

    /* renamed from: e */
    public boolean m64589e(String str) {
        return this.f7739e.containsKey(str) && this.f7739e.get(str).booleanValue();
    }

    /* renamed from: a */
    public <T extends AmazonWebServiceClient> T m64598a(Class<T> cls, AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration) {
        T t;
        try {
            if (aWSCredentialsProvider == null && clientConfiguration == null) {
                t = cls.getConstructor(new Class[0]).newInstance(new Object[0]);
            } else {
                t = aWSCredentialsProvider == null ? cls.getConstructor(ClientConfiguration.class).newInstance(clientConfiguration) : clientConfiguration == null ? cls.getConstructor(AWSCredentialsProvider.class).newInstance(aWSCredentialsProvider) : cls.getConstructor(AWSCredentialsProvider.class, ClientConfiguration.class).newInstance(aWSCredentialsProvider, clientConfiguration);
            }
            t.mo63583a(this);
            return t;
        } catch (Exception e) {
            throw new RuntimeException("Couldn't instantiate instance of " + cls, e);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Region)) {
            return false;
        }
        return m64600a().equals(((Region) obj).m64600a());
    }

    public int hashCode() {
        return m64600a().hashCode();
    }

    public String toString() {
        return m64600a();
    }
}
