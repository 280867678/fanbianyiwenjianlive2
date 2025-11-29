package com.kwad.sdk.crash.report;

import android.text.TextUtils;
import com.kwad.sdk.crash.model.message.AnrExceptionMessage;
import com.kwad.sdk.crash.model.message.ExceptionMessage;
import com.kwad.sdk.utils.o;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b extends d {
    private String a(String str) {
        File file = new File(str + ".anr");
        String str2 = "";
        if (file.exists()) {
            try {
                str2 = o.h(file);
            } catch (IOException e) {
                this.f3584b += e + "\n";
            }
            o.e(file);
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(AnrExceptionMessage anrExceptionMessage, File file) {
        String str;
        anrExceptionMessage.mLogUUID = com.kwad.sdk.crash.utils.f.a(file.getName());
        anrExceptionMessage.mIndex = com.kwad.sdk.crash.utils.f.c(anrExceptionMessage.mLogUUID);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                boolean z = false;
                while (true) {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        } else if (!z && readLine.startsWith("\"main\" prio")) {
                            sb2.append(readLine);
                            sb2.append('\n');
                            String[] split = readLine.split("\\s+");
                            anrExceptionMessage.mThreadStatus = split[split.length - 1];
                            z = true;
                        } else if (z) {
                            if (readLine.length() == 0) {
                                break;
                            } else if (readLine.startsWith("  |")) {
                                sb2.append(readLine);
                                sb2.append('\n');
                            } else {
                                sb.append(readLine);
                                sb.append('\n');
                            }
                        } else {
                            continue;
                        }
                    } catch (FileNotFoundException e) {
                        e = e;
                        bufferedReader = bufferedReader2;
                        str = this.f3584b + e + "\n";
                        this.f3584b = str;
                        com.kwad.sdk.crash.utils.b.a(bufferedReader);
                        if (sb.length() > 1) {
                        }
                        if (TextUtils.isEmpty(anrExceptionMessage.mCrashDetail)) {
                        }
                        com.kwad.sdk.core.d.b.a("AnrReporter", " message.mCrashSource=" + anrExceptionMessage.mCrashSource + "message.mCrashDetail = " + anrExceptionMessage.mCrashDetail);
                        if (sb2.length() > 1) {
                        }
                    } catch (IOException e2) {
                        e = e2;
                        bufferedReader = bufferedReader2;
                        str = this.f3584b + e + "\n";
                        this.f3584b = str;
                        com.kwad.sdk.crash.utils.b.a(bufferedReader);
                        if (sb.length() > 1) {
                        }
                        if (TextUtils.isEmpty(anrExceptionMessage.mCrashDetail)) {
                        }
                        com.kwad.sdk.core.d.b.a("AnrReporter", " message.mCrashSource=" + anrExceptionMessage.mCrashSource + "message.mCrashDetail = " + anrExceptionMessage.mCrashDetail);
                        if (sb2.length() > 1) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        com.kwad.sdk.crash.utils.b.a(bufferedReader);
                        throw th;
                    }
                }
                com.kwad.sdk.crash.utils.b.a(bufferedReader2);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException e3) {
            e = e3;
        } catch (IOException e4) {
            e = e4;
        }
        if (sb.length() > 1) {
            anrExceptionMessage.mCrashDetail = sb.substring(0, sb.length() - 1);
        }
        if (TextUtils.isEmpty(anrExceptionMessage.mCrashDetail)) {
            anrExceptionMessage.mCrashSource = 0;
        } else if (b(anrExceptionMessage.mCrashDetail)) {
            anrExceptionMessage.mCrashSource = 1;
        } else {
            anrExceptionMessage.mCrashSource = 2;
        }
        com.kwad.sdk.core.d.b.a("AnrReporter", " message.mCrashSource=" + anrExceptionMessage.mCrashSource + "message.mCrashDetail = " + anrExceptionMessage.mCrashDetail);
        if (sb2.length() > 1) {
            anrExceptionMessage.mThreadDetail = sb2.substring(0, sb2.length() - 1);
        }
    }

    private AnrExceptionMessage b(File file) {
        String str;
        try {
            str = o.h(file);
        } catch (IOException e) {
            this.f3584b += e + "\n";
            str = null;
        }
        AnrExceptionMessage anrExceptionMessage = new AnrExceptionMessage();
        if (str != null) {
            try {
                anrExceptionMessage.parseJson(new JSONObject(str));
            } catch (Exception e2) {
                this.f3584b += e2 + "\n";
            }
        }
        o.e(file);
        return anrExceptionMessage;
    }

    private static boolean b(String str) {
        String[] b2;
        for (String str2 : com.kwad.sdk.crash.d.a().b()) {
            if (str.contains(str2)) {
                com.kwad.sdk.core.d.b.a("AnrReporter", " tag=" + str2);
                return true;
            }
        }
        return false;
    }

    @Override // com.kwad.sdk.crash.report.d
    protected final ExceptionMessage a(File file, File file2, File file3, String str) {
        com.kwad.sdk.core.d.b.a("AnrReporter", "AnrReporter parseExceptionInfo basePath=" + str);
        AnrExceptionMessage b2 = b(file2);
        try {
            b2.mReason = a(str);
            a(b2, file);
            b(file3, b2);
            com.kwad.sdk.crash.utils.f.a(file, (CharSequence) b2.toString(), true);
            com.kwad.sdk.crash.utils.f.a(file3, file);
            file.renameTo(file3);
            new StringBuilder("------ ANR Report Begin ------\n").append(b2);
            b2.mDumpsys = o.h(new File(str + ".minfo"));
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.b(e);
            this.f3584b += e + "\n";
        }
        if (!TextUtils.isEmpty(this.f3584b)) {
            b2.mErrorMessage += this.f3584b;
        }
        return b2;
    }
}
