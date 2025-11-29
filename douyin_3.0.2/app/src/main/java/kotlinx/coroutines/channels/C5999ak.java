package kotlinx.coroutines.channels;

import kotlin.Metadata;

@Metadata(m3938bv = {1, 0, 3}, m3935k = 3, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.channels.ak */
/* loaded from: classes2.dex */
public final /* synthetic */ class C5999ak {

    /* renamed from: a */
    public static final /* synthetic */ int[] f32021a = new int[TickerChannels.values().length];

    static {
        f32021a[TickerChannels.FIXED_PERIOD.ordinal()] = 1;
        f32021a[TickerChannels.FIXED_DELAY.ordinal()] = 2;
    }
}
