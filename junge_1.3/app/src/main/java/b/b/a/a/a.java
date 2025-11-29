package b.b.a.a;

import a.b.i.x0;
import a.h.j.m;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewParent;
import b.b.a.a.m.d;
import b.b.a.a.x.g;
import b.b.a.a.x.i;
import b.b.b.l;
import d.i.a;
import d.i.b;
import d.j.b.d;
import d.m.e;
import e.j0.f.d;
import f.c;
import f.f;
import f.n;
import f.o;
import f.q;
import f.r;
import f.s;
import f.v;
import f.w;
import f.x;
import f.y;
import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class a {
    public static String A(Class<?> cls) {
        if (Integer.TYPE.equals(cls)) {
            return "I";
        }
        if (Void.TYPE.equals(cls)) {
            return "V";
        }
        if (Boolean.TYPE.equals(cls)) {
            return "Z";
        }
        if (Character.TYPE.equals(cls)) {
            return "C";
        }
        if (Byte.TYPE.equals(cls)) {
            return "B";
        }
        if (Short.TYPE.equals(cls)) {
            return "S";
        }
        if (Float.TYPE.equals(cls)) {
            return "F";
        }
        if (Long.TYPE.equals(cls)) {
            return "J";
        }
        if (Double.TYPE.equals(cls)) {
            return "D";
        }
        StringBuilder i = b.a.a.a.a.i("Type: ");
        i.append(cls.getCanonicalName());
        i.append(" is not a primitive type");
        throw new IllegalStateException(i.toString());
    }

    public static final boolean B(AssertionError assertionError) {
        Logger logger = o.f3456a;
        d.d(assertionError, "$this$isAndroidGetsocknameError");
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        return message != null ? e.b(message, "getsockname failed", false, 2) : false;
    }

    public static boolean C(View view) {
        WeakHashMap<View, String> weakHashMap = m.f910a;
        return view.getLayoutDirection() == 1;
    }

    public static final boolean D(char c2) {
        return Character.isWhitespace(c2) || Character.isSpaceChar(c2);
    }

    public static int E(int i, int i2, float f2) {
        return a.h.d.a.a(a.h.d.a.c(i2, Math.round(Color.alpha(i2) * f2)), i);
    }

    public static float F(float f2, float f3, float f4) {
        return (f4 * f3) + ((1.0f - f4) * f2);
    }

    public static final <T> List<T> G(T t) {
        List<T> singletonList = Collections.singletonList(t);
        d.c(singletonList, "java.util.Collections.singletonList(element)");
        return singletonList;
    }

    public static final int H(int i, int i2) {
        int i3 = i % i2;
        return i3 >= 0 ? i3 : i3 + i2;
    }

    public static PorterDuff.Mode I(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void J(AnimatorSet animatorSet, List<Animator> list) {
        int size = list.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            Animator animator = list.get(i);
            j = Math.max(j, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 0);
        ofInt.setDuration(j);
        list.add(0, ofInt);
        animatorSet.playTogether(list);
    }

    public static TypedValue K(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean L(Context context, int i, boolean z) {
        TypedValue K = K(context, i);
        return (K == null || K.type != 18) ? z : K.data != 0;
    }

    public static int M(Context context, int i, String str) {
        TypedValue K = K(context, i);
        if (K != null) {
            return K.data;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i)));
    }

    public static final int N(v vVar, int i) {
        int i2;
        d.d(vVar, "$this$segment");
        int[] iArr = vVar.h;
        int i3 = i + 1;
        int length = vVar.f3479g.length;
        d.d(iArr, "$this$binarySearch");
        int i4 = length - 1;
        int i5 = 0;
        while (true) {
            if (i5 <= i4) {
                i2 = (i5 + i4) >>> 1;
                int i6 = iArr[i2];
                if (i6 >= i3) {
                    if (i6 <= i3) {
                        break;
                    }
                    i4 = i2 - 1;
                } else {
                    i5 = i2 + 1;
                }
            } else {
                i2 = (-i5) - 1;
                break;
            }
        }
        return i2 >= 0 ? i2 : i2 ^ (-1);
    }

    public static void O(View view, float f2) {
        Drawable background = view.getBackground();
        if (background instanceof g) {
            g gVar = (g) background;
            g.b bVar = gVar.f2342b;
            if (bVar.o != f2) {
                bVar.o = f2;
                gVar.w();
            }
        }
    }

    public static void P(View view, g gVar) {
        b.b.a.a.o.a aVar = gVar.f2342b.f2350b;
        if (aVar != null && aVar.f2206a) {
            float f2 = 0.0f;
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                f2 += m.i((View) parent);
            }
            g.b bVar = gVar.f2342b;
            if (bVar.n != f2) {
                bVar.n = f2;
                gVar.w();
            }
        }
    }

    public static final char Q(char[] cArr) {
        d.d(cArr, "$this$single");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        } else if (length == 1) {
            return cArr[0];
        } else {
            throw new IllegalArgumentException("Array has more than one element.");
        }
    }

    public static final w R(Socket socket) {
        Logger logger = o.f3456a;
        d.d(socket, "$this$sink");
        x xVar = new x(socket);
        OutputStream outputStream = socket.getOutputStream();
        d.c(outputStream, "getOutputStream()");
        q qVar = new q(outputStream, xVar);
        d.d(qVar, "sink");
        return new c(xVar, qVar);
    }

    public static final y S(Socket socket) {
        Logger logger = o.f3456a;
        d.d(socket, "$this$source");
        x xVar = new x(socket);
        InputStream inputStream = socket.getInputStream();
        d.c(inputStream, "getInputStream()");
        n nVar = new n(inputStream, xVar);
        d.d(nVar, "source");
        return new f.d(xVar, nVar);
    }

    public static final String T(String str, int i) {
        d.d(str, "$this$take");
        if (i >= 0) {
            int length = str.length();
            if (i > length) {
                i = length;
            }
            String substring = str.substring(0, i);
            d.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    public static final String U(String str) {
        d.d(str, "$this$toCanonicalHost");
        int i = 0;
        int i2 = -1;
        if (e.b(str, ":", false, 2)) {
            InetAddress p = (!e.v(str, "[", false, 2) || !e.c(str, "]", false, 2)) ? p(str, 0, str.length()) : p(str, 1, str.length() - 1);
            if (p == null) {
                return null;
            }
            byte[] address = p.getAddress();
            if (address.length == 16) {
                d.c(address, "address");
                int i3 = 0;
                int i4 = 0;
                while (i3 < address.length) {
                    int i5 = i3;
                    while (i5 < 16 && address[i5] == 0 && address[i5 + 1] == 0) {
                        i5 += 2;
                    }
                    int i6 = i5 - i3;
                    if (i6 > i4 && i6 >= 4) {
                        i2 = i3;
                        i4 = i6;
                    }
                    i3 = i5 + 2;
                }
                f.e eVar = new f.e();
                while (i < address.length) {
                    if (i == i2) {
                        eVar.N(58);
                        i += i4;
                        if (i == 16) {
                            eVar.N(58);
                        }
                    } else {
                        if (i > 0) {
                            eVar.N(58);
                        }
                        byte b2 = address[i];
                        byte[] bArr = e.j0.c.f3038a;
                        eVar.f(((b2 & 255) << 8) | (address[i + 1] & 255));
                        i += 2;
                    }
                }
                return eVar.F();
            } else if (address.length == 4) {
                return p.getHostAddress();
            } else {
                throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
            }
        } else {
            try {
                String ascii = IDN.toASCII(str);
                d.c(ascii, "IDN.toASCII(host)");
                Locale locale = Locale.US;
                d.c(locale, "Locale.US");
                String lowerCase = ascii.toLowerCase(locale);
                d.c(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i7 = 0; i7 < length; i7++) {
                    char charAt = lowerCase.charAt(i7);
                    if (d.e(charAt, 31) > 0 && d.e(charAt, 127) < 0 && e.i(" #%/:?@[\\]", charAt, 0, false, 6) == -1) {
                    }
                    i = 1;
                    break;
                }
                if (i != 0) {
                    return null;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }

    public static PorterDuffColorFilter V(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(drawable.getState(), 0), mode);
    }

    public static int W(String str, Throwable th) {
        return Log.w("greenDAO", str, th);
    }

    public static void X(l lVar, b.b.b.y.c cVar) {
        b.b.b.w.z.n.X.b(cVar, lVar);
    }

    public static final void a(e.j0.f.a aVar, e.j0.f.c cVar, String str) {
        d.b bVar = e.j0.f.d.j;
        Logger logger = e.j0.f.d.i;
        StringBuilder sb = new StringBuilder();
        sb.append(cVar.f3060f);
        sb.append(' ');
        String format = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        d.j.b.d.c(format, "java.lang.String.format(format, *args)");
        sb.append(format);
        sb.append(": ");
        sb.append(aVar.f3052c);
        logger.fine(sb.toString());
    }

    public static final <T> boolean b(Collection<? super T> collection, Iterable<? extends T> iterable) {
        d.j.b.d.d(collection, "$this$addAll");
        d.j.b.d.d(iterable, "elements");
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        boolean z = false;
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            if (collection.add((Object) it.next())) {
                z = true;
            }
        }
        return z;
    }

    public static final void c(Throwable th, Throwable th2) {
        d.j.b.d.d(th, "$this$addSuppressed");
        d.j.b.d.d(th2, "exception");
        if (th != th2) {
            b.f2903a.getClass();
            d.j.b.d.d(th, "cause");
            d.j.b.d.d(th2, "exception");
            Method method = a.C0063a.f2902a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    public static final <T> void d(Appendable appendable, T t, d.j.a.b<? super T, ? extends CharSequence> bVar) {
        CharSequence charSequence;
        d.j.b.d.d(appendable, "$this$appendElement");
        if (bVar != null) {
            t = (T) bVar.c(t);
        } else {
            if (!(t != 0 ? t instanceof CharSequence : true)) {
                if (t instanceof Character) {
                    appendable.append(((Character) t).charValue());
                    return;
                }
                charSequence = String.valueOf((Object) t);
                appendable.append(charSequence);
            }
        }
        charSequence = (CharSequence) t;
        appendable.append(charSequence);
    }

    public static final boolean e(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        d.j.b.d.d(bArr, "a");
        d.j.b.d.d(bArr2, "b");
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    public static final f f(w wVar) {
        d.j.b.d.d(wVar, "$this$buffer");
        return new r(wVar);
    }

    public static final f.g g(y yVar) {
        d.j.b.d.d(yVar, "$this$buffer");
        return new s(yVar);
    }

    public static void h(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static final void i(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j2 + " byteCount=" + j3);
        }
    }

    public static final int j(int i) {
        if (2 <= i && 36 >= i) {
            return i;
        }
        throw new IllegalArgumentException("radix " + i + " was not in valid range " + new d.k.c(2, 36));
    }

    public static final void k(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                c(th, th2);
            }
        }
    }

    public static final <T> int l(Iterable<? extends T> iterable, int i) {
        d.j.b.d.d(iterable, "$this$collectionSizeOrDefault");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i;
    }

    public static Animator m(b.b.a.a.m.d dVar, float f2, float f3, float f4) {
        ObjectAnimator ofObject = ObjectAnimator.ofObject(dVar, (Property<b.b.a.a.m.d, V>) d.c.f2136a, (TypeEvaluator) d.b.f2134b, (Object[]) new d.e[]{new d.e(f2, f3, f4)});
        if (Build.VERSION.SDK_INT < 21) {
            return ofObject;
        }
        d.e revealInfo = dVar.getRevealInfo();
        if (revealInfo != null) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal((View) dVar, (int) f2, (int) f3, revealInfo.f2140c, f4);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ofObject, createCircularReveal);
            return animatorSet;
        }
        throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
    }

    public static b.b.a.a.x.d n(int i) {
        if (i == 0) {
            return new i();
        }
        if (i != 1) {
            return new i();
        }
        return new b.b.a.a.x.e();
    }

    public static int o(String str) {
        return Log.d("greenDAO", str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00dc, code lost:
        if (r7 == 16) goto L_0x00f1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00df, code lost:
        if (r8 != (-1)) goto L_0x00e2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e1, code lost:
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e2, code lost:
        r1 = r7 - r8;
        java.lang.System.arraycopy(r3, r8, r3, 16 - r1, r1);
        java.util.Arrays.fill(r3, r8, (16 - r7) + r8, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00f5, code lost:
        return java.net.InetAddress.getByAddress(r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.net.InetAddress p(java.lang.String r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.a.a.a.p(java.lang.String, int, int):java.net.InetAddress");
    }

    public static float q(float f2, float f3, float f4, float f5) {
        return (float) Math.hypot(f4 - f2, f5 - f3);
    }

    public static float r(Context context, int i) {
        return TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public static final boolean s(char c2, char c3, boolean z) {
        if (c2 == c3) {
            return true;
        }
        if (!z) {
            return false;
        }
        return Character.toUpperCase(c2) == Character.toUpperCase(c3) || Character.toLowerCase(c2) == Character.toLowerCase(c3);
    }

    public static final String t(long j) {
        StringBuilder sb;
        long j2;
        long j3;
        long j4;
        if (j <= -999500000) {
            sb = new StringBuilder();
            j2 = j - 500000000;
        } else {
            if (j <= -999500) {
                sb = new StringBuilder();
                j3 = j - 500000;
            } else {
                if (j <= 0) {
                    sb = new StringBuilder();
                    j4 = j - 500;
                } else if (j < 999500) {
                    sb = new StringBuilder();
                    j4 = j + 500;
                } else if (j < 999500000) {
                    sb = new StringBuilder();
                    j3 = j + 500000;
                } else {
                    sb = new StringBuilder();
                    j2 = j + 500000000;
                }
                sb.append(j4 / 1000);
                sb.append(" µs");
                String format = String.format("%6s", Arrays.copyOf(new Object[]{sb.toString()}, 1));
                d.j.b.d.c(format, "java.lang.String.format(format, *args)");
                return format;
            }
            sb.append(j3 / 1000000);
            sb.append(" ms");
            String format2 = String.format("%6s", Arrays.copyOf(new Object[]{sb.toString()}, 1));
            d.j.b.d.c(format2, "java.lang.String.format(format, *args)");
            return format2;
        }
        sb.append(j2 / 1000000000);
        sb.append(" s ");
        String format22 = String.format("%6s", Arrays.copyOf(new Object[]{sb.toString()}, 1));
        d.j.b.d.c(format22, "java.lang.String.format(format, *args)");
        return format22;
    }

    public static int u(Context context, int i, int i2) {
        TypedValue K = K(context, i);
        return K != null ? K.data : i2;
    }

    public static int v(View view, int i) {
        return M(view.getContext(), i, view.getClass().getCanonicalName());
    }

    public static ColorStateList w(Context context, TypedArray typedArray, int i) {
        int resourceId;
        ColorStateList a2;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (a2 = a.b.d.a.a.a(context, resourceId)) == null) ? typedArray.getColorStateList(i) : a2;
    }

    public static ColorStateList x(Context context, x0 x0Var, int i) {
        int resourceId;
        ColorStateList a2;
        return (!x0Var.f490b.hasValue(i) || (resourceId = x0Var.f490b.getResourceId(i, 0)) == 0 || (a2 = a.b.d.a.a.a(context, resourceId)) == null) ? x0Var.c(i) : a2;
    }

    public static String y(Class<?> cls) {
        String str;
        StringBuilder sb;
        String str2;
        if (cls.isPrimitive()) {
            return A(cls);
        }
        if (cls.isArray()) {
            sb = b.a.a.a.a.i("[");
            str = y(cls.getComponentType());
        } else {
            sb = b.a.a.a.a.i("L");
            if (cls.isArray()) {
                StringBuilder i = b.a.a.a.a.i("[");
                i.append(y(cls.getComponentType()));
                str2 = i.toString();
            } else {
                str2 = !cls.isPrimitive() ? cls.getName().replaceAll("\\.", "/") : A(cls);
            }
            sb.append(str2);
            str = ";";
        }
        sb.append(str);
        return sb.toString();
    }

    public static Drawable z(Context context, TypedArray typedArray, int i) {
        int resourceId;
        Drawable b2;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (b2 = a.b.d.a.a.b(context, resourceId)) == null) ? typedArray.getDrawable(i) : b2;
    }
}
