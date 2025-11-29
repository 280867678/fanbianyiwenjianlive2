package tencent.p743x6;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import tencent.p583s1.outline;
import tencent.p676v1.C5708a;
import tencent.p681v6.C5817h0;
import tencent.p772y4.DatabaseIOException;
import tencent.p772y4.DatabaseProvider;
import tencent.p774y6.AtomicFile;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ReusableBufferedOutputStream;

/* renamed from: tencent.x6.l */
/* loaded from: classes.dex */
public class CachedContentIndex {

    /* renamed from: a */
    public final HashMap<String, CachedContent> f25279a;

    /* renamed from: b */
    public final SparseArray<String> f25280b;

    /* renamed from: c */
    public final SparseBooleanArray f25281c;

    /* renamed from: d */
    public final SparseBooleanArray f25282d;

    /* renamed from: e */
    public AbstractC6744c f25283e;

    /* renamed from: f */
    public AbstractC6744c f25284f;

    /* compiled from: CachedContentIndex.java */
    /* renamed from: tencent.x6.l$a */
    /* loaded from: classes.dex */
    public static final class C6742a implements AbstractC6744c {

        /* renamed from: e */
        public static final String[] f25285e = {"id", "key", "metadata"};

        /* renamed from: a */
        public final DatabaseProvider f25286a;

        /* renamed from: b */
        public final SparseArray<CachedContent> f25287b = new SparseArray<>();

        /* renamed from: c */
        public String f25288c;

        /* renamed from: d */
        public String f25289d;

        public C6742a(DatabaseProvider bVar) {
            this.f25286a = bVar;
        }

        /* renamed from: j */
        public static void m1321j(SQLiteDatabase sQLiteDatabase, String str) {
            String valueOf = String.valueOf(str);
            sQLiteDatabase.execSQL(valueOf.length() != 0 ? "DROP TABLE IF EXISTS ".concat(valueOf) : new String("DROP TABLE IF EXISTS "));
        }

        /* renamed from: k */
        public static String m1320k(String str) {
            String valueOf = String.valueOf(str);
            return valueOf.length() != 0 ? "ExoPlayerCacheIndex".concat(valueOf) : new String("ExoPlayerCacheIndex");
        }

        @Override // tencent.p743x6.CachedContentIndex.AbstractC6744c
        /* renamed from: a */
        public void mo1316a(CachedContent kVar, boolean z) {
            if (z) {
                this.f25287b.delete(kVar.f25272a);
            } else {
                this.f25287b.put(kVar.f25272a, null);
            }
        }

        @Override // tencent.p743x6.CachedContentIndex.AbstractC6744c
        /* renamed from: b */
        public boolean mo1315b() {
            SQLiteDatabase readableDatabase = this.f25286a.getReadableDatabase();
            String str = this.f25288c;
            Objects.requireNonNull(str);
            return C5708a.m2904b0(readableDatabase, 1, str) != -1;
        }

