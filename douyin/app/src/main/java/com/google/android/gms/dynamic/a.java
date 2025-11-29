package com.google.android.gms.dynamic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.d;
import com.google.android.gms.common.internal.g;
import com.google.android.gms.dynamic.e;
import java.util.LinkedList;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class a<T extends e> {

    /* renamed from: a  reason: collision with root package name */
    private T f6124a;

    /* renamed from: b  reason: collision with root package name */
    private Bundle f6125b;

    /* renamed from: c  reason: collision with root package name */
    private LinkedList<AbstractC0225a> f6126c;

    /* renamed from: d  reason: collision with root package name */
    private final g<T> f6127d = new i(this);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.dynamic.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0225a {
        void a(e eVar);

        int getState();
    }

    @KeepForSdk
    public static void b(FrameLayout frameLayout) {
        d a2 = d.a();
        Context context = frameLayout.getContext();
        int d2 = a2.d(context);
        String b2 = g.b(context, d2);
        String a3 = g.a(context, d2);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b2);
        linearLayout.addView(textView);
        Intent a4 = a2.a(context, d2, (String) null);
        if (a4 != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(a3);
            linearLayout.addView(button);
            button.setOnClickListener(new m(context, a4));
        }
    }

    @KeepForSdk
    public T a() {
        return this.f6124a;
    }

    @KeepForSdk
    protected abstract void a(g<T> gVar);

    @KeepForSdk
    public void c() {
        T t = this.f6124a;
        if (t != null) {
            t.c();
        } else {
            a(2);
        }
    }

    @KeepForSdk
    public void d() {
        T t = this.f6124a;
        if (t != null) {
            t.onLowMemory();
        }
    }

    @KeepForSdk
    public void e() {
        T t = this.f6124a;
        if (t != null) {
            t.onPause();
        } else {
            a(5);
        }
    }

    @KeepForSdk
    public void f() {
        a((Bundle) null, new o(this));
    }

    @KeepForSdk
    public void g() {
        a((Bundle) null, new n(this));
    }

    @KeepForSdk
    public void h() {
        T t = this.f6124a;
        if (t != null) {
            t.onStop();
        } else {
            a(4);
        }
    }

    private final void a(int i) {
        while (!this.f6126c.isEmpty() && this.f6126c.getLast().getState() >= i) {
            this.f6126c.removeLast();
        }
    }

    private final void a(Bundle bundle, AbstractC0225a aVar) {
        T t = this.f6124a;
        if (t != null) {
            aVar.a(t);
            return;
        }
        if (this.f6126c == null) {
            this.f6126c = new LinkedList<>();
        }
        this.f6126c.add(aVar);
        if (bundle != null) {
            Bundle bundle2 = this.f6125b;
            if (bundle2 == null) {
                this.f6125b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        a(this.f6127d);
    }

    @KeepForSdk
    public void a(Activity activity, Bundle bundle, Bundle bundle2) {
        a(bundle2, new j(this, activity, bundle, bundle2));
    }

    @KeepForSdk
    public void a(Bundle bundle) {
        a(bundle, new k(this, bundle));
    }

    @KeepForSdk
    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        a(bundle, new l(this, frameLayout, layoutInflater, viewGroup, bundle));
        if (this.f6124a == null) {
            a(frameLayout);
        }
        return frameLayout;
    }

    @KeepForSdk
    protected void a(FrameLayout frameLayout) {
        b(frameLayout);
    }

    @KeepForSdk
    public void b() {
        T t = this.f6124a;
        if (t != null) {
            t.a();
        } else {
            a(1);
        }
    }

    @KeepForSdk
    public void b(Bundle bundle) {
        T t = this.f6124a;
        if (t != null) {
            t.a(bundle);
            return;
        }
        Bundle bundle2 = this.f6125b;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ e b(a aVar) {
        return aVar.f6124a;
    }
}
