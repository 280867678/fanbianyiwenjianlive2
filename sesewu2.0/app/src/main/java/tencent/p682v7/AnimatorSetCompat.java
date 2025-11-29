package tencent.p682v7;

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
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import com.youth.banner.config.BannerConfig;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import tencent.p031ab.ByteMatrix;
import tencent.p060b9.Platform;
import tencent.p062bb.IToastStrategy;
import tencent.p062bb.ToastInterceptor;
import tencent.p062bb.ToastStrategy;
import tencent.p092c9.C1328t0;
import tencent.p092c9.C1329u0;
import tencent.p094cb.BaseToastStyle;
import tencent.p094cb.ToastBlackStyle;
import tencent.p155e8.CircularRevealWidget;
import tencent.p156e9.Ints;
import tencent.p190fb.ChannelConstants;
import tencent.p190fb.Pair;
import tencent.p221gb.ApkSignatureSchemeV2Verifier;
import tencent.p241h0.ColorUtils;
import tencent.p249h8.ElevationOverlayProvider;
import tencent.p312j9.C2618a;
import tencent.p312j9.C2634t;
import tencent.p312j9.C2635u;
import tencent.p312j9.Component;
import tencent.p312j9.ComponentContainer;
import tencent.p312j9.ComponentFactory;
import tencent.p312j9.Dependency;
import tencent.p312j9.DependencyCycleException;
import tencent.p312j9.RestrictedComponentContainer;
import tencent.p333k.AppCompatResources;
import tencent.p342k8.AbstractC2872r;
import tencent.p342k8.C2870p;
import tencent.p342k8.C2873s;
import tencent.p342k8.View$OnAttachStateChangeListenerC2871q;
import tencent.p342k8.ViewOverlayApi18;
import tencent.p342k8.ViewOverlayImpl;
import tencent.p437na.AutoValue_LibraryVersion;
import tencent.p437na.LibraryVersion;
import tencent.p437na.LibraryVersionComponent;
import tencent.p458o0.ViewCompat;
import tencent.p466o8.TextAppearance;
import tencent.p467o9.C4068j0;
import tencent.p467o9.ExecutorUtils;
import tencent.p488p.TintTypedArray;
import tencent.p559r8.CornerTreatment;
import tencent.p559r8.CutCornerTreatment;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p559r8.RoundedCornerTreatment;
import tencent.p583s1.outline;

/* renamed from: tencent.v7.b */
/* loaded from: classes.dex */
public class AnimatorSetCompat {

    /* renamed from: a */
    public static ToastInterceptor f22480a;

    /* renamed from: b */
    public static IToastStrategy f22481b;

    /* renamed from: c */
    public static BaseToastStyle f22482c;

    /* renamed from: d */
    public static Toast f22483d;

    /* renamed from: e */
    public static String f22484e;

