package com.blankj.utilcode.util;

import androidx.annotation.NonNull;
import com.alipay.sdk.widget.C1065j;
import com.blankj.utilcode.util.Utils;
import com.seven.movie.commonservice.operation.RecordConstant;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

/* loaded from: classes7.dex */
public final class ShellUtils {
    private static final String LINE_SEP = System.getProperty("line.separator");

    private ShellUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static Utils.Task<CommandResult> execCmdAsync(String str, boolean z, Utils.Callback<CommandResult> callback) {
        return execCmdAsync(new String[]{str}, z, true, callback);
    }

    public static Utils.Task<CommandResult> execCmdAsync(List<String> list, boolean z, Utils.Callback<CommandResult> callback) {
        return execCmdAsync(list == null ? null : (String[]) list.toArray(new String[0]), z, true, callback);
    }

    public static Utils.Task<CommandResult> execCmdAsync(String[] strArr, boolean z, Utils.Callback<CommandResult> callback) {
        return execCmdAsync(strArr, z, true, callback);
    }

    public static Utils.Task<CommandResult> execCmdAsync(String str, boolean z, boolean z2, Utils.Callback<CommandResult> callback) {
        return execCmdAsync(new String[]{str}, z, z2, callback);
    }

    public static Utils.Task<CommandResult> execCmdAsync(List<String> list, boolean z, boolean z2, Utils.Callback<CommandResult> callback) {
        return execCmdAsync(list == null ? null : (String[]) list.toArray(new String[0]), z, z2, callback);
    }

