package p509g.p513h;

import java.io.File;
import p509g.p514i.p516b.Intrinsics;

/* compiled from: Exceptions.kt */
/* renamed from: g.h.b */
/* loaded from: classes2.dex */
public final class C6235b {
    /* renamed from: b */
    public static final String m383b(File file, File file2, String str) {
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        if (str != null) {
            sb.append(": " + str);
        }
        String sb2 = sb.toString();
        Intrinsics.m377a((Object) sb2, "sb.toString()");
        return sb2;
    }
}
