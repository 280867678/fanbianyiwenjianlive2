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
    public static final int f30620a = 0;

    /* renamed from: b */
    public static final int f30621b = 1;

    /* renamed from: c */
    public static final int f30622c = 2;

    /* renamed from: d */
    public static final int f30623d = 3;

    /* renamed from: e */
    public static final int f30624e = 4;

    /* renamed from: f */
    public static final int f30625f = 5;

    /* renamed from: m */
    private static final String f30626m = "PageStatusHelper";

    /* renamed from: g */
    private View f30627g;

    /* renamed from: h */
    private Builder f30628h;

    /* renamed from: i */
    private ViewStatusController f30629i;

    /* renamed from: j */
    private OnErrorClickListener f30630j;

    /* renamed from: k */
    private OnNoLoginClickListener f30631k;

    /* renamed from: l */
    private OnEmptyClickListener f30632l;

    /* renamed from: n */
    private int f30633n;

    /* renamed from: o */
    private String f30634o;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface PageStatusValue {
    }

    /* renamed from: c */
    private void m5023c() {
    }

    public PageStatusHelper(Context context) {
        this(context, new Builder(context));
    }

    public PageStatusHelper(Context context, Builder bVar) {
        this.f30633n = 5;
        m5031a(bVar);
        this.f30629i = new ViewStatusController();
    }

    @Deprecated
    /* renamed from: a */
    public PageStatusHelper m5030a(LayoutParams dVar) {
        this.f30628h.m5008a(dVar);
        return this;
    }

    /* renamed from: a */
    public PageStatusHelper m5034a(View view) {
        m5023c();
        if (this.f30627g != null) {
            return this;
        }
        this.f30628h.m5010a(view);
        this.f30627g = view;
        this.f30634o = C5713c.m4978a(view);
        return this;
    }

    @Deprecated
    /* renamed from: a */
    public void m5035a(Activity activity) {
        this.f30627g = activity.getWindow().getDecorView();
    }

    /* renamed from: a */
    public PageStatusHelper m5031a(Builder bVar) {
        this.f30628h = bVar;
        return this;
    }

    /* renamed from: a */
    public Builder m5037a() {
        return this.f30628h;
    }

    /* renamed from: a */
    public PageStatusHelper m5036a(final int i) {
        if (this.f30633n == i) {
            return this;
        }
        Log.i(f30626m, "call refreshPageStatus  currentPageStatusValue=" + i);
        this.f30633n = i;
        if (this.f30627g.getVisibility() == 8) {
            this.f30627g.setVisibility(4);
        }
        if (this.f30627g.getWidth() == 0) {
            this.f30627g.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.smartcity.commonbase.widget.pagestatus.PageStatusHelper.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                @RequiresApi(api = 16)
                public void onGlobalLayout() {
                    PageStatusHelper.this.m5025b(i);
                    PageStatusHelper.this.f30627g.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            });
        } else {
            m5025b(i);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m5025b(final int i) {
        View view;
        this.f30628h.m5006a(this.f30634o);
        if (i == 5) {
            this.f30629i.m4971a();
            return;
        }
        boolean z = false;
        if (i == 0) {
            Builder bVar = this.f30628h;
            if (this.f30630j != null) {
                z = true;
            }
            view = bVar.m5005a(z);
        } else if (i == 4) {
            view = this.f30628h.m4998c();
        } else if (i == 2) {
            view = this.f30628h.m4994d();
        } else if (i == 3) {
            Builder bVar2 = this.f30628h;
            if (this.f30630j != null) {
                z = true;
            }
            view = bVar2.m4999b(z);
        } else if (i == 1) {
            view = this.f30628h.m5004b();
        } else {
            return;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.smartcity.commonbase.widget.pagestatus.PageStatusHelper.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                int i2 = i;
                if ((i2 == 0 || i2 == 3) && PageStatusHelper.this.f30630j != null) {
                    PageStatusHelper.this.m5036a(2);
                    PageStatusHelper.this.f30630j.onErrorClick(view2);
                } else if (i == 1 && PageStatusHelper.this.f30631k != null) {
                    PageStatusHelper.this.f30631k.m4972a(view2);
                } else if (i == 4 && PageStatusHelper.this.f30632l != null) {
                    PageStatusHelper.this.f30632l.m4973a(view2);
                }
            }
        });
        this.f30629i.m4970a(this.f30627g, view, this.f30628h.m5012a());
    }

    /* renamed from: a */
    public PageStatusHelper m5027a(OnNoLoginClickListener gVar) {
        this.f30631k = gVar;
        return this;
    }

    @Deprecated
    /* renamed from: b */
    public void m5026b() {
        m5036a(5);
    }

    /* renamed from: a */
    public void m5028a(OnErrorClickListener fVar) {
        this.f30630j = fVar;
    }

    /* renamed from: a */
    public void m5029a(OnEmptyClickListener eVar) {
        this.f30632l = eVar;
    }
}
