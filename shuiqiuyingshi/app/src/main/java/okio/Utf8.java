package okio;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.common.base.Ascii;
import com.yaoxiaowen.download.config.InnerConstant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Utf8.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0011\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a\u0011\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0007H\u0080\b\u001a4\u0010\u0010\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u0017\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u0018\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u0019\u001a\u00020\u0016*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u001a\u001a\u00020\u0016*\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u001c\u001a\u00020\u0016*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a%\u0010\u001d\u001a\u00020\u001e*\u00020\u001b2\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0002\b\u001f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006 "}, d2 = {"HIGH_SURROGATE_HEADER", "", "LOG_SURROGATE_HEADER", "MASK_2BYTES", "MASK_3BYTES", "MASK_4BYTES", "REPLACEMENT_BYTE", "", "REPLACEMENT_CHARACTER", "", "REPLACEMENT_CODE_POINT", "isIsoControl", "", "codePoint", "isUtf8Continuation", "byte", "process2Utf8Bytes", "", "beginIndex", "endIndex", "yield", "Lkotlin/Function1;", "", "process3Utf8Bytes", "process4Utf8Bytes", "processUtf16Chars", "processUtf8Bytes", "", "processUtf8CodePoints", "utf8Size", "", InnerConstant.Db.size, "okio"}, k = 2, mv = {1, 4, 1})
/* loaded from: classes5.dex */
public final class Utf8 {
    public static final int HIGH_SURROGATE_HEADER = 55232;
    public static final int LOG_SURROGATE_HEADER = 56320;
    public static final int MASK_2BYTES = 3968;
    public static final int MASK_3BYTES = -123008;
    public static final int MASK_4BYTES = 3678080;
    public static final byte REPLACEMENT_BYTE = 63;
    public static final char REPLACEMENT_CHARACTER = 65533;
    public static final int REPLACEMENT_CODE_POINT = 65533;

    public static final boolean isIsoControl(int i) {
        return (i >= 0 && 31 >= i) || (127 <= i && 159 >= i);
    }

    public static final boolean isUtf8Continuation(byte b2) {
        return (b2 & 192) == 128;
    }

    public static final long size(String str) {
        return size$default(str, 0, 0, 3, null);
    }

    public static final long size(String str, int i) {
        return size$default(str, i, 0, 2, null);
    }

    public static /* synthetic */ long size$default(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return size(str, i, i2);
    }

