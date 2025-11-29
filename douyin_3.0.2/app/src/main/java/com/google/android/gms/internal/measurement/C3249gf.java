package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.gf */
/* loaded from: classes.dex */
final class C3249gf extends C3250gg<FieldDescriptorType, Object> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3249gf(int i) {
        super(i, null);
    }

    @Override // com.google.android.gms.internal.measurement.C3250gg
    /* renamed from: a */
    public final void mo17718a() {
        if (!m17712b()) {
            for (int i = 0; i < m17709c(); i++) {
                Map.Entry<FieldDescriptorType, Object> b = m17711b(i);
                if (((AbstractC3180dx) b.getKey()).mo17966d()) {
                    b.setValue(Collections.unmodifiableList((List) b.getValue()));
                }
            }
            Iterator it = m17706d().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (((AbstractC3180dx) entry.getKey()).mo17966d()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.mo17718a();
    }
}
