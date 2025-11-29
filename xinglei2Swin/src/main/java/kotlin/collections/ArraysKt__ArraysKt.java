package kotlin.collections;

import com.amazonaws.services.s3.internal.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.TuplesKt;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShortArray;
import kotlin.collections.unsigned.UArraysKt;
import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a5\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\f\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0018\u00010\u00032\u0010\u0010\u0004\u001a\f\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0018\u00010\u0003H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u0007\u001a\u00020\b\"\u0004\b\u0000\u0010\u0002*\f\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0018\u00010\u0003H\u0001¢\u0006\u0004\b\t\u0010\n\u001a?\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u00032\n\u0010\r\u001a\u00060\u000ej\u0002`\u000f2\u0010\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a+\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0015\"\u0004\b\u0000\u0010\u0002*\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u00030\u0003¢\u0006\u0002\u0010\u0016\u001a;\u0010\u0017\u001a\u0002H\u0018\"\u0010\b\u0000\u0010\u0019*\u0006\u0012\u0002\b\u00030\u0003*\u0002H\u0018\"\u0004\b\u0001\u0010\u0018*\u0002H\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00180\u001bH\bø\u0001\u0000¢\u0006\u0002\u0010\u001c\u001a)\u0010\u001d\u001a\u00020\u0001*\b\u0012\u0002\b\u0003\u0018\u00010\u0003H\b\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0001\u001a\u0004\b\u0003\u0010\u0000¢\u0006\u0002\u0010\u001e\u001aG\u0010\u001f\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00180\u00150 \"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0018*\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00180 0\u0003¢\u0006\u0002\u0010!\u0002\u0007\n\u0005\b20\u0001¨\u0006\""}, d2 = {"contentDeepEqualsImpl", "", "T", "", "other", "contentDeepEquals", "([Ljava/lang/Object;[Ljava/lang/Object;)Z", "contentDeepToStringImpl", "", "contentDeepToString", "([Ljava/lang/Object;)Ljava/lang/String;", "contentDeepToStringInternal", "", "result", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "processed", "", "contentDeepToStringInternal$ArraysKt__ArraysKt", "([Ljava/lang/Object;Ljava/lang/StringBuilder;Ljava/util/List;)V", "flatten", "", "([[Ljava/lang/Object;)Ljava/util/List;", "ifEmpty", "R", "C", "defaultValue", "Lkotlin/Function0;", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "isNullOrEmpty", "([Ljava/lang/Object;)Z", "unzip", "Lkotlin/Pair;", "([Lkotlin/Pair;)Lkotlin/Pair;", "kotlin-stdlib"}, k = 5, mv = {1, 4, 0}, xi = 1, xs = "kotlin/collections/ArraysKt")
class ArraysKt__ArraysKt extends ArraysKt__ArraysJVMKt {
    @NotNull
    public static final <T, R> Pair<List<T>, List<R>> unzip(@NotNull Pair<? extends T, ? extends R>[] pairArr) {
        Intrinsics.checkNotNullParameter(pairArr, "$this$unzip");
        ArrayList arrayList = new ArrayList(pairArr.length);
        ArrayList arrayList2 = new ArrayList(pairArr.length);
        for (Pair pair : pairArr) {
            arrayList.add(pair.getFirst());
            arrayList2.add(pair.getSecond());
        }
        return TuplesKt.to(arrayList, arrayList2);
    }

    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final boolean isNullOrEmpty(Object[] objArr) {
        if (objArr != null) {
            if ((objArr.length == null ? 1 : null) == null) {
                return false;
            }
        }
        return true;
    }

    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final <C extends 
/*
Method generation error in method: kotlin.collections.ArraysKt__ArraysKt.ifEmpty(java.lang.Object[], kotlin.jvm.functions.Function0):R
java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:410)
	at jadx.core.dex.info.ClassInfo.extCls(ClassInfo.java:58)
	at jadx.core.codegen.ClassGen.useClass(ClassGen.java:448)
	at jadx.core.codegen.ClassGen.addGenericMap(ClassGen.java:211)
	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:90)
	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:321)
	at jadx.core.codegen.ClassGen.addMethods(ClassGen.java:267)
	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:230)
	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:120)
	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:85)
	at jadx.core.codegen.CodeGen.visit(CodeGen.java:19)
	at jadx.core.ProcessClass.process(ProcessClass.java:40)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)

*/

