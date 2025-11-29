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

/* renamed from: com.niming.weipa.utils.ad */
/* loaded from: classes2.dex */
public final class UuidUtils {

    /* renamed from: a */
    protected static final String f32621a = "xsl_dou_m_device_id.xml";

    /* renamed from: b */
    protected static final String f32622b = ".xsl_dou_m_device_id.txt";

    /* renamed from: c */
    protected static final String f32623c = "xsl_dou_m_device_id";

    /* renamed from: d */
    protected static final String f32624d = "cyril'98";

    /* renamed from: e */
    protected static UUID f32625e;

    public UuidUtils(Context context) {
        if (f32625e == null) {
            synchronized (UuidUtils.class) {
                if (f32625e == null) {
                    SharedPreferences sharedPreferences = context.getSharedPreferences(f32621a, 0);
                    String string = sharedPreferences.getString(f32623c, null);
                    if (string != null) {
                        f32625e = UUID.fromString(string);
                    } else {
                        if (m6620b() != null) {
                            f32625e = UUID.fromString(m6620b());
                        } else {
                            String string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
                            try {
                                if (!"9774d56d682e549c".equals(string2)) {
                                    f32625e = UUID.nameUUIDFromBytes(string2.getBytes("utf8"));
                                    try {
                                        m6621a(f32625e.toString());
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                } else {
                                    String deviceId = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
                                    f32625e = deviceId != null ? UUID.nameUUIDFromBytes(deviceId.getBytes("utf8")) : UUID.randomUUID();
                                    try {
                                        m6621a(f32625e.toString());
                                    } catch (Exception e2) {
                                        e2.printStackTrace();
                                    }
                                }
                            } catch (UnsupportedEncodingException e3) {
                                throw new RuntimeException(e3);
                            }
                        }
                        sharedPreferences.edit().putString(f32623c, f32625e.toString()).commit();
                    }
                }
            }
        }
    }

    /* renamed from: b */
    private static String m6620b() {
        LogUtils.m31413b("获取uuid从sd获取");
        try {
            File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath());
            File file2 = new File(file, f32622b);
            LogUtils.m31413b("获取uuid从sd获取" + file2.getAbsolutePath());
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
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static void m6621a(String str) {
        LogUtils.m31413b("sd saveDeviceUuidToSD" + str);
        File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath(), f32622b);
        if (!file.exists()) {
            try {
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), "utf-8");
                try {
                    outputStreamWriter.write(str);
                    outputStreamWriter.flush();
                    outputStreamWriter.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } catch (FileNotFoundException e2) {
                e2.printStackTrace();
            } catch (UnsupportedEncodingException e3) {
                e3.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public UUID m6622a() {
        return f32625e;
    }
}
