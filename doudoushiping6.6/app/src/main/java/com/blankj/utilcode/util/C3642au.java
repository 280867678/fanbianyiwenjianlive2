package com.blankj.utilcode.util;

import android.support.annotation.AbstractC0208af;
import com.blankj.utilcode.util.Utils;
import java.util.List;

/* renamed from: com.blankj.utilcode.util.au */
/* loaded from: classes3.dex */
public final class C3642au {

    /* renamed from: a */
    private static final String f10961a = System.getProperty("line.separator");

    private C3642au() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static Utils.AbstractRunnableC3605e<C3644a> m59030a(String str, boolean z, Utils.AbstractC3602b<C3644a> bVar) {
        return m59020a(new String[]{str}, z, true, bVar);
    }

    /* renamed from: a */
    public static Utils.AbstractRunnableC3605e<C3644a> m59026a(List<String> list, boolean z, Utils.AbstractC3602b<C3644a> bVar) {
        return m59020a(list == null ? null : (String[]) list.toArray(new String[0]), z, true, bVar);
    }

    /* renamed from: a */
    public static Utils.AbstractRunnableC3605e<C3644a> m59022a(String[] strArr, boolean z, Utils.AbstractC3602b<C3644a> bVar) {
        return m59020a(strArr, z, true, bVar);
    }

    /* renamed from: a */
    public static Utils.AbstractRunnableC3605e<C3644a> m59028a(String str, boolean z, boolean z2, Utils.AbstractC3602b<C3644a> bVar) {
        return m59020a(new String[]{str}, z, z2, bVar);
    }

    /* renamed from: a */
    public static Utils.AbstractRunnableC3605e<C3644a> m59024a(List<String> list, boolean z, boolean z2, Utils.AbstractC3602b<C3644a> bVar) {
        return m59020a(list == null ? null : (String[]) list.toArray(new String[0]), z, z2, bVar);
    }

    /* renamed from: a */
    public static Utils.AbstractRunnableC3605e<C3644a> m59020a(final String[] strArr, final boolean z, final boolean z2, @AbstractC0208af Utils.AbstractC3602b<C3644a> bVar) {
        if (bVar != null) {
            return Utils.m59788a((Utils.AbstractRunnableC3605e) new Utils.AbstractRunnableC3605e<C3644a>(bVar) { // from class: com.blankj.utilcode.util.au.1
                /* renamed from: a */
                public C3644a mo59018b() {
                    return C3642au.m59021a(strArr, z, z2);
                }
            });
        }
        throw new NullPointerException("Argument 'callback' of type Utils.Callback<CommandResult> (#3 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static C3644a m59031a(String str, boolean z) {
        return m59021a(new String[]{str}, z, true);
    }

    /* renamed from: a */
    public static C3644a m59027a(List<String> list, boolean z) {
        return m59021a(list == null ? null : (String[]) list.toArray(new String[0]), z, true);
    }

    /* renamed from: a */
    public static C3644a m59023a(String[] strArr, boolean z) {
        return m59021a(strArr, z, true);
    }

    /* renamed from: a */
    public static C3644a m59029a(String str, boolean z, boolean z2) {
        return m59021a(new String[]{str}, z, z2);
    }

    /* renamed from: a */
    public static C3644a m59025a(List<String> list, boolean z, boolean z2) {
        return m59021a(list == null ? null : (String[]) list.toArray(new String[0]), z, z2);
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
    /* JADX WARN: Type inference failed for: r10v10, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v15, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.blankj.utilcode.util.C3642au.C3644a m59021a(java.lang.String[] r10, boolean r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.C3642au.m59021a(java.lang.String[], boolean, boolean):com.blankj.utilcode.util.au$a");
    }

    /* renamed from: com.blankj.utilcode.util.au$a */
    /* loaded from: classes3.dex */
    public static class C3644a {

        /* renamed from: a */
        public int f10965a;

        /* renamed from: b */
        public String f10966b;

        /* renamed from: c */
        public String f10967c;

        public C3644a(int i, String str, String str2) {
            this.f10965a = i;
            this.f10966b = str;
            this.f10967c = str2;
        }

        public String toString() {
            return "result: " + this.f10965a + "\nsuccessMsg: " + this.f10966b + "\nerrorMsg: " + this.f10967c;
        }
    }
}
