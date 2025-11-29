package a.h.g;

import a.h.g.e;
import android.content.Context;
import android.graphics.Typeface;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class b implements Callable<e.d> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f825a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f826b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f827c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f828d;

    public b(Context context, a aVar, int i, String str) {
        this.f825a = context;
        this.f826b = aVar;
        this.f827c = i;
        this.f828d = str;
    }

    @Override // java.util.concurrent.Callable
    public e.d call() {
        e.d b2 = e.b(this.f825a, this.f826b, this.f827c);
        Typeface typeface = b2.f844a;
        if (typeface != null) {
            e.f832a.b(this.f828d, typeface);
        }
        return b2;
    }
}
