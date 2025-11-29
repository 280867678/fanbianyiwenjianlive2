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

/* renamed from: com.niming.weipa.utils.z */
/* loaded from: classes2.dex */
public final class UuidUtils {

    /* renamed from: a */
    protected static final String f29202a = "xsl_dou_m_device_id.xml";

    /* renamed from: b */
    protected static final String f29203b = ".xsl_dou_m_device_id.txt";

    /* renamed from: c */
    protected static final String f29204c = "xsl_dou_m_device_id";

    /* renamed from: d */
    protected static final String f29205d = "cyril'98";

    /* renamed from: e */
    protected static UUID f29206e;

    public UuidUtils(Context context) {
        if (f29206e == null) {
            synchronized (UuidUtils.class) {
                if (f29206e == null) {
                    SharedPreferences sharedPreferences = context.getSharedPreferences(f29202a, 0);
                    String string = sharedPreferences.getString(f29204c, null);
                    if (string != null) {
                        f29206e = UUID.fromString(string);
                    } else {
                        if (m6327b() != null) {
                            f29206e = UUID.fromString(m6327b());
                        } else {
                            String string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
                            try {
                                if (!"9774d56d682e549c".equals(string2)) {
                                    f29206e = UUID.nameUUIDFromBytes(string2.getBytes("utf8"));
                                    try {
                                        m6328a(f29206e.toString());
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                } else {
                                    String deviceId = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
                                    f29206e = deviceId != null ? UUID.nameUUIDFromBytes(deviceId.getBytes("utf8")) : UUID.randomUUID();
                                    try {
                                        m6328a(f29206e.toString());
                                    } catch (Exception e2) {
                                        e2.printStackTrace();
                                    }
                                }
                            } catch (UnsupportedEncodingException e3) {
                                throw new RuntimeException(e3);
                            }
                        }
                        sharedPreferences.edit().putString(f29204c, f29206e.toString()).commit();
                    }
                }
            }
        }
    }

    /* renamed from: b */
    private static String m6327b() {
        LogUtils.m27671b("获取uuid从sd获取");
        try {
            File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath());
            File file2 = new File(file, f29203b);
            LogUtils.m27671b("获取uuid从sd获取" + file2.getAbsolutePath());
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
    private static void m6328a(String str) {
        LogUtils.m27671b("sd saveDeviceUuidToSD" + str);
        File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath(), f29203b);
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
    public UUID m6329a() {
        return f29206e;
    }
}
