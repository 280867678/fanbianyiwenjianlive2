package com.google.android.exoplayer2.upstream.cache;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.database.DatabaseProvider;
import com.google.android.exoplayer2.database.VersionTable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.AtomicFile;
import com.google.android.exoplayer2.util.ReusableBufferedOutputStream;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableSet;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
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
import p013c.p017b.p018a.p019a.p054o.p055a.ContentMetadata;

/* loaded from: classes.dex */
public class CachedContentIndex {

    /* renamed from: a */
    public final HashMap<String, CachedContent> f19373a;

    /* renamed from: b */
    public final SparseArray<String> f19374b;

    /* renamed from: c */
    public final SparseBooleanArray f19375c;

    /* renamed from: d */
    public final SparseBooleanArray f19376d;

    /* renamed from: e */
    public Storage f19377e;
    @Nullable

    /* renamed from: f */
    public Storage f19378f;

    /* loaded from: classes.dex */
    private static final class DatabaseStorage implements Storage {

        /* renamed from: a */
        public static final String[] f19379a = {VUserManagerService.ATTR_ID, "key", "metadata"};

        /* renamed from: b */
        public final DatabaseProvider f19380b;

        /* renamed from: c */
        public final SparseArray<CachedContent> f19381c = new SparseArray<>();

        /* renamed from: d */
        public String f19382d;

        /* renamed from: e */
        public String f19383e;

