package com.j256.ormlite.stmt.mapped;

import com.j256.ormlite.dao.ObjectCache;
import com.j256.ormlite.field.FieldType;
import com.j256.ormlite.logger.Log;
import com.j256.ormlite.misc.SqlExceptionUtil;
import com.j256.ormlite.p075db.DatabaseType;
import com.j256.ormlite.support.DatabaseConnection;
import com.j256.ormlite.support.GeneratedKeyHolder;
import com.j256.ormlite.table.TableInfo;
import java.sql.SQLException;

public class MappedCreate<T, ID> extends BaseMappedStatement<T, ID> {
    public String dataClassName;
    public final String queryNextSequenceStmt;
    public int versionFieldTypeIndex;

    /* access modifiers changed from: private */
    public static class KeyHolder implements GeneratedKeyHolder {
        public Number key;

        public KeyHolder() {
        }

        @Override // com.j256.ormlite.support.GeneratedKeyHolder
        public void addKey(Number number) {
            if (this.key == null) {
                this.key = number;
                return;
            }
            throw new SQLException("generated key has already been set to " + this.key + ", now set to " + number);
        }

        public Number getKey() {
            return this.key;
        }
    }

    public MappedCreate(TableInfo<T, ID> tableInfo, String str, FieldType[] fieldTypeArr, String str2, int i) {
        super(tableInfo, str, fieldTypeArr);
        this.dataClassName = tableInfo.getDataClass().getSimpleName();
        this.queryNextSequenceStmt = str2;
        this.versionFieldTypeIndex = i;
    }

    private void assignIdValue(T t, Number number, String str, ObjectCache objectCache) {
        this.idField.assignIdValue(t, number, objectCache);
        if (BaseMappedStatement.logger.isLevelEnabled(Log.Level.DEBUG)) {
            BaseMappedStatement.logger.debug("assigned id '{}' from {} to '{}' in {} object", new Object[]{number, str, this.idField.getFieldName(), this.dataClassName});
        }
    }

    private void assignSequenceId(DatabaseConnection databaseConnection, T t, ObjectCache objectCache) {
        long queryForLong = databaseConnection.queryForLong(this.queryNextSequenceStmt);
        BaseMappedStatement.logger.debug("queried for sequence {} using stmt: {}", Long.valueOf(queryForLong), this.queryNextSequenceStmt);
        if (queryForLong != 0) {
            assignIdValue(t, Long.valueOf(queryForLong), "sequence", objectCache);
            return;
        }
        throw new SQLException("Should not have returned 0 for stmt: " + this.queryNextSequenceStmt);
    }

    public static <T, ID> MappedCreate<T, ID> build(DatabaseType databaseType, TableInfo<T, ID> tableInfo) {
        StringBuilder sb = new StringBuilder(128);
        BaseMappedStatement.appendTableName(databaseType, sb, "INSERT INTO ", tableInfo.getTableName());
        FieldType[] fieldTypes = tableInfo.getFieldTypes();
        int i = 0;
        int i2 = -1;
        for (FieldType fieldType : fieldTypes) {
            if (isFieldCreatable(databaseType, fieldType)) {
                if (fieldType.isVersion()) {
                    i2 = i;
                }
                i++;
            }
        }
        FieldType[] fieldTypeArr = new FieldType[i];
        if (i == 0) {
            databaseType.appendInsertNoColumns(sb);
        } else {
            sb.append('(');
            FieldType[] fieldTypes2 = tableInfo.getFieldTypes();
            boolean z = true;
            int i3 = 0;
            for (FieldType fieldType2 : fieldTypes2) {
                if (isFieldCreatable(databaseType, fieldType2)) {
                    if (z) {
                        z = false;
                    } else {
                        sb.append(",");
                    }
                    BaseMappedStatement.appendFieldColumnName(databaseType, sb, fieldType2, null);
                    fieldTypeArr[i3] = fieldType2;
                    i3++;
                }
            }
            sb.append(") VALUES (");
            boolean z2 = true;
            for (FieldType fieldType3 : tableInfo.getFieldTypes()) {
                if (isFieldCreatable(databaseType, fieldType3)) {
                    if (z2) {
                        z2 = false;
                    } else {
                        sb.append(",");
                    }
                    sb.append("?");
                }
            }
            sb.append(")");
        }
        return new MappedCreate<>(tableInfo, sb.toString(), fieldTypeArr, buildQueryNextSequence(databaseType, tableInfo.getIdField()), i2);
    }

