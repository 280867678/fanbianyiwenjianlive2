package com.slzhibo.library.utils.litepal.tablemanager;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.litepal.exceptions.DatabaseGenerateException;
import com.slzhibo.library.utils.litepal.tablemanager.model.AssociationsModel;
import com.slzhibo.library.utils.litepal.tablemanager.model.ColumnModel;
import com.slzhibo.library.utils.litepal.tablemanager.model.GenericModel;
import com.slzhibo.library.utils.litepal.util.BaseUtility;
import com.slzhibo.library.utils.litepal.util.Const.TableSchema;
import com.slzhibo.library.utils.litepal.util.DBUtility;
import com.slzhibo.library.utils.litepal.util.LitePalLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;

public abstract class AssociationCreator extends Generator {
    protected abstract void createOrUpgradeTable(SQLiteDatabase sQLiteDatabase, boolean z);

    protected void addOrUpdateAssociation(SQLiteDatabase sQLiteDatabase, boolean z) {
        addAssociations(getAllAssociations(), sQLiteDatabase, z);
    }

    protected String generateCreateTableSQL(String str, List<ColumnModel> list, boolean z) {
        StringBuilder stringBuilder = new StringBuilder("create table ");
        stringBuilder.append(str);
        stringBuilder.append(" (");
        if (z) {
            stringBuilder.append("id integer primary key autoincrement,");
        }
        if (isContainsOnlyIdField(list) != null) {
            stringBuilder.deleteCharAt(stringBuilder.length() - true);
        }
        str = null;
        for (ColumnModel columnModel : list) {
            if (!columnModel.isIdColumn()) {
                if (str != null) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append(columnModel.getColumnName());
                stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                stringBuilder.append(columnModel.getColumnType());
                if (columnModel.isNullable() == null) {
                    stringBuilder.append(" not null");
                }
                if (columnModel.isUnique() != null) {
                    stringBuilder.append(" unique");
                }
                str = columnModel.getDefaultValue();
                if (!TextUtils.isEmpty(str)) {
                    stringBuilder.append(" default ");
                    stringBuilder.append(str);
                }
                str = true;
            }
        }
        stringBuilder.append(")");
        str = new StringBuilder();
        str.append("create table sql is >> ");
        str.append(stringBuilder);
        LitePalLog.d(Generator.TAG, str.toString());
        return stringBuilder.toString();
    }

    protected String generateDropTableSQL(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("drop table if exists ");
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    protected String generateAddColumnSQL(String str, ColumnModel columnModel) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("alter table ");
        stringBuilder.append(str);
        stringBuilder.append(" add column ");
        stringBuilder.append(columnModel.getColumnName());
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuilder.append(columnModel.getColumnType());
        if (columnModel.isNullable() == null) {
            stringBuilder.append(" not null");
        }
        if (columnModel.isUnique() != null) {
            stringBuilder.append(" unique");
        }
        str = columnModel.getDefaultValue();
        String str2 = " default ";
        if (!TextUtils.isEmpty(str)) {
            stringBuilder.append(str2);
            stringBuilder.append(str);
        } else if (!columnModel.isNullable()) {
            if ("integer".equalsIgnoreCase(columnModel.getColumnType())) {
                str = "0";
            } else {
                if ("text".equalsIgnoreCase(columnModel.getColumnType())) {
                    str = "''";
                } else {
                    if ("real".equalsIgnoreCase(columnModel.getColumnType()) != null) {
                        str = "0.0";
                    }
                }
            }
            stringBuilder.append(str2);
            stringBuilder.append(str);
        }
        str = new StringBuilder();
        str.append("add column sql is >> ");
        str.append(stringBuilder);
        LitePalLog.d(Generator.TAG, str.toString());
        return stringBuilder.toString();
    }

    protected boolean isForeignKeyColumnFormat(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String toLowerCase = str.toLowerCase(Locale.US);
        String str2 = TransferTable.COLUMN_ID;
        if (toLowerCase.endsWith(str2) && str.equalsIgnoreCase(str2) == null) {
            return true;
        }
        return false;
    }

