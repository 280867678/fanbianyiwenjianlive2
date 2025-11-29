package com.android.p331dx.p332cf.iface;

import com.android.p331dx.util.FixedSizeList;

/* renamed from: com.android.dx.cf.iface.StdFieldList */
/* loaded from: classes.dex */
public final class StdFieldList extends FixedSizeList implements FieldList {
    public StdFieldList(int i) {
        super(i);
    }

    /* renamed from: a */
    public void m34646a(int i, Field field) {
        m33322a(i, (Object) field);
    }

    @Override // com.android.p331dx.p332cf.iface.FieldList
    public Field get(int i) {
        return (Field) m33318c(i);
    }
}
