package tencent.p681v6;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.media.MediaFormat;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Trace;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Log;
import com.qq.ssw6.R;
import com.umeng.commonsdk.proguard.TBinaryProtocol;
import com.umeng.commonsdk.proguard.TType;
import java.io.File;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.dataflow.qual.Pure;
import org.xmlpull.v1.XmlPullParser;
import tencent.p060b9.Predicate;
import tencent.p090c7.C1259f;
import tencent.p090c7.C1260g;
import tencent.p217g7.C2141b;
import tencent.p310j7.C2600a;
import tencent.p310j7.C2601b;
import tencent.p340k6.Cue;
import tencent.p465o7.AbstractC3752fa;
import tencent.p465o7.AbstractC3763g6;
import tencent.p465o7.AbstractC3766g9;
import tencent.p465o7.AbstractC3801j;
import tencent.p465o7.AbstractC3831l;
import tencent.p465o7.AbstractC3882o5;
import tencent.p465o7.AbstractC3891p;
import tencent.p465o7.AbstractC3929r7;
import tencent.p465o7.AbstractC3974u7;
import tencent.p465o7.AbstractC4005w8;
import tencent.p465o7.AbstractC4018x6;
import tencent.p465o7.AbstractC4047z7;
import tencent.p465o7.C3675a8;
import tencent.p465o7.C3705c8;
import tencent.p465o7.C3726e;
import tencent.p465o7.C3741f;
import tencent.p465o7.C3747f5;
import tencent.p465o7.C3756g;
import tencent.p465o7.C3771h;
import tencent.p465o7.C3778h6;
import tencent.p465o7.C3786i;
import tencent.p465o7.C3793i6;
import tencent.p465o7.C3806j4;
import tencent.p465o7.C3812ja;
import tencent.p465o7.C3846m;
import tencent.p465o7.C3861n;
import tencent.p465o7.C3883o6;
import tencent.p465o7.C3906q;
import tencent.p465o7.C3951t;
import tencent.p465o7.C3966u;
import tencent.p465o7.C3988v6;
import tencent.p465o7.C3989v7;
import tencent.p465o7.C3991v9;
import tencent.p465o7.C4034y8;
import tencent.p465o7.EnumC3832l0;
import tencent.p558r7.C4776b;
import tencent.p558r7.C5068z3;
import tencent.p583s1.outline;
import tencent.p620t7.AbstractC5415h;
import tencent.p620t7.AbstractC5419l;
import tencent.p620t7.C5410d0;
import tencent.p620t7.C5417j;
import tencent.p620t7.C5418k;
import tencent.p620t7.C5420m;
import tencent.p620t7.RunnableC5412e0;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.v6.h0 */
/* loaded from: classes.dex */
public final class C5817h0 {

    /* renamed from: a */
    public static Boolean f22360a;

    /* renamed from: b */
    public static Boolean f22361b;

    /* renamed from: c */
    public static Boolean f22362c;

    /* renamed from: d */
    public static Context f22363d;

    /* renamed from: e */
    public static Boolean f22364e;

    /* renamed from: f */
    public static C4776b f22365f;

    /* renamed from: A */
    public static int[] m2527A(Parcel parcel, int i) {
        int Z = m2477Z(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Z == 0) {
            return null;
        }
        int[] createIntArray = parcel.createIntArray();
        parcel.setDataPosition(dataPosition + Z);
        return createIntArray;
    }

