package com.google.android.exoplayer2.text.cea;

import com.google.android.exoplayer2.text.cea.Cea708Decoder;
import java.util.Comparator;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.text.cea.-$$Lambda$Cea708Decoder$dczT9scwCJpSZSpuDkJhAr4tdyI  reason: invalid class name */
/* loaded from: classes7.dex */
public final /* synthetic */ class $$Lambda$Cea708Decoder$dczT9scwCJpSZSpuDkJhAr4tdyI implements Comparator {
    public static final /* synthetic */ $$Lambda$Cea708Decoder$dczT9scwCJpSZSpuDkJhAr4tdyI INSTANCE = new $$Lambda$Cea708Decoder$dczT9scwCJpSZSpuDkJhAr4tdyI();

    private /* synthetic */ $$Lambda$Cea708Decoder$dczT9scwCJpSZSpuDkJhAr4tdyI() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int compare;
        compare = Integer.compare(((Cea708Decoder.Cea708CueInfo) obj).priority, ((Cea708Decoder.Cea708CueInfo) obj2).priority);
        return compare;
    }
}
