package com.google.android.exoplayer2.p323ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.exoplayer2.p323ui.SubtitleView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p154n2.C2295b;
import p063c.p118i.p119a.p120a.p154n2.C2296c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.ui.b0 */
/* loaded from: classes.dex */
public final class C4394b0 extends View implements SubtitleView.AbstractC4386a {

    /* renamed from: a */
    private final List<C4441s0> f16910a;

    /* renamed from: b */
    private List<C2296c> f16911b;

    /* renamed from: c */
    private int f16912c;

    /* renamed from: d */
    private float f16913d;

    /* renamed from: e */
    private C2295b f16914e;

    /* renamed from: f */
    private float f16915f;

    public C4394b0(Context context) {
        this(context, null);
    }

    public C4394b0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16910a = new ArrayList();
        this.f16911b = Collections.emptyList();
        this.f16912c = 0;
        this.f16913d = 0.0533f;
        this.f16914e = C2295b.f9801a;
        this.f16915f = 0.08f;
    }

    /* renamed from: b */
    private static C2296c m19292b(C2296c c2296c) {
        C2296c.C2298b mo8583n = c2296c.mo8569a().mo8579j(-3.4028235E38f).mo8580k(Integer.MIN_VALUE).mo8583n(null);
        if (c2296c.f9813f == 0) {
            mo8583n.mo8577h(1.0f - c2296c.f9812e, 0);
        } else {
            mo8583n.mo8577h((-c2296c.f9812e) - 1.0f, 1);
        }
        int i = c2296c.f9814g;
        if (i == 0) {
            mo8583n.mo8578i(2);
        } else if (i == 2) {
            mo8583n.mo8578i(0);
        }
        return mo8583n.mo8570a();
    }

    @Override // com.google.android.exoplayer2.p323ui.SubtitleView.AbstractC4386a
    /* renamed from: a */
    public void mo15601a(List<C2296c> list, C2295b c2295b, float f, int i, float f2) {
        this.f16911b = list;
        this.f16914e = c2295b;
        this.f16913d = f;
        this.f16912c = i;
        this.f16915f = f2;
        while (this.f16910a.size() < list.size()) {
            this.f16910a.add(new C4441s0(getContext()));
        }
        invalidate();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<C2296c> list = this.f16911b;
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
        float m19418a = C4455t0.m19418a(this.f16912c, this.f16913d, height, i);
        if (m19418a <= 0.0f) {
            return;
        }
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            C2296c c2296c = list.get(i2);
            if (c2296c.f9823p != Integer.MIN_VALUE) {
                c2296c = m19292b(c2296c);
            }
            C2296c c2296c2 = c2296c;
            int i3 = paddingBottom;
            this.f16910a.get(i2).mo15664b(c2296c2, this.f16914e, m19418a, C4455t0.m19418a(c2296c2.f9821n, c2296c2.f9822o, height, i), this.f16915f, canvas, paddingLeft, paddingTop, width, i3);
            i2++;
            size = size;
            i = i;
            paddingBottom = i3;
            width = width;
        }
    }
}
