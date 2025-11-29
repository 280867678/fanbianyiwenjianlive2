package net.sqlcipher.database;

import android.content.res.AssetFileDescriptor;
import android.os.MemoryFile;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;

public class SQLiteContentHelper {
    public static AssetFileDescriptor getBlobColumnAsAssetFile(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) throws FileNotFoundException {
        try {
            sQLiteDatabase = simpleQueryForBlobMemoryFile(sQLiteDatabase, str, strArr);
            if (sQLiteDatabase != null) {
                try {
                    str = sQLiteDatabase.getClass().getDeclaredMethod("getParcelFileDescriptor", new Class[0]);
                    str.setAccessible(1);
                    str = (ParcelFileDescriptor) str.invoke(sQLiteDatabase, new Object[0]);
                } catch (String str2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("SQLiteCursor.java: ");
                    stringBuilder.append(str2);
                    Log.i("SQLiteContentHelper", stringBuilder.toString());
                    str2 = null;
                }
                return new AssetFileDescriptor(str2, 0, (long) sQLiteDatabase.length());
            }
            throw new FileNotFoundException("No results.");
        } catch (SQLiteDatabase sQLiteDatabase2) {
            throw new FileNotFoundException(sQLiteDatabase2.toString());
        }
    }

    private static MemoryFile simpleQueryForBlobMemoryFile(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) throws IOException {
        sQLiteDatabase = sQLiteDatabase.rawQuery(str, strArr);
        if (sQLiteDatabase == null) {
            return null;
        }
        try {
            if (sQLiteDatabase.moveToFirst() == null) {
                return null;
            }
            byte[] blob = sQLiteDatabase.getBlob(0);
            if (blob == null) {
                sQLiteDatabase.close();
                return null;
            }
            MemoryFile memoryFile = new MemoryFile(null, blob.length);
            memoryFile.writeBytes(blob, 0, 0, blob.length);
            sQLiteDatabase.close();
            return memoryFile;
        } finally {
            sQLiteDatabase.close();
        }
    }
}
