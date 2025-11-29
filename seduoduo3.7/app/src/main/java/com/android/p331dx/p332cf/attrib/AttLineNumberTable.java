package com.android.p331dx.p332cf.attrib;

import com.android.p331dx.p332cf.code.LineNumberList;
import com.android.p331dx.util.MutabilityException;

/* renamed from: com.android.dx.cf.attrib.AttLineNumberTable */
/* loaded from: classes.dex */
public final class AttLineNumberTable extends BaseAttribute {

    /* renamed from: b */
    public final LineNumberList f9285b;

    public AttLineNumberTable(LineNumberList lineNumberList) {
        super("LineNumberTable");
        try {
            if (!lineNumberList.m33275h()) {
                this.f9285b = lineNumberList;
                return;
            }
            throw new MutabilityException("lineNumbers.isMutable()");
        } catch (NullPointerException unused) {
            throw new NullPointerException("lineNumbers == null");
        }
    }

    @Override // com.android.p331dx.p332cf.iface.Attribute
    /* renamed from: a */
    public int mo34655a() {
        return (this.f9285b.size() * 4) + 8;
    }

    /* renamed from: b */
    public LineNumberList m35031b() {
        return this.f9285b;
    }
}
