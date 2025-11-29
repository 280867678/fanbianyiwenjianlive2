package com.crashlytics.android.core;

import android.app.ActivityManager;
import com.xiaomi.mipush.sdk.C16737c;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.common.IdManager;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.crashlytics.android.core.ar */
/* loaded from: classes2.dex */
public class C4214ar {

    /* renamed from: a */
    private static final String f12335a = "0";

    /* renamed from: b */
    private static final C4227e f12336b = C4227e.m56486a("0");

    /* renamed from: c */
    private static final C4227e f12337c = C4227e.m56486a("Unity");

    private C4214ar() {
    }

    /* renamed from: a */
    public static void m56533a(CodedOutputStream codedOutputStream, String str, String str2, long j) throws Exception {
        codedOutputStream.m56681a(1, C4227e.m56486a(str2));
        codedOutputStream.m56681a(2, C4227e.m56486a(str));
        codedOutputStream.m56682a(3, j);
    }

    /* renamed from: a */
    public static void m56531a(CodedOutputStream codedOutputStream, String str, String str2, String str3, String str4, String str5, int i, String str6) throws Exception {
        C4227e a = C4227e.m56486a(str);
        C4227e a2 = C4227e.m56486a(str2);
        C4227e a3 = C4227e.m56486a(str3);
        C4227e a4 = C4227e.m56486a(str4);
        C4227e a5 = C4227e.m56486a(str5);
        C4227e a6 = str6 != null ? C4227e.m56486a(str6) : null;
        codedOutputStream.m56609m(7, 2);
        codedOutputStream.m56604p(m56522a(a, a2, a3, a4, a5, i, a6));
        codedOutputStream.m56681a(1, a);
        codedOutputStream.m56681a(2, a3);
        codedOutputStream.m56681a(3, a4);
        codedOutputStream.m56609m(5, 2);
        codedOutputStream.m56604p(m56524a(a2));
        codedOutputStream.m56681a(1, a2);
        codedOutputStream.m56681a(6, a5);
        if (a6 != null) {
            codedOutputStream.m56681a(8, f12337c);
            codedOutputStream.m56681a(9, a6);
        }
        codedOutputStream.m56644d(10, i);
    }

    /* renamed from: a */
    public static void m56530a(CodedOutputStream codedOutputStream, String str, String str2, boolean z) throws Exception {
        C4227e a = C4227e.m56486a(str);
        C4227e a2 = C4227e.m56486a(str2);
        codedOutputStream.m56609m(8, 2);
        codedOutputStream.m56604p(m56521a(a, a2, z));
        codedOutputStream.m56644d(1, 3);
        codedOutputStream.m56681a(2, a);
        codedOutputStream.m56681a(3, a2);
        codedOutputStream.m56679a(4, z);
    }

    /* renamed from: a */
    public static void m56540a(CodedOutputStream codedOutputStream, int i, String str, int i2, long j, long j2, boolean z, Map<IdManager.DeviceIdentifierType, String> map, int i3, String str2, String str3) throws Exception {
        C4227e a = m56517a(str);
        C4227e a2 = m56517a(str3);
        C4227e a3 = m56517a(str2);
        codedOutputStream.m56609m(9, 2);
        codedOutputStream.m56604p(m56543a(i, a, i2, j, j2, z, map, i3, a3, a2));
        codedOutputStream.m56644d(3, i);
        codedOutputStream.m56681a(4, a);
        codedOutputStream.m56650c(5, i2);
        codedOutputStream.m56682a(6, j);
        codedOutputStream.m56682a(7, j2);
        codedOutputStream.m56679a(10, z);
        for (Map.Entry<IdManager.DeviceIdentifierType, String> entry : map.entrySet()) {
            codedOutputStream.m56609m(11, 2);
            codedOutputStream.m56604p(m56520a(entry.getKey(), entry.getValue()));
            codedOutputStream.m56644d(1, entry.getKey().protobufIndex);
            codedOutputStream.m56681a(2, C4227e.m56486a(entry.getValue()));
        }
        codedOutputStream.m56650c(12, i3);
        if (a3 != null) {
            codedOutputStream.m56681a(13, a3);
        }
        if (a2 != null) {
            codedOutputStream.m56681a(14, a2);
        }
    }