    /* renamed from: A */
    public static float m2380A(Context context, int i) {
        return TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    /* renamed from: B */
    public static boolean m2379B(@NullableDecl Object obj, @NullableDecl Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: C */
    public static boolean m2378C(CharSequence charSequence, CharSequence charSequence2) {
        char charAt;
        char charAt2;
        char c;
        int length = charSequence.length();
        if (charSequence == charSequence2) {
            return true;
        }
        if (length != charSequence2.length()) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (charSequence.charAt(i) != charSequence2.charAt(i) && ((c = (char) ((charAt | ' ') - 97)) >= 26 || c != ((char) ((charAt2 | ' ') - 97)))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: D */
    public static Pair<ByteBuffer, Long> m2377D(RandomAccessFile randomAccessFile, long j) {
        if (j >= 32) {
            ByteBuffer allocate = ByteBuffer.allocate(24);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            allocate.order(byteOrder);
            randomAccessFile.seek(j - allocate.capacity());
            randomAccessFile.readFully(allocate.array(), allocate.arrayOffset(), allocate.capacity());
            if (allocate.getLong(8) == 2334950737559900225L && allocate.getLong(16) == 3617552046287187010L) {
                long j2 = allocate.getLong(0);
                if (j2 < allocate.capacity() || j2 > 2147483639) {
                    throw new ApkSignatureSchemeV2Verifier(outline.m3665A("APK Signing Block size out of range: ", j2));
                }
                int i = (int) (8 + j2);
                long j3 = j - i;
                if (j3 >= 0) {
                    ByteBuffer allocate2 = ByteBuffer.allocate(i);
                    allocate2.order(byteOrder);
                    randomAccessFile.seek(j3);
                    randomAccessFile.readFully(allocate2.array(), allocate2.arrayOffset(), allocate2.capacity());
                    long j4 = allocate2.getLong(0);
                    if (j4 == j2) {
                        return new Pair<>(allocate2, Long.valueOf(j3));
                    }
                    throw new ApkSignatureSchemeV2Verifier("APK Signing Block sizes in header and footer do not match: " + j4 + " vs " + j2);
                }
                throw new ApkSignatureSchemeV2Verifier(outline.m3665A("APK Signing Block offset out of range: ", j3));
            }
            throw new ApkSignatureSchemeV2Verifier("No APK Signing Block before ZIP Central Directory");
        }
        throw new ApkSignatureSchemeV2Verifier(outline.m3665A("APK too small for APK Signing Block. ZIP Central Directory offset: ", j));
    }

    /* renamed from: E */
    public static Pair<ByteBuffer, Long> m2376E(RandomAccessFile randomAccessFile, int i) {
        int i2;
        if (i < 0 || i > 65535) {
            throw new IllegalArgumentException(outline.m3595w("maxCommentSize: ", i));
        }
        long length = randomAccessFile.length();
        if (length < 22) {
            return null;
        }
        ByteBuffer allocate = ByteBuffer.allocate(((int) Math.min(i, length - 22)) + 22);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        long capacity = length - allocate.capacity();
        randomAccessFile.seek(capacity);
        randomAccessFile.readFully(allocate.array(), allocate.arrayOffset(), allocate.capacity());
        m2352b(allocate);
        int capacity2 = allocate.capacity();
        if (capacity2 >= 22) {
            int i3 = capacity2 - 22;
            int min = Math.min(i3, 65535);
            for (int i4 = 0; i4 < min; i4++) {
                i2 = i3 - i4;
                if (allocate.getInt(i2) == 101010256 && (allocate.getShort(i2 + 20) & 65535) == i4) {
                    break;
                }
            }
        }
        i2 = -1;
        if (i2 == -1) {
            return null;
        }
        allocate.position(i2);
        ByteBuffer slice = allocate.slice();
        slice.order(ByteOrder.LITTLE_ENDIAN);
        return new Pair<>(slice, Long.valueOf(capacity + i2));
    }

    /* renamed from: F */
    public static Component<?> m2375F(final String str, final LibraryVersionComponent<Context> gVar) {
        Component.C2632b a = Component.m7760a(LibraryVersion.class);
        a.f11714d = 1;
        a.m7757a(new Dependency(Context.class, 1, 0));
        a.m7754d(new ComponentFactory() { // from class: tencent.na.b
            @Override // tencent.p312j9.ComponentFactory
            /* renamed from: a */
            public final Object mo6791a(ComponentContainer oVar) {
                return new AutoValue_LibraryVersion(str, gVar.mo6787a((Context) ((RestrictedComponentContainer) oVar).mo7753a(Context.class)));
            }
        });
        return a.m7756b();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: G */
    public static Map<Integer, ByteBuffer> m2374G(ByteBuffer byteBuffer) {
        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
            int capacity = byteBuffer.capacity() - 24;
            if (capacity >= 8) {
                int capacity2 = byteBuffer.capacity();
                if (capacity <= byteBuffer.capacity()) {
                    int limit = byteBuffer.limit();
                    int position = byteBuffer.position();
                    int i = 0;
                    try {
                        byteBuffer.position(0);
                        byteBuffer.limit(capacity);
                        byteBuffer.position(8);
                        ByteBuffer slice = byteBuffer.slice();
                        slice.order(byteBuffer.order());
                        byteBuffer.position(0);
                        byteBuffer.limit(limit);
                        byteBuffer.position(position);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        while (slice.hasRemaining()) {
                            i++;
                            if (slice.remaining() >= 8) {
                                long j = slice.getLong();
                                if (j < 4 || j > 2147483647L) {
                                    throw new ApkSignatureSchemeV2Verifier("APK Signing Block entry #" + i + " size out of range: " + j);
                                }
                                int i2 = (int) j;
                                int position2 = slice.position() + i2;
                                if (i2 <= slice.remaining()) {
                                    int i3 = slice.getInt();
                                    Integer valueOf = Integer.valueOf(i3);
                                    int i4 = i2 - 4;
                                    if (i4 >= 0) {
                                        int limit2 = slice.limit();
                                        int position3 = slice.position();
                                        int i5 = i4 + position3;
                                        if (i5 < position3 || i5 > limit2) {
                                            throw new BufferUnderflowException();
                                        }
                                        slice.limit(i5);
                                        try {
                                            ByteBuffer slice2 = slice.slice();
                                            slice2.order(slice.order());
                                            slice.position(i5);
                                            slice.limit(limit2);
                                            linkedHashMap.put(valueOf, slice2);
                                            if (i3 == 1896449818) {
                                                System.out.println("find V2 signature block Id : 1896449818");
                                            }
                                            slice.position(position2);
                                        } catch (Throwable th) {
                                            slice.limit(limit2);
                                            throw th;
                                        }
                                    } else {
                                        throw new IllegalArgumentException(outline.m3595w("size: ", i4));
                                    }
                                } else {
                                    throw new ApkSignatureSchemeV2Verifier("APK Signing Block entry #" + i + " size out of range: " + i2 + ", available: " + slice.remaining());
                                }
                            } else {
                                throw new ApkSignatureSchemeV2Verifier(outline.m3595w("Insufficient data to read size of APK Signing Block entry #", i));
                            }
                        }
                        if (!linkedHashMap.isEmpty()) {
                            return linkedHashMap;
                        }
                        throw new ApkSignatureSchemeV2Verifier(outline.m3595w("not have Id-Value Pair in APK Signing Block entry #", i));
                    } catch (Throwable th2) {
                        byteBuffer.position(0);
                        byteBuffer.limit(limit);
                        byteBuffer.position(position);
                        throw th2;
                    }
                } else {
                    throw new IllegalArgumentException(outline.m3590z("end > capacity: ", capacity, " > ", capacity2));
                }
            } else {
                throw new IllegalArgumentException(outline.m3590z("end < start: ", capacity, " < ", 8));
            }
        } else {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    /* renamed from: H */
    public static ByteBuffer m2373H(File file) {
        Throwable th;
        RandomAccessFile randomAccessFile = null;
        Pair<ByteBuffer, Long> bVar = null;
        if (!file.exists() || !file.isFile()) {
            return null;
        }
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
            try {
                boolean z = false;
                if (randomAccessFile2.length() >= 22 && (bVar = m2376E(randomAccessFile2, 0)) == null) {
                    bVar = m2376E(randomAccessFile2, 65535);
                }
                if (bVar != null) {
                    ByteBuffer byteBuffer = bVar.f9187a;
                    long longValue = bVar.f9188b.longValue();
                    long j = longValue - 20;
                    if (j >= 0) {
                        randomAccessFile2.seek(j);
                        if (randomAccessFile2.readInt() == 1347094023) {
                            z = true;
                        }
                    }
                    if (!z) {
                        ByteBuffer byteBuffer2 = m2377D(randomAccessFile2, m2372I(byteBuffer, longValue)).f9187a;
                        randomAccessFile2.close();
                        return byteBuffer2;
                    }
                    throw new ApkSignatureSchemeV2Verifier("ZIP64 APK not supported");
                }
                throw new ApkSignatureSchemeV2Verifier("Not an APK file: ZIP End of Central Directory record not found");
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: I */
    public static long m2372I(ByteBuffer byteBuffer, long j) {
        m2352b(byteBuffer);
        long j2 = byteBuffer.getInt(byteBuffer.position() + 16) & 4294967295L;
        if (j2 < j) {
            m2352b(byteBuffer);
            if ((4294967295L & byteBuffer.getInt(byteBuffer.position() + 12)) + j2 == j) {
                return j2;
            }
            throw new ApkSignatureSchemeV2Verifier("ZIP Central Directory is not immediately followed by End of Central Directory");
        }
        throw new ApkSignatureSchemeV2Verifier("ZIP Central Directory offset out of range: " + j2 + ". ZIP End of Central Directory offset: " + j);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0124 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m2371J(android.content.Context r7) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p682v7.AnimatorSetCompat.m2371J(android.content.Context):java.lang.String");
    }

    /* renamed from: K */
    public static int m2370K(Context context, int i, int i2) {
        TypedValue m0 = m2329m0(context, i);
        return m0 != null ? m0.data : i2;
    }

    /* renamed from: L */
    public static int m2369L(View view, int i) {
        return m2325o0(view.getContext(), i, view.getClass().getCanonicalName());
    }

    /* renamed from: M */
    public static ColorStateList m2368M(Context context, TypedArray typedArray, int i) {
        int resourceId;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0) {
            ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
            ColorStateList colorStateList = context.getColorStateList(resourceId);
            if (colorStateList != null) {
                return colorStateList;
            }
        }
        return typedArray.getColorStateList(i);
    }

    /* renamed from: N */
    public static ColorStateList m2367N(Context context, TintTypedArray k0Var, int i) {
        int resourceId;
        if (k0Var.f16731b.hasValue(i) && (resourceId = k0Var.f16731b.getResourceId(i, 0)) != 0) {
            ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
            ColorStateList colorStateList = context.getColorStateList(resourceId);
            if (colorStateList != null) {
                return colorStateList;
            }
        }
        return k0Var.m5172c(i);
    }

    /* renamed from: O */
    public static ViewGroup m2366O(View view) {
        if (view == null) {
            return null;
        }
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(16908290);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    /* renamed from: P */
    public static ViewOverlayImpl m2365P(View view) {
        ViewGroup O = m2366O(view);
        if (O == null) {
            return null;
        }
        return new ViewOverlayApi18(O);
    }

    /* renamed from: Q */
    public static int m2364Q(Context context, TypedArray typedArray, int i, int i2) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i, i2);
        }
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, i2);
        obtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    /* renamed from: R */
    public static Drawable m2363R(Context context, TypedArray typedArray, int i) {
        int resourceId;
        Drawable a;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (a = AppCompatResources.m7561a(context, resourceId)) == null) ? typedArray.getDrawable(i) : a;
    }

    @NullableDecl
    /* renamed from: S */
    public static <T> T m2362S(Iterable<? extends T> iterable, @NullableDecl T t) {
        C1328t0 t0Var = new C1328t0((C1329u0) iterable);
        return t0Var.hasNext() ? (T) t0Var.next() : t;
    }

    /* renamed from: T */
    public static <T> T m2361T(Iterable<T> iterable) {
        T next;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (!list.isEmpty()) {
                return (T) list.get(list.size() - 1);
            }
            throw new NoSuchElementException();
        }
        Iterator<T> it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    /* renamed from: U */
    public static float m2360U(View view) {
        float f = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            f += ((View) parent).getElevation();
        }
        return f;
    }

    /* renamed from: V */
    public static TextAppearance m2359V(Context context, TypedArray typedArray, int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return new TextAppearance(context, resourceId);
    }

    /* renamed from: W */
    public static TextView m2358W(Toolbar toolbar, CharSequence charSequence) {
        for (int i = 0; i < toolbar.getChildCount(); i++) {
            View childAt = toolbar.getChildAt(i);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    return textView;
                }
            }
        }
        return null;
    }

    /* renamed from: X */
    public static DateFormat m2357X(int i, int i2) {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        if (i == 0) {
            str = "EEEE, MMMM d, yyyy";
        } else if (i == 1) {
            str = "MMMM d, yyyy";
        } else if (i == 2) {
            str = "MMM d, yyyy";
        } else if (i == 3) {
            str = "M/d/yy";
        } else {
            throw new IllegalArgumentException(outline.m3595w("Unknown DateFormat style: ", i));
        }
        sb.append(str);
        sb.append(" ");
        if (i2 == 0 || i2 == 1) {
            str2 = "h:mm:ss a z";
        } else if (i2 == 2) {
            str2 = "h:mm:ss a";
        } else if (i2 == 3) {
            str2 = "h:mm a";
        } else {
            throw new IllegalArgumentException(outline.m3595w("Unknown DateFormat style: ", i2));
        }
        sb.append(str2);
        return new SimpleDateFormat(sb.toString(), Locale.US);
    }

    /* renamed from: Y */
    public static int m2356Y(long j) {
        return (int) (j ^ (j >>> 32));
    }

    /* renamed from: Z */
    public static boolean m2355Z(int i) {
        boolean z;
        if (i != 0) {
            ThreadLocal<double[]> threadLocal = ColorUtils.f10028a;
            double[] dArr = threadLocal.get();
            if (dArr == null) {
                dArr = new double[3];
                threadLocal.set(dArr);
            }
            int red = Color.red(i);
            int green = Color.green(i);
            int blue = Color.blue(i);
            if (dArr.length == 3) {
                double d = red / 255.0d;
                double pow = d < 0.04045d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d);
                double d2 = green / 255.0d;
                double pow2 = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
                double d3 = blue / 255.0d;
                double pow3 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
                z = false;
                dArr[0] = ((0.1805d * pow3) + (0.3576d * pow2) + (0.4124d * pow)) * 100.0d;
                dArr[1] = ((0.0722d * pow3) + (0.7152d * pow2) + (0.2126d * pow)) * 100.0d;
                dArr[2] = ((pow3 * 0.9505d) + (pow2 * 0.1192d) + (pow * 0.0193d)) * 100.0d;
                if (dArr[1] / 100.0d > 0.5d) {
                    return true;
                }
            } else {
                throw new IllegalArgumentException("outXyz must have a length of 3.");
            }
        } else {
            z = false;
        }
        return z;
    }

