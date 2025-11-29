package com.google.android.gms.tagmanager;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.google.android.gms.common.util.zzd;
import com.google.android.gms.common.util.zzh;
import com.google.android.gms.tagmanager.DataLayer;
import com.microsoft.appcenter.ingestion.models.CommonProperties;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* access modifiers changed from: package-private */
public final class zzat implements DataLayer.zzc {
    private static final String zzkeu = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' STRING NOT NULL, '%s' BLOB NOT NULL, '%s' INTEGER NOT NULL);", "datalayer", "ID", TransferTable.COLUMN_KEY, CommonProperties.VALUE, "expires");
    private final Context mContext;
    private zzd zzata;
    private final Executor zzkev;
    private zzax zzkew;
    private int zzkex;

    public zzat(Context context) {
        this(context, zzh.zzamg(), "google_tagmanager.db", 2000, Executors.newSingleThreadExecutor());
    }

    private zzat(Context context, zzd zzd, String str, int i, Executor executor) {
        this.mContext = context;
        this.zzata = zzd;
        this.zzkex = 2000;
        this.zzkev = executor;
        this.zzkew = new zzax(this, this.mContext, str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x001f A[SYNTHETIC, Splitter:B:13:0x001f] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0029 A[SYNTHETIC, Splitter:B:22:0x0029] */
    private static byte[] zzaj(Object obj) {
        ObjectOutputStream objectOutputStream;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream2 = null;
        try {
            objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeObject(obj);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    objectOutputStream.close();
                    byteArrayOutputStream.close();
                } catch (IOException unused) {
                }
                return byteArray;
            } catch (IOException unused2) {
                if (objectOutputStream != null) {
                }
                byteArrayOutputStream.close();
                return null;
            } catch (Throwable th2) {
                th = th2;
                objectOutputStream2 = objectOutputStream;
                if (objectOutputStream2 != null) {
                }
                byteArrayOutputStream.close();
                throw th;
            }
        } catch (IOException unused3) {
            objectOutputStream = null;
            if (objectOutputStream != null) {
                try {
                    objectOutputStream.close();
                } catch (IOException unused4) {
                    return null;
                }
            }
            byteArrayOutputStream.close();
            return null;
        } catch (Throwable th3) {
            th = th3;
            if (objectOutputStream2 != null) {
                try {
                    objectOutputStream2.close();
                } catch (IOException unused5) {
                    throw th;
                }
            }
            byteArrayOutputStream.close();
            throw th;
        }
    }

    /* access modifiers changed from: private */
    public final synchronized void zzb(List<zzay> list, long j) {
        try {
            long currentTimeMillis = this.zzata.currentTimeMillis();
            zzbh(currentTimeMillis);
            int zzben = (zzben() - this.zzkex) + list.size();
            if (zzben > 0) {
                List<String> zzek = zzek(zzben);
                int size = zzek.size();
                StringBuilder sb = new StringBuilder(64);
                sb.append("DataLayer store full, deleting ");
                sb.append(size);
                sb.append(" entries to make room.");
                zzdj.zzct(sb.toString());
                String[] strArr = (String[]) zzek.toArray(new String[0]);
                if (strArr != null) {
                    if (strArr.length != 0) {
                        SQLiteDatabase zzlk = zzlk("Error opening database for deleteEntries.");
                        if (zzlk != null) {
                            try {
                                zzlk.delete("datalayer", String.format("%s in (%s)", "ID", TextUtils.join(",", Collections.nCopies(strArr.length, "?"))), strArr);
                            } catch (SQLiteException unused) {
                                String valueOf = String.valueOf(Arrays.toString(strArr));
                                zzdj.zzcu(valueOf.length() != 0 ? "Error deleting entries ".concat(valueOf) : new String("Error deleting entries "));
                            }
                        }
                    }
                }
            }
            zzc(list, currentTimeMillis + j);
        } finally {
            zzbeo();
        }
    }