    @SinceKotlin(version = "1.3")
    @PublishedApi
    @JvmName(name = "contentDeepEquals")
    public static final <T> boolean contentDeepEquals(@Nullable T[] tArr, @Nullable T[] tArr2) {
        if (tArr == tArr2) {
            return true;
        }
        if (!(tArr == null || tArr2 == null)) {
            if (tArr.length == tArr2.length) {
                int length = tArr.length;
                for (int i = 0; i < length; i++) {
                    Object obj = tArr[i];
                    Object obj2 = tArr2[i];
                    if (obj != obj2) {
                        if (obj != null) {
                            if (obj2 != null) {
                                if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                                    if (!contentDeepEquals((Object[]) obj, (Object[]) obj2)) {
                                        return false;
                                    }
                                } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                                    if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                                        return false;
                                    }
                                } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                                    if (!Arrays.equals((short[]) obj, (short[]) obj2)) {
                                        return false;
                                    }
                                } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                                    if (!Arrays.equals((int[]) obj, (int[]) obj2)) {
                                        return false;
                                    }
                                } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                                    if (!Arrays.equals((long[]) obj, (long[]) obj2)) {
                                        return false;
                                    }
                                } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                                    if (!Arrays.equals((float[]) obj, (float[]) obj2)) {
                                        return false;
                                    }
                                } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                                    if (!Arrays.equals((double[]) obj, (double[]) obj2)) {
                                        return false;
                                    }
                                } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                                    if (!Arrays.equals((char[]) obj, (char[]) obj2)) {
                                        return false;
                                    }
                                } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                                    if (!Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                                        return false;
                                    }
                                } else if ((obj instanceof UByteArray) && (obj2 instanceof UByteArray)) {
                                    if (!UArraysKt.contentEquals-kV0jMPg(((UByteArray) obj).unbox-impl(), ((UByteArray) obj2).unbox-impl())) {
                                        return false;
                                    }
                                } else if ((obj instanceof UShortArray) && (obj2 instanceof UShortArray)) {
                                    if (!UArraysKt.contentEquals-FGO6Aew(((UShortArray) obj).unbox-impl(), ((UShortArray) obj2).unbox-impl())) {
                                        return false;
                                    }
                                } else if ((obj instanceof UIntArray) && (obj2 instanceof UIntArray)) {
                                    if (!UArraysKt.contentEquals-KJPZfPQ(((UIntArray) obj).unbox-impl(), ((UIntArray) obj2).unbox-impl())) {
                                        return false;
                                    }
                                } else if ((obj instanceof ULongArray) && (obj2 instanceof ULongArray)) {
                                    if (!UArraysKt.contentEquals-lec5QzE(((ULongArray) obj).unbox-impl(), ((ULongArray) obj2).unbox-impl())) {
                                        return false;
                                    }
                                } else if ((Intrinsics.areEqual(obj, obj2) ^ 1) != 0) {
                                    return false;
                                }
                            }
                        }
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    @NotNull
    @JvmName(name = "contentDeepToString")
    public static final <T> String contentDeepToString(@Nullable T[] tArr) {
        if (tArr == null) {
            return Constants.NULL_VERSION_ID;
        }
        StringBuilder stringBuilder = new StringBuilder((RangesKt.coerceAtMost(tArr.length, 429496729) * 5) + 2);
        contentDeepToStringInternal$ArraysKt__ArraysKt(tArr, stringBuilder, new ArrayList());
        tArr = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(tArr, "StringBuilder(capacity).…builderAction).toString()");
        return tArr;
    }

    private static final <T> void contentDeepToStringInternal$ArraysKt__ArraysKt(T[] tArr, StringBuilder stringBuilder, List<Object[]> list) {
        if (list.contains(tArr)) {
            stringBuilder.append("[...]");
            return;
        }
        list.add(tArr);
        stringBuilder.append('[');
        int length = tArr.length;
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                stringBuilder.append(", ");
            }
            Object obj = tArr[i];
            if (obj == null) {
                stringBuilder.append(Constants.NULL_VERSION_ID);
            } else if (obj instanceof Object[]) {
                contentDeepToStringInternal$ArraysKt__ArraysKt((Object[]) obj, stringBuilder, list);
            } else {
                String str = "java.util.Arrays.toString(this)";
                String arrays;
                if (obj instanceof byte[]) {
                    arrays = Arrays.toString((byte[]) obj);
                    Intrinsics.checkNotNullExpressionValue(arrays, str);
                    stringBuilder.append(arrays);
                } else if (obj instanceof short[]) {
                    arrays = Arrays.toString((short[]) obj);
                    Intrinsics.checkNotNullExpressionValue(arrays, str);
                    stringBuilder.append(arrays);
                } else if (obj instanceof int[]) {
                    arrays = Arrays.toString((int[]) obj);
                    Intrinsics.checkNotNullExpressionValue(arrays, str);
                    stringBuilder.append(arrays);
                } else if (obj instanceof long[]) {
                    arrays = Arrays.toString((long[]) obj);
                    Intrinsics.checkNotNullExpressionValue(arrays, str);
                    stringBuilder.append(arrays);
                } else if (obj instanceof float[]) {
                    arrays = Arrays.toString((float[]) obj);
                    Intrinsics.checkNotNullExpressionValue(arrays, str);
                    stringBuilder.append(arrays);
                } else if (obj instanceof double[]) {
                    arrays = Arrays.toString((double[]) obj);
                    Intrinsics.checkNotNullExpressionValue(arrays, str);
                    stringBuilder.append(arrays);
                } else if (obj instanceof char[]) {
                    arrays = Arrays.toString((char[]) obj);
                    Intrinsics.checkNotNullExpressionValue(arrays, str);
                    stringBuilder.append(arrays);
                } else if (obj instanceof boolean[]) {
                    arrays = Arrays.toString((boolean[]) obj);
                    Intrinsics.checkNotNullExpressionValue(arrays, str);
                    stringBuilder.append(arrays);
                } else {
                    long[] jArr = null;
                    if (obj instanceof UByteArray) {
                        byte[] unbox-impl;
                        UByteArray uByteArray = (UByteArray) obj;
                        if (uByteArray != null) {
                            unbox-impl = uByteArray.unbox-impl();
                        }
                        stringBuilder.append(UArraysKt.contentToString-2csIQuQ(unbox-impl));
                    } else if (obj instanceof UShortArray) {
                        short[] unbox-impl2;
                        UShortArray uShortArray = (UShortArray) obj;
                        if (uShortArray != null) {
                            unbox-impl2 = uShortArray.unbox-impl();
                        }
                        stringBuilder.append(UArraysKt.contentToString-d-6D3K8(unbox-impl2));
                    } else if (obj instanceof UIntArray) {
                        int[] unbox-impl3;
                        UIntArray uIntArray = (UIntArray) obj;
                        if (uIntArray != null) {
                            unbox-impl3 = uIntArray.unbox-impl();
                        }
                        stringBuilder.append(UArraysKt.contentToString-XUkPCBk(unbox-impl3));
                    } else if (obj instanceof ULongArray) {
                        ULongArray uLongArray = (ULongArray) obj;
                        if (uLongArray != null) {
                            jArr = uLongArray.unbox-impl();
                        }
                        stringBuilder.append(UArraysKt.contentToString-uLth9ew(jArr));
                    } else {
                        stringBuilder.append(obj.toString());
                    }
                }
            }
        }
        stringBuilder.append(93);
        list.remove(CollectionsKt.getLastIndex(list));
    }

    @NotNull
    public static final <T> List<T> flatten(@NotNull T[][] tArr) {
        Intrinsics.checkNotNullParameter(tArr, "$this$flatten");
        int i = 0;
        for (T[] length : tArr) {
            i += length.length;
        }
        Object arrayList = new ArrayList(i);
        for (Object[] addAll : tArr) {
            CollectionsKt.addAll(arrayList, addAll);
        }
        return arrayList;
    }
}
