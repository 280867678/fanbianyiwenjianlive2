package com.google.firebase.crashlytics.internal.proto;

import android.app.ActivityManager;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.stacktrace.TrimmedThrowableData;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class SessionProtobufHelper {

    /* renamed from: a */
    public static final ByteString f27341a = ByteString.m15820a("0");

    /* renamed from: b */
    public static final ByteString f27342b = ByteString.m15820a("Unity");

    /* renamed from: a */
    public static void m15751a(CodedOutputStream codedOutputStream, String str, String str2, long j) throws Exception {
        codedOutputStream.m15793b(1, ByteString.m15820a(str2));
        codedOutputStream.m15793b(2, ByteString.m15820a(str));
        codedOutputStream.m15794b(3, j);
    }

    /* renamed from: a */
    public static void m15749a(CodedOutputStream codedOutputStream, String str, String str2, String str3, String str4, int i, String str5) throws Exception {
        ByteString a = ByteString.m15820a(str);
        ByteString a2 = ByteString.m15820a(str2);
        ByteString a3 = ByteString.m15820a(str3);
        ByteString a4 = ByteString.m15820a(str4);
        ByteString a5 = str5 != null ? ByteString.m15820a(str5) : null;
        codedOutputStream.m15779f(7, 2);
        codedOutputStream.m15770m(m15762a(a, a2, a3, a4, i, a5));
        codedOutputStream.m15793b(1, a);
        codedOutputStream.m15793b(2, a2);
        codedOutputStream.m15793b(3, a3);
        codedOutputStream.m15793b(6, a4);
        if (a5 != null) {
            codedOutputStream.m15793b(8, f27342b);
            codedOutputStream.m15793b(9, a5);
        }
        codedOutputStream.m15783d(10, i);
    }

    /* renamed from: a */
    public static void m15748a(CodedOutputStream codedOutputStream, String str, String str2, boolean z) throws Exception {
        ByteString a = ByteString.m15820a(str);
        ByteString a2 = ByteString.m15820a(str2);
        codedOutputStream.m15779f(8, 2);
        codedOutputStream.m15770m(m15761a(a, a2, z));
        codedOutputStream.m15783d(1, 3);
        codedOutputStream.m15793b(2, a);
        codedOutputStream.m15793b(3, a2);
        codedOutputStream.m15792b(4, z);
    }

    /* renamed from: a */
    public static void m15759a(CodedOutputStream codedOutputStream, int i, String str, int i2, long j, long j2, boolean z, int i3, String str2, String str3) throws Exception {
        ByteString a = m15740a(str);
        ByteString a2 = m15740a(str3);
        ByteString a3 = m15740a(str2);
        codedOutputStream.m15779f(9, 2);
        codedOutputStream.m15770m(m15766a(i, a, i2, j, j2, z, i3, a3, a2));
        codedOutputStream.m15783d(3, i);
        codedOutputStream.m15793b(4, a);
        codedOutputStream.m15776g(5, i2);
        codedOutputStream.m15794b(6, j);
        codedOutputStream.m15794b(7, j2);
        codedOutputStream.m15792b(10, z);
        codedOutputStream.m15776g(12, i3);
        if (a3 != null) {
            codedOutputStream.m15793b(13, a3);
        }
        if (a2 != null) {
            codedOutputStream.m15793b(14, a2);
        }
    }

    /* renamed from: a */
    public static void m15750a(CodedOutputStream codedOutputStream, String str, String str2, String str3) throws Exception {
        if (str == null) {
            str = "";
        }
        ByteString a = ByteString.m15820a(str);
        ByteString a2 = m15740a(str2);
        ByteString a3 = m15740a(str3);
        int a4 = CodedOutputStream.m15807a(1, a) + 0;
        if (str2 != null) {
            a4 += CodedOutputStream.m15807a(2, a2);
        }
        if (str3 != null) {
            a4 += CodedOutputStream.m15807a(3, a3);
        }
        codedOutputStream.m15779f(6, 2);
        codedOutputStream.m15770m(a4);
        codedOutputStream.m15793b(1, a);
        if (str2 != null) {
            codedOutputStream.m15793b(2, a2);
        }
        if (str3 != null) {
            codedOutputStream.m15793b(3, a3);
        }
    }

    /* renamed from: a */
    public static void m15758a(CodedOutputStream codedOutputStream, long j, String str, TrimmedThrowableData trimmedThrowableData, Thread thread, StackTraceElement[] stackTraceElementArr, Thread[] threadArr, List<StackTraceElement[]> list, int i, Map<String, String> map, byte[] bArr, ActivityManager.RunningAppProcessInfo runningAppProcessInfo, int i2, String str2, String str3, Float f, int i3, boolean z, long j2, long j3) throws Exception {
        ByteString byteString;
        ByteString a = ByteString.m15820a(str2);
        ByteString a2 = str3 == null ? null : ByteString.m15820a(str3.replace("-", ""));
        if (bArr != null) {
            byteString = ByteString.m15819a(bArr);
        } else {
            Logger.m16548a().m16546a("No log data to include with this event.");
            byteString = null;
        }
        codedOutputStream.m15779f(10, 2);
        codedOutputStream.m15770m(m15765a(j, str, trimmedThrowableData, thread, stackTraceElementArr, threadArr, list, i, map, runningAppProcessInfo, i2, a, a2, f, i3, z, j2, j3, byteString));
        codedOutputStream.m15794b(1, j);
        codedOutputStream.m15793b(2, ByteString.m15820a(str));
        m15754a(codedOutputStream, trimmedThrowableData, thread, stackTraceElementArr, threadArr, list, i, a, a2, map, runningAppProcessInfo, i2);
        m15753a(codedOutputStream, f, i3, z, i2, j2, j3);
        m15757a(codedOutputStream, byteString);
    }

    /* renamed from: a */
    public static void m15752a(CodedOutputStream codedOutputStream, String str) throws Exception {
        ByteString a = ByteString.m15820a(str);
        codedOutputStream.m15779f(7, 2);
        int a2 = CodedOutputStream.m15807a(2, a);
        codedOutputStream.m15770m(CodedOutputStream.m15780f(5) + CodedOutputStream.m15784d(a2) + a2);
        codedOutputStream.m15779f(5, 2);
        codedOutputStream.m15770m(a2);
        codedOutputStream.m15793b(2, a);
    }

    /* renamed from: a */
    public static void m15754a(CodedOutputStream codedOutputStream, TrimmedThrowableData trimmedThrowableData, Thread thread, StackTraceElement[] stackTraceElementArr, Thread[] threadArr, List<StackTraceElement[]> list, int i, ByteString byteString, ByteString byteString2, Map<String, String> map, ActivityManager.RunningAppProcessInfo runningAppProcessInfo, int i2) throws Exception {
        codedOutputStream.m15779f(3, 2);
        codedOutputStream.m15770m(m15743a(trimmedThrowableData, thread, stackTraceElementArr, threadArr, list, i, byteString, byteString2, map, runningAppProcessInfo, i2));
        m15755a(codedOutputStream, trimmedThrowableData, thread, stackTraceElementArr, threadArr, list, i, byteString, byteString2);
        if (map != null && !map.isEmpty()) {
            m15746a(codedOutputStream, map);
        }
        if (runningAppProcessInfo != null) {
            codedOutputStream.m15792b(3, runningAppProcessInfo.importance != 100);
        }
        codedOutputStream.m15776g(4, i2);
    }

    /* renamed from: a */
    public static void m15755a(CodedOutputStream codedOutputStream, TrimmedThrowableData trimmedThrowableData, Thread thread, StackTraceElement[] stackTraceElementArr, Thread[] threadArr, List<StackTraceElement[]> list, int i, ByteString byteString, ByteString byteString2) throws Exception {
        codedOutputStream.m15779f(1, 2);
        codedOutputStream.m15770m(m15744a(trimmedThrowableData, thread, stackTraceElementArr, threadArr, list, i, byteString, byteString2));
        m15747a(codedOutputStream, thread, stackTraceElementArr, 4, true);
        int length = threadArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            m15747a(codedOutputStream, threadArr[i2], list.get(i2), 0, false);
        }
        m15756a(codedOutputStream, trimmedThrowableData, 1, i, 2);
        codedOutputStream.m15779f(3, 2);
        codedOutputStream.m15770m(m15767a());
        codedOutputStream.m15793b(1, f27341a);
        codedOutputStream.m15793b(2, f27341a);
        codedOutputStream.m15794b(3, 0L);
        codedOutputStream.m15779f(4, 2);
        codedOutputStream.m15770m(m15763a(byteString, byteString2));
        codedOutputStream.m15794b(1, 0L);
        codedOutputStream.m15794b(2, 0L);
        codedOutputStream.m15793b(3, byteString);
        if (byteString2 != null) {
            codedOutputStream.m15793b(4, byteString2);
        }
    }

    /* renamed from: a */
    public static void m15746a(CodedOutputStream codedOutputStream, Map<String, String> map) throws Exception {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            codedOutputStream.m15779f(2, 2);
            codedOutputStream.m15770m(m15739a(entry.getKey(), entry.getValue()));
            codedOutputStream.m15793b(1, ByteString.m15820a(entry.getKey()));
            String value = entry.getValue();
            if (value == null) {
                value = "";
            }
            codedOutputStream.m15793b(2, ByteString.m15820a(value));
        }
    }

    /* renamed from: a */
    public static void m15756a(CodedOutputStream codedOutputStream, TrimmedThrowableData trimmedThrowableData, int i, int i2, int i3) throws Exception {
        codedOutputStream.m15779f(i3, 2);
        codedOutputStream.m15770m(m15745a(trimmedThrowableData, 1, i2));
        codedOutputStream.m15793b(1, ByteString.m15820a(trimmedThrowableData.f27475b));
        String str = trimmedThrowableData.f27474a;
        if (str != null) {
            codedOutputStream.m15793b(3, ByteString.m15820a(str));
        }
        int i4 = 0;
        for (StackTraceElement stackTraceElement : trimmedThrowableData.f27476c) {
            m15760a(codedOutputStream, 4, stackTraceElement, true);
        }
        TrimmedThrowableData trimmedThrowableData2 = trimmedThrowableData.f27477d;
        if (trimmedThrowableData2 == null) {
            return;
        }
        if (i < i2) {
            m15756a(codedOutputStream, trimmedThrowableData2, i + 1, i2, 6);
            return;
        }
        while (trimmedThrowableData2 != null) {
            trimmedThrowableData2 = trimmedThrowableData2.f27477d;
            i4++;
        }
        codedOutputStream.m15776g(7, i4);
    }

    /* renamed from: a */
    public static void m15747a(CodedOutputStream codedOutputStream, Thread thread, StackTraceElement[] stackTraceElementArr, int i, boolean z) throws Exception {
        codedOutputStream.m15779f(1, 2);
        codedOutputStream.m15770m(m15738a(thread, stackTraceElementArr, i, z));
        codedOutputStream.m15793b(1, ByteString.m15820a(thread.getName()));
        codedOutputStream.m15776g(2, i);
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            m15760a(codedOutputStream, 3, stackTraceElement, z);
        }
    }

    /* renamed from: a */
    public static void m15760a(CodedOutputStream codedOutputStream, int i, StackTraceElement stackTraceElement, boolean z) throws Exception {
        codedOutputStream.m15779f(i, 2);
        codedOutputStream.m15770m(m15741a(stackTraceElement, z));
        if (stackTraceElement.isNativeMethod()) {
            codedOutputStream.m15794b(1, Math.max(stackTraceElement.getLineNumber(), 0));
        } else {
            codedOutputStream.m15794b(1, 0L);
        }
        codedOutputStream.m15793b(2, ByteString.m15820a(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName()));
        if (stackTraceElement.getFileName() != null) {
            codedOutputStream.m15793b(3, ByteString.m15820a(stackTraceElement.getFileName()));
        }
        int i2 = 4;
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            codedOutputStream.m15794b(4, stackTraceElement.getLineNumber());
        }
        if (!z) {
            i2 = 0;
        }
        codedOutputStream.m15776g(5, i2);
    }

    /* renamed from: a */
    public static void m15753a(CodedOutputStream codedOutputStream, Float f, int i, boolean z, int i2, long j, long j2) throws Exception {
        codedOutputStream.m15779f(5, 2);
        codedOutputStream.m15770m(m15742a(f, i, z, i2, j, j2));
        if (f != null) {
            codedOutputStream.m15796b(1, f.floatValue());
        }
        codedOutputStream.m15781e(2, i);
        codedOutputStream.m15792b(3, z);
        codedOutputStream.m15776g(4, i2);
        codedOutputStream.m15794b(5, j);
        codedOutputStream.m15794b(6, j2);
    }

    /* renamed from: a */
    public static void m15757a(CodedOutputStream codedOutputStream, ByteString byteString) throws Exception {
        if (byteString != null) {
            codedOutputStream.m15779f(6, 2);
            codedOutputStream.m15770m(m15764a(byteString));
            codedOutputStream.m15793b(1, byteString);
        }
    }

    /* renamed from: a */
    public static int m15762a(ByteString byteString, ByteString byteString2, ByteString byteString3, ByteString byteString4, int i, ByteString byteString5) {
        int a = CodedOutputStream.m15807a(1, byteString) + 0 + CodedOutputStream.m15807a(2, byteString2) + CodedOutputStream.m15807a(3, byteString3) + CodedOutputStream.m15807a(6, byteString4);
        if (byteString5 != null) {
            a = a + CodedOutputStream.m15807a(8, f27342b) + CodedOutputStream.m15807a(9, byteString5);
        }
        return a + CodedOutputStream.m15809a(10, i);
    }

    /* renamed from: a */
    public static int m15761a(ByteString byteString, ByteString byteString2, boolean z) {
        return CodedOutputStream.m15809a(1, 3) + 0 + CodedOutputStream.m15807a(2, byteString) + CodedOutputStream.m15807a(3, byteString2) + CodedOutputStream.m15806a(4, z);
    }

    /* renamed from: a */
    public static int m15766a(int i, ByteString byteString, int i2, long j, long j2, boolean z, int i3, ByteString byteString2, ByteString byteString3) {
        int i4 = 0;
        int a = CodedOutputStream.m15809a(3, i) + 0 + (byteString == null ? 0 : CodedOutputStream.m15807a(4, byteString)) + CodedOutputStream.m15787c(5, i2) + CodedOutputStream.m15808a(6, j) + CodedOutputStream.m15808a(7, j2) + CodedOutputStream.m15806a(10, z) + CodedOutputStream.m15787c(12, i3) + (byteString2 == null ? 0 : CodedOutputStream.m15807a(13, byteString2));
        if (byteString3 != null) {
            i4 = CodedOutputStream.m15807a(14, byteString3);
        }
        return a + i4;
    }

    /* renamed from: a */
    public static int m15763a(ByteString byteString, ByteString byteString2) {
        int a = CodedOutputStream.m15808a(1, 0L) + 0 + CodedOutputStream.m15808a(2, 0L) + CodedOutputStream.m15807a(3, byteString);
        return byteString2 != null ? a + CodedOutputStream.m15807a(4, byteString2) : a;
    }

    /* renamed from: a */
    public static int m15765a(long j, String str, TrimmedThrowableData trimmedThrowableData, Thread thread, StackTraceElement[] stackTraceElementArr, Thread[] threadArr, List<StackTraceElement[]> list, int i, Map<String, String> map, ActivityManager.RunningAppProcessInfo runningAppProcessInfo, int i2, ByteString byteString, ByteString byteString2, Float f, int i3, boolean z, long j2, long j3, ByteString byteString3) {
        int a = CodedOutputStream.m15808a(1, j) + 0 + CodedOutputStream.m15807a(2, ByteString.m15820a(str));
        int a2 = m15743a(trimmedThrowableData, thread, stackTraceElementArr, threadArr, list, i, byteString, byteString2, map, runningAppProcessInfo, i2);
        int a3 = m15742a(f, i3, z, i2, j2, j3);
        int f2 = a + CodedOutputStream.m15780f(3) + CodedOutputStream.m15784d(a2) + a2 + CodedOutputStream.m15780f(5) + CodedOutputStream.m15784d(a3) + a3;
        if (byteString3 == null) {
            return f2;
        }
        int a4 = m15764a(byteString3);
        return f2 + CodedOutputStream.m15780f(6) + CodedOutputStream.m15784d(a4) + a4;
    }

    /* renamed from: a */
    public static int m15743a(TrimmedThrowableData trimmedThrowableData, Thread thread, StackTraceElement[] stackTraceElementArr, Thread[] threadArr, List<StackTraceElement[]> list, int i, ByteString byteString, ByteString byteString2, Map<String, String> map, ActivityManager.RunningAppProcessInfo runningAppProcessInfo, int i2) {
        int a = m15744a(trimmedThrowableData, thread, stackTraceElementArr, threadArr, list, i, byteString, byteString2);
        int f = CodedOutputStream.m15780f(1) + CodedOutputStream.m15784d(a) + a;
        boolean z = false;
        int i3 = f + 0;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                int a2 = m15739a(entry.getKey(), entry.getValue());
                i3 += CodedOutputStream.m15780f(2) + CodedOutputStream.m15784d(a2) + a2;
            }
        }
        if (runningAppProcessInfo != null) {
            if (runningAppProcessInfo.importance != 100) {
                z = true;
            }
            i3 += CodedOutputStream.m15806a(3, z);
        }
        return i3 + CodedOutputStream.m15787c(4, i2);
    }

    /* renamed from: a */
    public static int m15744a(TrimmedThrowableData trimmedThrowableData, Thread thread, StackTraceElement[] stackTraceElementArr, Thread[] threadArr, List<StackTraceElement[]> list, int i, ByteString byteString, ByteString byteString2) {
        int a = m15738a(thread, stackTraceElementArr, 4, true);
        int f = CodedOutputStream.m15780f(1) + CodedOutputStream.m15784d(a) + a + 0;
        int length = threadArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            int a2 = m15738a(threadArr[i2], list.get(i2), 0, false);
            f += CodedOutputStream.m15780f(1) + CodedOutputStream.m15784d(a2) + a2;
        }
        int a3 = m15745a(trimmedThrowableData, 1, i);
        int a4 = m15767a();
        int a5 = m15763a(byteString, byteString2);
        return f + CodedOutputStream.m15780f(2) + CodedOutputStream.m15784d(a3) + a3 + CodedOutputStream.m15780f(3) + CodedOutputStream.m15784d(a4) + a4 + CodedOutputStream.m15780f(3) + CodedOutputStream.m15784d(a5) + a5;
    }

    /* renamed from: a */
    public static int m15739a(String str, String str2) {
        int a = CodedOutputStream.m15807a(1, ByteString.m15820a(str));
        if (str2 == null) {
            str2 = "";
        }
        return a + CodedOutputStream.m15807a(2, ByteString.m15820a(str2));
    }

    /* renamed from: a */
    public static int m15742a(Float f, int i, boolean z, int i2, long j, long j2) {
        int i3 = 0;
        if (f != null) {
            i3 = 0 + CodedOutputStream.m15810a(1, f.floatValue());
        }
        return i3 + CodedOutputStream.m15795b(2, i) + CodedOutputStream.m15806a(3, z) + CodedOutputStream.m15787c(4, i2) + CodedOutputStream.m15808a(5, j) + CodedOutputStream.m15808a(6, j2);
    }

    /* renamed from: a */
    public static int m15764a(ByteString byteString) {
        return CodedOutputStream.m15807a(1, byteString);
    }

    /* renamed from: a */
    public static int m15745a(TrimmedThrowableData trimmedThrowableData, int i, int i2) {
        int i3 = 0;
        int a = CodedOutputStream.m15807a(1, ByteString.m15820a(trimmedThrowableData.f27475b)) + 0;
        String str = trimmedThrowableData.f27474a;
        if (str != null) {
            a += CodedOutputStream.m15807a(3, ByteString.m15820a(str));
        }
        int i4 = a;
        for (StackTraceElement stackTraceElement : trimmedThrowableData.f27476c) {
            int a2 = m15741a(stackTraceElement, true);
            i4 += CodedOutputStream.m15780f(4) + CodedOutputStream.m15784d(a2) + a2;
        }
        TrimmedThrowableData trimmedThrowableData2 = trimmedThrowableData.f27477d;
        if (trimmedThrowableData2 == null) {
            return i4;
        }
        if (i < i2) {
            int a3 = m15745a(trimmedThrowableData2, i + 1, i2);
            return i4 + CodedOutputStream.m15780f(6) + CodedOutputStream.m15784d(a3) + a3;
        }
        while (trimmedThrowableData2 != null) {
            trimmedThrowableData2 = trimmedThrowableData2.f27477d;
            i3++;
        }
        return i4 + CodedOutputStream.m15787c(7, i3);
    }

    /* renamed from: a */
    public static int m15767a() {
        return CodedOutputStream.m15807a(1, f27341a) + 0 + CodedOutputStream.m15807a(2, f27341a) + CodedOutputStream.m15808a(3, 0L);
    }

    /* renamed from: a */
    public static int m15741a(StackTraceElement stackTraceElement, boolean z) {
        int i;
        int i2 = 0;
        if (stackTraceElement.isNativeMethod()) {
            i = CodedOutputStream.m15808a(1, Math.max(stackTraceElement.getLineNumber(), 0));
        } else {
            i = CodedOutputStream.m15808a(1, 0L);
        }
        int a = i + 0 + CodedOutputStream.m15807a(2, ByteString.m15820a(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName()));
        if (stackTraceElement.getFileName() != null) {
            a += CodedOutputStream.m15807a(3, ByteString.m15820a(stackTraceElement.getFileName()));
        }
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            a += CodedOutputStream.m15808a(4, stackTraceElement.getLineNumber());
        }
        if (z) {
            i2 = 2;
        }
        return a + CodedOutputStream.m15787c(5, i2);
    }

    /* renamed from: a */
    public static int m15738a(Thread thread, StackTraceElement[] stackTraceElementArr, int i, boolean z) {
        int a = CodedOutputStream.m15807a(1, ByteString.m15820a(thread.getName())) + CodedOutputStream.m15787c(2, i);
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            int a2 = m15741a(stackTraceElement, z);
            a += CodedOutputStream.m15780f(3) + CodedOutputStream.m15784d(a2) + a2;
        }
        return a;
    }

    /* renamed from: a */
    public static ByteString m15740a(String str) {
        if (str == null) {
            return null;
        }
        return ByteString.m15820a(str);
    }
}
