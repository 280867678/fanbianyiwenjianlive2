package net.sqlcipher;

import android.content.ContentValues;
import android.content.OperationApplicationException;
import android.database.Cursor;
import android.database.CursorWindow;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import com.seven.movie.common.utils.IOUtils;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.text.Collator;
import java.util.HashMap;
import java.util.Map.Entry;
import net.sqlcipher.database.SQLiteAbortException;
import net.sqlcipher.database.SQLiteConstraintException;
import net.sqlcipher.database.SQLiteDatabase;
import net.sqlcipher.database.SQLiteDatabaseCorruptException;
import net.sqlcipher.database.SQLiteDiskIOException;
import net.sqlcipher.database.SQLiteException;
import net.sqlcipher.database.SQLiteFullException;
import net.sqlcipher.database.SQLiteProgram;
import net.sqlcipher.database.SQLiteStatement;

public class DatabaseUtils {
    private static final boolean DEBUG = false;
    private static final char[] HEX_DIGITS_LOWER = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static final boolean LOCAL_LOGV = false;
    private static final String TAG = "DatabaseUtils";
    private static final String[] countProjection = new String[]{"count(*)"};
    private static Collator mColl = null;

    public static class InsertHelper {
        public static final int TABLE_INFO_PRAGMA_COLUMNNAME_INDEX = 1;
        public static final int TABLE_INFO_PRAGMA_DEFAULT_INDEX = 4;
        private HashMap<String, Integer> mColumns;
        private final SQLiteDatabase mDb;
        private String mInsertSQL = null;
        private SQLiteStatement mInsertStatement = null;
        private SQLiteStatement mPreparedStatement = null;
        private SQLiteStatement mReplaceStatement = null;
        private final String mTableName;

