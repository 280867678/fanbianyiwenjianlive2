package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.view.View;
import com.google.android.gms.dynamic.BinderC3356f;
import com.google.android.gms.dynamic.RemoteCreator;

/* renamed from: com.google.android.gms.common.internal.ad */
/* loaded from: classes.dex */
public final class C3162ad extends RemoteCreator<AbstractC3258u> {

    /* renamed from: a */
    private static final C3162ad f21461a = new C3162ad();

    private C3162ad() {
        super("com.google.android.gms.common.ui.SignInButtonCreatorImpl");
    }

    /* renamed from: a */
    public static View m21623a(Context context, int i, int i2) throws RemoteCreator.RemoteCreatorException {
        return f21461a.m21621b(context, i, i2);
    }

    /* renamed from: b */
    private final View m21621b(Context context, int i, int i2) throws RemoteCreator.RemoteCreatorException {
        try {
            SignInButtonConfig signInButtonConfig = new SignInButtonConfig(i, i2, null);
            return (View) BinderC3356f.m20923a(m20960a(context).mo21276a(BinderC3356f.m20922a(context), signInButtonConfig));
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder(64);
            sb.append("Could not get button with size ");
            sb.append(i);
            sb.append(" and color ");
            sb.append(i2);
            throw new RemoteCreator.RemoteCreatorException(sb.toString(), e);
        }
    }

    /* renamed from: a */
    public final AbstractC3258u mo20959b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ISignInButtonCreator");
        if (queryLocalInterface instanceof AbstractC3258u) {
            return (AbstractC3258u) queryLocalInterface;
        }
        return new C3173ao(iBinder);
    }
}
