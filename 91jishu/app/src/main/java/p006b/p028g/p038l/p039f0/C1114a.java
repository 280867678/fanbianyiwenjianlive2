package p006b.p028g.p038l.p039f0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: b.g.l.f0.a */
/* loaded from: classes.dex */
public final class C1114a extends ClickableSpan {

    /* renamed from: a */
    private final int f5715a;

    /* renamed from: b */
    private final C1116c f5716b;

    /* renamed from: c */
    private final int f5717c;

    public C1114a(int i, C1116c c1116c, int i2) {
        this.f5715a = i;
        this.f5716b = c1116c;
        this.f5717c = i2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f5715a);
        this.f5716b.m21729R(this.f5717c, bundle);
    }
}