        public long execute() {
            /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:17:? in {5, 7, 12, 14, 16, 18, 19} preds:[]
	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.computeDominators(BlockProcessor.java:129)
	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(BlockProcessor.java:48)
	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.rerun(BlockProcessor.java:44)
	at jadx.core.dex.visitors.blocksmaker.BlockFinallyExtract.visit(BlockFinallyExtract.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r5 = this;
            r0 = r5.mPreparedStatement;
            if (r0 == 0) goto L_0x002f;
        L_0x0004:
            r1 = 0;
            r2 = r0.executeInsert();	 Catch:{ SQLException -> 0x000e, all -> 0x000c }
            r5.mPreparedStatement = r1;
            return r2;
        L_0x000c:
            r0 = move-exception;
            goto L_0x002c;
        L_0x000e:
            r0 = move-exception;
            r2 = "DatabaseUtils";	 Catch:{ SQLException -> 0x000e, all -> 0x000c }
            r3 = new java.lang.StringBuilder;	 Catch:{ SQLException -> 0x000e, all -> 0x000c }
            r3.<init>();	 Catch:{ SQLException -> 0x000e, all -> 0x000c }
            r4 = "Error executing InsertHelper with table ";	 Catch:{ SQLException -> 0x000e, all -> 0x000c }
            r3.append(r4);	 Catch:{ SQLException -> 0x000e, all -> 0x000c }
            r4 = r5.mTableName;	 Catch:{ SQLException -> 0x000e, all -> 0x000c }
            r3.append(r4);	 Catch:{ SQLException -> 0x000e, all -> 0x000c }
            r3 = r3.toString();	 Catch:{ SQLException -> 0x000e, all -> 0x000c }
            android.util.Log.e(r2, r3, r0);	 Catch:{ SQLException -> 0x000e, all -> 0x000c }
            r2 = -1;
            r5.mPreparedStatement = r1;
            return r2;
        L_0x002c:
            r5.mPreparedStatement = r1;
            throw r0;
        L_0x002f:
            r0 = new java.lang.IllegalStateException;
            r1 = "you must prepare this inserter before calling execute";
            r0.<init>(r1);
            throw r0;
            */
            throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.DatabaseUtils.InsertHelper.execute():long");
        }

        public InsertHelper(SQLiteDatabase sQLiteDatabase, String str) {
            this.mDb = sQLiteDatabase;
            this.mTableName = str;
        }

        private void buildSQL() throws SQLException {
            String str = "'";
            String str2 = ")";
            StringBuilder stringBuilder = new StringBuilder(128);
            stringBuilder.append("INSERT INTO ");
            stringBuilder.append(this.mTableName);
            stringBuilder.append(" (");
            CharSequence stringBuilder2 = new StringBuilder(128);
            stringBuilder2.append("VALUES (");
            Cursor cursor = null;
            try {
                SQLiteDatabase sQLiteDatabase = this.mDb;
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("PRAGMA table_info(");
                stringBuilder3.append(this.mTableName);
                stringBuilder3.append(str2);
                cursor = sQLiteDatabase.rawQuery(stringBuilder3.toString(), null);
                this.mColumns = new HashMap(cursor.getCount());
                int i = 1;
                while (cursor.moveToNext()) {
                    String string = cursor.getString(1);
                    String string2 = cursor.getString(4);
                    this.mColumns.put(string, Integer.valueOf(i));
                    stringBuilder.append(str);
                    stringBuilder.append(string);
                    stringBuilder.append(str);
                    if (string2 == null) {
                        stringBuilder2.append("?");
                    } else {
                        stringBuilder2.append("COALESCE(?, ");
                        stringBuilder2.append(string2);
                        stringBuilder2.append(str2);
                    }
                    string2 = ", ";
                    stringBuilder.append(i == cursor.getCount() ? ") " : string2);
                    if (i == cursor.getCount()) {
                        string2 = ");";
                    }
                    stringBuilder2.append(string2);
                    i++;
                }
                stringBuilder.append(stringBuilder2);
                this.mInsertSQL = stringBuilder.toString();
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }

        private SQLiteStatement getStatement(boolean z) throws SQLException {
            if (z) {
                if (!this.mReplaceStatement) {
                    if (!this.mInsertSQL) {
                        buildSQL();
                    }
                    z = new StringBuilder();
                    z.append("INSERT OR REPLACE");
                    z.append(this.mInsertSQL.substring(6));
                    this.mReplaceStatement = this.mDb.compileStatement(z.toString());
                }
                return this.mReplaceStatement;
            }
            if (!this.mInsertStatement) {
                if (!this.mInsertSQL) {
                    buildSQL();
                }
                this.mInsertStatement = this.mDb.compileStatement(this.mInsertSQL);
            }
            return this.mInsertStatement;
        }

        private synchronized long insertInternal(ContentValues contentValues, boolean z) {
            try {
                z = getStatement(z);
                z.clearBindings();
                for (Entry entry : contentValues.valueSet()) {
                    DatabaseUtils.bindObjectToProgram(z, getColumnIndex((String) entry.getKey()), entry.getValue());
                }
            } catch (boolean z2) {
                String str = DatabaseUtils.TAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Error inserting ");
                stringBuilder.append(contentValues);
                stringBuilder.append(" into table  ");
                stringBuilder.append(this.mTableName);
                Log.e(str, stringBuilder.toString(), z2);
                return -1;
            }
            return z2.executeInsert();
        }

        public int getColumnIndex(String str) {
            getStatement(false);
            Integer num = (Integer) this.mColumns.get(str);
            if (num != null) {
                return num.intValue();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("column '");
            stringBuilder.append(str);
            stringBuilder.append("' is invalid");
            throw new IllegalArgumentException(stringBuilder.toString());
        }

        public void bind(int i, double d) {
            this.mPreparedStatement.bindDouble(i, d);
        }

        public void bind(int i, float f) {
            this.mPreparedStatement.bindDouble(i, (double) f);
        }

        public void bind(int i, long j) {
            this.mPreparedStatement.bindLong(i, j);
        }

        public void bind(int i, int i2) {
            this.mPreparedStatement.bindLong(i, (long) i2);
        }

        public void bind(int i, boolean z) {
            this.mPreparedStatement.bindLong(i, z ? 1 : 0);
        }

        public void bindNull(int i) {
            this.mPreparedStatement.bindNull(i);
        }

        public void bind(int i, byte[] bArr) {
            if (bArr == null) {
                this.mPreparedStatement.bindNull(i);
            } else {
                this.mPreparedStatement.bindBlob(i, bArr);
            }
        }

        public void bind(int i, String str) {
            if (str == null) {
                this.mPreparedStatement.bindNull(i);
            } else {
                this.mPreparedStatement.bindString(i, str);
            }
        }

        public long insert(ContentValues contentValues) {
            return insertInternal(contentValues, false);
        }

        public void prepareForInsert() {
            this.mPreparedStatement = getStatement(false);
            this.mPreparedStatement.clearBindings();
        }

        public void prepareForReplace() {
            this.mPreparedStatement = getStatement(true);
            this.mPreparedStatement.clearBindings();
        }

        public long replace(ContentValues contentValues) {
            return insertInternal(contentValues, true);
        }

        public void close() {
            SQLiteProgram sQLiteProgram = this.mInsertStatement;
            if (sQLiteProgram != null) {
                sQLiteProgram.close();
                this.mInsertStatement = null;
            }
            sQLiteProgram = this.mReplaceStatement;
            if (sQLiteProgram != null) {
                sQLiteProgram.close();
                this.mReplaceStatement = null;
            }
            this.mInsertSQL = null;
            this.mColumns = null;
        }
    }

    public static final void writeExceptionToParcel(Parcel parcel, Exception exception) {
        int i;
        boolean z = exception instanceof FileNotFoundException;
        String str = "Writing exception to parcel";
        String str2 = TAG;
        Object obj = 1;
        if (z) {
            i = 1;
            obj = null;
        } else if (exception instanceof IllegalArgumentException) {
            i = 2;
        } else if (exception instanceof UnsupportedOperationException) {
            i = 3;
        } else if (exception instanceof SQLiteAbortException) {
            i = 4;
        } else if (exception instanceof SQLiteConstraintException) {
            i = 5;
        } else if (exception instanceof SQLiteDatabaseCorruptException) {
            i = 6;
        } else if (exception instanceof SQLiteFullException) {
            i = 7;
        } else if (exception instanceof SQLiteDiskIOException) {
            i = 8;
        } else if (exception instanceof SQLiteException) {
            i = 9;
        } else if (exception instanceof OperationApplicationException) {
            i = 10;
        } else {
            parcel.writeException(exception);
            Log.e(str2, str, exception);
            return;
        }
        parcel.writeInt(i);
        parcel.writeString(exception.getMessage());
        if (obj != null) {
            Log.e(str2, str, exception);
        }
    }

    public static final void readExceptionFromParcel(Parcel parcel) {
        int readInt = parcel.readInt();
        if (readInt != 0) {
            readExceptionFromParcel(parcel, parcel.readString(), readInt);
        }
    }

    public static void readExceptionWithFileNotFoundExceptionFromParcel(Parcel parcel) throws FileNotFoundException {
        int readInt = parcel.readInt();
        if (readInt != 0) {
            String readString = parcel.readString();
            if (readInt != 1) {
                readExceptionFromParcel(parcel, readString, readInt);
                return;
            }
            throw new FileNotFoundException(readString);
        }
    }

    public static void readExceptionWithOperationApplicationExceptionFromParcel(Parcel parcel) throws OperationApplicationException {
        int readInt = parcel.readInt();
        if (readInt != 0) {
            String readString = parcel.readString();
            if (readInt != 10) {
                readExceptionFromParcel(parcel, readString, readInt);
                return;
            }
            throw new OperationApplicationException(readString);
        }
    }

    private static final void readExceptionFromParcel(Parcel parcel, String str, int i) {
        switch (i) {
            case 2:
                throw new IllegalArgumentException(str);
            case 3:
                throw new UnsupportedOperationException(str);
            case 4:
                throw new SQLiteAbortException(str);
            case 5:
                throw new SQLiteConstraintException(str);
            case 6:
                throw new SQLiteDatabaseCorruptException(str);
            case 7:
                throw new SQLiteFullException(str);
            case 8:
                throw new SQLiteDiskIOException(str);
            case 9:
                throw new SQLiteException(str);
            default:
                parcel.readException(i, str);
                return;
        }
    }

    public static void bindObjectToProgram(SQLiteProgram sQLiteProgram, int i, Object obj) {
        if (obj == null) {
            sQLiteProgram.bindNull(i);
            return;
        }
        if (!(obj instanceof Double)) {
            if (!(obj instanceof Float)) {
                if (obj instanceof Number) {
                    sQLiteProgram.bindLong(i, ((Number) obj).longValue());
                    return;
                } else if (obj instanceof Boolean) {
                    if (((Boolean) obj).booleanValue() != null) {
                        sQLiteProgram.bindLong(i, 1);
                        return;
                    } else {
                        sQLiteProgram.bindLong(i, 0);
                        return;
                    }
                } else if (obj instanceof byte[]) {
                    sQLiteProgram.bindBlob(i, (byte[]) obj);
                    return;
                } else {
                    sQLiteProgram.bindString(i, obj.toString());
                    return;
                }
            }
        }
        sQLiteProgram.bindDouble(i, ((Number) obj).doubleValue());
    }

    public static int getTypeOfObject(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            return 4;
        }
        if (!(obj instanceof Float)) {
            if (!(obj instanceof Double)) {
                if (!(obj instanceof Long)) {
                    if ((obj instanceof Integer) == null) {
                        return 3;
                    }
                }
                return 1;
            }
        }
        return 2;
    }

    public static void appendEscapedSQLString(StringBuilder stringBuilder, String str) {
        stringBuilder.append('\'');
        if (str.indexOf(39) != -1) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if (charAt == '\'') {
                    stringBuilder.append('\'');
                }
                stringBuilder.append(charAt);
            }
        } else {
            stringBuilder.append(str);
        }
        stringBuilder.append('\'');
    }

