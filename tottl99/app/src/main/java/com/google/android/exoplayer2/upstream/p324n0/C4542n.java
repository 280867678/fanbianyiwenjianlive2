package com.google.android.exoplayer2.upstream.p324n0;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p063c.p118i.p119a.p120a.p123d2.AbstractC1734b;
import p063c.p118i.p119a.p120a.p123d2.C1733a;
import p063c.p118i.p119a.p120a.p123d2.C1735c;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2428f0;
import p063c.p118i.p119a.p120a.p165p2.C2429g;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p182b.p184b.AbstractC2732u;

/* renamed from: com.google.android.exoplayer2.upstream.n0.n */
/* loaded from: classes.dex */
public class C4542n {

    /* renamed from: a */
    private final HashMap<String, C4540m> f17478a;

    /* renamed from: b */
    private final SparseArray<String> f17479b;

    /* renamed from: c */
    private final SparseBooleanArray f17480c;

    /* renamed from: d */
    private final SparseBooleanArray f17481d;

    /* renamed from: e */
    private AbstractC4545c f17482e;

    /* renamed from: f */
    private AbstractC4545c f17483f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.upstream.n0.n$a */
    /* loaded from: classes.dex */
    public static final class C4543a implements AbstractC4545c {

        /* renamed from: a */
        private static final String[] f17484a = {"id", "key", "metadata"};

        /* renamed from: b */
        private final AbstractC1734b f17485b;

        /* renamed from: c */
        private final SparseArray<C4540m> f17486c = new SparseArray<>();

        /* renamed from: d */
        private String f17487d;

        /* renamed from: e */
        private String f17488e;

        public C4543a(AbstractC1734b abstractC1734b) {
            this.f17485b = abstractC1734b;
        }

        /* renamed from: i */
        private void m19633i(SQLiteDatabase sQLiteDatabase, C4540m c4540m) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C4542n.m19620u(c4540m.mo15807d(), new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(c4540m.f17471a));
            contentValues.put("key", c4540m.f17472b);
            contentValues.put("metadata", byteArray);
            sQLiteDatabase.replaceOrThrow((String) C2427f.m11766e(this.f17488e), null, contentValues);
        }

        /* renamed from: j */
        private static void m19634j(AbstractC1734b abstractC1734b, String str) {
            try {
                String m19638n = m19638n(str);
                SQLiteDatabase mo7353b = abstractC1734b.mo7353b();
                mo7353b.beginTransactionNonExclusive();
                C1735c.m8406c(mo7353b, 1, str);
                m19636l(mo7353b, m19638n);
                mo7353b.setTransactionSuccessful();
                mo7353b.endTransaction();
            } catch (SQLException e) {
                throw new C1733a(e);
            }
        }

        /* renamed from: k */
        private void m19635k(SQLiteDatabase sQLiteDatabase, int i) {
            sQLiteDatabase.delete((String) C2427f.m11766e(this.f17488e), "id = ?", new String[]{Integer.toString(i)});
        }

        /* renamed from: l */
        private static void m19636l(SQLiteDatabase sQLiteDatabase, String str) {
            String valueOf = String.valueOf(str);
            sQLiteDatabase.execSQL(valueOf.length() != 0 ? "DROP TABLE IF EXISTS ".concat(valueOf) : new String("DROP TABLE IF EXISTS "));
        }

        /* renamed from: m */
        private Cursor m19637m() {
            return this.f17485b.mo7352a().query((String) C2427f.m11766e(this.f17488e), f17484a, null, null, null, null, null);
        }

        /* renamed from: n */
        private static String m19638n(String str) {
            String valueOf = String.valueOf(str);
            return valueOf.length() != 0 ? "ExoPlayerCacheIndex".concat(valueOf) : new String("ExoPlayerCacheIndex");
        }

        /* renamed from: o */
        private void m19639o(SQLiteDatabase sQLiteDatabase) {
            C1735c.m8407d(sQLiteDatabase, 1, (String) C2427f.m11766e(this.f17487d), 1);
            m19636l(sQLiteDatabase, (String) C2427f.m11766e(this.f17488e));
            String str = this.f17488e;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 88);
            sb.append("CREATE TABLE ");
            sb.append(str);
            sb.append(" ");
            sb.append("(id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
            sQLiteDatabase.execSQL(sb.toString());
        }

