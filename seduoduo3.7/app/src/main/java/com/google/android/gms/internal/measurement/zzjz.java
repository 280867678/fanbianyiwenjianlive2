package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjz extends zzka<FieldDescriptorType, Object> {
    public zzjz(int i) {
        super(i, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzka
    /* renamed from: a */
    public final void mo23289a() {
        if (!m23283b()) {
            for (int i = 0; i < m23280c(); i++) {
                Map.Entry<FieldDescriptorType, Object> b = m23282b(i);
                if (((zzhq) b.getKey()).mo23551n()) {
                    b.setValue(Collections.unmodifiableList((List) b.getValue()));
                }
            }
            Iterator it = m23277d().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (((zzhq) entry.getKey()).mo23551n()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.mo23289a();
    }
}
