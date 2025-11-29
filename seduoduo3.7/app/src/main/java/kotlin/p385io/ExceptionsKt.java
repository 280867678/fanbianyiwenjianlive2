package kotlin.p385io;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Exceptions.kt */
/* renamed from: kotlin.io.ExceptionsKt */
/* loaded from: classes.dex */
public final class ExceptionsKt {
    /* renamed from: b */
    public static final String m3980b(File file, File file2, String str) {
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        if (str != null) {
            sb.append(": " + str);
        }
        String sb2 = sb.toString();
        Intrinsics.m3926b(sb2, "sb.toString()");
        return sb2;
    }
}
