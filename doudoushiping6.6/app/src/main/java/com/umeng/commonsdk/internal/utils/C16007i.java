package com.umeng.commonsdk.internal.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStream;

/* renamed from: com.umeng.commonsdk.internal.utils.i */
/* loaded from: classes5.dex */
public class C16007i {

    /* renamed from: com.umeng.commonsdk.internal.utils.i$a */
    /* loaded from: classes5.dex */
    public static class C16008a {

        /* renamed from: a */
        public String f49672a;

        /* renamed from: b */
        public String f49673b;

        /* renamed from: c */
        public int f49674c;

        /* renamed from: d */
        public String f49675d;

        /* renamed from: e */
        public String f49676e;

        /* renamed from: f */
        public String f49677f;

        /* renamed from: g */
        public String f49678g;

        /* renamed from: h */
        public String f49679h;

        /* renamed from: i */
        public String f49680i;

        /* renamed from: j */
        public String f49681j;

        /* renamed from: k */
        public String f49682k;

        /* renamed from: l */
        public String f49683l;
    }

    /* renamed from: a */
    public static C16008a m24525a() {
        int i;
        C16008a aVar = null;
        try {
            aVar = new C16008a();
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
                String readLine = bufferedReader.readLine();
                i = 0;
                boolean z = true;
                while (true) {
                    if (readLine == null && readLine == "") {
                        break;
                    }
                    try {
                        String[] split = readLine.split(":\\s+", 2);
                        if (z && split != null && split.length > 1) {
                            aVar.f49672a = split[1];
                            z = false;
                        }
                        if (split != null && split.length > 1 && split[0].contains("processor")) {
                            i++;
                        }
                        if (split != null && split.length > 1 && split[0].contains("Features")) {
                            aVar.f49675d = split[1];
                        }
                        if (split != null && split.length > 1 && split[0].contains("implementer")) {
                            aVar.f49676e = split[1];
                        }
                        if (split != null && split.length > 1 && split[0].contains("architecture")) {
                            aVar.f49677f = split[1];
                        }
                        if (split != null && split.length > 1 && split[0].contains("variant")) {
                            aVar.f49678g = split[1];
                        }
                        if (split != null && split.length > 1 && split[0].contains("part")) {
                            aVar.f49679h = split[1];
                        }
                        if (split != null && split.length > 1 && split[0].contains("revision")) {
                            aVar.f49680i = split[1];
                        }
                        if (split != null && split.length > 1 && split[0].contains("Hardware")) {
                            aVar.f49681j = split[1];
                        }
                        if (split != null && split.length > 1 && split[0].contains("Revision")) {
                            aVar.f49682k = split[1];
                        }
                        if (split != null && split.length > 1 && split[0].contains("Serial")) {
                            aVar.f49683l = split[1];
                        }
                        if (split != null && split.length > 1 && split[0].contains("implementer")) {
                            aVar.f49676e = split[1];
                        }
                        readLine = bufferedReader.readLine();
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
                i = 0;
                aVar.f49674c = i;
                return aVar;
            }
        } catch (Exception unused3) {
        }
        aVar.f49674c = i;
        return aVar;
    }

    /* renamed from: b */
    public static String m24524b() {
        byte[] bArr;
        String str = "";
        try {
            InputStream inputStream = new ProcessBuilder("/system/bin/cat", "/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq").start().getInputStream();
            while (inputStream.read(new byte[24]) != -1) {
                str = str + new String(bArr);
            }
            inputStream.close();
        } catch (Exception unused) {
        }
        return str.trim();
    }

    /* renamed from: c */
    public static String m24523c() {
        byte[] bArr;
        String str = "";
        try {
            InputStream inputStream = new ProcessBuilder("/system/bin/cat", "/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_min_freq").start().getInputStream();
            while (inputStream.read(new byte[24]) != -1) {
                str = str + new String(bArr);
            }
            inputStream.close();
        } catch (Exception unused) {
        }
        return str.trim();
    }

    /* renamed from: d */
    public static String m24522d() {
        try {
            return new BufferedReader(new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/scaling_cur_freq")).readLine().trim();
        } catch (Exception unused) {
            return "";
        }
    }
}
