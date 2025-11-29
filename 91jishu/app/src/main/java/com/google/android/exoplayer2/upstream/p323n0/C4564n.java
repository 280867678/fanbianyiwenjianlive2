package com.google.android.exoplayer2.upstream.p323n0;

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
import p063c.p118i.p119a.p120a.p123d2.AbstractC1752b;
import p063c.p118i.p119a.p120a.p123d2.C1751a;
import p063c.p118i.p119a.p120a.p123d2.C1753c;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2446f0;
import p063c.p118i.p119a.p120a.p165p2.C2447g;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p182b.p184b.AbstractC2750u;

/* renamed from: com.google.android.exoplayer2.upstream.n0.n */
/* loaded from: classes.dex */
public class C4564n {

    /* renamed from: a */
    private final HashMap<String, C4562m> f17491a;

    /* renamed from: b */
    private final SparseArray<String> f17492b;

    /* renamed from: c */
    private final SparseBooleanArray f17493c;

    /* renamed from: d */
    private final SparseBooleanArray f17494d;

    /* renamed from: e */
    private AbstractC4567c f17495e;

    /* renamed from: f */
    private AbstractC4567c f17496f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.upstream.n0.n$a */
    /* loaded from: classes.dex */
    public static final class C4565a implements AbstractC4567c {

        /* renamed from: a */
        private static final String[] f17497a = {"id", "key", "metadata"};

        /* renamed from: b */
        private final AbstractC1752b f17498b;

        /* renamed from: c */
        private final SparseArray<C4562m> f17499c = new SparseArray<>();

        /* renamed from: d */
        private String f17500d;

        /* renamed from: e */
        private String f17501e;

        public C4565a(AbstractC1752b abstractC1752b) {
            this.f17498b = abstractC1752b;
        }

        /* renamed from: i */
        private void m11114i(SQLiteDatabase sQLiteDatabase, C4562m c4562m) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C4564n.m11115u(c4562m.m11147d(), new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(c4562m.f17484a));
            contentValues.put("key", c4562m.f17485b);
            contentValues.put("metadata", byteArray);
            sQLiteDatabase.replaceOrThrow((String) C2445f.m17560e(this.f17501e), null, contentValues);
        }

        /* renamed from: j */
        private static void m11113j(AbstractC1752b abstractC1752b, String str) {
            try {
                String m11109n = m11109n(str);
                SQLiteDatabase m19888b = abstractC1752b.m19888b();
                m19888b.beginTransactionNonExclusive();
                C1753c.m19885c(m19888b, 1, str);
                m11111l(m19888b, m11109n);
                m19888b.setTransactionSuccessful();
                m19888b.endTransaction();
            } catch (SQLException e) {
                throw new C1751a(e);
            }
        }

        /* renamed from: k */
        private void m11112k(SQLiteDatabase sQLiteDatabase, int i) {
            sQLiteDatabase.delete((String) C2445f.m17560e(this.f17501e), "id = ?", new String[]{Integer.toString(i)});
        }

        /* renamed from: l */
        private static void m11111l(SQLiteDatabase sQLiteDatabase, String str) {
            String valueOf = String.valueOf(str);
            sQLiteDatabase.execSQL(valueOf.length() != 0 ? "DROP TABLE IF EXISTS ".concat(valueOf) : new String("DROP TABLE IF EXISTS "));
        }

        /* renamed from: m */
        private Cursor m11110m() {
            return this.f17498b.m19889a().query((String) C2445f.m17560e(this.f17501e), f17497a, null, null, null, null, null);
        }

        /* renamed from: n */
        private static String m11109n(String str) {
            String valueOf = String.valueOf(str);
            return valueOf.length() != 0 ? "ExoPlayerCacheIndex".concat(valueOf) : new String("ExoPlayerCacheIndex");
        }

