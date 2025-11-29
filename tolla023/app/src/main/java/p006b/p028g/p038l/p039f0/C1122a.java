package p006b.p028g.p038l.p039f0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: b.g.l.f0.a */
/* loaded from: classes.dex */
public final class C1122a extends ClickableSpan {

    /* renamed from: a */
    private final int f5700a;

    /* renamed from: b */
    private final C1124c f5701b;

    /* renamed from: c */
    private final int f5702c;

    public C1122a(int i, C1124c c1124c, int i2) {
        this.f5700a = i;
        this.f5701b = c1124c;
        this.f5702c = i2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f5700a);
        this.f5701b.m22774R(this.f5702c, bundle);
    }
}
