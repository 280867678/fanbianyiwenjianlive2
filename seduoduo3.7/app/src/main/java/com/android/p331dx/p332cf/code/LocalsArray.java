package com.android.p331dx.p332cf.code;

import com.android.dex.util.ExceptionWithContext;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeBearer;
import com.android.p331dx.util.MutabilityControl;
import com.android.p331dx.util.ToHuman;

/* renamed from: com.android.dx.cf.code.LocalsArray */
/* loaded from: classes.dex */
public abstract class LocalsArray extends MutabilityControl implements ToHuman {
    public LocalsArray(boolean z) {
        super(z);
    }

    /* renamed from: a */
    public abstract LocalsArray mo34874a(LocalsArray localsArray);

    /* renamed from: a */
    public abstract LocalsArraySet mo34873a(LocalsArray localsArray, int i);

    /* renamed from: a */
    public abstract void mo34877a(int i, TypeBearer typeBearer);

    /* renamed from: a */
    public abstract void mo34875a(ExceptionWithContext exceptionWithContext);

    /* renamed from: a */
    public abstract void mo34871a(RegisterSpec registerSpec);

    /* renamed from: b */
    public abstract void mo34870b(Type type);

    public abstract TypeBearer get(int i);

    /* renamed from: q */
    public abstract LocalsArray mo34868q();

    /* renamed from: r */
    public abstract OneLocalsArray mo34867r();
}
