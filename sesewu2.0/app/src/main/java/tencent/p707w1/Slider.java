package tencent.p707w1;

import android.graphics.Path;
import tencent.p583s1.outline;

/* renamed from: tencent.w1.h */
/* loaded from: classes.dex */
public abstract class Slider {

    /* renamed from: a */
    public int f23183a;

    /* renamed from: b */
    public int f23184b;

    /* renamed from: c */
    public int f23185c;

    /* renamed from: d */
    public int f23186d;

    /* renamed from: e */
    public int f23187e;

    /* renamed from: a */
    public abstract Path mo1934a(TxtChar iVar, Path path);

    /* renamed from: b */
    public abstract float mo1933b(float f);

    /* renamed from: c */
    public abstract float mo1932c(float f);

    public String toString() {
        StringBuilder T = outline.m3646T("Slider{ShowBellow=");
        T.append(Boolean.TRUE);
        T.append(", Left=");
        T.append(this.f23183a);
        T.append(", Right=");
        T.append(this.f23184b);
        T.append(", Top=");
        T.append(this.f23185c);
        T.append(", Bottom=");
        return outline.m3658H(T, this.f23186d, '}');
    }
}