        @Override // com.google.android.exoplayer2.upstream.p324n0.C4542n.AbstractC4545c
        /* renamed from: a */
        public void mo15833a(C4540m c4540m, boolean z) {
            if (z) {
                this.f17486c.delete(c4540m.f17471a);
            } else {
                this.f17486c.put(c4540m.f17471a, null);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.p324n0.C4542n.AbstractC4545c
        /* renamed from: b */
        public void mo15834b(HashMap<String, C4540m> hashMap) {
            try {
                SQLiteDatabase mo7353b = this.f17485b.mo7353b();
                mo7353b.beginTransactionNonExclusive();
                m19639o(mo7353b);
                for (C4540m c4540m : hashMap.values()) {
                    m19633i(mo7353b, c4540m);
                }
                mo7353b.setTransactionSuccessful();
                this.f17486c.clear();
                mo7353b.endTransaction();
            } catch (SQLException e) {
                throw new C1733a(e);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.p324n0.C4542n.AbstractC4545c
        /* renamed from: c */
        public void mo15835c(C4540m c4540m) {
            this.f17486c.put(c4540m.f17471a, c4540m);
        }

        @Override // com.google.android.exoplayer2.upstream.p324n0.C4542n.AbstractC4545c
        /* renamed from: d */
        public boolean mo15836d() {
            return C1735c.m8405b(this.f17485b.mo7352a(), 1, (String) C2427f.m11766e(this.f17487d)) != -1;
        }

        @Override // com.google.android.exoplayer2.upstream.p324n0.C4542n.AbstractC4545c
        /* renamed from: e */
        public void mo15837e(HashMap<String, C4540m> hashMap) {
            if (this.f17486c.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase mo7353b = this.f17485b.mo7353b();
                mo7353b.beginTransactionNonExclusive();
                for (int i = 0; i < this.f17486c.size(); i++) {
                    C4540m valueAt = this.f17486c.valueAt(i);
                    if (valueAt == null) {
                        m19635k(mo7353b, this.f17486c.keyAt(i));
                    } else {
                        m19633i(mo7353b, valueAt);
                    }
                }
                mo7353b.setTransactionSuccessful();
                this.f17486c.clear();
                mo7353b.endTransaction();
            } catch (SQLException e) {
                throw new C1733a(e);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.p324n0.C4542n.AbstractC4545c
        /* renamed from: f */
        public void mo15838f(long j) {
            String hexString = Long.toHexString(j);
            this.f17487d = hexString;
            this.f17488e = m19638n(hexString);
        }

        @Override // com.google.android.exoplayer2.upstream.p324n0.C4542n.AbstractC4545c
        /* renamed from: g */
        public void mo15839g(HashMap<String, C4540m> hashMap, SparseArray<String> sparseArray) {
            C2427f.m11767f(this.f17486c.size() == 0);
            try {
                if (C1735c.m8405b(this.f17485b.mo7352a(), 1, (String) C2427f.m11766e(this.f17487d)) != 1) {
                    SQLiteDatabase mo7353b = this.f17485b.mo7353b();
                    mo7353b.beginTransactionNonExclusive();
                    m19639o(mo7353b);
                    mo7353b.setTransactionSuccessful();
                    mo7353b.endTransaction();
                }
                Cursor m19637m = m19637m();
                while (m19637m.moveToNext()) {
                    C4540m c4540m = new C4540m(m19637m.getInt(0), m19637m.getString(1), C4542n.m19619r(new DataInputStream(new ByteArrayInputStream(m19637m.getBlob(2)))));
                    hashMap.put(c4540m.f17472b, c4540m);
                    sparseArray.put(c4540m.f17471a, c4540m.f17472b);
                }
                m19637m.close();
            } catch (SQLiteException e) {
                hashMap.clear();
                sparseArray.clear();
                throw new C1733a(e);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.p324n0.C4542n.AbstractC4545c
        /* renamed from: h */
        public void mo15840h() {
            m19634j(this.f17485b, (String) C2427f.m11766e(this.f17487d));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.upstream.n0.n$b */
    /* loaded from: classes.dex */
    public static class C4544b implements AbstractC4545c {

        /* renamed from: a */
        private final boolean f17489a;

        /* renamed from: b */
        private final Cipher f17490b;

        /* renamed from: c */
        private final SecretKeySpec f17491c;

        /* renamed from: d */
        private final SecureRandom f17492d;

        /* renamed from: e */
        private final C2429g f17493e;

        /* renamed from: f */
        private boolean f17494f;

        /* renamed from: g */
        private C2428f0 f17495g;

        public C4544b(File file, byte[] bArr, boolean z) {
            Cipher cipher;
            SecretKeySpec secretKeySpec;
            boolean z2 = false;
            C2427f.m11767f(bArr != null || !z);
            SecureRandom secureRandom = null;
            if (bArr != null) {
                C2427f.m11762a(bArr.length == 16 ? true : z2);
                try {
                    cipher = C4542n.m19616i();
                    secretKeySpec = new SecretKeySpec(bArr, "AES");
                } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                    throw new IllegalStateException(e);
                }
            } else {
                C2427f.m11762a(!z);
                cipher = null;
                secretKeySpec = null;
            }
            this.f17489a = z;
            this.f17490b = cipher;
            this.f17491c = secretKeySpec;
            this.f17492d = z ? new SecureRandom() : secureRandom;
            this.f17493e = new C2429g(file);
        }

        /* renamed from: i */
        private int m19648i(C4540m c4540m, int i) {
            int hashCode = (c4540m.f17471a * 31) + c4540m.f17472b.hashCode();
            if (i < 2) {
                long m19669a = C4546o.m19669a(c4540m.mo15807d());
                return (hashCode * 31) + ((int) (m19669a ^ (m19669a >>> 32)));
            }
            return (hashCode * 31) + c4540m.mo15807d().hashCode();
        }

        /* renamed from: j */
        private C4540m m19649j(int i, DataInputStream dataInputStream) {
            C4549r m19619r;
            int readInt = dataInputStream.readInt();
            String readUTF = dataInputStream.readUTF();
            if (i < 2) {
                long readLong = dataInputStream.readLong();
                C4548q c4548q = new C4548q();
                C4548q.m19674g(c4548q, readLong);
                m19619r = C4549r.f17498a.mo15848e(c4548q);
            } else {
                m19619r = C4542n.m19619r(dataInputStream);
            }
            return new C4540m(readInt, readUTF, m19619r);
        }

        /* renamed from: k */
        private boolean m19650k(HashMap<String, C4540m> hashMap, SparseArray<String> sparseArray) {
            BufferedInputStream bufferedInputStream;
            DataInputStream dataInputStream;
            if (!this.f17493e.mo8912c()) {
                return true;
            }
            DataInputStream dataInputStream2 = null;
            try {
                bufferedInputStream = new BufferedInputStream(this.f17493e.mo8913d());
                dataInputStream = new DataInputStream(bufferedInputStream);
            } catch (IOException unused) {
            } catch (Throwable th) {
                th = th;
            }
            try {
                int readInt = dataInputStream.readInt();
                if (readInt >= 0 && readInt <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        if (this.f17490b == null) {
                            C2458p0.m11972n(dataInputStream);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream.readFully(bArr);
                        try {
                            this.f17490b.init(2, (Key) C2458p0.m11962i(this.f17491c), new IvParameterSpec(bArr));
                            dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f17490b));
                        } catch (InvalidAlgorithmParameterException e) {
                            e = e;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        }
                    } else if (this.f17489a) {
                        this.f17494f = true;
                    }
                    int readInt2 = dataInputStream.readInt();
                    int i = 0;
                    for (int i2 = 0; i2 < readInt2; i2++) {
                        C4540m m19649j = m19649j(readInt, dataInputStream);
                        hashMap.put(m19649j.f17472b, m19649j);
                        sparseArray.put(m19649j.f17471a, m19649j.f17472b);
                        i += m19648i(m19649j, readInt);
                    }
                    int readInt3 = dataInputStream.readInt();
                    boolean z = dataInputStream.read() == -1;
                    if (readInt3 != i || !z) {
                        C2458p0.m11972n(dataInputStream);
                        return false;
                    }
                    C2458p0.m11972n(dataInputStream);
                    return true;
                }
                C2458p0.m11972n(dataInputStream);
                return false;
            } catch (IOException unused2) {
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    C2458p0.m11972n(dataInputStream2);
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    C2458p0.m11972n(dataInputStream2);
                }
                throw th;
            }
        }

        /* renamed from: l */
        private void m19651l(C4540m c4540m, DataOutputStream dataOutputStream) {
            dataOutputStream.writeInt(c4540m.f17471a);
            dataOutputStream.writeUTF(c4540m.f17472b);
            C4542n.m19620u(c4540m.mo15807d(), dataOutputStream);
        }

        /* renamed from: m */
        private void m19652m(HashMap<String, C4540m> hashMap) {
            DataOutputStream dataOutputStream = null;
            try {
                OutputStream mo8914f = this.f17493e.mo8914f();
                C2428f0 c2428f0 = this.f17495g;
                if (c2428f0 == null) {
                    this.f17495g = new C2428f0(mo8914f);
                } else {
                    c2428f0.mo8908b(mo8914f);
                }
                C2428f0 c2428f02 = this.f17495g;
                DataOutputStream dataOutputStream2 = new DataOutputStream(c2428f02);
                try {
                    dataOutputStream2.writeInt(2);
                    int i = 0;
                    dataOutputStream2.writeInt(this.f17489a ? 1 : 0);
                    if (this.f17489a) {
                        byte[] bArr = new byte[16];
                        ((SecureRandom) C2458p0.m11962i(this.f17492d)).nextBytes(bArr);
                        dataOutputStream2.write(bArr);
                        try {
                            ((Cipher) C2458p0.m11962i(this.f17490b)).init(1, (Key) C2458p0.m11962i(this.f17491c), new IvParameterSpec(bArr));
                            dataOutputStream2.flush();
                            dataOutputStream2 = new DataOutputStream(new CipherOutputStream(c2428f02, this.f17490b));
                        } catch (InvalidAlgorithmParameterException e) {
                            e = e;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        }
                    }
                    dataOutputStream2.writeInt(hashMap.size());
                    for (C4540m c4540m : hashMap.values()) {
                        m19651l(c4540m, dataOutputStream2);
                        i += m19648i(c4540m, 2);
                    }
                    dataOutputStream2.writeInt(i);
                    this.f17493e.mo8911b(dataOutputStream2);
                    C2458p0.m11972n(null);
                } catch (Throwable th) {
                    th = th;
                    dataOutputStream = dataOutputStream2;
                    C2458p0.m11972n(dataOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // com.google.android.exoplayer2.upstream.p324n0.C4542n.AbstractC4545c
        /* renamed from: a */
        public void mo15833a(C4540m c4540m, boolean z) {
            this.f17494f = true;
        }

        @Override // com.google.android.exoplayer2.upstream.p324n0.C4542n.AbstractC4545c
        /* renamed from: b */
        public void mo15834b(HashMap<String, C4540m> hashMap) {
            m19652m(hashMap);
            this.f17494f = false;
        }

        @Override // com.google.android.exoplayer2.upstream.p324n0.C4542n.AbstractC4545c
        /* renamed from: c */
        public void mo15835c(C4540m c4540m) {
            this.f17494f = true;
        }

        @Override // com.google.android.exoplayer2.upstream.p324n0.C4542n.AbstractC4545c
        /* renamed from: d */
        public boolean mo15836d() {
            return this.f17493e.mo8912c();
        }

        @Override // com.google.android.exoplayer2.upstream.p324n0.C4542n.AbstractC4545c
        /* renamed from: e */
        public void mo15837e(HashMap<String, C4540m> hashMap) {
            if (!this.f17494f) {
                return;
            }
            mo15834b(hashMap);
        }

        @Override // com.google.android.exoplayer2.upstream.p324n0.C4542n.AbstractC4545c
        /* renamed from: f */
        public void mo15838f(long j) {
        }

        @Override // com.google.android.exoplayer2.upstream.p324n0.C4542n.AbstractC4545c
        /* renamed from: g */
        public void mo15839g(HashMap<String, C4540m> hashMap, SparseArray<String> sparseArray) {
            C2427f.m11767f(!this.f17494f);
            if (!m19650k(hashMap, sparseArray)) {
                hashMap.clear();
                sparseArray.clear();
                this.f17493e.mo8910a();
            }
        }

        @Override // com.google.android.exoplayer2.upstream.p324n0.C4542n.AbstractC4545c
        /* renamed from: h */
        public void mo15840h() {
            this.f17493e.mo8910a();
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.n0.n$c */
    /* loaded from: classes.dex */
    public interface AbstractC4545c {
        /* renamed from: a */
        void mo15833a(C4540m c4540m, boolean z);

        /* renamed from: b */
        void mo15834b(HashMap<String, C4540m> hashMap);

        /* renamed from: c */
        void mo15835c(C4540m c4540m);

        /* renamed from: d */
        boolean mo15836d();

        /* renamed from: e */
        void mo15837e(HashMap<String, C4540m> hashMap);

        /* renamed from: f */
        void mo15838f(long j);

        /* renamed from: g */
        void mo15839g(HashMap<String, C4540m> hashMap, SparseArray<String> sparseArray);

        /* renamed from: h */
        void mo15840h();
    }

    public C4542n(AbstractC1734b abstractC1734b, File file, byte[] bArr, boolean z, boolean z2) {
        C2427f.m11767f((abstractC1734b == null && file == null) ? false : true);
        this.f17478a = new HashMap<>();
        this.f17479b = new SparseArray<>();
        this.f17480c = new SparseBooleanArray();
        this.f17481d = new SparseBooleanArray();
        C4544b c4544b = null;
        C4543a c4543a = abstractC1734b != null ? new C4543a(abstractC1734b) : null;
        c4544b = file != null ? new C4544b(new File(file, "cached_content_index.exi"), bArr, z) : c4544b;
        if (c4543a == null || (c4544b != null && z2)) {
            this.f17482e = (AbstractC4545c) C2458p0.m11962i(c4544b);
            this.f17483f = c4543a;
            return;
        }
        this.f17482e = c4543a;
        this.f17483f = c4544b;
    }

    /* renamed from: d */
    private C4540m m19615d(String str) {
        int m19617m = m19617m(this.f17479b);
        C4540m c4540m = new C4540m(m19617m, str);
        this.f17478a.put(str, c4540m);
        this.f17479b.put(m19617m, str);
        this.f17481d.put(m19617m, true);
        this.f17482e.mo15835c(c4540m);
        return c4540m;
    }

    @SuppressLint({"GetInstance"})
    /* renamed from: i */
    public static Cipher m19616i() {
        if (C2458p0.f10466a == 18) {
            try {
                return Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    /* renamed from: m */
    static int m19617m(SparseArray<String> sparseArray) {
        int size = sparseArray.size();
        int i = 0;
        int keyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (keyAt < 0) {
            while (i < size && i == sparseArray.keyAt(i)) {
                i++;
            }
            return i;
        }
        return keyAt;
    }

    /* renamed from: p */
    public static boolean m19618p(String str) {
        return str.startsWith("cached_content_index.exi");
    }

    /* renamed from: r */
    public static C4549r m19619r(DataInputStream dataInputStream) {
        int readInt = dataInputStream.readInt();
        HashMap hashMap = new HashMap();
        for (int i = 0; i < readInt; i++) {
            String readUTF = dataInputStream.readUTF();
            int readInt2 = dataInputStream.readInt();
            if (readInt2 < 0) {
                StringBuilder sb = new StringBuilder(31);
                sb.append("Invalid value size: ");
                sb.append(readInt2);
                throw new IOException(sb.toString());
            }
            int min = Math.min(readInt2, 10485760);
            byte[] bArr = C2458p0.f10471f;
            int i2 = 0;
            while (i2 != readInt2) {
                int i3 = i2 + min;
                bArr = Arrays.copyOf(bArr, i3);
                dataInputStream.readFully(bArr, i2, min);
                min = Math.min(readInt2 - i3, 10485760);
                i2 = i3;
            }
            hashMap.put(readUTF, bArr);
        }
        return new C4549r(hashMap);
    }

    /* renamed from: u */
    public static void m19620u(C4549r c4549r, DataOutputStream dataOutputStream) {
        Set<Map.Entry<String, byte[]>> mo15850f = c4549r.mo15850f();
        dataOutputStream.writeInt(mo15850f.size());
        for (Map.Entry<String, byte[]> entry : mo15850f) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    /* renamed from: e */
    public void mo15821e(String str, C4548q c4548q) {
        C4540m mo15828n = mo15828n(str);
        if (mo15828n.mo15805b(c4548q)) {
            this.f17482e.mo15835c(mo15828n);
        }
    }

    /* renamed from: f */
    public int mo15822f(String str) {
        return mo15828n(str).f17471a;
    }

    /* renamed from: g */
    public C4540m mo15823g(String str) {
        return this.f17478a.get(str);
    }

    /* renamed from: h */
    public Collection<C4540m> mo15824h() {
        return Collections.unmodifiableCollection(this.f17478a.values());
    }

    /* renamed from: j */
    public AbstractC4547p mo15825j(String str) {
        C4540m mo15823g = mo15823g(str);
        return mo15823g != null ? mo15823g.mo15807d() : C4549r.f17498a;
    }

    /* renamed from: k */
    public String mo15826k(int i) {
        return this.f17479b.get(i);
    }

    /* renamed from: l */
    public Set<String> mo15827l() {
        return this.f17478a.keySet();
    }

    /* renamed from: n */
    public C4540m mo15828n(String str) {
        C4540m c4540m = this.f17478a.get(str);
        return c4540m == null ? m19615d(str) : c4540m;
    }

    /* renamed from: o */
    public void mo15829o(long j) {
        AbstractC4545c abstractC4545c;
        this.f17482e.mo15838f(j);
        AbstractC4545c abstractC4545c2 = this.f17483f;
        if (abstractC4545c2 != null) {
            abstractC4545c2.mo15838f(j);
        }
        if (this.f17482e.mo15836d() || (abstractC4545c = this.f17483f) == null || !abstractC4545c.mo15836d()) {
            this.f17482e.mo15839g(this.f17478a, this.f17479b);
        } else {
            this.f17483f.mo15839g(this.f17478a, this.f17479b);
            this.f17482e.mo15834b(this.f17478a);
        }
        AbstractC4545c abstractC4545c3 = this.f17483f;
        if (abstractC4545c3 != null) {
            abstractC4545c3.mo15840h();
            this.f17483f = null;
        }
    }

    /* renamed from: q */
    public void mo15830q(String str) {
        C4540m c4540m = this.f17478a.get(str);
        if (c4540m == null || !c4540m.mo15811g() || !c4540m.mo15814i()) {
            return;
        }
        this.f17478a.remove(str);
        int i = c4540m.f17471a;
        boolean z = this.f17481d.get(i);
        this.f17482e.mo15833a(c4540m, z);
        SparseArray<String> sparseArray = this.f17479b;
        if (z) {
            sparseArray.remove(i);
            this.f17481d.delete(i);
            return;
        }
        sparseArray.put(i, null);
        this.f17480c.put(i, true);
    }

    /* renamed from: s */
    public void mo15831s() {
        Iterator it = AbstractC2732u.m13397k(this.f17478a.keySet()).iterator();
        while (it.hasNext()) {
            mo15830q((String) it.next());
        }
    }

    /* renamed from: t */
    public void mo15832t() {
        this.f17482e.mo15837e(this.f17478a);
        int size = this.f17480c.size();
        for (int i = 0; i < size; i++) {
            this.f17479b.remove(this.f17480c.keyAt(i));
        }
        this.f17480c.clear();
        this.f17481d.clear();
    }
}
