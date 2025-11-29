package com.google.android.exoplayer2.p322ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.exoplayer2.p322ui.SubtitleView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p154n2.C2313b;
import p063c.p118i.p119a.p120a.p154n2.C2314c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.ui.b0 */
/* loaded from: classes.dex */
public final class C4416b0 extends View implements SubtitleView.AbstractC4408a {

    /* renamed from: a */
    private final List<C4463s0> f16923a;

    /* renamed from: b */
    private List<C2314c> f16924b;

    /* renamed from: c */
    private int f16925c;

    /* renamed from: d */
    private float f16926d;

    /* renamed from: e */
    private C2313b f16927e;

    /* renamed from: f */
    private float f16928f;

    public C4416b0(Context context) {
        this(context, null);
    }

    public C4416b0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16923a = new ArrayList();
        this.f16924b = Collections.emptyList();
        this.f16925c = 0;
        this.f16926d = 0.0533f;
        this.f16927e = C2313b.f9807a;
        this.f16928f = 0.08f;
    }

    /* renamed from: b */
    private static C2314c m11374b(C2314c c2314c) {
        C2314c.C2316b m18128n = c2314c.m18142a().m18132j(-3.4028235E38f).m18131k(Integer.MIN_VALUE).m18128n(null);
        if (c2314c.f9819f == 0) {
            m18128n.m18134h(1.0f - c2314c.f9818e, 0);
        } else {
            m18128n.m18134h((-c2314c.f9818e) - 1.0f, 1);
        }
        int i = c2314c.f9820g;
        if (i == 0) {
            m18128n.m18133i(2);
        } else if (i == 2) {
            m18128n.m18133i(0);
        }
        return m18128n.m18141a();
    }

    @Override // com.google.android.exoplayer2.p322ui.SubtitleView.AbstractC4408a
    /* renamed from: a */
    public void mo11249a(List<C2314c> list, C2313b c2313b, float f, int i, float f2) {
        this.f16924b = list;
        this.f16927e = c2313b;
        this.f16926d = f;
        this.f16925c = i;
        this.f16928f = f2;
        while (this.f16923a.size() < list.size()) {
            this.f16923a.add(new C4463s0(getContext()));
        }
        invalidate();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<C2314c> list = this.f16924b;
        if (list.isEmpty()) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i = paddingBottom - paddingTop;
        float m11256a = C4477t0.m11256a(this.f16925c, this.f16926d, height, i);
        if (m11256a <= 0.0f) {
            return;
        }
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            C2314c c2314c = list.get(i2);
            if (c2314c.f9829p != Integer.MIN_VALUE) {
                c2314c = m11374b(c2314c);
            }
            C2314c c2314c2 = c2314c;
            int i3 = paddingBottom;
            this.f16923a.get(i2).m11294b(c2314c2, this.f16927e, m11256a, C4477t0.m11256a(c2314c2.f9827n, c2314c2.f9828o, height, i), this.f16928f, canvas, paddingLeft, paddingTop, width, i3);
            i2++;
            size = size;
            i = i;
            paddingBottom = i3;
            width = width;
        }
    }
}
