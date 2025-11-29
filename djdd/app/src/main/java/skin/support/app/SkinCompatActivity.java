package skin.support.app;

import a.b.a.g0;
import a.b.a.h0;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.view.i;
import android.support.v7.app.AppCompatActivity;
import j.a.e.a.d;
import j.a.e.a.e;
import j.a.h.a;
import j.a.h.b;
import skin.support.widget.c;

@Deprecated
/* loaded from: classes.dex */
public class SkinCompatActivity extends AppCompatActivity implements b {

    /* renamed from: a  reason: collision with root package name */
    private b f13232a;

    /* JADX WARN: Multi-variable type inference failed */
    @g0
    public b a() {
        if (this.f13232a == null) {
            this.f13232a = b.a((Context) this);
        }
        return this.f13232a;
    }

    protected boolean b() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void c() {
        if (b() && Build.VERSION.SDK_INT >= 21) {
            int d2 = e.d(this);
            int b2 = e.b(this);
            if (c.a(d2) != 0) {
                getWindow().setStatusBarColor(d.a(this, d2));
            } else if (c.a(b2) != 0) {
                getWindow().setStatusBarColor(d.a(this, b2));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void d() {
        Drawable d2;
        int f2 = e.f(this);
        if (c.a(f2) != 0 && (d2 = d.d(this, f2)) != null) {
            getWindow().setBackgroundDrawable(d2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@h0 Bundle bundle) {
        i.a(getLayoutInflater(), a());
        SkinCompatActivity.super.onCreate(bundle);
        c();
        d();
    }

    protected void onDestroy() {
        SkinCompatActivity.super.onDestroy();
        j.a.c.n().b(this);
    }

    protected void onResume() {
        SkinCompatActivity.super.onResume();
        j.a.c.n().a((b) this);
    }

    @Override // j.a.h.b
    public void a(a aVar, Object obj) {
        c();
        d();
        a().a();
    }
}
