package com.android.p331dx.p332cf.iface;

import com.android.p331dx.util.FixedSizeList;

/* renamed from: com.android.dx.cf.iface.StdAttributeList */
/* loaded from: classes.dex */
public final class StdAttributeList extends FixedSizeList implements AttributeList {
    public StdAttributeList(int i) {
        super(i);
    }

    @Override // com.android.p331dx.p332cf.iface.AttributeList
    /* renamed from: a */
    public int mo34651a() {
        int size = size();
        int i = 2;
        for (int i2 = 0; i2 < size; i2++) {
            i += get(i2).mo34655a();
        }
        return i;
    }

    public Attribute get(int i) {
        return (Attribute) m33318c(i);
    }

    @Override // com.android.p331dx.p332cf.iface.AttributeList
    /* renamed from: a */
    public Attribute mo34648a(String str) {
        int size = size();
        for (int i = 0; i < size; i++) {
            Attribute attribute = get(i);
            if (attribute.getName().equals(str)) {
                return attribute;
            }
        }
        return null;
    }

    @Override // com.android.p331dx.p332cf.iface.AttributeList
    /* renamed from: a */
    public Attribute mo34649a(Attribute attribute) {
        Attribute attribute2;
        int size = size();
        int i = 0;
        while (i < size) {
            if (get(i) == attribute) {
                String name = attribute.getName();
                do {
                    i++;
                    if (i >= size) {
                        return null;
                    }
                    attribute2 = get(i);
                } while (!attribute2.getName().equals(name));
                return attribute2;
            }
            i++;
        }
        return null;
    }

    /* renamed from: a */
    public void m34650a(int i, Attribute attribute) {
        m33322a(i, (Object) attribute);
    }
}