        @Override // tencent.p743x6.CachedContentIndex.AbstractC6744c
        /* renamed from: c */
        public void mo1314c(HashMap<String, CachedContent> hashMap) {
            if (this.f25287b.size() != 0) {
                try {
                    SQLiteDatabase writableDatabase = this.f25286a.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    for (int i = 0; i < this.f25287b.size(); i++) {
                        CachedContent valueAt = this.f25287b.valueAt(i);
                        if (valueAt == null) {
                            int keyAt = this.f25287b.keyAt(i);
                            String str = this.f25289d;
                            Objects.requireNonNull(str);
                            writableDatabase.delete(str, "id = ?", new String[]{Integer.toString(keyAt)});
                        } else {
                            m1322i(writableDatabase, valueAt);
                        }
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.f25287b.clear();
                    writableDatabase.endTransaction();
                } catch (SQLException e) {
                    throw new DatabaseIOException(e);
                }
            }
        }

        @Override // tencent.p743x6.CachedContentIndex.AbstractC6744c
        /* renamed from: d */
        public void mo1313d(HashMap<String, CachedContent> hashMap) {
            try {
                SQLiteDatabase writableDatabase = this.f25286a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                m1319l(writableDatabase);
                for (CachedContent kVar : hashMap.values()) {
                    m1322i(writableDatabase, kVar);
                }
                writableDatabase.setTransactionSuccessful();
                this.f25287b.clear();
                writableDatabase.endTransaction();
            } catch (SQLException e) {
                throw new DatabaseIOException(e);
            }
        }

        @Override // tencent.p743x6.CachedContentIndex.AbstractC6744c
        /* renamed from: e */
        public void mo1312e(long j) {
            String hexString = Long.toHexString(j);
            this.f25288c = hexString;
            this.f25289d = m1320k(hexString);
        }

        @Override // tencent.p743x6.CachedContentIndex.AbstractC6744c
        /* renamed from: f */
        public void mo1311f(CachedContent kVar) {
            this.f25287b.put(kVar.f25272a, kVar);
        }

        @Override // tencent.p743x6.CachedContentIndex.AbstractC6744c
        /* renamed from: g */
        public void mo1310g(HashMap<String, CachedContent> hashMap, SparseArray<String> sparseArray) {
            C5817h0.m2426r(this.f25287b.size() == 0);
            try {
                SQLiteDatabase readableDatabase = this.f25286a.getReadableDatabase();
                String str = this.f25288c;
                Objects.requireNonNull(str);
                if (C5708a.m2904b0(readableDatabase, 1, str) != 1) {
                    SQLiteDatabase writableDatabase = this.f25286a.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    m1319l(writableDatabase);
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                }
                SQLiteDatabase readableDatabase2 = this.f25286a.getReadableDatabase();
                String str2 = this.f25289d;
                Objects.requireNonNull(str2);
                Cursor query = readableDatabase2.query(str2, f25285e, null, null, null, null, null);
                while (query.moveToNext()) {
                    int i = query.getInt(0);
                    String string = query.getString(1);
                    CachedContent kVar = new CachedContent(i, string, CachedContentIndex.m1329a(new DataInputStream(new ByteArrayInputStream(query.getBlob(2)))));
                    hashMap.put(string, kVar);
                    sparseArray.put(kVar.f25272a, kVar.f25273b);
                }
                query.close();
            } catch (SQLiteException e) {
                hashMap.clear();
                sparseArray.clear();
                throw new DatabaseIOException(e);
            }
        }

        @Override // tencent.p743x6.CachedContentIndex.AbstractC6744c
        /* renamed from: h */
        public void mo1309h() {
            DatabaseProvider bVar = this.f25286a;
            String str = this.f25288c;
            Objects.requireNonNull(str);
            try {
                String k = m1320k(str);
                SQLiteDatabase writableDatabase = bVar.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    if (C6958m0.m632U(writableDatabase, "ExoPlayerVersions")) {
                        writableDatabase.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", new String[]{Integer.toString(1), str});
                    }
                    m1321j(writableDatabase, k);
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (SQLException e) {
                    throw new DatabaseIOException(e);
                }
            } catch (SQLException e2) {
                throw new DatabaseIOException(e2);
            }
        }

        /* renamed from: i */
        public final void m1322i(SQLiteDatabase sQLiteDatabase, CachedContent kVar) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            CachedContentIndex.m1328b(kVar.f25276e, new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(kVar.f25272a));
            contentValues.put("key", kVar.f25273b);
            contentValues.put("metadata", byteArray);
            String str = this.f25289d;
            Objects.requireNonNull(str);
            sQLiteDatabase.replaceOrThrow(str, null, contentValues);
        }

        /* renamed from: l */
        public final void m1319l(SQLiteDatabase sQLiteDatabase) {
            String str = this.f25288c;
            Objects.requireNonNull(str);
            C5708a.m2856z0(sQLiteDatabase, 1, str, 1);
            String str2 = this.f25289d;
            Objects.requireNonNull(str2);
            m1321j(sQLiteDatabase, str2);
            String str3 = this.f25289d;
            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 88);
            sb.append("CREATE TABLE ");
            sb.append(str3);
            sb.append(" ");
            sb.append("(id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
            sQLiteDatabase.execSQL(sb.toString());
        }
    }

    /* compiled from: CachedContentIndex.java */
    /* renamed from: tencent.x6.l$b */
    /* loaded from: classes.dex */
    public static class C6743b implements AbstractC6744c {