    /* renamed from: a */
    public static void m56532a(CodedOutputStream codedOutputStream, String str, String str2, String str3) throws Exception {
        if (str == null) {
            str = "";
        }
        C4227e a = C4227e.m56486a(str);
        C4227e a2 = m56517a(str2);
        C4227e a3 = m56517a(str3);
        int c = CodedOutputStream.m56648c(1, a) + 0;
        if (str2 != null) {
            c += CodedOutputStream.m56648c(2, a2);
        }
        if (str3 != null) {
            c += CodedOutputStream.m56648c(3, a3);
        }
        codedOutputStream.m56609m(6, 2);
        codedOutputStream.m56604p(c);
        codedOutputStream.m56681a(1, a);
        if (str2 != null) {
            codedOutputStream.m56681a(2, a2);
        }
        if (str3 != null) {
            codedOutputStream.m56681a(3, a3);
        }
    }

    /* renamed from: a */
    public static void m56539a(CodedOutputStream codedOutputStream, long j, String str, C4218av avVar, Thread thread, StackTraceElement[] stackTraceElementArr, Thread[] threadArr, List<StackTraceElement[]> list, Map<String, String> map, C4187ab abVar, ActivityManager.RunningAppProcessInfo runningAppProcessInfo, int i, String str2, String str3, Float f, int i2, boolean z, long j2, long j3) throws Exception {
        C4227e a = C4227e.m56486a(str2);
        C4227e a2 = str3 == null ? null : C4227e.m56486a(str3.replace(C16737c.f52603s, ""));
        C4227e a3 = abVar.m56596a();
        if (a3 == null) {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "No log data to include with this event.");
        }
        abVar.m56588c();
        codedOutputStream.m56609m(10, 2);
        codedOutputStream.m56604p(m56542a(j, str, avVar, thread, stackTraceElementArr, threadArr, list, 8, map, runningAppProcessInfo, i, a, a2, f, i2, z, j2, j3, a3));
        codedOutputStream.m56682a(1, j);
        codedOutputStream.m56681a(2, C4227e.m56486a(str));
        m56536a(codedOutputStream, avVar, thread, stackTraceElementArr, threadArr, list, 8, a, a2, map, runningAppProcessInfo, i);
        m56534a(codedOutputStream, f, i2, z, i, j2, j3);
        m56535a(codedOutputStream, a3);
    }

    /* renamed from: a */
    private static void m56536a(CodedOutputStream codedOutputStream, C4218av avVar, Thread thread, StackTraceElement[] stackTraceElementArr, Thread[] threadArr, List<StackTraceElement[]> list, int i, C4227e eVar, C4227e eVar2, Map<String, String> map, ActivityManager.RunningAppProcessInfo runningAppProcessInfo, int i2) throws Exception {
        codedOutputStream.m56609m(3, 2);
        codedOutputStream.m56604p(m56525a(avVar, thread, stackTraceElementArr, threadArr, list, i, eVar, eVar2, map, runningAppProcessInfo, i2));
        m56537a(codedOutputStream, avVar, thread, stackTraceElementArr, threadArr, list, i, eVar, eVar2);
        if (map != null && !map.isEmpty()) {
            m56528a(codedOutputStream, map);
        }
        if (runningAppProcessInfo != null) {
            codedOutputStream.m56679a(3, runningAppProcessInfo.importance != 100);
        }
        codedOutputStream.m56650c(4, i2);
    }

    /* renamed from: a */
    private static void m56537a(CodedOutputStream codedOutputStream, C4218av avVar, Thread thread, StackTraceElement[] stackTraceElementArr, Thread[] threadArr, List<StackTraceElement[]> list, int i, C4227e eVar, C4227e eVar2) throws Exception {
        codedOutputStream.m56609m(1, 2);
        codedOutputStream.m56604p(m56526a(avVar, thread, stackTraceElementArr, threadArr, list, i, eVar, eVar2));
        m56529a(codedOutputStream, thread, stackTraceElementArr, 4, true);
        int length = threadArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            m56529a(codedOutputStream, threadArr[i2], list.get(i2), 0, false);
        }
        m56538a(codedOutputStream, avVar, 1, i, 2);
        codedOutputStream.m56609m(3, 2);
        codedOutputStream.m56604p(m56544a());
        codedOutputStream.m56681a(1, f12336b);
        codedOutputStream.m56681a(2, f12336b);
        codedOutputStream.m56682a(3, 0L);
        codedOutputStream.m56609m(4, 2);
        codedOutputStream.m56604p(m56523a(eVar, eVar2));
        codedOutputStream.m56682a(1, 0L);
        codedOutputStream.m56682a(2, 0L);
        codedOutputStream.m56681a(3, eVar);
        if (eVar2 != null) {
            codedOutputStream.m56681a(4, eVar2);
        }
    }

    /* renamed from: a */
    private static void m56528a(CodedOutputStream codedOutputStream, Map<String, String> map) throws Exception {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            codedOutputStream.m56609m(2, 2);
            codedOutputStream.m56604p(m56516a(entry.getKey(), entry.getValue()));
            codedOutputStream.m56681a(1, C4227e.m56486a(entry.getKey()));
            String value = entry.getValue();
            if (value == null) {
                value = "";
            }
            codedOutputStream.m56681a(2, C4227e.m56486a(value));
        }
    }

    /* renamed from: a */
    private static void m56538a(CodedOutputStream codedOutputStream, C4218av avVar, int i, int i2, int i3) throws Exception {
        codedOutputStream.m56609m(i3, 2);
        codedOutputStream.m56604p(m56527a(avVar, 1, i2));
        codedOutputStream.m56681a(1, C4227e.m56486a(avVar.f12342b));
        String str = avVar.f12341a;
        if (str != null) {
            codedOutputStream.m56681a(3, C4227e.m56486a(str));
        }
        int i4 = 0;
        for (StackTraceElement stackTraceElement : avVar.f12343c) {
            m56541a(codedOutputStream, 4, stackTraceElement, true);
        }
        C4218av avVar2 = avVar.f12344d;
        if (avVar2 == null) {
            return;
        }
        if (i < i2) {
            m56538a(codedOutputStream, avVar2, i + 1, i2, 6);
            return;
        }
        while (avVar2 != null) {
            avVar2 = avVar2.f12344d;
            i4++;
        }
        codedOutputStream.m56650c(7, i4);
    }

    /* renamed from: a */
    private static void m56529a(CodedOutputStream codedOutputStream, Thread thread, StackTraceElement[] stackTraceElementArr, int i, boolean z) throws Exception {
        codedOutputStream.m56609m(1, 2);
        codedOutputStream.m56604p(m56515a(thread, stackTraceElementArr, i, z));
        codedOutputStream.m56681a(1, C4227e.m56486a(thread.getName()));
        codedOutputStream.m56650c(2, i);
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            m56541a(codedOutputStream, 3, stackTraceElement, z);
        }
    }

    /* renamed from: a */
    private static void m56541a(CodedOutputStream codedOutputStream, int i, StackTraceElement stackTraceElement, boolean z) throws Exception {
        codedOutputStream.m56609m(i, 2);
        codedOutputStream.m56604p(m56518a(stackTraceElement, z));
        if (stackTraceElement.isNativeMethod()) {
            codedOutputStream.m56682a(1, Math.max(stackTraceElement.getLineNumber(), 0));
        } else {
            codedOutputStream.m56682a(1, 0L);
        }
        codedOutputStream.m56681a(2, C4227e.m56486a(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName()));
        if (stackTraceElement.getFileName() != null) {
            codedOutputStream.m56681a(3, C4227e.m56486a(stackTraceElement.getFileName()));
        }
        int i2 = 4;
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            codedOutputStream.m56682a(4, stackTraceElement.getLineNumber());
        }
        if (!z) {
            i2 = 0;
        }
        codedOutputStream.m56650c(5, i2);
    }

    /* renamed from: a */
    private static void m56534a(CodedOutputStream codedOutputStream, Float f, int i, boolean z, int i2, long j, long j2) throws Exception {
        codedOutputStream.m56609m(5, 2);
        codedOutputStream.m56604p(m56519a(f, i, z, i2, j, j2));
        if (f != null) {
            codedOutputStream.m56684a(1, f.floatValue());
        }
        codedOutputStream.m56635f(2, i);
        codedOutputStream.m56679a(3, z);
        codedOutputStream.m56650c(4, i2);
        codedOutputStream.m56682a(5, j);
        codedOutputStream.m56682a(6, j2);
    }

    /* renamed from: a */
    private static void m56535a(CodedOutputStream codedOutputStream, C4227e eVar) throws Exception {
        if (eVar != null) {
            codedOutputStream.m56609m(6, 2);
            codedOutputStream.m56604p(m56514b(eVar));
            codedOutputStream.m56681a(1, eVar);
        }
    }

    /* renamed from: a */
    private static int m56522a(C4227e eVar, C4227e eVar2, C4227e eVar3, C4227e eVar4, C4227e eVar5, int i, C4227e eVar6) {
        int a = m56524a(eVar2);
        int c = CodedOutputStream.m56648c(1, eVar) + 0 + CodedOutputStream.m56648c(2, eVar3) + CodedOutputStream.m56648c(3, eVar4) + CodedOutputStream.m56605o(5) + CodedOutputStream.m56603q(a) + a + CodedOutputStream.m56648c(6, eVar5);
        if (eVar6 != null) {
            c = c + CodedOutputStream.m56648c(8, f12337c) + CodedOutputStream.m56648c(9, eVar6);
        }
        return c + CodedOutputStream.m56619j(10, i);
    }

    /* renamed from: a */
    private static int m56524a(C4227e eVar) {
        return CodedOutputStream.m56648c(1, eVar) + 0;
    }

    /* renamed from: a */
    private static int m56521a(C4227e eVar, C4227e eVar2, boolean z) {
        return CodedOutputStream.m56619j(1, 3) + 0 + CodedOutputStream.m56648c(2, eVar) + CodedOutputStream.m56648c(3, eVar2) + CodedOutputStream.m56659b(4, z);
    }

    /* renamed from: a */
    private static int m56520a(IdManager.DeviceIdentifierType deviceIdentifierType, String str) {
        return CodedOutputStream.m56619j(1, deviceIdentifierType.protobufIndex) + CodedOutputStream.m56648c(2, C4227e.m56486a(str));
    }

    /* renamed from: a */
    private static int m56543a(int i, C4227e eVar, int i2, long j, long j2, boolean z, Map<IdManager.DeviceIdentifierType, String> map, int i3, C4227e eVar2, C4227e eVar3) {
        int i4 = 0;
        int j3 = CodedOutputStream.m56619j(3, i) + 0 + (eVar == null ? 0 : CodedOutputStream.m56648c(4, eVar)) + CodedOutputStream.m56623i(5, i2) + CodedOutputStream.m56634f(6, j) + CodedOutputStream.m56634f(7, j2) + CodedOutputStream.m56659b(10, z);
        if (map != null) {
            for (Map.Entry<IdManager.DeviceIdentifierType, String> entry : map.entrySet()) {
                int a = m56520a(entry.getKey(), entry.getValue());
                j3 += CodedOutputStream.m56605o(11) + CodedOutputStream.m56603q(a) + a;
            }
        }
        int i5 = j3 + CodedOutputStream.m56623i(12, i3) + (eVar2 == null ? 0 : CodedOutputStream.m56648c(13, eVar2));
        if (eVar3 != null) {
            i4 = CodedOutputStream.m56648c(14, eVar3);
        }
        return i5 + i4;
    }

    /* renamed from: a */
    private static int m56523a(C4227e eVar, C4227e eVar2) {
        int f = CodedOutputStream.m56634f(1, 0L) + 0 + CodedOutputStream.m56634f(2, 0L) + CodedOutputStream.m56648c(3, eVar);
        return eVar2 != null ? f + CodedOutputStream.m56648c(4, eVar2) : f;
    }

    /* renamed from: a */
    private static int m56542a(long j, String str, C4218av avVar, Thread thread, StackTraceElement[] stackTraceElementArr, Thread[] threadArr, List<StackTraceElement[]> list, int i, Map<String, String> map, ActivityManager.RunningAppProcessInfo runningAppProcessInfo, int i2, C4227e eVar, C4227e eVar2, Float f, int i3, boolean z, long j2, long j3, C4227e eVar3) {
        int f2 = CodedOutputStream.m56634f(1, j) + 0 + CodedOutputStream.m56648c(2, C4227e.m56486a(str));
        int a = m56525a(avVar, thread, stackTraceElementArr, threadArr, list, i, eVar, eVar2, map, runningAppProcessInfo, i2);
        int a2 = m56519a(f, i3, z, i2, j2, j3);
        int o = f2 + CodedOutputStream.m56605o(3) + CodedOutputStream.m56603q(a) + a + CodedOutputStream.m56605o(5) + CodedOutputStream.m56603q(a2) + a2;
        if (eVar3 == null) {
            return o;
        }
        int b = m56514b(eVar3);
        return o + CodedOutputStream.m56605o(6) + CodedOutputStream.m56603q(b) + b;
    }

    /* renamed from: a */
    private static int m56525a(C4218av avVar, Thread thread, StackTraceElement[] stackTraceElementArr, Thread[] threadArr, List<StackTraceElement[]> list, int i, C4227e eVar, C4227e eVar2, Map<String, String> map, ActivityManager.RunningAppProcessInfo runningAppProcessInfo, int i2) {
        int a = m56526a(avVar, thread, stackTraceElementArr, threadArr, list, i, eVar, eVar2);
        int o = CodedOutputStream.m56605o(1) + CodedOutputStream.m56603q(a) + a;
        boolean z = false;
        int i3 = o + 0;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                int a2 = m56516a(entry.getKey(), entry.getValue());
                i3 += CodedOutputStream.m56605o(2) + CodedOutputStream.m56603q(a2) + a2;
            }
        }
        if (runningAppProcessInfo != null) {
            if (runningAppProcessInfo.importance != 100) {
                z = true;
            }
            i3 += CodedOutputStream.m56659b(3, z);
        }
        return i3 + CodedOutputStream.m56623i(4, i2);
    }

    /* renamed from: a */
    private static int m56526a(C4218av avVar, Thread thread, StackTraceElement[] stackTraceElementArr, Thread[] threadArr, List<StackTraceElement[]> list, int i, C4227e eVar, C4227e eVar2) {
        int a = m56515a(thread, stackTraceElementArr, 4, true);
        int o = CodedOutputStream.m56605o(1) + CodedOutputStream.m56603q(a) + a + 0;
        int length = threadArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            int a2 = m56515a(threadArr[i2], list.get(i2), 0, false);
            o += CodedOutputStream.m56605o(1) + CodedOutputStream.m56603q(a2) + a2;
        }
        int a3 = m56527a(avVar, 1, i);
        int a4 = m56544a();
        int a5 = m56523a(eVar, eVar2);
        return o + CodedOutputStream.m56605o(2) + CodedOutputStream.m56603q(a3) + a3 + CodedOutputStream.m56605o(3) + CodedOutputStream.m56603q(a4) + a4 + CodedOutputStream.m56605o(3) + CodedOutputStream.m56603q(a5) + a5;
    }

    /* renamed from: a */
    private static int m56516a(String str, String str2) {
        int c = CodedOutputStream.m56648c(1, C4227e.m56486a(str));
        if (str2 == null) {
            str2 = "";
        }
        return c + CodedOutputStream.m56648c(2, C4227e.m56486a(str2));
    }

    /* renamed from: a */
    private static int m56519a(Float f, int i, boolean z, int i2, long j, long j2) {
        int i3 = 0;
        if (f != null) {
            i3 = 0 + CodedOutputStream.m56664b(1, f.floatValue());
        }
        return i3 + CodedOutputStream.m56612l(2, i) + CodedOutputStream.m56659b(3, z) + CodedOutputStream.m56623i(4, i2) + CodedOutputStream.m56634f(5, j) + CodedOutputStream.m56634f(6, j2);
    }

    /* renamed from: b */
    private static int m56514b(C4227e eVar) {
        return CodedOutputStream.m56648c(1, eVar);
    }

    /* renamed from: a */
    private static int m56527a(C4218av avVar, int i, int i2) {
        int i3 = 0;
        int c = CodedOutputStream.m56648c(1, C4227e.m56486a(avVar.f12342b)) + 0;
        String str = avVar.f12341a;
        if (str != null) {
            c += CodedOutputStream.m56648c(3, C4227e.m56486a(str));
        }
        int i4 = c;
        for (StackTraceElement stackTraceElement : avVar.f12343c) {
            int a = m56518a(stackTraceElement, true);
            i4 += CodedOutputStream.m56605o(4) + CodedOutputStream.m56603q(a) + a;
        }
        C4218av avVar2 = avVar.f12344d;
        if (avVar2 == null) {
            return i4;
        }
        if (i < i2) {
            int a2 = m56527a(avVar2, i + 1, i2);
            return i4 + CodedOutputStream.m56605o(6) + CodedOutputStream.m56603q(a2) + a2;
        }
        while (avVar2 != null) {
            avVar2 = avVar2.f12344d;
            i3++;
        }
        return i4 + CodedOutputStream.m56623i(7, i3);
    }

    /* renamed from: a */
    private static int m56544a() {
        return CodedOutputStream.m56648c(1, f12336b) + 0 + CodedOutputStream.m56648c(2, f12336b) + CodedOutputStream.m56634f(3, 0L);
    }

    /* renamed from: a */
    private static int m56518a(StackTraceElement stackTraceElement, boolean z) {
        int i;
        int i2 = 0;
        if (stackTraceElement.isNativeMethod()) {
            i = CodedOutputStream.m56634f(1, Math.max(stackTraceElement.getLineNumber(), 0));
        } else {
            i = CodedOutputStream.m56634f(1, 0L);
        }
        int c = i + 0 + CodedOutputStream.m56648c(2, C4227e.m56486a(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName()));
        if (stackTraceElement.getFileName() != null) {
            c += CodedOutputStream.m56648c(3, C4227e.m56486a(stackTraceElement.getFileName()));
        }
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            c += CodedOutputStream.m56634f(4, stackTraceElement.getLineNumber());
        }
        if (z) {
            i2 = 2;
        }
        return c + CodedOutputStream.m56623i(5, i2);
    }

    /* renamed from: a */
    private static int m56515a(Thread thread, StackTraceElement[] stackTraceElementArr, int i, boolean z) {
        int c = CodedOutputStream.m56648c(1, C4227e.m56486a(thread.getName())) + CodedOutputStream.m56623i(2, i);
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            int a = m56518a(stackTraceElement, z);
            c += CodedOutputStream.m56605o(3) + CodedOutputStream.m56603q(a) + a;
        }
        return c;
    }

    /* renamed from: a */
    private static C4227e m56517a(String str) {
        if (str == null) {
            return null;
        }
        return C4227e.m56486a(str);
    }
}
