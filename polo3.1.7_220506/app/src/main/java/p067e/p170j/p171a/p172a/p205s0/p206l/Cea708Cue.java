package p067e.p170j.p171a.p172a.p205s0.p206l;

import android.support.annotation.NonNull;
import android.text.Layout;
import p067e.p170j.p171a.p172a.p205s0.Cue;

/* renamed from: e.j.a.a.s0.l.b */
/* loaded from: classes.dex */
public final class Cea708Cue extends Cue implements Comparable<Cea708Cue> {

    /* renamed from: p */
    public final int f15794p;

    public Cea708Cue(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, boolean z, int i4, int i5) {
        super(charSequence, alignment, f, i, i2, f2, i3, f3, z, i4);
        this.f15794p = i5;
    }

    /* renamed from: a */
    public int compareTo(@NonNull Cea708Cue bVar) {
        int i = bVar.f15794p;
        int i2 = this.f15794p;
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }
}