    public static String sqlEscapeString(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        appendEscapedSQLString(stringBuilder, str);
        return stringBuilder.toString();
    }

    public static final void appendValueToSql(StringBuilder stringBuilder, Object obj) {
        if (obj == null) {
            stringBuilder.append("NULL");
        } else if (!(obj instanceof Boolean)) {
            appendEscapedSQLString(stringBuilder, obj.toString());
        } else if (((Boolean) obj).booleanValue() != null) {
            stringBuilder.append('1');
        } else {
            stringBuilder.append('0');
        }
    }

    public static String concatenateWhere(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        stringBuilder.append(str);
        stringBuilder.append(") AND (");
        stringBuilder.append(str2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public static java.lang.String getCollationKey(java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = getCollationKeyInBytes(r4);
        r0 = new java.lang.String;	 Catch:{ Exception -> 0x0011 }
        r1 = 0;	 Catch:{ Exception -> 0x0011 }
        r2 = getKeyLen(r4);	 Catch:{ Exception -> 0x0011 }
        r3 = "ISO8859_1";	 Catch:{ Exception -> 0x0011 }
        r0.<init>(r4, r1, r2, r3);	 Catch:{ Exception -> 0x0011 }
        return r0;
    L_0x0011:
        r4 = "";
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.DatabaseUtils.getCollationKey(java.lang.String):java.lang.String");
    }

    public static String getHexCollationKey(String str) {
        str = getCollationKeyInBytes(str);
        return new String(encodeHex(str, HEX_DIGITS_LOWER), 0, getKeyLen(str) * 2);
    }

    private static char[] encodeHex(byte[] bArr, char[] cArr) {
        int length = bArr.length;
        char[] cArr2 = new char[(length << 1)];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            cArr2[i] = cArr[(bArr[i2] & 240) >>> 4];
            i = i3 + 1;
            cArr2[i3] = cArr[bArr[i2] & 15];
        }
        return cArr2;
    }

    private static int getKeyLen(byte[] bArr) {
        if (bArr[bArr.length - 1] != (byte) 0) {
            return bArr.length;
        }
        return bArr.length - 1;
    }

    private static byte[] getCollationKeyInBytes(String str) {
        if (mColl == null) {
            mColl = Collator.getInstance();
            mColl.setStrength(0);
        }
        return mColl.getCollationKey(str).toByteArray();
    }

    public static void dumpCursor(Cursor cursor) {
        dumpCursor(cursor, System.out);
    }

    public static void dumpCursor(Cursor cursor, PrintStream printStream) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(">>>>> Dumping cursor ");
        stringBuilder.append(cursor);
        printStream.println(stringBuilder.toString());
        if (cursor != null) {
            int position = cursor.getPosition();
            cursor.moveToPosition(-1);
            while (cursor.moveToNext()) {
                dumpCurrentRow(cursor, printStream);
            }
            cursor.moveToPosition(position);
        }
        printStream.println("<<<<<");
    }

