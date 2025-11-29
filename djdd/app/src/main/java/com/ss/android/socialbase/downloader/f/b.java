package com.ss.android.socialbase.downloader.f;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.os.Parcel;
import android.os.Parcelable;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: DownloadChunk.java */
/* loaded from: classes.dex */
public class b implements Parcelable {

    /* renamed from: a  reason: collision with root package name */
    private int f5921a;

    /* renamed from: b  reason: collision with root package name */
    private long f5922b;

    /* renamed from: c  reason: collision with root package name */
    private AtomicLong f5923c;

    /* renamed from: d  reason: collision with root package name */
    private long f5924d;

    /* renamed from: e  reason: collision with root package name */
    private long f5925e;

    /* renamed from: f  reason: collision with root package name */
    private int f5926f;

    /* renamed from: g  reason: collision with root package name */
    private AtomicInteger f5927g;

    /* renamed from: h  reason: collision with root package name */
    private long f5928h;

    /* renamed from: i  reason: collision with root package name */
    private List<b> f5929i;

    /* renamed from: j  reason: collision with root package name */
    private b f5930j;

    /* renamed from: k  reason: collision with root package name */
    private int f5931k;
    private boolean l;
    private AtomicBoolean m;
    private d.k.a.d.a.h.b n;
    private static final String o = b.class.getSimpleName();
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadChunk.java */
    /* loaded from: classes.dex */
    public static class a implements Parcelable.Creator<b> {
        a() {
        }

