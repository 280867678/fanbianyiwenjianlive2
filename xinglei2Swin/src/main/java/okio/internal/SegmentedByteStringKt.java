package okio.internal;

import com.seven.movie.commonservice.api.ApiConstant.SEARCH_RESULT;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okio.-Util;
import okio.Buffer;
import okio.ByteString;
import okio.Segment;
import okio.SegmentedByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\u001a\u0017\u0010\u0006\u001a\u00020\u0007*\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\b\u001a\r\u0010\u000b\u001a\u00020\u0001*\u00020\bH\b\u001a\r\u0010\f\u001a\u00020\u0001*\u00020\bH\b\u001a\u0015\u0010\r\u001a\u00020\u000e*\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0001H\b\u001a-\u0010\u0010\u001a\u00020\u0007*\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0001H\b\u001a-\u0010\u0010\u001a\u00020\u0007*\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0001H\b\u001a\u001d\u0010\u0016\u001a\u00020\u0015*\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0001H\b\u001a\r\u0010\u0019\u001a\u00020\u0012*\u00020\bH\b\u001a%\u0010\u001a\u001a\u00020\u001b*\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0001H\b\u001aZ\u0010\u001e\u001a\u00020\u001b*\u00020\b2K\u0010\u001f\u001aG\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u001b0 H\b\u001aj\u0010\u001e\u001a\u00020\u001b*\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012K\u0010\u001f\u001aG\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u001b0 H\b\u001a\u0014\u0010$\u001a\u00020\u0001*\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0001H\u0000¨\u0006%"}, d2 = {"binarySearch", "", "", "value", "fromIndex", "toIndex", "commonEquals", "", "Lokio/SegmentedByteString;", "other", "", "commonGetSize", "commonHashCode", "commonInternalGet", "", "pos", "commonRangeEquals", "offset", "", "otherOffset", "byteCount", "Lokio/ByteString;", "commonSubstring", "beginIndex", "endIndex", "commonToByteArray", "commonWrite", "", "buffer", "Lokio/Buffer;", "forEachSegment", "action", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "data", "segment", "okio"}, k = 2, mv = {1, 1, 16})
public final class SegmentedByteStringKt {
    public static final int binarySearch(@NotNull int[] iArr, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(iArr, "$this$binarySearch");
        i3--;
        while (i2 <= i3) {
            int i4 = (i2 + i3) >>> 1;
            int i5 = iArr[i4];
            if (i5 < i) {
                i2 = i4 + 1;
            } else if (i5 <= i) {
                return i4;
            } else {
                i3 = i4 - 1;
            }
        }
        return (-i2) - 1;
    }

    public static final int segment(@NotNull SegmentedByteString segmentedByteString, int i) {
        Intrinsics.checkParameterIsNotNull(segmentedByteString, "$this$segment");
        segmentedByteString = binarySearch(segmentedByteString.getDirectory$okio(), i + 1, 0, segmentedByteString.getSegments$okio().length);
        return segmentedByteString >= null ? segmentedByteString : segmentedByteString ^ -1;
    }

