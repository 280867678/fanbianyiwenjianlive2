package com.google.android.exoplayer2.text.j;

import android.text.Layout;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.text.Cue;

/* compiled from: Cea708Cue.java */
/* loaded from: classes.dex */
final class b extends Cue implements Comparable<b> {
    public static final int N0 = -1;
    public final int M0;

    public b(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, boolean z, int i4, int i5) {
        super(charSequence, alignment, f, i, i2, f2, i3, f3, z, i4);
        this.M0 = i5;
    }

    /* renamed from: a */
    public int compareTo(@NonNull b bVar) {
        int i = bVar.M0;
        int i2 = this.M0;
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }
}
