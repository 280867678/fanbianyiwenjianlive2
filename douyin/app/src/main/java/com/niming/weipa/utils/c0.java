package com.niming.weipa.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.blankj.utilcode.util.LogUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.util.UUID;

/* compiled from: UuidUtils.java */
/* loaded from: classes2.dex */
public final class c0 {

    /* renamed from: a  reason: collision with root package name */
    protected static final String f9292a = "xsl_dou_m_device_id.xml";

    /* renamed from: b  reason: collision with root package name */
    protected static final String f9293b = ".xsl_dou_m_device_id.txt";

    /* renamed from: c  reason: collision with root package name */
    protected static final String f9294c = "xsl_dou_m_device_id";

    /* renamed from: d  reason: collision with root package name */
    protected static final String f9295d = "cyril'98";
    protected static UUID e;

    public c0(Context context) {
        if (e == null) {
            synchronized (c0.class) {
                if (e == null) {
                    SharedPreferences sharedPreferences = context.getSharedPreferences(f9292a, 0);
                    String string = sharedPreferences.getString(f9294c, null);
                    if (string != null) {
                        e = UUID.fromString(string);
                    } else {
                        if (b() != null) {
                            e = UUID.fromString(b());
                        } else {
                            String string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
                            try {
                                if (!"9774d56d682e549c".equals(string2)) {
                                    e = UUID.nameUUIDFromBytes(string2.getBytes("utf8"));
                                    try {
                                        a(e.toString());
                                    } catch (Exception e2) {
                                        e2.printStackTrace();
                                    }
                                } else {
                                    String deviceId = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
                                    e = deviceId != null ? UUID.nameUUIDFromBytes(deviceId.getBytes("utf8")) : UUID.randomUUID();
                                    try {
                                        a(e.toString());
                                    } catch (Exception e3) {
                                        e3.printStackTrace();
                                    }
                                }
                            } catch (UnsupportedEncodingException e4) {
                                throw new RuntimeException(e4);
                            }
                        }
                        sharedPreferences.edit().putString(f9294c, e.toString()).commit();
                    }
                }
            }
        }
    }

    private static void a(String str) {
        LogUtils.b("sd saveDeviceUuidToSD" + str);
        File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath(), f9293b);
        if (!file.exists()) {
            try {
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), "utf-8");
                try {
                    outputStreamWriter.write(str);
                    outputStreamWriter.flush();
                    outputStreamWriter.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            } catch (FileNotFoundException e3) {
                e3.printStackTrace();
            } catch (UnsupportedEncodingException e4) {
                e4.printStackTrace();
            }
        }
    }

    private static String b() {
        LogUtils.b("获取uuid从sd获取");
        try {
            File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath());
            File file2 = new File(file, f9293b);
            LogUtils.b("获取uuid从sd获取" + file2.getAbsolutePath());
            if (file.exists() && file2.exists()) {
                FileReader fileReader = new FileReader(file2);
                StringBuilder sb = new StringBuilder();
                char[] cArr = new char[100];
                while (true) {
                    int read = fileReader.read(cArr);
                    if (read <= 0) {
                        return UUID.fromString(sb.toString()).toString();
                    }
                    sb.append(cArr, 0, read);
                }
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public UUID a() {
        return e;
    }
}
