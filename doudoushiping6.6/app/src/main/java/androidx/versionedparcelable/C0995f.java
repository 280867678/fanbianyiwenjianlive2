package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import android.support.annotation.RestrictTo;
import android.util.SparseArray;
import androidx.versionedparcelable.VersionedParcel;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Set;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY})
/* renamed from: androidx.versionedparcelable.f */
/* loaded from: classes2.dex */
class C0995f extends VersionedParcel {

    /* renamed from: a */
    private static final Charset f2782a = Charset.forName("UTF-16");

    /* renamed from: b */
    private static final int f2783b = 0;

    /* renamed from: c */
    private static final int f2784c = 1;

    /* renamed from: d */
    private static final int f2785d = 2;

    /* renamed from: e */
    private static final int f2786e = 3;

    /* renamed from: f */
    private static final int f2787f = 4;

    /* renamed from: g */
    private static final int f2788g = 5;

    /* renamed from: h */
    private static final int f2789h = 6;

    /* renamed from: i */
    private static final int f2790i = 7;

    /* renamed from: j */
    private static final int f2791j = 8;

    /* renamed from: k */
    private static final int f2792k = 9;

    /* renamed from: l */
    private static final int f2793l = 10;

    /* renamed from: m */
    private static final int f2794m = 11;

    /* renamed from: n */
    private static final int f2795n = 12;

    /* renamed from: o */
    private static final int f2796o = 13;

    /* renamed from: p */
    private static final int f2797p = 14;

    /* renamed from: q */
    private final DataInputStream f2798q;

    /* renamed from: r */
    private final DataOutputStream f2799r;

    /* renamed from: s */
    private final SparseArray<C0997b> f2800s = new SparseArray<>();

    /* renamed from: t */
    private DataInputStream f2801t;

    /* renamed from: u */
    private DataOutputStream f2802u;

    /* renamed from: v */
    private C0996a f2803v;

