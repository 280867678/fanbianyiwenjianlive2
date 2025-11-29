package a.h.g;

import a.e.f;
import a.e.h;
import a.h.g.f;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Comparator;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static final f<String, Typeface> f832a = new f<>(16);

    /* renamed from: b  reason: collision with root package name */
    public static final f f833b = new f("fonts", 10, 10000);

    /* renamed from: c  reason: collision with root package name */
    public static final Object f834c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public static final h<String, ArrayList<f.c<d>>> f835d = new h<>();

    /* renamed from: e  reason: collision with root package name */
    public static final Comparator<byte[]> f836e = new a();

    /* loaded from: classes.dex */
    public static class a implements Comparator<byte[]> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public int compare(byte[] bArr, byte[] bArr2) {
            int i;
            int i2;
            byte[] bArr3 = bArr;
            byte[] bArr4 = bArr2;
            if (bArr3.length != bArr4.length) {
                i2 = bArr3.length;
                i = bArr4.length;
            } else {
                for (int i3 = 0; i3 < bArr3.length; i3++) {
                    if (bArr3[i3] != bArr4[i3]) {
                        i2 = bArr3[i3];
                        i = bArr4[i3];
                    }
                }
                return 0;
            }
            return i2 - i;
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f837a;

        /* renamed from: b  reason: collision with root package name */
        public final c[] f838b;

        public b(int i, c[] cVarArr) {
            this.f837a = i;
            this.f838b = cVarArr;
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public final Uri f839a;

        /* renamed from: b  reason: collision with root package name */
        public final int f840b;

        /* renamed from: c  reason: collision with root package name */
        public final int f841c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f842d;

        /* renamed from: e  reason: collision with root package name */
        public final int f843e;

        public c(Uri uri, int i, int i2, boolean z, int i3) {
            uri.getClass();
            this.f839a = uri;
            this.f840b = i;
            this.f841c = i2;
            this.f842d = z;
            this.f843e = i3;
        }
    }

    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final Typeface f844a;

        /* renamed from: b  reason: collision with root package name */
        public final int f845b;

        public d(Typeface typeface, int i) {
            this.f844a = typeface;
            this.f845b = i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0090 A[LOOP:1: B:14:0x004b->B:27:0x0090, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0094 A[EDGE_INSN: B:75:0x0094->B:29:0x0094 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static a.h.g.e.b a(android.content.Context r21, android.os.CancellationSignal r22, a.h.g.a r23) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.h.g.e.a(android.content.Context, android.os.CancellationSignal, a.h.g.a):a.h.g.e$b");
    }

    public static d b(Context context, a.h.g.a aVar, int i) {
        try {
            b a2 = a(context, null, aVar);
            int i2 = a2.f837a;
            int i3 = -3;
            if (i2 == 0) {
                Typeface b2 = a.h.d.d.f797a.b(context, null, a2.f838b, i);
                if (b2 != null) {
                    i3 = 0;
                }
                return new d(b2, i3);
            }
            if (i2 == 1) {
                i3 = -2;
            }
            return new d(null, i3);
        } catch (PackageManager.NameNotFoundException unused) {
            return new d(null, -1);
        }
    }
}
