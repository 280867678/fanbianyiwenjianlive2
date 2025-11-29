package com.tencent.bugly.crashreport.crash.anr;

import com.tencent.bugly.proguard.C12296x;
import com.tomatolive.library.utils.ConstantUtils;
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

/* loaded from: classes5.dex */
public class TraceFileHelper {

    /* renamed from: com.tencent.bugly.crashreport.crash.anr.TraceFileHelper$a */
    /* loaded from: classes5.dex */
    public static class C12223a {

        /* renamed from: a */
        public long f41567a;

        /* renamed from: b */
        public String f41568b;

        /* renamed from: c */
        public long f41569c;

        /* renamed from: d */
        public Map<String, String[]> f41570d;
    }

    /* renamed from: com.tencent.bugly.crashreport.crash.anr.TraceFileHelper$b */
    /* loaded from: classes5.dex */
    public interface AbstractC12224b {
        /* renamed from: a */
        boolean mo30897a(long j);

        /* renamed from: a */
        boolean mo30896a(long j, long j2, String str);

        /* renamed from: a */
        boolean mo30895a(String str, int i, String str2, String str3);
    }

    public static C12223a readTargetDumpInfo(final String str, String str2, final boolean z) {
        if (!(str == null || str2 == null)) {
            final C12223a aVar = new C12223a();
            readTraceFile(str2, new AbstractC12224b() { // from class: com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.1
                @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.AbstractC12224b
                /* renamed from: a */
                public final boolean mo30895a(String str3, int i, String str4, String str5) {
                    C12296x.m30571c("new thread %s", str3);
                    if (C12223a.this.f41567a > 0 && C12223a.this.f41569c > 0 && C12223a.this.f41568b != null) {
                        if (C12223a.this.f41570d == null) {
                            C12223a.this.f41570d = new HashMap();
                        }
                        Map<String, String[]> map = C12223a.this.f41570d;
                        StringBuilder sb = new StringBuilder();
                        sb.append(i);
                        map.put(str3, new String[]{str4, str5, sb.toString()});
                    }
                    return true;
                }

                @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.AbstractC12224b
                /* renamed from: a */
                public final boolean mo30896a(long j, long j2, String str3) {
                    C12296x.m30571c("new process %s", str3);
                    if (!str3.equals(str)) {
                        return true;
                    }
                    C12223a aVar2 = C12223a.this;
                    aVar2.f41567a = j;
                    aVar2.f41568b = str3;
                    aVar2.f41569c = j2;
                    return z;
                }

                @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.AbstractC12224b
                /* renamed from: a */
                public final boolean mo30897a(long j) {
                    C12296x.m30571c("process end %d", Long.valueOf(j));
                    return C12223a.this.f41567a <= 0 || C12223a.this.f41569c <= 0 || C12223a.this.f41568b == null;
                }
            });
            if (aVar.f41567a > 0 && aVar.f41569c > 0 && aVar.f41568b != null) {
                return aVar;
            }
        }
        return null;
    }

    public static C12223a readFirstDumpInfo(String str, final boolean z) {
        if (str == null) {
            C12296x.m30569e("path:%s", str);
            return null;
        }
        final C12223a aVar = new C12223a();
        readTraceFile(str, new AbstractC12224b() { // from class: com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.2
            @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.AbstractC12224b
            /* renamed from: a */
            public final boolean mo30895a(String str2, int i, String str3, String str4) {
                C12296x.m30571c("new thread %s", str2);
                if (C12223a.this.f41570d == null) {
                    C12223a.this.f41570d = new HashMap();
                }
                Map<String, String[]> map = C12223a.this.f41570d;
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                map.put(str2, new String[]{str3, str4, sb.toString()});
                return true;
            }

            @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.AbstractC12224b
            /* renamed from: a */
            public final boolean mo30896a(long j, long j2, String str2) {
                C12296x.m30571c("new process %s", str2);
                C12223a aVar2 = C12223a.this;
                aVar2.f41567a = j;
                aVar2.f41568b = str2;
                aVar2.f41569c = j2;
                return z;
            }

            @Override // com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.AbstractC12224b
            /* renamed from: a */
            public final boolean mo30897a(long j) {
                C12296x.m30571c("process end %d", Long.valueOf(j));
                return false;
            }
        });
        if (aVar.f41567a > 0 && aVar.f41569c > 0 && aVar.f41568b != null) {
            return aVar;
        }
        C12296x.m30569e("first dump error %s", aVar.f41567a + ConstantUtils.PLACEHOLDER_STR_ONE + aVar.f41569c + ConstantUtils.PLACEHOLDER_STR_ONE + aVar.f41568b);
        return null;
    }