    /* renamed from: w */
    private boolean f2804w;

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public boolean mo70432a() {
        return true;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: i */
    public IBinder mo70407i() {
        return null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: k */
    public <T extends Parcelable> T mo70405k() {
        return null;
    }

    public C0995f(InputStream inputStream, OutputStream outputStream) {
        DataOutputStream dataOutputStream = null;
        this.f2798q = inputStream != null ? new DataInputStream(inputStream) : null;
        this.f2799r = outputStream != null ? new DataOutputStream(outputStream) : dataOutputStream;
        this.f2801t = this.f2798q;
        this.f2802u = this.f2799r;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70419a(boolean z, boolean z2) {
        if (z) {
            this.f2804w = z2;
            return;
        }
        throw new RuntimeException("Serialization of this object is not allowed");
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public void mo70416b() {
        C0996a aVar = this.f2803v;
        if (aVar != null) {
            try {
                if (aVar.f2805a.size() != 0) {
                    this.f2803v.m70402a();
                }
                this.f2803v = null;
            } catch (IOException e) {
                throw new VersionedParcel.ParcelException(e);
            }
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: c */
    protected VersionedParcel mo70414c() {
        return new C0995f(this.f2801t, this.f2802u);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: b */
    public boolean mo70415b(int i) {
        C0997b bVar = this.f2800s.get(i);
        if (bVar != null) {
            this.f2800s.remove(i);
            this.f2801t = bVar.f2809a;
            return true;
        }
        while (true) {
            try {
                int readInt = this.f2798q.readInt();
                int i2 = readInt & 65535;
                if (i2 == 65535) {
                    i2 = this.f2798q.readInt();
                }
                C0997b bVar2 = new C0997b((readInt >> 16) & 65535, i2, this.f2798q);
                if (bVar2.f2810b == i) {
                    this.f2801t = bVar2.f2809a;
                    return true;
                }
                this.f2800s.put(bVar2.f2810b, bVar2);
            } catch (IOException unused) {
                return false;
            }
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: c */
    public void mo70413c(int i) {
        mo70416b();
        this.f2803v = new C0996a(i, this.f2799r);
        this.f2802u = this.f2803v.f2806b;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70418a(byte[] bArr) {
        try {
            if (bArr != null) {
                this.f2802u.writeInt(bArr.length);
                this.f2802u.write(bArr);
                return;
            }
            this.f2802u.writeInt(-1);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70417a(byte[] bArr, int i, int i2) {
        try {
            if (bArr != null) {
                this.f2802u.writeInt(i2);
                this.f2802u.write(bArr, i, i2);
                return;
            }
            this.f2802u.writeInt(-1);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70429a(int i) {
        try {
            this.f2802u.writeInt(i);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70427a(long j) {
        try {
            this.f2802u.writeLong(j);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70430a(float f) {
        try {
            this.f2802u.writeFloat(f);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70431a(double d) {
        try {
            this.f2802u.writeDouble(d);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70421a(String str) {
        try {
            if (str != null) {
                byte[] bytes = str.getBytes(f2782a);
                this.f2802u.writeInt(bytes.length);
                this.f2802u.write(bytes);
                return;
            }
            this.f2802u.writeInt(-1);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70420a(boolean z) {
        try {
            this.f2802u.writeBoolean(z);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70425a(IBinder iBinder) {
        if (!this.f2804w) {
            throw new RuntimeException("Binders cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70423a(Parcelable parcelable) {
        if (!this.f2804w) {
            throw new RuntimeException("Parcelables cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70424a(IInterface iInterface) {
        if (!this.f2804w) {
            throw new RuntimeException("Binders cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: d */
    public int mo70412d() {
        try {
            return this.f2801t.readInt();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: e */
    public long mo70411e() {
        try {
            return this.f2801t.readLong();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: f */
    public float mo70410f() {
        try {
            return this.f2801t.readFloat();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: g */
    public double mo70409g() {
        try {
            return this.f2801t.readDouble();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: h */
    public String mo70408h() {
        try {
            int readInt = this.f2801t.readInt();
            if (readInt <= 0) {
                return null;
            }
            byte[] bArr = new byte[readInt];
            this.f2801t.readFully(bArr);
            return new String(bArr, f2782a);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: j */
    public byte[] mo70406j() {
        try {
            int readInt = this.f2801t.readInt();
            if (readInt <= 0) {
                return null;
            }
            byte[] bArr = new byte[readInt];
            this.f2801t.readFully(bArr);
            return bArr;
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: m */
    public boolean mo70403m() {
        try {
            return this.f2801t.readBoolean();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: a */
    public void mo70426a(Bundle bundle) {
        try {
            if (bundle != null) {
                Set<String> keySet = bundle.keySet();
                this.f2802u.writeInt(keySet.size());
                for (String str : keySet) {
                    mo70421a(str);
                    m70422a(bundle.get(str));
                }
                return;
            }
            this.f2802u.writeInt(-1);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    /* renamed from: l */
    public Bundle mo70404l() {
        int d = mo70412d();
        if (d < 0) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (int i = 0; i < d; i++) {
            m70428a(mo70412d(), mo70408h(), bundle);
        }
        return bundle;
    }

    /* renamed from: a */
    private void m70422a(Object obj) {
        if (obj == null) {
            mo70429a(0);
        } else if (obj instanceof Bundle) {
            mo70429a(1);
            mo70426a((Bundle) obj);
        } else if (obj instanceof String) {
            mo70429a(3);
            mo70421a((String) obj);
        } else if (obj instanceof String[]) {
            mo70429a(4);
            m70480a((Object[]) ((String[]) obj));
        } else if (obj instanceof Boolean) {
            mo70429a(5);
            mo70420a(((Boolean) obj).booleanValue());
        } else if (obj instanceof boolean[]) {
            mo70429a(6);
            m70478a((boolean[]) obj);
        } else if (obj instanceof Double) {
            mo70429a(7);
            mo70431a(((Double) obj).doubleValue());
        } else if (obj instanceof double[]) {
            mo70429a(8);
            m70488a((double[]) obj);
        } else if (obj instanceof Integer) {
            mo70429a(9);
            mo70429a(((Integer) obj).intValue());
        } else if (obj instanceof int[]) {
            mo70429a(10);
            m70484a((int[]) obj);
        } else if (obj instanceof Long) {
            mo70429a(11);
            mo70427a(((Long) obj).longValue());
        } else if (obj instanceof long[]) {
            mo70429a(12);
            m70482a((long[]) obj);
        } else if (obj instanceof Float) {
            mo70429a(13);
            mo70430a(((Float) obj).floatValue());
        } else if (obj instanceof float[]) {
            mo70429a(14);
            m70486a((float[]) obj);
        } else {
            throw new IllegalArgumentException("Unsupported type " + obj.getClass());
        }
    }

    /* renamed from: a */
    private void m70428a(int i, String str, Bundle bundle) {
        switch (i) {
            case 0:
                bundle.putParcelable(str, null);
                return;
            case 1:
                bundle.putBundle(str, mo70404l());
                return;
            case 2:
                bundle.putBundle(str, mo70404l());
                return;
            case 3:
                bundle.putString(str, mo70408h());
                return;
            case 4:
                bundle.putStringArray(str, (String[]) m70451b(new String[0]));
                return;
            case 5:
                bundle.putBoolean(str, mo70403m());
                return;
            case 6:
                bundle.putBooleanArray(str, m70447n());
                return;
            case 7:
                bundle.putDouble(str, mo70409g());
                return;
            case 8:
                bundle.putDoubleArray(str, m70443r());
                return;
            case 9:
                bundle.putInt(str, mo70412d());
                return;
            case 10:
                bundle.putIntArray(str, m70446o());
                return;
            case 11:
                bundle.putLong(str, mo70411e());
                return;
            case 12:
                bundle.putLongArray(str, m70445p());
                return;
            case 13:
                bundle.putFloat(str, mo70410f());
                return;
            case 14:
                bundle.putFloatArray(str, m70444q());
                return;
            default:
                throw new RuntimeException("Unknown type " + i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.versionedparcelable.f$a */
    /* loaded from: classes2.dex */
    public static class C0996a {

        /* renamed from: a */
        final ByteArrayOutputStream f2805a = new ByteArrayOutputStream();

        /* renamed from: b */
        final DataOutputStream f2806b = new DataOutputStream(this.f2805a);

        /* renamed from: c */
        private final int f2807c;

        /* renamed from: d */
        private final DataOutputStream f2808d;

        C0996a(int i, DataOutputStream dataOutputStream) {
            this.f2807c = i;
            this.f2808d = dataOutputStream;
        }

        /* renamed from: a */
        void m70402a() throws IOException {
            this.f2806b.flush();
            int size = this.f2805a.size();
            this.f2808d.writeInt((this.f2807c << 16) | (size >= 65535 ? 65535 : size));
            if (size >= 65535) {
                this.f2808d.writeInt(size);
            }
            this.f2805a.writeTo(this.f2808d);
        }
    }

    /* renamed from: androidx.versionedparcelable.f$b */
    /* loaded from: classes2.dex */
    private static class C0997b {

        /* renamed from: a */
        final DataInputStream f2809a;

        /* renamed from: b */
        final int f2810b;

        /* renamed from: c */
        private final int f2811c;

        C0997b(int i, int i2, DataInputStream dataInputStream) throws IOException {
            this.f2811c = i2;
            this.f2810b = i;
            byte[] bArr = new byte[this.f2811c];
            dataInputStream.readFully(bArr);
            this.f2809a = new DataInputStream(new ByteArrayInputStream(bArr));
        }
    }
}
