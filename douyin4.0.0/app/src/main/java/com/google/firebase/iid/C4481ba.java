package com.google.firebase.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.core.content.ContextCompat;
import com.google.android.gms.internal.p218c.C3424i;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Properties;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.firebase.iid.ba */
/* loaded from: classes2.dex */
public final class C4481ba {
    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final C4479az m16554a(Context context, String str) throws C4484e {
        C4479az c = m16541c(context, str);
        return c != null ? c : m16543b(context, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: b */
    public final C4479az m16543b(Context context, String str) {
        C4479az azVar = new C4479az(C4483d.m16538a(), System.currentTimeMillis());
        C4479az a = m16552a(context, str, azVar, true);
        if (a == null || a.equals(azVar)) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                Log.d("FirebaseInstanceId", "Generated new key");
            }
            m16553a(context, str, azVar);
            return azVar;
        }
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "Loaded key after generating new one, using loaded one");
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m16555a(Context context) {
        File[] listFiles;
        for (File file : m16544b(context).listFiles()) {
            if (file.getName().startsWith("com.google.InstanceId")) {
                file.delete();
            }
        }
    }

    @Nullable
    /* renamed from: c */
    private final C4479az m16541c(Context context, String str) throws C4484e {
        C4484e e;
        C4479az d;
        try {
            d = m16540d(context, str);
        } catch (C4484e e2) {
            e = e2;
        }
        if (d != null) {
            m16553a(context, str, d);
            return d;
        }
        e = null;
        try {
            C4479az a = m16551a(context.getSharedPreferences("com.google.android.gms.appid", 0), str);
            if (a != null) {
                m16552a(context, str, a, false);
                return a;
            }
        } catch (C4484e e3) {
            e = e3;
        }
        if (e == null) {
            return null;
        }
        throw e;
    }

