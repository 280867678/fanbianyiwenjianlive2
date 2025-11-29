package tencent.p622t9;

import java.io.File;
import java.io.FilenameFilter;
import java.nio.charset.Charset;

/* compiled from: lambda */
/* renamed from: tencent.t9.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C5441d implements FilenameFilter {

    /* renamed from: a */
    public static final /* synthetic */ C5441d f20580a = new C5441d();

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        Charset charset = CrashlyticsReportPersistence.f20581d;
        return str.startsWith("event");
    }
}
