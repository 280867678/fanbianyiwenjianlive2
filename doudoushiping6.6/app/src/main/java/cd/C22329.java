package cd;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.view.LayoutInflater;
import com.cloudinject.feature.ann.Dex2C;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̖̖̗̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22329 extends ContextWrapper {

    /* renamed from: ̙̖̙̖̙̗̙  reason: not valid java name and contains not printable characters */
    private C22322 f67911;

    public C22329(C22322 r2) {
        this(r2.m72608());
        this.f67911 = r2;
    }

    public C22329(Context context) {
        super(context);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ClassLoader getClassLoader() {
        return this.f67911.m72612();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f67911.m72607();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f67911.m72613();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public String getPackageName() {
        return this.f67911.m72610();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!str.equals(CryptoBox.decrypt("C6AF466F975BB7A904AA7F170186D626"))) {
            return super.getSystemService(str);
        }
        LayoutInflater layoutInflater = (LayoutInflater) super.getSystemService(CryptoBox.decrypt("C6AF466F975BB7A904AA7F170186D626"));
        if (layoutInflater == null) {
            return null;
        }
        return layoutInflater.cloneInContext(this);
    }
}
