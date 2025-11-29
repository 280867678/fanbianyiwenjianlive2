package com.blankj.utilcode.util;

import androidx.annotation.NonNull;
import com.blankj.utilcode.util.C1973bg;
import java.util.List;

/* renamed from: com.blankj.utilcode.util.ax */
/* loaded from: classes.dex */
public final class ShellUtils {

    /* renamed from: a */
    private static final String f12696a = System.getProperty("line.separator");

    private ShellUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static C1973bg.AbstractC1979f<C1935a> m30321a(String str, boolean z, C1973bg.AbstractC1975b<C1935a> bVar) {
        return m30311a(new String[]{str}, z, true, bVar);
    }

    /* renamed from: a */
    public static C1973bg.AbstractC1979f<C1935a> m30317a(List<String> list, boolean z, C1973bg.AbstractC1975b<C1935a> bVar) {
        return m30311a(list == null ? null : (String[]) list.toArray(new String[0]), z, true, bVar);
    }

    /* renamed from: a */
    public static C1973bg.AbstractC1979f<C1935a> m30313a(String[] strArr, boolean z, C1973bg.AbstractC1975b<C1935a> bVar) {
        return m30311a(strArr, z, true, bVar);
    }

    /* renamed from: a */
    public static C1973bg.AbstractC1979f<C1935a> m30319a(String str, boolean z, boolean z2, C1973bg.AbstractC1975b<C1935a> bVar) {
        return m30311a(new String[]{str}, z, z2, bVar);
    }

    /* renamed from: a */
    public static C1973bg.AbstractC1979f<C1935a> m30315a(List<String> list, boolean z, boolean z2, C1973bg.AbstractC1975b<C1935a> bVar) {
        return m30311a(list == null ? null : (String[]) list.toArray(new String[0]), z, z2, bVar);
    }

    /* renamed from: a */
    public static C1973bg.AbstractC1979f<C1935a> m30311a(final String[] strArr, final boolean z, final boolean z2, @NonNull C1973bg.AbstractC1975b<C1935a> bVar) {
        if (bVar != null) {
            return UtilsBridge.m29935a((C1973bg.AbstractC1979f) new C1973bg.AbstractC1979f<C1935a>(bVar) { // from class: com.blankj.utilcode.util.ax.1
                /* renamed from: a */
                public C1935a mo30186b() {
                    return ShellUtils.m30312a(strArr, z, z2);
                }
            });
        }
        throw new NullPointerException("Argument 'consumer' of type Utils.Consumer<CommandResult> (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static C1935a m30322a(String str, boolean z) {
        return m30312a(new String[]{str}, z, true);
    }

    /* renamed from: a */
    public static C1935a m30318a(List<String> list, boolean z) {
        return m30312a(list == null ? null : (String[]) list.toArray(new String[0]), z, true);
    }

    /* renamed from: a */
    public static C1935a m30314a(String[] strArr, boolean z) {
        return m30312a(strArr, z, true);
    }

    /* renamed from: a */
    public static C1935a m30320a(String str, boolean z, boolean z2) {
        return m30312a(new String[]{str}, z, z2);
    }

    /* renamed from: a */
    public static C1935a m30316a(List<String> list, boolean z, boolean z2) {
        return m30312a(list == null ? null : (String[]) list.toArray(new String[0]), z, z2);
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
    public static com.blankj.utilcode.util.ShellUtils.C1935a m30312a(java.lang.String[] r9, boolean r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.ShellUtils.m30312a(java.lang.String[], boolean, boolean):com.blankj.utilcode.util.ax$a");
    }

    /* compiled from: ShellUtils.java */
    /* renamed from: com.blankj.utilcode.util.ax$a */
    /* loaded from: classes.dex */
    public static class C1935a {

        /* renamed from: a */
        public int f12700a;

        /* renamed from: b */
        public String f12701b;

        /* renamed from: c */
        public String f12702c;

        public C1935a(int i, String str, String str2) {
            this.f12700a = i;
            this.f12701b = str;
            this.f12702c = str2;
        }

        public String toString() {
            return "result: " + this.f12700a + "\nsuccessMsg: " + this.f12701b + "\nerrorMsg: " + this.f12702c;
        }
    }
}
