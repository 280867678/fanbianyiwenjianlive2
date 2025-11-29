package com.google.android.exoplayer2.text.p174a;

import android.text.Layout;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.text.Cue;

/* renamed from: com.google.android.exoplayer2.text.a.b */
/* loaded from: classes.dex */
final class Cea708Cue extends Cue implements Comparable<Cea708Cue> {

    /* renamed from: y */
    public static final int f17046y = -1;

    /* renamed from: z */
    public final int f17047z;

    public Cea708Cue(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, boolean z, int i4, int i5) {
        super(charSequence, alignment, f, i, i2, f2, i3, f3, z, i4);
        this.f17047z = i5;
    }

    /* renamed from: a */
    public int compareTo(@NonNull Cea708Cue bVar) {
        int i = bVar.f17047z;
        int i2 = this.f17047z;
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }
}
