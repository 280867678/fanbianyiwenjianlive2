package tencent.p622t9;

import java.io.File;
import java.io.FilenameFilter;
import java.nio.charset.Charset;

/* compiled from: lambda */
/* renamed from: tencent.t9.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C5439b implements FilenameFilter {

    /* renamed from: a */
    public static final /* synthetic */ C5439b f20578a = new C5439b();

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        Charset charset = CrashlyticsReportPersistence.f20581d;
        return str.startsWith("event") && !str.endsWith("_");
    }
}
