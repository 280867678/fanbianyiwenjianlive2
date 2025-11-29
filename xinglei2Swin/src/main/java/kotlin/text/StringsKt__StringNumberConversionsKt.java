package kotlin.text;

import com.google.android.exoplayer2.C;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t\u001a\u0013\u0010\n\u001a\u0004\u0018\u00010\b*\u00020\u0003H\u0007¢\u0006\u0002\u0010\u000b\u001a\u001b\u0010\n\u001a\u0004\u0018\u00010\b*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\f\u001a\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e*\u00020\u0003H\u0007¢\u0006\u0002\u0010\u000f\u001a\u001b\u0010\r\u001a\u0004\u0018\u00010\u000e*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\u0010\u001a\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012*\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0013\u001a\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u0012*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"numberFormatError", "", "input", "", "toByteOrNull", "", "(Ljava/lang/String;)Ljava/lang/Byte;", "radix", "", "(Ljava/lang/String;I)Ljava/lang/Byte;", "toIntOrNull", "(Ljava/lang/String;)Ljava/lang/Integer;", "(Ljava/lang/String;I)Ljava/lang/Integer;", "toLongOrNull", "", "(Ljava/lang/String;)Ljava/lang/Long;", "(Ljava/lang/String;I)Ljava/lang/Long;", "toShortOrNull", "", "(Ljava/lang/String;)Ljava/lang/Short;", "(Ljava/lang/String;I)Ljava/lang/Short;", "kotlin-stdlib"}, k = 5, mv = {1, 4, 0}, xi = 1, xs = "kotlin/text/StringsKt")
class StringsKt__StringNumberConversionsKt extends StringsKt__StringNumberConversionsJVMKt {
    @SinceKotlin(version = "1.1")
    @Nullable
    public static final Byte toByteOrNull(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "$this$toByteOrNull");
        return toByteOrNull(str, 10);
    }

    @SinceKotlin(version = "1.1")
    @Nullable
    public static Byte toByteOrNull(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, "$this$toByteOrNull");
        str = toIntOrNull(str, i);
        if (str != null) {
            str = str.intValue();
            if (str >= -128) {
                if (str <= 127) {
                    return Byte.valueOf((byte) str);
                }
            }
        }
        return 0;
    }

    @SinceKotlin(version = "1.1")
    @Nullable
    public static final Short toShortOrNull(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "$this$toShortOrNull");
        return toShortOrNull(str, 10);
    }

    @SinceKotlin(version = "1.1")
    @Nullable
    public static Short toShortOrNull(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, "$this$toShortOrNull");
        str = toIntOrNull(str, i);
        if (str != null) {
            str = str.intValue();
            if (str >= -32768) {
                if (str <= 32767) {
                    return Short.valueOf((short) str);
                }
            }
        }
        return 0;
    }

    @SinceKotlin(version = "1.1")
    @Nullable
    public static Integer toIntOrNull(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "$this$toIntOrNull");
        return toIntOrNull(str, 10);
    }

    @SinceKotlin(version = "1.1")
    @Nullable
    public static Integer toIntOrNull(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, "$this$toIntOrNull");
        CharsKt__CharJVMKt.checkRadix(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        Object obj;
        int i2 = 0;
        int charAt = str.charAt(0);
        int i3 = -2147483647;
        int i4 = 1;
        if (Intrinsics.compare(charAt, 48) >= 0) {
            obj = null;
            i4 = 0;
        } else if (length == 1) {
            return null;
        } else {
            if (charAt == 45) {
                i3 = Integer.MIN_VALUE;
                obj = 1;
            } else if (charAt != 43) {
                return null;
            } else {
                obj = null;
            }
        }
        int i5 = -59652323;
        for (i4 = 
/*
Method generation error in method: kotlin.text.StringsKt__StringNumberConversionsKt.toIntOrNull(java.lang.String, int):java.lang.Integer
jadx.core.utils.exceptions.CodegenException: Error generate insn: PHI: (r6_2 'i4' int) = (r6_0 'i4' int), (r6_0 'i4' int), (r6_1 'i4' int) binds: {(r6_0 'i4' int)=B:9:0x0028, (r6_0 'i4' int)=B:12:0x0030, (r6_1 'i4' int)=B:14:0x0033} in method: kotlin.text.StringsKt__StringNumberConversionsKt.toIntOrNull(java.lang.String, int):java.lang.Integer
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:226)
	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:184)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:61)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:187)
	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:330)
	at jadx.core.codegen.ClassGen.addMethods(ClassGen.java:267)
	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:230)
	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:120)
	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:85)
	at jadx.core.codegen.CodeGen.visit(CodeGen.java:19)
	at jadx.core.ProcessClass.process(ProcessClass.java:40)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: jadx.core.utils.exceptions.CodegenException: PHI can be used only in fallback mode
	at jadx.core.codegen.InsnGen.fallbackOnlyInsn(InsnGen.java:530)
	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:514)
	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:220)
	... 19 more

*/

        @SinceKotlin(version = "1.1")
        @Nullable
        public static Long toLongOrNull(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "$this$toLongOrNull");
            return toLongOrNull(str, 10);
        }

        @SinceKotlin(version = "1.1")
        @Nullable
        public static Long toLongOrNull(@NotNull String str, int i) {
            String str2 = str;
            int i2 = i;
            Intrinsics.checkNotNullParameter(str2, "$this$toLongOrNull");
            CharsKt__CharJVMKt.checkRadix(i);
            int length = str.length();
            if (length == 0) {
                return null;
            }
            int i3 = 0;
            int charAt = str2.charAt(0);
            int compare = Intrinsics.compare(charAt, 48);
            long j = C.TIME_UNSET;
            int i4 = 1;
            if (compare >= 0) {
                i4 = 0;
            } else if (length == 1) {
                return null;
            } else {
                if (charAt == 45) {
                    j = Long.MIN_VALUE;
                    i3 = 1;
                } else if (charAt != 43) {
                    return null;
                }
            }
            long j2 = -256204778801521550L;
            long j3 = 0;
            long j4 = -256204778801521550L;
            while (i4 < length) {
                int digitOf = CharsKt__CharJVMKt.digitOf(str2.charAt(i4), i2);
                if (digitOf < 0) {
                    return null;
                }
                if (j3 < j4) {
                    if (j4 == j2) {
                        j4 = j / ((long) i2);
                        if (j3 < j4) {
                        }
                    }
                    return null;
                }
                j3 *= (long) i2;
                j2 = (long) digitOf;
                if (j3 < j + j2) {
                    return null;
                }
                j3 -= j2;
                i4++;
                j2 = -256204778801521550L;
            }
            if (i3 == 0) {
                j3 = -j3;
            }
            return Long.valueOf(j3);
        }

        @NotNull
        public static final Void numberFormatError(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "input");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid number format: '");
            stringBuilder.append(str);
            stringBuilder.append('\'');
            throw new NumberFormatException(stringBuilder.toString());
        }
    }