        /* renamed from: a */
        public final boolean f25290a;

        /* renamed from: b */
        public final Cipher f25291b;

        /* renamed from: c */
        public final SecretKeySpec f25292c;

        /* renamed from: d */
        public final SecureRandom f25293d;

        /* renamed from: e */
        public final AtomicFile f25294e;

        /* renamed from: f */
        public boolean f25295f;

        /* renamed from: g */
        public ReusableBufferedOutputStream f25296g;

        public C6743b(File file, byte[] bArr, boolean z) {
            SecretKeySpec secretKeySpec;
            Cipher cipher;
            boolean z2 = true;
            C5817h0.m2426r(bArr != null || !z);
            SecureRandom secureRandom = null;
            if (bArr != null) {
                C5817h0.m2460f(bArr.length != 16 ? false : z2);
                try {
                    if (C6958m0.f26345a == 18) {
                        try {
                            cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
                        } catch (Throwable unused) {
                        }
                        secretKeySpec = new SecretKeySpec(bArr, "AES");
                    }
                    cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
                    secretKeySpec = new SecretKeySpec(bArr, "AES");
                } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                    throw new IllegalStateException(e);
                }
            } else {
                C5817h0.m2460f(!z);
                cipher = null;
                secretKeySpec = null;
            }
            this.f25290a = z;
            this.f25291b = cipher;
            this.f25292c = secretKeySpec;
            this.f25293d = z ? new SecureRandom() : secureRandom;
            this.f25294e = new AtomicFile(file);
        }

        @Override // tencent.p743x6.CachedContentIndex.AbstractC6744c
        /* renamed from: a */
        public void mo1316a(CachedContent kVar, boolean z) {
            this.f25295f = true;
        }

        @Override // tencent.p743x6.CachedContentIndex.AbstractC6744c
        /* renamed from: b */
        public boolean mo1315b() {
            return this.f25294e.m690a();
        }

        @Override // tencent.p743x6.CachedContentIndex.AbstractC6744c
        /* renamed from: c */
        public void mo1314c(HashMap<String, CachedContent> hashMap) {
            if (this.f25295f) {
                mo1313d(hashMap);
            }
        }