    public static final void forEachSegment(@NotNull SegmentedByteString segmentedByteString, @NotNull Function3<? super byte[], ? super Integer, ? super Integer, Unit> function3) {
        Intrinsics.checkParameterIsNotNull(segmentedByteString, "$this$forEachSegment");
        Intrinsics.checkParameterIsNotNull(function3, "action");
        int length = segmentedByteString.getSegments$okio().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = segmentedByteString.getDirectory$okio()[length + i];
            int i4 = segmentedByteString.getDirectory$okio()[i];
            function3.invoke(segmentedByteString.getSegments$okio()[i], Integer.valueOf(i3), Integer.valueOf(i4 - i2));
            i++;
            i2 = i4;
        }
    }

    private static final void forEachSegment(@NotNull SegmentedByteString segmentedByteString, int i, int i2, Function3<? super byte[], ? super Integer, ? super Integer, Unit> function3) {
        int segment = segment(segmentedByteString, i);
        while (i < i2) {
            int i3;
            if (segment == 0) {
                i3 = 0;
            } else {
                i3 = segmentedByteString.getDirectory$okio()[segment - 1];
            }
            int i4 = segmentedByteString.getDirectory$okio()[segment] - i3;
            i4 = Math.min(i2, i4 + i3) - i;
            function3.invoke(segmentedByteString.getSegments$okio()[segment], Integer.valueOf(segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + segment] + (i - i3)), Integer.valueOf(i4));
            i += i4;
            segment++;
        }
    }

    @NotNull
    public static final ByteString commonSubstring(@NotNull SegmentedByteString segmentedByteString, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(segmentedByteString, "$this$commonSubstring");
        int i3 = 0;
        if ((i >= 0 ? 1 : null) != null) {
            String str = "endIndex=";
            if ((i2 <= segmentedByteString.size() ? 1 : null) != null) {
                int i4 = i2 - i;
                if ((i4 >= 0 ? 1 : null) == null) {
                    segmentedByteString = new StringBuilder();
                    segmentedByteString.append(str);
                    segmentedByteString.append(i2);
                    segmentedByteString.append(" < beginIndex=");
                    segmentedByteString.append(i);
                    throw new IllegalArgumentException(segmentedByteString.toString().toString());
                } else if (i == 0 && i2 == segmentedByteString.size()) {
                    return segmentedByteString;
                } else {
                    if (i == i2) {
                        return ByteString.EMPTY;
                    }
                    int segment = segment(segmentedByteString, i);
                    i2 = segment(segmentedByteString, i2 - 1);
                    byte[][] bArr = (byte[][]) ArraysKt___ArraysJvmKt.copyOfRange(segmentedByteString.getSegments$okio(), segment, i2 + 1);
                    int[] iArr = new int[(bArr.length * 2)];
                    if (segment <= i2) {
                        int i5 = segment;
                        int i6 = 0;
                        while (true) {
                            iArr[i6] = Math.min(segmentedByteString.getDirectory$okio()[i5] - i, i4);
                            int i7 = i6 + 1;
                            iArr[i6 + bArr.length] = segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + i5];
                            if (i5 == i2) {
                                break;
                            }
                            i5++;
                            i6 = i7;
                        }
                    }
                    if (segment != 0) {
                        i3 = segmentedByteString.getDirectory$okio()[segment - 1];
                    }
                    segmentedByteString = bArr.length;
                    iArr[segmentedByteString] = iArr[segmentedByteString] + (i - i3);
                    return new SegmentedByteString(bArr, iArr);
                }
            }
            i = new StringBuilder();
            i.append(str);
            i.append(i2);
            i.append(" > length(");
            i.append(segmentedByteString.size());
            i.append(')');
            throw new IllegalArgumentException(i.toString().toString());
        }
        segmentedByteString = new StringBuilder();
        segmentedByteString.append("beginIndex=");
        segmentedByteString.append(i);
        segmentedByteString.append(" < 0");
        throw new IllegalArgumentException(segmentedByteString.toString().toString());
    }

    public static final byte commonInternalGet(@NotNull SegmentedByteString segmentedByteString, int i) {
        int i2;
        Intrinsics.checkParameterIsNotNull(segmentedByteString, "$this$commonInternalGet");
        -Util.checkOffsetAndCount((long) segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length - 1], (long) i, 1);
        int segment = segment(segmentedByteString, i);
        if (segment == 0) {
            i2 = 0;
        } else {
            i2 = segmentedByteString.getDirectory$okio()[segment - 1];
        }
        return segmentedByteString.getSegments$okio()[segment][(i - i2) + segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + segment]];
    }

    public static final int commonGetSize(@NotNull SegmentedByteString segmentedByteString) {
        Intrinsics.checkParameterIsNotNull(segmentedByteString, "$this$commonGetSize");
        return segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length - 1];
    }

    @NotNull
    public static final byte[] commonToByteArray(@NotNull SegmentedByteString segmentedByteString) {
        Intrinsics.checkParameterIsNotNull(segmentedByteString, "$this$commonToByteArray");
        byte[] bArr = new byte[segmentedByteString.size()];
        int length = segmentedByteString.getSegments$okio().length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int i4 = segmentedByteString.getDirectory$okio()[length + i];
            int i5 = segmentedByteString.getDirectory$okio()[i];
            i2 = i5 - i2;
            ArraysKt___ArraysJvmKt.copyInto(segmentedByteString.getSegments$okio()[i], bArr, i3, i4, i4 + i2);
            i3 += i2;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    public static final boolean commonRangeEquals(@NotNull SegmentedByteString segmentedByteString, int i, @NotNull ByteString byteString, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(segmentedByteString, "$this$commonRangeEquals");
        Intrinsics.checkParameterIsNotNull(byteString, SEARCH_RESULT.OTHER);
        if (i >= 0) {
            if (i <= segmentedByteString.size() - i3) {
                i3 += i;
                int segment = segment(segmentedByteString, i);
                while (i < i3) {
                    int i4;
                    if (segment == 0) {
                        i4 = 0;
                    } else {
                        i4 = segmentedByteString.getDirectory$okio()[segment - 1];
                    }
                    int i5 = segmentedByteString.getDirectory$okio()[segment] - i4;
                    i5 = Math.min(i3, i5 + i4) - i;
                    if (!byteString.rangeEquals(i2, segmentedByteString.getSegments$okio()[segment], segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + segment] + (i - i4), i5)) {
                        return false;
                    }
                    i2 += i5;
                    i += i5;
                    segment++;
                }
                return true;
            }
        }
        return false;
    }

    public static final boolean commonRangeEquals(@NotNull SegmentedByteString segmentedByteString, int i, @NotNull byte[] bArr, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(segmentedByteString, "$this$commonRangeEquals");
        Intrinsics.checkParameterIsNotNull(bArr, SEARCH_RESULT.OTHER);
        if (i >= 0 && i <= segmentedByteString.size() - i3 && i2 >= 0) {
            if (i2 <= bArr.length - i3) {
                i3 += i;
                int segment = segment(segmentedByteString, i);
                while (i < i3) {
                    int i4;
                    if (segment == 0) {
                        i4 = 0;
                    } else {
                        i4 = segmentedByteString.getDirectory$okio()[segment - 1];
                    }
                    int i5 = segmentedByteString.getDirectory$okio()[segment] - i4;
                    i5 = Math.min(i3, i5 + i4) - i;
                    if (!-Util.arrayRangeEquals(segmentedByteString.getSegments$okio()[segment], segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + segment] + (i - i4), bArr, i2, i5)) {
                        return false;
                    }
                    i2 += i5;
                    i += i5;
                    segment++;
                }
                return true;
            }
        }
        return false;
    }

    public static final boolean commonEquals(@NotNull SegmentedByteString segmentedByteString, @Nullable Object obj) {
        Intrinsics.checkParameterIsNotNull(segmentedByteString, "$this$commonEquals");
        if (obj == segmentedByteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == segmentedByteString.size() && segmentedByteString.rangeEquals(0, byteString, 0, segmentedByteString.size()) != null) {
                return true;
            }
        }
        return false;
    }

    public static final int commonHashCode(@NotNull SegmentedByteString segmentedByteString) {
        Intrinsics.checkParameterIsNotNull(segmentedByteString, "$this$commonHashCode");
        int hashCode$okio = segmentedByteString.getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        hashCode$okio = segmentedByteString.getSegments$okio().length;
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (i < hashCode$okio) {
            int i4 = segmentedByteString.getDirectory$okio()[hashCode$okio + i];
            int i5 = segmentedByteString.getDirectory$okio()[i];
            byte[] bArr = segmentedByteString.getSegments$okio()[i];
            i3 = (i5 - i3) + i4;
            while (i4 < i3) {
                i2 = (i2 * 31) + bArr[i4];
                i4++;
            }
            i++;
            i3 = i5;
        }
        segmentedByteString.setHashCode$okio(i2);
        return i2;
    }

    public static final void commonWrite(@NotNull SegmentedByteString segmentedByteString, @NotNull Buffer buffer, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(segmentedByteString, "$this$commonWrite");
        Intrinsics.checkParameterIsNotNull(buffer, "buffer");
        i2 += i;
        int segment = segment(segmentedByteString, i);
        while (i < i2) {
            int i3;
            if (segment == 0) {
                i3 = 0;
            } else {
                i3 = segmentedByteString.getDirectory$okio()[segment - 1];
            }
            int i4 = segmentedByteString.getDirectory$okio()[segment] - i3;
            i4 = Math.min(i2, i4 + i3) - i;
            int i5 = segmentedByteString.getDirectory$okio()[segmentedByteString.getSegments$okio().length + segment] + (i - i3);
            Segment segment2 = new Segment(segmentedByteString.getSegments$okio()[segment], i5, i5 + i4, true, false);
            Segment segment3 = buffer.head;
            if (segment3 == null) {
                segment2.prev = segment2;
                segment2.next = segment2.prev;
                buffer.head = segment2.next;
            } else {
                if (segment3 == null) {
                    Intrinsics.throwNpe();
                }
                segment3 = segment3.prev;
                if (segment3 == null) {
                    Intrinsics.throwNpe();
                }
                segment3.push(segment2);
            }
            i += i4;
            segment++;
        }
        buffer.setSize$okio(buffer.size() + ((long) segmentedByteString.size()));
    }
}
