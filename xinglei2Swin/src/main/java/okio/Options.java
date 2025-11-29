package okio;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004:\u0001\u0015B\u001f\b\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0011\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000eH\u0002R\u001e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0006X\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u000e8VX\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lokio/Options;", "Lkotlin/collections/AbstractList;", "Lokio/ByteString;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "byteStrings", "", "trie", "", "([Lokio/ByteString;[I)V", "getByteStrings$okio", "()[Lokio/ByteString;", "[Lokio/ByteString;", "size", "", "getSize", "()I", "getTrie$okio", "()[I", "get", "index", "Companion", "okio"}, k = 1, mv = {1, 1, 16})
public final class Options extends AbstractList<ByteString> implements RandomAccess {
    public static final Companion Companion = new Companion();
    @NotNull
    private final ByteString[] byteStrings;
    @NotNull
    private final int[] trie;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JT\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0002J!\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u0016\"\u00020\u0010H\u0007¢\u0006\u0002\u0010\u0017R\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00058BX\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lokio/Options$Companion;", "", "()V", "intCount", "", "Lokio/Buffer;", "getIntCount", "(Lokio/Buffer;)J", "buildTrieRecursive", "", "nodeOffset", "node", "byteStringOffset", "", "byteStrings", "", "Lokio/ByteString;", "fromIndex", "toIndex", "indexes", "of", "Lokio/Options;", "", "([Lokio/ByteString;)Lokio/Options;", "okio"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final Options of(@NotNull ByteString... byteStringArr) {
            Object obj = byteStringArr;
            Intrinsics.checkParameterIsNotNull(obj, "byteStrings");
            int i = 0;
            if ((obj.length == 0 ? 1 : null) != null) {
                return new Options(new ByteString[0], new int[]{0, -1});
            }
            int i2;
            int i3;
            List toMutableList = ArraysKt___ArraysKt.toMutableList(byteStringArr);
            CollectionsKt__MutableCollectionsJVMKt.sort(toMutableList);
            Collection arrayList = new ArrayList(obj.length);
            for (Object obj2 : obj) {
                arrayList.add(Integer.valueOf(-1));
            }
            Object[] toArray = arrayList.toArray(new Integer[0]);
            if (toArray != null) {
                Integer[] numArr = (Integer[]) toArray;
                List mutableListOf = CollectionsKt__CollectionsKt.mutableListOf((Integer[]) Arrays.copyOf(numArr, numArr.length));
                int length = obj.length;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length) {
                    int i6 = i5 + 1;
                    mutableListOf.set(CollectionsKt__CollectionsKt.binarySearch$default(toMutableList, obj[i4], 0, 0, 6, null), Integer.valueOf(i5));
                    i4++;
                    i5 = i6;
                }
                if ((((ByteString) toMutableList.get(0)).size() > 0 ? 1 : null) != null) {
                    int i7 = 0;
                    while (i7 < toMutableList.size()) {
                        ByteString byteString = (ByteString) toMutableList.get(i7);
                        i2 = i7 + 1;
                        int i8 = i2;
                        while (i8 < toMutableList.size()) {
                            ByteString byteString2 = (ByteString) toMutableList.get(i8);
                            if (!byteString2.startsWith(byteString)) {
                                break;
                            }
                            if ((byteString2.size() != byteString.size() ? 1 : null) == null) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("duplicate option: ");
                                stringBuilder.append(byteString2);
                                throw new IllegalArgumentException(stringBuilder.toString().toString());
                            } else if (((Number) mutableListOf.get(i8)).intValue() > ((Number) mutableListOf.get(i7)).intValue()) {
                                toMutableList.remove(i8);
                                mutableListOf.remove(i8);
                            } else {
                                i8++;
                            }
                        }
                        i7 = i2;
                    }
                    Buffer buffer = new Buffer();
                    buildTrieRecursive$default(this, 0, buffer, 0, toMutableList, 0, 0, mutableListOf, 53, null);
                    int[] iArr = new int[((int) getIntCount(buffer))];
                    while (!buffer.exhausted()) {
                        i3 = i + 1;
                        iArr[i] = buffer.readInt();
                        i = i3;
                    }
                    obj = Arrays.copyOf(obj, obj.length);
                    Intrinsics.checkExpressionValueIsNotNull(obj, "java.util.Arrays.copyOf(this, size)");
                    return new Options((ByteString[]) obj, iArr);
                }
                Companion companion = this;
                throw new IllegalArgumentException("the empty byte string is not a supported option".toString());
            }
            companion = this;
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }

        static /* synthetic */ void buildTrieRecursive$default(Companion companion, long j, Buffer buffer, int i, List list, int i2, int i3, List list2, int i4, Object obj) {
            companion.buildTrieRecursive((i4 & 1) != 0 ? 0 : j, buffer, (i4 & 4) != 0 ? 0 : i, list, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? list.size() : i3, list2);
        }

        private final void buildTrieRecursive(long j, Buffer buffer, int i, List<? extends ByteString> list, int i2, int i3, List<Integer> list2) {
            Companion companion = this;
            Buffer buffer2 = buffer;
            int i4 = i;
            List<? extends ByteString> list3 = list;
            int i5 = i2;
            int i6 = i3;
            List<Integer> list4 = list2;
            String str = "Failed requirement.";
            if ((i5 < i6 ? 1 : null) != null) {
                int i7;
                int i8 = i5;
                while (i8 < i6) {
                    if ((((ByteString) list3.get(i8)).size() >= i4 ? 1 : null) != null) {
                        i8++;
                    } else {
                        throw new IllegalArgumentException(str.toString());
                    }
                }
                ByteString byteString = (ByteString) list.get(i2);
                ByteString byteString2 = (ByteString) list3.get(i6 - 1);
                if (i4 == byteString.size()) {
                    i8 = ((Number) list4.get(i5)).intValue();
                    i5++;
                    i7 = i5;
                    i5 = i8;
                    byteString = (ByteString) list3.get(i5);
                } else {
                    i7 = i5;
                    i5 = -1;
                }
                int i9;
                if (byteString.getByte(i4) != byteString2.getByte(i4)) {
                    int i10;
                    int i11 = 1;
                    for (i10 = i7 + 1; i10 < i6; i10++) {
                        if (((ByteString) list3.get(i10 - 1)).getByte(i4) != ((ByteString) list3.get(i10)).getByte(i4)) {
                            i11++;
                        }
                    }
                    long intCount = ((j + getIntCount(buffer2)) + ((long) 2)) + ((long) (i11 * 2));
                    buffer2.writeInt(i11);
                    buffer2.writeInt(i5);
                    i5 = i7;
                    while (i5 < i6) {
                        byte b = ((ByteString) list3.get(i5)).getByte(i4);
                        if (i5 == i7 || b != ((ByteString) list3.get(i5 - 1)).getByte(i4)) {
                            buffer2.writeInt(b & 255);
                        }
                        i5++;
                    }
                    Buffer buffer3 = new Buffer();
                    while (i7 < i6) {
                        int i12;
                        Buffer buffer4;
                        byte b2 = ((ByteString) list3.get(i7)).getByte(i4);
                        i10 = i7 + 1;
                        for (i11 = i10; i11 < i6; i11++) {
                            if (b2 != ((ByteString) list3.get(i11)).getByte(i4)) {
                                i9 = i11;
                                break;
                            }
                        }
                        i9 = i6;
                        if (i10 == i9 && i4 + 1 == ((ByteString) list3.get(i7)).size()) {
                            buffer2.writeInt(((Number) list4.get(i7)).intValue());
                            i12 = i9;
                            buffer4 = buffer3;
                        } else {
                            buffer2.writeInt(((int) (intCount + getIntCount(buffer3))) * -1);
                            i12 = i9;
                            buffer4 = buffer3;
                            buildTrieRecursive(intCount, buffer3, i4 + 1, list, i7, i9, list2);
                        }
                        buffer3 = buffer4;
                        i7 = i12;
                    }
                    buffer2.writeAll(buffer3);
                    return;
                }
                int min = Math.min(byteString.size(), byteString2.size());
                i9 = i4;
                int i13 = 0;
                while (i9 < min && byteString.getByte(i9) == byteString2.getByte(i9)) {
                    i13++;
                    i9++;
                }
                long intCount2 = (((j + getIntCount(buffer2)) + ((long) 2)) + ((long) i13)) + 1;
                buffer2.writeInt(-i13);
                buffer2.writeInt(i5);
                int i14 = i4 + i13;
                while (i4 < i14) {
                    buffer2.writeInt(byteString.getByte(i4) & 255);
                    i4++;
                }
                if (i7 + 1 == i6) {
                    if ((i14 == ((ByteString) list3.get(i7)).size() ? 1 : null) != null) {
                        buffer2.writeInt(((Number) list4.get(i7)).intValue());
                        return;
                    }
                    throw new IllegalStateException("Check failed.".toString());
                }
                Source buffer5 = new Buffer();
                buffer2.writeInt(((int) (getIntCount(buffer5) + intCount2)) * -1);
                buildTrieRecursive(intCount2, buffer5, i14, list, i7, i3, list2);
                buffer2.writeAll(buffer5);
                return;
            }
            throw new IllegalArgumentException(str.toString());
        }

        private final long getIntCount(@NotNull Buffer buffer) {
            return buffer.size() / ((long) 4);
        }
    }

    @JvmStatic
    @NotNull
    public static final Options of(@NotNull ByteString... byteStringArr) {
        return Companion.of(byteStringArr);
    }

    public final /* bridge */ boolean contains(Object obj) {
        return obj instanceof ByteString ? contains((ByteString) obj) : null;
    }

    public /* bridge */ boolean contains(ByteString byteString) {
        return super.contains(byteString);
    }

    public final /* bridge */ int indexOf(Object obj) {
        return obj instanceof ByteString ? indexOf((ByteString) obj) : -1;
    }

    public /* bridge */ int indexOf(ByteString byteString) {
        return super.indexOf(byteString);
    }

    public final /* bridge */ int lastIndexOf(Object obj) {
        return obj instanceof ByteString ? lastIndexOf((ByteString) obj) : -1;
    }

    public /* bridge */ int lastIndexOf(ByteString byteString) {
        return super.lastIndexOf(byteString);
    }

    @NotNull
    public final ByteString[] getByteStrings$okio() {
        return this.byteStrings;
    }

    @NotNull
    public final int[] getTrie$okio() {
        return this.trie;
    }

    private Options(ByteString[] byteStringArr, int[] iArr) {
        this.byteStrings = byteStringArr;
        this.trie = iArr;
    }

    public int getSize() {
        return this.byteStrings.length;
    }

    @NotNull
    public ByteString get(int i) {
        return this.byteStrings[i];
    }
}
