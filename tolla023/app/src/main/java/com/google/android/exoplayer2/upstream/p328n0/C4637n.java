package com.google.android.exoplayer2.upstream.p328n0;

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
import p063c.p120j.p121a.p122a.p125d2.AbstractC1776b;
import p063c.p120j.p121a.p122a.p125d2.C1775a;
import p063c.p120j.p121a.p122a.p125d2.C1777c;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2470f0;
import p063c.p120j.p121a.p122a.p167p2.C2471g;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p184b.p186b.AbstractC2774u;

/* renamed from: com.google.android.exoplayer2.upstream.n0.n */
/* loaded from: classes.dex */
public class C4637n {

    /* renamed from: a */
    private final HashMap<String, C4635m> f17664a;

    /* renamed from: b */
    private final SparseArray<String> f17665b;

    /* renamed from: c */
    private final SparseBooleanArray f17666c;

    /* renamed from: d */
    private final SparseBooleanArray f17667d;

    /* renamed from: e */
    private AbstractC4640c f17668e;

    /* renamed from: f */
    private AbstractC4640c f17669f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.upstream.n0.n$a */
    /* loaded from: classes.dex */
    public static final class C4638a implements AbstractC4640c {

        /* renamed from: a */
        private static final String[] f17670a = {"id", "key", "metadata"};

        /* renamed from: b */
        private final AbstractC1776b f17671b;

        /* renamed from: c */
        private final SparseArray<C4635m> f17672c = new SparseArray<>();

        /* renamed from: d */
        private String f17673d;

        /* renamed from: e */
        private String f17674e;

        public C4638a(AbstractC1776b abstractC1776b) {
            this.f17671b = abstractC1776b;
        }

        /* renamed from: i */
        private void m12024i(SQLiteDatabase sQLiteDatabase, C4635m c4635m) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C4637n.m12025u(c4635m.m12057d(), new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(c4635m.f17657a));
            contentValues.put("key", c4635m.f17658b);
            contentValues.put("metadata", byteArray);
            sQLiteDatabase.replaceOrThrow((String) C2469f.m18567e(this.f17674e), null, contentValues);
        }

        /* renamed from: j */
        private static void m12023j(AbstractC1776b abstractC1776b, String str) {
            try {
                String m12019n = m12019n(str);
                SQLiteDatabase m20895b = abstractC1776b.m20895b();
                m20895b.beginTransactionNonExclusive();
                C1777c.m20892c(m20895b, 1, str);
                m12021l(m20895b, m12019n);
                m20895b.setTransactionSuccessful();
                m20895b.endTransaction();
            } catch (SQLException e) {
                throw new C1775a(e);
            }
        }

        /* renamed from: k */
        private void m12022k(SQLiteDatabase sQLiteDatabase, int i) {
            sQLiteDatabase.delete((String) C2469f.m18567e(this.f17674e), "id = ?", new String[]{Integer.toString(i)});
        }

        /* renamed from: l */
        private static void m12021l(SQLiteDatabase sQLiteDatabase, String str) {
            String valueOf = String.valueOf(str);
            sQLiteDatabase.execSQL(valueOf.length() != 0 ? "DROP TABLE IF EXISTS ".concat(valueOf) : new String("DROP TABLE IF EXISTS "));
        }

        /* renamed from: m */
        private Cursor m12020m() {
            return this.f17671b.m20896a().query((String) C2469f.m18567e(this.f17674e), f17670a, null, null, null, null, null);
        }

        /* renamed from: n */
        private static String m12019n(String str) {
            String valueOf = String.valueOf(str);
            return valueOf.length() != 0 ? "ExoPlayerCacheIndex".concat(valueOf) : new String("ExoPlayerCacheIndex");
        }

