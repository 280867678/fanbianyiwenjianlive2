package com;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import arm.a5;
import arm.hj;
import arm.kj;
import arm.model.single.CardInfo;
import arm.model.soft.SoftInfo;
import arm.y4;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.tencent.bugly.BuglyStrategy;
import com.umeng.socialize.net.utils.C16443b;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.crypto.Cipher;
import javax.xml.transform.OutputKeys;
import org.json.JSONObject;

/* compiled from: ۖۢۖۖۢۖۢۖۢۢۢۢۖۖۢۖۖۖۢۖۖۖۖۖۖۢۖۢۢۖ */
/* renamed from: com.iz */
/* loaded from: classes6.dex */
public class C7706iz {

    /* renamed from: c */
    public static volatile C7706iz f25646c;

    /* renamed from: a */
    public final String f25647a = C7706iz.class.getSimpleName();

    /* renamed from: b */
    public final ExecutorService f25648b = Executors.newFixedThreadPool(256);

    /* renamed from: b */
    public static C7706iz m44029b() {
        C7706iz izVar;
        if (f25646c != null) {
            return f25646c;
        }
        synchronized (C7706iz.class) {
            f25646c = new C7706iz();
            izVar = f25646c;
        }
        return izVar;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public final void m44036a(final y4<?> y4Var, DataInputStream dataInputStream, final Class<?> cls) {
        byte[] bArr = new byte[9];
        dataInputStream.readFully(bArr);
        if (!new String(bArr, StandardCharsets.UTF_8).equals("Armadillo")) {
            System.exit(1);
            return;
        }
        int readInt = dataInputStream.readInt();
        byte[] bArr2 = new byte[readInt];
        dataInputStream.readFully(bArr2);
        PublicKey generatePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDbqGRa+8lYx0lMmLaKh5s0r6RLesloYRjitS8AAqEZS5lEoIhOm3HsRDe6Uls8f/8kpNxlfXzeNHh/LC1pLduKv2/BSUjh+RDInQT7wDmEMJqlC+WCLiqYViVllLKBPvWA6D/C1jUeUwd393bHA+k/Ch0LIm6FUW+v+2assibcZwIDAQAB".getBytes(), 2)));
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(2, generatePublic);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = readInt - i;
            if (i3 > 0) {
                byte[] doFinal = i3 > 128 ? cipher.doFinal(bArr2, i, 128) : cipher.doFinal(bArr2, i, i3);
                byteArrayOutputStream.write(doFinal, 0, doFinal.length);
                i2++;
                i = i2 * 128;
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                final String str = new String(byteArray, StandardCharsets.UTF_8);
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.gR
                    @Override // java.lang.Runnable
                    public final void run() {
                        C7706iz.m44034a(AbstractC3278aq.this, str, cls);
                    }
                });
                return;
            }
        }
    }

    /* renamed from: a */
    public void m44035a(y4<SoftInfo> y4Var, String str) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put(TransferTable.f7663g, str);
        m44032a((y4<?>) y4Var, hashMap, (a5) EnumC11473s.GETSOFTINFO, C7731jX.class);
    }

    /* renamed from: a */
    public void m44033a(y4<CardInfo> y4Var, String str, String str2, String str3) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put(TransferTable.f7663g, str);
        hashMap.put(C16443b.f51494f, str3);
        hashMap.put("card", str2);
        m44032a((y4<?>) y4Var, hashMap, (a5) EnumC11473s.VERIFTCARD, C7724jQ.class);
    }

    /* renamed from: a */
    public final void m44032a(final y4<?> y4Var, final HashMap<String, Object> hashMap, final a5 a5Var, final Class<?> cls) {
        this.f25648b.execute(new Runnable() { // from class: com.hP
            @Override // java.lang.Runnable
            public final void run() {
                C7706iz.this.m44030a(hashMap, a5Var, y4Var, cls);
            }
        });
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:240)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:54)
        */
    /* renamed from: a */
    public /* synthetic */ void m44030a(java.util.HashMap r6, com.EnumC11473s r7, com.AbstractC3278aq r8, java.lang.Class r9) {
        /*
            r5 = this;
            return
            java.net.Socket r0 = r5.m44037a()     // Catch: java.lang.Exception -> L71
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch: java.lang.Throwable -> L63
            java.io.InputStream r2 = r0.getInputStream()     // Catch: java.lang.Throwable -> L63
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L63
            java.io.DataOutputStream r2 = new java.io.DataOutputStream     // Catch: java.lang.Throwable -> L57
            java.io.OutputStream r3 = r0.getOutputStream()     // Catch: java.lang.Throwable -> L57
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L57
            byte[] r6 = r5.m44031a(r6)     // Catch: java.lang.Throwable -> L4b
            byte[] r3 = com.C11458rl.m33496a(r6)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r4 = "Armadillo"
            r2.writeBytes(r4)     // Catch: java.lang.Throwable -> L4b
            int r7 = r7.getType()     // Catch: java.lang.Throwable -> L4b
            r2.writeInt(r7)     // Catch: java.lang.Throwable -> L4b
            int r7 = r6.length     // Catch: java.lang.Throwable -> L4b
            r2.writeInt(r7)     // Catch: java.lang.Throwable -> L4b
            int r7 = r3.length     // Catch: java.lang.Throwable -> L4b
            r2.writeInt(r7)     // Catch: java.lang.Throwable -> L4b
            r2.write(r6)     // Catch: java.lang.Throwable -> L4b
            r2.write(r3)     // Catch: java.lang.Throwable -> L4b
            r2.flush()     // Catch: java.lang.Throwable -> L4b
            if (r8 == 0) goto L41
            r5.m44036a(r8, r1, r9)     // Catch: java.lang.Throwable -> L4b
        L41:
            r2.close()     // Catch: java.lang.Throwable -> L57
            r1.close()     // Catch: java.lang.Throwable -> L63
            r0.close()     // Catch: java.lang.Exception -> L71
            goto L71
        L4b:
            r6 = move-exception
            throw r6     // Catch: java.lang.Throwable -> L4d
        L4d:
            r7 = move-exception
            r2.close()     // Catch: java.lang.Throwable -> L52
            goto L56
        L52:
            r8 = move-exception
            r6.addSuppressed(r8)     // Catch: java.lang.Throwable -> L57
        L56:
            throw r7     // Catch: java.lang.Throwable -> L57
        L57:
            r6 = move-exception
            throw r6     // Catch: java.lang.Throwable -> L59
        L59:
            r7 = move-exception
            r1.close()     // Catch: java.lang.Throwable -> L5e
            goto L62
        L5e:
            r8 = move-exception
            r6.addSuppressed(r8)     // Catch: java.lang.Throwable -> L63
        L62:
            throw r7     // Catch: java.lang.Throwable -> L63
        L63:
            r6 = move-exception
            throw r6     // Catch: java.lang.Throwable -> L65
        L65:
            r7 = move-exception
            if (r0 == 0) goto L70
            r0.close()     // Catch: java.lang.Throwable -> L6c
            goto L70
        L6c:
            r8 = move-exception
            r6.addSuppressed(r8)     // Catch: java.lang.Exception -> L71
        L70:
            throw r7     // Catch: java.lang.Exception -> L71
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C7706iz.m44030a(java.util.HashMap, com.s, com.aq, java.lang.Class):void");
    }

    @SuppressLint({"PrivateApi", "DiscouragedPrivateApi"})
    /* renamed from: a */
    public final byte[] m44031a(HashMap<String, Object> hashMap) {
        JSONObject jSONObject = new JSONObject();
        Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", new Class[0]);
        declaredMethod.setAccessible(true);
        Application application = (Application) declaredMethod.invoke(null, new Object[0]);
        jSONObject.put("u", application == null ? "Unknown" : application.getResources().getConfiguration().locale.getLanguage());
        jSONObject.put(OutputKeys.ENCODING, "UTF-8");
        if (hashMap != null) {
            for (Map.Entry<String, Object> entry : hashMap.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        byte[] bytes = jSONObject.toString().getBytes();
        PrivateKey generatePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode("MIICdQIBADANBgkqhkiG9w0BAQEFAASCAl8wggJbAgEAAoGBAJzsaOgs7sRuThYxFdE5HqmKb5vJvMBNZIelRXZTXcYsQ8CBHDwEVjKFacPiT3fvqZSyzvxXxpS+gbxfzE3J0I5GaEkSDWsGSMcjNNwJ36MmFthdxYTfCkR6bYwsfGuKBdo86FGuThDmbXL68tT/a0HtQgCpebQxfiEGdTluOB9pAgMBAAECgYAT7mMUukBJask4QFvJCzw9xHuQifsTYcEXCYLdGJGcjhq85Kk1Zkecex2H58K4NRSQ8nUfz/ZFBj1sM667Ypq+hFTdxAVYXNE3tNxV8bS4wBAI6z4V96P+7mmXp+/GCublxW9AyPXHWDfgyr2MX9CrDQrZfTc+NAPKUYyNspH7UQJBANmHuNEy4t+Vy4YoDPM6B/uIMq+r1RsYWNgvKzWTpaT+BXf8P1YURRMNDW5mv6I7l1gEzqLRhs7qAgKVHW7idEcCQQC4rNTetnnQicF8M/chJPococ7KTVEclJgH1xpto5N/gxMBidXQNleir3dOWetffdFH7OjzkRFcHtA+GPd88hbPAkAUqyupXO9nlSEQby/D0Ii/opJGVMpb17VhXSH65jt/8M7uNp6B/E0P4VacXdDphkX8DADiQYxQjrWAL1Drn0KzAkA8jl/XD9rt6N4LTjbxJWDmVqCqcaPxTUB1AbHm1cad/2sSDBKSjd86t3LVvGKUE3u2rBbPF3irzmbWlfVBgVi9AkAOvjfqYb939tDJ0LozfIxc6ji1mlKK15G9qUiHH0vJTMX3Yr/j8BMM8QaSEWJRquWVJ2gB0JxoaxGQioyASKS0", 2)));
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(1, generatePrivate);
        int length = bytes.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = length - i;
            if (i3 > 0) {
                byte[] doFinal = i3 > 117 ? cipher.doFinal(bytes, i, 117) : cipher.doFinal(bytes, i, i3);
                byteArrayOutputStream.write(doFinal, 0, doFinal.length);
                i2++;
                i = i2 * 117;
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            }
        }
    }

    /* renamed from: a */
    public final Socket m44037a() {
        InetSocketAddress inetSocketAddress = new InetSocketAddress(InetAddress.getByName("sdk.a79h.cn"), (new Random().nextInt(10020) % 21) + 10000);
        Socket socket = new Socket();
        socket.setKeepAlive(true);
        socket.setOOBInline(true);
        socket.setSoTimeout(BuglyStrategy.C12196a.MAX_USERDATA_VALUE_LENGTH);
        socket.setTcpNoDelay(true);
        socket.setSendBufferSize(8192);
        socket.setReceiveBufferSize(8192);
        socket.connect(inetSocketAddress, BuglyStrategy.C12196a.MAX_USERDATA_VALUE_LENGTH);
        if (socket.isConnected()) {
            return socket;
        }
        return null;
    }

    /* renamed from: a */
    public static /* synthetic */ void m44034a(AbstractC3278aq aqVar, String str, Class cls) {
        boolean z;
        C8003kZ kZVar = new C8003kZ();
        Object obj = null;
        if (str != null) {
            hj fXVar = new C4682fX(new StringReader(str));
            boolean z2 = kZVar.f26122g;
            fXVar.f13628b = z2;
            z2 = true;
            try {
                try {
                    try {
                        fXVar.mo43601A();
                        z = false;
                        obj = kZVar.m43625a(new C5138fl(cls)).m67779a(fXVar);
                    } catch (AssertionError e) {
                        AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e.getMessage());
                        assertionError.initCause(e);
                        throw assertionError;
                    } catch (IllegalStateException e2) {
                        throw new C2403aW(e2);
                    }
                } catch (EOFException e3) {
                    if (!z) {
                        throw new C2403aW(e3);
                    }
                } catch (IOException e4) {
                    throw new C2403aW(e4);
                }
                if (obj != null) {
                    try {
                        if (fXVar.mo43601A() != EnumC5175gF.END_DOCUMENT) {
                            throw new C11217pN("JSON document was not fully consumed.");
                        }
                    } catch (kj e5) {
                        throw new C2403aW((Throwable) e5);
                    } catch (IOException e6) {
                        throw new C11217pN(e6);
                    }
                }
            } finally {
                fXVar.f13628b = z2;
            }
        }
        aqVar.mo33536a(obj);
    }
}
