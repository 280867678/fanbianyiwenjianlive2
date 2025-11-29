package com.amazonaws.auth;

import com.amazonaws.ClientConfiguration;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class SessionCredentialsProviderFactory {

    /* renamed from: a */
    private static final Map<Key, STSSessionCredentialsProvider> f6072a = new HashMap();

    /* loaded from: classes2.dex */
    private static final class Key {

        /* renamed from: a */
        private final String f6073a;

        /* renamed from: b */
        private final String f6074b;

        public Key(String str, String str2) {
            this.f6073a = str;
            this.f6074b = str2;
        }

        public int hashCode() {
            String str = this.f6073a;
            int i = 0;
            int hashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            String str2 = this.f6074b;
            if (str2 != null) {
                i = str2.hashCode();
            }
            return hashCode + i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Key key = (Key) obj;
            String str = this.f6073a;
            if (str == null) {
                if (key.f6073a != null) {
                    return false;
                }
            } else if (!str.equals(key.f6073a)) {
                return false;
            }
            String str2 = this.f6074b;
            if (str2 == null) {
                if (key.f6074b != null) {
                    return false;
                }
            } else if (!str2.equals(key.f6074b)) {
                return false;
            }
            return true;
        }
    }

    /* renamed from: a */
    public static synchronized STSSessionCredentialsProvider m66153a(AWSCredentials aWSCredentials, String str, ClientConfiguration clientConfiguration) {
        STSSessionCredentialsProvider sTSSessionCredentialsProvider;
        synchronized (SessionCredentialsProviderFactory.class) {
            Key key = new Key(aWSCredentials.mo66164a(), str);
            if (!f6072a.containsKey(key)) {
                f6072a.put(key, new STSSessionCredentialsProvider(aWSCredentials, clientConfiguration));
            }
            sTSSessionCredentialsProvider = f6072a.get(key);
        }
        return sTSSessionCredentialsProvider;
    }
}