        /* renamed from: o */
        private void m12018o(SQLiteDatabase sQLiteDatabase) {
            C1777c.m20891d(sQLiteDatabase, 1, (String) C2469f.m18567e(this.f17673d), 1);
            m12021l(sQLiteDatabase, (String) C2469f.m18567e(this.f17674e));
            String str = this.f17674e;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 88);
            sb.append("CREATE TABLE ");
            sb.append(str);
            sb.append(" ");
            sb.append("(id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
            sQLiteDatabase.execSQL(sb.toString());
        }

        @Override // com.google.android.exoplayer2.upstream.p328n0.C4637n.AbstractC4640c
        /* renamed from: a */
        public void mo12012a(C4635m c4635m, boolean z) {
            if (z) {
                this.f17672c.delete(c4635m.f17657a);
            } else {
                this.f17672c.put(c4635m.f17657a, null);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.p328n0.C4637n.AbstractC4640c
        /* renamed from: b */
        public void mo12011b(HashMap<String, C4635m> hashMap) {
            try {
                SQLiteDatabase m20895b = this.f17671b.m20895b();
                m20895b.beginTransactionNonExclusive();
                m12018o(m20895b);
                for (C4635m c4635m : hashMap.values()) {
                    m12024i(m20895b, c4635m);
                }
                m20895b.setTransactionSuccessful();
                this.f17672c.clear();
                m20895b.endTransaction();
            } catch (SQLException e) {
                throw new C1775a(e);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.p328n0.C4637n.AbstractC4640c
        /* renamed from: c */
        public void mo12010c(C4635m c4635m) {
            this.f17672c.put(c4635m.f17657a, c4635m);
        }

        @Override // com.google.android.exoplayer2.upstream.p328n0.C4637n.AbstractC4640c
        /* renamed from: d */
        public boolean mo12009d() {
            return C1777c.m20893b(this.f17671b.m20896a(), 1, (String) C2469f.m18567e(this.f17673d)) != -1;
        }

        @Override // com.google.android.exoplayer2.upstream.p328n0.C4637n.AbstractC4640c
        /* renamed from: e */
        public void mo12008e(HashMap<String, C4635m> hashMap) {
            if (this.f17672c.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase m20895b = this.f17671b.m20895b();
                m20895b.beginTransactionNonExclusive();
                for (int i = 0; i < this.f17672c.size(); i++) {
                    C4635m valueAt = this.f17672c.valueAt(i);
                    if (valueAt == null) {
                        m12022k(m20895b, this.f17672c.keyAt(i));
                    } else {
                        m12024i(m20895b, valueAt);
                    }
                }
                m20895b.setTransactionSuccessful();
                this.f17672c.clear();
                m20895b.endTransaction();
            } catch (SQLException e) {
                throw new C1775a(e);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.p328n0.C4637n.AbstractC4640c
        /* renamed from: f */
        public void mo12007f(long j) {
            String hexString = Long.toHexString(j);
            this.f17673d = hexString;
            this.f17674e = m12019n(hexString);
        }

        @Override // com.google.android.exoplayer2.upstream.p328n0.C4637n.AbstractC4640c
        /* renamed from: g */
        public void mo12006g(HashMap<String, C4635m> hashMap, SparseArray<String> sparseArray) {
            C2469f.m18566f(this.f17672c.size() == 0);
            try {
                if (C1777c.m20893b(this.f17671b.m20896a(), 1, (String) C2469f.m18567e(this.f17673d)) != 1) {
                    SQLiteDatabase m20895b = this.f17671b.m20895b();
                    m20895b.beginTransactionNonExclusive();
                    m12018o(m20895b);
                    m20895b.setTransactionSuccessful();
                    m20895b.endTransaction();
                }
                Cursor m12020m = m12020m();
                while (m12020m.moveToNext()) {
                    C4635m c4635m = new C4635m(m12020m.getInt(0), m12020m.getString(1), C4637n.m12028r(new DataInputStream(new ByteArrayInputStream(m12020m.getBlob(2)))));
                    hashMap.put(c4635m.f17658b, c4635m);
                    sparseArray.put(c4635m.f17657a, c4635m.f17658b);
                }
                m12020m.close();
            } catch (SQLiteException e) {
                hashMap.clear();
                sparseArray.clear();
                throw new C1775a(e);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.p328n0.C4637n.AbstractC4640c
        /* renamed from: h */
        public void mo12005h() {
            m12023j(this.f17671b, (String) C2469f.m18567e(this.f17673d));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.upstream.n0.n$b */
    /* loaded from: classes.dex */
    public static class C4639b implements AbstractC4640c {

        /* renamed from: a */
        private final boolean f17675a;

        /* renamed from: b */
        private final Cipher f17676b;

        /* renamed from: c */
        private final SecretKeySpec f17677c;

        /* renamed from: d */
        private final SecureRandom f17678d;

        /* renamed from: e */
        private final C2471g f17679e;

        /* renamed from: f */
        private boolean f17680f;

        /* renamed from: g */
        private C2470f0 f17681g;

        public C4639b(File file, byte[] bArr, boolean z) {
            Cipher cipher;
            SecretKeySpec secretKeySpec;
            boolean z2 = false;
            C2469f.m18566f(bArr != null || !z);
            SecureRandom secureRandom = null;
            if (bArr != null) {
                C2469f.m18571a(bArr.length == 16 ? true : z2);
                try {
                    cipher = C4637n.m12037i();
                    secretKeySpec = new SecretKeySpec(bArr, "AES");
                } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                    throw new IllegalStateException(e);
                }
            } else {
                C2469f.m18571a(!z);
                cipher = null;
                secretKeySpec = null;
            }
            this.f17675a = z;
            this.f17676b = cipher;
            this.f17677c = secretKeySpec;
            this.f17678d = z ? new SecureRandom() : secureRandom;
            this.f17679e = new C2471g(file);
        }

        /* renamed from: i */
        private int m12017i(C4635m c4635m, int i) {
            int hashCode = (c4635m.f17657a * 31) + c4635m.f17658b.hashCode();
            if (i < 2) {
                long m12004a = C4641o.m12004a(c4635m.m12057d());
                return (hashCode * 31) + ((int) (m12004a ^ (m12004a >>> 32)));
            }
            return (hashCode * 31) + c4635m.m12057d().hashCode();
        }

        /* renamed from: j */
        private C4635m m12016j(int i, DataInputStream dataInputStream) {
            C4644r m12028r;
            int readInt = dataInputStream.readInt();
            String readUTF = dataInputStream.readUTF();
            if (i < 2) {
                long readLong = dataInputStream.readLong();
                C4643q c4643q = new C4643q();
                C4643q.m11996g(c4643q, readLong);
                m12028r = C4644r.f17684a.m11990e(c4643q);
            } else {
                m12028r = C4637n.m12028r(dataInputStream);
            }
            return new C4635m(readInt, readUTF, m12028r);
        }

        /* renamed from: k */
        private boolean m12015k(HashMap<String, C4635m> hashMap, SparseArray<String> sparseArray) {
            BufferedInputStream bufferedInputStream;
            DataInputStream dataInputStream;
            if (!this.f17679e.m18559c()) {
                return true;
            }
            DataInputStream dataInputStream2 = null;
            try {
                bufferedInputStream = new BufferedInputStream(this.f17679e.m18558d());
                dataInputStream = new DataInputStream(bufferedInputStream);
            } catch (IOException unused) {
            } catch (Throwable th) {
                th = th;
            }
            try {
                int readInt = dataInputStream.readInt();
                if (readInt >= 0 && readInt <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        if (this.f17676b == null) {
                            C2500p0.m18384n(dataInputStream);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream.readFully(bArr);
                        try {
                            this.f17676b.init(2, (Key) C2500p0.m18394i(this.f17677c), new IvParameterSpec(bArr));
                            dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f17676b));
                        } catch (InvalidAlgorithmParameterException e) {
                            e = e;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        }
                    } else if (this.f17675a) {
                        this.f17680f = true;
                    }
                    int readInt2 = dataInputStream.readInt();
                    int i = 0;
                    for (int i2 = 0; i2 < readInt2; i2++) {
                        C4635m m12016j = m12016j(readInt, dataInputStream);
                        hashMap.put(m12016j.f17658b, m12016j);
                        sparseArray.put(m12016j.f17657a, m12016j.f17658b);
                        i += m12017i(m12016j, readInt);
                    }
                    int readInt3 = dataInputStream.readInt();
                    boolean z = dataInputStream.read() == -1;
                    if (readInt3 != i || !z) {
                        C2500p0.m18384n(dataInputStream);
                        return false;
                    }
                    C2500p0.m18384n(dataInputStream);
                    return true;
                }
                C2500p0.m18384n(dataInputStream);
                return false;
            } catch (IOException unused2) {
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    C2500p0.m18384n(dataInputStream2);
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    C2500p0.m18384n(dataInputStream2);
                }
                throw th;
            }
        }

        /* renamed from: l */
        private void m12014l(C4635m c4635m, DataOutputStream dataOutputStream) {
            dataOutputStream.writeInt(c4635m.f17657a);
            dataOutputStream.writeUTF(c4635m.f17658b);
            C4637n.m12025u(c4635m.m12057d(), dataOutputStream);
        }

        /* renamed from: m */
        private void m12013m(HashMap<String, C4635m> hashMap) {
            DataOutputStream dataOutputStream = null;
            try {
                OutputStream m18556f = this.f17679e.m18556f();
                C2470f0 c2470f0 = this.f17681g;
                if (c2470f0 == null) {
                    this.f17681g = new C2470f0(m18556f);
                } else {
                    c2470f0.m18562b(m18556f);
                }
                C2470f0 c2470f02 = this.f17681g;
                DataOutputStream dataOutputStream2 = new DataOutputStream(c2470f02);
                try {
                    dataOutputStream2.writeInt(2);
                    int i = 0;
                    dataOutputStream2.writeInt(this.f17675a ? 1 : 0);
                    if (this.f17675a) {
                        byte[] bArr = new byte[16];
                        ((SecureRandom) C2500p0.m18394i(this.f17678d)).nextBytes(bArr);
                        dataOutputStream2.write(bArr);
                        try {
                            ((Cipher) C2500p0.m18394i(this.f17676b)).init(1, (Key) C2500p0.m18394i(this.f17677c), new IvParameterSpec(bArr));
                            dataOutputStream2.flush();
                            dataOutputStream2 = new DataOutputStream(new CipherOutputStream(c2470f02, this.f17676b));
                        } catch (InvalidAlgorithmParameterException e) {
                            e = e;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        }
                    }
                    dataOutputStream2.writeInt(hashMap.size());
                    for (C4635m c4635m : hashMap.values()) {
                        m12014l(c4635m, dataOutputStream2);
                        i += m12017i(c4635m, 2);
                    }
                    dataOutputStream2.writeInt(i);
                    this.f17679e.m18560b(dataOutputStream2);
                    C2500p0.m18384n(null);
                } catch (Throwable th) {
                    th = th;
                    dataOutputStream = dataOutputStream2;
                    C2500p0.m18384n(dataOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // com.google.android.exoplayer2.upstream.p328n0.C4637n.AbstractC4640c
        /* renamed from: a */
        public void mo12012a(C4635m c4635m, boolean z) {
            this.f17680f = true;
        }

        @Override // com.google.android.exoplayer2.upstream.p328n0.C4637n.AbstractC4640c
        /* renamed from: b */
        public void mo12011b(HashMap<String, C4635m> hashMap) {
            m12013m(hashMap);
            this.f17680f = false;
        }

        @Override // com.google.android.exoplayer2.upstream.p328n0.C4637n.AbstractC4640c
        /* renamed from: c */
        public void mo12010c(C4635m c4635m) {
            this.f17680f = true;
        }

        @Override // com.google.android.exoplayer2.upstream.p328n0.C4637n.AbstractC4640c
        /* renamed from: d */
        public boolean mo12009d() {
            return this.f17679e.m18559c();
        }

        @Override // com.google.android.exoplayer2.upstream.p328n0.C4637n.AbstractC4640c
        /* renamed from: e */
        public void mo12008e(HashMap<String, C4635m> hashMap) {
            if (!this.f17680f) {
                return;
            }
            mo12011b(hashMap);
        }

        @Override // com.google.android.exoplayer2.upstream.p328n0.C4637n.AbstractC4640c
        /* renamed from: f */
        public void mo12007f(long j) {
        }

        @Override // com.google.android.exoplayer2.upstream.p328n0.C4637n.AbstractC4640c
        /* renamed from: g */
        public void mo12006g(HashMap<String, C4635m> hashMap, SparseArray<String> sparseArray) {
            C2469f.m18566f(!this.f17680f);
            if (!m12015k(hashMap, sparseArray)) {
                hashMap.clear();
                sparseArray.clear();
                this.f17679e.m18561a();
            }
        }

        @Override // com.google.android.exoplayer2.upstream.p328n0.C4637n.AbstractC4640c
        /* renamed from: h */
        public void mo12005h() {
            this.f17679e.m18561a();
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.n0.n$c */
    /* loaded from: classes.dex */
    public interface AbstractC4640c {
        /* renamed from: a */
        void mo12012a(C4635m c4635m, boolean z);

        /* renamed from: b */
        void mo12011b(HashMap<String, C4635m> hashMap);

        /* renamed from: c */
        void mo12010c(C4635m c4635m);

        /* renamed from: d */
        boolean mo12009d();

        /* renamed from: e */
        void mo12008e(HashMap<String, C4635m> hashMap);

        /* renamed from: f */
        void mo12007f(long j);

        /* renamed from: g */
        void mo12006g(HashMap<String, C4635m> hashMap, SparseArray<String> sparseArray);

        /* renamed from: h */
        void mo12005h();
    }

    public C4637n(AbstractC1776b abstractC1776b, File file, byte[] bArr, boolean z, boolean z2) {
        C2469f.m18566f((abstractC1776b == null && file == null) ? false : true);
        this.f17664a = new HashMap<>();
        this.f17665b = new SparseArray<>();
        this.f17666c = new SparseBooleanArray();
        this.f17667d = new SparseBooleanArray();
        C4639b c4639b = null;
        C4638a c4638a = abstractC1776b != null ? new C4638a(abstractC1776b) : null;
        c4639b = file != null ? new C4639b(new File(file, "cached_content_index.exi"), bArr, z) : c4639b;
        if (c4638a == null || (c4639b != null && z2)) {
            this.f17668e = (AbstractC4640c) C2500p0.m18394i(c4639b);
            this.f17669f = c4638a;
            return;
        }
        this.f17668e = c4638a;
        this.f17669f = c4639b;
    }

    /* renamed from: d */
    private C4635m m12042d(String str) {
        int m12033m = m12033m(this.f17665b);
        C4635m c4635m = new C4635m(m12033m, str);
        this.f17664a.put(str, c4635m);
        this.f17665b.put(m12033m, str);
        this.f17667d.put(m12033m, true);
        this.f17668e.mo12010c(c4635m);
        return c4635m;
    }

    @SuppressLint({"GetInstance"})
    /* renamed from: i */
    public static Cipher m12037i() {
        if (C2500p0.f10500a == 18) {
            try {
                return Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    /* renamed from: m */
    static int m12033m(SparseArray<String> sparseArray) {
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
    public static boolean m12030p(String str) {
        return str.startsWith("cached_content_index.exi");
    }

    /* renamed from: r */
    public static C4644r m12028r(DataInputStream dataInputStream) {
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
            byte[] bArr = C2500p0.f10505f;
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
        return new C4644r(hashMap);
    }

    /* renamed from: u */
    public static void m12025u(C4644r c4644r, DataOutputStream dataOutputStream) {
        Set<Map.Entry<String, byte[]>> m11989f = c4644r.m11989f();
        dataOutputStream.writeInt(m11989f.size());
        for (Map.Entry<String, byte[]> entry : m11989f) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    /* renamed from: e */
    public void m12041e(String str, C4643q c4643q) {
        C4635m m12032n = m12032n(str);
        if (m12032n.m12059b(c4643q)) {
            this.f17668e.mo12010c(m12032n);
        }
    }

    /* renamed from: f */
    public int m12040f(String str) {
        return m12032n(str).f17657a;
    }

    /* renamed from: g */
    public C4635m m12039g(String str) {
        return this.f17664a.get(str);
    }

    /* renamed from: h */
    public Collection<C4635m> m12038h() {
        return Collections.unmodifiableCollection(this.f17664a.values());
    }

    /* renamed from: j */
    public AbstractC4642p m12036j(String str) {
        C4635m m12039g = m12039g(str);
        return m12039g != null ? m12039g.m12057d() : C4644r.f17684a;
    }

    /* renamed from: k */
    public String m12035k(int i) {
        return this.f17665b.get(i);
    }

    /* renamed from: l */
    public Set<String> m12034l() {
        return this.f17664a.keySet();
    }

    /* renamed from: n */
    public C4635m m12032n(String str) {
        C4635m c4635m = this.f17664a.get(str);
        return c4635m == null ? m12042d(str) : c4635m;
    }

    /* renamed from: o */
    public void m12031o(long j) {
        AbstractC4640c abstractC4640c;
        this.f17668e.mo12007f(j);
        AbstractC4640c abstractC4640c2 = this.f17669f;
        if (abstractC4640c2 != null) {
            abstractC4640c2.mo12007f(j);
        }
        if (this.f17668e.mo12009d() || (abstractC4640c = this.f17669f) == null || !abstractC4640c.mo12009d()) {
            this.f17668e.mo12006g(this.f17664a, this.f17665b);
        } else {
            this.f17669f.mo12006g(this.f17664a, this.f17665b);
            this.f17668e.mo12011b(this.f17664a);
        }
        AbstractC4640c abstractC4640c3 = this.f17669f;
        if (abstractC4640c3 != null) {
            abstractC4640c3.mo12005h();
            this.f17669f = null;
        }
    }

    /* renamed from: q */
    public void m12029q(String str) {
        C4635m c4635m = this.f17664a.get(str);
        if (c4635m == null || !c4635m.m12054g() || !c4635m.m12052i()) {
            return;
        }
        this.f17664a.remove(str);
        int i = c4635m.f17657a;
        boolean z = this.f17667d.get(i);
        this.f17668e.mo12012a(c4635m, z);
        SparseArray<String> sparseArray = this.f17665b;
        if (z) {
            sparseArray.remove(i);
            this.f17667d.delete(i);
            return;
        }
        sparseArray.put(i, null);
        this.f17666c.put(i, true);
    }

    /* renamed from: s */
    public void m12027s() {
        Iterator it = AbstractC2774u.m17149k(this.f17664a.keySet()).iterator();
        while (it.hasNext()) {
            m12029q((String) it.next());
        }
    }

    /* renamed from: t */
    public void m12026t() {
        this.f17668e.mo12008e(this.f17664a);
        int size = this.f17666c.size();
        for (int i = 0; i < size; i++) {
            this.f17665b.remove(this.f17666c.keyAt(i));
        }
        this.f17666c.clear();
        this.f17667d.clear();
    }
}
