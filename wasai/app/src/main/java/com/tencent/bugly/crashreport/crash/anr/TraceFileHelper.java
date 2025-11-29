package com.tencent.bugly.crashreport.crash.anr;

import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.bugly.proguard.C3971x;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: BUGLY */
/* loaded from: classes.dex */
public class TraceFileHelper {

    /* compiled from: BUGLY */
    /* renamed from: com.tencent.bugly.crashreport.crash.anr.TraceFileHelper$a */
    /* loaded from: classes.dex */
    public static class C3898a {

        /* renamed from: a */
        public long f18227a;

        /* renamed from: b */
        public String f18228b;

        /* renamed from: c */
        public long f18229c;

        /* renamed from: d */
        public Map<String, String[]> f18230d;
    }

    /* compiled from: BUGLY */
    /* renamed from: com.tencent.bugly.crashreport.crash.anr.TraceFileHelper$b */
    /* loaded from: classes.dex */
    public interface AbstractC3899b {
        /* renamed from: a */
        boolean mo6176a(long j);

        /* renamed from: a */
        boolean mo6175a(long j, long j2, String str);

        /* renamed from: a */
        boolean mo6174a(String str, int i, String str2, String str3);
    }

    public static C3898a readTargetDumpInfo(final String str, String str2, final boolean z) {
        if (str == null || str2 == null) {
            return null;
        }
        final C3898a aVar = new C3898a();
        readTraceFile(str2, new AbstractC3899b() { // from class: com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.1
            @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.AbstractC3899b
            /* renamed from: a */
            public final boolean mo6174a(String str3, int i, String str4, String str5) {
                C3971x.m5866c("new thread %s", str3);
                if (C3898a.this.f18227a <= 0 || C3898a.this.f18229c <= 0 || C3898a.this.f18228b == null) {
                    return true;
                }
                if (C3898a.this.f18230d == null) {
                    C3898a.this.f18230d = new HashMap();
                }
                Map<String, String[]> map = C3898a.this.f18230d;
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                map.put(str3, new String[]{str4, str5, sb.toString()});
                return true;
            }

            @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.AbstractC3899b
            /* renamed from: a */
            public final boolean mo6175a(long j, long j2, String str3) {
                C3971x.m5866c("new process %s", str3);
                if (!str3.equals(str)) {
                    return true;
                }
                C3898a aVar2 = C3898a.this;
                aVar2.f18227a = j;
                aVar2.f18228b = str3;
                aVar2.f18229c = j2;
                return z;
            }

            @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.AbstractC3899b
            /* renamed from: a */
            public final boolean mo6176a(long j) {
                C3971x.m5866c("process end %d", Long.valueOf(j));
                return C3898a.this.f18227a <= 0 || C3898a.this.f18229c <= 0 || C3898a.this.f18228b == null;
            }
        });
        if (aVar.f18227a <= 0 || aVar.f18229c <= 0 || aVar.f18228b == null) {
            return null;
        }
        return aVar;
    }

    public static C3898a readFirstDumpInfo(String str, final boolean z) {
        if (str == null) {
            C3971x.m5864e("path:%s", str);
            return null;
        }
        final C3898a aVar = new C3898a();
        readTraceFile(str, new AbstractC3899b() { // from class: com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.2
            @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.AbstractC3899b
            /* renamed from: a */
            public final boolean mo6174a(String str2, int i, String str3, String str4) {
                C3971x.m5866c("new thread %s", str2);
                if (C3898a.this.f18230d == null) {
                    C3898a.this.f18230d = new HashMap();
                }
                Map<String, String[]> map = C3898a.this.f18230d;
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                map.put(str2, new String[]{str3, str4, sb.toString()});
                return true;
            }

            @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.AbstractC3899b
            /* renamed from: a */
            public final boolean mo6175a(long j, long j2, String str2) {
                C3971x.m5866c("new process %s", str2);
                C3898a aVar2 = C3898a.this;
                aVar2.f18227a = j;
                aVar2.f18228b = str2;
                aVar2.f18229c = j2;
                return z;
            }

            @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.AbstractC3899b
            /* renamed from: a */
            public final boolean mo6176a(long j) {
                C3971x.m5866c("process end %d", Long.valueOf(j));
                return false;
            }
        });
        if (aVar.f18227a > 0 && aVar.f18229c > 0 && aVar.f18228b != null) {
            return aVar;
        }
        C3971x.m5864e("first dump error %s", aVar.f18227a + " " + aVar.f18229c + " " + aVar.f18228b);
        return null;
    }

