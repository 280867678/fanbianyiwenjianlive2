package kotlin.p540io;

import java.io.File;
import p509g.p514i.p516b.DefaultConstructorMarker;
import p509g.p514i.p516b.Intrinsics;

/* compiled from: Exceptions.kt */
/* renamed from: kotlin.io.AccessDeniedException */
/* loaded from: classes2.dex */
public final class AccessDeniedException extends FileSystemException {
    public /* synthetic */ AccessDeniedException(File file, File file2, String str, int i, DefaultConstructorMarker bVar) {
        this(file, (i & 2) != 0 ? null : file2, (i & 4) != 0 ? null : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessDeniedException(File file, File file2, String str) {
        super(file, file2, str);
        Intrinsics.m373b(file, "file");
    }
}
