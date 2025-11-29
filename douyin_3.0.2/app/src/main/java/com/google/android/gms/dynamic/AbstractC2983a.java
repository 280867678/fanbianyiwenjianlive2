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
import com.google.android.gms.common.C2752d;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2868g;
import com.google.android.gms.dynamic.AbstractC2992e;
import java.util.LinkedList;

@KeepForSdk
/* renamed from: com.google.android.gms.dynamic.a */
/* loaded from: classes.dex */
public abstract class AbstractC2983a<T extends AbstractC2992e> {

    /* renamed from: a */
    private T f19811a;

    /* renamed from: b */
    private Bundle f19812b;

    /* renamed from: c */
    private LinkedList<AbstractC2984a> f19813c;

    /* renamed from: d */
    private final AbstractC2994g<T> f19814d = new C2996i(this);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.dynamic.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC2984a {
        /* renamed from: a */
        int mo18308a();

        /* renamed from: a */
        void mo18307a(AbstractC2992e eVar);
    }

    @KeepForSdk
    /* renamed from: a */
    protected abstract void m18363a(AbstractC2994g<T> gVar);

    @KeepForSdk
    /* renamed from: a */
    public T m18373a() {
        return this.f19811a;
    }

    /* renamed from: a */
    private final void m18372a(int i) {
        while (!this.f19813c.isEmpty() && this.f19813c.getLast().mo18308a() >= i) {
            this.f19813c.removeLast();
        }
    }

    /* renamed from: a */
    private final void m18369a(Bundle bundle, AbstractC2984a aVar) {
        T t = this.f19811a;
        if (t != null) {
            aVar.mo18307a(t);
            return;
        }
        if (this.f19813c == null) {
            this.f19813c = new LinkedList<>();
        }
        this.f19813c.add(aVar);
        if (bundle != null) {
            Bundle bundle2 = this.f19812b;
            if (bundle2 == null) {
                this.f19812b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        m18363a(this.f19814d);
    }

    @KeepForSdk
    /* renamed from: a */
    public void m18371a(Activity activity, Bundle bundle, Bundle bundle2) {
        m18369a(bundle2, new C2997j(this, activity, bundle, bundle2));
    }

    @KeepForSdk
    /* renamed from: a */
    public void m18370a(Bundle bundle) {
        m18369a(bundle, new C2998k(this, bundle));
    }

    @KeepForSdk
    /* renamed from: a */
    public View m18368a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        m18369a(bundle, new C2999l(this, frameLayout, layoutInflater, viewGroup, bundle));
        if (this.f19811a == null) {
            m18367a(frameLayout);
        }
        return frameLayout;
    }

    @KeepForSdk
    /* renamed from: a */
    protected void m18367a(FrameLayout frameLayout) {
        m18360b(frameLayout);
    }

    @KeepForSdk
    /* renamed from: b */
    public static void m18360b(FrameLayout frameLayout) {
        C2752d a = C2752d.m19299a();
        Context context = frameLayout.getContext();
        int a2 = a.mo19198a(context);
        String c = C2868g.m18900c(context, a2);
        String e = C2868g.m18898e(context, a2);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(c);
        linearLayout.addView(textView);
        Intent a3 = a.mo19195a(context, a2, (String) null);
        if (a3 != null) {
            Button button = new Button(context);
            button.setId(16908313);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(e);
            linearLayout.addView(button);
            button.setOnClickListener(new View$OnClickListenerC3000m(context, a3));
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public void m18362b() {
        m18369a((Bundle) null, new C3001n(this));
    }

    @KeepForSdk
    /* renamed from: c */
    public void m18358c() {
        m18369a((Bundle) null, new C3002o(this));
    }

    @KeepForSdk
    /* renamed from: d */
    public void m18357d() {
        T t = this.f19811a;
        if (t != null) {
            t.m18343c();
        } else {
            m18372a(5);
        }
    }

    @KeepForSdk
    /* renamed from: e */
    public void m18356e() {
        T t = this.f19811a;
        if (t != null) {
            t.m18342d();
        } else {
            m18372a(4);
        }
    }

    @KeepForSdk
    /* renamed from: f */
    public void m18355f() {
        T t = this.f19811a;
        if (t != null) {
            t.m18341e();
        } else {
            m18372a(2);
        }
    }

    @KeepForSdk
    /* renamed from: g */
    public void m18354g() {
        T t = this.f19811a;
        if (t != null) {
            t.m18340f();
        } else {
            m18372a(1);
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public void m18361b(Bundle bundle) {
        T t = this.f19811a;
        if (t != null) {
            t.m18344b(bundle);
            return;
        }
        Bundle bundle2 = this.f19812b;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
    }

    @KeepForSdk
    /* renamed from: h */
    public void m18353h() {
        T t = this.f19811a;
        if (t != null) {
            t.m18339g();
        }
    }
}
