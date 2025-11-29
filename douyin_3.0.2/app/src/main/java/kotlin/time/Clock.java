package kotlin.time;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import org.jetbrains.annotations.NotNull;

/* compiled from: Clock.kt */
@SinceKotlin(version = "1.3")
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m3936d2 = {"Lkotlin/time/Clock;", "", "markNow", "Lkotlin/time/ClockMark;", "kotlin-stdlib"}, m3935k = 1, m3934mv = {1, 1, 15})
@ExperimentalTime
/* loaded from: classes2.dex */
public interface Clock {
    @NotNull
    ClockMark markNow();
}
