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

    /* renamed from: a */
    public static final int f34253a = 0;

    /* renamed from: b */
    public static final int f34254b = 1;

    /* renamed from: c */
    public static final int f34255c = 2;

    /* renamed from: d */
    public static final int f34256d = 3;

    /* renamed from: e */
    public static final int f34257e = 4;

    /* renamed from: f */
    public static final int f34258f = 5;

    /* renamed from: m */
    private static final String f34259m = "PageStatusHelper";

    /* renamed from: g */
    private View f34260g;

    /* renamed from: h */
    private Builder f34261h;

    /* renamed from: i */
    private ViewStatusController f34262i;

    /* renamed from: j */
    private OnErrorClickListener f34263j;

    /* renamed from: k */
    private OnNoLoginClickListener f34264k;

    /* renamed from: l */
    private OnEmptyClickListener f34265l;

    /* renamed from: n */
    private int f34266n;

    /* renamed from: o */
    private String f34267o;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface PageStatusValue {
    }

    /* renamed from: c */
    private void m4939c() {
    }

    public PageStatusHelper(Context context) {
        this(context, new Builder(context));
    }

    public PageStatusHelper(Context context, Builder bVar) {
        this.f34266n = 5;
        m4947a(bVar);
        this.f34262i = new ViewStatusController();
    }

    @Deprecated
    /* renamed from: a */
    public PageStatusHelper m4946a(LayoutParams dVar) {
        this.f34261h.m4924a(dVar);
        return this;
    }

    /* renamed from: a */
    public PageStatusHelper m4950a(View view) {
        m4939c();
        if (this.f34260g != null) {
            return this;
        }
        this.f34261h.m4926a(view);
        this.f34260g = view;
        this.f34267o = C6785c.m4894a(view);
        return this;
    }

    @Deprecated
    /* renamed from: a */
    public void m4951a(Activity activity) {
        this.f34260g = activity.getWindow().getDecorView();
    }

    /* renamed from: a */
    public PageStatusHelper m4947a(Builder bVar) {
        this.f34261h = bVar;
        return this;
    }

    /* renamed from: a */
    public Builder m4953a() {
        return this.f34261h;
    }

    /* renamed from: a */
    public PageStatusHelper m4952a(final int i) {
        if (this.f34266n == i) {
            return this;
        }
        Log.i(f34259m, "call refreshPageStatus  currentPageStatusValue=" + i);
        this.f34266n = i;
        if (this.f34260g.getVisibility() == 8) {
            this.f34260g.setVisibility(4);
        }
        if (this.f34260g.getWidth() == 0) {
            this.f34260g.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.smartcity.commonbase.widget.pagestatus.PageStatusHelper.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                @RequiresApi(api = 16)
                public void onGlobalLayout() {
                    PageStatusHelper.this.m4941b(i);
                    PageStatusHelper.this.f34260g.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            });
        } else {
            m4941b(i);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m4941b(final int i) {
        View view;
        this.f34261h.m4922a(this.f34267o);
        if (i == 5) {
            this.f34262i.m4887a();
            return;
        }
        boolean z = false;
        if (i == 0) {
            Builder bVar = this.f34261h;
            if (this.f34263j != null) {
                z = true;
            }
            view = bVar.m4921a(z);
        } else if (i == 4) {
            view = this.f34261h.m4914c();
        } else if (i == 2) {
            view = this.f34261h.m4910d();
        } else if (i == 3) {
            Builder bVar2 = this.f34261h;
            if (this.f34263j != null) {
                z = true;
            }
            view = bVar2.m4915b(z);
        } else if (i == 1) {
            view = this.f34261h.m4920b();
        } else {
            return;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.smartcity.commonbase.widget.pagestatus.PageStatusHelper.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                int i2 = i;
                if ((i2 == 0 || i2 == 3) && PageStatusHelper.this.f34263j != null) {
                    PageStatusHelper.this.m4952a(2);
                    PageStatusHelper.this.f34263j.onErrorClick(view2);
                } else if (i == 1 && PageStatusHelper.this.f34264k != null) {
                    PageStatusHelper.this.f34264k.m4888a(view2);
                } else if (i == 4 && PageStatusHelper.this.f34265l != null) {
                    PageStatusHelper.this.f34265l.m4889a(view2);
                }
            }
        });
        this.f34262i.m4886a(this.f34260g, view, this.f34261h.m4928a());
    }

    /* renamed from: a */
    public PageStatusHelper m4943a(OnNoLoginClickListener gVar) {
        this.f34264k = gVar;
        return this;
    }

    @Deprecated
    /* renamed from: b */
    public void m4942b() {
        m4952a(5);
    }

    /* renamed from: a */
    public void m4944a(OnErrorClickListener fVar) {
        this.f34263j = fVar;
    }

    /* renamed from: a */
    public void m4945a(OnEmptyClickListener eVar) {
        this.f34265l = eVar;
    }
}
