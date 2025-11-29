package com.monter.scrollpiker;

import com.monter.scrollpiker.PickerView;
import java.util.List;

/* renamed from: com.monter.scrollpiker.d */
/* loaded from: classes2.dex */
public class DivisionAdapter extends PickerView.AbstractC4694a<Division> {

    /* renamed from: a */
    private List<? extends Division> f26397a;

    /* renamed from: a */
    public void m9942a(List<? extends Division> list) {
        this.f26397a = list;
        mo9957b();
    }

    @Override // com.monter.scrollpiker.PickerView.AbstractC4694a
    /* renamed from: a */
    public int mo9944a() {
        List<? extends Division> list = this.f26397a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: a */
    public Division mo9941b(int i) {
        return (Division) this.f26397a.get(i);
    }
}
