package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.widget.SearchView;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.b.v */
/* loaded from: classes4.dex */
public final class C7943v extends AbstractC7886bb {

    /* renamed from: a */
    private final SearchView f25968a;

    /* renamed from: b */
    private final CharSequence f25969b;

    /* renamed from: c */
    private final boolean f25970c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7943v(SearchView searchView, CharSequence charSequence, boolean z) {
        if (searchView != null) {
            this.f25968a = searchView;
            if (charSequence != null) {
                this.f25969b = charSequence;
                this.f25970c = z;
                return;
            }
            throw new NullPointerException("Null queryText");
        }
        throw new NullPointerException("Null view");
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7886bb
    @AbstractC0208af
    /* renamed from: a */
    public SearchView mo43725a() {
        return this.f25968a;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7886bb
    @AbstractC0208af
    /* renamed from: b */
    public CharSequence mo43724b() {
        return this.f25969b;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7886bb
    /* renamed from: c */
    public boolean mo43723c() {
        return this.f25970c;
    }

    public String toString() {
        return "SearchViewQueryTextEvent{view=" + this.f25968a + ", queryText=" + ((Object) this.f25969b) + ", isSubmitted=" + this.f25970c + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC7886bb)) {
            return false;
        }
        AbstractC7886bb bbVar = (AbstractC7886bb) obj;
        return this.f25968a.equals(bbVar.mo43725a()) && this.f25969b.equals(bbVar.mo43724b()) && this.f25970c == bbVar.mo43723c();
    }

    public int hashCode() {
        return ((((this.f25968a.hashCode() ^ 1000003) * 1000003) ^ this.f25969b.hashCode()) * 1000003) ^ (this.f25970c ? 1231 : 1237);
    }
}