        /* renamed from: o */
        private void m11108o(SQLiteDatabase sQLiteDatabase) {
            C1753c.m19884d(sQLiteDatabase, 1, (String) C2445f.m17560e(this.f17500d), 1);
            m11111l(sQLiteDatabase, (String) C2445f.m17560e(this.f17501e));
            String str = this.f17501e;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 88);
            sb.append("CREATE TABLE ");
            sb.append(str);
            sb.append(" ");
            sb.append("(id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
            sQLiteDatabase.execSQL(sb.toString());
        }

        @Override // com.google.android.exoplayer2.upstream.p323n0.C4564n.AbstractC4567c
        /* renamed from: a */
        public void mo11102a(C4562m c4562m, boolean z) {
            if (z) {
                this.f17499c.delete(c4562m.f17484a);
            } else {
                this.f17499c.put(c4562m.f17484a, null);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.p323n0.C4564n.AbstractC4567c
        /* renamed from: b */
        public void mo11101b(HashMap<String, C4562m> hashMap) {
            try {
                SQLiteDatabase m19888b = this.f17498b.m19888b();
                m19888b.beginTransactionNonExclusive();
                m11108o(m19888b);
                for (C4562m c4562m : hashMap.values()) {
                    m11114i(m19888b, c4562m);
                }
                m19888b.setTransactionSuccessful();
                this.f17499c.clear();
                m19888b.endTransaction();
            } catch (SQLException e) {
                throw new C1751a(e);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.p323n0.C4564n.AbstractC4567c
        /* renamed from: c */
        public void mo11100c(C4562m c4562m) {
            this.f17499c.put(c4562m.f17484a, c4562m);
        }

        @Override // com.google.android.exoplayer2.upstream.p323n0.C4564n.AbstractC4567c
        /* renamed from: d */
        public boolean mo11099d() {
            return C1753c.m19886b(this.f17498b.m19889a(), 1, (String) C2445f.m17560e(this.f17500d)) != -1;
        }

        @Override // com.google.android.exoplayer2.upstream.p323n0.C4564n.AbstractC4567c
        /* renamed from: e */
        public void mo11098e(HashMap<String, C4562m> hashMap) {
            if (this.f17499c.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase m19888b = this.f17498b.m19888b();
                m19888b.beginTransactionNonExclusive();
                for (int i = 0; i < this.f17499c.size(); i++) {
                    C4562m valueAt = this.f17499c.valueAt(i);
                    if (valueAt == null) {
                        m11112k(m19888b, this.f17499c.keyAt(i));
                    } else {
                        m11114i(m19888b, valueAt);
                    }
                }
                m19888b.setTransactionSuccessful();
                this.f17499c.clear();
                m19888b.endTransaction();
            } catch (SQLException e) {
                throw new C1751a(e);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.p323n0.C4564n.AbstractC4567c
        /* renamed from: f */
        public void mo11097f(long j) {
            String hexString = Long.toHexString(j);
            this.f17500d = hexString;
            this.f17501e = m11109n(hexString);
        }

        @Override // com.google.android.exoplayer2.upstream.p323n0.C4564n.AbstractC4567c
        /* renamed from: g */
        public void mo11096g(HashMap<String, C4562m> hashMap, SparseArray<String> sparseArray) {
            C2445f.m17559f(this.f17499c.size() == 0);
            try {
                if (C1753c.m19886b(this.f17498b.m19889a(), 1, (String) C2445f.m17560e(this.f17500d)) != 1) {
                    SQLiteDatabase m19888b = this.f17498b.m19888b();
                    m19888b.beginTransactionNonExclusive();
                    m11108o(m19888b);
                    m19888b.setTransactionSuccessful();
                    m19888b.endTransaction();
                }
                Cursor m11110m = m11110m();
                while (m11110m.moveToNext()) {
                    C4562m c4562m = new C4562m(m11110m.getInt(0), m11110m.getString(1), C4564n.m11118r(new DataInputStream(new ByteArrayInputStream(m11110m.getBlob(2)))));
                    hashMap.put(c4562m.f17485b, c4562m);
                    sparseArray.put(c4562m.f17484a, c4562m.f17485b);
                }
                m11110m.close();
            } catch (SQLiteException e) {
                hashMap.clear();
                sparseArray.clear();
                throw new C1751a(e);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.p323n0.C4564n.AbstractC4567c
        /* renamed from: h */
        public void mo11095h() {
            m11113j(this.f17498b, (String) C2445f.m17560e(this.f17500d));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.upstream.n0.n$b */
    /* loaded from: classes.dex */
    public static class C4566b implements AbstractC4567c {

        /* renamed from: a */
        private final boolean f17502a;

        /* renamed from: b */
        private final Cipher f17503b;

        /* renamed from: c */
        private final SecretKeySpec f17504c;

        /* renamed from: d */
        private final SecureRandom f17505d;

        /* renamed from: e */
        private final C2447g f17506e;

        /* renamed from: f */
        private boolean f17507f;

        /* renamed from: g */
        private C2446f0 f17508g;

        public C4566b(File file, byte[] bArr, boolean z) {
            Cipher cipher;
            SecretKeySpec secretKeySpec;
            boolean z2 = false;
            C2445f.m17559f(bArr != null || !z);
            SecureRandom secureRandom = null;
            if (bArr != null) {
                C2445f.m17564a(bArr.length == 16 ? true : z2);
                try {
                    cipher = C4564n.m11127i();
                    secretKeySpec = new SecretKeySpec(bArr, "AES");
                } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                    throw new IllegalStateException(e);
                }
            } else {
                C2445f.m17564a(!z);
                cipher = null;
                secretKeySpec = null;
            }
            this.f17502a = z;
            this.f17503b = cipher;
            this.f17504c = secretKeySpec;
            this.f17505d = z ? new SecureRandom() : secureRandom;
            this.f17506e = new C2447g(file);
        }

        /* renamed from: i */
        private int m11107i(C4562m c4562m, int i) {
            int hashCode = (c4562m.f17484a * 31) + c4562m.f17485b.hashCode();
            if (i < 2) {
                long m11094a = C4568o.m11094a(c4562m.m11147d());
                return (hashCode * 31) + ((int) (m11094a ^ (m11094a >>> 32)));
            }
            return (hashCode * 31) + c4562m.m11147d().hashCode();
        }

        /* renamed from: j */
        private C4562m m11106j(int i, DataInputStream dataInputStream) {
            C4571r m11118r;
            int readInt = dataInputStream.readInt();
            String readUTF = dataInputStream.readUTF();
            if (i < 2) {
                long readLong = dataInputStream.readLong();
                C4570q c4570q = new C4570q();
                C4570q.m11086g(c4570q, readLong);
                m11118r = C4571r.f17511a.m11080e(c4570q);
            } else {
                m11118r = C4564n.m11118r(dataInputStream);
            }
            return new C4562m(readInt, readUTF, m11118r);
        }

        /* renamed from: k */
        private boolean m11105k(HashMap<String, C4562m> hashMap, SparseArray<String> sparseArray) {
            BufferedInputStream bufferedInputStream;
            DataInputStream dataInputStream;
            if (!this.f17506e.m17552c()) {
                return true;
            }
            DataInputStream dataInputStream2 = null;
            try {
                bufferedInputStream = new BufferedInputStream(this.f17506e.m17551d());
                dataInputStream = new DataInputStream(bufferedInputStream);
            } catch (IOException unused) {
            } catch (Throwable th) {
                th = th;
            }
            try {
                int readInt = dataInputStream.readInt();
                if (readInt >= 0 && readInt <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        if (this.f17503b == null) {
                            C2476p0.m17377n(dataInputStream);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream.readFully(bArr);
                        try {
                            this.f17503b.init(2, (Key) C2476p0.m17387i(this.f17504c), new IvParameterSpec(bArr));
                            dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f17503b));
                        } catch (InvalidAlgorithmParameterException e) {
                            e = e;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        }
                    } else if (this.f17502a) {
                        this.f17507f = true;
                    }
                    int readInt2 = dataInputStream.readInt();
                    int i = 0;
                    for (int i2 = 0; i2 < readInt2; i2++) {
                        C4562m m11106j = m11106j(readInt, dataInputStream);
                        hashMap.put(m11106j.f17485b, m11106j);
                        sparseArray.put(m11106j.f17484a, m11106j.f17485b);
                        i += m11107i(m11106j, readInt);
                    }
                    int readInt3 = dataInputStream.readInt();
                    boolean z = dataInputStream.read() == -1;
                    if (readInt3 != i || !z) {
                        C2476p0.m17377n(dataInputStream);
                        return false;
                    }
                    C2476p0.m17377n(dataInputStream);
                    return true;
                }
                C2476p0.m17377n(dataInputStream);
                return false;
            } catch (IOException unused2) {
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    C2476p0.m17377n(dataInputStream2);
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    C2476p0.m17377n(dataInputStream2);
                }
                throw th;
            }
        }

        /* renamed from: l */
        private void m11104l(C4562m c4562m, DataOutputStream dataOutputStream) {
            dataOutputStream.writeInt(c4562m.f17484a);
            dataOutputStream.writeUTF(c4562m.f17485b);
            C4564n.m11115u(c4562m.m11147d(), dataOutputStream);
        }

        /* renamed from: m */
        private void m11103m(HashMap<String, C4562m> hashMap) {
            DataOutputStream dataOutputStream = null;
            try {
                OutputStream m17549f = this.f17506e.m17549f();
                C2446f0 c2446f0 = this.f17508g;
                if (c2446f0 == null) {
                    this.f17508g = new C2446f0(m17549f);
                } else {
                    c2446f0.m17555b(m17549f);
                }
                C2446f0 c2446f02 = this.f17508g;
                DataOutputStream dataOutputStream2 = new DataOutputStream(c2446f02);
                try {
                    dataOutputStream2.writeInt(2);
                    int i = 0;
                    dataOutputStream2.writeInt(this.f17502a ? 1 : 0);
                    if (this.f17502a) {
                        byte[] bArr = new byte[16];
                        ((SecureRandom) C2476p0.m17387i(this.f17505d)).nextBytes(bArr);
                        dataOutputStream2.write(bArr);
                        try {
                            ((Cipher) C2476p0.m17387i(this.f17503b)).init(1, (Key) C2476p0.m17387i(this.f17504c), new IvParameterSpec(bArr));
                            dataOutputStream2.flush();
                            dataOutputStream2 = new DataOutputStream(new CipherOutputStream(c2446f02, this.f17503b));
                        } catch (InvalidAlgorithmParameterException e) {
                            e = e;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        }
                    }
                    dataOutputStream2.writeInt(hashMap.size());
                    for (C4562m c4562m : hashMap.values()) {
                        m11104l(c4562m, dataOutputStream2);
                        i += m11107i(c4562m, 2);
                    }
                    dataOutputStream2.writeInt(i);
                    this.f17506e.m17553b(dataOutputStream2);
                    C2476p0.m17377n(null);
                } catch (Throwable th) {
                    th = th;
                    dataOutputStream = dataOutputStream2;
                    C2476p0.m17377n(dataOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // com.google.android.exoplayer2.upstream.p323n0.C4564n.AbstractC4567c
        /* renamed from: a */
        public void mo11102a(C4562m c4562m, boolean z) {
            this.f17507f = true;
        }

        @Override // com.google.android.exoplayer2.upstream.p323n0.C4564n.AbstractC4567c
        /* renamed from: b */
        public void mo11101b(HashMap<String, C4562m> hashMap) {
            m11103m(hashMap);
            this.f17507f = false;
        }

        @Override // com.google.android.exoplayer2.upstream.p323n0.C4564n.AbstractC4567c
        /* renamed from: c */
        public void mo11100c(C4562m c4562m) {
            this.f17507f = true;
        }

        @Override // com.google.android.exoplayer2.upstream.p323n0.C4564n.AbstractC4567c
        /* renamed from: d */
        public boolean mo11099d() {
            return this.f17506e.m17552c();
        }

        @Override // com.google.android.exoplayer2.upstream.p323n0.C4564n.AbstractC4567c
        /* renamed from: e */
        public void mo11098e(HashMap<String, C4562m> hashMap) {
            if (!this.f17507f) {
                return;
            }
            mo11101b(hashMap);
        }

        @Override // com.google.android.exoplayer2.upstream.p323n0.C4564n.AbstractC4567c
        /* renamed from: f */
        public void mo11097f(long j) {
        }

        @Override // com.google.android.exoplayer2.upstream.p323n0.C4564n.AbstractC4567c
        /* renamed from: g */
        public void mo11096g(HashMap<String, C4562m> hashMap, SparseArray<String> sparseArray) {
            C2445f.m17559f(!this.f17507f);
            if (!m11105k(hashMap, sparseArray)) {
                hashMap.clear();
                sparseArray.clear();
                this.f17506e.m17554a();
            }
        }

        @Override // com.google.android.exoplayer2.upstream.p323n0.C4564n.AbstractC4567c
        /* renamed from: h */
        public void mo11095h() {
            this.f17506e.m17554a();
        }
    }

    /* renamed from: com.google.android.exoplayer2.upstream.n0.n$c */
    /* loaded from: classes.dex */
    public interface AbstractC4567c {
        /* renamed from: a */
        void mo11102a(C4562m c4562m, boolean z);

        /* renamed from: b */
        void mo11101b(HashMap<String, C4562m> hashMap);

        /* renamed from: c */
        void mo11100c(C4562m c4562m);

        /* renamed from: d */
        boolean mo11099d();

        /* renamed from: e */
        void mo11098e(HashMap<String, C4562m> hashMap);

        /* renamed from: f */
        void mo11097f(long j);

        /* renamed from: g */
        void mo11096g(HashMap<String, C4562m> hashMap, SparseArray<String> sparseArray);

        /* renamed from: h */
        void mo11095h();
    }

    public C4564n(AbstractC1752b abstractC1752b, File file, byte[] bArr, boolean z, boolean z2) {
        C2445f.m17559f((abstractC1752b == null && file == null) ? false : true);
        this.f17491a = new HashMap<>();
        this.f17492b = new SparseArray<>();
        this.f17493c = new SparseBooleanArray();
        this.f17494d = new SparseBooleanArray();
        C4566b c4566b = null;
        C4565a c4565a = abstractC1752b != null ? new C4565a(abstractC1752b) : null;
        c4566b = file != null ? new C4566b(new File(file, "cached_content_index.exi"), bArr, z) : c4566b;
        if (c4565a == null || (c4566b != null && z2)) {
            this.f17495e = (AbstractC4567c) C2476p0.m17387i(c4566b);
            this.f17496f = c4565a;
            return;
        }
        this.f17495e = c4565a;
        this.f17496f = c4566b;
    }

    /* renamed from: d */
    private C4562m m11132d(String str) {
        int m11123m = m11123m(this.f17492b);
        C4562m c4562m = new C4562m(m11123m, str);
        this.f17491a.put(str, c4562m);
        this.f17492b.put(m11123m, str);
        this.f17494d.put(m11123m, true);
        this.f17495e.mo11100c(c4562m);
        return c4562m;
    }

    @SuppressLint({"GetInstance"})
    /* renamed from: i */
    public static Cipher m11127i() {
        if (C2476p0.f10472a == 18) {
            try {
                return Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    /* renamed from: m */
    static int m11123m(SparseArray<String> sparseArray) {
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
    public static boolean m11120p(String str) {
        return str.startsWith("cached_content_index.exi");
    }

    /* renamed from: r */
    public static C4571r m11118r(DataInputStream dataInputStream) {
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
            byte[] bArr = C2476p0.f10477f;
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
        return new C4571r(hashMap);
    }

    /* renamed from: u */
    public static void m11115u(C4571r c4571r, DataOutputStream dataOutputStream) {
        Set<Map.Entry<String, byte[]>> m11079f = c4571r.m11079f();
        dataOutputStream.writeInt(m11079f.size());
        for (Map.Entry<String, byte[]> entry : m11079f) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    /* renamed from: e */
    public void m11131e(String str, C4570q c4570q) {
        C4562m m11122n = m11122n(str);
        if (m11122n.m11149b(c4570q)) {
            this.f17495e.mo11100c(m11122n);
        }
    }

    /* renamed from: f */
    public int m11130f(String str) {
        return m11122n(str).f17484a;
    }

    /* renamed from: g */
    public C4562m m11129g(String str) {
        return this.f17491a.get(str);
    }

    /* renamed from: h */
    public Collection<C4562m> m11128h() {
        return Collections.unmodifiableCollection(this.f17491a.values());
    }

    /* renamed from: j */
    public AbstractC4569p m11126j(String str) {
        C4562m m11129g = m11129g(str);
        return m11129g != null ? m11129g.m11147d() : C4571r.f17511a;
    }

    /* renamed from: k */
    public String m11125k(int i) {
        return this.f17492b.get(i);
    }

    /* renamed from: l */
    public Set<String> m11124l() {
        return this.f17491a.keySet();
    }

    /* renamed from: n */
    public C4562m m11122n(String str) {
        C4562m c4562m = this.f17491a.get(str);
        return c4562m == null ? m11132d(str) : c4562m;
    }

    /* renamed from: o */
    public void m11121o(long j) {
        AbstractC4567c abstractC4567c;
        this.f17495e.mo11097f(j);
        AbstractC4567c abstractC4567c2 = this.f17496f;
        if (abstractC4567c2 != null) {
            abstractC4567c2.mo11097f(j);
        }
        if (this.f17495e.mo11099d() || (abstractC4567c = this.f17496f) == null || !abstractC4567c.mo11099d()) {
            this.f17495e.mo11096g(this.f17491a, this.f17492b);
        } else {
            this.f17496f.mo11096g(this.f17491a, this.f17492b);
            this.f17495e.mo11101b(this.f17491a);
        }
        AbstractC4567c abstractC4567c3 = this.f17496f;
        if (abstractC4567c3 != null) {
            abstractC4567c3.mo11095h();
            this.f17496f = null;
        }
    }

    /* renamed from: q */
    public void m11119q(String str) {
        C4562m c4562m = this.f17491a.get(str);
        if (c4562m == null || !c4562m.m11144g() || !c4562m.m11142i()) {
            return;
        }
        this.f17491a.remove(str);
        int i = c4562m.f17484a;
        boolean z = this.f17494d.get(i);
        this.f17495e.mo11102a(c4562m, z);
        SparseArray<String> sparseArray = this.f17492b;
        if (z) {
            sparseArray.remove(i);
            this.f17494d.delete(i);
            return;
        }
        sparseArray.put(i, null);
        this.f17493c.put(i, true);
    }

    /* renamed from: s */
    public void m11117s() {
        Iterator it = AbstractC2750u.m16142k(this.f17491a.keySet()).iterator();
        while (it.hasNext()) {
            m11119q((String) it.next());
        }
    }

    /* renamed from: t */
    public void m11116t() {
        this.f17495e.mo11098e(this.f17491a);
        int size = this.f17493c.size();
        for (int i = 0; i < size; i++) {
            this.f17492b.remove(this.f17493c.keyAt(i));
        }
        this.f17493c.clear();
        this.f17494d.clear();
    }
}