    /* renamed from: A0 */
    public static String m2526A0(AbstractC4018x6 x6Var) {
        StringBuilder sb = new StringBuilder(x6Var.mo5563h());
        for (int i = 0; i < x6Var.mo5563h(); i++) {
            byte f = x6Var.mo5565f(i);
            if (f == 34) {
                sb.append("\\\"");
            } else if (f == 39) {
                sb.append("\\'");
            } else if (f != 92) {
                switch (f) {
                    case 7:
                        sb.append("\\a");
                        continue;
                    case 8:
                        sb.append("\\b");
                        continue;
                    case 9:
                        sb.append("\\t");
                        continue;
                    case 10:
                        sb.append("\\n");
                        continue;
                    case 11:
                        sb.append("\\v");
                        continue;
                    case 12:
                        sb.append("\\f");
                        continue;
                    case 13:
                        sb.append("\\r");
                        continue;
                    default:
                        if (f < 32 || f > 126) {
                            sb.append('\\');
                            sb.append((char) (((f >>> 6) & 3) + 48));
                            sb.append((char) (((f >>> 3) & 7) + 48));
                            sb.append((char) ((f & 7) + 48));
                            break;
                        } else {
                            sb.append((char) f);
                            continue;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* renamed from: B */
    public static <T extends Parcelable> T m2525B(Parcel parcel, int i, Parcelable.Creator<T> creator) {
        int Z = m2477Z(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Z == 0) {
            return null;
        }
        T createFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + Z);
        return createFromParcel;
    }

    /* renamed from: B0 */
    public static void m2524B0(Parcel parcel, int i, int i2, int i3) {
        if (i2 != i3) {
            String hexString = Integer.toHexString(i2);
            StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 46);
            sb.append("Expected size ");
            sb.append(i3);
            sb.append(" got ");
            sb.append(i2);
            throw new C2141b(outline.m3652N(sb, " (0x", hexString, ")"), parcel);
        }
    }

    /* renamed from: C */
    public static String m2523C(Parcel parcel, int i) {
        int Z = m2477Z(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Z == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + Z);
        return readString;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002a, code lost:
        if (r0 == false) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e1  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* renamed from: C0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m2522C0(tencent.p558r7.C5068z3 r15, android.database.sqlite.SQLiteDatabase r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String[] r20) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p681v6.C5817h0.m2522C0(tencent.r7.z3, android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String, java.lang.String, java.lang.String[]):void");
    }

    /* renamed from: D */
    public static <T> T[] m2521D(Parcel parcel, int i, Parcelable.Creator<T> creator) {
        int Z = m2477Z(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Z == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + Z);
        return tArr;
    }

    /* renamed from: D0 */
    public static int m2520D0(int i) {
        int[] iArr = {1, 2, 3, 4, 5, 6};
        for (int i2 = 0; i2 < 6; i2++) {
            int i3 = iArr[i2];
            int i4 = i3 - 1;
            if (i3 == 0) {
                throw null;
            } else if (i4 == i) {
                return i3;
            }
        }
        return 1;
    }

    /* renamed from: E */
    public static void m2519E() {
        if (C6958m0.f26345a >= 18) {
            Trace.endSection();
        }
    }

    /* renamed from: E0 */
    public static int m2518E0(double d) {
        int i;
        if (Double.isNaN(d) || Double.isInfinite(d) || d == 0.0d) {
            return 0;
        }
        return (int) ((Math.floor(Math.abs(d)) * (i > 0 ? 1 : -1)) % 4.294967296E9d);
    }

    /* renamed from: F */
    public static void m2517F(Parcel parcel, int i) {
        if (parcel.dataPosition() != i) {
            throw new C2141b(outline.m3609p(37, "Overread allowed size end=", i), parcel);
        }
    }

    /* renamed from: F0 */
    public static int m2516F0(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* renamed from: G */
    public static boolean m2515G(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: G0 */
    public static C3741f m2514G0(C3741f fVar, C3806j4 j4Var, AbstractC3801j jVar, Boolean bool, Boolean bool2) {
        C3741f fVar2 = new C3741f();
        Iterator s = fVar.m6244s();
        while (s.hasNext()) {
            int intValue = ((Integer) s.next()).intValue();
            if (fVar.m6240x(intValue)) {
                AbstractC3891p a = jVar.mo5609a(j4Var, Arrays.asList(fVar.m6246q(intValue), new C3786i(Double.valueOf(intValue)), fVar));
                if (a.mo5677g().equals(bool)) {
                    return fVar2;
                }
                if (bool2 == null || a.mo5677g().equals(bool2)) {
                    fVar2.m6241w(intValue, a);
                }
            }
        }
        return fVar2;
    }

    /* renamed from: H */
    public static <TResult> AbstractC5415h<TResult> m2513H(TResult tresult) {
        C5410d0 d0Var = new C5410d0();
        d0Var.m3384n(tresult);
        return d0Var;
    }

    /* renamed from: H0 */
    public static AbstractC3891p m2512H0(Object obj) {
        if (obj == null) {
            return AbstractC3891p.f15994H;
        }
        if (obj instanceof String) {
            return new C3951t((String) obj);
        }
        if (obj instanceof Double) {
            return new C3786i((Double) obj);
        }
        if (obj instanceof Long) {
            return new C3786i(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new C3786i(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new C3756g((Boolean) obj);
        }
        if (obj instanceof Map) {
            C3846m mVar = new C3846m();
            Map map = (Map) obj;
            for (Object obj2 : map.keySet()) {
                AbstractC3891p H0 = m2512H0(map.get(obj2));
                if (obj2 != null) {
                    if (!(obj2 instanceof String)) {
                        obj2 = obj2.toString();
                    }
                    mVar.mo5983o((String) obj2, H0);
                }
            }
            return mVar;
        } else if (obj instanceof List) {
            C3741f fVar = new C3741f();
            for (Object obj3 : (List) obj) {
                fVar.m6241w(fVar.m6247p(), m2512H0(obj3));
            }
            return fVar;
        } else {
            throw new IllegalArgumentException("Invalid value type");
        }
    }

    /* renamed from: I */
    public static String m2511I(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (xmlPullParser.getAttributeName(i).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    /* renamed from: I0 */
    public static void m2510I0(Bundle bundle, Object obj) {
        if (obj instanceof Double) {
            bundle.putDouble("value", ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            bundle.putLong("value", ((Long) obj).longValue());
        } else {
            bundle.putString("value", obj.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x001f A[LOOP:0: B:3:0x0002->B:17:0x001f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x001e A[SYNTHETIC] */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m2509J(int r5, int r6) {
        /*
            r0 = 1
            r1 = r0
        L2:
            r2 = 2
            if (r1 > r2) goto L22
            int r3 = r5 + r1
            int r3 = r3 % 3
            if (r3 == 0) goto L15
            r4 = 0
            if (r3 == r0) goto L17
            if (r3 == r2) goto L11
            goto L1c
        L11:
            r2 = r6 & 2
            if (r2 == 0) goto L1c
        L15:
            r4 = r0
            goto L1c
        L17:
            r2 = r6 & 1
            if (r2 == 0) goto L1c
            goto L15
        L1c:
            if (r4 == 0) goto L1f
            return r3
        L1f:
            int r1 = r1 + 1
            goto L2
        L22:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p681v6.C5817h0.m2509J(int, int):int");
    }

    /* renamed from: J0 */
    public static void m2508J0(Parcel parcel, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(dataPosition - i);
        parcel.setDataPosition(dataPosition);
    }

    /* renamed from: K */
    public static int[] m2507K(String str) {
        int i;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(str)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = str.length();
        int indexOf = str.indexOf(35);
        if (indexOf != -1) {
            length = indexOf;
        }
        int indexOf2 = str.indexOf(63);
        if (indexOf2 == -1 || indexOf2 > length) {
            indexOf2 = length;
        }
        int indexOf3 = str.indexOf(47);
        if (indexOf3 == -1 || indexOf3 > indexOf2) {
            indexOf3 = indexOf2;
        }
        int indexOf4 = str.indexOf(58);
        if (indexOf4 > indexOf3) {
            indexOf4 = -1;
        }
        int i2 = indexOf4 + 2;
        if (i2 < indexOf2 && str.charAt(indexOf4 + 1) == '/' && str.charAt(i2) == '/') {
            i = str.indexOf(47, indexOf4 + 3);
            if (i == -1 || i > indexOf2) {
                i = indexOf2;
            }
        } else {
            i = indexOf4 + 1;
        }
        iArr[0] = indexOf4;
        iArr[1] = i;
        iArr[2] = indexOf2;
        iArr[3] = length;
        return iArr;
    }

    /* renamed from: K0 */
    public static void m2506K0(Parcel parcel, int i, int i2) {
        int Z = m2477Z(parcel, i);
        if (Z != i2) {
            String hexString = Integer.toHexString(Z);
            StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 46);
            sb.append("Expected size ");
            sb.append(i2);
            sb.append(" got ");
            sb.append(Z);
            throw new C2141b(outline.m3652N(sb, " (0x", hexString, ")"), parcel);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0175, code lost:
        if (r0.equals("video/mp2t") == false) goto L24;
     */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m2505L(java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 592
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p681v6.C5817h0.m2505L(java.lang.String):int");
    }

    /* renamed from: L0 */
    public static void m2504L0(C5068z3 z3Var, SQLiteDatabase sQLiteDatabase) {
        if (z3Var != null) {
            File file = new File(sQLiteDatabase.getPath());
            if (!file.setReadable(false, false)) {
                z3Var.f19581i.m3909a("Failed to turn off database read permission");
            }
            if (!file.setWritable(false, false)) {
                z3Var.f19581i.m3909a("Failed to turn off database write permission");
            }
            if (!file.setReadable(true, true)) {
                z3Var.f19581i.m3909a("Failed to turn on database read permission for owner");
            }
            if (!file.setWritable(true, true)) {
                z3Var.f19581i.m3909a("Failed to turn on database write permission for owner");
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Monitor must not be null");
    }

    /* renamed from: M */
    public static int m2503M(Map<String, List<String>> map) {
        List<String> list = map.get("Content-Type");
        return m2505L((list == null || list.isEmpty()) ? null : list.get(0));
    }

    /* renamed from: M0 */
    public static <T> void m2502M0(AbstractC5415h<T> hVar, AbstractC5419l<? super T> lVar) {
        Executor executor = C5417j.f20535b;
        hVar.mo3378c(executor, lVar);
        hVar.mo3379b(executor, lVar);
        hVar.mo3380a(executor, lVar);
    }

    /* renamed from: N */
    public static int m2501N(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        return (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) ? 14 : -1;
    }

    /* renamed from: N0 */
    public static final void m2500N0(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            for (Object obj2 : (List) obj) {
                m2500N0(sb, i, str, obj2);
            }
        } else if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                m2500N0(sb, i, str, entry);
            }
        } else {
            sb.append('\n');
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                sb.append(' ');
            }
            sb.append(str);
            if (obj instanceof String) {
                sb.append(": \"");
                AbstractC4018x6 x6Var = AbstractC4018x6.f16140a;
                sb.append(m2526A0(new C3988v6(((String) obj).getBytes(C3675a8.f15512a))));
                sb.append('\"');
            } else if (obj instanceof AbstractC4018x6) {
                sb.append(": \"");
                sb.append(m2526A0((AbstractC4018x6) obj));
                sb.append('\"');
            } else if (obj instanceof AbstractC3974u7) {
                sb.append(" {");
                m2486U0((AbstractC3974u7) obj, sb, i + 2);
                sb.append("\n");
                while (i2 < i) {
                    sb.append(' ');
                    i2++;
                }
                sb.append("}");
            } else if (obj instanceof Map.Entry) {
                sb.append(" {");
                Map.Entry entry2 = (Map.Entry) obj;
                int i4 = i + 2;
                m2500N0(sb, i4, "key", entry2.getKey());
                m2500N0(sb, i4, "value", entry2.getValue());
                sb.append("\n");
                while (i2 < i) {
                    sb.append(' ');
                    i2++;
                }
                sb.append("}");
            } else {
                sb.append(": ");
                sb.append(obj);
            }
        }
    }

    /* renamed from: O */
    public static boolean m2499O(XmlPullParser xmlPullParser, String str) {
        return (xmlPullParser.getEventType() == 3) && xmlPullParser.getName().equals(str);
    }

    /* renamed from: O0 */
    public static int m2498O0(C3806j4 j4Var) {
        int E0 = m2518E0(j4Var.m6105d("runtime.counter").mo5679b().doubleValue() + 1.0d);
        if (E0 <= 1000000) {
            j4Var.m6103f("runtime.counter", new C3786i(Double.valueOf(E0)));
            return E0;
        }
        throw new IllegalStateException("Instructions allowed exceeded");
    }

    /* renamed from: P */
    public static boolean m2497P(Context context, int i) {
        if (!m2450i0(context, i, "com.google.android.gms")) {
            return false;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.gms", 64);
            C1260g a = C1260g.m9497a(context);
            Objects.requireNonNull(a);
            if (packageInfo == null) {
                return false;
            }
            if (!C1260g.m9494d(packageInfo, false)) {
                if (!C1260g.m9494d(packageInfo, true)) {
                    return false;
                }
                if (!C1259f.m9498a(a.f6608a)) {
                    Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
                    return false;
                }
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            if (Log.isLoggable("UidVerifier", 3)) {
                Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
            }
            return false;
        }
    }

    /* renamed from: P0 */
    public static int m2496P0(AbstractC3766g9 g9Var, byte[] bArr, int i, int i2, int i3, C3883o6 o6Var) {
        C4034y8 y8Var = (C4034y8) g9Var;
        Object r = ((AbstractC3974u7) y8Var.f16155e).mo5488r(4, null, null);
        int A = y8Var.m5545A(r, bArr, i, i2, i3, o6Var);
        y8Var.mo5459b(r);
        o6Var.f15981c = r;
        return A;
    }

    /* renamed from: Q */
    public static synchronized boolean m2495Q(Context context) {
        Boolean bool;
        synchronized (C5817h0.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = f22363d;
            if (!(context2 == null || (bool = f22364e) == null || context2 != applicationContext)) {
                return bool.booleanValue();
            }
            f22364e = null;
            Boolean valueOf = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
            f22364e = valueOf;
            f22363d = applicationContext;
            return valueOf.booleanValue();
        }
    }

    /* renamed from: Q0 */
    public static AbstractC3891p m2494Q0(C3741f fVar, C3806j4 j4Var, List list, boolean z) {
        AbstractC3891p pVar;
        m2455g1("reduce", 1, list);
        m2449i1("reduce", 2, list);
        AbstractC3891p b = j4Var.m6107b((AbstractC3891p) list.get(0));
        if (b instanceof AbstractC3801j) {
            if (list.size() == 2) {
                pVar = j4Var.m6107b((AbstractC3891p) list.get(1));
                if (pVar instanceof C3771h) {
                    throw new IllegalArgumentException("Failed to parse initial value");
                }
            } else if (fVar.m6247p() != 0) {
                pVar = null;
            } else {
                throw new IllegalStateException("Empty array with no initial value error");
            }
            AbstractC3801j jVar = (AbstractC3801j) b;
            int p = fVar.m6247p();
            int i = z ? 0 : p - 1;
            int i2 = -1;
            int i3 = z ? p - 1 : 0;
            if (true == z) {
                i2 = 1;
            }
            if (pVar == null) {
                pVar = fVar.m6246q(i);
                i += i2;
            }
            while ((i3 - i) * i2 >= 0) {
                if (fVar.m6240x(i)) {
                    pVar = jVar.mo5609a(j4Var, Arrays.asList(pVar, fVar.m6246q(i), new C3786i(Double.valueOf(i)), fVar));
                    if (!(pVar instanceof C3771h)) {
                        i += i2;
                    } else {
                        throw new IllegalStateException("Reduce operation failed");
                    }
                } else {
                    i += i2;
                }
            }
            return pVar;
        }
        throw new IllegalArgumentException("Callback should be a method");
    }

    /* renamed from: R */
    public static boolean m2493R(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 2;
    }

    /* renamed from: R0 */
    public static final String m2492R0(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (Character.isUpperCase(charAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(charAt));
        }
        return sb.toString();
    }

    /* renamed from: S */
    public static boolean m2491S(XmlPullParser xmlPullParser, String str) {
        return m2493R(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    /* renamed from: S0 */
    public static int m2490S0(AbstractC3766g9 g9Var, byte[] bArr, int i, int i2, C3883o6 o6Var) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = m2446j1(i4, bArr, i3, o6Var);
            i4 = o6Var.f15979a;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw C3705c8.m6308d();
        }
        Object a = g9Var.mo5460a();
        int i6 = i4 + i5;
        g9Var.mo5456e(a, bArr, i5, i6, o6Var);
        g9Var.mo5459b(a);
        o6Var.f15981c = a;
        return i6;
    }

    /* renamed from: T */
    public static void m2489T(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    /* renamed from: T0 */
    public static long m2488T0(double d) {
        return m2518E0(d) & 4294967295L;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01be A[SYNTHETIC] */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList<tencent.p027a7.Projection.C0852a> m2487U(tencent.p774y6.ParsableByteArray r27) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p681v6.C5817h0.m2487U(tencent.y6.b0):java.util.ArrayList");
    }

    /* renamed from: U0 */
    public static void m2486U0(AbstractC4005w8 w8Var, StringBuilder sb, int i) {
        Method[] declaredMethods;
        boolean equals;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        TreeSet treeSet = new TreeSet();
        for (Method method : w8Var.getClass().getDeclaredMethods()) {
            hashMap2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                hashMap.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String substring = str.startsWith("get") ? str.substring(3) : str;
            if (substring.endsWith("List") && !substring.endsWith("OrBuilderList") && !substring.equals("List")) {
                String concat = String.valueOf(substring.substring(0, 1).toLowerCase()).concat(String.valueOf(substring.substring(1, substring.length() - 4)));
                Method method2 = (Method) hashMap.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    m2500N0(sb, i, m2492R0(concat), AbstractC3974u7.m5663o(method2, w8Var, new Object[0]));
                }
            }
            if (substring.endsWith("Map") && !substring.equals("Map")) {
                String concat2 = String.valueOf(substring.substring(0, 1).toLowerCase()).concat(String.valueOf(substring.substring(1, substring.length() - 3)));
                Method method3 = (Method) hashMap.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    m2500N0(sb, i, m2492R0(concat2), AbstractC3974u7.m5663o(method3, w8Var, new Object[0]));
                }
            }
            if (((Method) hashMap2.get("set".concat(substring))) != null && (!substring.endsWith("Bytes") || !hashMap.containsKey("get".concat(String.valueOf(substring.substring(0, substring.length() - 5)))))) {
                String concat3 = String.valueOf(substring.substring(0, 1).toLowerCase()).concat(String.valueOf(substring.substring(1)));
                Method method4 = (Method) hashMap.get("get".concat(substring));
                Method method5 = (Method) hashMap.get("has".concat(substring));
                if (method4 != null) {
                    Object o = AbstractC3974u7.m5663o(method4, w8Var, new Object[0]);
                    if (method5 == null) {
                        if (o instanceof Boolean) {
                            if (((Boolean) o).booleanValue()) {
                                m2500N0(sb, i, m2492R0(concat3), o);
                            }
                        } else if (o instanceof Integer) {
                            if (((Integer) o).intValue() != 0) {
                                m2500N0(sb, i, m2492R0(concat3), o);
                            }
                        } else if (o instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) o).floatValue()) != 0) {
                                m2500N0(sb, i, m2492R0(concat3), o);
                            }
                        } else if (!(o instanceof Double)) {
                            if (o instanceof String) {
                                equals = o.equals("");
                            } else if (o instanceof AbstractC4018x6) {
                                equals = o.equals(AbstractC4018x6.f16140a);
                            } else if (!(o instanceof AbstractC4005w8)) {
                                if ((o instanceof Enum) && ((Enum) o).ordinal() == 0) {
                                }
                                m2500N0(sb, i, m2492R0(concat3), o);
                            } else if (o != ((AbstractC4005w8) o).mo5554a()) {
                                m2500N0(sb, i, m2492R0(concat3), o);
                            }
                            if (!equals) {
                                m2500N0(sb, i, m2492R0(concat3), o);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) o).doubleValue()) != 0) {
                            m2500N0(sb, i, m2492R0(concat3), o);
                        }
                    } else if (((Boolean) AbstractC3974u7.m5663o(method5, w8Var, new Object[0])).booleanValue()) {
                        m2500N0(sb, i, m2492R0(concat3), o);
                    }
                }
            }
        }
        if (!(w8Var instanceof AbstractC3929r7)) {
            C3991v9 v9Var = ((AbstractC3974u7) w8Var).zzc;
            if (v9Var != null) {
                for (int i2 = 0; i2 < v9Var.f16110a; i2++) {
                    m2500N0(sb, i, String.valueOf(v9Var.f16111b[i2] >>> 3), v9Var.f16112c[i2]);
                }
                return;
            }
            return;
        }
        AbstractC3929r7 r7Var = (AbstractC3929r7) w8Var;
        throw null;
    }

    /* renamed from: V */
    public static boolean m2485V(Parcel parcel, int i) {
        m2506K0(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    /* renamed from: V0 */
    public static /* bridge */ /* synthetic */ boolean m2484V0(byte b) {
        return b >= 0;
    }

    /* renamed from: W */
    public static IBinder m2483W(Parcel parcel, int i) {
        int Z = m2477Z(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Z == 0) {
            return null;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + Z);
        return readStrongBinder;
    }

    /* renamed from: W0 */
    public static int m2482W0(AbstractC3766g9 g9Var, int i, byte[] bArr, int i2, int i3, AbstractC4047z7 z7Var, C3883o6 o6Var) {
        int S0 = m2490S0(g9Var, bArr, i2, i3, o6Var);
        z7Var.add(o6Var.f15981c);
        while (S0 < i3) {
            int h1 = m2452h1(bArr, S0, o6Var);
            if (i != o6Var.f15979a) {
                break;
            }
            S0 = m2490S0(g9Var, bArr, h1, i3, o6Var);
            z7Var.add(o6Var.f15981c);
        }
        return S0;
    }

    /* renamed from: X */
    public static int m2481X(Parcel parcel, int i) {
        m2506K0(parcel, i, 4);
        return parcel.readInt();
    }

    /* renamed from: X0 */
    public static EnumC3832l0 m2480X0(String str) {
        EnumC3832l0 l0Var = null;
        if (str != null && !str.isEmpty()) {
            l0Var = (EnumC3832l0) EnumC3832l0.f15839y0.get(Integer.valueOf(Integer.parseInt(str)));
        }
        if (l0Var != null) {
            return l0Var;
        }
        throw new IllegalArgumentException(String.format("Unsupported commandId %s", str));
    }

    /* renamed from: Y */
    public static long m2479Y(Parcel parcel, int i) {
        m2506K0(parcel, i, 8);
        return parcel.readLong();
    }

    /* renamed from: Y0 */
    public static boolean m2478Y0(byte b) {
        return b > -65;
    }

    /* renamed from: Z */
    public static int m2477Z(Parcel parcel, int i) {
        return (i & TBinaryProtocol.f4197a) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    /* renamed from: Z0 */
    public static int m2476Z0(byte[] bArr, int i, AbstractC4047z7 z7Var, C3883o6 o6Var) {
        C3989v7 v7Var = (C3989v7) z7Var;
        int h1 = m2452h1(bArr, i, o6Var);
        int i2 = o6Var.f15979a + h1;
        while (h1 < i2) {
            h1 = m2452h1(bArr, h1, o6Var);
            v7Var.m5618i(o6Var.f15979a);
        }
        if (h1 == i2) {
            return h1;
        }
        throw C3705c8.m6308d();
    }

    /* renamed from: a */
    public static void m2475a(int i, String str, int i2) {
        int glCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 1) {
            String glGetShaderInfoLog = GLES20.glGetShaderInfoLog(glCreateShader);
            StringBuilder sb = new StringBuilder(outline.m3657I(str, outline.m3657I(glGetShaderInfoLog, 10)));
            sb.append(glGetShaderInfoLog);
            sb.append(", source: ");
            sb.append(str);
            Log.e("GlUtil", sb.toString());
        }
        GLES20.glAttachShader(i2, glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        m2448j();
    }

    /* renamed from: a0 */
    public static String m2474a0(StringBuilder sb, int i, int i2) {
        int i3;
        int i4;
        if (i >= i2) {
            return sb.toString();
        }
        if (sb.charAt(i) == '/') {
            i++;
        }
        int i5 = i;
        int i6 = i5;
        while (i5 <= i2) {
            if (i5 == i2) {
                i3 = i5;
            } else if (sb.charAt(i5) == '/') {
                i3 = i5 + 1;
            } else {
                i5++;
            }
            int i7 = i6 + 1;
            if (i5 == i7 && sb.charAt(i6) == '.') {
                sb.delete(i6, i3);
                i2 -= i3 - i6;
            } else {
                if (i5 == i6 + 2 && sb.charAt(i6) == '.' && sb.charAt(i7) == '.') {
                    i4 = sb.lastIndexOf("/", i6 - 2) + 1;
                    int i8 = i4 > i ? i4 : i;
                    sb.delete(i8, i3);
                    i2 -= i3 - i8;
                } else {
                    i4 = i5 + 1;
                }
                i6 = i4;
            }
            i5 = i6;
        }
        return sb.toString();
    }

    /* renamed from: a1 */
    public static Object m2473a1(AbstractC3891p pVar) {
        if (AbstractC3891p.f15994H.equals(pVar)) {
            return null;
        }
        if (AbstractC3891p.f15993G.equals(pVar)) {
            return "";
        }
        if (pVar instanceof C3846m) {
            return m2467c1((C3846m) pVar);
        }
        if (pVar instanceof C3741f) {
            ArrayList arrayList = new ArrayList();
            C3741f fVar = (C3741f) pVar;
            Objects.requireNonNull(fVar);
            C3726e eVar = new C3726e(fVar);
            while (eVar.hasNext()) {
                Object a1 = m2473a1((AbstractC3891p) eVar.next());
                if (a1 != null) {
                    arrayList.add(a1);
                }
            }
            return arrayList;
        } else if (!pVar.mo5679b().isNaN()) {
            return pVar.mo5679b();
        } else {
            return pVar.mo5676h();
        }
    }

    /* renamed from: b */
    public static <TResult> TResult m2472b(AbstractC5415h<TResult> hVar) {
        m2433o("Must not be called on the main application thread");
        m2430p(hVar, "Task must not be null");
        if (hVar.mo3371j()) {
            return (TResult) m2411y0(hVar);
        }
        C5418k kVar = new C5418k();
        m2502M0(hVar, kVar);
        kVar.f20536a.await();
        return (TResult) m2411y0(hVar);
    }

    /* renamed from: b0 */
    public static void m2471b0(Cue.C2844b bVar) {
        bVar.f12591k = -3.4028235E38f;
        bVar.f12590j = Integer.MIN_VALUE;
        CharSequence charSequence = bVar.f12581a;
        if (charSequence instanceof Spanned) {
            if (!(charSequence instanceof Spannable)) {
                bVar.f12581a = SpannableString.valueOf(charSequence);
            }
            CharSequence charSequence2 = bVar.f12581a;
            Objects.requireNonNull(charSequence2);
            m2468c0((Spannable) charSequence2, C5811c0.f22339a);
        }
    }

    /* renamed from: b1 */
    public static int m2470b1(byte[] bArr, int i, C3883o6 o6Var) {
        int h1 = m2452h1(bArr, i, o6Var);
        int i2 = o6Var.f15979a;
        if (i2 < 0) {
            throw C3705c8.m6310b();
        } else if (i2 == 0) {
            o6Var.f15981c = "";
            return h1;
        } else {
            o6Var.f15981c = new String(bArr, h1, i2, C3675a8.f15512a);
            return h1 + i2;
        }
    }

    /* renamed from: c */
    public static <TResult> TResult m2469c(AbstractC5415h<TResult> hVar, long j, TimeUnit timeUnit) {
        m2433o("Must not be called on the main application thread");
        m2430p(hVar, "Task must not be null");
        m2430p(timeUnit, "TimeUnit must not be null");
        if (hVar.mo3371j()) {
            return (TResult) m2411y0(hVar);
        }
        C5418k kVar = new C5418k();
        m2502M0(hVar, kVar);
        if (kVar.f20536a.await(j, timeUnit)) {
            return (TResult) m2411y0(hVar);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    /* renamed from: c0 */
    public static void m2468c0(Spannable spannable, Predicate<Object> fVar) {
        Object[] spans;
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            if (fVar.apply(obj)) {
                spannable.removeSpan(obj);
            }
        }
    }

    /* renamed from: c1 */
    public static Map m2467c1(C3846m mVar) {
        HashMap hashMap = new HashMap();
        Objects.requireNonNull(mVar);
        Iterator it = new ArrayList(mVar.f15874a.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Object a1 = m2473a1(mVar.mo5984m(str));
            if (a1 != null) {
                hashMap.put(str, a1);
            }
        }
        return hashMap;
    }

    /* renamed from: d */
    public static void m2466d(String str) {
        if (C6958m0.f26345a >= 18) {
            Trace.beginSection(str);
        }
    }

    /* renamed from: d0 */
    public static String m2465d0(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        int[] K = m2507K(str2);
        if (K[0] != -1) {
            sb.append(str2);
            m2474a0(sb, K[1], K[2]);
            return sb.toString();
        }
        int[] K2 = m2507K(str);
        if (K[3] == 0) {
            sb.append((CharSequence) str, 0, K2[3]);
            sb.append(str2);
            return sb.toString();
        } else if (K[2] == 0) {
            sb.append((CharSequence) str, 0, K2[2]);
            sb.append(str2);
            return sb.toString();
        } else if (K[1] != 0) {
            int i = K2[0] + 1;
            sb.append((CharSequence) str, 0, i);
            sb.append(str2);
            return m2474a0(sb, K[1] + i, i + K[2]);
        } else if (str2.charAt(K[1]) == '/') {
            sb.append((CharSequence) str, 0, K2[1]);
            sb.append(str2);
            return m2474a0(sb, K2[1], K2[1] + K[2]);
        } else if (K2[0] + 2 >= K2[1] || K2[1] != K2[2]) {
            int lastIndexOf = str.lastIndexOf(47, K2[2] - 1);
            int i2 = lastIndexOf == -1 ? K2[1] : lastIndexOf + 1;
            sb.append((CharSequence) str, 0, i2);
            sb.append(str2);
            return m2474a0(sb, K2[1], i2 + K[2]);
        } else {
            sb.append((CharSequence) str, 0, K2[1]);
            sb.append('/');
            sb.append(str2);
            return m2474a0(sb, K2[1], K2[1] + K[2] + 1);
        }
    }

    /* renamed from: d1 */
    public static int m2464d1(byte[] bArr, int i, C3883o6 o6Var) {
        int h1 = m2452h1(bArr, i, o6Var);
        int i2 = o6Var.f15979a;
        if (i2 < 0) {
            throw C3705c8.m6310b();
        } else if (i2 == 0) {
            o6Var.f15981c = "";
            return h1;
        } else {
            AbstractC3752fa faVar = C3812ja.f15741a;
            int length = bArr.length;
            if ((h1 | i2 | ((length - h1) - i2)) >= 0) {
                int i3 = h1 + i2;
                char[] cArr = new char[i2];
                int i4 = 0;
                while (h1 < i3) {
                    byte b = bArr[h1];
                    if (!m2484V0(b)) {
                        break;
                    }
                    h1++;
                    i4++;
                    cArr[i4] = (char) b;
                }
                while (h1 < i3) {
                    int i5 = h1 + 1;
                    byte b2 = bArr[h1];
                    if (m2484V0(b2)) {
                        int i6 = i4 + 1;
                        cArr[i4] = (char) b2;
                        h1 = i5;
                        while (true) {
                            i4 = i6;
                            if (h1 < i3) {
                                byte b3 = bArr[h1];
                                if (!m2484V0(b3)) {
                                    break;
                                }
                                h1++;
                                i6 = i4 + 1;
                                cArr[i4] = (char) b3;
                            }
                        }
                    } else if (b2 < -32) {
                        if (i5 < i3) {
                            h1 = i5 + 1;
                            i4++;
                            byte b4 = bArr[i5];
                            if (b2 < -62 || m2478Y0(b4)) {
                                throw C3705c8.m6311a();
                            }
                            cArr[i4] = (char) (((b2 & 31) << 6) | (b4 & 63));
                        } else {
                            throw C3705c8.m6311a();
                        }
                    } else if (b2 < -16) {
                        if (i5 < i3 - 1) {
                            int i7 = i5 + 1;
                            h1 = i7 + 1;
                            i4++;
                            byte b5 = bArr[i5];
                            byte b6 = bArr[i7];
                            if (!m2478Y0(b5)) {
                                if (b2 == -32) {
                                    if (b5 >= -96) {
                                        b2 = -32;
                                    }
                                }
                                if (b2 == -19) {
                                    if (b5 < -96) {
                                        b2 = -19;
                                    }
                                }
                                if (!m2478Y0(b6)) {
                                    cArr[i4] = (char) (((b2 & TType.f4285m) << 12) | ((b5 & 63) << 6) | (b6 & 63));
                                }
                            }
                            throw C3705c8.m6311a();
                        }
                        throw C3705c8.m6311a();
                    } else if (i5 < i3 - 2) {
                        int i8 = i5 + 1;
                        int i9 = i8 + 1;
                        h1 = i9 + 1;
                        byte b7 = bArr[i5];
                        byte b8 = bArr[i8];
                        byte b9 = bArr[i9];
                        if (m2478Y0(b7) || (((b7 + 112) + (b2 << 28)) >> 30) != 0 || m2478Y0(b8) || m2478Y0(b9)) {
                            throw C3705c8.m6311a();
                        }
                        int i10 = ((b2 & 7) << 18) | ((b7 & 63) << 12) | ((b8 & 63) << 6) | (b9 & 63);
                        cArr[i4] = (char) ((i10 >>> 10) + 55232);
                        cArr[i4 + 1] = (char) ((i10 & 1023) + 56320);
                        i4 += 2;
                    } else {
                        throw C3705c8.m6311a();
                    }
                }
                o6Var.f15981c = new String(cArr, 0, i4);
                return i3;
            }
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(h1), Integer.valueOf(i2)));
        }
    }

    @Deprecated
    /* renamed from: e */
    public static <TResult> AbstractC5415h<TResult> m2463e(Executor executor, Callable<TResult> callable) {
        m2430p(executor, "Executor must not be null");
        m2430p(callable, "Callback must not be null");
        C5410d0 d0Var = new C5410d0();
        executor.execute(new RunnableC5412e0(d0Var, callable));
        return d0Var;
    }

    /* renamed from: e0 */
    public static float m2462e0(int i, float f, int i2, int i3) {
        float f2;
        if (f == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i == 0) {
            f2 = i3;
        } else if (i == 1) {
            f2 = i2;
        } else if (i != 2) {
            return -3.4028235E38f;
        } else {
            return f;
        }
        return f * f2;
    }

    /* renamed from: e1 */
    public static void m2461e1(String str, int i, List list) {
        if (list.size() != i) {
            throw new IllegalArgumentException(String.format("%s operation requires %s parameters found %s", str, Integer.valueOf(i), Integer.valueOf(list.size())));
        }
    }

    @Pure
    /* renamed from: f */
    public static void m2460f(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: f0 */
    public static Uri m2459f0(String str, String str2) {
        return Uri.parse(m2465d0(str, str2));
    }

    /* renamed from: f1 */
    public static int m2458f1(int i, byte[] bArr, int i2, int i3, C3991v9 v9Var, C3883o6 o6Var) {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 == 0) {
                int n1 = m2434n1(bArr, i2, o6Var);
                v9Var.m5613c(i, Long.valueOf(o6Var.f15980b));
                return n1;
            } else if (i4 == 1) {
                v9Var.m5613c(i, Long.valueOf(m2431o1(bArr, i2)));
                return i2 + 8;
            } else if (i4 == 2) {
                int h1 = m2452h1(bArr, i2, o6Var);
                int i5 = o6Var.f15979a;
                if (i5 < 0) {
                    throw C3705c8.m6310b();
                } else if (i5 <= bArr.length - h1) {
                    if (i5 == 0) {
                        v9Var.m5613c(i, AbstractC4018x6.f16140a);
                    } else {
                        v9Var.m5613c(i, AbstractC4018x6.m5555r(bArr, h1, i5));
                    }
                    return h1 + i5;
                } else {
                    throw C3705c8.m6308d();
                }
            } else if (i4 == 3) {
                int i6 = (i & (-8)) | 4;
                C3991v9 b = C3991v9.m5614b();
                int i7 = 0;
                while (true) {
                    if (i2 >= i3) {
                        break;
                    }
                    int h12 = m2452h1(bArr, i2, o6Var);
                    int i8 = o6Var.f15979a;
                    if (i8 == i6) {
                        i7 = i8;
                        i2 = h12;
                        break;
                    }
                    i7 = i8;
                    i2 = m2458f1(i8, bArr, h12, i3, b, o6Var);
                }
                if (i2 > i3 || i7 != i6) {
                    throw C3705c8.m6309c();
                }
                v9Var.m5613c(i, b);
                return i2;
            } else if (i4 == 5) {
                v9Var.m5613c(i, Integer.valueOf(m2516F0(bArr, i2)));
                return i2 + 4;
            } else {
                throw new C3705c8("Protocol message contained an invalid tag (zero).");
            }
        } else {
            throw new C3705c8("Protocol message contained an invalid tag (zero).");
        }
    }

    @Pure
    /* renamed from: g */
    public static void m2457g(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* renamed from: g0 */
    public static void m2456g0(MediaFormat mediaFormat, List<byte[]> list) {
        for (int i = 0; i < list.size(); i++) {
            mediaFormat.setByteBuffer(outline.m3609p(15, "csd-", i), ByteBuffer.wrap(list.get(i)));
        }
    }

    /* renamed from: g1 */
    public static void m2455g1(String str, int i, List list) {
        if (list.size() < i) {
            throw new IllegalArgumentException(String.format("%s operation requires at least %s parameters found %s", str, Integer.valueOf(i), Integer.valueOf(list.size())));
        }
    }

    /* renamed from: h */
    public static void m2454h(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: h0 */
    public static void m2453h0(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + m2477Z(parcel, i));
    }

    /* renamed from: h1 */
    public static int m2452h1(byte[] bArr, int i, C3883o6 o6Var) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return m2446j1(b, bArr, i2, o6Var);
        }
        o6Var.f15979a = b;
        return i2;
    }

    /* renamed from: i */
    public static void m2451i(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    @TargetApi(19)
    /* renamed from: i0 */
    public static boolean m2450i0(Context context, int i, String str) {
        C2600a a = C2601b.m7801a(context);
        Objects.requireNonNull(a);
        try {
            AppOpsManager appOpsManager = (AppOpsManager) a.f11596a.getSystemService("appops");
            if (appOpsManager != null) {
                appOpsManager.checkPackage(i, str);
                return true;
            }
            throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
        } catch (SecurityException unused) {
            return false;
        }
    }

    /* renamed from: i1 */
    public static void m2449i1(String str, int i, List list) {
        if (list.size() > i) {
            throw new IllegalArgumentException(String.format("%s operation requires at most %s parameters found %s", str, Integer.valueOf(i), Integer.valueOf(list.size())));
        }
    }

    /* renamed from: j */
    public static void m2448j() {
        while (true) {
            int glGetError = GLES20.glGetError();
            if (glGetError != 0) {
                String valueOf = String.valueOf(GLU.gluErrorString(glGetError));
                Log.e("GlUtil", valueOf.length() != 0 ? "glError ".concat(valueOf) : new String("glError "));
            } else {
                return;
            }
        }
    }

    /* renamed from: j0 */
    public static int m2447j0(Parcel parcel) {
        int readInt = parcel.readInt();
        int Z = m2477Z(parcel, readInt);
        int dataPosition = parcel.dataPosition();
        if (((char) readInt) != 20293) {
            String valueOf = String.valueOf(Integer.toHexString(readInt));
            throw new C2141b(valueOf.length() != 0 ? "Expected object header. Got 0x".concat(valueOf) : new String("Expected object header. Got 0x"), parcel);
        }
        int i = Z + dataPosition;
        if (i >= dataPosition && i <= parcel.dataSize()) {
            return i;
        }
        throw new C2141b(outline.m3607q(54, "Size read is invalid start=", dataPosition, " end=", i), parcel);
    }

    /* renamed from: j1 */
    public static int m2446j1(int i, byte[] bArr, int i2, C3883o6 o6Var) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            o6Var.f15979a = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & Byte.MAX_VALUE) << 7);
        int i6 = i4 + 1;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            o6Var.f15979a = i5 | (b2 << TType.f4284l);
            return i6;
        }
        int i7 = i5 | ((b2 & Byte.MAX_VALUE) << 14);
        int i8 = i6 + 1;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            o6Var.f15979a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & Byte.MAX_VALUE) << 21);
        int i10 = i8 + 1;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            o6Var.f15979a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] < 0) {
                i10 = i12;
            } else {
                o6Var.f15979a = i11;
                return i12;
            }
        }
    }