        /* renamed from: ًًًٌٌٌٍٍُُِِِّّّْٟٜٟٕٕٟٖٖٕٜٞٝٗٙٛٝٚ٘٘ٞٞٔٞ  reason: not valid java name and contains not printable characters */
        private static String m5060(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 42498));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 32737));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 53856));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٍٍَََُِِِِّّّٜٕٟٜٟ٘ٚٗٗٙٓٗٓٔٗٙٔٞٝٔ٘ٓٙٝٞ٘  reason: not valid java name and contains not printable characters */
        private static int m5061(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-779037897);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: a */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        /* renamed from: a */
        public b[] newArray(int i2) {
            return new b[i2];
        }
    }

    /* compiled from: DownloadChunk.java */
    /* renamed from: com.ss.android.socialbase.downloader.f.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0146b {

        /* renamed from: a  reason: collision with root package name */
        private int f5932a;

        /* renamed from: b  reason: collision with root package name */
        private long f5933b;

        /* renamed from: c  reason: collision with root package name */
        private long f5934c;

        /* renamed from: d  reason: collision with root package name */
        private long f5935d;

        /* renamed from: e  reason: collision with root package name */
        private long f5936e;

        /* renamed from: f  reason: collision with root package name */
        private int f5937f;

        /* renamed from: g  reason: collision with root package name */
        private long f5938g;

        /* renamed from: h  reason: collision with root package name */
        private b f5939h;

        public C0146b(int i2) {
            this.f5932a = i2;
        }

        /* renamed from: ٌٌٍَُُُُُِِِّْْْْْٖٜٖٜٕٛٚٙٛٗٓٛٙٙٔ٘ٚٛٔٚٙ٘  reason: not valid java name and contains not printable characters */
        private static String m5062(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 40196));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 4186));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 23942));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٍََََََُُِِّّْْْْٖٟٕٕٖ٘ٚٙٗٗٚ٘٘٘ٓ٘ٓٛٓ  reason: not valid java name and contains not printable characters */
        private static int m5063(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-773665749);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public C0146b a(long j2) {
            this.f5933b = j2;
            return this;
        }

        public C0146b b(long j2) {
            this.f5934c = j2;
            return this;
        }

        public C0146b c(long j2) {
            this.f5935d = j2;
            return this;
        }

        public C0146b d(long j2) {
            this.f5936e = j2;
            return this;
        }

        public C0146b e(long j2) {
            this.f5938g = j2;
            return this;
        }

        public C0146b a(int i2) {
            this.f5937f = i2;
            return this;
        }

        public C0146b a(b bVar) {
            this.f5939h = bVar;
            return this;
        }

        public b a() {
            return new b(this, null);
        }
    }

    /* synthetic */ b(C0146b bVar, a aVar) {
        this(bVar);
    }

    /* renamed from: ًًٌٍٍٍَََََْْْٜٜٖٟٟٖٕٟٝٝٙٙ٘ٔٗٚٚٚٗٔٗٝٞٚٞ٘  reason: not valid java name and contains not printable characters */
    private static String m5058(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 58536));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 27640));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 50009));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍَُُُُُِِِِِّْْْْْٜٕٜٕٖٜٝ٘ٓٝٙٙٓ٘ٞٞٗٞٝ  reason: not valid java name and contains not printable characters */
    private static int m5059(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-860238143);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public ContentValues a() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(m5058("\ue4f7殑쌽").intern(), Integer.valueOf(this.f5921a));
        contentValues.put(m5058("\ue4cb殐쌬ﾑ\ue4c3殱쌷ﾛ\ue4cd殀").intern(), Integer.valueOf(this.f5926f));
        contentValues.put(m5058("\ue4db殌쌸ﾍ\ue4dc殷쌿ﾙ\ue4db殝쌭").intern(), Long.valueOf(this.f5922b));
        contentValues.put(m5058("\ue4cb殍쌫ﾰ\ue4ce殞쌪ﾚ\ue4dc").intern(), Long.valueOf(o()));
        contentValues.put(m5058("\ue4cd殖쌽ﾰ\ue4ce殞쌪ﾚ\ue4dc").intern(), Long.valueOf(this.f5924d));
        contentValues.put(m5058("\ue4cb殐쌬ﾑ\ue4c3殻쌶ﾑ\ue4dc殝쌷ﾋ\ue4e4殝쌷").intern(), Long.valueOf(this.f5925e));
        contentValues.put(m5058("\ue4c0殗쌪ﾋ\ue4eb殐쌬ﾑ\ue4c3殱쌷ﾛ\ue4cd殀").intern(), Integer.valueOf(b()));
        return contentValues;
    }

    public int b() {
        AtomicInteger atomicInteger = this.f5927g;
        if (atomicInteger == null) {
            return -1;
        }
        return atomicInteger.get();
    }

    public boolean c() {
        AtomicBoolean atomicBoolean = this.m;
        if (atomicBoolean == null) {
            return false;
        }
        return atomicBoolean.get();
    }

    public b d() {
        return this.f5930j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean e() {
        return b() == -1;
    }

    public b f() {
        b bVar = !e() ? this.f5930j : this;
        if (bVar == null || !bVar.g()) {
            return null;
        }
        return bVar.h().get(0);
    }

    public boolean g() {
        List<b> list = this.f5929i;
        return list != null && list.size() > 0;
    }

    public List<b> h() {
        return this.f5929i;
    }

    public boolean i() {
        b bVar = this.f5930j;
        if (bVar == null) {
            return true;
        }
        if (!bVar.g()) {
            return false;
        }
        for (int i2 = 0; i2 < this.f5930j.h().size(); i2++) {
            b bVar2 = this.f5930j.h().get(i2);
            if (bVar2 != null) {
                int indexOf = this.f5930j.h().indexOf(this);
                if (indexOf > i2 && !bVar2.j()) {
                    return false;
                }
                if (indexOf == i2) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean j() {
        long j2 = this.f5922b;
        if (e()) {
            long j3 = this.f5928h;
            if (j3 > this.f5922b) {
                j2 = j3;
            }
        }
        return o() - j2 >= this.f5925e;
    }

    public long k() {
        b bVar = this.f5930j;
        if (!(bVar == null || bVar.h() == null)) {
            int indexOf = this.f5930j.h().indexOf(this);
            boolean z = false;
            for (int i2 = 0; i2 < this.f5930j.h().size(); i2++) {
                b bVar2 = this.f5930j.h().get(i2);
                if (bVar2 != null) {
                    if (z) {
                        return bVar2.o();
                    }
                    if (indexOf == i2) {
                        z = true;
                    }
                }
            }
        }
        return -1L;
    }

    public int l() {
        return this.f5921a;
    }

    public long m() {
        return this.f5922b;
    }

    public long n() {
        AtomicLong atomicLong = this.f5923c;
        if (atomicLong != null) {
            return atomicLong.get();
        }
        return 0L;
    }

    public long o() {
        if (!e() || !g()) {
            return n();
        }
        long j2 = 0;
        for (int i2 = 0; i2 < this.f5929i.size(); i2++) {
            b bVar = this.f5929i.get(i2);
            if (bVar != null) {
                if (!bVar.j()) {
                    return bVar.n();
                }
                if (j2 < bVar.n()) {
                    j2 = bVar.n();
                }
            }
        }
        return j2;
    }

    public long p() {
        long o2 = o() - this.f5922b;
        if (g()) {
            o2 = 0;
            for (int i2 = 0; i2 < this.f5929i.size(); i2++) {
                b bVar = this.f5929i.get(i2);
                if (bVar != null) {
                    o2 += bVar.o() - bVar.m();
                }
            }
        }
        return o2;
    }

    public long q() {
        return this.f5924d;
    }

    public long r() {
        return this.f5925e;
    }

    public void s() {
        this.f5928h = o();
    }

    public int t() {
        return this.f5926f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f5921a);
        parcel.writeLong(this.f5922b);
        AtomicLong atomicLong = this.f5923c;
        parcel.writeLong(atomicLong != null ? atomicLong.get() : 0L);
        parcel.writeLong(this.f5924d);
        parcel.writeLong(this.f5925e);
        parcel.writeInt(this.f5926f);
        int i3 = -1;
        AtomicInteger atomicInteger = this.f5927g;
        if (atomicInteger != null) {
            i3 = atomicInteger.get();
        }
        parcel.writeInt(i3);
    }

    private b(C0146b bVar) {
        if (bVar != null) {
            this.f5921a = bVar.f5932a;
            this.f5922b = bVar.f5933b;
            this.f5923c = new AtomicLong(bVar.f5934c);
            this.f5924d = bVar.f5935d;
            this.f5925e = bVar.f5936e;
            this.f5926f = bVar.f5937f;
            this.f5928h = bVar.f5938g;
            this.f5927g = new AtomicInteger(-1);
            a(bVar.f5939h);
            this.m = new AtomicBoolean(false);
        }
    }

    public void b(boolean z) {
        this.l = z;
    }

    public void c(int i2) {
        this.f5926f = i2;
    }

    public void b(int i2) {
        this.f5921a = i2;
    }

    public long c(boolean z) {
        long o2 = o();
        long j2 = this.f5925e;
        long j3 = this.f5928h;
        long j4 = j2 - (o2 - j3);
        if (!z && o2 == j3) {
            j4 = j2 - (o2 - this.f5922b);
        }
        d.k.a.d.a.e.a.b(m5058("\ue4ec殗쌮ﾑ\ue4c4殗쌸ﾛ\ue4eb殐쌬ﾑ\ue4c3").intern(), m5058("\ue4cb殗쌷ﾋ\ue4cd殖쌭ﾳ\ue4cd殖쌾ﾋ\ue4c0毂").intern() + this.f5925e + m5058("\ue488殛쌬ﾍ\ue4e7殞쌿ﾌ\ue4cd殌썣").intern() + o() + m5058("\ue488殗쌵ﾛ\ue4e7殞쌿ﾌ\ue4cd殌썣").intern() + this.f5928h + m5058("\ue488殊쌼ﾋ\ue4c9殑쌷ﾳ\ue4cd殖썣").intern() + j4);
        if (j4 < 0) {
            return 0L;
        }
        return j4;
    }

    public void b(long j2) {
        AtomicLong atomicLong = this.f5923c;
        if (atomicLong != null) {
            atomicLong.set(j2);
        } else {
            this.f5923c = new AtomicLong(j2);
        }
    }

    public void a(SQLiteStatement sQLiteStatement) {
        if (sQLiteStatement != null) {
            this.f5931k = 0;
            sQLiteStatement.clearBindings();
            int i2 = this.f5931k + 1;
            this.f5931k = i2;
            sQLiteStatement.bindLong(i2, this.f5921a);
            int i3 = this.f5931k + 1;
            this.f5931k = i3;
            sQLiteStatement.bindLong(i3, this.f5926f);
            int i4 = this.f5931k + 1;
            this.f5931k = i4;
            sQLiteStatement.bindLong(i4, this.f5922b);
            int i5 = this.f5931k + 1;
            this.f5931k = i5;
            sQLiteStatement.bindLong(i5, o());
            int i6 = this.f5931k + 1;
            this.f5931k = i6;
            sQLiteStatement.bindLong(i6, this.f5924d);
            int i7 = this.f5931k + 1;
            this.f5931k = i7;
            sQLiteStatement.bindLong(i7, this.f5925e);
            int i8 = this.f5931k + 1;
            this.f5931k = i8;
            sQLiteStatement.bindLong(i8, b());
        }
    }

    public b(Cursor cursor) {
        if (cursor != null) {
            this.f5921a = cursor.getInt(cursor.getColumnIndex(m5058("\ue4f7殑쌽").intern()));
            this.f5926f = cursor.getInt(cursor.getColumnIndex(m5058("\ue4cb殐쌬ﾑ\ue4c3殱쌷ﾛ\ue4cd殀").intern()));
            this.f5922b = cursor.getLong(cursor.getColumnIndex(m5058("\ue4db殌쌸ﾍ\ue4dc殷쌿ﾙ\ue4db殝쌭").intern()));
            int columnIndex = cursor.getColumnIndex(m5058("\ue4cb殍쌫ﾰ\ue4ce殞쌪ﾚ\ue4dc").intern());
            if (columnIndex != -1) {
                this.f5923c = new AtomicLong(cursor.getLong(columnIndex));
            } else {
                this.f5923c = new AtomicLong(0L);
            }
            this.f5924d = cursor.getLong(cursor.getColumnIndex(m5058("\ue4cd殖쌽ﾰ\ue4ce殞쌪ﾚ\ue4dc").intern()));
            int columnIndex2 = cursor.getColumnIndex(m5058("\ue4c0殗쌪ﾋ\ue4eb殐쌬ﾑ\ue4c3殱쌷ﾛ\ue4cd殀").intern());
            if (columnIndex2 != -1) {
                this.f5927g = new AtomicInteger(cursor.getInt(columnIndex2));
            } else {
                this.f5927g = new AtomicInteger(-1);
            }
            int columnIndex3 = cursor.getColumnIndex(m5058("\ue4cb殐쌬ﾑ\ue4c3殻쌶ﾑ\ue4dc殝쌷ﾋ\ue4e4殝쌷").intern());
            if (columnIndex3 != -1) {
                this.f5925e = cursor.getLong(columnIndex3);
            }
            this.m = new AtomicBoolean(false);
        }
    }

    public void a(int i2) {
        AtomicInteger atomicInteger = this.f5927g;
        if (atomicInteger == null) {
            this.f5927g = new AtomicInteger(i2);
        } else {
            atomicInteger.set(i2);
        }
    }

    public void a(d.k.a.d.a.h.b bVar) {
        this.n = bVar;
        s();
    }

    public void a(boolean z) {
        AtomicBoolean atomicBoolean = this.m;
        if (atomicBoolean == null) {
            this.m = new AtomicBoolean(z);
        } else {
            atomicBoolean.set(z);
        }
        this.n = null;
    }

    protected b(Parcel parcel) {
        this.f5921a = parcel.readInt();
        this.f5922b = parcel.readLong();
        this.f5923c = new AtomicLong(parcel.readLong());
        this.f5924d = parcel.readLong();
        this.f5925e = parcel.readLong();
        this.f5926f = parcel.readInt();
        this.f5927g = new AtomicInteger(parcel.readInt());
    }

    public void a(b bVar) {
        this.f5930j = bVar;
        b bVar2 = this.f5930j;
        if (bVar2 != null) {
            a(bVar2.t());
        }
    }

    public void a(List<b> list) {
        this.f5929i = list;
    }

    public void a(long j2) {
        this.f5925e = j2;
    }

    public List<b> a(int i2, long j2) {
        long j3;
        long j4;
        long j5;
        long j6;
        if (!e() || g()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long n = n();
        int i3 = 1;
        long c2 = c(true);
        long j7 = c2 / i2;
        d.k.a.d.a.e.a.b(o, m5058("\ue4da殝쌭ﾞ\ue4c1殖쌕ﾚ\ue4c6毂").intern() + c2 + m5058("\ue488殜쌰ﾉ\ue4c1殜쌼ﾼ\ue4c0殍쌷ﾔ\ue4ee殗쌫ﾭ\ue4cd殍쌪ﾚ\ue488殛쌱ﾊ\ue4c6殓쌊ﾖ\ue4d2殝썣").intern() + j7 + m5058("\ue488殛쌬ﾍ\ue4da殝쌷ﾋ\ue488殐쌶ﾌ\ue4dc毘쌽ﾐ\ue4df殖쌵ﾐ\ue4c9殜쌚ﾗ\ue4dd殖쌲\uffdf\ue4c1殖쌽ﾚ\ue4d0毂").intern() + this.f5926f);
        long j8 = n;
        int i4 = 0;
        while (i4 < i2) {
            if (i4 == 0) {
                j5 = (j8 + j7) - 1;
                j4 = j7;
                j6 = m();
            } else {
                int i5 = i2 - 1;
                if (i4 == i5) {
                    long q = q();
                    j4 = q > j8 ? 1 + (q - j8) : c2 - (i5 * j7);
                    j5 = q;
                    j6 = j8;
                    b a2 = new C0146b(this.f5921a).a((-i4) - i3).a(j6).b(j8).e(j8).c(j5).d(j4).a(this).a();
                    d.k.a.d.a.e.a.b(o, m5058("\ue4cc殑쌯ﾖ\ue4cc殝썹ﾌ\ue4dd殚썹ﾜ\ue4c0殍쌷ﾔ\ue488毂썹").intern() + i4 + m5058("\ue488残쌭ﾞ\ue4da殌쌖ﾙ\ue4ce残쌼ﾋ\ue492").intern() + j6 + m5058("\ue488殛쌬ﾍ\ue4e7殞쌿ﾌ\ue4cd殌썣").intern() + j8 + m5058("\ue488殝쌷ﾛ\ue4e7殞쌿ﾌ\ue4cd殌썣").intern() + j5 + m5058("\ue488殛쌶ﾑ\ue4dc殝쌷ﾋ\ue4e4殝쌷ￅ").intern() + j4);
                    arrayList.add(a2);
                    j8 += j7;
                    i4++;
                    c2 = c2;
                    i3 = 1;
                } else {
                    j5 = (j8 + j7) - 1;
                    j4 = j7;
                    j6 = j8;
                }
            }
            b a22 = new C0146b(this.f5921a).a((-i4) - i3).a(j6).b(j8).e(j8).c(j5).d(j4).a(this).a();
            d.k.a.d.a.e.a.b(o, m5058("\ue4cc殑쌯ﾖ\ue4cc殝썹ﾌ\ue4dd殚썹ﾜ\ue4c0殍쌷ﾔ\ue488毂썹").intern() + i4 + m5058("\ue488残쌭ﾞ\ue4da殌쌖ﾙ\ue4ce残쌼ﾋ\ue492").intern() + j6 + m5058("\ue488殛쌬ﾍ\ue4e7殞쌿ﾌ\ue4cd殌썣").intern() + j8 + m5058("\ue488殝쌷ﾛ\ue4e7殞쌿ﾌ\ue4cd殌썣").intern() + j5 + m5058("\ue488殛쌶ﾑ\ue4dc殝쌷ﾋ\ue4e4殝쌷ￅ").intern() + j4);
            arrayList.add(a22);
            j8 += j7;
            i4++;
            c2 = c2;
            i3 = 1;
        }
        long j9 = 0;
        for (int size = arrayList.size() - 1; size > 0; size--) {
            b bVar = arrayList.get(size);
            if (bVar != null) {
                j9 += bVar.r();
            }
        }
        d.k.a.d.a.e.a.b(o, m5058("\ue4da殝쌬ﾌ\ue4cd殻쌱ﾊ\ue4c6殓쌚ﾐ\ue4c6殌쌼ﾑ\ue4dc殴쌼ﾑ\ue492").intern() + j9);
        b bVar2 = arrayList.get(0);
        if (bVar2 != null) {
            if (q() == 0) {
                j3 = j2 - m();
            } else {
                j3 = (q() - m()) + 1;
            }
            bVar2.a(j3 - j9);
            bVar2.c(this.f5926f);
            d.k.a.d.a.h.b bVar3 = this.n;
            if (bVar3 != null) {
                bVar3.a(bVar2.q(), r() - j9);
            }
        }
        a(arrayList);
        return arrayList;
    }
}
