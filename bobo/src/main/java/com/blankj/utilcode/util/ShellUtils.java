package com.blankj.utilcode.util;

import android.support.annotation.NonNull;
import com.blankj.utilcode.util.Utils;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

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
            return Utils.doAsync(new Utils.Task<CommandResult>(callback) {
                /* class com.blankj.utilcode.util.ShellUtils.AnonymousClass1 */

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

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:70:0x00f5 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r10v26, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r12v15, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARNING: Code restructure failed: missing block: B:100:?, code lost:
        r6.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0134, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x0135, code lost:
        r10.printStackTrace();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x013a, code lost:
        r11.destroy();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:?, code lost:
        r4.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x015d, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x015e, code lost:
        r12.printStackTrace();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:?, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x0167, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x0168, code lost:
        r12.printStackTrace();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:?, code lost:
        r6.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x0171, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x0172, code lost:
        r12.printStackTrace();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x0177, code lost:
        r11.destroy();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00c3, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00c4, code lost:
        r5 = null;
        r6 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00cd, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00ce, code lost:
        r0 = null;
        r5 = null;
        r6 = null;
        r3 = r4;
        r12 = r10;
        r10 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x00fb, code lost:
        r10 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x00fc, code lost:
        r6 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:?, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0120, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0121, code lost:
        r10.printStackTrace();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:?, code lost:
        r5.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x012a, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x012b, code lost:
        r10.printStackTrace();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x013a  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x0143  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x0145  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0159 A[SYNTHETIC, Splitter:B:118:0x0159] */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0163 A[SYNTHETIC, Splitter:B:123:0x0163] */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x016d A[SYNTHETIC, Splitter:B:128:0x016d] */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x0177  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x00fb A[ExcHandler: all (th java.lang.Throwable), Splitter:B:13:0x0025] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x011c A[SYNTHETIC, Splitter:B:89:0x011c] */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0126 A[SYNTHETIC, Splitter:B:94:0x0126] */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0130 A[SYNTHETIC, Splitter:B:99:0x0130] */
    /* JADX WARNING: Unknown variable types count: 4 */
    public static CommandResult execCmd(String[] strArr, boolean z, boolean z2) {
        Process process;
        Throwable th;
        BufferedReader bufferedReader;
        DataOutputStream dataOutputStream;
        BufferedReader bufferedReader2;
        BufferedReader bufferedReader3;
        ?? r12;
        ?? r10;
        String str;
        BufferedReader bufferedReader4;
        Exception e;
        BufferedReader bufferedReader5;
        BufferedReader bufferedReader6;
        BufferedReader bufferedReader7;
        BufferedReader bufferedReader8;
        Exception e2;
        BufferedReader bufferedReader9;
        String str2 = "";
        int i = -1;
        if (strArr == null || strArr.length == 0) {
            return new CommandResult(-1, str2, str2);
        }
        DataOutputStream dataOutputStream2 = null;
        BufferedReader bufferedReader10 = null;
        r3 = null;
        BufferedReader bufferedReader11 = null;
        try {
            process = Runtime.getRuntime().exec(z ? "su" : "sh");
            try {
                dataOutputStream = new DataOutputStream(process.getOutputStream());
            } catch (Exception e3) {
                e = e3;
                bufferedReader4 = null;
                bufferedReader6 = bufferedReader4;
                bufferedReader3 = bufferedReader6;
                bufferedReader5 = bufferedReader3;
                try {
                    e.printStackTrace();
                    if (dataOutputStream2 != null) {
                    }
                    if (bufferedReader3 != null) {
                    }
                    if (bufferedReader5 != null) {
                    }
                    if (process != null) {
                    }
                    r10 = bufferedReader4;
                    r12 = bufferedReader6;
                    if (r10 != 0) {
                    }
                    if (r12 != 0) {
                    }
                    return new CommandResult(i, str, str2);
                } catch (Throwable th2) {
                    th = th2;
                    dataOutputStream = dataOutputStream2;
                    bufferedReader2 = bufferedReader5;
                    bufferedReader11 = bufferedReader3;
                    bufferedReader = bufferedReader2;
                    if (dataOutputStream != null) {
                    }
                    if (bufferedReader11 != null) {
                    }
                    if (bufferedReader != null) {
                    }
                    if (process != null) {
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                dataOutputStream = null;
                bufferedReader = dataOutputStream;
                if (dataOutputStream != null) {
                }
                if (bufferedReader11 != null) {
                }
                if (bufferedReader != null) {
                }
                if (process != null) {
                }
                throw th;
            }
            try {
                for (String str3 : strArr) {
                    if (str3 != null) {
                        dataOutputStream.write(str3.getBytes());
                        dataOutputStream.writeBytes(LINE_SEP);
                        dataOutputStream.flush();
                    }
                }
                dataOutputStream.writeBytes("exit" + LINE_SEP);
                dataOutputStream.flush();
                i = process.waitFor();
                if (z2) {
                    ?? sb = new StringBuilder();
                    ?? sb2 = new StringBuilder();
                    bufferedReader3 = new BufferedReader(new InputStreamReader(process.getInputStream(), "UTF-8"));
                    try {
                        bufferedReader9 = new BufferedReader(new InputStreamReader(process.getErrorStream(), "UTF-8"));
                    } catch (Exception e4) {
                        e2 = e4;
                        bufferedReader8 = null;
                        dataOutputStream2 = dataOutputStream;
                        bufferedReader4 = sb;
                        e = e2;
                        bufferedReader6 = sb2;
                        bufferedReader5 = bufferedReader8;
                        e.printStackTrace();
                        if (dataOutputStream2 != null) {
                        }
                        if (bufferedReader3 != null) {
                        }
                        if (bufferedReader5 != null) {
                        }
                        if (process != null) {
                        }
                        r10 = bufferedReader4;
                        r12 = bufferedReader6;
                        if (r10 != 0) {
                        }
                        if (r12 != 0) {
                        }
                        return new CommandResult(i, str, str2);
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedReader2 = null;
                        bufferedReader11 = bufferedReader3;
                        bufferedReader = bufferedReader2;
                        if (dataOutputStream != null) {
                        }
                        if (bufferedReader11 != null) {
                        }
                        if (bufferedReader != null) {
                        }
                        if (process != null) {
                        }
                        throw th;
                    }
                    try {
                        String readLine = bufferedReader3.readLine();
                        if (readLine != null) {
                            sb.append(readLine);
                            while (true) {
                                String readLine2 = bufferedReader3.readLine();
                                if (readLine2 == null) {
                                    break;
                                }
                                sb.append(LINE_SEP);
                                sb.append(readLine2);
                            }
                        }
                        String readLine3 = bufferedReader9.readLine();
                        if (readLine3 != null) {
                            sb2.append(readLine3);
                            while (true) {
                                String readLine4 = bufferedReader9.readLine();
                                if (readLine4 == null) {
                                    break;
                                }
                                sb2.append(LINE_SEP);
                                sb2.append(readLine4);
                            }
                        }
                        bufferedReader10 = bufferedReader3;
                        bufferedReader7 = bufferedReader9;
                        r10 = sb;
                        r12 = sb2;
                    } catch (Exception e5) {
                        e2 = e5;
                        bufferedReader8 = bufferedReader9;
                        dataOutputStream2 = dataOutputStream;
                        bufferedReader4 = sb;
                        e = e2;
                        bufferedReader6 = sb2;
                        bufferedReader5 = bufferedReader8;
                        e.printStackTrace();
                        if (dataOutputStream2 != null) {
                        }
                        if (bufferedReader3 != null) {
                        }
                        if (bufferedReader5 != null) {
                        }
                        if (process != null) {
                        }
                        r10 = bufferedReader4;
                        r12 = bufferedReader6;
                        if (r10 != 0) {
                        }
                        if (r12 != 0) {
                        }
                        return new CommandResult(i, str, str2);
                    } catch (Throwable th5) {
                        th = th5;
                        bufferedReader2 = bufferedReader9;
                        bufferedReader11 = bufferedReader3;
                        bufferedReader = bufferedReader2;
                        if (dataOutputStream != null) {
                        }
                        if (bufferedReader11 != null) {
                        }
                        if (bufferedReader != null) {
                        }
                        if (process != null) {
                        }
                        throw th;
                    }
                } else {
                    r10 = 0;
                    r12 = 0;
                    bufferedReader7 = null;
                }
                try {
                    dataOutputStream.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
                if (bufferedReader10 != null) {
                    try {
                        bufferedReader10.close();
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                }
                if (bufferedReader7 != null) {
                    try {
                        bufferedReader7.close();
                    } catch (IOException e8) {
                        e8.printStackTrace();
                    }
                }
                if (process != null) {
                    process.destroy();
                }
            } catch (Exception e9) {
                e = e9;
                bufferedReader4 = null;
                bufferedReader6 = null;
                bufferedReader3 = null;
                bufferedReader5 = null;
                dataOutputStream2 = dataOutputStream;
                e.printStackTrace();
                if (dataOutputStream2 != null) {
                }
                if (bufferedReader3 != null) {
                }
                if (bufferedReader5 != null) {
                }
                if (process != null) {
                }
                r10 = bufferedReader4;
                r12 = bufferedReader6;
                if (r10 != 0) {
                }
                if (r12 != 0) {
                }
                return new CommandResult(i, str, str2);
            } catch (Throwable th6) {
            }
        } catch (Exception e10) {
            e = e10;
            process = null;
            bufferedReader4 = null;
            bufferedReader6 = bufferedReader4;
            bufferedReader3 = bufferedReader6;
            bufferedReader5 = bufferedReader3;
            e.printStackTrace();
            if (dataOutputStream2 != null) {
            }
            if (bufferedReader3 != null) {
            }
            if (bufferedReader5 != null) {
            }
            if (process != null) {
            }
            r10 = bufferedReader4;
            r12 = bufferedReader6;
            if (r10 != 0) {
            }
            if (r12 != 0) {
            }
            return new CommandResult(i, str, str2);
        } catch (Throwable th7) {
            th = th7;
            process = null;
            dataOutputStream = null;
            bufferedReader = dataOutputStream;
            if (dataOutputStream != null) {
            }
            if (bufferedReader11 != null) {
            }
            if (bufferedReader != null) {
            }
            if (process != null) {
            }
            throw th;
        }
        if (r10 != 0) {
            str = str2;
        } else {
            str = r10.toString();
        }
        if (r12 != 0) {
            str2 = r12.toString();
        }
        return new CommandResult(i, str, str2);
    }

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