    public static void dumpCursor(Cursor cursor, StringBuilder stringBuilder) {
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(">>>>> Dumping cursor ");
        stringBuilder2.append(cursor);
        stringBuilder2.append(IOUtils.LINE_SEPARATOR_UNIX);
        stringBuilder.append(stringBuilder2.toString());
        if (cursor != null) {
            int position = cursor.getPosition();
            cursor.moveToPosition(-1);
            while (cursor.moveToNext()) {
                dumpCurrentRow(cursor, stringBuilder);
            }
            cursor.moveToPosition(position);
        }
        stringBuilder.append("<<<<<\n");
    }

    public static String dumpCursorToString(Cursor cursor) {
        StringBuilder stringBuilder = new StringBuilder();
        dumpCursor(cursor, stringBuilder);
        return stringBuilder.toString();
    }

    public static void dumpCurrentRow(Cursor cursor) {
        dumpCurrentRow(cursor, System.out);
    }

    public static void dumpCurrentRow(net.sqlcipher.Cursor r6, java.io.PrintStream r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r6.getColumnNames();
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "";
        r1.append(r2);
        r2 = r6.getPosition();
        r1.append(r2);
        r2 = " {";
        r1.append(r2);
        r1 = r1.toString();
        r7.println(r1);
        r1 = r0.length;
        r2 = 0;
    L_0x0023:
        if (r2 >= r1) goto L_0x004d;
    L_0x0025:
        r3 = r6.getString(r2);	 Catch:{ SQLiteException -> 0x002a }
        goto L_0x002c;
    L_0x002a:
        r3 = "<unprintable>";
    L_0x002c:
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "   ";
        r4.append(r5);
        r5 = r0[r2];
        r4.append(r5);
        r5 = 61;
        r4.append(r5);
        r4.append(r3);
        r3 = r4.toString();
        r7.println(r3);
        r2 = r2 + 1;
        goto L_0x0023;
    L_0x004d:
        r6 = "}";
        r7.println(r6);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.DatabaseUtils.dumpCurrentRow(net.sqlcipher.Cursor, java.io.PrintStream):void");
    }

