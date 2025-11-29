package a.l.a;

import a.e.a;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;

/* loaded from: classes.dex */
public final class v implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Fragment f1097b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Fragment f1098c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f1099d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ a f1100e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ View f1101f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ c0 f1102g;
    public final /* synthetic */ Rect h;

    public v(Fragment fragment, Fragment fragment2, boolean z, a aVar, View view, c0 c0Var, Rect rect) {
        this.f1097b = fragment;
        this.f1098c = fragment2;
        this.f1099d = z;
        this.f1100e = aVar;
        this.f1101f = view;
        this.f1102g = c0Var;
        this.h = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        x.c(this.f1097b, this.f1098c, this.f1099d, this.f1100e, false);
        View view = this.f1101f;
        if (view != null) {
            this.f1102g.j(view, this.h);
        }
    }
}