    @Pure
    /* renamed from: k */
    public static int m2445k(int i, int i2, int i3) {
        if (i >= i2 && i < i3) {
            return i;
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: k0 */
    public static AbstractC5415h<Void> m2444k0(Collection<? extends AbstractC5415h<?>> collection) {
        if (collection == null || collection.isEmpty()) {
            return m2513H(null);
        }
        for (AbstractC5415h<?> hVar : collection) {
            Objects.requireNonNull(hVar, "null tasks are not accepted");
        }
        C5410d0 d0Var = new C5410d0();
        C5420m mVar = new C5420m(collection.size(), d0Var);
        for (AbstractC5415h<?> hVar2 : collection) {
            m2502M0(hVar2, mVar);
        }
        return d0Var;
    }

    /* renamed from: k1 */
    public static boolean m2443k1(AbstractC3891p pVar) {
        if (pVar == null) {
            return false;
        }
        Double b = pVar.mo5679b();
        return !b.isNaN() && b.doubleValue() >= 0.0d && b.equals(Double.valueOf(Math.floor(b.doubleValue())));
    }

    /* renamed from: l */
    public static void m2442l(String str) {
        if (!(Looper.getMainLooper() == Looper.myLooper())) {
            throw new IllegalStateException(str);
        }
    }

    /* renamed from: l0 */
    public static void m2441l0(Parcel parcel, int i, Bundle bundle, boolean z) {
        if (bundle != null) {
            int r0 = m2425r0(parcel, i);
            parcel.writeBundle(bundle);
            m2508J0(parcel, r0);
        } else if (z) {
            parcel.writeInt(i | 0);
        }
    }

    /* renamed from: l1 */
    public static int m2440l1(int i, byte[] bArr, int i2, int i3, AbstractC4047z7 z7Var, C3883o6 o6Var) {
        C3989v7 v7Var = (C3989v7) z7Var;
        int h1 = m2452h1(bArr, i2, o6Var);
        v7Var.m5618i(o6Var.f15979a);
        while (h1 < i3) {
            int h12 = m2452h1(bArr, h1, o6Var);
            if (i != o6Var.f15979a) {
                break;
            }
            h1 = m2452h1(bArr, h12, o6Var);
            v7Var.m5618i(o6Var.f15979a);
        }
        return h1;
    }

    @EnsuresNonNull({"#1"})
    /* renamed from: m */
    public static String m2439m(String str, Object obj) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException(String.valueOf(obj));
    }

    /* renamed from: m0 */
    public static void m2438m0(Parcel parcel, int i, IBinder iBinder, boolean z) {
        if (iBinder != null) {
            int r0 = m2425r0(parcel, i);
            parcel.writeStrongBinder(iBinder);
            m2508J0(parcel, r0);
        } else if (z) {
            parcel.writeInt(i | 0);
        }
    }

    /* renamed from: m1 */
    public static boolean m2437m1(AbstractC3891p pVar, AbstractC3891p pVar2) {
        if (!pVar.getClass().equals(pVar2.getClass())) {
            return false;
        }
        if ((pVar instanceof C3966u) || (pVar instanceof C3861n)) {
            return true;
        }
        if (pVar instanceof C3786i) {
            if (Double.isNaN(pVar.mo5679b().doubleValue()) || Double.isNaN(pVar2.mo5679b().doubleValue())) {
                return false;
            }
            return pVar.mo5679b().equals(pVar2.mo5679b());
        } else if (pVar instanceof C3951t) {
            return pVar.mo5676h().equals(pVar2.mo5676h());
        } else {
            if (pVar instanceof C3756g) {
                return pVar.mo5677g().equals(pVar2.mo5677g());
            }
            return pVar == pVar2;
        }
    }

    @EnsuresNonNull({"#1"})
    /* renamed from: n */
    public static String m2436n(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException("Given String is empty or null");
    }

    /* renamed from: n0 */
    public static void m2435n0(Parcel parcel, int i, Parcelable parcelable, int i2, boolean z) {
        if (parcelable != null) {
            int r0 = m2425r0(parcel, i);
            parcelable.writeToParcel(parcel, i2);
            m2508J0(parcel, r0);
        } else if (z) {
            parcel.writeInt(i | 0);
        }
    }

    /* renamed from: n1 */
    public static int m2434n1(byte[] bArr, int i, C3883o6 o6Var) {
        byte b;
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            o6Var.f15980b = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | ((b2 & Byte.MAX_VALUE) << 7);
        int i4 = 7;
        while (b2 < 0) {
            i3++;
            i4 += 7;
            j2 |= (b & Byte.MAX_VALUE) << i4;
            b2 = bArr[i3];
        }
        o6Var.f15980b = j2;
        return i3;
    }

    /* renamed from: o */
    public static void m2433o(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IllegalStateException(str);
        }
    }

