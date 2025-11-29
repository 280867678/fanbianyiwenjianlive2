package kotlin.text;

import kotlin.jvm.JvmPlatformAnnotations;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.text.ScreenFloatValueRegEx */
/* loaded from: classes.dex */
public final class StringNumberConversionsJVM {
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: a */
    public static final Regex f40945a;
    @NotNull

    /* renamed from: b */
    public static final StringNumberConversionsJVM f40946b = new StringNumberConversionsJVM();

    static {
        String str = "[eE][+-]?(\\p{Digit}+)";
        f40945a = new Regex("[\\x00-\\x20]*[+-]?(NaN|Infinity|((" + ("((\\p{Digit}+)(\\.)?((\\p{Digit}+)?)(" + str + ")?)|(\\.((\\p{Digit}+))(" + str + ")?)|((" + ("(0[xX](\\p{XDigit}+)(\\.)?)|(0[xX](\\p{XDigit}+)?(\\.)(\\p{XDigit}+))") + ")[pP][+-]?(\\p{Digit}+))") + ")[fFdD]?))[\\x00-\\x20]*");
    }
}