    public static void dumpCurrentRow(net.sqlcipher.Cursor r6, java.lang.StringBuilder r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r6.getColumnNames();
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "";
        r1.append(r2);
        r2 = r6.getPosition();
        r1.append(r2);
        r2 = " {\n";
        r1.append(r2);
        r1 = r1.toString();
        r7.append(r1);
        r1 = r0.length;
        r2 = 0;
    L_0x0023:
        if (r2 >= r1) goto L_0x0052;
    L_0x0025:
        r3 = r6.getString(r2);	 Catch:{ SQLiteException -> 0x002a }
        goto L_0x002c;
    L_0x002a:
        r3 = "<unprintable>";
    L_0x002c:
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "   ";
        r4.append(r5);
        r5 = r0[r2];
        r4.append(r5);
        r5 = 61;
        r4.append(r5);
        r4.append(r3);
        r3 = "\n";
        r4.append(r3);
        r3 = r4.toString();
        r7.append(r3);
        r2 = r2 + 1;
        goto L_0x0023;
    L_0x0052:
        r6 = "}\n";
        r7.append(r6);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: net.sqlcipher.DatabaseUtils.dumpCurrentRow(net.sqlcipher.Cursor, java.lang.StringBuilder):void");
    }

    public static String dumpCurrentRowToString(Cursor cursor) {
        StringBuilder stringBuilder = new StringBuilder();
        dumpCurrentRow(cursor, stringBuilder);
        return stringBuilder.toString();
    }

