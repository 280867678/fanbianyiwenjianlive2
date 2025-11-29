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
import com.google.android.gms.common.C3115d;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3231g;
import com.google.android.gms.dynamic.AbstractC3355e;
import java.util.LinkedList;

@KeepForSdk
/* renamed from: com.google.android.gms.dynamic.a */
/* loaded from: classes.dex */
public abstract class AbstractC3346a<T extends AbstractC3355e> {

    /* renamed from: a */
    private T f21837a;

    /* renamed from: b */
    private Bundle f21838b;

    /* renamed from: c */
    private LinkedList<AbstractC3347a> f21839c;

    /* renamed from: d */
    private final AbstractC3357g<T> f21840d = new C3359i(this);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.dynamic.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC3347a {
        /* renamed from: a */
        int mo20893a();

        /* renamed from: a */
        void mo20892a(AbstractC3355e eVar);
    }

    @KeepForSdk
    /* renamed from: a */
    protected abstract void m20948a(AbstractC3357g<T> gVar);

    @KeepForSdk
    /* renamed from: a */
    public T m20958a() {
        return this.f21837a;
    }

    /* renamed from: a */
    private final void m20957a(int i) {
        while (!this.f21839c.isEmpty() && this.f21839c.getLast().mo20893a() >= i) {
            this.f21839c.removeLast();
        }
    }

    /* renamed from: a */
    private final void m20954a(Bundle bundle, AbstractC3347a aVar) {
        T t = this.f21837a;
        if (t != null) {
            aVar.mo20892a(t);
            return;
        }
        if (this.f21839c == null) {
            this.f21839c = new LinkedList<>();
        }
        this.f21839c.add(aVar);
        if (bundle != null) {
            Bundle bundle2 = this.f21838b;
            if (bundle2 == null) {
                this.f21838b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        m20948a(this.f21840d);
    }

    @KeepForSdk
    /* renamed from: a */
    public void m20956a(Activity activity, Bundle bundle, Bundle bundle2) {
        m20954a(bundle2, new C3360j(this, activity, bundle, bundle2));
    }

    @KeepForSdk
    /* renamed from: a */
    public void m20955a(Bundle bundle) {
        m20954a(bundle, new C3361k(this, bundle));
    }

    @KeepForSdk
    /* renamed from: a */
    public View m20953a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        m20954a(bundle, new C3362l(this, frameLayout, layoutInflater, viewGroup, bundle));
        if (this.f21837a == null) {
            m20952a(frameLayout);
        }
        return frameLayout;
    }

    @KeepForSdk
    /* renamed from: a */
    protected void m20952a(FrameLayout frameLayout) {
        m20945b(frameLayout);
    }

    @KeepForSdk
    /* renamed from: b */
    public static void m20945b(FrameLayout frameLayout) {
        C3115d a = C3115d.m21884a();
        Context context = frameLayout.getContext();
        int a2 = a.mo21783a(context);
        String c = C3231g.m21485c(context, a2);
        String e = C3231g.m21483e(context, a2);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(c);
        linearLayout.addView(textView);
        Intent a3 = a.mo21780a(context, a2, (String) null);
        if (a3 != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(e);
            linearLayout.addView(button);
            button.setOnClickListener(new View$OnClickListenerC3363m(context, a3));
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public void m20947b() {
        m20954a((Bundle) null, new C3364n(this));
    }

    @KeepForSdk
    /* renamed from: c */
    public void m20943c() {
        m20954a((Bundle) null, new C3365o(this));
    }

    @KeepForSdk
    /* renamed from: d */
    public void m20942d() {
        T t = this.f21837a;
        if (t != null) {
            t.m20928c();
        } else {
            m20957a(5);
        }
    }

    @KeepForSdk
    /* renamed from: e */
    public void m20941e() {
        T t = this.f21837a;
        if (t != null) {
            t.m20927d();
        } else {
            m20957a(4);
        }
    }

    @KeepForSdk
    /* renamed from: f */
    public void m20940f() {
        T t = this.f21837a;
        if (t != null) {
            t.m20926e();
        } else {
            m20957a(2);
        }
    }

    @KeepForSdk
    /* renamed from: g */
    public void m20939g() {
        T t = this.f21837a;
        if (t != null) {
            t.m20925f();
        } else {
            m20957a(1);
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public void m20946b(Bundle bundle) {
        T t = this.f21837a;
        if (t != null) {
            t.m20929b(bundle);
            return;
        }
        Bundle bundle2 = this.f21838b;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
    }

    @KeepForSdk
    /* renamed from: h */
    public void m20938h() {
        T t = this.f21837a;
        if (t != null) {
            t.m20924g();
        }
    }
}
