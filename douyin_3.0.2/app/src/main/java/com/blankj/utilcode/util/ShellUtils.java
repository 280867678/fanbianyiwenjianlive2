package com.blankj.utilcode.util;

import java.util.List;

/* renamed from: com.blankj.utilcode.util.as */
/* loaded from: classes.dex */
public final class ShellUtils {

    /* renamed from: a */
    private static final String f11013a = System.getProperty("line.separator");

    private ShellUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static C1684a m26803a(String str, boolean z) {
        return m26798a(new String[]{str}, z, true);
    }

    /* renamed from: a */
    public static C1684a m26801a(List<String> list, boolean z) {
        return m26798a(list == null ? null : (String[]) list.toArray(new String[0]), z, true);
    }

    /* renamed from: a */
    public static C1684a m26799a(String[] strArr, boolean z) {
        return m26798a(strArr, z, true);
    }

    /* renamed from: a */
    public static C1684a m26802a(String str, boolean z, boolean z2) {
        return m26798a(new String[]{str}, z, z2);
    }

    /* renamed from: a */
    public static C1684a m26800a(List<String> list, boolean z, boolean z2) {
        return m26798a(list == null ? null : (String[]) list.toArray(new String[0]), z, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x016e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x012e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0164 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0124 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0178 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014e  */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.blankj.utilcode.util.ShellUtils.C1684a m26798a(java.lang.String[] r9, boolean r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.ShellUtils.m26798a(java.lang.String[], boolean, boolean):com.blankj.utilcode.util.as$a");
    }

    /* compiled from: ShellUtils.java */
    /* renamed from: com.blankj.utilcode.util.as$a */
    /* loaded from: classes.dex */
    public static class C1684a {

        /* renamed from: a */
        public int f11014a;

        /* renamed from: b */
        public String f11015b;

        /* renamed from: c */
        public String f11016c;

        public C1684a(int i, String str, String str2) {
            this.f11014a = i;
            this.f11015b = str;
            this.f11016c = str2;
        }

        public String toString() {
            return "result: " + this.f11014a + "\nsuccessMsg: " + this.f11015b + "\nerrorMsg: " + this.f11016c;
        }
    }
}
