package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.widget.TextView;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.b.aa */
/* loaded from: classes4.dex */
public final class C7820aa extends AbstractC7898bk {

    /* renamed from: a */
    private final TextView f25808a;

    /* renamed from: b */
    private final CharSequence f25809b;

    /* renamed from: c */
    private final int f25810c;

    /* renamed from: d */
    private final int f25811d;

    /* renamed from: e */
    private final int f25812e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7820aa(TextView textView, CharSequence charSequence, int i, int i2, int i3) {
        if (textView != null) {
            this.f25808a = textView;
            if (charSequence != null) {
                this.f25809b = charSequence;
                this.f25810c = i;
                this.f25811d = i2;
                this.f25812e = i3;
                return;
            }
            throw new NullPointerException("Null text");
        }
        throw new NullPointerException("Null view");
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7898bk
    @AbstractC0208af
    /* renamed from: a */
    public TextView mo43773a() {
        return this.f25808a;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7898bk
    @AbstractC0208af
    /* renamed from: b */
    public CharSequence mo43771b() {
        return this.f25809b;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7898bk
    /* renamed from: c */
    public int mo43770c() {
        return this.f25810c;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7898bk
    /* renamed from: d */
    public int mo43769d() {
        return this.f25811d;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7898bk
    /* renamed from: e */
    public int mo43768e() {
        return this.f25812e;
    }

    public String toString() {
        return "TextViewBeforeTextChangeEvent{view=" + this.f25808a + ", text=" + ((Object) this.f25809b) + ", start=" + this.f25810c + ", count=" + this.f25811d + ", after=" + this.f25812e + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC7898bk)) {
            return false;
        }
        AbstractC7898bk bkVar = (AbstractC7898bk) obj;
        return this.f25808a.equals(bkVar.mo43773a()) && this.f25809b.equals(bkVar.mo43771b()) && this.f25810c == bkVar.mo43770c() && this.f25811d == bkVar.mo43769d() && this.f25812e == bkVar.mo43768e();
    }

    public int hashCode() {
        return ((((((((this.f25808a.hashCode() ^ 1000003) * 1000003) ^ this.f25809b.hashCode()) * 1000003) ^ this.f25810c) * 1000003) ^ this.f25811d) * 1000003) ^ this.f25812e;
    }
}