        public DatabaseStorage(DatabaseProvider databaseProvider) {
            this.f19380b = databaseProvider;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* renamed from: a */
        public void mo25801a(long j) {
            this.f19382d = Long.toHexString(j);
            this.f19383e = m25809a(this.f19382d);
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* renamed from: b */
        public void mo25796b() throws DatabaseIOException {
            DatabaseProvider databaseProvider = this.f19380b;
            String str = this.f19382d;
            Assertions.m25717a(str);
            m25810a(databaseProvider, str);
        }

        /* renamed from: c */
        public final Cursor m25808c() {
            SQLiteDatabase readableDatabase = this.f19380b.getReadableDatabase();
            String str = this.f19383e;
            Assertions.m25717a(str);
            return readableDatabase.query(str, f19379a, null, null, null, null, null);
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* renamed from: b */
        public void mo25795b(HashMap<String, CachedContent> hashMap) throws IOException {
            try {
                SQLiteDatabase writableDatabase = this.f19380b.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                m25814a(writableDatabase);
                for (CachedContent cachedContent : hashMap.values()) {
                    m25812a(writableDatabase, cachedContent);
                }
                writableDatabase.setTransactionSuccessful();
                this.f19381c.clear();
                writableDatabase.endTransaction();
            } catch (SQLException e) {
                throw new DatabaseIOException(e);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* renamed from: a */
        public boolean mo25802a() throws DatabaseIOException {
            SQLiteDatabase readableDatabase = this.f19380b.getReadableDatabase();
            String str = this.f19382d;
            Assertions.m25717a(str);
            return VersionTable.m29602a(readableDatabase, 1, str) != -1;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* renamed from: a */
        public void mo25797a(HashMap<String, CachedContent> hashMap, SparseArray<String> sparseArray) throws IOException {
            Assertions.m25710b(this.f19381c.size() == 0);
            try {
                SQLiteDatabase readableDatabase = this.f19380b.getReadableDatabase();
                String str = this.f19382d;
                Assertions.m25717a(str);
                if (VersionTable.m29602a(readableDatabase, 1, str) != 1) {
                    SQLiteDatabase writableDatabase = this.f19380b.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    m25814a(writableDatabase);
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                }
                Cursor c = m25808c();
                while (c.moveToNext()) {
                    CachedContent cachedContent = new CachedContent(c.getInt(0), c.getString(1), CachedContentIndex.m25825b(new DataInputStream(new ByteArrayInputStream(c.getBlob(2)))));
                    hashMap.put(cachedContent.f19367b, cachedContent);
                    sparseArray.put(cachedContent.f19366a, cachedContent.f19367b);
                }
                if (c != null) {
                    c.close();
                }
            } catch (SQLiteException e) {
                hashMap.clear();
                sparseArray.clear();
                throw new DatabaseIOException(e);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* renamed from: a */
        public void mo25798a(HashMap<String, CachedContent> hashMap) throws IOException {
            if (this.f19381c.size() != 0) {
                try {
                    SQLiteDatabase writableDatabase = this.f19380b.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    for (int i = 0; i < this.f19381c.size(); i++) {
                        CachedContent valueAt = this.f19381c.valueAt(i);
                        if (valueAt == null) {
                            m25813a(writableDatabase, this.f19381c.keyAt(i));
                        } else {
                            m25812a(writableDatabase, valueAt);
                        }
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.f19381c.clear();
                    writableDatabase.endTransaction();
                } catch (SQLException e) {
                    throw new DatabaseIOException(e);
                }
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* renamed from: a */
        public void mo25800a(CachedContent cachedContent) {
            this.f19381c.put(cachedContent.f19366a, cachedContent);
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* renamed from: a */
        public void mo25799a(CachedContent cachedContent, boolean z) {
            if (z) {
                this.f19381c.delete(cachedContent.f19366a);
            } else {
                this.f19381c.put(cachedContent.f19366a, null);
            }
        }

        /* renamed from: a */
        public final void m25814a(SQLiteDatabase sQLiteDatabase) throws DatabaseIOException {
            String str = this.f19382d;
            Assertions.m25717a(str);
            VersionTable.m29601a(sQLiteDatabase, 1, str, 1);
            String str2 = this.f19383e;
            Assertions.m25717a(str2);
            m25811a(sQLiteDatabase, str2);
            String str3 = this.f19383e;
            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 88);
            sb.append("CREATE TABLE ");
            sb.append(str3);
            sb.append(" ");
            sb.append("(id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
            sQLiteDatabase.execSQL(sb.toString());
        }

        /* renamed from: a */
        public final void m25813a(SQLiteDatabase sQLiteDatabase, int i) {
            String str = this.f19383e;
            Assertions.m25717a(str);
            sQLiteDatabase.delete(str, "id = ?", new String[]{Integer.toString(i)});
        }

        /* renamed from: a */
        public final void m25812a(SQLiteDatabase sQLiteDatabase, CachedContent cachedContent) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            CachedContentIndex.m25826b(cachedContent.m25850a(), new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put(VUserManagerService.ATTR_ID, Integer.valueOf(cachedContent.f19366a));
            contentValues.put("key", cachedContent.f19367b);
            contentValues.put("metadata", byteArray);
            String str = this.f19383e;
            Assertions.m25717a(str);
            sQLiteDatabase.replaceOrThrow(str, null, contentValues);
        }

        /* renamed from: a */
        public static void m25810a(DatabaseProvider databaseProvider, String str) throws DatabaseIOException {
            try {
                String a = m25809a(str);
                SQLiteDatabase writableDatabase = databaseProvider.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                VersionTable.m29600b(writableDatabase, 1, str);
                m25811a(writableDatabase, a);
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            } catch (SQLException e) {
                throw new DatabaseIOException(e);
            }
        }

        /* renamed from: a */
        public static void m25811a(SQLiteDatabase sQLiteDatabase, String str) {
            String valueOf = String.valueOf(str);
            sQLiteDatabase.execSQL(valueOf.length() != 0 ? "DROP TABLE IF EXISTS ".concat(valueOf) : new String("DROP TABLE IF EXISTS "));
        }

        /* renamed from: a */
        public static String m25809a(String str) {
            String valueOf = String.valueOf(str);
            return valueOf.length() != 0 ? "ExoPlayerCacheIndex".concat(valueOf) : new String("ExoPlayerCacheIndex");
        }
    }

    /* loaded from: classes.dex */
    private static class LegacyStorage implements Storage {

        /* renamed from: a */
        public final boolean f19384a;
        @Nullable

        /* renamed from: b */
        public final Cipher f19385b;
        @Nullable

        /* renamed from: c */
        public final SecretKeySpec f19386c;
        @Nullable

        /* renamed from: d */
        public final SecureRandom f19387d;

        /* renamed from: e */
        public final AtomicFile f19388e;

        /* renamed from: f */
        public boolean f19389f;
        @Nullable

        /* renamed from: g */
        public ReusableBufferedOutputStream f19390g;

        public LegacyStorage(File file, @Nullable byte[] bArr, boolean z) {
            SecretKeySpec secretKeySpec;
            Cipher cipher;
            boolean z2 = false;
            Assertions.m25710b(bArr != null || !z);
            SecureRandom secureRandom = null;
            if (bArr != null) {
                Assertions.m25714a(bArr.length == 16 ? true : z2);
                try {
                    cipher = CachedContentIndex.m25823c();
                    secretKeySpec = new SecretKeySpec(bArr, "AES");
                } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                    throw new IllegalStateException(e);
                }
            } else {
                Assertions.m25714a(!z);
                cipher = null;
                secretKeySpec = null;
            }
            this.f19384a = z;
            this.f19385b = cipher;
            this.f19386c = secretKeySpec;
            this.f19387d = z ? new SecureRandom() : secureRandom;
            this.f19388e = new AtomicFile(file);
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* renamed from: a */
        public void mo25801a(long j) {
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* renamed from: a */
        public boolean mo25802a() {
            return this.f19388e.m25706b();
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* renamed from: b */
        public void mo25796b() {
            this.f19388e.m25708a();
        }

        /* renamed from: c */
        public final void m25803c(HashMap<String, CachedContent> hashMap) throws IOException {
            Throwable th;
            DataOutputStream dataOutputStream;
            Throwable e;
            try {
                OutputStream e2 = this.f19388e.m25703e();
                if (this.f19390g == null) {
                    this.f19390g = new ReusableBufferedOutputStream(e2);
                } else {
                    this.f19390g.m25459a(e2);
                }
                ReusableBufferedOutputStream reusableBufferedOutputStream = this.f19390g;
                dataOutputStream = new DataOutputStream(reusableBufferedOutputStream);
                try {
                    dataOutputStream.writeInt(2);
                    int i = 0;
                    dataOutputStream.writeInt(this.f19384a ? 1 : 0);
                    if (this.f19384a) {
                        byte[] bArr = new byte[16];
                        SecureRandom secureRandom = this.f19387d;
                        Util.m25335a(secureRandom);
                        secureRandom.nextBytes(bArr);
                        dataOutputStream.write(bArr);
                        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                        try {
                            Cipher cipher = this.f19385b;
                            Util.m25335a(cipher);
                            SecretKeySpec secretKeySpec = this.f19386c;
                            Util.m25335a(secretKeySpec);
                            cipher.init(1, secretKeySpec, ivParameterSpec);
                            dataOutputStream.flush();
                            dataOutputStream = new DataOutputStream(new CipherOutputStream(reusableBufferedOutputStream, this.f19385b));
                        } catch (InvalidAlgorithmParameterException e3) {
                            e = e3;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e4) {
                            e = e4;
                            throw new IllegalStateException(e);
                        }
                    }
                    dataOutputStream.writeInt(hashMap.size());
                    for (CachedContent cachedContent : hashMap.values()) {
                        m25805a(cachedContent, dataOutputStream);
                        i += m25806a(cachedContent, 2);
                    }
                    dataOutputStream.writeInt(i);
                    this.f19388e.m25707a(dataOutputStream);
                    Util.m25338a((Closeable) null);
                } catch (Throwable th2) {
                    th = th2;
                    Util.m25338a((Closeable) dataOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                dataOutputStream = null;
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* renamed from: a */
        public void mo25797a(HashMap<String, CachedContent> hashMap, SparseArray<String> sparseArray) {
            Assertions.m25710b(!this.f19389f);
            if (!m25804b(hashMap, sparseArray)) {
                hashMap.clear();
                sparseArray.clear();
                this.f19388e.m25708a();
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* renamed from: b */
        public void mo25795b(HashMap<String, CachedContent> hashMap) throws IOException {
            m25803c(hashMap);
            this.f19389f = false;
        }

        /* renamed from: b */
        public final boolean m25804b(HashMap<String, CachedContent> hashMap, SparseArray<String> sparseArray) {
            DataInputStream dataInputStream;
            Throwable th;
            BufferedInputStream bufferedInputStream;
            Throwable e;
            if (!this.f19388e.m25706b()) {
                return true;
            }
            try {
                bufferedInputStream = new BufferedInputStream(this.f19388e.m25705c());
                dataInputStream = new DataInputStream(bufferedInputStream);
            } catch (IOException unused) {
                dataInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream = null;
            }
            try {
                int readInt = dataInputStream.readInt();
                if (readInt >= 0 && readInt <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        if (this.f19385b == null) {
                            Util.m25338a((Closeable) dataInputStream);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream.readFully(bArr);
                        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                        try {
                            Cipher cipher = this.f19385b;
                            SecretKeySpec secretKeySpec = this.f19386c;
                            Util.m25335a(secretKeySpec);
                            cipher.init(2, secretKeySpec, ivParameterSpec);
                            dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f19385b));
                        } catch (InvalidAlgorithmParameterException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e3) {
                            e = e3;
                            throw new IllegalStateException(e);
                        }
                    } else if (this.f19384a) {
                        this.f19389f = true;
                    }
                    int readInt2 = dataInputStream.readInt();
                    int i = 0;
                    for (int i2 = 0; i2 < readInt2; i2++) {
                        CachedContent a = m25807a(readInt, dataInputStream);
                        hashMap.put(a.f19367b, a);
                        sparseArray.put(a.f19366a, a.f19367b);
                        i += m25806a(a, readInt);
                    }
                    int readInt3 = dataInputStream.readInt();
                    boolean z = dataInputStream.read() == -1;
                    if (readInt3 != i || !z) {
                        Util.m25338a((Closeable) dataInputStream);
                        return false;
                    }
                    Util.m25338a((Closeable) dataInputStream);
                    return true;
                }
                Util.m25338a((Closeable) dataInputStream);
                return false;
            } catch (IOException unused2) {
                if (dataInputStream != null) {
                    Util.m25338a((Closeable) dataInputStream);
                }
                return false;
            } catch (Throwable th3) {
                th = th3;
                if (dataInputStream != null) {
                    Util.m25338a((Closeable) dataInputStream);
                }
                throw th;
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* renamed from: a */
        public void mo25798a(HashMap<String, CachedContent> hashMap) throws IOException {
            if (this.f19389f) {
                mo25795b(hashMap);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* renamed from: a */
        public void mo25800a(CachedContent cachedContent) {
            this.f19389f = true;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.Storage
        /* renamed from: a */
        public void mo25799a(CachedContent cachedContent, boolean z) {
            this.f19389f = true;
        }

        /* renamed from: a */
        public final int m25806a(CachedContent cachedContent, int i) {
            int hashCode = (cachedContent.f19366a * 31) + cachedContent.f19367b.hashCode();
            if (i >= 2) {
                return (hashCode * 31) + cachedContent.m25850a().hashCode();
            }
            long a = ContentMetadata.m35932a(cachedContent.m25850a());
            return (hashCode * 31) + ((int) (a ^ (a >>> 32)));
        }

        /* renamed from: a */
        public final CachedContent m25807a(int i, DataInputStream dataInputStream) throws IOException {
            DefaultContentMetadata defaultContentMetadata;
            int readInt = dataInputStream.readInt();
            String readUTF = dataInputStream.readUTF();
            if (i < 2) {
                long readLong = dataInputStream.readLong();
                ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
                ContentMetadataMutations.m25790a(contentMetadataMutations, readLong);
                defaultContentMetadata = DefaultContentMetadata.f19398a.m25782a(contentMetadataMutations);
            } else {
                defaultContentMetadata = CachedContentIndex.m25825b(dataInputStream);
            }
            return new CachedContent(readInt, readUTF, defaultContentMetadata);
        }

        /* renamed from: a */
        public final void m25805a(CachedContent cachedContent, DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeInt(cachedContent.f19366a);
            dataOutputStream.writeUTF(cachedContent.f19367b);
            CachedContentIndex.m25826b(cachedContent.m25850a(), dataOutputStream);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface Storage {
        /* renamed from: a */
        void mo25801a(long j);

        /* renamed from: a */
        void mo25800a(CachedContent cachedContent);

        /* renamed from: a */
        void mo25799a(CachedContent cachedContent, boolean z);

        /* renamed from: a */
        void mo25798a(HashMap<String, CachedContent> hashMap) throws IOException;

        /* renamed from: a */
        void mo25797a(HashMap<String, CachedContent> hashMap, SparseArray<String> sparseArray) throws IOException;

        /* renamed from: a */
        boolean mo25802a() throws IOException;

        /* renamed from: b */
        void mo25796b() throws IOException;

        /* renamed from: b */
        void mo25795b(HashMap<String, CachedContent> hashMap) throws IOException;
    }

    public CachedContentIndex(@Nullable DatabaseProvider databaseProvider, @Nullable File file, @Nullable byte[] bArr, boolean z, boolean z2) {
        Assertions.m25710b((databaseProvider == null && file == null) ? false : true);
        this.f19373a = new HashMap<>();
        this.f19374b = new SparseArray<>();
        this.f19375c = new SparseBooleanArray();
        this.f19376d = new SparseBooleanArray();
        LegacyStorage legacyStorage = null;
        DatabaseStorage databaseStorage = databaseProvider != null ? new DatabaseStorage(databaseProvider) : null;
        legacyStorage = file != null ? new LegacyStorage(new File(file, "cached_content_index.exi"), bArr, z) : legacyStorage;
        if (databaseStorage == null || (legacyStorage != null && z2)) {
            Util.m25335a(legacyStorage);
            this.f19377e = legacyStorage;
            this.f19378f = databaseStorage;
            return;
        }
        this.f19377e = databaseStorage;
        this.f19378f = legacyStorage;
    }

    /* renamed from: f */
    public static boolean m25816f(String str) {
        return str.startsWith("cached_content_index.exi");
    }

    /* renamed from: b */
    public Collection<CachedContent> m25827b() {
        return Collections.unmodifiableCollection(this.f19373a.values());
    }

    @Nullable
    /* renamed from: c */
    public CachedContent m25822c(String str) {
        return this.f19373a.get(str);
    }

    /* renamed from: d */
    public Set<String> m25821d() {
        return this.f19373a.keySet();
    }

    /* renamed from: e */
    public CachedContent m25818e(String str) {
        CachedContent cachedContent = this.f19373a.get(str);
        return cachedContent == null ? m25829a(str) : cachedContent;
    }

    /* renamed from: g */
    public void m25815g(String str) {
        CachedContent cachedContent = this.f19373a.get(str);
        if (cachedContent != null && cachedContent.m25841c() && cachedContent.m25839d()) {
            this.f19373a.remove(str);
            int i = cachedContent.f19366a;
            boolean z = this.f19376d.get(i);
            this.f19377e.mo25799a(cachedContent, z);
            if (z) {
                this.f19374b.remove(i);
                this.f19376d.delete(i);
                return;
            }
            this.f19374b.put(i, null);
            this.f19375c.put(i, true);
        }
    }

    @SuppressLint({"GetInstance"})
    /* renamed from: c */
    public static Cipher m25823c() throws NoSuchPaddingException, NoSuchAlgorithmException {
        if (Util.f19577a == 18) {
            try {
                return Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    /* renamed from: b */
    public int m25824b(String str) {
        return m25818e(str).f19366a;
    }

    /* renamed from: d */
    public ContentMetadata m25820d(String str) {
        CachedContent c = m25822c(str);
        return c != null ? c.m25850a() : DefaultContentMetadata.f19398a;
    }

    @WorkerThread
    /* renamed from: f */
    public void m25817f() throws IOException {
        this.f19377e.mo25798a(this.f19373a);
        int size = this.f19375c.size();
        for (int i = 0; i < size; i++) {
            this.f19374b.remove(this.f19375c.keyAt(i));
        }
        this.f19375c.clear();
        this.f19376d.clear();
    }

    /* renamed from: b */
    public static DefaultContentMetadata m25825b(DataInputStream dataInputStream) throws IOException {
        int readInt = dataInputStream.readInt();
        HashMap hashMap = new HashMap();
        for (int i = 0; i < readInt; i++) {
            String readUTF = dataInputStream.readUTF();
            int readInt2 = dataInputStream.readInt();
            if (readInt2 >= 0) {
                int min = Math.min(readInt2, 10485760);
                byte[] bArr = Util.f19582f;
                int i2 = min;
                int i3 = 0;
                while (i3 != readInt2) {
                    int i4 = i3 + i2;
                    bArr = Arrays.copyOf(bArr, i4);
                    dataInputStream.readFully(bArr, i3, i2);
                    i2 = Math.min(readInt2 - i4, 10485760);
                    i3 = i4;
                }
                hashMap.put(readUTF, bArr);
            } else {
                StringBuilder sb = new StringBuilder(31);
                sb.append("Invalid value size: ");
                sb.append(readInt2);
                throw new IOException(sb.toString());
            }
        }
        return new DefaultContentMetadata(hashMap);
    }

    /* renamed from: e */
    public void m25819e() {
        Iterator it = ImmutableSet.m18364a((Collection) this.f19373a.keySet()).iterator();
        while (it.hasNext()) {
            m25815g((String) it.next());
        }
    }

    @WorkerThread
    /* renamed from: a */
    public void m25833a(long j) throws IOException {
        Storage storage;
        this.f19377e.mo25801a(j);
        Storage storage2 = this.f19378f;
        if (storage2 != null) {
            storage2.mo25801a(j);
        }
        if (this.f19377e.mo25802a() || (storage = this.f19378f) == null || !storage.mo25802a()) {
            this.f19377e.mo25797a(this.f19373a, this.f19374b);
        } else {
            this.f19378f.mo25797a(this.f19373a, this.f19374b);
            this.f19377e.mo25795b(this.f19373a);
        }
        Storage storage3 = this.f19378f;
        if (storage3 != null) {
            storage3.mo25796b();
            this.f19378f = null;
        }
    }

    @Nullable
    /* renamed from: a */
    public String m25834a(int i) {
        return this.f19374b.get(i);
    }

    /* renamed from: b */
    public static void m25826b(DefaultContentMetadata defaultContentMetadata, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry<String, byte[]>> a = defaultContentMetadata.m25783a();
        dataOutputStream.writeInt(a.size());
        for (Map.Entry<String, byte[]> entry : a) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    /* renamed from: a */
    public void m25828a(String str, ContentMetadataMutations contentMetadataMutations) {
        CachedContent e = m25818e(str);
        if (e.m25846a(contentMetadataMutations)) {
            this.f19377e.mo25800a(e);
        }
    }

    /* renamed from: a */
    public final CachedContent m25829a(String str) {
        int a = m25832a(this.f19374b);
        CachedContent cachedContent = new CachedContent(a, str);
        this.f19373a.put(str, cachedContent);
        this.f19374b.put(a, str);
        this.f19376d.put(a, true);
        this.f19377e.mo25800a(cachedContent);
        return cachedContent;
    }

    @VisibleForTesting
    /* renamed from: a */
    public static int m25832a(SparseArray<String> sparseArray) {
        int size = sparseArray.size();
        int keyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (keyAt < 0) {
            keyAt = 0;
            while (keyAt < size && keyAt == sparseArray.keyAt(keyAt)) {
                keyAt++;
            }
        }
        return keyAt;
    }
}
