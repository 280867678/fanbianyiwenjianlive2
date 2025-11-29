package com.slzhibo.library.utils.litepal.tablemanager;

import android.database.sqlite.SQLiteDatabase;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.litepal.parser.LitePalAttr;
import com.slzhibo.library.utils.litepal.tablemanager.model.AssociationsModel;
import com.slzhibo.library.utils.litepal.tablemanager.model.ColumnModel;
import com.slzhibo.library.utils.litepal.tablemanager.model.GenericModel;
import com.slzhibo.library.utils.litepal.tablemanager.model.TableModel;
import com.slzhibo.library.utils.litepal.util.BaseUtility;
import com.slzhibo.library.utils.litepal.util.Const.TableSchema;
import com.slzhibo.library.utils.litepal.util.DBUtility;
import com.slzhibo.library.utils.litepal.util.LitePalLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public abstract class AssociationUpdater extends Creator {
    public static final String TAG = "AssociationUpdater";
    private Collection<AssociationsModel> mAssociationModels;
    protected SQLiteDatabase mDb;

    protected abstract void createOrUpgradeTable(SQLiteDatabase sQLiteDatabase, boolean z);

    protected void addOrUpdateAssociation(SQLiteDatabase sQLiteDatabase, boolean z) {
        this.mAssociationModels = getAllAssociations();
        this.mDb = sQLiteDatabase;
        removeAssociations();
    }

    protected List<String> getForeignKeyColumns(TableModel tableModel) {
        List<String> arrayList = new ArrayList();
        for (ColumnModel columnModel : getTableModelFromDB(tableModel.getTableName()).getColumnModels()) {
            String columnName = columnModel.getColumnName();
            if (isForeignKeyColumnFormat(columnModel.getColumnName()) && !tableModel.containsColumn(columnName)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("getForeignKeyColumnNames >> foreign key column is ");
                stringBuilder.append(columnName);
                LitePalLog.d(TAG, stringBuilder.toString());
                arrayList.add(columnName);
            }
        }
        return arrayList;
    }

    protected boolean isForeignKeyColumn(TableModel tableModel, String str) {
        return BaseUtility.containsIgnoreCases(getForeignKeyColumns(tableModel), str);
    }

    protected TableModel getTableModelFromDB(String str) {
        return DBUtility.findPragmaTableInfo(str, this.mDb);
    }

    protected void dropTables(List<String> list, SQLiteDatabase sQLiteDatabase) {
        if (list != null && !list.isEmpty()) {
            List arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                arrayList.add(generateDropTableSQL((String) list.get(i)));
            }
            execute(arrayList, sQLiteDatabase);
        }
    }

    protected void removeColumns(Collection<String> collection, String str) {
        if (collection != null && !collection.isEmpty()) {
            execute(getRemoveColumnSQLs(collection, str), this.mDb);
        }
    }

    protected void clearCopyInTableSchema(List<String> list) {
        if (list != null && !list.isEmpty()) {
            StringBuilder stringBuilder = new StringBuilder("delete from ");
            stringBuilder.append(TableSchema.TABLE_NAME);
            stringBuilder.append(" where");
            Object obj = null;
            for (String str : list) {
                if (obj != null) {
                    stringBuilder.append(" or ");
                }
                obj = 1;
                stringBuilder.append(" lower(");
                stringBuilder.append("name");
                stringBuilder.append(") ");
                stringBuilder.append("=");
                stringBuilder.append(" lower('");
                stringBuilder.append(str);
                stringBuilder.append("')");
            }
            list = new StringBuilder();
            list.append("clear table schema value sql is ");
            list.append(stringBuilder);
            LitePalLog.d(TAG, list.toString());
            list = new ArrayList();
            list.add(stringBuilder.toString());
            execute(list, this.mDb);
        }
    }

    private void removeAssociations() {
        removeForeignKeyColumns();
        removeIntermediateTables();
        removeGenericTables();
    }

    private void removeForeignKeyColumns() {
        for (String tableModel : LitePalAttr.getInstance().getClassNames()) {
            TableModel tableModel2 = getTableModel(tableModel);
            removeColumns(findForeignKeyToRemove(tableModel2), tableModel2.getTableName());
        }
    }

    private void removeIntermediateTables() {
        List findIntermediateTablesToDrop = findIntermediateTablesToDrop();
        dropTables(findIntermediateTablesToDrop, this.mDb);
        clearCopyInTableSchema(findIntermediateTablesToDrop);
    }

    private void removeGenericTables() {
        List findGenericTablesToDrop = findGenericTablesToDrop();
        dropTables(findGenericTablesToDrop, this.mDb);
        clearCopyInTableSchema(findGenericTablesToDrop);
    }

    private List<String> findForeignKeyToRemove(TableModel tableModel) {
        List<String> arrayList = new ArrayList();
        List<String> foreignKeyColumns = getForeignKeyColumns(tableModel);
        String tableName = tableModel.getTableName();
        for (String str : foreignKeyColumns) {
            if (shouldDropForeignKey(tableName, DBUtility.getTableNameByForeignColumn(str))) {
                arrayList.add(str);
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("findForeignKeyToRemove >> ");
        stringBuilder.append(tableModel.getTableName());
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuilder.append(arrayList);
        LitePalLog.d(TAG, stringBuilder.toString());
        return arrayList;
    }

    private List<String> findIntermediateTablesToDrop() {
        List<String> arrayList = new ArrayList();
        for (String str : DBUtility.findAllTableNames(this.mDb)) {
            if (DBUtility.isIntermediateTable(str, this.mDb)) {
                Object obj = 1;
                for (AssociationsModel associationsModel : this.mAssociationModels) {
                    if (associationsModel.getAssociationType() == 3 && str.equalsIgnoreCase(DBUtility.getIntermediateTableName(associationsModel.getTableName(), associationsModel.getAssociatedTableName()))) {
                        obj = null;
                    }
                }
                if (obj != null) {
                    arrayList.add(str);
                }
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("findIntermediateTablesToDrop >> ");
        stringBuilder.append(arrayList);
        LitePalLog.d(TAG, stringBuilder.toString());
        return arrayList;
    }

    private List<String> findGenericTablesToDrop() {
        List<String> arrayList = new ArrayList();
        for (String str : DBUtility.findAllTableNames(this.mDb)) {
            if (DBUtility.isGenericTable(str, this.mDb)) {
                Object obj = 1;
                for (GenericModel tableName : getGenericModels()) {
                    if (str.equalsIgnoreCase(tableName.getTableName())) {
                        obj = null;
                    }
                }
                if (obj != null) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    protected String generateAlterToTempTableSQL(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("alter table ");
        stringBuilder.append(str);
        stringBuilder.append(" rename to ");
        stringBuilder.append(getTempTableName(str));
        return stringBuilder.toString();
    }

    private String generateCreateNewTableSQL(Collection<String> collection, TableModel tableModel) {
        for (String removeColumnModelByName : collection) {
            tableModel.removeColumnModelByName(removeColumnModelByName);
        }
        return generateCreateTableSQL(tableModel);
    }

    protected String generateDataMigrationSQL(TableModel tableModel) {
        String tableName = tableModel.getTableName();
        TableModel<ColumnModel> columnModels = tableModel.getColumnModels();
        if (columnModels.isEmpty()) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("insert into ");
        stringBuilder.append(tableName);
        stringBuilder.append("(");
        Iterator it = columnModels.iterator();
        Object obj = null;
        Object obj2 = null;
        while (true) {
            String str = ", ";
            if (!it.hasNext()) {
                break;
            }
            ColumnModel columnModel = (ColumnModel) it.next();
            if (obj2 != null) {
                stringBuilder.append(str);
            }
            stringBuilder.append(columnModel.getColumnName());
            obj2 = 1;
        }
        stringBuilder.append(") ");
        stringBuilder.append("select ");
        for (ColumnModel columnModel2 : columnModels) {
            if (obj != null) {
                stringBuilder.append(str);
            }
            stringBuilder.append(columnModel2.getColumnName());
            obj = 1;
        }
        stringBuilder.append(" from ");
        stringBuilder.append(getTempTableName(tableName));
        return stringBuilder.toString();
    }

    protected String generateDropTempTableSQL(String str) {
        return generateDropTableSQL(getTempTableName(str));
    }

    protected String getTempTableName(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append("_temp");
        return stringBuilder.toString();
    }

    private List<String> getRemoveColumnSQLs(Collection<String> collection, String str) {
        TableModel tableModelFromDB = getTableModelFromDB(str);
        String generateAlterToTempTableSQL = generateAlterToTempTableSQL(str);
        StringBuilder stringBuilder = new StringBuilder();
        String str2 = "generateRemoveColumnSQL >> ";
        stringBuilder.append(str2);
        stringBuilder.append(generateAlterToTempTableSQL);
        String stringBuilder2 = stringBuilder.toString();
        String str3 = TAG;
        LitePalLog.d(str3, stringBuilder2);
        collection = generateCreateNewTableSQL(collection, tableModelFromDB);
        stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        stringBuilder.append(collection);
        LitePalLog.d(str3, stringBuilder.toString());
        String generateDataMigrationSQL = generateDataMigrationSQL(tableModelFromDB);
        stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        stringBuilder.append(generateDataMigrationSQL);
        LitePalLog.d(str3, stringBuilder.toString());
        str = generateDropTempTableSQL(str);
        stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        stringBuilder.append(str);
        LitePalLog.d(str3, stringBuilder.toString());
        List<String> arrayList = new ArrayList();
        arrayList.add(generateAlterToTempTableSQL);
        arrayList.add(collection);
        arrayList.add(generateDataMigrationSQL);
        arrayList.add(str);
        return arrayList;
    }

    private boolean shouldDropForeignKey(String str, String str2) {
        for (AssociationsModel associationsModel : this.mAssociationModels) {
            if (associationsModel.getAssociationType() == 1) {
                if (!str.equalsIgnoreCase(associationsModel.getTableHoldsForeignKey())) {
                    continue;
                } else if (associationsModel.getTableName().equalsIgnoreCase(str)) {
                    if (isRelationCorrect(associationsModel, str, str2)) {
                        return false;
                    }
                } else if (associationsModel.getAssociatedTableName().equalsIgnoreCase(str) && isRelationCorrect(associationsModel, str2, str)) {
                    return false;
                }
            } else if (associationsModel.getAssociationType() == 2 && isRelationCorrect(associationsModel, str2, str)) {
                return false;
            }
        }
        return true;
    }

    private boolean isRelationCorrect(AssociationsModel associationsModel, String str, String str2) {
        return (associationsModel.getTableName().equalsIgnoreCase(str) == null || associationsModel.getAssociatedTableName().equalsIgnoreCase(str2) == null) ? null : true;
    }
}
