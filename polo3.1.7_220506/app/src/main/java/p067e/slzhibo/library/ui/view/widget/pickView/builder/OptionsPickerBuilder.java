package p067e.slzhibo.library.ui.view.widget.pickView.builder;

import android.content.Context;
import p067e.slzhibo.library.ui.view.widget.pickView.configure.PickerOptions;
import p067e.slzhibo.library.ui.view.widget.pickView.interfaces.OnOptionsSelectListener;
import p067e.slzhibo.library.ui.view.widget.pickView.view.OptionsPickerView;

/* renamed from: e.t.a.h.f.k.x.b.a */
/* loaded from: classes2.dex */
public class OptionsPickerBuilder {

    /* renamed from: a */
    public PickerOptions f19748a = new PickerOptions(1);

    public OptionsPickerBuilder(Context context, OnOptionsSelectListener fVar) {
        PickerOptions aVar = this.f19748a;
        aVar.f19766Q = context;
        aVar.f19776a = fVar;
    }

    /* renamed from: a */
    public OptionsPickerBuilder m1968a(String str) {
        this.f19748a.f19768S = str;
        return this;
    }

    /* renamed from: b */
    public OptionsPickerBuilder m1965b(String str) {
        this.f19748a.f19767R = str;
        return this;
    }

    /* renamed from: c */
    public OptionsPickerBuilder m1964c(int i) {
        this.f19748a.f19779b0 = i;
        return this;
    }

    /* renamed from: d */
    public OptionsPickerBuilder m1963d(int i) {
        this.f19748a.f19770U = i;
        return this;
    }

    /* renamed from: e */
    public OptionsPickerBuilder m1962e(int i) {
        this.f19748a.f19774Y = i;
        return this;
    }

    /* renamed from: f */
    public OptionsPickerBuilder m1961f(int i) {
        this.f19748a.f19772W = i;
        return this;
    }

    /* renamed from: a */
    public OptionsPickerBuilder m1969a(int i) {
        this.f19748a.f19773X = i;
        return this;
    }

    /* renamed from: b */
    public OptionsPickerBuilder m1966b(int i) {
        this.f19748a.f19771V = i;
        return this;
    }

    /* renamed from: a */
    public OptionsPickerBuilder m1967a(boolean z) {
        this.f19748a.f19793i0 = z;
        return this;
    }

    /* renamed from: a */
    public <T> OptionsPickerView<T> m1970a() {
        return new OptionsPickerView<>(this.f19748a);
    }
}
