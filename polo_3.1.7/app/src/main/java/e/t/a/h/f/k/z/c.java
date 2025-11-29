package e.t.a.h.f.k.z;

import android.graphics.Color;

/* compiled from: DefaultButtonController.java */
/* loaded from: classes2.dex */
public class c implements b {

    /* renamed from: a  reason: collision with root package name */
    public boolean f13821a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f13822b;

    @Override // e.t.a.h.f.k.z.b
    public int a(int i2) {
        Color.colorToHSV(i2, r0);
        float[] fArr = {0.0f, fArr[1] - 0.3f, fArr[2] + 0.3f};
        return Color.HSVToColor(fArr);
    }

    @Override // e.t.a.h.f.k.z.b
    public int b(int i2) {
        Color.colorToHSV(i2, r0);
        float[] fArr = {0.0f, 0.0f, fArr[2] - 0.1f};
        return Color.HSVToColor(fArr);
    }

    @Override // e.t.a.h.f.k.z.b
    public boolean b() {
        return this.f13822b;
    }

    @Override // e.t.a.h.f.k.z.b
    public boolean a() {
        return this.f13821a;
    }

    public c b(boolean z) {
        this.f13821a = z;
        return this;
    }

    public c a(boolean z) {
        this.f13822b = z;
        return this;
    }
}
