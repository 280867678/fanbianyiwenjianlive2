package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.view.KeyEvent;
import android.widget.TextView;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.b.ab */
/* loaded from: classes4.dex */
public final class C7821ab extends AbstractC7901bm {

    /* renamed from: a */
    private final TextView f25813a;

    /* renamed from: b */
    private final int f25814b;

    /* renamed from: c */
    private final KeyEvent f25815c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7821ab(TextView textView, int i, @AbstractC0209ag KeyEvent keyEvent) {
        if (textView != null) {
            this.f25813a = textView;
            this.f25814b = i;
            this.f25815c = keyEvent;
            return;
        }
        throw new NullPointerException("Null view");
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7901bm
    @AbstractC0208af
    /* renamed from: a */
    public TextView mo43766a() {
        return this.f25813a;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7901bm
    /* renamed from: b */
    public int mo43764b() {
        return this.f25814b;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7901bm
    @AbstractC0209ag
    /* renamed from: c */
    public KeyEvent mo43763c() {
        return this.f25815c;
    }

    public String toString() {
        return "TextViewEditorActionEvent{view=" + this.f25813a + ", actionId=" + this.f25814b + ", keyEvent=" + this.f25815c + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC7901bm)) {
            return false;
        }
        AbstractC7901bm bmVar = (AbstractC7901bm) obj;
        if (this.f25813a.equals(bmVar.mo43766a()) && this.f25814b == bmVar.mo43764b()) {
            KeyEvent keyEvent = this.f25815c;
            if (keyEvent == null) {
                if (bmVar.mo43763c() == null) {
                    return true;
                }
            } else if (keyEvent.equals(bmVar.mo43763c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((this.f25813a.hashCode() ^ 1000003) * 1000003) ^ this.f25814b) * 1000003;
        KeyEvent keyEvent = this.f25815c;
        return hashCode ^ (keyEvent == null ? 0 : keyEvent.hashCode());
    }
}