    public static void readTraceFile(String str, AbstractC12224b bVar) {
        BufferedReader bufferedReader;
        Throwable th;
        Exception e;
        String[] split;
        if (str != null && bVar != null) {
            File file = new File(str);
            if (file.exists()) {
                file.lastModified();
                file.length();
                BufferedReader bufferedReader2 = null;
                try {
                    try {
                        bufferedReader = new BufferedReader(new FileReader(file));
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = null;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    Pattern compile = Pattern.compile("-{5}\\spid\\s\\d+\\sat\\s\\d+-\\d+-\\d+\\s\\d{2}:\\d{2}:\\d{2}\\s-{5}");
                    Pattern compile2 = Pattern.compile("-{5}\\send\\s\\d+\\s-{5}");
                    Pattern compile3 = Pattern.compile("Cmd\\sline:\\s(\\S+)");
                    Pattern compile4 = Pattern.compile("\".+\"\\s(daemon\\s){0,1}prio=\\d+\\stid=\\d+\\s.*");
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
                    while (true) {
                        Object[] a = m30899a(bufferedReader, compile);
                        if (a != null) {
                            long parseLong = Long.parseLong(a[1].toString().split("\\s")[2]);
                            long time = simpleDateFormat.parse(split[4] + ConstantUtils.PLACEHOLDER_STR_ONE + split[5]).getTime();
                            Object[] a2 = m30899a(bufferedReader, compile3);
                            if (a2 == null) {
                                try {
                                    bufferedReader.close();
                                    return;
                                } catch (IOException e3) {
                                    if (!C12296x.m30575a(e3)) {
                                        e3.printStackTrace();
                                        return;
                                    }
                                    return;
                                }
                            } else {
                                Matcher matcher = compile3.matcher(a2[1].toString());
                                matcher.find();
                                matcher.group(1);
                                simpleDateFormat = simpleDateFormat;
                                if (!bVar.mo30896a(parseLong, time, matcher.group(1))) {
                                    try {
                                        bufferedReader.close();
                                        return;
                                    } catch (IOException e4) {
                                        if (!C12296x.m30575a(e4)) {
                                            e4.printStackTrace();
                                            return;
                                        }
                                        return;
                                    }
                                } else {
                                    while (true) {
                                        Object[] a3 = m30899a(bufferedReader, compile4, compile2);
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
                                            bVar.mo30895a(substring, Integer.parseInt(group2.substring(group2.indexOf("=") + 1)), m30900a(bufferedReader), m30898b(bufferedReader));
                                        } else if (!bVar.mo30897a(Long.parseLong(a3[1].toString().split("\\s")[2]))) {
                                            try {
                                                bufferedReader.close();
                                                return;
                                            } catch (IOException e5) {
                                                if (!C12296x.m30575a(e5)) {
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
                                if (!C12296x.m30575a(e6)) {
                                    e6.printStackTrace();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                } catch (Exception e7) {
                    e = e7;
                    bufferedReader2 = bufferedReader;
                    if (!C12296x.m30575a(e)) {
                        e.printStackTrace();
                    }
                    C12296x.m30570d("trace open fail:%s : %s", e.getClass().getName(), e.getMessage());
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException e8) {
                            if (!C12296x.m30575a(e8)) {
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
                            if (!C12296x.m30575a(e9)) {
                                e9.printStackTrace();
                            }
                        }
                    }
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        if (r5.matcher(r1).matches() == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
        return new java.lang.Object[]{r5, r1};
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0003, code lost:
        if (r8 != null) goto L5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0006, code lost:
        r1 = r7.readLine();
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000a, code lost:
        if (r1 == null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000c, code lost:
        r2 = r8.length;
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x000f, code lost:
        if (r4 >= r2) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0011, code lost:
        r5 = r8[r4];
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.Object[] m30899a(java.io.BufferedReader r7, java.util.regex.Pattern... r8) throws java.io.IOException {
        /*
            r0 = 0
            if (r7 == 0) goto L29
            if (r8 != 0) goto L6
            goto L29
        L6:
            java.lang.String r1 = r7.readLine()
            if (r1 == 0) goto L29
            int r2 = r8.length
            r3 = 0
            r4 = 0
        Lf:
            if (r4 >= r2) goto L6
            r5 = r8[r4]
            java.util.regex.Matcher r6 = r5.matcher(r1)
            boolean r6 = r6.matches()
            if (r6 == 0) goto L26
            r7 = 2
            java.lang.Object[] r7 = new java.lang.Object[r7]
            r7[r3] = r5
            r8 = 1
            r7[r8] = r1
            return r7
        L26:
            int r4 = r4 + 1
            goto Lf
        L29:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.crash.anr.TraceFileHelper.m30899a(java.io.BufferedReader, java.util.regex.Pattern[]):java.lang.Object[]");
    }

    /* renamed from: a */
    private static String m30900a(BufferedReader bufferedReader) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < 3; i++) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return null;
            }
            stringBuffer.append(readLine + "\n");
        }
        return stringBuffer.toString();
    }

    /* renamed from: b */
    private static String m30898b(BufferedReader bufferedReader) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null || readLine.trim().length() <= 0) {
                break;
            }
            stringBuffer.append(readLine + "\n");
        }
        return stringBuffer.toString();
    }
}
