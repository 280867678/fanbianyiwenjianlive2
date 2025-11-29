package org.apache.http.impl.client.cache;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Formatter;
import java.util.Locale;

/* loaded from: classes3.dex */
public class BasicIdGenerator {

    /* renamed from: a */
    public final String f43440a;

    /* renamed from: b */
    public final SecureRandom f43441b;

    /* renamed from: c */
    public long f43442c;

    public BasicIdGenerator() {
        String str;
        try {
            str = InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException unused) {
            str = "localhost";
        }
        this.f43440a = str;
        try {
            this.f43441b = SecureRandom.getInstance("SHA1PRNG");
            this.f43441b.setSeed(System.currentTimeMillis());
        } catch (NoSuchAlgorithmException e) {
            throw new Error(e);
        }
    }

    /* renamed from: a */
    public synchronized void m1398a(StringBuilder sb) {
        this.f43442c++;
        int nextInt = this.f43441b.nextInt();
        sb.append(System.currentTimeMillis());
        sb.append('.');
        Formatter formatter = new Formatter(sb, Locale.US);
        formatter.format("%1$016x-%2$08x", Long.valueOf(this.f43442c), Integer.valueOf(nextInt));
        formatter.close();
        sb.append('.');
        sb.append(this.f43440a);
    }
}