    protected void giveTableSchemaACopy(String str, int i, SQLiteDatabase sQLiteDatabase) {
        StringBuilder stringBuilder = new StringBuilder("select * from ");
        String str2 = TableSchema.TABLE_NAME;
        stringBuilder.append(str2);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("giveTableSchemaACopy SQL is >> ");
        stringBuilder2.append(stringBuilder);
        LitePalLog.d(Generator.TAG, stringBuilder2.toString());
        Cursor cursor = null;
        try {
            Cursor rawQuery = sQLiteDatabase.rawQuery(stringBuilder.toString(), null);
            try {
                if (isNeedtoGiveACopy(rawQuery, str)) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("name", BaseUtility.changeCase(str));
                    contentValues.put("type", Integer.valueOf(i));
                    sQLiteDatabase.insert(str2, null, contentValues);
                }
                if (rawQuery != null) {
                    rawQuery.close();
                }
            } catch (Exception e) {
                str = e;
                cursor = rawQuery;
                try {
                    str.printStackTrace();
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (Throwable th) {
                    str = th;
                    rawQuery = cursor;
                    if (rawQuery != null) {
                        rawQuery.close();
                    }
                    throw str;
                }
            } catch (Throwable th2) {
                str = th2;
                if (rawQuery != null) {
                    rawQuery.close();
                }
                throw str;
            }
        } catch (Exception e2) {
            str = e2;
            str.printStackTrace();
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    private boolean isNeedtoGiveACopy(Cursor cursor, String str) {
        return (isValueExists(cursor, str) == null && isSpecialTable(str) == null) ? true : null;
    }

    private boolean isValueExists(Cursor cursor, String str) {
        if (cursor.moveToFirst()) {
            while (!cursor.getString(cursor.getColumnIndexOrThrow("name")).equalsIgnoreCase(str)) {
                if (!cursor.moveToNext()) {
                }
            }
            return true;
        }
        return null;
    }

    private boolean isSpecialTable(String str) {
        return TableSchema.TABLE_NAME.equalsIgnoreCase(str);
    }

    private void addAssociations(Collection<AssociationsModel> collection, SQLiteDatabase sQLiteDatabase, boolean z) {
        for (AssociationsModel associationsModel : collection) {
            if (2 != associationsModel.getAssociationType()) {
                if (1 != associationsModel.getAssociationType()) {
                    if (3 == associationsModel.getAssociationType()) {
                        createIntermediateTable(associationsModel.getTableName(), associationsModel.getAssociatedTableName(), sQLiteDatabase, z);
                    }
                }
            }
            addForeignKeyColumn(associationsModel.getTableName(), associationsModel.getAssociatedTableName(), associationsModel.getTableHoldsForeignKey(), sQLiteDatabase);
        }
        collection = getGenericModels().iterator();
        while (collection.hasNext()) {
            createGenericTable((GenericModel) collection.next(), sQLiteDatabase, z);
        }
    }

    private void createIntermediateTable(String str, String str2, SQLiteDatabase sQLiteDatabase, boolean z) {
        List arrayList = new ArrayList();
        ColumnModel columnModel = new ColumnModel();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        String str3 = TransferTable.COLUMN_ID;
        stringBuilder.append(str3);
        columnModel.setColumnName(stringBuilder.toString());
        String str4 = "integer";
        columnModel.setColumnType(str4);
        ColumnModel columnModel2 = new ColumnModel();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str2);
        stringBuilder2.append(str3);
        columnModel2.setColumnName(stringBuilder2.toString());
        columnModel2.setColumnType(str4);
        arrayList.add(columnModel);
        arrayList.add(columnModel2);
        str = DBUtility.getIntermediateTableName(str, str2);
        str2 = new ArrayList();
        if (!DBUtility.isTableExists(str, sQLiteDatabase)) {
            str2.add(generateCreateTableSQL(str, arrayList, false));
        } else if (z) {
            str2.add(generateDropTableSQL(str));
            str2.add(generateCreateTableSQL(str, arrayList, false));
        }
        execute(str2, sQLiteDatabase);
        giveTableSchemaACopy(str, 1, sQLiteDatabase);
    }

    private void createGenericTable(GenericModel genericModel, SQLiteDatabase sQLiteDatabase, boolean z) {
        String tableName = genericModel.getTableName();
        String valueColumnName = genericModel.getValueColumnName();
        String valueColumnType = genericModel.getValueColumnType();
        genericModel = genericModel.getValueIdColumnName();
        List arrayList = new ArrayList();
        ColumnModel columnModel = new ColumnModel();
        columnModel.setColumnName(valueColumnName);
        columnModel.setColumnType(valueColumnType);
        ColumnModel columnModel2 = new ColumnModel();
        columnModel2.setColumnName(genericModel);
        columnModel2.setColumnType("integer");
        arrayList.add(columnModel);
        arrayList.add(columnModel2);
        genericModel = new ArrayList();
        if (!DBUtility.isTableExists(tableName, sQLiteDatabase)) {
            genericModel.add(generateCreateTableSQL(tableName, arrayList, false));
        } else if (z) {
            genericModel.add(generateDropTableSQL(tableName));
            genericModel.add(generateCreateTableSQL(tableName, arrayList, false));
        }
        execute(genericModel, sQLiteDatabase);
        giveTableSchemaACopy(tableName, 2, sQLiteDatabase);
    }

    protected void addForeignKeyColumn(String str, String str2, String str3, SQLiteDatabase sQLiteDatabase) {
        boolean isTableExists = DBUtility.isTableExists(str, sQLiteDatabase);
        String str4 = DatabaseGenerateException.TABLE_DOES_NOT_EXIST;
        if (!isTableExists) {
            str3 = new StringBuilder();
            str3.append(str4);
            str3.append(str);
            throw new DatabaseGenerateException(str3.toString());
        } else if (DBUtility.isTableExists(str2, sQLiteDatabase)) {
            String str5 = null;
            if (str.equals(str3)) {
                str5 = getForeignKeyColumnName(str2);
            } else if (str2.equals(str3) != null) {
                str5 = getForeignKeyColumnName(str);
            }
            if (DBUtility.isColumnExists(str5, str3, sQLiteDatabase) == null) {
                str = new ColumnModel();
                str.setColumnName(str5);
                str.setColumnType("integer");
                str2 = new ArrayList();
                str2.add(generateAddColumnSQL(str3, str));
                execute(str2, sQLiteDatabase);
                return;
            }
            str = new StringBuilder();
            str.append("column ");
            str.append(str5);
            str.append(" is already exist, no need to add one");
            LitePalLog.d(Generator.TAG, str.toString());
        } else {
            str3 = new StringBuilder();
            str3.append(str4);
            str3.append(str2);
            throw new DatabaseGenerateException(str3.toString());
        }
    }

    private boolean isContainsOnlyIdField(List<ColumnModel> list) {
        if (list.size() == 0 || ((list.size() == 1 && isIdColumn(((ColumnModel) list.get(0)).getColumnName())) || (list.size() == 2 && isIdColumn(((ColumnModel) list.get(0)).getColumnName()) && isIdColumn(((ColumnModel) list.get(1)).getColumnName()) != null))) {
            return true;
        }
        return false;
    }
}
