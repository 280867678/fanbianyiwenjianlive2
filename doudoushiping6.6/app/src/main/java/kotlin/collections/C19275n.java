package kotlin.collections;

import android.support.p014f.C0460a;
import com.amazonaws.services.p092s3.internal.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.AbstractC19145ae;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.C19159ao;
import kotlin.C19163ar;
import kotlin.C19169av;
import kotlin.C19175az;
import kotlin.C19189bf;
import kotlin.Pair;
import kotlin.collections.unsigned.C19310a;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19517a;
import kotlin.p505i.C19455o;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000H\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a1\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0003H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u0007\u001a\u00020\b\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0003H\u0001¢\u0006\u0004\b\t\u0010\n\u001a?\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u00032\n\u0010\r\u001a\u00060\u000ej\u0002`\u000f2\u0010\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a+\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0015\"\u0004\b\u0000\u0010\u0002*\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u00030\u0003¢\u0006\u0002\u0010\u0016\u001a8\u0010\u0017\u001a\u0002H\u0018\"\u0010\b\u0000\u0010\u0019*\u0006\u0012\u0002\b\u00030\u0003*\u0002H\u0018\"\u0004\b\u0001\u0010\u0018*\u0002H\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00180\u001bH\u0087\b¢\u0006\u0002\u0010\u001c\u001a)\u0010\u001d\u001a\u00020\u0001*\b\u0012\u0002\b\u0003\u0018\u00010\u0003H\u0087\b\u0082\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0001\u001a\u0004\b\u0003\u0010\u0000¢\u0006\u0002\u0010\u001e\u001aG\u0010\u001f\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00180\u00150 \"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0018*\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00180 0\u0003¢\u0006\u0002\u0010!¨\u0006\""}, m10020e = {"contentDeepEqualsImpl", "", C0460a.f1912er, "", "other", "contentDeepEquals", "([Ljava/lang/Object;[Ljava/lang/Object;)Z", "contentDeepToStringImpl", "", "contentDeepToString", "([Ljava/lang/Object;)Ljava/lang/String;", "contentDeepToStringInternal", "", "result", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "processed", "", "contentDeepToStringInternal$ArraysKt__ArraysKt", "([Ljava/lang/Object;Ljava/lang/StringBuilder;Ljava/util/List;)V", "flatten", "", "([[Ljava/lang/Object;)Ljava/util/List;", "ifEmpty", "R", "C", "defaultValue", "Lkotlin/Function0;", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "isNullOrEmpty", "([Ljava/lang/Object;)Z", "unzip", "Lkotlin/Pair;", "([Lkotlin/Pair;)Lkotlin/Pair;", "kotlin-stdlib"}, m10019f = "kotlin/collections/ArraysKt", m10017h = 1)
/* renamed from: kotlin.collections.n */
/* loaded from: classes.dex */
public class C19275n extends C19274m {
    @AbstractC21186d
    /* renamed from: a */
    public static final <T> List<T> m13530a(@AbstractC21186d T[][] flatten) {
        C19563ae.m10736f(flatten, "$this$flatten");
        int i = 0;
        for (T[] tArr : flatten) {
            i += tArr.length;
        }
        ArrayList arrayList = new ArrayList(i);
        for (T[] tArr2 : flatten) {
            C19309u.m14044a((Collection) arrayList, (Object[]) tArr2);
        }
        return arrayList;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T, R> Pair<List<T>, List<R>> m13531a(@AbstractC21186d Pair<? extends T, ? extends R>[] unzip) {
        C19563ae.m10736f(unzip, "$this$unzip");
        ArrayList arrayList = new ArrayList(unzip.length);
        ArrayList arrayList2 = new ArrayList(unzip.length);
        for (Pair<? extends T, ? extends R> pair : unzip) {
            arrayList.add(pair.getFirst());
            arrayList2.add(pair.getSecond());
        }
        return C19159ao.m14466a(arrayList, arrayList2);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: d */
    private static final boolean m13528d(@AbstractC21187e Object[] objArr) {
        if (objArr != null) {
            if (!(objArr.length == 0)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Incorrect types in method signature: <C:[Ljava/lang/Object;:TR;R:Ljava/lang/Object;>(TC;Lkotlin/jvm/a/a<+TR;>;)TR; */
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: a */
    private static final Object m13533a(Object[] objArr, AbstractC19517a aVar) {
        return objArr.length == 0 ? aVar.invoke() : objArr;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19145ae
    @AbstractC19544e(m10785a = "contentDeepEquals")
    /* renamed from: a */
    public static final <T> boolean m13532a(@AbstractC21186d T[] contentDeepEqualsImpl, @AbstractC21186d T[] other) {
        C19563ae.m10736f(contentDeepEqualsImpl, "$this$contentDeepEqualsImpl");
        C19563ae.m10736f(other, "other");
        if (contentDeepEqualsImpl == other) {
            return true;
        }
        if (contentDeepEqualsImpl.length != other.length) {
            return false;
        }
        int length = contentDeepEqualsImpl.length;
        for (int i = 0; i < length; i++) {
            T t = contentDeepEqualsImpl[i];
            T t2 = other[i];
            if (t != t2) {
                if (t == null || t2 == null) {
                    return false;
                }
                if (!(t instanceof Object[]) || !(t2 instanceof Object[])) {
                    if (!(t instanceof byte[]) || !(t2 instanceof byte[])) {
                        if (!(t instanceof short[]) || !(t2 instanceof short[])) {
                            if (!(t instanceof int[]) || !(t2 instanceof int[])) {
                                if (!(t instanceof long[]) || !(t2 instanceof long[])) {
                                    if (!(t instanceof float[]) || !(t2 instanceof float[])) {
                                        if (!(t instanceof double[]) || !(t2 instanceof double[])) {
                                            if (!(t instanceof char[]) || !(t2 instanceof char[])) {
                                                if (!(t instanceof boolean[]) || !(t2 instanceof boolean[])) {
                                                    if (!(t instanceof C19163ar) || !(t2 instanceof C19163ar)) {
                                                        if (!(t instanceof C19189bf) || !(t2 instanceof C19189bf)) {
                                                            if (!(t instanceof C19169av) || !(t2 instanceof C19169av)) {
                                                                if (!(t instanceof C19175az) || !(t2 instanceof C19175az)) {
                                                                    if (!C19563ae.m10758a(t, t2)) {
                                                                        return false;
                                                                    }
                                                                } else if (!C19310a.m11909a(((C19175az) t).m14225d(), ((C19175az) t2).m14225d())) {
                                                                    return false;
                                                                }
                                                            } else if (!C19310a.m11935a(((C19169av) t).m14305d(), ((C19169av) t2).m14305d())) {
                                                                return false;
                                                            }
                                                        } else if (!C19310a.m11877a(((C19189bf) t).m14097d(), ((C19189bf) t2).m14097d())) {
                                                            return false;
                                                        }
                                                    } else if (!C19310a.m11960a(((C19163ar) t).m14383d(), ((C19163ar) t2).m14383d())) {
                                                        return false;
                                                    }
                                                } else if (!Arrays.equals((boolean[]) t, (boolean[]) t2)) {
                                                    return false;
                                                }
                                            } else if (!Arrays.equals((char[]) t, (char[]) t2)) {
                                                return false;
                                            }
                                        } else if (!Arrays.equals((double[]) t, (double[]) t2)) {
                                            return false;
                                        }
                                    } else if (!Arrays.equals((float[]) t, (float[]) t2)) {
                                        return false;
                                    }
                                } else if (!Arrays.equals((long[]) t, (long[]) t2)) {
                                    return false;
                                }
                            } else if (!Arrays.equals((int[]) t, (int[]) t2)) {
                                return false;
                            }
                        } else if (!Arrays.equals((short[]) t, (short[]) t2)) {
                            return false;
                        }
                    } else if (!Arrays.equals((byte[]) t, (byte[]) t2)) {
                        return false;
                    }
                } else if (!C19273l.m13532a((Object[]) t, (Object[]) t2)) {
                    return false;
                }
            }
        }
        return true;
    }

    @AbstractC19145ae
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19544e(m10785a = "contentDeepToString")
    /* renamed from: c */
    public static final <T> String m13529c(@AbstractC21186d T[] contentDeepToStringImpl) {
        C19563ae.m10736f(contentDeepToStringImpl, "$this$contentDeepToStringImpl");
        StringBuilder sb = new StringBuilder((C19455o.m11069d(contentDeepToStringImpl.length, 429496729) * 5) + 2);
        m13534a(contentDeepToStringImpl, sb, new ArrayList());
        String sb2 = sb.toString();
        C19563ae.m10749b(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    /* renamed from: a */
    private static final <T> void m13534a(@AbstractC21186d T[] tArr, StringBuilder sb, List<Object[]> list) {
        if (list.contains(tArr)) {
            sb.append("[...]");
            return;
        }
        list.add(tArr);
        sb.append('[');
        int length = tArr.length;
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                sb.append(", ");
            }
            T t = tArr[i];
            if (t == null) {
                sb.append(Constants.f8361n);
            } else if (t instanceof Object[]) {
                m13534a((Object[]) t, sb, list);
            } else if (t instanceof byte[]) {
                String arrays = Arrays.toString((byte[]) t);
                C19563ae.m10749b(arrays, "java.util.Arrays.toString(this)");
                sb.append(arrays);
            } else if (t instanceof short[]) {
                String arrays2 = Arrays.toString((short[]) t);
                C19563ae.m10749b(arrays2, "java.util.Arrays.toString(this)");
                sb.append(arrays2);
            } else if (t instanceof int[]) {
                String arrays3 = Arrays.toString((int[]) t);
                C19563ae.m10749b(arrays3, "java.util.Arrays.toString(this)");
                sb.append(arrays3);
            } else if (t instanceof long[]) {
                String arrays4 = Arrays.toString((long[]) t);
                C19563ae.m10749b(arrays4, "java.util.Arrays.toString(this)");
                sb.append(arrays4);
            } else if (t instanceof float[]) {
                String arrays5 = Arrays.toString((float[]) t);
                C19563ae.m10749b(arrays5, "java.util.Arrays.toString(this)");
                sb.append(arrays5);
            } else if (t instanceof double[]) {
                String arrays6 = Arrays.toString((double[]) t);
                C19563ae.m10749b(arrays6, "java.util.Arrays.toString(this)");
                sb.append(arrays6);
            } else if (t instanceof char[]) {
                String arrays7 = Arrays.toString((char[]) t);
                C19563ae.m10749b(arrays7, "java.util.Arrays.toString(this)");
                sb.append(arrays7);
            } else if (t instanceof boolean[]) {
                String arrays8 = Arrays.toString((boolean[]) t);
                C19563ae.m10749b(arrays8, "java.util.Arrays.toString(this)");
                sb.append(arrays8);
            } else if (t instanceof C19163ar) {
                sb.append(C19310a.m11676l(((C19163ar) t).m14383d()));
            } else if (t instanceof C19189bf) {
                sb.append(C19310a.m11670l(((C19189bf) t).m14097d()));
            } else if (t instanceof C19169av) {
                sb.append(C19310a.m11674l(((C19169av) t).m14305d()));
            } else if (t instanceof C19175az) {
                sb.append(C19310a.m11672l(((C19175az) t).m14225d()));
            } else {
                sb.append(t.toString());
            }
        }
        sb.append(']');
        list.remove(C19309u.m11543a((List) list));
    }
}