    /* access modifiers changed from: private */
    public final List<DataLayer.zza> zzbel() {
        try {
            zzbh(this.zzata.currentTimeMillis());
            List<zzay> zzbem = zzbem();
            ArrayList arrayList = new ArrayList();
            for (zzay zzay : zzbem) {
                arrayList.add(new DataLayer.zza(zzay.zzbhb, zzv(zzay.zzkfd)));
            }
            return arrayList;
        } finally {
            zzbeo();
        }
    }

    private final List<zzay> zzbem() {
        SQLiteDatabase zzlk = zzlk("Error opening database for loadSerialized.");
        ArrayList arrayList = new ArrayList();
        if (zzlk == null) {
            return arrayList;
        }
        Cursor query = zzlk.query("datalayer", new String[]{TransferTable.COLUMN_KEY, CommonProperties.VALUE}, null, null, null, null, "ID", null);
        while (query.moveToNext()) {
            try {
                arrayList.add(new zzay(query.getString(0), query.getBlob(1)));
            } finally {
                query.close();
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001e, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0029, code lost:
        if (0 == 0) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002c, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001c, code lost:
        if (r2 != null) goto L_0x001e;
     */
    private final int zzben() {
        SQLiteDatabase zzlk = zzlk("Error opening database for getNumStoredEntries.");
        int i = 0;
        if (zzlk == null) {
            return 0;
        }
        Cursor cursor = null;
        try {
            cursor = zzlk.rawQuery("SELECT COUNT(*) from datalayer", null);
            if (cursor.moveToFirst()) {
                i = (int) cursor.getLong(0);
            }
        } catch (SQLiteException unused) {
            zzdj.zzcu("Error getting numStoredEntries");
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    private final void zzbeo() {
        try {
            this.zzkew.close();
        } catch (SQLiteException unused) {
        }
    }

    private final void zzbh(long j) {
        SQLiteDatabase zzlk = zzlk("Error opening database for deleteOlderThan.");
        if (zzlk != null) {
            try {
                int delete = zzlk.delete("datalayer", "expires <= ?", new String[]{Long.toString(j)});
                StringBuilder sb = new StringBuilder(33);
                sb.append("Deleted ");
                sb.append(delete);
                sb.append(" expired items");
                zzdj.v(sb.toString());
            } catch (SQLiteException unused) {
                zzdj.zzcu("Error deleting old entries.");
            }
        }
    }

    private final void zzc(List<zzay> list, long j) {
        SQLiteDatabase zzlk = zzlk("Error opening database for writeEntryToDatabase.");
        if (zzlk != null) {
            for (zzay zzay : list) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("expires", Long.valueOf(j));
                contentValues.put(TransferTable.COLUMN_KEY, zzay.zzbhb);
                contentValues.put(CommonProperties.VALUE, zzay.zzkfd);
                zzlk.insert("datalayer", null, contentValues);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x004e, code lost:
        if (r2 != null) goto L_0x0073;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0071, code lost:
        if (0 == 0) goto L_0x0076;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0073, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0076, code lost:
        return r1;
     */
    private final List<String> zzek(int i) {
        ArrayList arrayList = new ArrayList();
        if (i <= 0) {
            zzdj.zzcu("Invalid maxEntries specified. Skipping.");
            return arrayList;
        }
        SQLiteDatabase zzlk = zzlk("Error opening database for peekEntryIds.");
        if (zzlk == null) {
            return arrayList;
        }
        Cursor cursor = null;
        try {
            cursor = zzlk.query("datalayer", new String[]{"ID"}, null, null, null, null, String.format("%s ASC", "ID"), Integer.toString(i));
            if (cursor.moveToFirst()) {
                do {
                    arrayList.add(String.valueOf(cursor.getLong(0)));
                } while (cursor.moveToNext());
            }
        } catch (SQLiteException e) {
            String valueOf = String.valueOf(e.getMessage());
            zzdj.zzcu(valueOf.length() != 0 ? "Error in peekEntries fetching entryIds: ".concat(valueOf) : new String("Error in peekEntries fetching entryIds: "));
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* access modifiers changed from: private */
    public final void zzlj(String str) {
        SQLiteDatabase zzlk = zzlk("Error opening database for clearKeysWithPrefix.");
        if (zzlk != null) {
            try {
                int delete = zzlk.delete("datalayer", "key = ? OR key LIKE ?", new String[]{str, String.valueOf(str).concat(".%")});
                StringBuilder sb = new StringBuilder(25);
                sb.append("Cleared ");
                sb.append(delete);
                sb.append(" items");
                zzdj.v(sb.toString());
            } catch (SQLiteException e) {
                String valueOf = String.valueOf(e);
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 44 + String.valueOf(valueOf).length());
                sb2.append("Error deleting entries with key prefix: ");
                sb2.append(str);
                sb2.append(" (");
                sb2.append(valueOf);
                sb2.append(").");
                zzdj.zzcu(sb2.toString());
            } finally {
                zzbeo();
            }
        }
    }

    private final SQLiteDatabase zzlk(String str) {
        try {
            return this.zzkew.getWritableDatabase();
        } catch (SQLiteException unused) {
            zzdj.zzcu(str);
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x001e A[SYNTHETIC, Splitter:B:13:0x001e] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0028 A[SYNTHETIC, Splitter:B:22:0x0028] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0032 A[SYNTHETIC, Splitter:B:31:0x0032] */
    private static Object zzv(byte[] bArr) {
        ObjectInputStream objectInputStream;
        Throwable th;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ObjectInputStream objectInputStream2 = null;
        try {
            objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                Object readObject = objectInputStream.readObject();
                try {
                    objectInputStream.close();
                    byteArrayInputStream.close();
                } catch (IOException unused) {
                }
                return readObject;
            } catch (IOException unused2) {
                if (objectInputStream != null) {
                }
                byteArrayInputStream.close();
                return null;
            } catch (ClassNotFoundException unused3) {
                if (objectInputStream != null) {
                }
                byteArrayInputStream.close();
                return null;
            } catch (Throwable th2) {
                th = th2;
                objectInputStream2 = objectInputStream;
                if (objectInputStream2 != null) {
                }
                byteArrayInputStream.close();
                throw th;
            }
        } catch (IOException unused4) {
            objectInputStream = null;
            if (objectInputStream != null) {
                try {
                    objectInputStream.close();
                } catch (IOException unused5) {
                    return null;
                }
            }
            byteArrayInputStream.close();
            return null;
        } catch (ClassNotFoundException unused6) {
            objectInputStream = null;
            if (objectInputStream != null) {
                try {
                    objectInputStream.close();
                } catch (IOException unused7) {
                    return null;
                }
            }
            byteArrayInputStream.close();
            return null;
        } catch (Throwable th3) {
            th = th3;
            if (objectInputStream2 != null) {
                try {
                    objectInputStream2.close();
                } catch (IOException unused8) {
                    throw th;
                }
            }
            byteArrayInputStream.close();
            throw th;
        }
    }

    @Override // com.google.android.gms.tagmanager.DataLayer.zzc
    public final void zza(zzaq zzaq) {
        this.zzkev.execute(new zzav(this, zzaq));
    }

    @Override // com.google.android.gms.tagmanager.DataLayer.zzc
    public final void zza(List<DataLayer.zza> list, long j) {
        ArrayList arrayList = new ArrayList();
        for (DataLayer.zza zza : list) {
            arrayList.add(new zzay(zza.zzbhb, zzaj(zza.mValue)));
        }
        this.zzkev.execute(new zzau(this, arrayList, j));
    }

    @Override // com.google.android.gms.tagmanager.DataLayer.zzc
    public final void zzli(String str) {
        this.zzkev.execute(new zzaw(this, str));
    }
}
