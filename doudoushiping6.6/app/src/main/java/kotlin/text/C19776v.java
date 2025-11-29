package kotlin.text;

import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000.\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t\u001a\u0013\u0010\n\u001a\u0004\u0018\u00010\b*\u00020\u0003H\u0007¢\u0006\u0002\u0010\u000b\u001a\u001b\u0010\n\u001a\u0004\u0018\u00010\b*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\f\u001a\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e*\u00020\u0003H\u0007¢\u0006\u0002\u0010\u000f\u001a\u001b\u0010\r\u001a\u0004\u0018\u00010\u000e*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\u0010\u001a\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012*\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0013\u001a\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u0012*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, m10020e = {"numberFormatError", "", "input", "", "toByteOrNull", "", "(Ljava/lang/String;)Ljava/lang/Byte;", "radix", "", "(Ljava/lang/String;I)Ljava/lang/Byte;", "toIntOrNull", "(Ljava/lang/String;)Ljava/lang/Integer;", "(Ljava/lang/String;I)Ljava/lang/Integer;", "toLongOrNull", "", "(Ljava/lang/String;)Ljava/lang/Long;", "(Ljava/lang/String;I)Ljava/lang/Long;", "toShortOrNull", "", "(Ljava/lang/String;)Ljava/lang/Short;", "(Ljava/lang/String;I)Ljava/lang/Short;", "kotlin-stdlib"}, m10019f = "kotlin/text/StringsKt", m10017h = 1)
/* renamed from: kotlin.text.v */
/* loaded from: classes3.dex */
class C19776v extends C19775u {
    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21187e
    /* renamed from: f */
    public static final Byte m9820f(@AbstractC21186d String toByteOrNull) {
        C19563ae.m10736f(toByteOrNull, "$this$toByteOrNull");
        return C19769o.m9824b(toByteOrNull, 10);
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21187e
    /* renamed from: b */
    public static final Byte m9824b(@AbstractC21186d String toByteOrNull, int i) {
        int intValue;
        C19563ae.m10736f(toByteOrNull, "$this$toByteOrNull");
        Integer d = C19769o.m9822d(toByteOrNull, i);
        if (d == null || (intValue = d.intValue()) < -128 || intValue > 127) {
            return null;
        }
        return Byte.valueOf((byte) intValue);
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21187e
    /* renamed from: g */
    public static final Short m9819g(@AbstractC21186d String toShortOrNull) {
        C19563ae.m10736f(toShortOrNull, "$this$toShortOrNull");
        return C19769o.m9823c(toShortOrNull, 10);
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21187e
    /* renamed from: c */
    public static final Short m9823c(@AbstractC21186d String toShortOrNull, int i) {
        int intValue;
        C19563ae.m10736f(toShortOrNull, "$this$toShortOrNull");
        Integer d = C19769o.m9822d(toShortOrNull, i);
        if (d == null || (intValue = d.intValue()) < -32768 || intValue > 32767) {
            return null;
        }
        return Short.valueOf((short) intValue);
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21187e
    /* renamed from: h */
    public static final Integer m9818h(@AbstractC21186d String toIntOrNull) {
        C19563ae.m10736f(toIntOrNull, "$this$toIntOrNull");
        return C19769o.m9822d(toIntOrNull, 10);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0037 A[LOOP:0: B:20:0x0037->B:30:0x004f, LOOP_START, PHI: r2 r3 
      PHI: (r2v2 int) = (r2v0 int), (r2v4 int) binds: [B:19:0x0035, B:30:0x004f] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r3v2 int) = (r3v1 int), (r3v3 int) binds: [B:19:0x0035, B:30:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0059  */
    @kotlin.AbstractC19148ah(m14484a = "1.1")
    @org.jetbrains.annotations.AbstractC21187e
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Integer m9822d(@org.jetbrains.annotations.AbstractC21186d java.lang.String r9, int r10) {
        /*
            java.lang.String r0 = "$this$toIntOrNull"
            kotlin.jvm.internal.C19563ae.m10736f(r9, r0)
            kotlin.text.C19746a.m9982a(r10)
            int r0 = r9.length()
            r1 = 0
            if (r0 != 0) goto L10
            return r1
        L10:
            r2 = 0
            char r3 = r9.charAt(r2)
            r4 = 48
            r5 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            r6 = 1
            if (r3 >= r4) goto L30
            if (r0 != r6) goto L20
            return r1
        L20:
            r4 = 45
            if (r3 != r4) goto L29
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1
            r4 = 1
            goto L32
        L29:
            r4 = 43
            if (r3 != r4) goto L2f
            r3 = 1
            goto L31
        L2f:
            return r1
        L30:
            r3 = 0
        L31:
            r4 = 0
        L32:
            int r7 = r5 / r10
            int r0 = r0 - r6
            if (r3 > r0) goto L52
        L37:
            char r6 = r9.charAt(r3)
            int r6 = kotlin.text.C19746a.m9983a(r6, r10)
            if (r6 >= 0) goto L42
            return r1
        L42:
            if (r2 >= r7) goto L45
            return r1
        L45:
            int r2 = r2 * r10
            int r8 = r5 + r6
            if (r2 >= r8) goto L4c
            return r1
        L4c:
            int r2 = r2 - r6
            if (r3 == r0) goto L52
            int r3 = r3 + 1
            goto L37
        L52:
            if (r4 == 0) goto L59
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
            goto L5e
        L59:
            int r9 = -r2
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
        L5e:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.C19776v.m9822d(java.lang.String, int):java.lang.Integer");
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21187e
    /* renamed from: i */
    public static final Long m9817i(@AbstractC21186d String toLongOrNull) {
        C19563ae.m10736f(toLongOrNull, "$this$toLongOrNull");
        return C19769o.m9821e(toLongOrNull, 10);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003f A[LOOP:0: B:19:0x003f->B:30:0x0062, LOOP_START, PHI: r3 r4 r14 
      PHI: (r3v1 java.lang.Long) = (r3v0 java.lang.Long), (r3v3 java.lang.Long) binds: [B:18:0x003d, B:30:0x0062] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r4v2 int) = (r4v1 int), (r4v4 int) binds: [B:18:0x003d, B:30:0x0062] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r14v2 long) = (r14v0 long), (r14v4 long) binds: [B:18:0x003d, B:30:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006d  */
    @kotlin.AbstractC19148ah(m14484a = "1.1")
    @org.jetbrains.annotations.AbstractC21187e
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Long m9821e(@org.jetbrains.annotations.AbstractC21186d java.lang.String r19, int r20) {
        /*
            r0 = r19
            r1 = r20
            java.lang.String r2 = "$this$toLongOrNull"
            kotlin.jvm.internal.C19563ae.m10736f(r0, r2)
            kotlin.text.C19746a.m9982a(r20)
            int r2 = r19.length()
            r3 = 0
            if (r2 != 0) goto L14
            return r3
        L14:
            r4 = 0
            char r5 = r0.charAt(r4)
            r6 = 48
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r9 = 1
            if (r5 >= r6) goto L36
            if (r2 != r9) goto L26
            return r3
        L26:
            r6 = 45
            if (r5 != r6) goto L2f
            r7 = -9223372036854775808
            r4 = 1
            r5 = 1
            goto L37
        L2f:
            r6 = 43
            if (r5 != r6) goto L35
            r4 = 1
            goto L36
        L35:
            return r3
        L36:
            r5 = 0
        L37:
            long r10 = (long) r1
            long r12 = r7 / r10
            r14 = 0
            int r2 = r2 - r9
            if (r4 > r2) goto L66
        L3f:
            char r6 = r0.charAt(r4)
            int r6 = kotlin.text.C19746a.m9983a(r6, r1)
            if (r6 >= 0) goto L4a
            return r3
        L4a:
            int r9 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r9 >= 0) goto L4f
            return r3
        L4f:
            long r14 = r14 * r10
            r16 = r4
            long r3 = (long) r6
            long r17 = r7 + r3
            int r6 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            if (r6 >= 0) goto L5c
            r6 = 0
            return r6
        L5c:
            r6 = 0
            long r14 = r14 - r3
            r4 = r16
            if (r4 == r2) goto L66
            int r4 = r4 + 1
            r3 = r6
            goto L3f
        L66:
            if (r5 == 0) goto L6d
            java.lang.Long r0 = java.lang.Long.valueOf(r14)
            goto L72
        L6d:
            long r0 = -r14
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L72:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.C19776v.m9821e(java.lang.String, int):java.lang.Long");
    }

    @AbstractC21186d
    /* renamed from: j */
    public static final Void m9816j(@AbstractC21186d String input) {
        C19563ae.m10736f(input, "input");
        throw new NumberFormatException("Invalid number format: '" + input + '\'');
    }
}
