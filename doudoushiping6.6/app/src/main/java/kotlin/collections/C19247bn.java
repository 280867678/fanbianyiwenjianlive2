package kotlin.collections;

import java.util.Arrays;
import java.util.NoSuchElementException;
import kotlin.AbstractC19199c;
import kotlin.AbstractC19432i;
import kotlin.AbstractC19741t;
import kotlin.C19161aq;
import kotlin.C19163ar;
import kotlin.C19167au;
import kotlin.C19169av;
import kotlin.C19173ay;
import kotlin.C19175az;
import kotlin.C19187be;
import kotlin.C19189bf;
import kotlin.DeprecationLevel;
import kotlin.jvm.AbstractC19547h;
import kotlin.jvm.internal.C19563ae;
import kotlin.random.AbstractC19648e;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19199c(m14071a = "Provided for binary compatibility", m14069c = DeprecationLevel.HIDDEN)
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0087\u0004ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u0003\u001a\u00020\u0004*\u00020\t2\u0006\u0010\u0006\u001a\u00020\tH\u0087\u0004ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0003\u001a\u00020\u0004*\u00020\f2\u0006\u0010\u0006\u001a\u00020\fH\u0087\u0004ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0003\u001a\u00020\u0004*\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000fH\u0087\u0004ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u0013*\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0012\u001a\u00020\u0013*\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0012\u001a\u00020\u0013*\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u0012\u001a\u00020\u0013*\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u001d*\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0016\u0010\u001c\u001a\u00020\u001d*\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u0016\u0010\u001c\u001a\u00020\u001d*\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u0016\u0010\u001c\u001a\u00020\u001d*\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b$\u0010%J\u001e\u0010&\u001a\u00020'*\u00020\u00052\u0006\u0010&\u001a\u00020(H\u0007ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\u001e\u0010&\u001a\u00020+*\u00020\t2\u0006\u0010&\u001a\u00020(H\u0007ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\u001e\u0010&\u001a\u00020.*\u00020\f2\u0006\u0010&\u001a\u00020(H\u0007ø\u0001\u0000¢\u0006\u0004\b/\u00100J\u001e\u0010&\u001a\u000201*\u00020\u000f2\u0006\u0010&\u001a\u00020(H\u0007ø\u0001\u0000¢\u0006\u0004\b2\u00103J\u001c\u00104\u001a\b\u0012\u0004\u0012\u00020'05*\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b6\u00107J\u001c\u00104\u001a\b\u0012\u0004\u0012\u00020+05*\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b8\u00109J\u001c\u00104\u001a\b\u0012\u0004\u0012\u00020.05*\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b:\u0010;J\u001c\u00104\u001a\b\u0012\u0004\u0012\u00020105*\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b<\u0010=\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006>"}, m10020e = {"Lkotlin/collections/UArraysKt;", "", "()V", "contentEquals", "", "Lkotlin/UByteArray;", "other", "contentEquals-kdPth3s", "([B[B)Z", "Lkotlin/UIntArray;", "contentEquals-ctEhBpI", "([I[I)Z", "Lkotlin/ULongArray;", "contentEquals-us8wMrg", "([J[J)Z", "Lkotlin/UShortArray;", "contentEquals-mazbYpA", "([S[S)Z", "contentHashCode", "", "contentHashCode-GBYM_sE", "([B)I", "contentHashCode--ajY-9A", "([I)I", "contentHashCode-QwZRm1k", "([J)I", "contentHashCode-rL5Bavg", "([S)I", "contentToString", "", "contentToString-GBYM_sE", "([B)Ljava/lang/String;", "contentToString--ajY-9A", "([I)Ljava/lang/String;", "contentToString-QwZRm1k", "([J)Ljava/lang/String;", "contentToString-rL5Bavg", "([S)Ljava/lang/String;", "random", "Lkotlin/UByte;", "Lkotlin/random/Random;", "random-oSF2wD8", "([BLkotlin/random/Random;)B", "Lkotlin/UInt;", "random-2D5oskM", "([ILkotlin/random/Random;)I", "Lkotlin/ULong;", "random-JzugnMA", "([JLkotlin/random/Random;)J", "Lkotlin/UShort;", "random-s5X_as8", "([SLkotlin/random/Random;)S", "toTypedArray", "", "toTypedArray-GBYM_sE", "([B)[Lkotlin/UByte;", "toTypedArray--ajY-9A", "([I)[Lkotlin/UInt;", "toTypedArray-QwZRm1k", "([J)[Lkotlin/ULong;", "toTypedArray-rL5Bavg", "([S)[Lkotlin/UShort;", "kotlin-stdlib"})
/* renamed from: kotlin.collections.bn */
/* loaded from: classes3.dex */
public final class C19247bn {

    /* renamed from: a */
    public static final C19247bn f59848a = new C19247bn();

    private C19247bn() {
    }

    @AbstractC19547h
    @AbstractC19432i
    /* renamed from: a */
    public static final int m13603a(@AbstractC21186d int[] random, @AbstractC21186d AbstractC19648e random2) {
        C19563ae.m10736f(random, "$this$random");
        C19563ae.m10736f(random2, "random");
        if (!C19169av.m14306c(random)) {
            return C19169av.m14317a(random, random2.mo10386b(C19169av.m14318a(random)));
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @AbstractC19547h
    @AbstractC19432i
    /* renamed from: a */
    public static final long m13600a(@AbstractC21186d long[] random, @AbstractC21186d AbstractC19648e random2) {
        C19563ae.m10736f(random, "$this$random");
        C19563ae.m10736f(random2, "random");
        if (!C19175az.m14226c(random)) {
            return C19175az.m14236a(random, random2.mo10386b(C19175az.m14237a(random)));
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @AbstractC19547h
    @AbstractC19432i
    /* renamed from: a */
    public static final byte m13606a(@AbstractC21186d byte[] random, @AbstractC21186d AbstractC19648e random2) {
        C19563ae.m10736f(random, "$this$random");
        C19563ae.m10736f(random2, "random");
        if (!C19163ar.m14384c(random)) {
            return C19163ar.m14393a(random, random2.mo10386b(C19163ar.m14395a(random)));
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @AbstractC19547h
    @AbstractC19432i
    /* renamed from: a */
    public static final short m13597a(@AbstractC21186d short[] random, @AbstractC21186d AbstractC19648e random2) {
        C19563ae.m10736f(random, "$this$random");
        C19563ae.m10736f(random2, "random");
        if (!C19189bf.m14098c(random)) {
            return C19189bf.m14108a(random, random2.mo10386b(C19189bf.m14109a(random)));
        }
        throw new NoSuchElementException("Array is empty.");
    }

    @AbstractC19547h
    @AbstractC19432i
    /* renamed from: a */
    public static final boolean m13602a(@AbstractC21186d int[] contentEquals, @AbstractC21186d int[] other) {
        C19563ae.m10736f(contentEquals, "$this$contentEquals");
        C19563ae.m10736f(other, "other");
        return Arrays.equals(contentEquals, other);
    }

    @AbstractC19547h
    @AbstractC19432i
    /* renamed from: a */
    public static final boolean m13599a(@AbstractC21186d long[] contentEquals, @AbstractC21186d long[] other) {
        C19563ae.m10736f(contentEquals, "$this$contentEquals");
        C19563ae.m10736f(other, "other");
        return Arrays.equals(contentEquals, other);
    }

    @AbstractC19547h
    @AbstractC19432i
    /* renamed from: a */
    public static final boolean m13605a(@AbstractC21186d byte[] contentEquals, @AbstractC21186d byte[] other) {
        C19563ae.m10736f(contentEquals, "$this$contentEquals");
        C19563ae.m10736f(other, "other");
        return Arrays.equals(contentEquals, other);
    }

    @AbstractC19547h
    @AbstractC19432i
    /* renamed from: a */
    public static final boolean m13596a(@AbstractC21186d short[] contentEquals, @AbstractC21186d short[] other) {
        C19563ae.m10736f(contentEquals, "$this$contentEquals");
        C19563ae.m10736f(other, "other");
        return Arrays.equals(contentEquals, other);
    }

    @AbstractC19547h
    @AbstractC19432i
    /* renamed from: a */
    public static final int m13604a(@AbstractC21186d int[] contentHashCode) {
        C19563ae.m10736f(contentHashCode, "$this$contentHashCode");
        return Arrays.hashCode(contentHashCode);
    }

    @AbstractC19547h
    @AbstractC19432i
    /* renamed from: a */
    public static final int m13601a(@AbstractC21186d long[] contentHashCode) {
        C19563ae.m10736f(contentHashCode, "$this$contentHashCode");
        return Arrays.hashCode(contentHashCode);
    }

    @AbstractC19547h
    @AbstractC19432i
    /* renamed from: a */
    public static final int m13607a(@AbstractC21186d byte[] contentHashCode) {
        C19563ae.m10736f(contentHashCode, "$this$contentHashCode");
        return Arrays.hashCode(contentHashCode);
    }

    @AbstractC19547h
    @AbstractC19432i
    /* renamed from: a */
    public static final int m13598a(@AbstractC21186d short[] contentHashCode) {
        C19563ae.m10736f(contentHashCode, "$this$contentHashCode");
        return Arrays.hashCode(contentHashCode);
    }

    @AbstractC21186d
    @AbstractC19547h
    @AbstractC19432i
    /* renamed from: b */
    public static final String m13594b(@AbstractC21186d int[] contentToString) {
        C19563ae.m10736f(contentToString, "$this$contentToString");
        return C19309u.m13967a(C19563ae.m10736f(contentToString, "v"), ", ", "[", "]", 0, null, null, 56, null);
    }

    @AbstractC21186d
    @AbstractC19547h
    @AbstractC19432i
    /* renamed from: b */
    public static final String m13593b(@AbstractC21186d long[] contentToString) {
        C19563ae.m10736f(contentToString, "$this$contentToString");
        return C19309u.m13967a(C19563ae.m10736f(contentToString, "v"), ", ", "[", "]", 0, null, null, 56, null);
    }

    @AbstractC21186d
    @AbstractC19547h
    @AbstractC19432i
    /* renamed from: b */
    public static final String m13595b(@AbstractC21186d byte[] contentToString) {
        C19563ae.m10736f(contentToString, "$this$contentToString");
        return C19309u.m13967a(C19563ae.m10736f(contentToString, "v"), ", ", "[", "]", 0, null, null, 56, null);
    }

    @AbstractC21186d
    @AbstractC19547h
    @AbstractC19432i
    /* renamed from: b */
    public static final String m13592b(@AbstractC21186d short[] contentToString) {
        C19563ae.m10736f(contentToString, "$this$contentToString");
        return C19309u.m13967a(C19563ae.m10736f(contentToString, "v"), ", ", "[", "]", 0, null, null, 56, null);
    }

    @AbstractC21186d
    @AbstractC19547h
    @AbstractC19432i
    /* renamed from: c */
    public static final C19167au[] m13590c(@AbstractC21186d int[] toTypedArray) {
        C19563ae.m10736f(toTypedArray, "$this$toTypedArray");
        int a = C19169av.m14318a(toTypedArray);
        C19167au[] auVarArr = new C19167au[a];
        for (int i = 0; i < a; i++) {
            auVarArr[i] = C19167au.m14359c(C19169av.m14317a(toTypedArray, i));
        }
        return auVarArr;
    }

    @AbstractC21186d
    @AbstractC19547h
    @AbstractC19432i
    /* renamed from: c */
    public static final C19173ay[] m13589c(@AbstractC21186d long[] toTypedArray) {
        C19563ae.m10736f(toTypedArray, "$this$toTypedArray");
        int a = C19175az.m14237a(toTypedArray);
        C19173ay[] ayVarArr = new C19173ay[a];
        for (int i = 0; i < a; i++) {
            ayVarArr[i] = C19173ay.m14279c(C19175az.m14236a(toTypedArray, i));
        }
        return ayVarArr;
    }

    @AbstractC21186d
    @AbstractC19547h
    @AbstractC19432i
    /* renamed from: c */
    public static final C19161aq[] m13591c(@AbstractC21186d byte[] toTypedArray) {
        C19563ae.m10736f(toTypedArray, "$this$toTypedArray");
        int a = C19163ar.m14395a(toTypedArray);
        C19161aq[] aqVarArr = new C19161aq[a];
        for (int i = 0; i < a; i++) {
            aqVarArr[i] = C19161aq.m14435c(C19163ar.m14393a(toTypedArray, i));
        }
        return aqVarArr;
    }

    @AbstractC21186d
    @AbstractC19547h
    @AbstractC19432i
    /* renamed from: c */
    public static final C19187be[] m13588c(@AbstractC21186d short[] toTypedArray) {
        C19563ae.m10736f(toTypedArray, "$this$toTypedArray");
        int a = C19189bf.m14109a(toTypedArray);
        C19187be[] beVarArr = new C19187be[a];
        for (int i = 0; i < a; i++) {
            beVarArr[i] = C19187be.m14149c(C19189bf.m14108a(toTypedArray, i));
        }
        return beVarArr;
    }
}
