package com.monter.scrollpiker;

import com.monter.scrollpiker.PickerView;
import java.util.List;

/* renamed from: com.monter.scrollpiker.d */
/* loaded from: classes2.dex */
public class DivisionAdapter extends PickerView.AbstractC5083a<Division> {

    /* renamed from: a */
    private List<? extends Division> f28593a;

    /* renamed from: a */
    public void m12352a(List<? extends Division> list) {
        this.f28593a = list;
        mo12367b();
    }

    @Override // com.monter.scrollpiker.PickerView.AbstractC5083a
    /* renamed from: a */
    public int mo12354a() {
        List<? extends Division> list = this.f28593a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: a */
    public Division mo12351b(int i) {
        return (Division) this.f28593a.get(i);
    }
}