    public static void readTraceFile(String str, AbstractC3899b bVar) {
        Throwable th;
        Exception e;
        if (str != null && bVar != null) {
            File file = new File(str);
            if (file.exists()) {
                file.lastModified();
                file.length();
                BufferedReader bufferedReader = null;
                try {
                    try {
                        bufferedReader = new BufferedReader(new FileReader(file));
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    Pattern compile = Pattern.compile("-{5}\\spid\\s\\d+\\sat\\s\\d+-\\d+-\\d+\\s\\d{2}:\\d{2}:\\d{2}\\s-{5}");
                    Pattern compile2 = Pattern.compile("-{5}\\send\\s\\d+\\s-{5}");
                    Pattern compile3 = Pattern.compile("Cmd\\sline:\\s(\\S+)");
                    Pattern compile4 = Pattern.compile("\".+\"\\s(daemon\\s){0,1}prio=\\d+\\stid=\\d+\\s.*");
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
                    while (true) {
                        Object[] a = m6178a(bufferedReader, compile);
                        if (a != null) {
                            String[] split = a[1].toString().split("\\s");
                            long parseLong = Long.parseLong(split[2]);
                            long time = simpleDateFormat.parse(split[4] + " " + split[5]).getTime();
                            Object[] a2 = m6178a(bufferedReader, compile3);
                            if (a2 == null) {
                                try {
                                    bufferedReader.close();
                                    return;
                                } catch (IOException e3) {
                                    if (!C3971x.m5870a(e3)) {
                                        e3.printStackTrace();
                                        return;
                                    }
                                    return;
                                }
                            } else {
                                Matcher matcher = compile3.matcher(a2[1].toString());
                                matcher.find();
                                matcher.group(1);
                                if (!bVar.mo6175a(parseLong, time, matcher.group(1))) {
                                    try {
                                        bufferedReader.close();
                                        return;
                                    } catch (IOException e4) {
                                        if (!C3971x.m5870a(e4)) {
                                            e4.printStackTrace();
                                            return;
                                        }
                                        return;
                                    }
                                } else {
                                    while (true) {
                                        Object[] a3 = m6178a(bufferedReader, compile4, compile2);
                                        if (a3 == null) {
                                            break;
                                        } else if (a3[0] == compile4) {
                                            String obj = a3[1].toString();
                                            Matcher matcher2 = Pattern.compile("\".+\"").matcher(obj);
                                            matcher2.find();
                                            String group = matcher2.group();
                                            String substring = group.substring(1, group.length() - 1);
                                            obj.contains("NATIVE");
                                            Matcher matcher3 = Pattern.compile("tid=\\d+").matcher(obj);
                                            matcher3.find();
                                            String group2 = matcher3.group();
                                            bVar.mo6174a(substring, Integer.parseInt(group2.substring(group2.indexOf(ContainerUtils.KEY_VALUE_DELIMITER) + 1)), m6179a(bufferedReader), m6177b(bufferedReader));
                                        } else if (!bVar.mo6176a(Long.parseLong(a3[1].toString().split("\\s")[2]))) {
                                            try {
                                                bufferedReader.close();
                                                return;
                                            } catch (IOException e5) {
                                                if (!C3971x.m5870a(e5)) {
                                                    e5.printStackTrace();
                                                    return;
                                                }
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            try {
                                bufferedReader.close();
                                return;
                            } catch (IOException e6) {
                                if (!C3971x.m5870a(e6)) {
                                    e6.printStackTrace();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                } catch (Exception e7) {
                    e = e7;
                    bufferedReader = bufferedReader;
                    if (!C3971x.m5870a(e)) {
                        e.printStackTrace();
                    }
                    C3971x.m5865d("trace open fail:%s : %s", e.getClass().getName(), e.getMessage());
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e8) {
                            if (!C3971x.m5870a(e8)) {
                                e8.printStackTrace();
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e9) {
                            if (!C3971x.m5870a(e9)) {
                                e9.printStackTrace();
                            }
                        }
                    }
                    throw th;
                }
            }
        }
    }

    /* renamed from: a */
    private static Object[] m6178a(BufferedReader bufferedReader, Pattern... patternArr) throws IOException {
        if (bufferedReader == null || patternArr == null) {
            return null;
        }
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return null;
            }
            for (Pattern pattern : patternArr) {
                if (pattern.matcher(readLine).matches()) {
                    return new Object[]{pattern, readLine};
                }
            }
        }
    }

    /* renamed from: a */
    private static String m6179a(BufferedReader bufferedReader) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < 3; i++) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return null;
            }
            stringBuffer.append(readLine + IOUtils.LINE_SEPARATOR_UNIX);
        }
        return stringBuffer.toString();
    }

    /* renamed from: b */
    private static String m6177b(BufferedReader bufferedReader) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null || readLine.trim().length() <= 0) {
                break;
            }
            stringBuffer.append(readLine + IOUtils.LINE_SEPARATOR_UNIX);
        }
        return stringBuffer.toString();
    }
}
