package com.jakewharton.rxbinding2.p261b;

import android.support.annotation.AbstractC0208af;
import android.widget.RatingBar;
import com.alipay.sdk.util.C2794j;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.jakewharton.rxbinding2.b.u */
/* loaded from: classes4.dex */
public final class C7942u extends AbstractC7831ah {

    /* renamed from: a */
    private final RatingBar f25965a;

    /* renamed from: b */
    private final float f25966b;

    /* renamed from: c */
    private final boolean f25967c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7942u(RatingBar ratingBar, float f, boolean z) {
        if (ratingBar != null) {
            this.f25965a = ratingBar;
            this.f25966b = f;
            this.f25967c = z;
            return;
        }
        throw new NullPointerException("Null view");
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7831ah
    @AbstractC0208af
    /* renamed from: a */
    public RatingBar mo43728a() {
        return this.f25965a;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7831ah
    /* renamed from: b */
    public float mo43727b() {
        return this.f25966b;
    }

    @Override // com.jakewharton.rxbinding2.p261b.AbstractC7831ah
    /* renamed from: c */
    public boolean mo43726c() {
        return this.f25967c;
    }

    public String toString() {
        return "RatingBarChangeEvent{view=" + this.f25965a + ", rating=" + this.f25966b + ", fromUser=" + this.f25967c + C2794j.f5766d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC7831ah)) {
            return false;
        }
        AbstractC7831ah ahVar = (AbstractC7831ah) obj;
        return this.f25965a.equals(ahVar.mo43728a()) && Float.floatToIntBits(this.f25966b) == Float.floatToIntBits(ahVar.mo43727b()) && this.f25967c == ahVar.mo43726c();
    }

    public int hashCode() {
        return ((((this.f25965a.hashCode() ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f25966b)) * 1000003) ^ (this.f25967c ? 1231 : 1237);
    }
}