    public static void cursorStringToContentValues(Cursor cursor, String str, ContentValues contentValues) {
        cursorStringToContentValues(cursor, str, contentValues, str);
    }

    public static void cursorStringToInsertHelper(Cursor cursor, String str, InsertHelper insertHelper, int i) {
        insertHelper.bind(i, cursor.getString(cursor.getColumnIndexOrThrow(str)));
    }

    public static void cursorStringToContentValues(Cursor cursor, String str, ContentValues contentValues, String str2) {
        contentValues.put(str2, cursor.getString(cursor.getColumnIndexOrThrow(str)));
    }

    public static void cursorIntToContentValues(Cursor cursor, String str, ContentValues contentValues) {
        cursorIntToContentValues(cursor, str, contentValues, str);
    }

    public static void cursorIntToContentValues(Cursor cursor, String str, ContentValues contentValues, String str2) {
        str = cursor.getColumnIndex(str);
        if (cursor.isNull(str)) {
            contentValues.put(str2, null);
        } else {
            contentValues.put(str2, Integer.valueOf(cursor.getInt(str)));
        }
    }

    public static void cursorLongToContentValues(Cursor cursor, String str, ContentValues contentValues) {
        cursorLongToContentValues(cursor, str, contentValues, str);
    }

    public static void cursorLongToContentValues(Cursor cursor, String str, ContentValues contentValues, String str2) {
        str = cursor.getColumnIndex(str);
        if (cursor.isNull(str)) {
            contentValues.put(str2, null);
        } else {
            contentValues.put(str2, Long.valueOf(cursor.getLong(str)));
        }
    }

    public static void cursorDoubleToCursorValues(Cursor cursor, String str, ContentValues contentValues) {
        cursorDoubleToContentValues(cursor, str, contentValues, str);
    }

    public static void cursorDoubleToContentValues(Cursor cursor, String str, ContentValues contentValues, String str2) {
        str = cursor.getColumnIndex(str);
        if (cursor.isNull(str)) {
            contentValues.put(str2, null);
        } else {
            contentValues.put(str2, Double.valueOf(cursor.getDouble(str)));
        }
    }

    public static void cursorRowToContentValues(Cursor cursor, ContentValues contentValues) {
        AbstractWindowedCursor abstractWindowedCursor = cursor instanceof AbstractWindowedCursor ? (AbstractWindowedCursor) cursor : null;
        String[] columnNames = cursor.getColumnNames();
        int length = columnNames.length;
        int i = 0;
        while (i < length) {
            if (abstractWindowedCursor == null || !abstractWindowedCursor.isBlob(i)) {
                contentValues.put(columnNames[i], cursor.getString(i));
            } else {
                contentValues.put(columnNames[i], cursor.getBlob(i));
            }
            i++;
        }
    }

    public static long queryNumEntries(SQLiteDatabase sQLiteDatabase, String str) {
        long j = sQLiteDatabase;
        sQLiteDatabase = j.query(str, countProjection, null, null, null, null, null);
        try {
            sQLiteDatabase.moveToFirst();
            j = sQLiteDatabase.getLong(null);
            return j;
        } finally {
            sQLiteDatabase.close();
        }
    }

    public static long longForQuery(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) {
        sQLiteDatabase = sQLiteDatabase.compileStatement(str);
        try {
            str = longForQuery(sQLiteDatabase, strArr);
            return str;
        } finally {
            sQLiteDatabase.close();
        }
    }