    public static Utils.Task<CommandResult> execCmdAsync(final String[] strArr, final boolean z, final boolean z2, @NonNull Utils.Callback<CommandResult> callback) {
        if (callback != null) {
            return Utils.doAsync(new Utils.Task<CommandResult>(callback) { // from class: com.blankj.utilcode.util.ShellUtils.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.blankj.utilcode.util.Utils.Task
                public CommandResult doInBackground() {
                    return ShellUtils.execCmd(strArr, z, z2);
                }
            });
        }
        throw new NullPointerException("Argument 'callback' of type Utils.Callback<CommandResult> (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public static CommandResult execCmd(String str, boolean z) {
        return execCmd(new String[]{str}, z, true);
    }

    public static CommandResult execCmd(List<String> list, boolean z) {
        return execCmd(list == null ? null : (String[]) list.toArray(new String[0]), z, true);
    }

    public static CommandResult execCmd(String[] strArr, boolean z) {
        return execCmd(strArr, z, true);
    }

    public static CommandResult execCmd(String str, boolean z, boolean z2) {
        return execCmd(new String[]{str}, z, z2);
    }

    public static CommandResult execCmd(List<String> list, boolean z, boolean z2) {
        return execCmd(list == null ? null : (String[]) list.toArray(new String[0]), z, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0130 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x016d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0126 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x011c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x014c  */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static CommandResult execCmd(String[] strArr, boolean z, boolean z2) {
        Process process;
        Exception e;
        BufferedReader bufferedReader;
        DataOutputStream dataOutputStream;
        StringBuilder sb;
        StringBuilder sb2;
        BufferedReader bufferedReader2;
        BufferedReader bufferedReader3;
        String str = "";
        int i = -1;
        if (strArr == null || strArr.length == 0) {
            return new CommandResult(-1, str, str);
        }
        DataOutputStream dataOutputStream2 = null;
        BufferedReader bufferedReader4 = null;
        r3 = null;
        BufferedReader bufferedReader5 = null;
        try {
            process = Runtime.getRuntime().exec(z ? RecordConstant.EFFECT_ID_SU : "sh");
            try {
                dataOutputStream = new DataOutputStream(process.getOutputStream());
                try {
                    try {
                        for (String str2 : strArr) {
                            if (str2 != null) {
                                dataOutputStream.write(str2.getBytes());
                                dataOutputStream.writeBytes(LINE_SEP);
                                dataOutputStream.flush();
                            }
                        }
                        dataOutputStream.writeBytes(C1065j.f706o + LINE_SEP);
                        dataOutputStream.flush();
                        i = process.waitFor();
                        if (z2) {
                            sb = new StringBuilder();
                            try {
                                sb2 = new StringBuilder();
                                try {
                                    bufferedReader5 = new BufferedReader(new InputStreamReader(process.getInputStream(), "UTF-8"));
                                    try {
                                        bufferedReader = new BufferedReader(new InputStreamReader(process.getErrorStream(), "UTF-8"));
                                    } catch (Exception e2) {
                                        e = e2;
                                        bufferedReader = null;
                                    } catch (Throwable th) {
                                        th = th;
                                        bufferedReader = null;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    bufferedReader5 = null;
                                    bufferedReader = null;
                                }
                            } catch (Exception e4) {
                                e = e4;
                                sb2 = null;
                                bufferedReader5 = null;
                                bufferedReader = null;
                                dataOutputStream2 = dataOutputStream;
                                sb = sb;
                            }
                            try {
                                String readLine = bufferedReader5.readLine();
                                if (readLine != null) {
                                    sb.append(readLine);
                                    while (true) {
                                        String readLine2 = bufferedReader5.readLine();
                                        if (readLine2 == null) {
                                            break;
                                        }
                                        sb.append(LINE_SEP);
                                        sb.append(readLine2);
                                    }
                                }
                                String readLine3 = bufferedReader.readLine();
                                if (readLine3 != null) {
                                    sb2.append(readLine3);
                                    while (true) {
                                        String readLine4 = bufferedReader.readLine();
                                        if (readLine4 == null) {
                                            break;
                                        }
                                        sb2.append(LINE_SEP);
                                        sb2.append(readLine4);
                                    }
                                }
                                bufferedReader4 = bufferedReader5;
                                bufferedReader3 = bufferedReader;
                            } catch (Exception e5) {
                                e = e5;
                                dataOutputStream2 = dataOutputStream;
                                sb = sb;
                                sb2 = sb2;
                                bufferedReader = bufferedReader;
                                try {
                                    e.printStackTrace();
                                    if (dataOutputStream2 != null) {
                                    }
                                    if (bufferedReader5 != null) {
                                    }
                                    if (bufferedReader != null) {
                                    }
                                    if (process != null) {
                                    }
                                    if (sb == null) {
                                    }
                                    if (sb2 != null) {
                                    }
                                    return new CommandResult(i, r10, str);
                                } catch (Throwable th2) {
                                    th = th2;
                                    dataOutputStream = dataOutputStream2;
                                    bufferedReader2 = bufferedReader;
                                    if (dataOutputStream != null) {
                                        try {
                                            dataOutputStream.close();
                                        } catch (IOException e6) {
                                            e6.printStackTrace();
                                        }
                                    }
                                    if (bufferedReader5 != null) {
                                        try {
                                            bufferedReader5.close();
                                        } catch (IOException e7) {
                                            e7.printStackTrace();
                                        }
                                    }
                                    if (bufferedReader2 != null) {
                                        try {
                                            bufferedReader2.close();
                                        } catch (IOException e8) {
                                            e8.printStackTrace();
                                        }
                                    }
                                    if (process != null) {
                                        process.destroy();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                bufferedReader2 = bufferedReader;
                                if (dataOutputStream != null) {
                                }
                                if (bufferedReader5 != null) {
                                }
                                if (bufferedReader2 != null) {
                                }
                                if (process != null) {
                                }
                                throw th;
                            }
                        } else {
                            sb = null;
                            sb2 = null;
                            bufferedReader3 = null;
                        }
                        try {
                            dataOutputStream.close();
                        } catch (IOException e9) {
                            e9.printStackTrace();
                        }
                        if (bufferedReader4 != null) {
                            try {
                                bufferedReader4.close();
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                        }
                        if (bufferedReader3 != null) {
                            try {
                                bufferedReader3.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        if (process != null) {
                            process.destroy();
                        }
                    } catch (Exception e12) {
                        e = e12;
                        sb = null;
                        sb2 = null;
                        bufferedReader5 = null;
                        bufferedReader = null;
                        dataOutputStream2 = dataOutputStream;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    bufferedReader2 = null;
                    if (dataOutputStream != null) {
                    }
                    if (bufferedReader5 != null) {
                    }
                    if (bufferedReader2 != null) {
                    }
                    if (process != null) {
                    }
                    throw th;
                }
            } catch (Exception e13) {
                e = e13;
                sb = null;
                sb2 = sb;
                bufferedReader5 = sb2;
                bufferedReader = bufferedReader5;
                e.printStackTrace();
                if (dataOutputStream2 != null) {
                    try {
                        dataOutputStream2.close();
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                }
                if (bufferedReader5 != null) {
                    try {
                        bufferedReader5.close();
                    } catch (IOException e15) {
                        e15.printStackTrace();
                    }
                }
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e16) {
                        e16.printStackTrace();
                    }
                }
                if (process != null) {
                    process.destroy();
                }
                if (sb == null) {
                }
                if (sb2 != null) {
                }
                return new CommandResult(i, r10, str);
            } catch (Throwable th5) {
                th = th5;
                dataOutputStream = null;
                bufferedReader2 = dataOutputStream;
                if (dataOutputStream != null) {
                }
                if (bufferedReader5 != null) {
                }
                if (bufferedReader2 != null) {
                }
                if (process != null) {
                }
                throw th;
            }
        } catch (Exception e17) {
            e = e17;
            process = null;
            sb = null;
        } catch (Throwable th6) {
            th = th6;
            process = null;
            dataOutputStream = null;
        }
        String sb3 = sb == null ? str : sb.toString();
        if (sb2 != null) {
            str = sb2.toString();
        }
        return new CommandResult(i, sb3, str);
    }

    /* loaded from: classes7.dex */
    public static class CommandResult {
        public String errorMsg;
        public int result;
        public String successMsg;

        public CommandResult(int i, String str, String str2) {
            this.result = i;
            this.successMsg = str;
            this.errorMsg = str2;
        }

        public String toString() {
            return "result: " + this.result + "\nsuccessMsg: " + this.successMsg + "\nerrorMsg: " + this.errorMsg;
        }
    }
}
