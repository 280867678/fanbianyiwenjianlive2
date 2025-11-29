package com.kuaishou.weapon.p0;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.security.KeyStore;
import java.security.cert.X509Certificate;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;

/* renamed from: com.kuaishou.weapon.p0.ﾞﾞ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0226 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public static final String f724 = "tun";

    /* renamed from: ʼ  reason: contains not printable characters */
    public static final String f725 = "ppp";

    /* renamed from: ʽ  reason: contains not printable characters */
    public static int f726;

    /* renamed from: ʻ  reason: contains not printable characters */
    public static String m2330() {
        String property = System.getProperty("http.proxyHost");
        return TextUtils.isEmpty(property) ? "" : property;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static String m2331(Context context) {
        JSONArray m2332;
        try {
            m2332 = m2332();
        } catch (Throwable unused) {
        }
        return m2332 != null ? m2332.toString() : m2333(context) ? "[\"con\"]" : "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0070, code lost:
        if (r2 != null) goto L28;
     */
    /* renamed from: ʼ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONArray m2332() {
        BufferedReader bufferedReader;
        JSONArray jSONArray = new JSONArray();
        DataInputStream dataInputStream = null;
        try {
            DataInputStream dataInputStream2 = new DataInputStream(Runtime.getRuntime().exec("cat /proc/net/route").getInputStream());
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(dataInputStream2));
            } catch (Throwable unused) {
                bufferedReader = null;
            }
            try {
                HashSet hashSet = new HashSet();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    String m1469 = C0069.m1469(readLine);
                    if (m1469.contains(f724) || m1469.contains(f725)) {
                        hashSet.add(m1469.split("\t")[0]);
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                try {
                    dataInputStream2.close();
                } catch (IOException unused2) {
                }
            } catch (Throwable unused3) {
                dataInputStream = dataInputStream2;
                if (dataInputStream != null) {
                    try {
                        dataInputStream.close();
                    } catch (IOException unused4) {
                    }
                }
            }
        } catch (Throwable unused5) {
            bufferedReader = null;
        }
        try {
            bufferedReader.close();
        } catch (IOException unused6) {
        }
        return jSONArray;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static boolean m2333(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 21) {
                return connectivityManager.getNetworkInfo(17).isConnectedOrConnecting();
            }
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            return networkCapabilities != null && networkCapabilities.hasTransport(4);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public static int m2334() {
        return f726;
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public static String m2335() {
        StringBuilder sb = new StringBuilder();
        try {
            f726 = 0;
            KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
            if (keyStore != null) {
                keyStore.load(null, null);
                Enumeration<String> aliases = keyStore.aliases();
                while (aliases.hasMoreElements()) {
                    f726++;
                    X509Certificate x509Certificate = (X509Certificate) keyStore.getCertificate(aliases.nextElement());
                    if (x509Certificate.getIssuerDN().getName().contains("2021") || x509Certificate.getIssuerDN().getName().contains("macbook") || x509Certificate.getIssuerDN().getName().contains("proxy") || x509Certificate.getIssuerDN().getName().contains("Proxy") || x509Certificate.getIssuerDN().getName().contains("local") || x509Certificate.getIssuerDN().getName().contains("github")) {
                        sb.append(x509Certificate.getIssuerDN().getName());
                        sb.append("|");
                    }
                }
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0064, code lost:
        if (r2 != null) goto L20;
     */
    /* renamed from: ʿ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m2336() {
        BufferedReader bufferedReader;
        StringBuilder sb = new StringBuilder();
        DataInputStream dataInputStream = null;
        try {
            DataInputStream dataInputStream2 = new DataInputStream(Runtime.getRuntime().exec("cat /system/etc/security/cacerts/* | grep Issuer:").getInputStream());
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(dataInputStream2));
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        int indexOf = readLine.indexOf("O=");
                        sb.append(readLine.substring(indexOf, readLine.substring(indexOf).indexOf(",")));
                        sb.append("|");
                    } catch (Throwable unused) {
                        dataInputStream = dataInputStream2;
                        if (dataInputStream != null) {
                            try {
                                dataInputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                    }
                }
                if (sb.length() > 0) {
                    sb.deleteCharAt(sb.length() - 1);
                }
                try {
                    dataInputStream2.close();
                } catch (IOException unused3) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused4) {
                    }
                    return sb.toString();
                }
            } catch (Throwable unused5) {
                bufferedReader = null;
            }
        } catch (Throwable unused6) {
            bufferedReader = null;
        }
    }
}
