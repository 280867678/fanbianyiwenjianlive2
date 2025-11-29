package p067e.slzhibo.library.ui.view.widget.progress;

import android.graphics.Color;

/* renamed from: e.t.a.h.f.k.z.c */
/* loaded from: classes2.dex */
public class DefaultButtonController implements ButtonController {

    /* renamed from: a */
    public boolean f20022a;

    /* renamed from: b */
    public boolean f20023b;

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p431z.ButtonController
    /* renamed from: a */
    public int mo1639a(int i) {
        Color.colorToHSV(i, r0);
        float[] fArr = {0.0f, fArr[1] - 0.3f, fArr[2] + 0.3f};
        return Color.HSVToColor(fArr);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p431z.ButtonController
    /* renamed from: b */
    public int mo1636b(int i) {
        Color.colorToHSV(i, r0);
        float[] fArr = {0.0f, 0.0f, fArr[2] - 0.1f};
        return Color.HSVToColor(fArr);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p431z.ButtonController
    /* renamed from: b */
    public boolean mo1637b() {
        return this.f20023b;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p431z.ButtonController
    /* renamed from: a */
    public boolean mo1640a() {
        return this.f20022a;
    }

    /* renamed from: b */
    public DefaultButtonController m1635b(boolean z) {
        this.f20022a = z;
        return this;
    }

    /* renamed from: a */
    public DefaultButtonController m1638a(boolean z) {
        this.f20023b = z;
        return this;
    }
}
