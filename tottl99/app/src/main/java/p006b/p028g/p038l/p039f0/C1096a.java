package p006b.p028g.p038l.p039f0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: b.g.l.f0.a */
/* loaded from: classes.dex */
public final class C1096a extends ClickableSpan {

    /* renamed from: a */
    private final int f5709a;

    /* renamed from: b */
    private final C1098c f5710b;

    /* renamed from: c */
    private final int f5711c;

    public C1096a(int i, C1098c c1098c, int i2) {
        this.f5709a = i;
        this.f5710b = c1098c;
        this.f5711c = i2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f5709a);
        this.f5710b.mo6006R(this.f5711c, bundle);
    }
}
