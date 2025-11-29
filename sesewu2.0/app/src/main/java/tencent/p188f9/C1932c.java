package tencent.p188f9;

import android.content.Context;
import com.google.firebase.FirebaseCommonRegistrar;
import tencent.p437na.LibraryVersionComponent;

/* compiled from: lambda */
/* renamed from: tencent.f9.c */
/* loaded from: classes.dex */
public final /* synthetic */ class C1932c implements LibraryVersionComponent {

    /* renamed from: a */
    public static final /* synthetic */ C1932c f9144a = new C1932c();

    @Override // tencent.p437na.LibraryVersionComponent
    /* renamed from: a */
    public final String mo6787a(Object obj) {
        Context context = (Context) obj;
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? FirebaseCommonRegistrar.m11634a(installerPackageName) : "";
    }
}