    /* renamed from: a */
    public static int m2354a(ByteMatrix bVar, boolean z) {
        int i;
        int i2;
        if (z) {
            i = bVar.f5446c;
        } else {
            i = bVar.f5445b;
        }
        if (z) {
            i2 = bVar.f5445b;
        } else {
            i2 = bVar.f5446c;
        }
        byte[][] bArr = bVar.f5444a;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            byte b = -1;
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                byte b2 = z ? bArr[i4][i6] : bArr[i6][i4];
                if (b2 == b) {
                    i5++;
                } else {
                    if (i5 >= 5) {
                        i3 += (i5 - 5) + 3;
                    }
                    i5 = 1;
                    b = b2;
                }
            }
            if (i5 >= 5) {
                i3 = (i5 - 5) + 3 + i3;
            }
        }
        return i3;
    }

    /* renamed from: a0 */
    public static boolean m2353a0(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    /* renamed from: b */
    public static void m2352b(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    /* renamed from: b0 */
    public static boolean m2351b0(Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }

    /* renamed from: c */
    public static String m2350c(int i, int i2, @NullableDecl String str) {
        if (i < 0) {
            return m2341g0("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return m2341g0("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException(outline.m3595w("negative size: ", i2));
    }

    /* renamed from: c0 */
    public static boolean m2349c0(View view) {
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        return view.getLayoutDirection() == 1;
    }

    /* renamed from: d */
    public static ExecutorService m2348d(String str) {
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ExecutorUtils(str, new AtomicLong(1L)), new ThreadPoolExecutor.DiscardPolicy()));
        Runtime.getRuntime().addShutdownHook(new Thread(new C4068j0(str, unconfigurableExecutorService, 2L, TimeUnit.SECONDS), outline.m3662D("Crashlytics Shutdown Hook for ", str)));
        return unconfigurableExecutorService;
    }

    /* renamed from: d0 */
    public static boolean m2347d0(byte[] bArr, int i, int i2) {
        while (i < i2) {
            if (i >= 0 && i < bArr.length && bArr[i] == 1) {
                return false;
            }
            i++;
        }
        return true;
    }

    /* renamed from: e */
    public static void m2346e(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: e0 */
    public static boolean m2345e0(byte[][] bArr, int i, int i2, int i3) {
        while (i2 < i3) {
            if (i2 >= 0 && i2 < bArr.length && bArr[i2][i] == 1) {
                return false;
            }
            i2++;
        }
        return true;
    }

    /* renamed from: f */
    public static void m2344f(boolean z, @NullableDecl Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* renamed from: f0 */
    public static int m2343f0(int i, int i2, float f) {
        return ColorUtils.m8384a(ColorUtils.m8382c(i2, Math.round(Color.alpha(i2) * f)), i);
    }

    /* renamed from: g */
    public static void m2342g(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: g0 */
    public static String m2341g0(@NullableDecl String str, @NullableDecl Object... objArr) {
        int indexOf;
        String str2;
        String valueOf = String.valueOf(str);
        int i = 0;
        for (int i2 = 0; i2 < objArr.length; i2++) {
            Object obj = objArr[i2];
            try {
                str2 = String.valueOf(obj);
            } catch (Exception e) {
                String str3 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str3, (Throwable) e);
                str2 = "<" + str3 + " threw " + e.getClass().getName() + ">";
            }
            objArr[i2] = str2;
        }
        StringBuilder sb = new StringBuilder((objArr.length * 16) + valueOf.length());
        int i3 = 0;
        while (i < objArr.length && (indexOf = valueOf.indexOf("%s", i3)) != -1) {
            sb.append((CharSequence) valueOf, i3, indexOf);
            i++;
            sb.append(objArr[i]);
            i3 = indexOf + 2;
        }
        sb.append((CharSequence) valueOf, i3, valueOf.length());
        if (i < objArr.length) {
            sb.append(" [");
            int i4 = i + 1;
            sb.append(objArr[i]);
            while (i4 < objArr.length) {
                sb.append(", ");
                i4++;
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    @CanIgnoreReturnValue
    /* renamed from: h */
    public static int m2340h(int i, int i2) {
        String str;
        if (i >= 0 && i < i2) {
            return i;
        }
        if (i < 0) {
            str = m2341g0("%s (%s) must not be negative", "index", Integer.valueOf(i));
        } else if (i2 >= 0) {
            str = m2341g0("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            throw new IllegalArgumentException(outline.m3595w("negative size: ", i2));
        }
        throw new IndexOutOfBoundsException(str);
    }

    /* renamed from: h0 */
    public static float m2339h0(float f, float f2, float f3) {
        return (f3 * f2) + ((1.0f - f3) * f);
    }

    @CanIgnoreReturnValue
    /* renamed from: i */
    public static Object m2338i(Object obj, int i) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(outline.m3595w("at index ", i));
    }

    /* renamed from: i0 */
    public static String m2337i0(@NullableDecl String str) {
        int i = Platform.f5979a;
        return str == null ? "" : str;
    }

    /* renamed from: j */
    public static void m2336j(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        } else if (obj2 == null) {
            throw new NullPointerException("null value in entry: " + obj + "=null");
        }
    }

    /* renamed from: j0 */
    public static PorterDuff.Mode m2335j0(int i, PorterDuff.Mode mode) {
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

    @CanIgnoreReturnValue
    /* renamed from: k */
    public static int m2334k(int i, String str) {
        if (i >= 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i);
    }

    /* renamed from: k0 */
    public static void m2333k0(AnimatorSet animatorSet, List<Animator> list) {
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

    @CanIgnoreReturnValue
    /* renamed from: l */
    public static int m2332l(int i, int i2) {
        if (i >= 0 && i <= i2) {
            return i;
        }
        throw new IndexOutOfBoundsException(m2350c(i, i2, "index"));
    }

    /* renamed from: l0 */
    public static String m2331l0(File file) {
        Throwable th;
        boolean z;
        RandomAccessFile randomAccessFile = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
            try {
                long length = randomAccessFile2.length();
                byte[] bArr = ChannelConstants.f9186a;
                int length2 = bArr.length;
                byte[] bArr2 = new byte[length2];
                long length3 = length - bArr.length;
                randomAccessFile2.seek(length3);
                randomAccessFile2.readFully(bArr2);
                if (length2 == bArr.length) {
                    int i = 0;
                    while (true) {
                        byte[] bArr3 = ChannelConstants.f9186a;
                        if (i >= bArr3.length) {
                            z = true;
                            break;
                        } else if (bArr2[i] != bArr3[i]) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                z = false;
                if (z) {
                    long j = length3 - 2;
                    randomAccessFile2.seek(j);
                    byte[] bArr4 = new byte[2];
                    randomAccessFile2.readFully(bArr4);
                    int i2 = ByteBuffer.wrap(bArr4).order(ByteOrder.LITTLE_ENDIAN).getShort(0);
                    if (i2 > 0) {
                        randomAccessFile2.seek(j - i2);
                        byte[] bArr5 = new byte[i2];
                        randomAccessFile2.readFully(bArr5);
                        String str = new String(bArr5, "UTF-8");
                        randomAccessFile2.close();
                        return str;
                    }
                    throw new Exception("zip channel info not found");
                }
                throw new Exception("zip v1 magic not found");
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: m */
    public static void m2330m(int i, int i2, int i3) {
        String str;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                str = m2350c(i, i3, "start index");
            } else {
                str = (i2 < 0 || i2 > i3) ? m2350c(i2, i3, "end index") : m2341g0("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(str);
        }
    }

    /* renamed from: m0 */
    public static TypedValue m2329m0(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    /* renamed from: n */
    public static void m2328n(boolean z) {
        if (!z) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
    }

    /* renamed from: n0 */
    public static boolean m2327n0(Context context, int i, boolean z) {
        TypedValue m0 = m2329m0(context, i);
        return (m0 == null || m0.type != 18) ? z : m0.data != 0;
    }

    /* renamed from: o */
    public static void m2326o() {
        if (f22483d == null) {
            throw new IllegalStateException("ToastUtils has not been initialized");
        }
    }

    /* renamed from: o0 */
    public static int m2325o0(Context context, int i, String str) {
        TypedValue m0 = m2329m0(context, i);
        if (m0 != null) {
            return m0.data;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i)));
    }

    /* renamed from: p */
    public static int m2324p(long j) {
        int i = (int) j;
        if (((long) i) == j) {
            return i;
        }
        throw new IllegalArgumentException(m2341g0("Out of range: %s", Long.valueOf(j)));
    }

    /* renamed from: p0 */
    public static void m2323p0(View view, float f) {
        Drawable background = view.getBackground();
        if (background instanceof MaterialShapeDrawable) {
            MaterialShapeDrawable hVar = (MaterialShapeDrawable) background;
            MaterialShapeDrawable.C5077b bVar = hVar.f19615a;
            if (bVar.f19651o != f) {
                bVar.f19651o = f;
                hVar.m3878B();
            }
        }
    }

    /* renamed from: q */
    public static int m2322q(int i, int i2) {
        return ColorUtils.m8382c(i, (Color.alpha(i) * i2) / NeuQuant.maxnetpos);
    }

    /* renamed from: q0 */
    public static void m2321q0(View view, MaterialShapeDrawable hVar) {
        ElevationOverlayProvider aVar = hVar.f19615a.f19638b;
        if (aVar != null && aVar.f10150a) {
            float U = m2360U(view);
            MaterialShapeDrawable.C5077b bVar = hVar.f19615a;
            if (bVar.f19650n != U) {
                bVar.f19650n = U;
                hVar.m3878B();
            }
        }
    }

    /* renamed from: r */
    public static Component<?> m2320r(String str, String str2) {
        AutoValue_LibraryVersion cVar = new AutoValue_LibraryVersion(str, str2);
        Component.C2632b a = Component.m7760a(LibraryVersion.class);
        a.f11714d = 1;
        a.m7754d(new C2618a(cVar));
        return a.m7756b();
    }

    /* renamed from: r0 */
    public static void m2319r0(Toast toast) {
        f22483d = toast;
        IToastStrategy bVar = f22481b;
        if (bVar != null) {
            ((ToastStrategy) bVar).f5997c = toast;
        }
    }

    /* renamed from: s */
    public static Animator m2318s(CircularRevealWidget cVar, float f, float f2, float f3) {
        ObjectAnimator ofObject = ObjectAnimator.ofObject(cVar, (Property<CircularRevealWidget, V>) CircularRevealWidget.C1729c.f8443a, (TypeEvaluator) CircularRevealWidget.C1728b.f8441b, (Object[]) new CircularRevealWidget.C1731e[]{new CircularRevealWidget.C1731e(f, f2, f3)});
        CircularRevealWidget.C1731e revealInfo = cVar.getRevealInfo();
        if (revealInfo != null) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal((View) cVar, (int) f, (int) f2, revealInfo.f8447c, f3);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ofObject, createCircularReveal);
            return animatorSet;
        }
        throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
    }

    /* renamed from: s0 */
    public static synchronized void m2317s0(CharSequence charSequence) {
        synchronized (AnimatorSetCompat.class) {
            m2326o();
            Objects.requireNonNull(f22480a);
            if (!(charSequence == null || "".equals(charSequence.toString()))) {
                ToastStrategy fVar = (ToastStrategy) f22481b;
                if ((fVar.f5995a.isEmpty() || !fVar.f5995a.contains(charSequence)) && !fVar.f5995a.offer(charSequence)) {
                    fVar.f5995a.poll();
                    fVar.f5995a.offer(charSequence);
                }
                if (!fVar.f5996b) {
                    fVar.f5996b = true;
                    fVar.sendEmptyMessageDelayed(1, 300L);
                }
            }
        }
    }

    /* renamed from: t */
    public static CornerTreatment m2316t(int i) {
        if (i == 0) {
            return new RoundedCornerTreatment();
        }
        if (i != 1) {
            return new RoundedCornerTreatment();
        }
        return new CutCornerTreatment();
    }

    /* renamed from: t0 */
    public static int m2315t0(int i) {
        return (int) (Integer.rotateLeft((int) (i * (-862048943)), 15) * 461845907);
    }

    /* renamed from: u */
    public static TextView m2314u(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        Objects.requireNonNull(f22482c);
        gradientDrawable.setColor(BannerConfig.INDICATOR_SELECTED_COLOR);
        gradientDrawable.setCornerRadius(((ToastBlackStyle) f22482c).m9380a(8.0f));
        TextView textView = new TextView(context);
        textView.setId(16908299);
        Objects.requireNonNull(f22482c);
        textView.setTextColor(-285212673);
        textView.setTextSize(0, (int) TypedValue.applyDimension(2, 14.0f, ((ToastBlackStyle) f22482c).f6791a.getResources().getDisplayMetrics()));
        textView.setPaddingRelative(f22482c.mo9379b(), f22482c.mo9378c(), f22482c.mo9379b(), f22482c.mo9378c());
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        textView.setBackground(gradientDrawable);
        Objects.requireNonNull(f22482c);
        textView.setZ(30);
        Objects.requireNonNull(f22482c);
        Objects.requireNonNull(f22482c);
        textView.setMaxLines(5);
        return textView;
    }

    /* renamed from: u0 */
    public static int m2313u0(@NullableDecl Object obj) {
        return m2315t0(obj == null ? 0 : obj.hashCode());
    }

    /* renamed from: v */
    public static void m2312v(List<Component<?>> list) {
        Set<C2634t> set;
        HashMap hashMap = new HashMap(list.size());
        Iterator<Component<?>> it = list.iterator();
        while (true) {
            int i = 0;
            if (it.hasNext()) {
                Component<?> next = it.next();
                C2634t tVar = new C2634t(next);
                for (Class<? super Object> cls : next.f11705a) {
                    C2635u uVar = new C2635u(cls, !next.m7759b(), null);
                    if (!hashMap.containsKey(uVar)) {
                        hashMap.put(uVar, new HashSet());
                    }
                    Set set2 = (Set) hashMap.get(uVar);
                    if (set2.isEmpty() || uVar.f11728b) {
                        set2.add(tVar);
                    } else {
                        throw new IllegalArgumentException(String.format("Multiple components provide %s.", cls));
                    }
                }
            } else {
                for (Set<C2634t> set3 : hashMap.values()) {
                    for (C2634t tVar2 : set3) {
                        for (Dependency vVar : tVar2.f11724a.f11706b) {
                            if ((vVar.f11731c == 0) && (set = (Set) hashMap.get(new C2635u(vVar.f11729a, vVar.m7743a(), null))) != null) {
                                for (C2634t tVar3 : set) {
                                    tVar2.f11725b.add(tVar3);
                                    tVar3.f11726c.add(tVar2);
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                for (Set set4 : hashMap.values()) {
                    hashSet.addAll(set4);
                }
                HashSet hashSet2 = new HashSet();
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    C2634t tVar4 = (C2634t) it2.next();
                    if (tVar4.m7744a()) {
                        hashSet2.add(tVar4);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    C2634t tVar5 = (C2634t) hashSet2.iterator().next();
                    hashSet2.remove(tVar5);
                    i++;
                    for (C2634t tVar6 : tVar5.f11725b) {
                        tVar6.f11726c.remove(tVar5);
                        if (tVar6.m7744a()) {
                            hashSet2.add(tVar6);
                        }
                    }
                }
                if (i != list.size()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it3 = hashSet.iterator();
                    while (it3.hasNext()) {
                        C2634t tVar7 = (C2634t) it3.next();
                        if (!tVar7.m7744a() && !tVar7.f11725b.isEmpty()) {
                            arrayList.add(tVar7.f11724a);
                        }
                    }
                    throw new DependencyCycleException(arrayList);
                }
                return;
            }
        }
    }

    /* renamed from: v0 */
    public static int[] m2311v0(Collection<? extends Number> collection) {
        if (collection instanceof Ints) {
            Ints aVar = (Ints) collection;
            return Arrays.copyOfRange(aVar.array, aVar.start, aVar.end);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            Object obj = array[i];
            Objects.requireNonNull(obj);
            iArr[i] = ((Number) obj).intValue();
        }
        return iArr;
    }

    /* renamed from: w */
    public static int m2310w(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: w0 */
    public static String m2309w0(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt >= 'A' && charAt <= 'Z') {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (c >= 'A' && c <= 'Z') {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    /* renamed from: x */
    public static float m2308x(float f, float f2, float f3, float f4) {
        return (float) Math.hypot(f3 - f, f4 - f2);
    }

    /* renamed from: x0 */
    public static String m2307x0(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt >= 'a' && charAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (c >= 'a' && c <= 'z') {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    /* renamed from: y */
    public static float m2306y(float f, float f2, float f3, float f4, float f5, float f6) {
        float x = m2308x(f, f2, f3, f4);
        float x2 = m2308x(f, f2, f5, f4);
        float x3 = m2308x(f, f2, f5, f6);
        float x4 = m2308x(f, f2, f3, f6);
        return (x <= x2 || x <= x3 || x <= x4) ? (x2 <= x3 || x2 <= x4) ? x3 > x4 ? x3 : x4 : x2 : x;
    }

    /* renamed from: y0 */
    public static PorterDuffColorFilter m2305y0(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(drawable.getState(), 0), mode);
    }

    /* renamed from: z */
    public static void m2304z(View view, AbstractC2872r rVar) {
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        ViewCompat.m6521r(view, new C2870p(rVar, new C2873s(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom())));
        if (view.isAttachedToWindow()) {
            view.requestApplyInsets();
        } else {
            view.addOnAttachStateChangeListener(new View$OnAttachStateChangeListenerC2871q());
        }
    }
}
