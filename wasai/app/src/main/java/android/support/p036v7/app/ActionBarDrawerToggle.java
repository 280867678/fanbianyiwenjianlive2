package android.support.p036v7.app;

import android.support.p025v4.widget.DrawerLayout;
import android.support.p036v7.p041d.p042a.DrawerArrowDrawable;
import android.view.View;

/* renamed from: android.support.v7.app.b */
/* loaded from: classes.dex */
public class ActionBarDrawerToggle implements DrawerLayout.AbstractC0502b {

    /* renamed from: a */
    boolean f2770a;

    /* renamed from: b */
    private final AbstractC0540a f2771b;

    /* renamed from: c */
    private DrawerArrowDrawable f2772c;

    /* renamed from: d */
    private boolean f2773d;

    /* renamed from: e */
    private final int f2774e;

    /* renamed from: f */
    private final int f2775f;

    /* compiled from: ActionBarDrawerToggle.java */
    /* renamed from: android.support.v7.app.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC0540a {
        /* renamed from: a */
        void mo23259a(int i);
    }

    @Override // android.support.p025v4.widget.DrawerLayout.AbstractC0502b
    /* renamed from: a */
    public void mo23351a(int i) {
    }

    @Override // android.support.p025v4.widget.DrawerLayout.AbstractC0502b
    /* renamed from: a */
    public void mo23349a(View view, float f) {
        if (this.f2773d) {
            m23352a(Math.min(1.0f, Math.max(0.0f, f)));
        } else {
            m23352a(0.0f);
        }
    }

    @Override // android.support.p025v4.widget.DrawerLayout.AbstractC0502b
    /* renamed from: a */
    public void mo23350a(View view) {
        m23352a(1.0f);
        if (this.f2770a) {
            m23348b(this.f2775f);
        }
    }

    @Override // android.support.p025v4.widget.DrawerLayout.AbstractC0502b
    /* renamed from: b */
    public void mo23347b(View view) {
        m23352a(0.0f);
        if (this.f2770a) {
            m23348b(this.f2774e);
        }
    }

    /* renamed from: b */
    void m23348b(int i) {
        this.f2771b.mo23259a(i);
    }

    /* renamed from: a */
    private void m23352a(float f) {
        if (f == 1.0f) {
            this.f2772c.m23124a(true);
        } else if (f == 0.0f) {
            this.f2772c.m23124a(false);
        }
        this.f2772c.m23126a(f);
    }
}
