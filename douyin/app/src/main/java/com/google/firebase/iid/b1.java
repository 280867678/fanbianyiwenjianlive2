package com.google.firebase.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.core.content.c;
import c.c.a.a.d.c.i;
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
/* loaded from: classes.dex */
public final class b1 {
    @Nullable
    private final a1 c(Context context, String str) throws f {
        f e;
        a1 d2;
        try {
            d2 = d(context, str);
        } catch (f e2) {
            e = e2;
        }
        if (d2 != null) {
            a(context, str, d2);
            return d2;
        }
        e = null;
        try {
            a1 a2 = a(context.getSharedPreferences("com.google.android.gms.appid", 0), str);
            if (a2 != null) {
                a(context, str, a2, false);
                return a2;
            }
        } catch (f e3) {
            e = e3;
        }
        if (e == null) {
            return null;
        }
        throw e;
    }

    @Nullable
    private final a1 d(Context context, String str) throws f {
        File e = e(context, str);
        if (!e.exists()) {
            return null;
        }
        try {
            return a(e);
        } catch (f | IOException e2) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String valueOf = String.valueOf(e2);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 40);
                sb.append("Failed to read key from file, retrying: ");
                sb.append(valueOf);
                Log.d("FirebaseInstanceId", sb.toString());
            }
            try {
                return a(e);
            } catch (IOException e3) {
                String valueOf2 = String.valueOf(e3);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 45);
                sb2.append("IID file exists, but failed to read from it: ");
                sb2.append(valueOf2);
                Log.w("FirebaseInstanceId", sb2.toString());
                throw new f(e3);
            }
        }
    }

    private static File e(Context context, String str) {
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
        return new File(b(context), sb);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final a1 a(Context context, String str) throws f {
        a1 c2 = c(context, str);
        return c2 != null ? c2 : b(context, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final a1 b(Context context, String str) {
        a1 a1Var = new a1(e.a(), System.currentTimeMillis());
        a1 a2 = a(context, str, a1Var, true);
        if (a2 == null || a2.equals(a1Var)) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                Log.d("FirebaseInstanceId", "Generated new key");
            }
            a(context, str, a1Var);
            return a1Var;
        }
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "Loaded key after generating new one, using loaded one");
        }
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context) {
        File[] listFiles;
        for (File file : b(context).listFiles()) {
            if (file.getName().startsWith("com.google.InstanceId")) {
                file.delete();
            }
        }
    }

    private static KeyPair a(String str, String str2) throws f {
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
                throw new f(e);
            }
        } catch (IllegalArgumentException e2) {
            throw new f(e2);
        }
    }

    private static File b(Context context) {
        File f = c.f(context);
        if (f != null && f.isDirectory()) {
            return f;
        }
        Log.w("FirebaseInstanceId", "noBackupFilesDir doesn't exist, using regular files directory instead");
        return context.getFilesDir();
    }

    private static long b(SharedPreferences sharedPreferences, String str) {
        String string = sharedPreferences.getString(z.a(str, "cre"), null);
        if (string == null) {
            return 0L;
        }
        try {
            return Long.parseLong(string);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Throwable, com.google.firebase.iid.a1, java.lang.String] */
    @Nullable
    private final a1 a(Context context, String str, a1 a1Var, boolean z) {
        String c2;
        String d2;
        long j;
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "Writing key to properties file");
        }
        Properties properties = new Properties();
        c2 = a1Var.c();
        properties.setProperty("pub", c2);
        d2 = a1Var.d();
        properties.setProperty("pri", d2);
        j = a1Var.f7103b;
        properties.setProperty("cre", String.valueOf(j));
        File e = e(context, str);
        th = 0;
        try {
            e.createNewFile();
            RandomAccessFile randomAccessFile = new RandomAccessFile(e, "rw");
            FileChannel channel = randomAccessFile.getChannel();
            try {
                channel.lock();
                if (z && channel.size() > 0) {
                    try {
                        channel.position(0L);
                        a1 a2 = a(channel);
                        a((Throwable) th, randomAccessFile);
                        return a2;
                    } catch (f | IOException e2) {
                        if (Log.isLoggable("FirebaseInstanceId", 3)) {
                            String valueOf = String.valueOf(e2);
                            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 64);
                            sb.append("Tried reading key pair before writing new one, but failed with: ");
                            sb.append(valueOf);
                            Log.d("FirebaseInstanceId", sb.toString());
                        }
                    }
                }
                channel.position(0L);
                properties.store(Channels.newOutputStream(channel), (String) th);
                if (channel != null) {
                    a((Throwable) th, channel);
                }
                a((Throwable) th, randomAccessFile);
                return a1Var;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } catch (IOException e3) {
            String valueOf2 = String.valueOf(e3);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 21);
            sb2.append("Failed to write key: ");
            sb2.append(valueOf2);
            Log.w("FirebaseInstanceId", sb2.toString());
            return th;
        }
    }

    private final a1 a(File file) throws f, IOException {
        try {
            FileChannel channel = new FileInputStream(file).getChannel();
            channel.lock(0L, Long.MAX_VALUE, true);
            a1 a2 = a(channel);
            th = null;
            if (channel != null) {
                a(th, channel);
            }
            return a2;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    private static a1 a(FileChannel fileChannel) throws f, IOException {
        Properties properties = new Properties();
        properties.load(Channels.newInputStream(fileChannel));
        String property = properties.getProperty("pub");
        String property2 = properties.getProperty("pri");
        if (property == null || property2 == null) {
            throw new f("Invalid properties file");
        }
        try {
            return new a1(a(property, property2), Long.parseLong(properties.getProperty("cre")));
        } catch (NumberFormatException e) {
            throw new f(e);
        }
    }

    @Nullable
    private static a1 a(SharedPreferences sharedPreferences, String str) throws f {
        String string = sharedPreferences.getString(z.a(str, "|P|"), null);
        String string2 = sharedPreferences.getString(z.a(str, "|K|"), null);
        if (string == null || string2 == null) {
            return null;
        }
        return new a1(a(string, string2), b(sharedPreferences, str));
    }

    private final void a(Context context, String str, a1 a1Var) {
        String c2;
        String d2;
        long j;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        try {
            if (a1Var.equals(a(sharedPreferences, str))) {
                return;
            }
        } catch (f unused) {
        }
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "Writing key to shared preferences");
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String a2 = z.a(str, "|P|");
        c2 = a1Var.c();
        edit.putString(a2, c2);
        String a3 = z.a(str, "|K|");
        d2 = a1Var.d();
        edit.putString(a3, d2);
        String a4 = z.a(str, "cre");
        j = a1Var.f7103b;
        edit.putString(a4, String.valueOf(j));
        edit.commit();
    }

    private static /* synthetic */ void a(Throwable th, FileChannel fileChannel) {
        if (th != null) {
            try {
                fileChannel.close();
            } catch (Throwable th2) {
                i.a(th, th2);
            }
        } else {
            fileChannel.close();
        }
    }

    private static /* synthetic */ void a(Throwable th, RandomAccessFile randomAccessFile) {
        if (th != null) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                i.a(th, th2);
            }
        } else {
            randomAccessFile.close();
        }
    }

    private static /* synthetic */ void a(Throwable th, FileInputStream fileInputStream) {
        if (th != null) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                i.a(th, th2);
            }
        } else {
            fileInputStream.close();
        }
    }
}