    /* renamed from: o0 */
    public static void m2432o0(Parcel parcel, int i, String str, boolean z) {
        if (str != null) {
            int r0 = m2425r0(parcel, i);
            parcel.writeString(str);
            m2508J0(parcel, r0);
        } else if (z) {
            parcel.writeInt(i | 0);
        }
    }

    /* renamed from: o1 */
    public static long m2431o1(byte[] bArr, int i) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    @EnsuresNonNull({"#1"})
    /* renamed from: p */
    public static <T> T m2430p(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    /* renamed from: p0 */
    public static <T extends Parcelable> void m2429p0(Parcel parcel, int i, T[] tArr, int i2, boolean z) {
        if (tArr != null) {
            int r0 = m2425r0(parcel, i);
            parcel.writeInt(tArr.length);
            for (T t : tArr) {
                if (t == null) {
                    parcel.writeInt(0);
                } else {
                    int dataPosition = parcel.dataPosition();
                    parcel.writeInt(1);
                    int dataPosition2 = parcel.dataPosition();
                    t.writeToParcel(parcel, i2);
                    int dataPosition3 = parcel.dataPosition();
                    parcel.setDataPosition(dataPosition);
                    parcel.writeInt(dataPosition3 - dataPosition2);
                    parcel.setDataPosition(dataPosition3);
                }
            }
            m2508J0(parcel, r0);
        } else if (z) {
            parcel.writeInt(i | 0);
        }
    }

    @EnsuresNonNull({"#1"})
    /* renamed from: q */
    public static <T> T m2428q(T t) {
        Objects.requireNonNull(t, "null reference");
        return t;
    }

    /* renamed from: q0 */
    public static double m2427q0(double d) {
        int i;
        if (Double.isNaN(d)) {
            return 0.0d;
        }
        if (Double.isInfinite(d) || d == 0.0d || i == 0) {
            return d;
        }
        return Math.floor(Math.abs(d)) * (i > 0 ? 1 : -1);
    }

    @Pure
    /* renamed from: r */
    public static void m2426r(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: r0 */
    public static int m2425r0(Parcel parcel, int i) {
        parcel.writeInt(i | TBinaryProtocol.f4197a);
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    @Pure
    /* renamed from: s */
    public static void m2424s(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* renamed from: s0 */
    public static int m2423s0(byte[] bArr, int i, C3883o6 o6Var) {
        int h1 = m2452h1(bArr, i, o6Var);
        int i2 = o6Var.f15979a;
        if (i2 < 0) {
            throw C3705c8.m6310b();
        } else if (i2 > bArr.length - h1) {
            throw C3705c8.m6308d();
        } else if (i2 == 0) {
            o6Var.f15981c = AbstractC4018x6.f16140a;
            return h1;
        } else {
            o6Var.f15981c = AbstractC4018x6.m5555r(bArr, h1, i2);
            return h1 + i2;
        }
    }

    /* renamed from: t */
    public static void m2422t(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: t0 */
    public static AbstractC3891p m2421t0(AbstractC3831l lVar, AbstractC3891p pVar, C3806j4 j4Var, List list) {
        C3951t tVar = (C3951t) pVar;
        if (lVar.mo5985j(tVar.f16081a)) {
            AbstractC3891p m = lVar.mo5984m(tVar.f16081a);
            if (m instanceof AbstractC3801j) {
                return ((AbstractC3801j) m).mo5609a(j4Var, list);
            }
            throw new IllegalArgumentException(String.format("%s is not a function", tVar.f16081a));
        } else if ("hasOwnProperty".equals(tVar.f16081a)) {
            m2461e1("hasOwnProperty", 1, list);
            return lVar.mo5985j(j4Var.m6107b((AbstractC3891p) list.get(0)).mo5676h()) ? AbstractC3891p.f15998L : AbstractC3891p.f15999M;
        } else {
            throw new IllegalArgumentException(String.format("Object has no function %s", tVar.f16081a));
        }
    }

    /* renamed from: u */
    public static void m2420u(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* renamed from: u0 */
    public static AbstractC3891p m2419u0(C3747f5 f5Var) {
        if (f5Var == null) {
            return AbstractC3891p.f15993G;
        }
        int B = f5Var.m6202B() - 1;
        if (B != 1) {
            if (B != 2) {
                if (B != 3) {
                    if (B == 4) {
                        List<C3747f5> w = f5Var.m6197w();
                        ArrayList arrayList = new ArrayList();
                        for (C3747f5 f5Var2 : w) {
                            arrayList.add(m2419u0(f5Var2));
                        }
                        return new C3906q(f5Var.m6199u(), arrayList);
                    }
                    throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
                } else if (f5Var.m6195y()) {
                    return new C3756g(Boolean.valueOf(f5Var.m6196x()));
                } else {
                    return new C3756g(null);
                }
            } else if (f5Var.m6194z()) {
                return new C3786i(Double.valueOf(f5Var.m6201s()));
            } else {
                return new C3786i(null);
            }
        } else if (f5Var.m6203A()) {
            return new C3951t(f5Var.m6198v());
        } else {
            return AbstractC3891p.f16000N;
        }
    }

    @EnsuresNonNull({"#1"})
    @Pure
    /* renamed from: v */
    public static <T> T m2418v(T t) {
        if (t != null) {
            return t;
        }
        throw new IllegalStateException();
    }

    /* renamed from: v0 */
    public static AbstractC3763g6 m2417v0(AbstractC3763g6 g6Var) {
        if ((g6Var instanceof C3793i6) || (g6Var instanceof C3778h6)) {
            return g6Var;
        }
        if (g6Var instanceof Serializable) {
            return new C3778h6(g6Var);
        }
        return new C3793i6(g6Var);
    }

    @EnsuresNonNull({"#1"})
    @Pure
    /* renamed from: w */
    public static <T> T m2416w(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new IllegalStateException(String.valueOf(obj));
    }

    /* renamed from: w0 */
    public static Object m2415w0(Bundle bundle, String str, Class cls, Object obj) {
        Object obj2 = bundle.get(str);
        if (obj2 == null) {
            return obj;
        }
        if (cls.isAssignableFrom(obj2.getClass())) {
            return obj2;
        }
        throw new IllegalStateException(String.format("Invalid conditional user property field type. '%s' expected [%s] but was [%s]", str, cls.getCanonicalName(), obj2.getClass().getCanonicalName()));
    }

    /* renamed from: x */
    public static int m2414x(String str, String str2) {
        int glCreateProgram = GLES20.glCreateProgram();
        m2448j();
        m2475a(35633, str, glCreateProgram);
        m2475a(35632, str2, glCreateProgram);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 1) {
            String valueOf = String.valueOf(GLES20.glGetProgramInfoLog(glCreateProgram));
            Log.e("GlUtil", valueOf.length() != 0 ? "Unable to link shader program: \n".concat(valueOf) : new String("Unable to link shader program: \n"));
        }
        m2448j();
        return glCreateProgram;
    }

    /* renamed from: x0 */
    public static Object m2413x0(AbstractC3882o5 o5Var) {
        try {
            return o5Var.mo5811c();
        } catch (SecurityException unused) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return o5Var.mo5811c();
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
    }

    /* renamed from: y */
    public static FloatBuffer m2412y(float[] fArr) {
        return (FloatBuffer) ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
    }

    /* renamed from: y0 */
    public static <TResult> TResult m2411y0(AbstractC5415h<TResult> hVar) {
        if (hVar.mo3370k()) {
            return hVar.mo3373h();
        }
        if (hVar.mo3372i()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(hVar.mo3374g());
    }

    /* renamed from: z */
    public static Bundle m2410z(Parcel parcel, int i) {
        int Z = m2477Z(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (Z == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + Z);
        return readBundle;
    }

    /* renamed from: z0 */
    public static String m2409z0(Context context) {
        try {
            return context.getResources().getResourcePackageName(R.string.common_google_play_services_unknown_issue);
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }
}
