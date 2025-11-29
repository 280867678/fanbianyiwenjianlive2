package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.text.Editable;
import android.widget.TextView;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.b.z */
/* loaded from: classes4.dex */
public final class C7947z extends AbstractC7895bi {

    /* renamed from: a */
    private final TextView f25976a;

    /* renamed from: b */
    private final Editable f25977b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7947z(TextView textView, @AbstractC0209ag Editable editable) {
        if (textView != null) {
            this.f25976a = textView;
            this.f25977b = editable;
            return;
        }
        throw new NullPointerException("Null view");
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7895bi
    @AbstractC0208af
    /* renamed from: a */
    public TextView mo43719a() {
        return this.f25976a;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7895bi
    @AbstractC0209ag
    /* renamed from: b */
    public Editable mo43718b() {
        return this.f25977b;
    }

    public String toString() {
        return "TextViewAfterTextChangeEvent{view=" + this.f25976a + ", editable=" + ((Object) this.f25977b) + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC7895bi)) {
            return false;
        }
        AbstractC7895bi biVar = (AbstractC7895bi) obj;
        if (this.f25976a.equals(biVar.mo43719a())) {
            Editable editable = this.f25977b;
            if (editable == null) {
                if (biVar.mo43718b() == null) {
                    return true;
                }
            } else if (editable.equals(biVar.mo43718b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.f25976a.hashCode() ^ 1000003) * 1000003;
        Editable editable = this.f25977b;
        return hashCode ^ (editable == null ? 0 : editable.hashCode());
    }
}
