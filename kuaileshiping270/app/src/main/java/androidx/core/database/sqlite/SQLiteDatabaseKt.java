package androidx.core.database.sqlite;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1872sw;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class SQLiteDatabaseKt {
    public static final <T> T transaction(SQLiteDatabase sQLiteDatabase, boolean z, AbstractC2015wv<? super SQLiteDatabase, ? extends T> wvVar) {
        C1907tw.OooO0o0(sQLiteDatabase, "<this>");
        C1907tw.OooO0o0(wvVar, "body");
        if (z) {
            sQLiteDatabase.beginTransaction();
        } else {
            sQLiteDatabase.beginTransactionNonExclusive();
        }
        try {
            T invoke = wvVar.invoke(sQLiteDatabase);
            sQLiteDatabase.setTransactionSuccessful();
            return invoke;
        } finally {
            C1872sw.OooO0O0(1);
            sQLiteDatabase.endTransaction();
            C1872sw.OooO00o(1);
        }
    }

    public static /* synthetic */ Object transaction$default(SQLiteDatabase sQLiteDatabase, boolean z, AbstractC2015wv wvVar, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        C1907tw.OooO0o0(sQLiteDatabase, "<this>");
        C1907tw.OooO0o0(wvVar, "body");
        if (z) {
            sQLiteDatabase.beginTransaction();
        } else {
            sQLiteDatabase.beginTransactionNonExclusive();
        }
        try {
            Object invoke = wvVar.invoke(sQLiteDatabase);
            sQLiteDatabase.setTransactionSuccessful();
            return invoke;
        } finally {
            C1872sw.OooO0O0(1);
            sQLiteDatabase.endTransaction();
            C1872sw.OooO00o(1);
        }
    }
}
