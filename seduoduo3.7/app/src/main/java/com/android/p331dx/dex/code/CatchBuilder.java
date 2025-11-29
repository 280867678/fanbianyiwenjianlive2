package com.android.p331dx.dex.code;

import com.android.p331dx.rop.type.Type;
import java.util.HashSet;

/* renamed from: com.android.dx.dex.code.CatchBuilder */
/* loaded from: classes.dex */
public interface CatchBuilder {
    /* renamed from: a */
    HashSet<Type> mo34383a();

    /* renamed from: b */
    boolean mo34378b();

    CatchTable build();
}
