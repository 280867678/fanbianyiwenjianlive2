package tencent.p188f9;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import tencent.p437na.LibraryVersionComponent;

/* compiled from: lambda */
/* renamed from: tencent.f9.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C1934e implements LibraryVersionComponent {

    /* renamed from: a */
    public static final /* synthetic */ C1934e f9146a = new C1934e();

    @Override // tencent.p437na.LibraryVersionComponent
    /* renamed from: a */
    public final String mo6787a(Object obj) {
        ApplicationInfo applicationInfo = ((Context) obj).getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.minSdkVersion) : "";
    }
}