        @Override // tencent.p743x6.CachedContentIndex.AbstractC6744c
        /* renamed from: d */
        public void mo1313d(HashMap<String, CachedContent> hashMap) {
            Throwable th;
            Throwable e;
            DataOutputStream dataOutputStream = null;
            try {
                OutputStream c = this.f25294e.m688c();
                ReusableBufferedOutputStream e0Var = this.f25296g;
                if (e0Var == null) {
                    this.f25296g = new ReusableBufferedOutputStream(c);
                } else {
                    e0Var.m693b(c);
                }
                ReusableBufferedOutputStream e0Var2 = this.f25296g;
                DataOutputStream dataOutputStream2 = new DataOutputStream(e0Var2);
                try {
                    dataOutputStream2.writeInt(2);
                    dataOutputStream2.writeInt(this.f25290a ? 1 : 0);
                    if (this.f25290a) {
                        byte[] bArr = new byte[16];
                        SecureRandom secureRandom = this.f25293d;
                        int i = C6958m0.f26345a;
                        secureRandom.nextBytes(bArr);
                        dataOutputStream2.write(bArr);
                        try {
                            this.f25291b.init(1, this.f25292c, new IvParameterSpec(bArr));
                            dataOutputStream2.flush();
                            dataOutputStream2 = new DataOutputStream(new CipherOutputStream(e0Var2, this.f25291b));
                        } catch (InvalidAlgorithmParameterException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e3) {
                            e = e3;
                            throw new IllegalStateException(e);
                        }
                    }
                    dataOutputStream2.writeInt(hashMap.size());
                    int i2 = 0;
                    for (CachedContent kVar : hashMap.values()) {
                        dataOutputStream2.writeInt(kVar.f25272a);
                        dataOutputStream2.writeUTF(kVar.f25273b);
                        CachedContentIndex.m1328b(kVar.f25276e, dataOutputStream2);
                        i2 += m1318i(kVar, 2);
                    }
                    dataOutputStream2.writeInt(i2);
                    AtomicFile gVar = this.f25294e;
                    Objects.requireNonNull(gVar);
                    dataOutputStream2.close();
                    gVar.f26308b.delete();
                    int i3 = C6958m0.f26345a;
                    this.f25295f = false;
                } catch (Throwable th2) {
                    th = th2;
                    dataOutputStream = dataOutputStream2;
                    int i4 = C6958m0.f26345a;
                    if (dataOutputStream != null) {
                        try {
                            dataOutputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        @Override // tencent.p743x6.CachedContentIndex.AbstractC6744c
        /* renamed from: e */
        public void mo1312e(long j) {
        }

        @Override // tencent.p743x6.CachedContentIndex.AbstractC6744c
        /* renamed from: f */
        public void mo1311f(CachedContent kVar) {
            this.f25295f = true;
        }

        /* JADX WARN: Removed duplicated region for block: B:54:0x00c4  */
        /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
        @Override // tencent.p743x6.CachedContentIndex.AbstractC6744c
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo1310g(java.util.HashMap<java.lang.String, tencent.p743x6.CachedContent> r11, android.util.SparseArray<java.lang.String> r12) {
            /*
                Method dump skipped, instructions count: 215
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p743x6.CachedContentIndex.C6743b.mo1310g(java.util.HashMap, android.util.SparseArray):void");
        }

        @Override // tencent.p743x6.CachedContentIndex.AbstractC6744c
        /* renamed from: h */
        public void mo1309h() {
            AtomicFile gVar = this.f25294e;
            gVar.f26307a.delete();
            gVar.f26308b.delete();
        }

        /* renamed from: i */
        public final int m1318i(CachedContent kVar, int i) {
            int i2;
            int i3;
            int hashCode = kVar.f25273b.hashCode() + (kVar.f25272a * 31);
            if (i < 2) {
                long a = ContentMetadata.m1308a(kVar.f25276e);
                i3 = hashCode * 31;
                i2 = (int) (a ^ (a >>> 32));
            } else {
                i3 = hashCode * 31;
                i2 = kVar.f25276e.hashCode();
            }
            return i3 + i2;
        }

        /* renamed from: j */
        public final CachedContent m1317j(int i, DataInputStream dataInputStream) {
            DefaultContentMetadata oVar;
            int readInt = dataInputStream.readInt();
            String readUTF = dataInputStream.readUTF();
            if (i < 2) {
                long readLong = dataInputStream.readLong();
                ContentMetadataMutations nVar = new ContentMetadataMutations();
                ContentMetadataMutations.m1307a(nVar, readLong);
                oVar = DefaultContentMetadata.f25299c.m1306b(nVar);
            } else {
                oVar = CachedContentIndex.m1329a(dataInputStream);
            }
            return new CachedContent(readInt, readUTF, oVar);
        }
    }

    /* compiled from: CachedContentIndex.java */
    /* renamed from: tencent.x6.l$c */
    /* loaded from: classes.dex */
    public interface AbstractC6744c {
        /* renamed from: a */
        void mo1316a(CachedContent kVar, boolean z);

        /* renamed from: b */
        boolean mo1315b();

        /* renamed from: c */
        void mo1314c(HashMap<String, CachedContent> hashMap);

        /* renamed from: d */
        void mo1313d(HashMap<String, CachedContent> hashMap);

        /* renamed from: e */
        void mo1312e(long j);

        /* renamed from: f */
        void mo1311f(CachedContent kVar);

        /* renamed from: g */
        void mo1310g(HashMap<String, CachedContent> hashMap, SparseArray<String> sparseArray);

        /* renamed from: h */
        void mo1309h();
    }

    public CachedContentIndex(DatabaseProvider bVar, File file, byte[] bArr, boolean z, boolean z2) {
        C5817h0.m2426r((bVar == null && file == null) ? false : true);
        this.f25279a = new HashMap<>();
        this.f25280b = new SparseArray<>();
        this.f25281c = new SparseBooleanArray();
        this.f25282d = new SparseBooleanArray();
        C6743b bVar2 = null;
        C6742a aVar = bVar != null ? new C6742a(bVar) : null;
        bVar2 = file != null ? new C6743b(new File(file, "cached_content_index.exi"), bArr, z) : bVar2;
        if (aVar == null || (bVar2 != null && z2)) {
            int i = C6958m0.f26345a;
            this.f25283e = bVar2;
            this.f25284f = aVar;
            return;
        }
        this.f25283e = aVar;
        this.f25284f = bVar2;
    }

    /* renamed from: a */
    public static DefaultContentMetadata m1329a(DataInputStream dataInputStream) {
        int readInt = dataInputStream.readInt();
        HashMap hashMap = new HashMap();
        for (int i = 0; i < readInt; i++) {
            String readUTF = dataInputStream.readUTF();
            int readInt2 = dataInputStream.readInt();
            if (readInt2 >= 0) {
                int min = Math.min(readInt2, 10485760);
                byte[] bArr = C6958m0.f26350f;
                int i2 = 0;
                while (i2 != readInt2) {
                    int i3 = i2 + min;
                    bArr = Arrays.copyOf(bArr, i3);
                    dataInputStream.readFully(bArr, i2, min);
                    min = Math.min(readInt2 - i3, 10485760);
                    i2 = i3;
                }
                hashMap.put(readUTF, bArr);
            } else {
                throw new IOException(outline.m3609p(31, "Invalid value size: ", readInt2));
            }
        }
        return new DefaultContentMetadata(hashMap);
    }

    /* renamed from: b */
    public static void m1328b(DefaultContentMetadata oVar, DataOutputStream dataOutputStream) {
        Set<Map.Entry<String, byte[]>> entrySet = oVar.f25301b.entrySet();
        dataOutputStream.writeInt(entrySet.size());
        for (Map.Entry<String, byte[]> entry : entrySet) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    /* renamed from: c */
    public CachedContent m1327c(String str) {
        return this.f25279a.get(str);
    }

    /* renamed from: d */
    public CachedContent m1326d(String str) {
        CachedContent kVar = this.f25279a.get(str);
        if (kVar != null) {
            return kVar;
        }
        SparseArray<String> sparseArray = this.f25280b;
        int size = sparseArray.size();
        int i = 0;
        int keyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (keyAt < 0) {
            while (i < size && i == sparseArray.keyAt(i)) {
                i++;
            }
            keyAt = i;
        }
        CachedContent kVar2 = new CachedContent(keyAt, str, DefaultContentMetadata.f25299c);
        this.f25279a.put(str, kVar2);
        this.f25280b.put(keyAt, str);
        this.f25282d.put(keyAt, true);
        this.f25283e.mo1311f(kVar2);
        return kVar2;
    }

    /* renamed from: e */
    public void m1325e(long j) {
        AbstractC6744c cVar;
        this.f25283e.mo1312e(j);
        AbstractC6744c cVar2 = this.f25284f;
        if (cVar2 != null) {
            cVar2.mo1312e(j);
        }
        if (this.f25283e.mo1315b() || (cVar = this.f25284f) == null || !cVar.mo1315b()) {
            this.f25283e.mo1310g(this.f25279a, this.f25280b);
        } else {
            this.f25284f.mo1310g(this.f25279a, this.f25280b);
            this.f25283e.mo1313d(this.f25279a);
        }
        AbstractC6744c cVar3 = this.f25284f;
        if (cVar3 != null) {
            cVar3.mo1309h();
            this.f25284f = null;
        }
    }

    /* renamed from: f */
    public void m1324f(String str) {
        CachedContent kVar = this.f25279a.get(str);
        if (kVar != null && kVar.f25274c.isEmpty() && kVar.f25275d.isEmpty()) {
            this.f25279a.remove(str);
            int i = kVar.f25272a;
            boolean z = this.f25282d.get(i);
            this.f25283e.mo1316a(kVar, z);
            if (z) {
                this.f25280b.remove(i);
                this.f25282d.delete(i);
                return;
            }
            this.f25280b.put(i, null);
            this.f25281c.put(i, true);
        }
    }

    /* renamed from: g */
    public void m1323g() {
        this.f25283e.mo1314c(this.f25279a);
        int size = this.f25281c.size();
        for (int i = 0; i < size; i++) {
            this.f25280b.remove(this.f25281c.keyAt(i));
        }
        this.f25281c.clear();
        this.f25282d.clear();
    }
}