    public static String buildQueryNextSequence(DatabaseType databaseType, FieldType fieldType) {
        String generatedIdSequence;
        if (fieldType == null || (generatedIdSequence = fieldType.getGeneratedIdSequence()) == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(64);
        databaseType.appendSelectNextValFromSequence(sb, generatedIdSequence);
        return sb.toString();
    }

    private boolean foreignCollectionsAreAssigned(FieldType[] fieldTypeArr, Object obj) {
        for (FieldType fieldType : fieldTypeArr) {
            if (fieldType.extractJavaFieldValue(obj) == null) {
                return false;
            }
        }
        return true;
    }

    public static boolean isFieldCreatable(DatabaseType databaseType, FieldType fieldType) {
        if (!fieldType.isForeignCollection() && !fieldType.isReadOnly()) {
            return (databaseType.isIdSequenceNeeded() && databaseType.isSelectSequenceBeforeInsert()) || !fieldType.isGeneratedId() || fieldType.isSelfGeneratedId() || fieldType.isAllowGeneratedIdInsert();
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r14v0, resolved type: com.j256.ormlite.dao.ObjectCache */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: com.j256.ormlite.field.FieldType[] */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: com.j256.ormlite.field.FieldType */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0063 A[Catch:{ SQLException -> 0x013c }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00d3  */
    public int insert(DatabaseType databaseType, DatabaseConnection databaseConnection, T t, ObjectCache objectCache) {
        KeyHolder keyHolder;
        Object[] fieldObjects;
        Object obj;
        int insert;
        FieldType fieldType = this.idField;
        if (fieldType != null) {
            boolean z = !fieldType.isAllowGeneratedIdInsert() || this.idField.isObjectsFieldValueDefault(t);
            if (!this.idField.isSelfGeneratedId() || !this.idField.isGeneratedId()) {
                if (!this.idField.isGeneratedIdSequence() || !databaseType.isSelectSequenceBeforeInsert()) {
                    if (this.idField.isGeneratedId() && z) {
                        keyHolder = new KeyHolder();
                        if (this.tableInfo.isForeignAutoCreate()) {
                            FieldType[] fieldTypes = this.tableInfo.getFieldTypes();
                            for (FieldType fieldType2 : fieldTypes) {
                                if (fieldType2.isForeignAutoCreate()) {
                                    Object extractRawJavaFieldValue = fieldType2.extractRawJavaFieldValue(t);
                                    if (extractRawJavaFieldValue != null && fieldType2.getForeignIdField().isObjectsFieldValueDefault(extractRawJavaFieldValue)) {
                                        fieldType2.createWithForeignDao(extractRawJavaFieldValue);
                                    }
                                }
                            }
                        }
                        fieldObjects = getFieldObjects(t);
                        if (this.versionFieldTypeIndex >= 0 || fieldObjects[this.versionFieldTypeIndex] != null) {
                            obj = null;
                        } else {
                            FieldType fieldType3 = this.argFieldTypes[this.versionFieldTypeIndex];
                            obj = fieldType3.moveToNextValue(null);
                            fieldObjects[this.versionFieldTypeIndex] = fieldType3.convertJavaFieldToSqlArgValue(obj);
                        }
                        insert = databaseConnection.insert(this.statement, fieldObjects, this.argFieldTypes, keyHolder);
                        BaseMappedStatement.logger.debug("insert data with statement '{}' and {} args, changed {} rows", this.statement, Integer.valueOf(fieldObjects.length), Integer.valueOf(insert));
                        if (fieldObjects.length > 0) {
                            BaseMappedStatement.logger.trace("insert arguments: {}", (Object) fieldObjects);
                        }
                        if (insert > 0) {
                            if (obj != null) {
                                this.argFieldTypes[this.versionFieldTypeIndex].assignField(t, obj, false, null);
                            }
                            if (keyHolder != null) {
                                Number key = keyHolder.getKey();
                                if (key == null) {
                                    throw new SQLException("generated-id key was not set by the update call");
                                } else if (key.longValue() != 0) {
                                    assignIdValue(t, key, "keyholder", objectCache);
                                } else {
                                    throw new SQLException("generated-id key must not be 0 value");
                                }
                            }
                            if (objectCache != 0 && foreignCollectionsAreAssigned(this.tableInfo.getForeignCollections(), t)) {
                                objectCache.put(this.clazz, this.idField.extractJavaFieldValue(t), t);
                            }
                        }
                        return insert;
                    }
                } else if (z) {
                    assignSequenceId(databaseConnection, t, objectCache);
                }
            } else if (z) {
                FieldType fieldType4 = this.idField;
                fieldType4.assignField(t, fieldType4.generateId(), false, objectCache);
            }
        }
        keyHolder = null;
        try {
            if (this.tableInfo.isForeignAutoCreate()) {
            }
            fieldObjects = getFieldObjects(t);
            if (this.versionFieldTypeIndex >= 0) {
            }
            obj = null;
            try {
                insert = databaseConnection.insert(this.statement, fieldObjects, this.argFieldTypes, keyHolder);
                BaseMappedStatement.logger.debug("insert data with statement '{}' and {} args, changed {} rows", this.statement, Integer.valueOf(fieldObjects.length), Integer.valueOf(insert));
                if (fieldObjects.length > 0) {
                }
                if (insert > 0) {
                }
                return insert;
            } catch (SQLException e) {
                BaseMappedStatement.logger.debug("insert data with statement '{}' and {} args, threw exception: {}", this.statement, Integer.valueOf(fieldObjects.length), e);
                if (fieldObjects.length > 0) {
                    BaseMappedStatement.logger.trace("insert arguments: {}", (Object) fieldObjects);
                }
                throw e;
            }
        } catch (SQLException e2) {
            throw SqlExceptionUtil.create("Unable to run insert stmt on object " + ((Object) t) + ": " + this.statement, e2);
        }
    }
}
