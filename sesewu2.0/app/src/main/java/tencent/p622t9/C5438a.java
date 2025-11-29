package tencent.p622t9;

import java.io.File;
import java.nio.charset.Charset;
import java.util.Comparator;

/* compiled from: lambda */
/* renamed from: tencent.t9.a */
/* loaded from: classes.dex */
public final /* synthetic */ class C5438a implements Comparator {

    /* renamed from: a */
    public static final /* synthetic */ C5438a f20577a = new C5438a();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Charset charset = CrashlyticsReportPersistence.f20581d;
        return ((File) obj2).getName().compareTo(((File) obj).getName());
    }
}
