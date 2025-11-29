package com.blankj.utilcode.util;

import androidx.annotation.NonNull;
import com.blankj.utilcode.util.g1;
import java.util.List;

/* compiled from: ShellUtils.java */
/* loaded from: classes.dex */
public final class y0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f3651a = System.getProperty("line.separator");

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ShellUtils.java */
    /* loaded from: classes.dex */
    public static class a extends g1.f<b> {
        final /* synthetic */ String[] D0;
        final /* synthetic */ boolean E0;
        final /* synthetic */ boolean F0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g1.b bVar, String[] strArr, boolean z, boolean z2) {
            super(bVar);
            this.D0 = strArr;
            this.E0 = z;
            this.F0 = z2;
        }

        @Override // com.blankj.utilcode.util.b1.g
        public b b() {
            return y0.a(this.D0, this.E0, this.F0);
        }
    }

    /* compiled from: ShellUtils.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f3652a;

        /* renamed from: b  reason: collision with root package name */
        public String f3653b;

        /* renamed from: c  reason: collision with root package name */
        public String f3654c;

        public b(int i, String str, String str2) {
            this.f3652a = i;
            this.f3653b = str;
            this.f3654c = str2;
        }

        public String toString() {
            return "result: " + this.f3652a + "\nsuccessMsg: " + this.f3653b + "\nerrorMsg: " + this.f3654c;
        }
    }

    private y0() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static g1.f<b> a(String str, boolean z, g1.b<b> bVar) {
        return a(new String[]{str}, z, true, bVar);
    }

    public static g1.f<b> a(List<String> list, boolean z, g1.b<b> bVar) {
        return a(list == null ? null : (String[]) list.toArray(new String[0]), z, true, bVar);
    }

    public static g1.f<b> a(String[] strArr, boolean z, g1.b<b> bVar) {
        return a(strArr, z, true, bVar);
    }

    public static g1.f<b> a(String str, boolean z, boolean z2, g1.b<b> bVar) {
        return a(new String[]{str}, z, z2, bVar);
    }

    public static g1.f<b> a(List<String> list, boolean z, boolean z2, g1.b<b> bVar) {
        return a(list == null ? null : (String[]) list.toArray(new String[0]), z, z2, bVar);
    }

    public static g1.f<b> a(String[] strArr, boolean z, boolean z2, @NonNull g1.b<b> bVar) {
        if (bVar != null) {
            return i1.a((g1.f) new a(bVar, strArr, z, z2));
        }
        throw new NullPointerException("Argument 'consumer' of type Utils.Consumer<CommandResult> (#3 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static b a(String str, boolean z) {
        return a(new String[]{str}, z, true);
    }

    public static b a(String str, List<String> list, boolean z) {
        return a(new String[]{str}, list == null ? null : (String[]) list.toArray(new String[0]), z, true);
    }

    public static b a(List<String> list, boolean z) {
        return a(list == null ? null : (String[]) list.toArray(new String[0]), z, true);
    }

    public static b a(List<String> list, List<String> list2, boolean z) {
        String[] strArr = null;
        String[] strArr2 = list == null ? null : (String[]) list.toArray(new String[0]);
        if (list2 != null) {
            strArr = (String[]) list2.toArray(new String[0]);
        }
        return a(strArr2, strArr, z, true);
    }

    public static b a(String[] strArr, boolean z) {
        return a(strArr, z, true);
    }

    public static b a(String str, boolean z, boolean z2) {
        return a(new String[]{str}, z, z2);
    }

    public static b a(String str, List<String> list, boolean z, boolean z2) {
        return a(new String[]{str}, list == null ? null : (String[]) list.toArray(new String[0]), z, z2);
    }

    public static b a(String str, String[] strArr, boolean z, boolean z2) {
        return a(new String[]{str}, strArr, z, z2);
    }

    public static b a(List<String> list, boolean z, boolean z2) {
        return a(list == null ? null : (String[]) list.toArray(new String[0]), z, z2);
    }

    public static b a(String[] strArr, boolean z, boolean z2) {
        return a(strArr, (String[]) null, z, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0155 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x012d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0169 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0123 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x015f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0148  */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.blankj.utilcode.util.y0.b a(java.lang.String[] r8, java.lang.String[] r9, boolean r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.y0.a(java.lang.String[], java.lang.String[], boolean, boolean):com.blankj.utilcode.util.y0$b");
    }
}
