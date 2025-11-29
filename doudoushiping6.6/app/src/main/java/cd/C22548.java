package cd;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;

/* renamed from: cd.̖̙̖̖̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C22548 {
    private final Context mContext;
    private final LayoutInflater mInflater;

    /* renamed from: ̙̙̙̖̙̖̖  reason: not valid java name and contains not printable characters */
    private LayoutInflater f68386;

    public C22548(@AbstractC22905 Context context) {
        this.mContext = context;
        this.mInflater = LayoutInflater.from(context);
    }

    public void setDropDownViewTheme(@AbstractC22926 Resources.Theme theme) {
        if (theme == null) {
            this.f68386 = null;
        } else if (theme == this.mContext.getTheme()) {
            this.f68386 = this.mInflater;
        } else {
            this.f68386 = LayoutInflater.from(new C22854(this.mContext, theme));
        }
    }

    @AbstractC22926
    public Resources.Theme getDropDownViewTheme() {
        LayoutInflater layoutInflater = this.f68386;
        if (layoutInflater == null) {
            return null;
        }
        return layoutInflater.getContext().getTheme();
    }

    @AbstractC22905
    /* renamed from: ̗̖̗̖̙̙  reason: not valid java name and contains not printable characters */
    public LayoutInflater m72922() {
        LayoutInflater layoutInflater = this.f68386;
        return layoutInflater != null ? layoutInflater : this.mInflater;
    }
}
