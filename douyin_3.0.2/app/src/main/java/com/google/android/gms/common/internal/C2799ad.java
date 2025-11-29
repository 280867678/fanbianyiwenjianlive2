package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.view.View;
import com.google.android.gms.dynamic.BinderC2993f;
import com.google.android.gms.dynamic.RemoteCreator;

/* renamed from: com.google.android.gms.common.internal.ad */
/* loaded from: classes.dex */
public final class C2799ad extends RemoteCreator<AbstractC2895u> {

    /* renamed from: a */
    private static final C2799ad f19435a = new C2799ad();

    private C2799ad() {
        super("com.google.android.gms.common.ui.SignInButtonCreatorImpl");
    }

    /* renamed from: a */
    public static View m19038a(Context context, int i, int i2) throws RemoteCreator.RemoteCreatorException {
        return f19435a.m19036b(context, i, i2);
    }

    /* renamed from: b */
    private final View m19036b(Context context, int i, int i2) throws RemoteCreator.RemoteCreatorException {
        try {
            SignInButtonConfig signInButtonConfig = new SignInButtonConfig(i, i2, null);
            return (View) BinderC2993f.m18338a(m18375a(context).mo18691a(BinderC2993f.m18337a(context), signInButtonConfig));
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
    public final AbstractC2895u mo18374b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ISignInButtonCreator");
        if (queryLocalInterface instanceof AbstractC2895u) {
            return (AbstractC2895u) queryLocalInterface;
        }
        return new C2810ao(iBinder);
    }
}
