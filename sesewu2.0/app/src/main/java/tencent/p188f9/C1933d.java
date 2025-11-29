package tencent.p188f9;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import tencent.p437na.LibraryVersionComponent;

/* compiled from: lambda */
/* renamed from: tencent.f9.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C1933d implements LibraryVersionComponent {

    /* renamed from: a */
    public static final /* synthetic */ C1933d f9145a = new C1933d();

    @Override // tencent.p437na.LibraryVersionComponent
    /* renamed from: a */
    public final String mo6787a(Object obj) {
        ApplicationInfo applicationInfo = ((Context) obj).getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
    }
}