    /* renamed from: a */
    private static KeyPair m16549a(String str, String str2) throws C4484e {
        try {
            byte[] decode = Base64.decode(str, 8);
            byte[] decode2 = Base64.decode(str2, 8);
            try {
                KeyFactory instance = KeyFactory.getInstance("RSA");
                return new KeyPair(instance.generatePublic(new X509EncodedKeySpec(decode)), instance.generatePrivate(new PKCS8EncodedKeySpec(decode2)));
            } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
                String valueOf = String.valueOf(e);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 19);
                sb.append("Invalid key stored ");
                sb.append(valueOf);
                Log.w("FirebaseInstanceId", sb.toString());
                throw new C4484e(e);
            }
        } catch (IllegalArgumentException e2) {
            throw new C4484e(e2);
        }
    }

    @Nullable
    /* renamed from: d */
    private final C4479az m16540d(Context context, String str) throws C4484e {
        File e = m16539e(context, str);
        if (!e.exists()) {
            return null;
        }
        try {
            return m16550a(e);
        } catch (C4484e | IOException e2) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String valueOf = String.valueOf(e2);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 40);
                sb.append("Failed to read key from file, retrying: ");
                sb.append(valueOf);
                Log.d("FirebaseInstanceId", sb.toString());
            }
            try {
                return m16550a(e);
            } catch (IOException e3) {
                String valueOf2 = String.valueOf(e3);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 45);
                sb2.append("IID file exists, but failed to read from it: ");
                sb2.append(valueOf2);
                Log.w("FirebaseInstanceId", sb2.toString());
                throw new C4484e(e3);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0071 A[Catch: Throwable -> 0x00ab, TryCatch #6 {Throwable -> 0x00ab, blocks: (B:8:0x0047, B:10:0x004e, B:13:0x0056, B:20:0x0069, B:22:0x0071, B:23:0x0095), top: B:44:0x0047 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a1 A[Catch: Throwable -> 0x00ba, TRY_ENTER, TRY_LEAVE, TryCatch #5 {IOException -> 0x00c4, blocks: (B:6:0x0039, B:16:0x0062, B:26:0x00a4, B:7:0x0043, B:15:0x005f, B:25:0x00a1, B:35:0x00b3, B:36:0x00b6), top: B:46:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b3 A[Catch: Throwable -> 0x00ba, TRY_ENTER, TryCatch #5 {IOException -> 0x00c4, blocks: (B:6:0x0039, B:16:0x0062, B:26:0x00a4, B:7:0x0043, B:15:0x005f, B:25:0x00a1, B:35:0x00b3, B:36:0x00b6), top: B:46:0x0039 }] */
    @androidx.annotation.Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.google.firebase.iid.C4479az m16552a(android.content.Context r9, java.lang.String r10, com.google.firebase.iid.C4479az r11, boolean r12) {
        /*
            r8 = this;
            java.lang.String r0 = "FirebaseInstanceId"
            r1 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            if (r0 == 0) goto L_0x0010
            java.lang.String r0 = "FirebaseInstanceId"
            java.lang.String r2 = "Writing key to properties file"
            android.util.Log.d(r0, r2)
        L_0x0010:
            java.util.Properties r0 = new java.util.Properties
            r0.<init>()
            java.lang.String r2 = "pub"
            java.lang.String r3 = com.google.firebase.iid.C4479az.m16571a(r11)
            r0.setProperty(r2, r3)
            java.lang.String r2 = "pri"
            java.lang.String r3 = com.google.firebase.iid.C4479az.m16569b(r11)
            r0.setProperty(r2, r3)
            java.lang.String r2 = "cre"
            long r3 = com.google.firebase.iid.C4479az.m16567c(r11)
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r0.setProperty(r2, r3)
            java.io.File r9 = m16539e(r9, r10)
            r10 = 0
            r9.createNewFile()     // Catch: IOException -> 0x00c4
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile     // Catch: IOException -> 0x00c4
            java.lang.String r3 = "rw"
            r2.<init>(r9, r3)     // Catch: IOException -> 0x00c4
            java.nio.channels.FileChannel r9 = r2.getChannel()     // Catch: Throwable -> 0x00ba
            r9.lock()     // Catch: Throwable -> 0x00ab
            r3 = 0
            if (r12 == 0) goto L_0x0095
            long r5 = r9.size()     // Catch: Throwable -> 0x00ab
            int r12 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r12 <= 0) goto L_0x0095
            r9.position(r3)     // Catch: e -> 0x0066, IOException -> 0x0068, all -> 0x00a8, Throwable -> 0x00ab
            com.google.firebase.iid.az r11 = m16545a(r9)     // Catch: e -> 0x0066, IOException -> 0x0068, all -> 0x00a8, Throwable -> 0x00ab
            if (r9 == 0) goto L_0x0062
            m16546a(r10, r9)     // Catch: Throwable -> 0x00ba
        L_0x0062:
            m16547a(r10, r2)     // Catch: IOException -> 0x00c4
            return r11
        L_0x0066:
            r12 = move-exception
            goto L_0x0069
        L_0x0068:
            r12 = move-exception
        L_0x0069:
            java.lang.String r5 = "FirebaseInstanceId"
            boolean r1 = android.util.Log.isLoggable(r5, r1)     // Catch: Throwable -> 0x00ab
            if (r1 == 0) goto L_0x0095
            java.lang.String r1 = "FirebaseInstanceId"
            java.lang.String r12 = java.lang.String.valueOf(r12)     // Catch: Throwable -> 0x00ab
            java.lang.String r5 = java.lang.String.valueOf(r12)     // Catch: Throwable -> 0x00ab
            int r5 = r5.length()     // Catch: Throwable -> 0x00ab
            int r5 = r5 + 64
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: Throwable -> 0x00ab
            r6.<init>(r5)     // Catch: Throwable -> 0x00ab
            java.lang.String r5 = "Tried reading key pair before writing new one, but failed with: "
            r6.append(r5)     // Catch: Throwable -> 0x00ab
            r6.append(r12)     // Catch: Throwable -> 0x00ab
            java.lang.String r12 = r6.toString()     // Catch: Throwable -> 0x00ab
            android.util.Log.d(r1, r12)     // Catch: Throwable -> 0x00ab
        L_0x0095:
            r9.position(r3)     // Catch: Throwable -> 0x00ab
            java.io.OutputStream r12 = java.nio.channels.Channels.newOutputStream(r9)     // Catch: Throwable -> 0x00ab
            r0.store(r12, r10)     // Catch: Throwable -> 0x00ab
            if (r9 == 0) goto L_0x00a4
            m16546a(r10, r9)     // Catch: Throwable -> 0x00ba
        L_0x00a4:
            m16547a(r10, r2)     // Catch: IOException -> 0x00c4
            return r11
        L_0x00a8:
            r11 = move-exception
            r12 = r10
            goto L_0x00b1
        L_0x00ab:
            r11 = move-exception
            throw r11     // Catch: all -> 0x00ad
        L_0x00ad:
            r12 = move-exception
            r7 = r12
            r12 = r11
            r11 = r7
        L_0x00b1:
            if (r9 == 0) goto L_0x00b6
            m16546a(r12, r9)     // Catch: Throwable -> 0x00ba
        L_0x00b6:
            throw r11     // Catch: Throwable -> 0x00ba
        L_0x00b7:
            r9 = move-exception
            r11 = r10
            goto L_0x00c0
        L_0x00ba:
            r9 = move-exception
            throw r9     // Catch: all -> 0x00bc
        L_0x00bc:
            r11 = move-exception
            r7 = r11
            r11 = r9
            r9 = r7
        L_0x00c0:
            m16547a(r11, r2)     // Catch: IOException -> 0x00c4
            throw r9     // Catch: IOException -> 0x00c4
        L_0x00c4:
            r9 = move-exception
            java.lang.String r11 = "FirebaseInstanceId"
            java.lang.String r9 = java.lang.String.valueOf(r9)
            java.lang.String r12 = java.lang.String.valueOf(r9)
            int r12 = r12.length()
            int r12 = r12 + 21
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r12)
            java.lang.String r12 = "Failed to write key: "
            r0.append(r12)
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            android.util.Log.w(r11, r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.iid.C4481ba.m16552a(android.content.Context, java.lang.String, com.google.firebase.iid.az, boolean):com.google.firebase.iid.az");
    }

    /* renamed from: b */
    private static File m16544b(Context context) {
        File d = ContextCompat.m39723d(context);
        if (d != null && d.isDirectory()) {
            return d;
        }
        Log.w("FirebaseInstanceId", "noBackupFilesDir doesn't exist, using regular files directory instead");
        return context.getFilesDir();
    }

    /* renamed from: e */
    private static File m16539e(Context context, String str) {
        String sb;
        if (TextUtils.isEmpty(str)) {
            sb = "com.google.InstanceId.properties";
        } else {
            try {
                String encodeToString = Base64.encodeToString(str.getBytes("UTF-8"), 11);
                StringBuilder sb2 = new StringBuilder(String.valueOf(encodeToString).length() + 33);
                sb2.append("com.google.InstanceId_");
                sb2.append(encodeToString);
                sb2.append(".properties");
                sb = sb2.toString();
            } catch (UnsupportedEncodingException e) {
                throw new AssertionError(e);
            }
        }
        return new File(m16544b(context), sb);
    }

    /* renamed from: a */
    private final C4479az m16550a(File file) throws C4484e, IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        th = null;
        try {
            FileChannel channel = fileInputStream.getChannel();
            channel.lock(0L, Long.MAX_VALUE, true);
            C4479az a = m16545a(channel);
            if (channel != null) {
                m16546a(th, channel);
            }
            return a;
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: a */
    private static C4479az m16545a(FileChannel fileChannel) throws C4484e, IOException {
        Properties properties = new Properties();
        properties.load(Channels.newInputStream(fileChannel));
        String property = properties.getProperty("pub");
        String property2 = properties.getProperty("pri");
        if (property == null || property2 == null) {
            throw new C4484e("Invalid properties file");
        }
        try {
            return new C4479az(m16549a(property, property2), Long.parseLong(properties.getProperty("cre")));
        } catch (NumberFormatException e) {
            throw new C4484e(e);
        }
    }

    @Nullable
    /* renamed from: a */
    private static C4479az m16551a(SharedPreferences sharedPreferences, String str) throws C4484e {
        String string = sharedPreferences.getString(C4504y.m16495a(str, "|P|"), null);
        String string2 = sharedPreferences.getString(C4504y.m16495a(str, "|K|"), null);
        if (string == null || string2 == null) {
            return null;
        }
        return new C4479az(m16549a(string, string2), m16542b(sharedPreferences, str));
    }

    /* renamed from: a */
    private final void m16553a(Context context, String str, C4479az azVar) {
        String c;
        String d;
        long j;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        try {
            if (azVar.equals(m16551a(sharedPreferences, str))) {
                return;
            }
        } catch (C4484e unused) {
        }
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "Writing key to shared preferences");
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String a = C4504y.m16495a(str, "|P|");
        c = azVar.m16568c();
        edit.putString(a, c);
        String a2 = C4504y.m16495a(str, "|K|");
        d = azVar.m16566d();
        edit.putString(a2, d);
        String a3 = C4504y.m16495a(str, "cre");
        j = azVar.f25218b;
        edit.putString(a3, String.valueOf(j));
        edit.commit();
    }

    /* renamed from: b */
    private static long m16542b(SharedPreferences sharedPreferences, String str) {
        String string = sharedPreferences.getString(C4504y.m16495a(str, "cre"), null);
        if (string == null) {
            return 0L;
        }
        try {
            return Long.parseLong(string);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    /* renamed from: a */
    private static /* synthetic */ void m16546a(Throwable th, FileChannel fileChannel) {
        if (th != null) {
            try {
                fileChannel.close();
            } catch (Throwable th2) {
                C3424i.m20817a(th, th2);
            }
        } else {
            fileChannel.close();
        }
    }

    /* renamed from: a */
    private static /* synthetic */ void m16547a(Throwable th, RandomAccessFile randomAccessFile) {
        if (th != null) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                C3424i.m20817a(th, th2);
            }
        } else {
            randomAccessFile.close();
        }
    }

    /* renamed from: a */
    private static /* synthetic */ void m16548a(Throwable th, FileInputStream fileInputStream) {
        if (th != null) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                C3424i.m20817a(th, th2);
            }
        } else {
            fileInputStream.close();
        }
    }
}