    public static long longForQuery(SQLiteStatement sQLiteStatement, String[] strArr) {
        if (strArr != null) {
            int length = strArr.length;
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                bindObjectToProgram(sQLiteStatement, i2, strArr[i]);
                i = i2;
            }
        }
        return sQLiteStatement.simpleQueryForLong();
    }

    public static String stringForQuery(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) {
        sQLiteDatabase = sQLiteDatabase.compileStatement(str);
        try {
            str = stringForQuery(sQLiteDatabase, strArr);
            return str;
        } finally {
            sQLiteDatabase.close();
        }
    }

    public static String stringForQuery(SQLiteStatement sQLiteStatement, String[] strArr) {
        if (strArr != null) {
            int length = strArr.length;
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                bindObjectToProgram(sQLiteStatement, i2, strArr[i]);
                i = i2;
            }
        }
        return sQLiteStatement.simpleQueryForString();
    }

    public static void cursorStringToContentValuesIfPresent(Cursor cursor, ContentValues contentValues, String str) {
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow(str);
        if (!cursor.isNull(columnIndexOrThrow)) {
            contentValues.put(str, cursor.getString(columnIndexOrThrow));
        }
    }

    public static void cursorLongToContentValuesIfPresent(Cursor cursor, ContentValues contentValues, String str) {
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow(str);
        if (!cursor.isNull(columnIndexOrThrow)) {
            contentValues.put(str, Long.valueOf(cursor.getLong(columnIndexOrThrow)));
        }
    }

    public static void cursorShortToContentValuesIfPresent(Cursor cursor, ContentValues contentValues, String str) {
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow(str);
        if (!cursor.isNull(columnIndexOrThrow)) {
            contentValues.put(str, Short.valueOf(cursor.getShort(columnIndexOrThrow)));
        }
    }

    public static void cursorIntToContentValuesIfPresent(Cursor cursor, ContentValues contentValues, String str) {
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow(str);
        if (!cursor.isNull(columnIndexOrThrow)) {
            contentValues.put(str, Integer.valueOf(cursor.getInt(columnIndexOrThrow)));
        }
    }

    public static void cursorFloatToContentValuesIfPresent(Cursor cursor, ContentValues contentValues, String str) {
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow(str);
        if (!cursor.isNull(columnIndexOrThrow)) {
            contentValues.put(str, Float.valueOf(cursor.getFloat(columnIndexOrThrow)));
        }
    }

    public static void cursorDoubleToContentValuesIfPresent(Cursor cursor, ContentValues contentValues, String str) {
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow(str);
        if (!cursor.isNull(columnIndexOrThrow)) {
            contentValues.put(str, Double.valueOf(cursor.getDouble(columnIndexOrThrow)));
        }
    }

    public static void cursorFillWindow(Cursor cursor, int i, CursorWindow cursorWindow) {
        if (i < 0) {
            return;
        }
        if (i < cursor.getCount()) {
            int position = cursor.getPosition();
            int columnCount = cursor.getColumnCount();
            cursorWindow.clear();
            cursorWindow.setStartPosition(i);
            cursorWindow.setNumColumns(columnCount);
            if (cursor.moveToPosition(i)) {
                while (cursorWindow.allocRow()) {
                    for (int i2 = 0; i2 < columnCount; i2++) {
                        boolean putNull;
                        int type = cursor.getType(i2);
                        if (type == 0) {
                            putNull = cursorWindow.putNull(i, i2);
                        } else if (type == 1) {
                            putNull = cursorWindow.putLong(cursor.getLong(i2), i, i2);
                        } else if (type == 2) {
                            putNull = cursorWindow.putDouble(cursor.getDouble(i2), i, i2);
                        } else if (type != 4) {
                            String string = cursor.getString(i2);
                            if (string != null) {
                                putNull = cursorWindow.putString(string, i, i2);
                            } else {
                                putNull = cursorWindow.putNull(i, i2);
                            }
                        } else {
                            byte[] blob = cursor.getBlob(i2);
                            if (blob != null) {
                                putNull = cursorWindow.putBlob(blob, i, i2);
                            } else {
                                putNull = cursorWindow.putNull(i, i2);
                            }
                        }
                        if (!putNull) {
                            cursorWindow.freeLastRow();
                            break;
                        }
                    }
                    i++;
                    if (!cursor.moveToNext()) {
                        break;
                    }
                }
            }
            cursor.moveToPosition(position);
        }
    }
}
