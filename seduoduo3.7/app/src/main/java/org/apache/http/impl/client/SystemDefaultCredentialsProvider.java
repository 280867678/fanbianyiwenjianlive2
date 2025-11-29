package org.apache.http.impl.client;

import java.net.Authenticator;
import java.net.PasswordAuthentication;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.HttpHost;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.Credentials;
import org.apache.http.auth.NTCredentials;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class SystemDefaultCredentialsProvider implements CredentialsProvider {

    /* renamed from: a */
    public static final Map<String, String> f43404a = new ConcurrentHashMap();

    /* renamed from: b */
    public final BasicCredentialsProvider f43405b = new BasicCredentialsProvider();

    static {
        f43404a.put("Basic".toUpperCase(Locale.ROOT), "Basic");
        f43404a.put("Digest".toUpperCase(Locale.ROOT), "Digest");
        f43404a.put("NTLM".toUpperCase(Locale.ROOT), "NTLM");
        f43404a.put("Negotiate".toUpperCase(Locale.ROOT), "SPNEGO");
        f43404a.put("Kerberos".toUpperCase(Locale.ROOT), "Kerberos");
    }

    /* renamed from: a */
    public static String m1423a(String str) {
        if (str == null) {
            return null;
        }
        String str2 = f43404a.get(str);
        return str2 != null ? str2 : str;
    }

    @Override // org.apache.http.client.CredentialsProvider
    /* renamed from: a */
    public void mo1419a(AuthScope authScope, Credentials credentials) {
        this.f43405b.mo1419a(authScope, credentials);
    }

    /* renamed from: a */
    public static PasswordAuthentication m1421a(String str, AuthScope authScope, Authenticator.RequestorType requestorType) {
        return Authenticator.requestPasswordAuthentication(authScope.m2097a(), null, authScope.m2094c(), str, null, m1423a(authScope.m2093d()), null, requestorType);
    }

    @Override // org.apache.http.client.CredentialsProvider
    /* renamed from: a */
    public Credentials mo1420a(AuthScope authScope) {
        String str;
        Args.m475a(authScope, "Auth scope");
        Credentials a = this.f43405b.mo1420a(authScope);
        if (a != null) {
            return a;
        }
        if (authScope.m2097a() != null) {
            HttpHost b = authScope.m2095b();
            if (b != null) {
                str = b.m2111f();
            } else {
                str = authScope.m2094c() == 443 ? "https" : "http";
            }
            PasswordAuthentication a2 = m1421a(str, authScope, Authenticator.RequestorType.SERVER);
            if (a2 == null) {
                a2 = m1421a(str, authScope, Authenticator.RequestorType.PROXY);
            }
            if (a2 == null && (a2 = m1422a("http", authScope)) == null) {
                a2 = m1422a("https", authScope);
            }
            if (a2 != null) {
                String property = System.getProperty("http.auth.ntlm.domain");
                if (property != null) {
                    return new NTCredentials(a2.getUserName(), new String(a2.getPassword()), null, property);
                }
                return "NTLM".equalsIgnoreCase(authScope.m2093d()) ? new NTCredentials(a2.getUserName(), new String(a2.getPassword()), null, null) : new UsernamePasswordCredentials(a2.getUserName(), new String(a2.getPassword()));
            }
        }
        return null;
    }

    /* renamed from: a */
    public static PasswordAuthentication m1422a(String str, AuthScope authScope) {
        String property = System.getProperty(str + ".proxyHost");
        if (property == null) {
            return null;
        }
        String property2 = System.getProperty(str + ".proxyPort");
        if (property2 == null) {
            return null;
        }
        try {
            if (authScope.m2096a(new AuthScope(property, Integer.parseInt(property2))) >= 0) {
                String property3 = System.getProperty(str + ".proxyUser");
                if (property3 == null) {
                    return null;
                }
                String property4 = System.getProperty(str + ".proxyPassword");
                return new PasswordAuthentication(property3, property4 != null ? property4.toCharArray() : new char[0]);
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }
}
