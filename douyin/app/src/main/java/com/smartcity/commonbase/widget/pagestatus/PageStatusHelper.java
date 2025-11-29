package com.smartcity.commonbase.widget.pagestatus;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.RequiresApi;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes2.dex */
public class PageStatusHelper {
    public static final int i = 0;
    public static final int j = 1;
    public static final int k = 2;
    public static final int l = 3;
    public static final int m = 4;
    public static final int n = 5;
    private static final String o = "PageStatusHelper";

    /* renamed from: a  reason: collision with root package name */
    private View f9583a;

    /* renamed from: b  reason: collision with root package name */
    private com.smartcity.commonbase.widget.pagestatus.b f9584b;

    /* renamed from: c  reason: collision with root package name */
    private h f9585c;

    /* renamed from: d  reason: collision with root package name */
    private f f9586d;
    private g e;
    private e f;
    private int g;
    private String h;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface PageStatusValue {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ int o0;

        a(int i) {
            this.o0 = i;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        @RequiresApi(api = 16)
        public void onGlobalLayout() {
            PageStatusHelper.this.b(this.o0);
            PageStatusHelper.this.f9583a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        final /* synthetic */ int o0;

        b(int i) {
            this.o0 = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i = this.o0;
            if ((i == 0 || i == 3) && PageStatusHelper.this.f9586d != null) {
                PageStatusHelper.this.a(2);
                PageStatusHelper.this.f9586d.onErrorClick(view);
            } else if (this.o0 == 1 && PageStatusHelper.this.e != null) {
                PageStatusHelper.this.e.a(view);
            } else if (this.o0 == 4 && PageStatusHelper.this.f != null) {
                PageStatusHelper.this.f.a(view);
            }
        }
    }

    public PageStatusHelper(Context context) {
        this(context, new com.smartcity.commonbase.widget.pagestatus.b(context));
    }

    private void d() {
    }

    public PageStatusHelper(Context context, com.smartcity.commonbase.widget.pagestatus.b bVar) {
        this.g = 5;
        a(bVar);
        this.f9585c = new h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2) {
        View view;
        this.f9584b.b(this.h);
        if (i2 == 5) {
            this.f9585c.a();
            return;
        }
        boolean z = false;
        if (i2 == 0) {
            com.smartcity.commonbase.widget.pagestatus.b bVar = this.f9584b;
            if (this.f9586d != null) {
                z = true;
            }
            view = bVar.a(z);
        } else if (i2 == 4) {
            view = this.f9584b.b();
        } else if (i2 == 2) {
            view = this.f9584b.c();
        } else if (i2 == 3) {
            com.smartcity.commonbase.widget.pagestatus.b bVar2 = this.f9584b;
            if (this.f9586d != null) {
                z = true;
            }
            view = bVar2.b(z);
        } else if (i2 == 1) {
            view = this.f9584b.d();
        } else {
            return;
        }
        view.setOnClickListener(new b(i2));
        this.f9585c.a(this.f9583a, view, this.f9584b.e());
    }

    @Deprecated
    public void c() {
        a(5);
    }

    @Deprecated
    public PageStatusHelper a(d dVar) {
        this.f9584b.a(dVar);
        return this;
    }

    public PageStatusHelper a(View view) {
        d();
        if (this.f9583a != null) {
            return this;
        }
        this.f9584b.a(view);
        this.f9583a = view;
        this.h = c.a(view);
        return this;
    }

    @Deprecated
    public void a(Activity activity) {
        this.f9583a = activity.getWindow().getDecorView();
    }

    public PageStatusHelper a(com.smartcity.commonbase.widget.pagestatus.b bVar) {
        this.f9584b = bVar;
        return this;
    }

    public com.smartcity.commonbase.widget.pagestatus.b a() {
        return this.f9584b;
    }

    public int b() {
        return this.g;
    }

    public PageStatusHelper a(int i2) {
        if (this.g == i2) {
            return this;
        }
        Log.i(o, "call refreshPageStatus  currentPageStatusValue=" + i2);
        this.g = i2;
        if (this.f9583a.getVisibility() == 8) {
            this.f9583a.setVisibility(4);
        }
        if (this.f9583a.getWidth() == 0) {
            this.f9583a.getViewTreeObserver().addOnGlobalLayoutListener(new a(i2));
        } else {
            b(i2);
        }
        return this;
    }

    public PageStatusHelper a(g gVar) {
        this.e = gVar;
        return this;
    }

    public void a(f fVar) {
        this.f9586d = fVar;
    }

    public void a(e eVar) {
        this.f = eVar;
    }
}
