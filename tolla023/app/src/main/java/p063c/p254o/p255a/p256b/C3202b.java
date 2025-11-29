package p063c.p254o.p255a.p256b;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* renamed from: c.o.a.b.b */
/* loaded from: classes.dex */
public class C3202b {

    /* renamed from: c.o.a.b.b$a */
    /* loaded from: classes.dex */
    public static class C3203a {

        /* renamed from: a */
        public int f13258a;

        /* renamed from: b */
        public String f13259b;

        /* renamed from: c */
        public String f13260c;

        public C3203a(int i, String str, String str2) {
            this.f13258a = i;
            this.f13259b = str;
            this.f13260c = str2;
        }
    }

    /* renamed from: a */
    public static C3203a m15889a(String str, boolean z) {
        return m15888b(new String[]{str}, z, true);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:(4:6|7|(1:9)(1:161)|10)|(7:12|13|14|15|(3:17|(2:19|20)(2:22|23)|21)|24|25)|(19:47|48|49|50|51|52|54|55|(3:56|57|(1:59))|(2:61|(1:63)(0))|29|(1:31)|(1:33)|35|36|(1:38)(1:44)|(1:40)|41|42)(1:27)|28|29|(0)|(0)|35|36|(0)(0)|(0)|41|42) */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x014b, code lost:
        if (r10 != null) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f7, code lost:
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f8, code lost:
        r2.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x016f, code lost:
        if (r10 != null) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0171, code lost:
        r10.destroy();
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0174, code lost:
        r8 = r9;
        r10 = r1;
        r1 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0137 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x019b A[Catch: IOException -> 0x0197, TryCatch #9 {IOException -> 0x0197, blocks: (B:120:0x0193, B:109:0x019b, B:111:0x01a0), top: B:119:0x0193 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01a0 A[Catch: IOException -> 0x0197, TRY_LEAVE, TryCatch #9 {IOException -> 0x0197, blocks: (B:120:0x0193, B:109:0x019b, B:111:0x01a0), top: B:119:0x0193 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0193 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ee A[Catch: IOException -> 0x00f7, TryCatch #0 {IOException -> 0x00f7, blocks: (B:29:0x00e9, B:31:0x00ee, B:33:0x00f3), top: B:28:0x00e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f3 A[Catch: IOException -> 0x00f7, TRY_LEAVE, TryCatch #0 {IOException -> 0x00f7, blocks: (B:29:0x00e9, B:31:0x00ee, B:33:0x00f3), top: B:28:0x00e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0163 A[Catch: IOException -> 0x015f, TryCatch #21 {IOException -> 0x015f, blocks: (B:86:0x015b, B:73:0x0163, B:75:0x0168), top: B:85:0x015b }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0168 A[Catch: IOException -> 0x015f, TRY_LEAVE, TryCatch #21 {IOException -> 0x015f, blocks: (B:86:0x015b, B:73:0x0163, B:75:0x0168), top: B:85:0x015b }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x015b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x013f A[Catch: IOException -> 0x013b, TryCatch #7 {IOException -> 0x013b, blocks: (B:104:0x0137, B:95:0x013f, B:97:0x0144), top: B:103:0x0137 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0144 A[Catch: IOException -> 0x013b, TRY_LEAVE, TryCatch #7 {IOException -> 0x013b, blocks: (B:104:0x0137, B:95:0x013f, B:97:0x0144), top: B:103:0x0137 }] */
    /* JADX WARN: Type inference failed for: r10v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r10v24, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C3203a m15888b(String[] strArr, boolean z, boolean z2) {
        Process process;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        StringBuilder sb;
        Process process2;
        DataOutputStream dataOutputStream;
        DataOutputStream dataOutputStream2;
        BufferedReader bufferedReader3;
        BufferedReader bufferedReader4;
        int i;
        StringBuilder sb2;
        int i2;
        DataOutputStream dataOutputStream3;
        Process process3;
        Process process4;
        DataOutputStream dataOutputStream4 = null;
        String str = null;
        if (strArr != null) {
            try {
                if (strArr.length != 0) {
                    try {
                        process = Runtime.getRuntime().exec(z ? "su" : "sh");
                    } catch (IOException e) {
                        e = e;
                        sb = null;
                        process2 = null;
                        dataOutputStream = null;
                    } catch (Exception e2) {
                        e = e2;
                        sb = null;
                        process2 = null;
                        dataOutputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        process = null;
                        bufferedReader = null;
                    }
                    try {
                        dataOutputStream3 = new DataOutputStream(process.getOutputStream());
                        try {
                            try {
                                for (String str2 : strArr) {
                                    if (str2 != null) {
                                        dataOutputStream3.write(str2.getBytes());
                                        dataOutputStream3.writeBytes("\n");
                                        dataOutputStream3.flush();
                                    }
                                }
                                dataOutputStream3.writeBytes("exit\n");
                                dataOutputStream3.flush();
                                i2 = process.waitFor();
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedReader = null;
                                bufferedReader2 = null;
                            }
                        } catch (IOException e3) {
                            e = e3;
                            process2 = process;
                            sb = null;
                            dataOutputStream = null;
                            bufferedReader3 = null;
                            bufferedReader4 = null;
                            dataOutputStream2 = dataOutputStream3;
                            i = -1;
                            e.printStackTrace();
                            if (dataOutputStream2 != null) {
                                try {
                                    dataOutputStream2.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            if (bufferedReader3 != null) {
                                bufferedReader3.close();
                            }
                            if (bufferedReader4 != null) {
                                bufferedReader4.close();
                            }
                        } catch (Exception e5) {
                            e = e5;
                            process2 = process;
                            sb = null;
                            dataOutputStream = null;
                            bufferedReader3 = null;
                            bufferedReader4 = null;
                            dataOutputStream2 = dataOutputStream3;
                            i = -1;
                            e.printStackTrace();
                            if (dataOutputStream2 != null) {
                                try {
                                    dataOutputStream2.close();
                                } catch (IOException e6) {
                                    e6.printStackTrace();
                                }
                            }
                            if (bufferedReader3 != null) {
                                bufferedReader3.close();
                            }
                            if (bufferedReader4 != null) {
                                bufferedReader4.close();
                            }
                        }
                    } catch (IOException e7) {
                        e = e7;
                        process2 = process;
                        sb = null;
                        dataOutputStream = null;
                        BufferedReader bufferedReader5 = dataOutputStream;
                        bufferedReader3 = bufferedReader5;
                        bufferedReader4 = bufferedReader3;
                        dataOutputStream2 = bufferedReader5;
                        i = -1;
                        e.printStackTrace();
                        if (dataOutputStream2 != null) {
                        }
                        if (bufferedReader3 != null) {
                        }
                        if (bufferedReader4 != null) {
                        }
                    } catch (Exception e8) {
                        e = e8;
                        process2 = process;
                        sb = null;
                        dataOutputStream = null;
                        dataOutputStream2 = dataOutputStream;
                        bufferedReader3 = dataOutputStream2;
                        bufferedReader4 = bufferedReader3;
                        i = -1;
                        e.printStackTrace();
                        if (dataOutputStream2 != null) {
                        }
                        if (bufferedReader3 != null) {
                        }
                        if (bufferedReader4 != null) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader = null;
                        bufferedReader2 = bufferedReader;
                        if (dataOutputStream4 != null) {
                        }
                        if (bufferedReader != null) {
                        }
                        if (bufferedReader2 != null) {
                        }
                        if (process != null) {
                        }
                        throw th;
                    }
                    if (z2 != 0) {
                        try {
                            sb2 = new StringBuilder();
                            try {
                                ?? sb3 = new StringBuilder();
                                try {
                                    bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                                    try {
                                        bufferedReader2 = new BufferedReader(new InputStreamReader(process.getErrorStream()));
                                        while (true) {
                                            try {
                                                String readLine = bufferedReader.readLine();
                                                if (readLine != null) {
                                                    sb2.append(readLine);
                                                }
                                            } catch (IOException e9) {
                                                process4 = process;
                                                sb = sb2;
                                                e = e9;
                                                bufferedReader4 = bufferedReader2;
                                                bufferedReader3 = bufferedReader;
                                                dataOutputStream2 = dataOutputStream3;
                                                i = i2;
                                                dataOutputStream = sb3;
                                                process2 = process4;
                                                e.printStackTrace();
                                                if (dataOutputStream2 != null) {
                                                }
                                                if (bufferedReader3 != null) {
                                                }
                                                if (bufferedReader4 != null) {
                                                }
                                            } catch (Exception e10) {
                                                process3 = process;
                                                sb = sb2;
                                                e = e10;
                                                bufferedReader4 = bufferedReader2;
                                                bufferedReader3 = bufferedReader;
                                                dataOutputStream2 = dataOutputStream3;
                                                i = i2;
                                                dataOutputStream = sb3;
                                                process2 = process3;
                                                e.printStackTrace();
                                                if (dataOutputStream2 != null) {
                                                }
                                                if (bufferedReader3 != null) {
                                                }
                                                if (bufferedReader4 != null) {
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                dataOutputStream4 = dataOutputStream3;
                                                if (dataOutputStream4 != null) {
                                                    try {
                                                        dataOutputStream4.close();
                                                    } catch (IOException e11) {
                                                        e11.printStackTrace();
                                                        if (process != null) {
                                                            process.destroy();
                                                        }
                                                        throw th;
                                                    }
                                                }
                                                if (bufferedReader != null) {
                                                    bufferedReader.close();
                                                }
                                                if (bufferedReader2 != null) {
                                                    bufferedReader2.close();
                                                }
                                                if (process != null) {
                                                }
                                                throw th;
                                            }
                                        }
                                        while (true) {
                                            String readLine2 = bufferedReader2.readLine();
                                            z2 = sb3;
                                            if (readLine2 != null) {
                                                sb3.append(readLine2);
                                            }
                                        }
                                        dataOutputStream3.close();
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                        if (bufferedReader2 != null) {
                                            bufferedReader2.close();
                                        }
                                        process.destroy();
                                    } catch (IOException e12) {
                                        bufferedReader4 = null;
                                        process4 = process;
                                        sb = sb2;
                                        e = e12;
                                    } catch (Exception e13) {
                                        bufferedReader4 = null;
                                        process3 = process;
                                        sb = sb2;
                                        e = e13;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        bufferedReader2 = null;
                                    }
                                } catch (IOException e14) {
                                    bufferedReader3 = null;
                                    bufferedReader4 = null;
                                    process4 = process;
                                    sb = sb2;
                                    e = e14;
                                } catch (Exception e15) {
                                    bufferedReader3 = null;
                                    bufferedReader4 = null;
                                    process3 = process;
                                    sb = sb2;
                                    e = e15;
                                }
                            } catch (IOException e16) {
                                bufferedReader3 = null;
                                bufferedReader4 = null;
                                dataOutputStream2 = dataOutputStream3;
                                i = i2;
                                dataOutputStream = null;
                                process4 = process;
                                sb = sb2;
                                e = e16;
                            } catch (Exception e17) {
                                bufferedReader3 = null;
                                bufferedReader4 = null;
                                dataOutputStream2 = dataOutputStream3;
                                i = i2;
                                dataOutputStream = null;
                                process3 = process;
                                sb = sb2;
                                e = e17;
                            }
                        } catch (IOException e18) {
                            e = e18;
                            process2 = process;
                            sb = null;
                            bufferedReader3 = null;
                            bufferedReader4 = null;
                            dataOutputStream2 = dataOutputStream3;
                            i = i2;
                            dataOutputStream = null;
                        } catch (Exception e19) {
                            e = e19;
                            process2 = process;
                            sb = null;
                            bufferedReader3 = null;
                            bufferedReader4 = null;
                            dataOutputStream2 = dataOutputStream3;
                            i = i2;
                            dataOutputStream = null;
                        }
                        String sb4 = sb2 != null ? null : sb2.toString();
                        if (z2 != 0) {
                            str = z2.toString();
                        }
                        return new C3203a(i2, sb4, str);
                    }
                    sb2 = null;
                    z2 = 0;
                    bufferedReader = null;
                    bufferedReader2 = null;
                    dataOutputStream3.close();
                    if (bufferedReader != null) {
                    }
                    if (bufferedReader2 != null) {
                    }
                    process.destroy();
                    if (sb2 != null) {
                    }
                    if (z2 != 0) {
                    }
                    return new C3203a(i2, sb4, str);
                }
            } catch (Throwable th6) {
                th = th6;
                process = z2;
                dataOutputStream4 = dataOutputStream2;
                bufferedReader = bufferedReader3;
                bufferedReader2 = bufferedReader4;
            }
        }
        return new C3203a(-1, null, null);
    }
}
