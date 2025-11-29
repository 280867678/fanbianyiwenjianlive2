package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.gf */
/* loaded from: classes.dex */
final class C3612gf extends C3613gg<FieldDescriptorType, Object> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3612gf(int i) {
        super(i, null);
    }

    @Override // com.google.android.gms.internal.measurement.C3613gg
    /* renamed from: a */
    public final void mo20303a() {
        if (!m20297b()) {
            for (int i = 0; i < m20294c(); i++) {
                Map.Entry<FieldDescriptorType, Object> b = m20296b(i);
                if (((AbstractC3543dx) b.getKey()).mo20551d()) {
                    b.setValue(Collections.unmodifiableList((List) b.getValue()));
                }
            }
            Iterator it = m20291d().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (((AbstractC3543dx) entry.getKey()).mo20551d()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.mo20303a();
    }
}
