package com.shizhefei.view.indicator.p399a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.shizhefei.view.indicator.p399a.ScrollBar;

/* renamed from: com.shizhefei.view.indicator.a.a */
/* loaded from: classes.dex */
public class LayoutBar implements ScrollBar {

    /* renamed from: a */
    protected Context f17866a;

    /* renamed from: b */
    protected int f17867b;

    /* renamed from: c */
    protected View f17868c;

    /* renamed from: d */
    protected int f17869d;

    /* renamed from: e */
    protected int f17870e;

    /* renamed from: f */
    protected ScrollBar.EnumC3802a f17871f;

    /* renamed from: g */
    private ViewGroup.LayoutParams f17872g;

    @Override // com.shizhefei.view.indicator.p399a.ScrollBar
    /* renamed from: a */
    public void mo6436a(int i, float f, int i2) {
    }

    public LayoutBar(Context context, int i) {
        this(context, i, ScrollBar.EnumC3802a.BOTTOM);
    }

    public LayoutBar(Context context, int i, ScrollBar.EnumC3802a aVar) {
        this.f17866a = context;
        this.f17867b = i;
        this.f17868c = LayoutInflater.from(context).inflate(i, (ViewGroup) new LinearLayout(context), false);
        this.f17872g = this.f17868c.getLayoutParams();
        this.f17869d = this.f17868c.getLayoutParams().height;
        this.f17870e = this.f17868c.getLayoutParams().width;
        this.f17871f = aVar;
    }

    @Override // com.shizhefei.view.indicator.p399a.ScrollBar
    /* renamed from: a */
    public int mo6437a(int i) {
        int i2 = this.f17869d;
        if (i2 > 0) {
            return i2;
        }
        this.f17872g.height = i;
        return i;
    }

    @Override // com.shizhefei.view.indicator.p399a.ScrollBar
    /* renamed from: b */
    public int mo6434b(int i) {
        int i2 = this.f17870e;
        if (i2 > 0) {
            return i2;
        }
        this.f17872g.width = i;
        return i;
    }

    @Override // com.shizhefei.view.indicator.p399a.ScrollBar
    /* renamed from: a */
    public View mo6438a() {
        return this.f17868c;
    }

    @Override // com.shizhefei.view.indicator.p399a.ScrollBar
    /* renamed from: b */
    public ScrollBar.EnumC3802a mo6435b() {
        return this.f17871f;
    }
}
