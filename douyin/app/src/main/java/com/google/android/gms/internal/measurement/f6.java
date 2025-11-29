package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class f6 extends g6<FieldDescriptorType, Object> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public f6(int i) {
        super(i, null);
    }

    @Override // com.google.android.gms.internal.measurement.g6
    public final void a() {
        if (!b()) {
            for (int i = 0; i < c(); i++) {
                Map.Entry<FieldDescriptorType, Object> a2 = a(i);
                if (((x3) a2.getKey()).d()) {
                    a2.setValue(Collections.unmodifiableList((List) a2.getValue()));
                }
            }
            Iterator it = d().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (((x3) entry.getKey()).d()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.a();
    }
}
