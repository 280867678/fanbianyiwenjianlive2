package com.android.p331dx.p332cf.attrib;

import com.android.p331dx.p332cf.code.LocalVariableList;
import com.android.p331dx.util.MutabilityException;

/* renamed from: com.android.dx.cf.attrib.BaseLocalVariables */
/* loaded from: classes.dex */
public abstract class BaseLocalVariables extends BaseAttribute {

    /* renamed from: b */
    public final LocalVariableList f9292b;

    public BaseLocalVariables(String str, LocalVariableList localVariableList) {
        super(str);
        try {
            if (!localVariableList.m33275h()) {
                this.f9292b = localVariableList;
                return;
            }
            throw new MutabilityException("localVariables.isMutable()");
        } catch (NullPointerException unused) {
            throw new NullPointerException("localVariables == null");
        }
    }

    @Override // com.android.p331dx.p332cf.iface.Attribute
    /* renamed from: a */
    public final int mo34655a() {
        return (this.f9292b.size() * 10) + 8;
    }

    /* renamed from: b */
    public final LocalVariableList m35026b() {
        return this.f9292b;
    }
}
