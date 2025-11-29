package a.h.j.w;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* renamed from: b  reason: collision with root package name */
    public final int f931b;

    /* renamed from: c  reason: collision with root package name */
    public final b f932c;

    /* renamed from: d  reason: collision with root package name */
    public final int f933d;

    public a(int i, b bVar, int i2) {
        this.f931b = i;
        this.f932c = bVar;
        this.f933d = i2;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f931b);
        b bVar = this.f932c;
        bVar.f935a.performAction(this.f933d, bundle);
    }
}
