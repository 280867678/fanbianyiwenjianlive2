package com.kuaishou.weapon.p0;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.google.android.exoplayer2.audio.AacUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONArray;

/* renamed from: com.kuaishou.weapon.p0.ٴ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0203 {
    /* renamed from: ʻ  reason: contains not printable characters */
    private String m2156(int i, int i2) {
        StringBuilder sb;
        String str;
        if (i2 < 26) {
            return "u:r:untrusted_app";
        }
        if (i < i2) {
            if (i >= 26) {
                if (i2 != 27) {
                    if (i2 == 28 || i2 == 29) {
                        if (i >= 26) {
                            sb = new StringBuilder();
                            sb.append("u:r:untrusted_app");
                            sb.append("_27:s0");
                        }
                    } else if (i2 == 30) {
                        if (i >= 29) {
                            sb = new StringBuilder();
                            sb.append("u:r:untrusted_app");
                            str = "_29:s0";
                        } else {
                            sb = new StringBuilder();
                            sb.append("u:r:untrusted_app");
                            sb.append("_27:s0");
                        }
                    }
                    return sb.toString();
                } else if (i >= 26) {
                    sb = new StringBuilder();
                }
                return "u:r:untrusted_app";
            }
            sb = new StringBuilder();
            sb.append("u:r:untrusted_app");
            str = "_25:s0";
            sb.append(str);
            return sb.toString();
        }
        sb = new StringBuilder();
        sb.append("u:r:untrusted_app");
        sb.append(":s0");
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x00bb, code lost:
        if (r3 != null) goto L65;
     */
    /* renamed from: ʻ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONArray m2157(Context context) {
        BufferedReader bufferedReader;
        String substring;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/self/maps"));
        } catch (Exception unused) {
            bufferedReader = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            HashSet hashSet = new HashSet();
            String packageName = context.getPackageName();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    if (!readLine.contains("@Hw") && !readLine.contains(".apk@classes.dex") && !readLine.contains("WebViewGoogle") && !readLine.contains("FeatureFramework") && !readLine.contains("framework@oppo") && !readLine.contains("framework@mediatek")) {
                        if (hashSet.size() > 15) {
                            break;
                        }
                        if (!readLine.contains(packageName) && readLine.contains("/data/") && readLine.contains(".so")) {
                            substring = readLine.substring(readLine.indexOf("/data/"), readLine.indexOf(".so") + 3);
                        } else if (!readLine.contains(packageName) && readLine.contains("/data/") && readLine.contains(".dex")) {
                            substring = readLine.substring(readLine.indexOf("/data/"), readLine.indexOf(".dex") + 4);
                        }
                        hashSet.add(substring);
                    }
                } else {
                    break;
                }
            }
            if (hashSet.size() > 0) {
                JSONArray jSONArray = new JSONArray((Collection) hashSet);
                try {
                    bufferedReader.close();
                } catch (IOException unused2) {
                }
                return jSONArray;
            }
        } catch (Exception unused3) {
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
        try {
            bufferedReader.close();
        } catch (IOException unused5) {
        }
        return null;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public boolean m2158() {
        return Process.myUid() / AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND != 0;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public String m2159(Context context) {
        try {
            Object invoke = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            Field declaredField = invoke.getClass().getDeclaredField("mPackages");
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(invoke);
            if (map != null && map.size() > 0) {
                for (Object obj : map.keySet()) {
                    if (obj.toString().length() > 1 && !obj.toString().equals(context.getPackageName())) {
                        File file = new File("/data/data" + File.separator + obj.toString());
                        if (file.exists() && file.canWrite()) {
                            return obj.toString();
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public String m2160(Context context) {
        return context.getFilesDir().getParentFile().getAbsolutePath();
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public boolean m2161(Context context) {
        String absolutePath = context.getFilesDir().getParentFile().getAbsolutePath();
        return new File(absolutePath + File.separator + "..").canRead();
    }

    /* renamed from: ʿ  reason: contains not printable characters */
    public boolean m2162(Context context) {
        try {
            int i = context.getApplicationInfo().targetSdkVersion;
            Class<?> cls = Class.forName("android.os.SELinux");
            String str = (String) cls.getDeclaredMethod("getContext", new Class[0]).invoke(cls, new Object[0]);
            String m2156 = m2156(i, Build.VERSION.SDK_INT);
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return !str.startsWith(m2156);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: ˆ  reason: contains not printable characters */
    public int m2163(Context context) {
        FileOutputStream fileOutputStream = null;
        try {
            if (Build.VERSION.SDK_INT < 26) {
                return m2161(context) ? 1 : 0;
            }
            String str = "fk_w_" + System.currentTimeMillis();
            FileOutputStream fileOutputStream2 = new FileOutputStream(context.getFilesDir().getParentFile().getAbsolutePath() + File.separator + str);
            try {
                FileDescriptor fd = fileOutputStream2.getFD();
                Field declaredField = fd.getClass().getDeclaredField("descriptor");
                declaredField.setAccessible(true);
                declaredField.get(fd);
                String absolutePath = Files.readSymbolicLink(Paths.get(String.format("/proc/self/fd/%d", Integer.valueOf(((Integer) declaredField.get(fd)).intValue())), new String[0])).toFile().getAbsolutePath();
                if (!absolutePath.substring(absolutePath.lastIndexOf(File.separator)).equals(File.separator + str)) {
                    try {
                        fileOutputStream2.close();
                    } catch (Exception unused) {
                    }
                    return 1;
                }
                boolean canRead = new File(absolutePath.replace(str, "")).getParentFile().canRead();
                File file = new File(absolutePath);
                if (file.exists()) {
                    file.delete();
                }
                if (canRead) {
                    try {
                        fileOutputStream2.close();
                    } catch (Exception unused2) {
                    }
                    return 1;
                }
                try {
                    fileOutputStream2.close();
                } catch (Exception unused3) {
                }
                return 0;
            } catch (Exception unused4) {
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception unused5) {
                    }
                }
                return 0;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception unused6) {
                    }
                }
                throw th;
            }
        } catch (Exception unused7) {
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
