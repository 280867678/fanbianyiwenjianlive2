package com.slzhibo.library.utils.litepal.util;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.slzhibo.library.utils.litepal.exceptions.DatabaseGenerateException;
import com.slzhibo.library.utils.litepal.tablemanager.model.ColumnModel;
import com.slzhibo.library.utils.litepal.tablemanager.model.TableModel;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DBUtility {
    private static final String KEYWORDS_COLUMN_SUFFIX = "_lpcolumn";
    private static final String REG_COLLECTION = "\\s+(not\\s+)?(in)\\s*\\(";
    private static final String REG_FUZZY = "\\s+(not\\s+)?(like|between)\\s+";
    private static final String REG_OPERATOR = "\\s*(=|!=|<>|<|>)";
    private static final String SQLITE_KEYWORDS = ",abort,add,after,all,alter,and,as,asc,autoincrement,before,begin,between,by,cascade,check,collate,column,commit,conflict,constraint,create,cross,database,deferrable,deferred,delete,desc,distinct,drop,each,end,escape,except,exclusive,exists,foreign,from,glob,group,having,in,index,inner,insert,intersect,into,is,isnull,join,like,limit,match,natural,not,notnull,null,of,offset,on,or,order,outer,plan,pragma,primary,query,raise,references,regexp,reindex,release,rename,replace,restrict,right,rollback,row,savepoint,select,set,table,temp,temporary,then,to,transaction,trigger,union,unique,update,using,vacuum,values,view,virtual,when,where,";
    private static final String TAG = "DBUtility";

    public static boolean isGenericTable(java.lang.String r9, android.database.sqlite.SQLiteDatabase r10) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: Can't find block by offset: 0x0061 in list []
	at jadx.core.utils.BlockUtils.getBlockByOffset(BlockUtils.java:43)
	at jadx.core.dex.instructions.IfNode.initBlocks(IfNode.java:60)
	at jadx.core.dex.visitors.blocksmaker.BlockFinish.initBlocksInIfNodes(BlockFinish.java:48)
	at jadx.core.dex.visitors.blocksmaker.BlockFinish.visit(BlockFinish.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = android.text.TextUtils.isEmpty(r9);
        if (r0 != 0) goto L_0x0061;
    L_0x0006:
        r0 = "[0-9a-zA-Z]+_[0-9a-zA-Z]+";
        r0 = r9.matches(r0);
        if (r0 == 0) goto L_0x0061;
    L_0x000e:
        r0 = 0;
        r2 = "table_schema";	 Catch:{ Exception -> 0x0051, all -> 0x004f }
        r3 = 0;	 Catch:{ Exception -> 0x0051, all -> 0x004f }
        r4 = 0;	 Catch:{ Exception -> 0x0051, all -> 0x004f }
        r5 = 0;	 Catch:{ Exception -> 0x0051, all -> 0x004f }
        r6 = 0;	 Catch:{ Exception -> 0x0051, all -> 0x004f }
        r7 = 0;	 Catch:{ Exception -> 0x0051, all -> 0x004f }
        r8 = 0;	 Catch:{ Exception -> 0x0051, all -> 0x004f }
        r1 = r10;	 Catch:{ Exception -> 0x0051, all -> 0x004f }
        r0 = r1.query(r2, r3, r4, r5, r6, r7, r8);	 Catch:{ Exception -> 0x0051, all -> 0x004f }
        r10 = r0.moveToFirst();	 Catch:{ Exception -> 0x0051, all -> 0x004f }
        if (r10 == 0) goto L_0x004c;	 Catch:{ Exception -> 0x0051, all -> 0x004f }
    L_0x0022:
        r10 = "name";	 Catch:{ Exception -> 0x0051, all -> 0x004f }
        r10 = r0.getColumnIndexOrThrow(r10);	 Catch:{ Exception -> 0x0051, all -> 0x004f }
        r10 = r0.getString(r10);	 Catch:{ Exception -> 0x0051, all -> 0x004f }
        r10 = r9.equalsIgnoreCase(r10);	 Catch:{ Exception -> 0x0051, all -> 0x004f }
        if (r10 == 0) goto L_0x0046;	 Catch:{ Exception -> 0x0051, all -> 0x004f }
    L_0x0032:
        r9 = "type";	 Catch:{ Exception -> 0x0051, all -> 0x004f }
        r9 = r0.getColumnIndexOrThrow(r9);	 Catch:{ Exception -> 0x0051, all -> 0x004f }
        r9 = r0.getInt(r9);	 Catch:{ Exception -> 0x0051, all -> 0x004f }
        r10 = 2;
        if (r9 != r10) goto L_0x004c;
    L_0x003f:
        r9 = 1;
        if (r0 == 0) goto L_0x0045;
    L_0x0042:
        r0.close();
    L_0x0045:
        return r9;
    L_0x0046:
        r10 = r0.moveToNext();	 Catch:{ Exception -> 0x0051, all -> 0x004f }
        if (r10 != 0) goto L_0x0022;
    L_0x004c:
        if (r0 == 0) goto L_0x0061;
    L_0x004e:
        goto L_0x0057;
    L_0x004f:
        r9 = move-exception;
        goto L_0x005b;
    L_0x0051:
        r9 = move-exception;
        r9.printStackTrace();	 Catch:{ Exception -> 0x0051, all -> 0x004f }
        if (r0 == 0) goto L_0x0061;
    L_0x0057:
        r0.close();
        goto L_0x0061;
    L_0x005b:
        if (r0 == 0) goto L_0x0060;
    L_0x005d:
        r0.close();
    L_0x0060:
        throw r9;
    L_0x0061:
        r9 = 0;
        return r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.litepal.util.DBUtility.isGenericTable(java.lang.String, android.database.sqlite.SQLiteDatabase):boolean");
    }

    public static boolean isIntermediateTable(java.lang.String r9, android.database.sqlite.SQLiteDatabase r10) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: Can't find block by offset: 0x0060 in list []
	at jadx.core.utils.BlockUtils.getBlockByOffset(BlockUtils.java:43)
	at jadx.core.dex.instructions.IfNode.initBlocks(IfNode.java:60)
	at jadx.core.dex.visitors.blocksmaker.BlockFinish.initBlocksInIfNodes(BlockFinish.java:48)
	at jadx.core.dex.visitors.blocksmaker.BlockFinish.visit(BlockFinish.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = android.text.TextUtils.isEmpty(r9);
        if (r0 != 0) goto L_0x0060;
    L_0x0006:
        r0 = "[0-9a-zA-Z]+_[0-9a-zA-Z]+";
        r0 = r9.matches(r0);
        if (r0 == 0) goto L_0x0060;
    L_0x000e:
        r0 = 0;
        r2 = "table_schema";	 Catch:{ Exception -> 0x0050, all -> 0x004e }
        r3 = 0;	 Catch:{ Exception -> 0x0050, all -> 0x004e }
        r4 = 0;	 Catch:{ Exception -> 0x0050, all -> 0x004e }
        r5 = 0;	 Catch:{ Exception -> 0x0050, all -> 0x004e }
        r6 = 0;	 Catch:{ Exception -> 0x0050, all -> 0x004e }
        r7 = 0;	 Catch:{ Exception -> 0x0050, all -> 0x004e }
        r8 = 0;	 Catch:{ Exception -> 0x0050, all -> 0x004e }
        r1 = r10;	 Catch:{ Exception -> 0x0050, all -> 0x004e }
        r0 = r1.query(r2, r3, r4, r5, r6, r7, r8);	 Catch:{ Exception -> 0x0050, all -> 0x004e }
        r10 = r0.moveToFirst();	 Catch:{ Exception -> 0x0050, all -> 0x004e }
        if (r10 == 0) goto L_0x004b;	 Catch:{ Exception -> 0x0050, all -> 0x004e }
    L_0x0022:
        r10 = "name";	 Catch:{ Exception -> 0x0050, all -> 0x004e }
        r10 = r0.getColumnIndexOrThrow(r10);	 Catch:{ Exception -> 0x0050, all -> 0x004e }
        r10 = r0.getString(r10);	 Catch:{ Exception -> 0x0050, all -> 0x004e }
        r10 = r9.equalsIgnoreCase(r10);	 Catch:{ Exception -> 0x0050, all -> 0x004e }
        if (r10 == 0) goto L_0x0045;	 Catch:{ Exception -> 0x0050, all -> 0x004e }
    L_0x0032:
        r9 = "type";	 Catch:{ Exception -> 0x0050, all -> 0x004e }
        r9 = r0.getColumnIndexOrThrow(r9);	 Catch:{ Exception -> 0x0050, all -> 0x004e }
        r9 = r0.getInt(r9);	 Catch:{ Exception -> 0x0050, all -> 0x004e }
        r10 = 1;
        if (r9 != r10) goto L_0x004b;
    L_0x003f:
        if (r0 == 0) goto L_0x0044;
    L_0x0041:
        r0.close();
    L_0x0044:
        return r10;
    L_0x0045:
        r10 = r0.moveToNext();	 Catch:{ Exception -> 0x0050, all -> 0x004e }
        if (r10 != 0) goto L_0x0022;
    L_0x004b:
        if (r0 == 0) goto L_0x0060;
    L_0x004d:
        goto L_0x0056;
    L_0x004e:
        r9 = move-exception;
        goto L_0x005a;
    L_0x0050:
        r9 = move-exception;
        r9.printStackTrace();	 Catch:{ Exception -> 0x0050, all -> 0x004e }
        if (r0 == 0) goto L_0x0060;
    L_0x0056:
        r0.close();
        goto L_0x0060;
    L_0x005a:
        if (r0 == 0) goto L_0x005f;
    L_0x005c:
        r0.close();
    L_0x005f:
        throw r9;
    L_0x0060:
        r9 = 0;
        return r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.litepal.util.DBUtility.isIntermediateTable(java.lang.String, android.database.sqlite.SQLiteDatabase):boolean");
    }

    private DBUtility() {
    }

    public static String getTableNameByClassName(String str) {
        if (TextUtils.isEmpty(str) || '.' == str.charAt(str.length() - 1)) {
            return null;
        }
        return str.substring(str.lastIndexOf(".") + 1);
    }

    public static List<String> getTableNameListByClassNameList(List<String> list) {
        List<String> arrayList = new ArrayList();
        if (!(list == null || list.isEmpty())) {
            for (String tableNameByClassName : list) {
                arrayList.add(getTableNameByClassName(tableNameByClassName));
            }
        }
        return arrayList;
    }

    public static String getTableNameByForeignColumn(String str) {
        if (TextUtils.isEmpty(str) || !str.toLowerCase(Locale.US).endsWith(TransferTable.COLUMN_ID)) {
            return null;
        }
        return str.substring(0, str.length() - 3);
    }

    public static String getIntermediateTableName(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        String str3 = "_";
        StringBuilder stringBuilder;
        if (str.toLowerCase(Locale.US).compareTo(str2.toLowerCase(Locale.US)) <= 0) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(str3);
            stringBuilder.append(str2);
            str = stringBuilder.toString();
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(str3);
            stringBuilder.append(str);
            str = stringBuilder.toString();
        }
        return str;
    }

    public static String getGenericTableName(String str, String str2) {
        str = getTableNameByClassName(str);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append("_");
        stringBuilder.append(str2);
        return BaseUtility.changeCase(stringBuilder.toString());
    }

    public static String getGenericValueIdColumnName(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getTableNameByClassName(str));
        stringBuilder.append(TransferTable.COLUMN_ID);
        return BaseUtility.changeCase(stringBuilder.toString());
    }

    public static String getM2MSelfRefColumnName(Field field) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(field.getName());
        stringBuilder.append(TransferTable.COLUMN_ID);
        return BaseUtility.changeCase(stringBuilder.toString());
    }

    public static boolean isTableExists(String str, SQLiteDatabase sQLiteDatabase) {
        try {
            return BaseUtility.containsIgnoreCases(findAllTableNames(sQLiteDatabase), str);
        } catch (String str2) {
            str2.printStackTrace();
            return null;
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean isColumnExists(java.lang.String r4, java.lang.String r5, android.database.sqlite.SQLiteDatabase r6) {
        /*
        r0 = android.text.TextUtils.isEmpty(r4);
        r1 = 0;
        if (r0 != 0) goto L_0x005d;
    L_0x0007:
        r0 = android.text.TextUtils.isEmpty(r5);
        if (r0 == 0) goto L_0x000e;
    L_0x000d:
        goto L_0x005d;
    L_0x000e:
        r0 = 0;
        r2 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x004f }
        r2.<init>();	 Catch:{ Exception -> 0x004f }
        r3 = "pragma table_info(";
        r2.append(r3);	 Catch:{ Exception -> 0x004f }
        r2.append(r5);	 Catch:{ Exception -> 0x004f }
        r5 = ")";
        r2.append(r5);	 Catch:{ Exception -> 0x004f }
        r5 = r2.toString();	 Catch:{ Exception -> 0x004f }
        r0 = r6.rawQuery(r5, r0);	 Catch:{ Exception -> 0x004f }
        r5 = r0.moveToFirst();	 Catch:{ Exception -> 0x004f }
        if (r5 == 0) goto L_0x0047;
    L_0x002f:
        r5 = "name";
        r5 = r0.getColumnIndexOrThrow(r5);	 Catch:{ Exception -> 0x004f }
        r5 = r0.getString(r5);	 Catch:{ Exception -> 0x004f }
        r5 = r4.equalsIgnoreCase(r5);	 Catch:{ Exception -> 0x004f }
        if (r5 == 0) goto L_0x0041;
    L_0x003f:
        r1 = 1;
        goto L_0x0047;
    L_0x0041:
        r5 = r0.moveToNext();	 Catch:{ Exception -> 0x004f }
        if (r5 != 0) goto L_0x002f;
    L_0x0047:
        if (r0 == 0) goto L_0x0056;
    L_0x0049:
        r0.close();
        goto L_0x0056;
    L_0x004d:
        r4 = move-exception;
        goto L_0x0057;
    L_0x004f:
        r4 = move-exception;
        r4.printStackTrace();	 Catch:{ all -> 0x004d }
        if (r0 == 0) goto L_0x0056;
    L_0x0055:
        goto L_0x0049;
    L_0x0056:
        return r1;
    L_0x0057:
        if (r0 == 0) goto L_0x005c;
    L_0x0059:
        r0.close();
    L_0x005c:
        throw r4;
    L_0x005d:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.litepal.util.DBUtility.isColumnExists(java.lang.String, java.lang.String, android.database.sqlite.SQLiteDatabase):boolean");
    }

    public static List<String> findAllTableNames(SQLiteDatabase sQLiteDatabase) {
        List<String> arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = sQLiteDatabase.rawQuery("select * from sqlite_master where type = ?", new String[]{"table"});
            if (cursor.moveToFirst() != null) {
                do {
                    sQLiteDatabase = cursor.getString(cursor.getColumnIndexOrThrow("tbl_name"));
                    if (!arrayList.contains(sQLiteDatabase)) {
                        arrayList.add(sQLiteDatabase);
                    }
                } while (cursor.moveToNext() != null);
            }
            if (cursor != null) {
                cursor.close();
            }
            return arrayList;
        } catch (SQLiteDatabase sQLiteDatabase2) {
            sQLiteDatabase2.printStackTrace();
            throw new DatabaseGenerateException(sQLiteDatabase2.getMessage());
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    public static TableModel findPragmaTableInfo(String str, SQLiteDatabase sQLiteDatabase) {
        if (isTableExists(str, sQLiteDatabase)) {
            List findUniqueColumns = findUniqueColumns(str, sQLiteDatabase);
            TableModel tableModel = new TableModel();
            tableModel.setTableName(str);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("pragma table_info(");
            stringBuilder.append(str);
            stringBuilder.append(")");
            str = stringBuilder.toString();
            Cursor cursor = null;
            try {
                cursor = sQLiteDatabase.rawQuery(str, null);
                if (cursor.moveToFirst() != null) {
                    do {
                        str = new ColumnModel();
                        sQLiteDatabase = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                        String string = cursor.getString(cursor.getColumnIndexOrThrow("type"));
                        boolean z = true;
                        if (cursor.getInt(cursor.getColumnIndexOrThrow("notnull")) == 1) {
                            z = false;
                        }
                        boolean contains = findUniqueColumns.contains(sQLiteDatabase);
                        String string2 = cursor.getString(cursor.getColumnIndexOrThrow("dflt_value"));
                        str.setColumnName(sQLiteDatabase);
                        str.setColumnType(string);
                        str.setNullable(z);
                        str.setUnique(contains);
                        sQLiteDatabase = "";
                        if (string2 != null) {
                            sQLiteDatabase = string2.replace("'", sQLiteDatabase);
                        }
                        str.setDefaultValue(sQLiteDatabase);
                        tableModel.addColumnModel(str);
                    } while (cursor.moveToNext() != null);
                }
                if (cursor != null) {
                    cursor.close();
                }
                return tableModel;
            } catch (String str2) {
                str2.printStackTrace();
                throw new DatabaseGenerateException(str2.getMessage());
            } catch (Throwable th) {
                if (cursor != null) {
                    cursor.close();
                }
            }
        } else {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(DatabaseGenerateException.TABLE_DOES_NOT_EXIST_WHEN_EXECUTING);
            stringBuilder2.append(str2);
            throw new DatabaseGenerateException(stringBuilder2.toString());
        }
    }

    public static List<String> findUniqueColumns(String str, SQLiteDatabase sQLiteDatabase) {
        Cursor cursor;
        String str2 = "name";
        String str3 = ")";
        List<String> arrayList = new ArrayList();
        String[] strArr = null;
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("pragma index_list(");
            stringBuilder.append(str);
            stringBuilder.append(str3);
            str = sQLiteDatabase.rawQuery(stringBuilder.toString(), null);
            try {
                Cursor cursor2;
                if (str.moveToFirst()) {
                    cursor = null;
                    do {
                        try {
                            if (str.getInt(str.getColumnIndexOrThrow("unique")) == 1) {
                                String string = str.getString(str.getColumnIndexOrThrow(str2));
                                StringBuilder stringBuilder2 = new StringBuilder();
                                stringBuilder2.append("pragma index_info(");
                                stringBuilder2.append(string);
                                stringBuilder2.append(str3);
                                cursor = sQLiteDatabase.rawQuery(stringBuilder2.toString(), null);
                                if (cursor.moveToFirst()) {
                                    arrayList.add(cursor.getString(cursor.getColumnIndexOrThrow(str2)));
                                }
                            }
                        } catch (Exception e) {
                            sQLiteDatabase = e;
                        } catch (Throwable th) {
                            sQLiteDatabase = th;
                        }
                    } while (str.moveToNext());
                    cursor2 = cursor;
                }
                if (str != null) {
                    str.close();
                }
                if (cursor2 != null) {
                    cursor2.close();
                }
                return arrayList;
            } catch (Exception e2) {
                sQLiteDatabase = e2;
                cursor = null;
                strArr = str;
                try {
                    sQLiteDatabase.printStackTrace();
                    throw new DatabaseGenerateException(sQLiteDatabase.getMessage());
                } catch (Throwable th2) {
                    sQLiteDatabase = th2;
                    str = strArr;
                    if (str != null) {
                        str.close();
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw sQLiteDatabase;
                }
            } catch (Throwable th3) {
                sQLiteDatabase = th3;
                cursor = null;
                if (str != null) {
                    str.close();
                }
                if (cursor != null) {
                    cursor.close();
                }
                throw sQLiteDatabase;
            }
        } catch (Exception e3) {
            sQLiteDatabase = e3;
            cursor = null;
            sQLiteDatabase.printStackTrace();
            throw new DatabaseGenerateException(sQLiteDatabase.getMessage());
        } catch (Throwable th4) {
            sQLiteDatabase = th4;
            str = null;
            cursor = str;
            if (str != null) {
                str.close();
            }
            if (cursor != null) {
                cursor.close();
            }
            throw sQLiteDatabase;
        }
    }

    public static boolean isFieldNameConflictWithSQLiteKeywords(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String str2 = ",";
        stringBuilder.append(str2);
        stringBuilder.append(str.toLowerCase(Locale.US));
        stringBuilder.append(str2);
        return SQLITE_KEYWORDS.contains(stringBuilder.toString());
    }

    public static String convertToValidColumnName(String str) {
        if (!isFieldNameConflictWithSQLiteKeywords(str)) {
            return str;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(KEYWORDS_COLUMN_SUFFIX);
        return stringBuilder.toString();
    }

    public static String convertWhereClauseToColumnName(String str) {
        CharSequence charSequence = "";
        if (!TextUtils.isEmpty(str)) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("(\\w+\\s*(=|!=|<>|<|>)|\\w+\\s+(not\\s+)?(like|between)\\s+|\\w+\\s+(not\\s+)?(in)\\s*\\()").matcher(str);
                while (matcher.find()) {
                    String group = matcher.group();
                    Object replaceAll = group.replaceAll("(\\s*(=|!=|<>|<|>)|\\s+(not\\s+)?(like|between)\\s+|\\s+(not\\s+)?(in)\\s*\\()", charSequence);
                    group = group.replace(replaceAll, charSequence);
                    String convertToValidColumnName = convertToValidColumnName(replaceAll);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(convertToValidColumnName);
                    stringBuilder.append(group);
                    matcher.appendReplacement(stringBuffer, stringBuilder.toString());
                }
                matcher.appendTail(stringBuffer);
                return stringBuffer.toString();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return str;
    }

    public static String[] convertSelectClauseToValidNames(String[] strArr) {
        if (strArr == null || strArr.length <= 0) {
            return null;
        }
        String[] strArr2 = new String[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            strArr2[i] = convertToValidColumnName(strArr[i]);
        }
        return strArr2;
    }

    public static String convertOrderByClauseToValidName(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str = str.trim().toLowerCase(Locale.US);
        String str2 = ",";
        if (str.contains(str2)) {
            str = str.split(str2);
            StringBuilder stringBuilder = new StringBuilder();
            int length = str.length;
            int i = 0;
            Object obj = null;
            while (i < length) {
                String str3 = str[i];
                if (obj != null) {
                    stringBuilder.append(str2);
                }
                stringBuilder.append(convertOrderByItem(str3));
                i++;
                obj = 1;
            }
            str = stringBuilder.toString();
        } else {
            str = convertOrderByItem(str);
        }
        return str;
    }

    private static String convertOrderByItem(String str) {
        CharSequence charSequence = "asc";
        String str2 = "";
        if (str.endsWith(charSequence)) {
            str = str.replace(charSequence, str2).trim();
            str2 = " asc";
        } else {
            charSequence = "desc";
            if (str.endsWith(charSequence)) {
                str = str.replace(charSequence, str2).trim();
                str2 = " desc";
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(convertToValidColumnName(str));
        stringBuilder.append(str2);
        return stringBuilder.toString();
    }
}