    public static final long size(String utf8Size, int i, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(utf8Size, "$this$utf8Size");
        boolean z = true;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i).toString());
        }
        if (!(i2 >= i)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i2 + " < " + i).toString());
        }
        if (i2 > utf8Size.length()) {
            z = false;
        }
        if (!z) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i2 + " > " + utf8Size.length()).toString());
        }
        long j = 0;
        while (i < i2) {
            char charAt = utf8Size.charAt(i);
            if (charAt < 128) {
                j++;
            } else {
                if (charAt < 2048) {
                    i3 = 2;
                } else if (charAt < 55296 || charAt > 57343) {
                    i3 = 3;
                } else {
                    int i4 = i + 1;
                    char charAt2 = i4 < i2 ? utf8Size.charAt(i4) : (char) 0;
                    if (charAt > 56319 || charAt2 < 56320 || charAt2 > 57343) {
                        j++;
                        i = i4;
                    } else {
                        j += 4;
                        i += 2;
                    }
                }
                j += i3;
            }
            i++;
        }
        return j;
    }

    public static final void processUtf8Bytes(String processUtf8Bytes, int i, int i2, Function1<? super Byte, Unit> yield) {
        int i3;
        char charAt;
        Intrinsics.checkNotNullParameter(processUtf8Bytes, "$this$processUtf8Bytes");
        Intrinsics.checkNotNullParameter(yield, "yield");
        while (i < i2) {
            char charAt2 = processUtf8Bytes.charAt(i);
            if (Intrinsics.compare((int) charAt2, 128) < 0) {
                yield.mo3720invoke(Byte.valueOf((byte) charAt2));
                i++;
                while (i < i2 && Intrinsics.compare((int) processUtf8Bytes.charAt(i), 128) < 0) {
                    yield.mo3720invoke(Byte.valueOf((byte) processUtf8Bytes.charAt(i)));
                    i++;
                }
            } else {
                if (Intrinsics.compare((int) charAt2, 2048) < 0) {
                    yield.mo3720invoke(Byte.valueOf((byte) ((charAt2 >> 6) | PsExtractor.AUDIO_STREAM)));
                    yield.mo3720invoke(Byte.valueOf((byte) ((charAt2 & '?') | 128)));
                } else if (55296 > charAt2 || 57343 < charAt2) {
                    yield.mo3720invoke(Byte.valueOf((byte) ((charAt2 >> '\f') | 224)));
                    yield.mo3720invoke(Byte.valueOf((byte) (((charAt2 >> 6) & 63) | 128)));
                    yield.mo3720invoke(Byte.valueOf((byte) ((charAt2 & '?') | 128)));
                } else if (Intrinsics.compare((int) charAt2, 56319) > 0 || i2 <= (i3 = i + 1) || 56320 > (charAt = processUtf8Bytes.charAt(i3)) || 57343 < charAt) {
                    yield.mo3720invoke(Byte.valueOf((byte) REPLACEMENT_BYTE));
                } else {
                    int charAt3 = ((charAt2 << '\n') + processUtf8Bytes.charAt(i3)) - 56613888;
                    yield.mo3720invoke(Byte.valueOf((byte) ((charAt3 >> 18) | PsExtractor.VIDEO_STREAM_MASK)));
                    yield.mo3720invoke(Byte.valueOf((byte) (((charAt3 >> 12) & 63) | 128)));
                    yield.mo3720invoke(Byte.valueOf((byte) (((charAt3 >> 6) & 63) | 128)));
                    yield.mo3720invoke(Byte.valueOf((byte) ((charAt3 & 63) | 128)));
                    i += 2;
                }
                i++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0117, code lost:
        if (r8 == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0096, code lost:
        if (r8 == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void processUtf8CodePoints(byte[] processUtf8CodePoints, int i, int i2, Function1<? super Integer, Unit> yield) {
        int i3;
        Intrinsics.checkNotNullParameter(processUtf8CodePoints, "$this$processUtf8CodePoints");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i4 = i;
        while (i4 < i2) {
            byte b2 = processUtf8CodePoints[i4];
            if (b2 >= 0) {
                yield.mo3720invoke(Integer.valueOf(b2));
                i4++;
                while (i4 < i2 && processUtf8CodePoints[i4] >= 0) {
                    yield.mo3720invoke(Integer.valueOf(processUtf8CodePoints[i4]));
                    i4++;
                }
            } else {
                boolean z = false;
                if ((b2 >> 5) == -2) {
                    int i5 = i4 + 1;
                    if (i2 > i5) {
                        byte b3 = processUtf8CodePoints[i4];
                        byte b4 = processUtf8CodePoints[i5];
                        if ((b4 & 192) == 128) {
                            z = true;
                        }
                        if (z) {
                            int i6 = (b4 ^ 3968) ^ (b3 << 6);
                            yield.mo3720invoke(i6 < 128 ? Integer.valueOf((int) REPLACEMENT_CODE_POINT) : Integer.valueOf(i6));
                            Unit unit = Unit.INSTANCE;
                            i3 = 2;
                        }
                    }
                    yield.mo3720invoke(Integer.valueOf((int) REPLACEMENT_CODE_POINT));
                    Unit unit2 = Unit.INSTANCE;
                    i3 = 1;
                } else if ((b2 >> 4) == -2) {
                    int i7 = i4 + 2;
                    if (i2 <= i7) {
                        yield.mo3720invoke(Integer.valueOf((int) REPLACEMENT_CODE_POINT));
                        Unit unit3 = Unit.INSTANCE;
                        int i8 = i4 + 1;
                        if (i2 > i8) {
                            if ((processUtf8CodePoints[i8] & 192) == 128) {
                                z = true;
                            }
                        }
                        i3 = 1;
                    } else {
                        byte b5 = processUtf8CodePoints[i4];
                        byte b6 = processUtf8CodePoints[i4 + 1];
                        if (!((b6 & 192) == 128)) {
                            yield.mo3720invoke(Integer.valueOf((int) REPLACEMENT_CODE_POINT));
                            Unit unit4 = Unit.INSTANCE;
                            i3 = 1;
                        } else {
                            byte b7 = processUtf8CodePoints[i7];
                            if ((b7 & 192) == 128) {
                                z = true;
                            }
                            if (!z) {
                                yield.mo3720invoke(Integer.valueOf((int) REPLACEMENT_CODE_POINT));
                                Unit unit5 = Unit.INSTANCE;
                                i3 = 2;
                            } else {
                                int i9 = ((b7 ^ (-123008)) ^ (b6 << 6)) ^ (b5 << 12);
                                yield.mo3720invoke((i9 >= 2048 && (55296 > i9 || 57343 < i9)) ? Integer.valueOf(i9) : Integer.valueOf((int) REPLACEMENT_CODE_POINT));
                                Unit unit6 = Unit.INSTANCE;
                                i3 = 3;
                            }
                        }
                    }
                } else if ((b2 >> 3) == -2) {
                    int i10 = i4 + 3;
                    if (i2 <= i10) {
                        yield.mo3720invoke(Integer.valueOf((int) REPLACEMENT_CODE_POINT));
                        Unit unit7 = Unit.INSTANCE;
                        int i11 = i4 + 1;
                        if (i2 > i11) {
                            if ((processUtf8CodePoints[i11] & 192) == 128) {
                                int i12 = i4 + 2;
                                if (i2 > i12) {
                                    if ((processUtf8CodePoints[i12] & 192) == 128) {
                                        z = true;
                                    }
                                }
                                i3 = 2;
                            }
                        }
                        i3 = 1;
                    } else {
                        byte b8 = processUtf8CodePoints[i4];
                        byte b9 = processUtf8CodePoints[i4 + 1];
                        if (!((b9 & 192) == 128)) {
                            yield.mo3720invoke(Integer.valueOf((int) REPLACEMENT_CODE_POINT));
                            Unit unit8 = Unit.INSTANCE;
                            i3 = 1;
                        } else {
                            byte b10 = processUtf8CodePoints[i4 + 2];
                            if (!((b10 & 192) == 128)) {
                                yield.mo3720invoke(Integer.valueOf((int) REPLACEMENT_CODE_POINT));
                                Unit unit9 = Unit.INSTANCE;
                                i3 = 2;
                            } else {
                                byte b11 = processUtf8CodePoints[i10];
                                if ((b11 & 192) == 128) {
                                    z = true;
                                }
                                if (!z) {
                                    yield.mo3720invoke(Integer.valueOf((int) REPLACEMENT_CODE_POINT));
                                    Unit unit10 = Unit.INSTANCE;
                                    i3 = 3;
                                } else {
                                    int i13 = (((b11 ^ 3678080) ^ (b10 << 6)) ^ (b9 << 12)) ^ (b8 << Ascii.DC2);
                                    yield.mo3720invoke((i13 <= 1114111 && (55296 > i13 || 57343 < i13) && i13 >= 65536) ? Integer.valueOf(i13) : Integer.valueOf((int) REPLACEMENT_CODE_POINT));
                                    Unit unit11 = Unit.INSTANCE;
                                    i3 = 4;
                                }
                            }
                        }
                    }
                } else {
                    yield.mo3720invoke(Integer.valueOf((int) REPLACEMENT_CODE_POINT));
                    i4++;
                }
                i4 += i3;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0119, code lost:
        if (r8 == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0098, code lost:
        if (r8 == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void processUtf16Chars(byte[] processUtf16Chars, int i, int i2, Function1<? super Character, Unit> yield) {
        int i3;
        Intrinsics.checkNotNullParameter(processUtf16Chars, "$this$processUtf16Chars");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i4 = i;
        while (i4 < i2) {
            byte b2 = processUtf16Chars[i4];
            if (b2 >= 0) {
                yield.mo3720invoke(Character.valueOf((char) b2));
                i4++;
                while (i4 < i2 && processUtf16Chars[i4] >= 0) {
                    yield.mo3720invoke(Character.valueOf((char) processUtf16Chars[i4]));
                    i4++;
                }
            } else {
                boolean z = false;
                if ((b2 >> 5) == -2) {
                    int i5 = i4 + 1;
                    if (i2 > i5) {
                        byte b3 = processUtf16Chars[i4];
                        byte b4 = processUtf16Chars[i5];
                        if ((b4 & 192) == 128) {
                            z = true;
                        }
                        if (z) {
                            int i6 = (b4 ^ 3968) ^ (b3 << 6);
                            yield.mo3720invoke(Character.valueOf(i6 < 128 ? (char) REPLACEMENT_CODE_POINT : (char) i6));
                            Unit unit = Unit.INSTANCE;
                            i3 = 2;
                        }
                    }
                    yield.mo3720invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                    Unit unit2 = Unit.INSTANCE;
                    i3 = 1;
                } else if ((b2 >> 4) == -2) {
                    int i7 = i4 + 2;
                    if (i2 <= i7) {
                        yield.mo3720invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                        Unit unit3 = Unit.INSTANCE;
                        int i8 = i4 + 1;
                        if (i2 > i8) {
                            if ((processUtf16Chars[i8] & 192) == 128) {
                                z = true;
                            }
                        }
                        i3 = 1;
                    } else {
                        byte b5 = processUtf16Chars[i4];
                        byte b6 = processUtf16Chars[i4 + 1];
                        if (!((b6 & 192) == 128)) {
                            yield.mo3720invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                            Unit unit4 = Unit.INSTANCE;
                            i3 = 1;
                        } else {
                            byte b7 = processUtf16Chars[i7];
                            if ((b7 & 192) == 128) {
                                z = true;
                            }
                            if (!z) {
                                yield.mo3720invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                                Unit unit5 = Unit.INSTANCE;
                                i3 = 2;
                            } else {
                                int i9 = ((b7 ^ (-123008)) ^ (b6 << 6)) ^ (b5 << 12);
                                yield.mo3720invoke(Character.valueOf((i9 >= 2048 && (55296 > i9 || 57343 < i9)) ? (char) i9 : (char) REPLACEMENT_CODE_POINT));
                                Unit unit6 = Unit.INSTANCE;
                                i3 = 3;
                            }
                        }
                    }
                } else if ((b2 >> 3) == -2) {
                    int i10 = i4 + 3;
                    if (i2 <= i10) {
                        yield.mo3720invoke((char) 65533);
                        Unit unit7 = Unit.INSTANCE;
                        int i11 = i4 + 1;
                        if (i2 > i11) {
                            if ((processUtf16Chars[i11] & 192) == 128) {
                                int i12 = i4 + 2;
                                if (i2 > i12) {
                                    if ((processUtf16Chars[i12] & 192) == 128) {
                                        z = true;
                                    }
                                }
                                i3 = 2;
                            }
                        }
                        i3 = 1;
                    } else {
                        byte b8 = processUtf16Chars[i4];
                        byte b9 = processUtf16Chars[i4 + 1];
                        if (!((b9 & 192) == 128)) {
                            yield.mo3720invoke((char) 65533);
                            Unit unit8 = Unit.INSTANCE;
                            i3 = 1;
                        } else {
                            byte b10 = processUtf16Chars[i4 + 2];
                            if (!((b10 & 192) == 128)) {
                                yield.mo3720invoke((char) 65533);
                                Unit unit9 = Unit.INSTANCE;
                                i3 = 2;
                            } else {
                                byte b11 = processUtf16Chars[i10];
                                if ((b11 & 192) == 128) {
                                    z = true;
                                }
                                if (!z) {
                                    yield.mo3720invoke((char) 65533);
                                    Unit unit10 = Unit.INSTANCE;
                                    i3 = 3;
                                } else {
                                    int i13 = (((b11 ^ 3678080) ^ (b10 << 6)) ^ (b9 << 12)) ^ (b8 << Ascii.DC2);
                                    if (i13 <= 1114111 && ((55296 > i13 || 57343 < i13) && i13 >= 65536 && i13 != 65533)) {
                                        yield.mo3720invoke(Character.valueOf((char) ((i13 >>> 10) + HIGH_SURROGATE_HEADER)));
                                        yield.mo3720invoke(Character.valueOf((char) ((i13 & AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES) + LOG_SURROGATE_HEADER)));
                                    } else {
                                        yield.mo3720invoke((char) 65533);
                                    }
                                    Unit unit11 = Unit.INSTANCE;
                                    i3 = 4;
                                }
                            }
                        }
                    }
                } else {
                    yield.mo3720invoke((char) 65533);
                    i4++;
                }
                i4 += i3;
            }
        }
    }

    public static final int process2Utf8Bytes(byte[] process2Utf8Bytes, int i, int i2, Function1<? super Integer, Unit> yield) {
        Intrinsics.checkNotNullParameter(process2Utf8Bytes, "$this$process2Utf8Bytes");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i3 = i + 1;
        Integer valueOf = Integer.valueOf((int) REPLACEMENT_CODE_POINT);
        if (i2 <= i3) {
            yield.mo3720invoke(valueOf);
            return 1;
        }
        byte b2 = process2Utf8Bytes[i];
        byte b3 = process2Utf8Bytes[i3];
        if (!((b3 & 192) == 128)) {
            yield.mo3720invoke(valueOf);
            return 1;
        }
        int i4 = (b3 ^ 3968) ^ (b2 << 6);
        if (i4 < 128) {
            yield.mo3720invoke(valueOf);
            return 2;
        }
        yield.mo3720invoke(Integer.valueOf(i4));
        return 2;
    }

    public static final int process3Utf8Bytes(byte[] process3Utf8Bytes, int i, int i2, Function1<? super Integer, Unit> yield) {
        Intrinsics.checkNotNullParameter(process3Utf8Bytes, "$this$process3Utf8Bytes");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i3 = i + 2;
        boolean z = false;
        Integer valueOf = Integer.valueOf((int) REPLACEMENT_CODE_POINT);
        if (i2 <= i3) {
            yield.mo3720invoke(valueOf);
            int i4 = i + 1;
            if (i2 > i4) {
                if ((process3Utf8Bytes[i4] & 192) == 128) {
                    z = true;
                }
                if (z) {
                    return 2;
                }
            }
            return 1;
        }
        byte b2 = process3Utf8Bytes[i];
        byte b3 = process3Utf8Bytes[i + 1];
        if (!((b3 & 192) == 128)) {
            yield.mo3720invoke(valueOf);
            return 1;
        }
        byte b4 = process3Utf8Bytes[i3];
        if ((b4 & 192) == 128) {
            z = true;
        }
        if (!z) {
            yield.mo3720invoke(valueOf);
            return 2;
        }
        int i5 = ((b4 ^ (-123008)) ^ (b3 << 6)) ^ (b2 << 12);
        if (i5 < 2048) {
            yield.mo3720invoke(valueOf);
            return 3;
        } else if (55296 <= i5 && 57343 >= i5) {
            yield.mo3720invoke(valueOf);
            return 3;
        } else {
            yield.mo3720invoke(Integer.valueOf(i5));
            return 3;
        }
    }

    public static final int process4Utf8Bytes(byte[] process4Utf8Bytes, int i, int i2, Function1<? super Integer, Unit> yield) {
        Intrinsics.checkNotNullParameter(process4Utf8Bytes, "$this$process4Utf8Bytes");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i3 = i + 3;
        boolean z = false;
        Integer valueOf = Integer.valueOf((int) REPLACEMENT_CODE_POINT);
        if (i2 <= i3) {
            yield.mo3720invoke(valueOf);
            int i4 = i + 1;
            if (i2 > i4) {
                if ((process4Utf8Bytes[i4] & 192) == 128) {
                    int i5 = i + 2;
                    if (i2 > i5) {
                        if ((process4Utf8Bytes[i5] & 192) == 128) {
                            z = true;
                        }
                        if (z) {
                            return 3;
                        }
                    }
                    return 2;
                }
            }
            return 1;
        }
        byte b2 = process4Utf8Bytes[i];
        byte b3 = process4Utf8Bytes[i + 1];
        if (!((b3 & 192) == 128)) {
            yield.mo3720invoke(valueOf);
            return 1;
        }
        byte b4 = process4Utf8Bytes[i + 2];
        if (!((b4 & 192) == 128)) {
            yield.mo3720invoke(valueOf);
            return 2;
        }
        byte b5 = process4Utf8Bytes[i3];
        if ((b5 & 192) == 128) {
            z = true;
        }
        if (!z) {
            yield.mo3720invoke(valueOf);
            return 3;
        }
        int i6 = (((b5 ^ 3678080) ^ (b4 << 6)) ^ (b3 << 12)) ^ (b2 << Ascii.DC2);
        if (i6 > 1114111) {
            yield.mo3720invoke(valueOf);
            return 4;
        } else if (55296 <= i6 && 57343 >= i6) {
            yield.mo3720invoke(valueOf);
            return 4;
        } else if (i6 < 65536) {
            yield.mo3720invoke(valueOf);
            return 4;
        } else {
            yield.mo3720invoke(Integer.valueOf(i6));
            return 4;
        }
    }
}
