package io.requery.android.database;

import android.util.Log;
import io.requery.android.database.sqlite.SQLiteDatabase;
import java.io.File;

public final class DefaultDatabaseErrorHandler implements DatabaseErrorHandler {
    private static final String TAG = "DefaultDatabaseError";

    public void onCorruption(io.requery.android.database.sqlite.SQLiteDatabase r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: io.requery.android.database.DefaultDatabaseErrorHandler.onCorruption(io.requery.android.database.sqlite.SQLiteDatabase):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.initTryCatches(MethodNode.java:305)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:105)
	... 5 more
*/
        /*
        r0 = this;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Corruption reported by sqlite on database: ";
        r0.append(r1);
        r1 = r3.getPath();
        r0.append(r1);
        r0 = r0.toString();
        r1 = "DefaultDatabaseError";
        android.util.Log.e(r1, r0);
        r0 = r3.isOpen();
        if (r0 != 0) goto L_0x0028;
        r3 = r3.getPath();
        r2.deleteDatabaseFile(r3);
        return;
        r0 = 0;
        r0 = r3.getAttachedDbs();
        goto L_0x0030;
    L_0x002e:
        r1 = move-exception;
        goto L_0x0034;
    L_0x0030:
        r3.close();
        goto L_0x0057;
        if (r0 == 0) goto L_0x004e;
        r3 = r0.iterator();
        r0 = r3.hasNext();
        if (r0 == 0) goto L_0x0055;
        r0 = r3.next();
        r0 = (android.util.Pair) r0;
        r0 = r0.second;
        r0 = (java.lang.String) r0;
        r2.deleteDatabaseFile(r0);
        goto L_0x003a;
        r3 = r3.getPath();
        r2.deleteDatabaseFile(r3);
        throw r1;
        if (r0 == 0) goto L_0x0071;
        r3 = r0.iterator();
        r0 = r3.hasNext();
        if (r0 == 0) goto L_0x0078;
        r0 = r3.next();
        r0 = (android.util.Pair) r0;
        r0 = r0.second;
        r0 = (java.lang.String) r0;
        r2.deleteDatabaseFile(r0);
        goto L_0x005d;
        r3 = r3.getPath();
        r2.deleteDatabaseFile(r3);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.requery.android.database.DefaultDatabaseErrorHandler.onCorruption(io.requery.android.database.sqlite.SQLiteDatabase):void");
    }

    private void deleteDatabaseFile(String str) {
        if (!str.equalsIgnoreCase(":memory:")) {
            if (str.trim().length() != 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("deleting the database file: ");
                stringBuilder.append(str);
                String stringBuilder2 = stringBuilder.toString();
                String str2 = TAG;
                Log.e(str2, stringBuilder2);
                try {
                    SQLiteDatabase.deleteDatabase(new File(str));
                } catch (String str3) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("delete failed: ");
                    stringBuilder.append(str3.getMessage());
                    Log.w(str2, stringBuilder.toString());
                }
            }
        }
    }
}
