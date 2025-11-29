package com.tencent.open.p415c;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.RelativeLayout;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.c.a */
/* loaded from: classes.dex */
public class C4220a extends RelativeLayout {

    /* renamed from: a */
    private static final String f18965a = "com.tencent.open.c.a";

    /* renamed from: b */
    private Rect f18966b;

    /* renamed from: c */
    private boolean f18967c = false;

    /* renamed from: d */
    private AbstractC4221a f18968d = null;

    /* compiled from: ProGuard */
    /* renamed from: com.tencent.open.c.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC4221a {
        /* renamed from: a */
        void mo5528a();

        /* renamed from: a */
        void mo5527a(int i);
    }

    public C4220a(Context context) {
        super(context);
        this.f18966b = null;
        if (this.f18966b == null) {
            this.f18966b = new Rect();
        }
    }

    /* renamed from: a */
    public void m5529a(AbstractC4221a aVar) {
        this.f18968d = aVar;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        Activity activity = (Activity) getContext();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(this.f18966b);
        int height = (activity.getWindowManager().getDefaultDisplay().getHeight() - this.f18966b.top) - size;
        AbstractC4221a aVar = this.f18968d;
        if (!(aVar == null || size == 0)) {
            if (height > 100) {
                aVar.mo5527a((Math.abs(this.f18966b.height()) - getPaddingBottom()) - getPaddingTop());
            } else {
                aVar.mo5528a();
            }
        }
        super.onMeasure(i, i2);
    }
}
