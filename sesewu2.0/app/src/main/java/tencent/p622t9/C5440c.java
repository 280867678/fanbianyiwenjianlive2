package tencent.p622t9;

import java.io.File;
import java.nio.charset.Charset;
import java.util.Comparator;

/* compiled from: lambda */
/* renamed from: tencent.t9.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C5440c implements Comparator {

    /* renamed from: a */
    public static final /* synthetic */ C5440c f20579a = new C5440c();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Charset charset = CrashlyticsReportPersistence.f20581d;
        String name = ((File) obj).getName();
        int i = CrashlyticsReportPersistence.f20582e;
        return name.substring(0, i).compareTo(((File) obj2).getName().substring(0, i));
    }
}
