package kotlin.time;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SinceKotlin(version = "1.3")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0012\b@\u0018\u0000 s2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001sB\u0014\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u001e\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u0003H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b+\u0010,J\u001e\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\tH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b+\u0010-J\u001b\u0010)\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b.\u0010,J\u0013\u0010/\u001a\u0002002\b\u0010&\u001a\u0004\u0018\u000101HÖ\u0003J\t\u00102\u001a\u00020\tHÖ\u0001J\r\u00103\u001a\u000200¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u000200¢\u0006\u0004\b7\u00105J\r\u00108\u001a\u000200¢\u0006\u0004\b9\u00105J\r\u0010:\u001a\u000200¢\u0006\u0004\b;\u00105J\u001b\u0010<\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b=\u0010,J\u001b\u0010>\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b?\u0010,J\u0017\u0010@\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¢\u0006\u0004\bA\u0010(J\u001e\u0010B\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u0003H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bC\u0010,J\u001e\u0010B\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\tH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bC\u0010-J\u0001\u0010D\u001a\u0002HE\"\u0004\b\u0000\u0010E2u\u0010F\u001aq\u0012\u0013\u0012\u00110\t¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(J\u0012\u0013\u0012\u00110\t¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(K\u0012\u0013\u0012\u00110\t¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(L\u0012\u0013\u0012\u00110\t¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(M\u0012\u0013\u0012\u00110\t¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(N\u0012\u0004\u0012\u0002HE0GH\bø\u0001\u0002\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\bO\u0010PJ\u0001\u0010D\u001a\u0002HE\"\u0004\b\u0000\u0010E2`\u0010F\u001a\\\u0012\u0013\u0012\u00110\t¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(K\u0012\u0013\u0012\u00110\t¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(L\u0012\u0013\u0012\u00110\t¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(M\u0012\u0013\u0012\u00110\t¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(N\u0012\u0004\u0012\u0002HE0QH\bø\u0001\u0002\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\bO\u0010RJs\u0010D\u001a\u0002HE\"\u0004\b\u0000\u0010E2K\u0010F\u001aG\u0012\u0013\u0012\u00110\t¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(L\u0012\u0013\u0012\u00110\t¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(M\u0012\u0013\u0012\u00110\t¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(N\u0012\u0004\u0012\u0002HE0SH\bø\u0001\u0002\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\bO\u0010TJ^\u0010D\u001a\u0002HE\"\u0004\b\u0000\u0010E26\u0010F\u001a2\u0012\u0013\u0012\u00110V¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(M\u0012\u0013\u0012\u00110\t¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(N\u0012\u0004\u0012\u0002HE0UH\bø\u0001\u0002\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\bO\u0010WJ\u0019\u0010X\u001a\u00020\u00032\n\u0010Y\u001a\u00060Zj\u0002`[¢\u0006\u0004\b\\\u0010]J\u0019\u0010^\u001a\u00020\t2\n\u0010Y\u001a\u00060Zj\u0002`[¢\u0006\u0004\b_\u0010`J\r\u0010a\u001a\u00020b¢\u0006\u0004\bc\u0010dJ\u0019\u0010e\u001a\u00020V2\n\u0010Y\u001a\u00060Zj\u0002`[¢\u0006\u0004\bf\u0010gJ\r\u0010h\u001a\u00020V¢\u0006\u0004\bi\u0010jJ\r\u0010k\u001a\u00020V¢\u0006\u0004\bl\u0010jJ\u000f\u0010m\u001a\u00020bH\u0016¢\u0006\u0004\bn\u0010dJ#\u0010m\u001a\u00020b2\n\u0010Y\u001a\u00060Zj\u0002`[2\b\b\u0002\u0010o\u001a\u00020\t¢\u0006\u0004\bn\u0010pJ\u0016\u0010q\u001a\u00020\u0000H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\br\u0010\u0005R\u0017\u0010\u0006\u001a\u00020\u00008Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u001a\u0010\b\u001a\u00020\t8@X\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005R\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005R\u0011\u0010\u0012\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0005R\u0011\u0010\u0014\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0005R\u0011\u0010\u0016\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0005R\u0011\u0010\u0018\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0005R\u0011\u0010\u001a\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0005R\u001a\u0010\u001c\u001a\u00020\t8@X\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u000b\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u001f\u001a\u00020\t8@X\u0004¢\u0006\f\u0012\u0004\b \u0010\u000b\u001a\u0004\b!\u0010\rR\u001a\u0010\"\u001a\u00020\t8@X\u0004¢\u0006\f\u0012\u0004\b#\u0010\u000b\u001a\u0004\b$\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000ø\u0001\u0000\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b20\u0001¨\u0006t"}, d2 = {"Lkotlin/time/Duration;", "", "value", "", "constructor-impl", "(D)D", "absoluteValue", "getAbsoluteValue-UwyO8pc", "hoursComponent", "", "getHoursComponent$annotations", "()V", "getHoursComponent-impl", "(D)I", "inDays", "getInDays-impl", "inHours", "getInHours-impl", "inMicroseconds", "getInMicroseconds-impl", "inMilliseconds", "getInMilliseconds-impl", "inMinutes", "getInMinutes-impl", "inNanoseconds", "getInNanoseconds-impl", "inSeconds", "getInSeconds-impl", "minutesComponent", "getMinutesComponent$annotations", "getMinutesComponent-impl", "nanosecondsComponent", "getNanosecondsComponent$annotations", "getNanosecondsComponent-impl", "secondsComponent", "getSecondsComponent$annotations", "getSecondsComponent-impl", "compareTo", "other", "compareTo-LRDsOJo", "(DD)I", "div", "scale", "div-UwyO8pc", "(DD)D", "(DI)D", "div-LRDsOJo", "equals", "", "", "hashCode", "isFinite", "isFinite-impl", "(D)Z", "isInfinite", "isInfinite-impl", "isNegative", "isNegative-impl", "isPositive", "isPositive-impl", "minus", "minus-LRDsOJo", "plus", "plus-LRDsOJo", "precision", "precision-impl", "times", "times-UwyO8pc", "toComponents", "T", "action", "Lkotlin/Function5;", "Lkotlin/ParameterName;", "name", "days", "hours", "minutes", "seconds", "nanoseconds", "toComponents-impl", "(DLkotlin/jvm/functions/Function5;)Ljava/lang/Object;", "Lkotlin/Function4;", "(DLkotlin/jvm/functions/Function4;)Ljava/lang/Object;", "Lkotlin/Function3;", "(DLkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "Lkotlin/Function2;", "", "(DLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "toDouble", "unit", "Ljava/util/concurrent/TimeUnit;", "Lkotlin/time/DurationUnit;", "toDouble-impl", "(DLjava/util/concurrent/TimeUnit;)D", "toInt", "toInt-impl", "(DLjava/util/concurrent/TimeUnit;)I", "toIsoString", "", "toIsoString-impl", "(D)Ljava/lang/String;", "toLong", "toLong-impl", "(DLjava/util/concurrent/TimeUnit;)J", "toLongMilliseconds", "toLongMilliseconds-impl", "(D)J", "toLongNanoseconds", "toLongNanoseconds-impl", "toString", "toString-impl", "decimals", "(DLjava/util/concurrent/TimeUnit;I)Ljava/lang/String;", "unaryMinus", "unaryMinus-UwyO8pc", "Companion", "kotlin-stdlib"}, k = 1, mv = {1, 4, 0})
@ExperimentalTime
public final class Duration implements Comparable<Duration> {
    public static final Companion Companion = new Companion();
    private static final double INFINITE = constructor-impl(Double.POSITIVE_INFINITY);
    private static final double ZERO = constructor-impl(0.0d);
    private final double value;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\r\u001a\u00060\u000ej\u0002`\u000f2\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000fR\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006\u0002\b\n\u0002\b\u0019\n\u0002\b!¨\u0006\u0011"}, d2 = {"Lkotlin/time/Duration$Companion;", "", "()V", "INFINITE", "Lkotlin/time/Duration;", "getINFINITE-UwyO8pc", "()D", "D", "ZERO", "getZERO-UwyO8pc", "convert", "", "value", "sourceUnit", "Ljava/util/concurrent/TimeUnit;", "Lkotlin/time/DurationUnit;", "targetUnit", "kotlin-stdlib"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }

        public final double getZERO-UwyO8pc() {
            return Duration.ZERO;
        }

        public final double getINFINITE-UwyO8pc() {
            return Duration.INFINITE;
        }

        public final double convert(double d, @NotNull TimeUnit timeUnit, @NotNull TimeUnit timeUnit2) {
            Intrinsics.checkNotNullParameter(timeUnit, "sourceUnit");
            Intrinsics.checkNotNullParameter(timeUnit2, "targetUnit");
            return DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(d, timeUnit, timeUnit2);
        }
    }

    public static double constructor-impl(double d) {
        return d;
    }

    public static final double div-LRDsOJo(double d, double d2) {
        return d / d2;
    }

    public static boolean equals-impl(double d, @Nullable Object obj) {
        return (obj instanceof Duration) && Double.compare(d, ((Duration) obj).unbox-impl()) == 0;
    }

    public static final boolean equals-impl0(double d, double d2) {
        return Double.compare(d, d2) == 0;
    }

    @PublishedApi
    public static /* synthetic */ void getHoursComponent$annotations() {
    }

    @PublishedApi
    public static /* synthetic */ void getMinutesComponent$annotations() {
    }

    @PublishedApi
    public static /* synthetic */ void getNanosecondsComponent$annotations() {
    }

    @PublishedApi
    public static /* synthetic */ void getSecondsComponent$annotations() {
    }

    public static int hashCode-impl(double d) {
        long doubleToLongBits = Double.doubleToLongBits(d);
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    public static final boolean isNegative-impl(double d) {
        return d < ((double) null);
    }

    public static final boolean isPositive-impl(double d) {
        return d > ((double) null);
    }

    private static final int precision-impl(double d, double d2) {
        return d2 < ((double) 1) ? 3 : d2 < ((double) 10) ? 2 : d2 < ((double) 100) ? 1 : 0;
    }

    public int compareTo-LRDsOJo(double d) {
        return compareTo-LRDsOJo(this.value, d);
    }

    public boolean equals(Object obj) {
        return equals-impl(this.value, obj);
    }

    public int hashCode() {
        return hashCode-impl(this.value);
    }

    @NotNull
    public String toString() {
        return toString-impl(this.value);
    }

    public final /* synthetic */ double unbox-impl() {
        return this.value;
    }

    private /* synthetic */ Duration(double d) {
        this.value = d;
    }

    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo-LRDsOJo(((Duration) obj).unbox-impl());
    }

    public static final double unaryMinus-UwyO8pc(double d) {
        return constructor-impl(-d);
    }

    public static final double plus-LRDsOJo(double d, double d2) {
        return constructor-impl(d + d2);
    }

    public static final double minus-LRDsOJo(double d, double d2) {
        return constructor-impl(d - d2);
    }

    public static final double times-UwyO8pc(double d, int i) {
        double d2 = (double) i;
        Double.isNaN(d2);
        return constructor-impl(d * d2);
    }

    public static final double times-UwyO8pc(double d, double d2) {
        return constructor-impl(d * d2);
    }

    public static final double div-UwyO8pc(double d, int i) {
        double d2 = (double) i;
        Double.isNaN(d2);
        return constructor-impl(d / d2);
    }

    public static final double div-UwyO8pc(double d, double d2) {
        return constructor-impl(d / d2);
    }

    public static final boolean isInfinite-impl(double d) {
        return Double.isInfinite(d);
    }

    public static final boolean isFinite-impl(double d) {
        return (Double.isInfinite(d) || Double.isNaN(d) != null) ? 0.0d : Double.MIN_VALUE;
    }

    public static final double getAbsoluteValue-UwyO8pc(double d) {
        return isNegative-impl(d) ? unaryMinus-UwyO8pc(d) : d;
    }

    public static int compareTo-LRDsOJo(double d, double d2) {
        return Double.compare(d, d2);
    }

    public static final <T> T toComponents-impl(double d, @NotNull Function5<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super Integer, ? extends T> function5) {
        Intrinsics.checkNotNullParameter(function5, "action");
        return function5.invoke(Integer.valueOf((int) getInDays-impl(d)), Integer.valueOf(getHoursComponent-impl(d)), Integer.valueOf(getMinutesComponent-impl(d)), Integer.valueOf(getSecondsComponent-impl(d)), Integer.valueOf(getNanosecondsComponent-impl(d)));
    }

    public static final <T> T toComponents-impl(double d, @NotNull Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? extends T> function4) {
        Intrinsics.checkNotNullParameter(function4, "action");
        return function4.invoke(Integer.valueOf((int) getInHours-impl(d)), Integer.valueOf(getMinutesComponent-impl(d)), Integer.valueOf(getSecondsComponent-impl(d)), Integer.valueOf(getNanosecondsComponent-impl(d)));
    }

    public static final <T> T toComponents-impl(double d, @NotNull Function3<? super Integer, ? super Integer, ? super Integer, ? extends T> function3) {
        Intrinsics.checkNotNullParameter(function3, "action");
        return function3.invoke(Integer.valueOf((int) getInMinutes-impl(d)), Integer.valueOf(getSecondsComponent-impl(d)), Integer.valueOf(getNanosecondsComponent-impl(d)));
    }

    public static final <T> T toComponents-impl(double d, @NotNull Function2<? super Long, ? super Integer, ? extends T> function2) {
        Intrinsics.checkNotNullParameter(function2, "action");
        return function2.invoke(Long.valueOf((long) getInSeconds-impl(d)), Integer.valueOf(getNanosecondsComponent-impl(d)));
    }

    public static final int getHoursComponent-impl(double d) {
        d = getInHours-impl(d);
        double d2 = (double) 24;
        Double.isNaN(d2);
        return (int) (d % d2);
    }

    public static final int getMinutesComponent-impl(double d) {
        d = getInMinutes-impl(d);
        double d2 = (double) 60;
        Double.isNaN(d2);
        return (int) (d % d2);
    }

    public static final int getSecondsComponent-impl(double d) {
        d = getInSeconds-impl(d);
        double d2 = (double) 60;
        Double.isNaN(d2);
        return (int) (d % d2);
    }

    public static final int getNanosecondsComponent-impl(double d) {
        return (int) (getInNanoseconds-impl(d) % 1.0E9d);
    }

    public static final double toDouble-impl(double d, @NotNull TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(timeUnit, "unit");
        return DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(d, DurationKt.getStorageUnit(), timeUnit);
    }

    public static final long toLong-impl(double d, @NotNull TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(timeUnit, "unit");
        return (long) toDouble-impl(d, timeUnit);
    }

    public static final int toInt-impl(double d, @NotNull TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(timeUnit, "unit");
        return (int) toDouble-impl(d, timeUnit);
    }

    public static final double getInDays-impl(double d) {
        return toDouble-impl(d, TimeUnit.DAYS);
    }

    public static final double getInHours-impl(double d) {
        return toDouble-impl(d, TimeUnit.HOURS);
    }

    public static final double getInMinutes-impl(double d) {
        return toDouble-impl(d, TimeUnit.MINUTES);
    }

    public static final double getInSeconds-impl(double d) {
        return toDouble-impl(d, TimeUnit.SECONDS);
    }

    public static final double getInMilliseconds-impl(double d) {
        return toDouble-impl(d, TimeUnit.MILLISECONDS);
    }

    public static final double getInMicroseconds-impl(double d) {
        return toDouble-impl(d, TimeUnit.MICROSECONDS);
    }

    public static final double getInNanoseconds-impl(double d) {
        return toDouble-impl(d, TimeUnit.NANOSECONDS);
    }

    public static final long toLongNanoseconds-impl(double d) {
        return toLong-impl(d, TimeUnit.NANOSECONDS);
    }

    public static final long toLongMilliseconds-impl(double d) {
        return toLong-impl(d, TimeUnit.MILLISECONDS);
    }

    @NotNull
    public static String toString-impl(double d) {
        if (isInfinite-impl(d)) {
            return String.valueOf(d);
        }
        if (d == 0.0d) {
            return "0s";
        }
        TimeUnit timeUnit;
        int i;
        double toDouble-impl;
        StringBuilder stringBuilder;
        double inNanoseconds-impl = getInNanoseconds-impl(getAbsoluteValue-UwyO8pc(d));
        Object obj = null;
        if (inNanoseconds-impl < 1.0E-6d) {
            timeUnit = TimeUnit.SECONDS;
        } else {
            if (inNanoseconds-impl < ((double) 1)) {
                timeUnit = TimeUnit.NANOSECONDS;
                i = 7;
            } else {
                if (inNanoseconds-impl < 1000.0d) {
                    timeUnit = TimeUnit.NANOSECONDS;
                } else if (inNanoseconds-impl < 1000000.0d) {
                    timeUnit = TimeUnit.MICROSECONDS;
                } else if (inNanoseconds-impl < 1.0E9d) {
                    timeUnit = TimeUnit.MILLISECONDS;
                } else if (inNanoseconds-impl < 1.0E12d) {
                    timeUnit = TimeUnit.SECONDS;
                } else if (inNanoseconds-impl < 6.0E13d) {
                    timeUnit = TimeUnit.MINUTES;
                } else if (inNanoseconds-impl < 3.6E15d) {
                    timeUnit = TimeUnit.HOURS;
                } else if (inNanoseconds-impl < 8.64E20d) {
                    timeUnit = TimeUnit.DAYS;
                } else {
                    timeUnit = TimeUnit.DAYS;
                }
                i = 0;
            }
            toDouble-impl = toDouble-impl(d, timeUnit);
            stringBuilder = new StringBuilder();
            if (obj != null) {
                d = FormatToDecimalsKt.formatScientific(toDouble-impl);
            } else if (i <= 0) {
                d = FormatToDecimalsKt.formatUpToDecimals(toDouble-impl, i);
            } else {
                d = FormatToDecimalsKt.formatToExactDecimals(toDouble-impl, precision-impl(d, Math.abs(toDouble-impl)));
            }
            stringBuilder.append(d);
            stringBuilder.append(DurationUnitKt__DurationUnitKt.shortName(timeUnit));
            return stringBuilder.toString();
        }
        i = 0;
        obj = 1;
        toDouble-impl = toDouble-impl(d, timeUnit);
        stringBuilder = new StringBuilder();
        if (obj != null) {
            d = FormatToDecimalsKt.formatScientific(toDouble-impl);
        } else if (i <= 0) {
            d = FormatToDecimalsKt.formatToExactDecimals(toDouble-impl, precision-impl(d, Math.abs(toDouble-impl)));
        } else {
            d = FormatToDecimalsKt.formatUpToDecimals(toDouble-impl, i);
        }
        stringBuilder.append(d);
        stringBuilder.append(DurationUnitKt__DurationUnitKt.shortName(timeUnit));
        return stringBuilder.toString();
    }

    public static /* synthetic */ String toString-impl$default(double d, TimeUnit timeUnit, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return toString-impl(d, timeUnit, i);
    }

    @NotNull
    public static final String toString-impl(double d, @NotNull TimeUnit timeUnit, int i) {
        Intrinsics.checkNotNullParameter(timeUnit, "unit");
        if ((i >= 0 ? 1 : null) == null) {
            d = new StringBuilder();
            d.append("decimals must be not negative, but was ");
            d.append(i);
            throw new IllegalArgumentException(d.toString().toString());
        } else if (isInfinite-impl(d)) {
            return String.valueOf(d);
        } else {
            d = toDouble-impl(d, timeUnit);
            StringBuilder stringBuilder = new StringBuilder();
            if (Math.abs(d) < 1.0E14d) {
                d = FormatToDecimalsKt.formatToExactDecimals(d, RangesKt___RangesKt.coerceAtMost(i, 12));
            } else {
                d = FormatToDecimalsKt.formatScientific(d);
            }
            stringBuilder.append(d);
            stringBuilder.append(DurationUnitKt__DurationUnitKt.shortName(timeUnit));
            return stringBuilder.toString();
        }
    }

    @NotNull
    public static final String toIsoString-impl(double d) {
        Object obj;
        String str;
        StringBuilder stringBuilder = new StringBuilder();
        if (isNegative-impl(d)) {
            stringBuilder.append('-');
        }
        stringBuilder.append("PT");
        d = getAbsoluteValue-UwyO8pc(d);
        int inHours-impl = (int) getInHours-impl(d);
        int minutesComponent-impl = getMinutesComponent-impl(d);
        int secondsComponent-impl = getSecondsComponent-impl(d);
        d = getNanosecondsComponent-impl(d);
        Object obj2 = 1;
        Object obj3 = inHours-impl != 0 ? 1 : null;
        if (secondsComponent-impl == 0) {
            if (d == null) {
                obj = null;
                if (minutesComponent-impl == 0) {
                    if (obj != null || obj3 == null) {
                        obj2 = null;
                    }
                }
                if (obj3 != null) {
                    stringBuilder.append(inHours-impl);
                    stringBuilder.append('H');
                }
                if (obj2 != null) {
                    stringBuilder.append(minutesComponent-impl);
                    stringBuilder.append('M');
                }
                if (obj != null || (obj3 == null && obj2 == null)) {
                    stringBuilder.append(secondsComponent-impl);
                    if (d != null) {
                        stringBuilder.append('.');
                        obj2 = StringsKt__StringsKt.padStart(String.valueOf(d), 9, '0');
                        str = "this.append(value, startIndex, endIndex)";
                        if (d % 1000000 == 0) {
                            stringBuilder.append(obj2, 0, 1.5E-323d);
                            Intrinsics.checkNotNullExpressionValue(stringBuilder, str);
                        } else if (d % 1000 != null) {
                            stringBuilder.append(obj2, 0, 3.0E-323d);
                            Intrinsics.checkNotNullExpressionValue(stringBuilder, str);
                        } else {
                            stringBuilder.append(obj2);
                        }
                    }
                    stringBuilder.append(4.1E-322d);
                }
                d = stringBuilder.toString();
                Intrinsics.checkNotNullExpressionValue(d, "StringBuilder().apply(builderAction).toString()");
                return d;
            }
        }
        obj = 1;
        if (minutesComponent-impl == 0) {
            if (obj != null) {
            }
            obj2 = null;
        }
        if (obj3 != null) {
            stringBuilder.append(inHours-impl);
            stringBuilder.append('H');
        }
        if (obj2 != null) {
            stringBuilder.append(minutesComponent-impl);
            stringBuilder.append('M');
        }
        stringBuilder.append(secondsComponent-impl);
        if (d != null) {
            stringBuilder.append('.');
            obj2 = StringsKt__StringsKt.padStart(String.valueOf(d), 9, '0');
            str = "this.append(value, startIndex, endIndex)";
            if (d % 1000000 == 0) {
                stringBuilder.append(obj2, 0, 1.5E-323d);
                Intrinsics.checkNotNullExpressionValue(stringBuilder, str);
            } else if (d % 1000 != null) {
                stringBuilder.append(obj2);
            } else {
                stringBuilder.append(obj2, 0, 3.0E-323d);
                Intrinsics.checkNotNullExpressionValue(stringBuilder, str);
            }
        }
        stringBuilder.append(4.1E-322d);
        d = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(d, "StringBuilder().apply(builderAction).toString()");
        return d;
    }
}
