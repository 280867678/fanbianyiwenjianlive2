package com.android.p331dx.p332cf.iface;

import com.android.p331dx.util.FixedSizeList;

/* renamed from: com.android.dx.cf.iface.StdMethodList */
/* loaded from: classes.dex */
public final class StdMethodList extends FixedSizeList implements MethodList {
    public StdMethodList(int i) {
        super(i);
    }

    /* renamed from: a */
    public void m34640a(int i, Method method) {
        m33322a(i, (Object) method);
    }

    @Override // com.android.p331dx.p332cf.iface.MethodList
    public Method get(int i) {
        return (Method) m33318c(i);
    }
}
