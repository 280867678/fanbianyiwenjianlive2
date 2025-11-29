package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.widget.TextView;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.b.ac */
/* loaded from: classes4.dex */
public final class C7822ac extends AbstractC7906bp {

    /* renamed from: a */
    private final TextView f25816a;

    /* renamed from: b */
    private final CharSequence f25817b;

    /* renamed from: c */
    private final int f25818c;

    /* renamed from: d */
    private final int f25819d;

    /* renamed from: e */
    private final int f25820e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7822ac(TextView textView, CharSequence charSequence, int i, int i2, int i3) {
        if (textView != null) {
            this.f25816a = textView;
            if (charSequence != null) {
                this.f25817b = charSequence;
                this.f25818c = i;
                this.f25819d = i2;
                this.f25820e = i3;
                return;
            }
            throw new NullPointerException("Null text");
        }
        throw new NullPointerException("Null view");
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7906bp
    @AbstractC0208af
    /* renamed from: a */
    public TextView mo43762a() {
        return this.f25816a;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7906bp
    @AbstractC0208af
    /* renamed from: b */
    public CharSequence mo43760b() {
        return this.f25817b;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7906bp
    /* renamed from: c */
    public int mo43759c() {
        return this.f25818c;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7906bp
    /* renamed from: d */
    public int mo43758d() {
        return this.f25819d;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7906bp
    /* renamed from: e */
    public int mo43757e() {
        return this.f25820e;
    }

    public String toString() {
        return "TextViewTextChangeEvent{view=" + this.f25816a + ", text=" + ((Object) this.f25817b) + ", start=" + this.f25818c + ", before=" + this.f25819d + ", count=" + this.f25820e + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC7906bp)) {
            return false;
        }
        AbstractC7906bp bpVar = (AbstractC7906bp) obj;
        return this.f25816a.equals(bpVar.mo43762a()) && this.f25817b.equals(bpVar.mo43760b()) && this.f25818c == bpVar.mo43759c() && this.f25819d == bpVar.mo43758d() && this.f25820e == bpVar.mo43757e();
    }

    public int hashCode() {
        return ((((((((this.f25816a.hashCode() ^ 1000003) * 1000003) ^ this.f25817b.hashCode()) * 1000003) ^ this.f25818c) * 1000003) ^ this.f25819d) * 1000003) ^ this.f25820e;
    }
}
