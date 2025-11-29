package tencent.p188f9;

import android.content.Context;
import tencent.p437na.LibraryVersionComponent;

/* compiled from: lambda */
/* renamed from: tencent.f9.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C1935f implements LibraryVersionComponent {

    /* renamed from: a */
    public static final /* synthetic */ C1935f f9147a = new C1935f();

    @Override // tencent.p437na.LibraryVersionComponent
    /* renamed from: a */
    public final String mo6787a(Object obj) {
        Context context = (Context) obj;
        return context.getPackageManager().hasSystemFeature("android.hardware.type.television") ? "tv" : context.getPackageManager().hasSystemFeature("android.hardware.type.watch") ? "watch" : context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? "auto" : context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") ? "embedded" : "";
    }
}
