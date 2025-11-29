package cn.jiguang.p091ax;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.p092ay.C0999c;
import cn.jiguang.p093az.C1001b;
import cn.jiguang.p095ba.C1018c;
import java.io.File;

/* renamed from: cn.jiguang.ax.b */
/* loaded from: classes.dex */
public class C0994b {
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:34:0x0165
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    public static java.io.File m20586a(android.content.Context r12, java.io.File r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p091ax.C0994b.m20586a(android.content.Context, java.io.File, int, int):java.io.File");
    }

    /* renamed from: a */
    public static File m20585a(Context context, String str, int i, int i2) {
        String a = m20583a(str, i + "", i2);
        return new File(context.getFilesDir() + File.separator + ".p", a);
    }

    /* renamed from: a */
    private static String m20583a(String str, String str2, int i) {
        if (TextUtils.isEmpty(str)) {
            str = str2 + i;
        }
        return "." + str;
    }

    /* renamed from: a */
    public static boolean m20584a(File file, C0999c cVar, boolean z) {
        if (!file.exists() || !file.canRead()) {
            C1001b.m20547b("PIU", "p :" + file.getAbsolutePath() + " not.");
            return false;
        } else if (!z) {
            return true;
        } else {
            if (TextUtils.isEmpty(cVar.f5497s)) {
                C1001b.m20542g("PIU", "p M error.");
                return false;
            }
            String a = C1018c.m20458a(file.getAbsolutePath());
            if (TextUtils.isEmpty(a)) {
                C1001b.m20542g("PIU", "g p M f.");
                return false;
            } else if (cVar.f5497s.equalsIgnoreCase(a)) {
                return true;
            } else {
                file.delete();
                C1001b.m20542g("PIU", "p M not m, c m: " + cVar.f5497s + ", b f m:" + a);
                return false;
            }
        }
    }

    /* renamed from: b */
    public static File m20582b(Context context, String str, int i, int i2) {
        if (context == null) {
            return null;
        }
        String str2 = context.getFilesDir() + File.separator + ".p";
        File file = new File(str2, m20583a(str, i + "", i2) + "o");
        C1001b.m20547b("PIU", "getLibPath mkdirs:" + file.mkdirs());
        return file;
    }

    /* renamed from: c */
    public static File m20581c(Context context, String str, int i, int i2) {
        String str2 = context.getFilesDir() + File.separator + ".p";
        File file = new File(str2, m20583a(str, i + "", i2) + "ox");
        C1001b.m20547b("PIU", "getOptimizedDexPath mkdirs:" + file.mkdirs());
        return file;
    }
}
