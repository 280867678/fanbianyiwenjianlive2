package tencent.p669up;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import tencent.p179f0.ContextCompat;
import tencent.p302j.ActivityC2501f;

/* compiled from: PermissionManager.java */
/* renamed from: tencent.up.b */
/* loaded from: classes.dex */
public class C5648b {

    /* renamed from: a */
    public WeakReference<ActivityC2501f> f21546a;

    /* renamed from: b */
    public AbstractC5649a f21547b;

    /* compiled from: PermissionManager.java */
    /* renamed from: tencent.up.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC5649a {
    }

    public C5648b(ActivityC2501f fVar, AbstractC5649a aVar) {
        this.f21546a = new WeakReference<>(fVar);
        this.f21547b = aVar;
    }

    /* renamed from: a */
    public final String[] m3008a() {
        ArrayList arrayList = new ArrayList();
        if (ContextCompat.m8849a(this.f21546a.get(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        return strArr;
    }
}
