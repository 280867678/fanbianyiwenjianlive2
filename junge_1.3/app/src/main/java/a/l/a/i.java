package a.l.a;

import a.h.b.g;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public abstract class i<E> extends f {

    /* renamed from: b  reason: collision with root package name */
    public final Activity f1015b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f1016c;

    /* renamed from: d  reason: collision with root package name */
    public final Handler f1017d;

    /* renamed from: f  reason: collision with root package name */
    public final k f1019f = new k();

    /* renamed from: e  reason: collision with root package name */
    public final int f1018e = 0;

    public i(e eVar) {
        Handler handler = new Handler();
        this.f1015b = eVar;
        g.f(eVar, "context == null");
        this.f1016c = eVar;
        g.f(handler, "handler == null");
        this.f1017d = handler;
    }

    public abstract void f(Fragment fragment);

    public abstract void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract E i();

    public abstract LayoutInflater j();

    public abstract int k();

    public abstract boolean l();

    public abstract boolean m(Fragment fragment);

    public abstract void n(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle);

    public abstract void o();
}
