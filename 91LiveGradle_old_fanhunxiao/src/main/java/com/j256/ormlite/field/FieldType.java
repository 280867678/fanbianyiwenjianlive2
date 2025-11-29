package com.j256.ormlite.field;

import com.j256.ormlite.dao.AbstractC2116Dao;
import com.j256.ormlite.dao.BaseDaoImpl;
import com.j256.ormlite.dao.BaseForeignCollection;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.dao.EagerForeignCollection;
import com.j256.ormlite.dao.ForeignCollection;
import com.j256.ormlite.dao.LazyForeignCollection;
import com.j256.ormlite.dao.ObjectCache;
import com.j256.ormlite.field.types.VoidType;
import com.j256.ormlite.misc.SqlExceptionUtil;
import com.j256.ormlite.p075db.DatabaseType;
import com.j256.ormlite.stmt.mapped.MappedQueryForId;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.support.DatabaseConnection;
import com.j256.ormlite.support.DatabaseResults;
import com.j256.ormlite.table.DatabaseTableConfig;
import com.j256.ormlite.table.TableInfo;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.sql.SQLException;
import java.util.Collection;
import java.util.Map;

public class FieldType {
    public static boolean DEFAULT_VALUE_BOOLEAN = false;
    public static byte DEFAULT_VALUE_BYTE = 0;
    public static char DEFAULT_VALUE_CHAR = 0;
    public static double DEFAULT_VALUE_DOUBLE = 0.0d;
    public static float DEFAULT_VALUE_FLOAT = 0.0f;
    public static int DEFAULT_VALUE_INT = 0;
    public static long DEFAULT_VALUE_LONG = 0;
    public static short DEFAULT_VALUE_SHORT = 0;
    public static final String FOREIGN_ID_FIELD_SUFFIX = "_id";
    public static final ThreadLocal<LevelCounters> threadLevelCounters = new ThreadLocal<LevelCounters>() {
        /* class com.j256.ormlite.field.FieldType.C21221 */

        @Override // java.lang.ThreadLocal
        public LevelCounters initialValue() {
            return new LevelCounters();
        }
    };
    public final String columnName;
    public final ConnectionSource connectionSource;
    public DataPersister dataPersister;
    public Object dataTypeConfigObj;
    public Object defaultValue;
    public final Field field;
    public final DatabaseFieldConfig fieldConfig;
    public FieldConverter fieldConverter;
    public final Method fieldGetMethod;
    public final Method fieldSetMethod;
    public BaseDaoImpl<?, ?> foreignDao;
    public FieldType foreignFieldType;
    public FieldType foreignIdField;
    public TableInfo<?, ?> foreignTableInfo;
    public final String generatedIdSequence;
    public final boolean isGeneratedId;
    public final boolean isId;
    public MappedQueryForId<Object, Object> mappedQueryForId;
    public final Class<?> parentClass;
    public final String tableName;

    /* access modifiers changed from: private */
    public static class LevelCounters {
        public int autoRefreshLevel;
        public int autoRefreshLevelMax;
        public int foreignCollectionLevel;
        public int foreignCollectionLevelMax;

        public LevelCounters() {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:113:0x034f  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0384  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0391  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x03c9  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x03f5  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x0421  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x044d  */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x0479 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x04a7  */
    public FieldType(ConnectionSource connectionSource2, String str, Field field2, DatabaseFieldConfig databaseFieldConfig, Class<?> cls) {
        DataPersister dataPersister2;
        String str2;
        String str3;
        this.connectionSource = connectionSource2;
        this.tableName = str;
        DatabaseType databaseType = connectionSource2.getDatabaseType();
        this.field = field2;
        this.parentClass = cls;
        databaseFieldConfig.postProcess();
        Class<?> type = field2.getType();
        if (databaseFieldConfig.getDataPersister() == null) {
            Class<? extends DataPersister> persisterClass = databaseFieldConfig.getPersisterClass();
            if (persisterClass == null || persisterClass == VoidType.class) {
                dataPersister2 = DataPersisterManager.lookupForField(field2);
            } else {
                try {
                    try {
                        Object invoke = persisterClass.getDeclaredMethod("getSingleton", new Class[0]).invoke(null, new Object[0]);
                        if (invoke != null) {
                            try {
                                dataPersister2 = (DataPersister) invoke;
                            } catch (Exception e) {
                                throw SqlExceptionUtil.create("Could not cast result of static getSingleton method to DataPersister from class " + persisterClass, e);
                            }
                        } else {
                            throw new SQLException("Static getSingleton method should not return null on class " + persisterClass);
                        }
                    } catch (InvocationTargetException e2) {
                        throw SqlExceptionUtil.create("Could not run getSingleton method on class " + persisterClass, e2.getTargetException());
                    } catch (Exception e3) {
                        throw SqlExceptionUtil.create("Could not run getSingleton method on class " + persisterClass, e3);
                    }
                } catch (Exception e4) {
                    throw SqlExceptionUtil.create("Could not find getSingleton static method on class " + persisterClass, e4);
                }
            }
        } else {
            dataPersister2 = databaseFieldConfig.getDataPersister();
            if (!dataPersister2.isValidForField(field2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Field class ");
                sb.append(type.getName());
                sb.append(" for field ");
                sb.append(this);
                sb.append(" is not valid for type ");
                sb.append(dataPersister2);
                Class<?> primaryClass = dataPersister2.getPrimaryClass();
                if (primaryClass != null) {
                    sb.append(", maybe should be " + primaryClass);
                }
                throw new IllegalArgumentException(sb.toString());
            }
        }
        String foreignColumnName = databaseFieldConfig.getForeignColumnName();
        String name = field2.getName();
        if (databaseFieldConfig.isForeign() || databaseFieldConfig.isForeignAutoRefresh() || foreignColumnName != null) {
            if (dataPersister2 == null || !dataPersister2.isPrimitive()) {
                if (foreignColumnName == null) {
                    str3 = name + FOREIGN_ID_FIELD_SUFFIX;
                } else {
                    str3 = name + "_" + foreignColumnName;
                }
                name = str3;
                if (ForeignCollection.class.isAssignableFrom(type)) {
                    throw new SQLException("Field '" + field2.getName() + "' in class " + type + "' should use the @" + ForeignCollectionField.class.getSimpleName() + " annotation not foreign=true");
                }
            } else {
                throw new IllegalArgumentException("Field " + this + " is a primitive class " + type + " but marked as foreign");
            }
        } else if (databaseFieldConfig.isForeignCollection()) {
            if (type == Collection.class || ForeignCollection.class.isAssignableFrom(type)) {
                Type genericType = field2.getGenericType();
                if (!(genericType instanceof ParameterizedType)) {
                    throw new SQLException("Field class for '" + field2.getName() + "' must be a parameterized Collection.");
                } else if (((ParameterizedType) genericType).getActualTypeArguments().length == 0) {
                    throw new SQLException("Field class for '" + field2.getName() + "' must be a parameterized Collection with at least 1 type.");
                }
            } else {
                throw new SQLException("Field class for '" + field2.getName() + "' must be of class " + ForeignCollection.class.getSimpleName() + " or Collection.");
            }
        } else if (dataPersister2 == null && !databaseFieldConfig.isForeignCollection()) {
            if (byte[].class.isAssignableFrom(type)) {
                throw new SQLException("ORMLite does not know how to store " + type + " for field '" + field2.getName() + "'. byte[] fields must specify dataType=DataType.BYTE_ARRAY or SERIALIZABLE");
            } else if (Serializable.class.isAssignableFrom(type)) {
                throw new SQLException("ORMLite does not know how to store " + type + " for field '" + field2.getName() + "'.  Use another class, custom persister, or to serialize it use " + "dataType=DataType.SERIALIZABLE");
            } else {
                throw new IllegalArgumentException("ORMLite does not know how to store " + type + " for field " + field2.getName() + ". Use another class or a custom persister.");
            }
        }
        if (databaseFieldConfig.getColumnName() == null) {
            this.columnName = name;
        } else {
            this.columnName = databaseFieldConfig.getColumnName();
        }
        this.fieldConfig = databaseFieldConfig;
        if (!databaseFieldConfig.isId()) {
            if (databaseFieldConfig.isGeneratedId()) {
                if (databaseFieldConfig.getGeneratedIdSequence() == null) {
                    this.isId = true;
                    this.isGeneratedId = true;
                    if (databaseType.isIdSequenceNeeded()) {
                        str2 = databaseType.generateIdSequenceName(str, this);
                    }
                    this.generatedIdSequence = null;
                    if (this.isId || (!databaseFieldConfig.isForeign() && !databaseFieldConfig.isForeignAutoRefresh())) {
                        if (databaseFieldConfig.isUseGetSet()) {
                            this.fieldGetMethod = DatabaseFieldConfig.findGetMethod(field2, true);
                            this.fieldSetMethod = DatabaseFieldConfig.findSetMethod(field2, true);
                        } else {
                            if (!field2.isAccessible()) {
                                try {
                                    this.field.setAccessible(true);
                                } catch (SecurityException unused) {
                                    throw new IllegalArgumentException("Could not open access to field " + field2.getName() + ".  You may have to set useGetSet=true to fix.");
                                }
                            }
                            this.fieldGetMethod = null;
                            this.fieldSetMethod = null;
                        }
                        if (!databaseFieldConfig.isAllowGeneratedIdInsert() && !databaseFieldConfig.isGeneratedId()) {
                            throw new IllegalArgumentException("Field " + field2.getName() + " must be a generated-id if allowGeneratedIdInsert = true");
                        } else if (!databaseFieldConfig.isForeignAutoRefresh() && !databaseFieldConfig.isForeign()) {
                            throw new IllegalArgumentException("Field " + field2.getName() + " must have foreign = true if foreignAutoRefresh = true");
                        } else if (!databaseFieldConfig.isForeignAutoCreate() && !databaseFieldConfig.isForeign()) {
                            throw new IllegalArgumentException("Field " + field2.getName() + " must have foreign = true if foreignAutoCreate = true");
                        } else if (databaseFieldConfig.getForeignColumnName() == null && !databaseFieldConfig.isForeign()) {
                            throw new IllegalArgumentException("Field " + field2.getName() + " must have foreign = true if foreignColumnName is set");
                        } else if (!databaseFieldConfig.isVersion() && (dataPersister2 == null || !dataPersister2.isValidForVersion())) {
                            throw new IllegalArgumentException("Field " + field2.getName() + " is not a valid type to be a version field");
                        } else if (databaseFieldConfig.getMaxForeignAutoRefreshLevel() > 0 || databaseFieldConfig.isForeignAutoRefresh()) {
                            assignDataType(databaseType, dataPersister2);
                        } else {
                            throw new IllegalArgumentException("Field " + field2.getName() + " has maxForeignAutoRefreshLevel set but not foreignAutoRefresh is false");
                        }
                    } else {
                        throw new IllegalArgumentException("Id field " + field2.getName() + " cannot also be a foreign object");
                    }
                } else {
                    throw new IllegalArgumentException("Must specify one of id, generatedId, and generatedIdSequence with " + field2.getName());
                }
            } else if (databaseFieldConfig.getGeneratedIdSequence() != null) {
                this.isId = true;
                this.isGeneratedId = true;
                str2 = databaseFieldConfig.getGeneratedIdSequence();
                if (databaseType.isEntityNamesMustBeUpCase()) {
                    str2 = str2.toUpperCase();
                }
            } else {
                this.isId = false;
            }
            this.generatedIdSequence = str2;
            if (this.isId) {
            }
            if (databaseFieldConfig.isUseGetSet()) {
            }
            if (!databaseFieldConfig.isAllowGeneratedIdInsert()) {
            }
            if (!databaseFieldConfig.isForeignAutoRefresh()) {
            }
            if (!databaseFieldConfig.isForeignAutoCreate()) {
            }
            if (databaseFieldConfig.getForeignColumnName() == null) {
            }
            if (!databaseFieldConfig.isVersion()) {
            }
            if (databaseFieldConfig.getMaxForeignAutoRefreshLevel() > 0) {
            }
            assignDataType(databaseType, dataPersister2);
        } else if (databaseFieldConfig.isGeneratedId() || databaseFieldConfig.getGeneratedIdSequence() != null) {
            throw new IllegalArgumentException("Must specify one of id, generatedId, and generatedIdSequence with " + field2.getName());
        } else {
            this.isId = true;
        }
        this.isGeneratedId = false;
        this.generatedIdSequence = null;
        if (this.isId) {
        }
        if (databaseFieldConfig.isUseGetSet()) {
        }
        if (!databaseFieldConfig.isAllowGeneratedIdInsert()) {
        }
        if (!databaseFieldConfig.isForeignAutoRefresh()) {
        }
        if (!databaseFieldConfig.isForeignAutoCreate()) {
        }
        if (databaseFieldConfig.getForeignColumnName() == null) {
        }
        if (!databaseFieldConfig.isVersion()) {
        }
        if (databaseFieldConfig.getMaxForeignAutoRefreshLevel() > 0) {
        }
        assignDataType(databaseType, dataPersister2);
    }

    private void assignDataType(DatabaseType databaseType, DataPersister dataPersister2) {
        Object parseDefaultString;
        this.dataPersister = dataPersister2;
        if (dataPersister2 != null) {
            this.fieldConverter = databaseType.getFieldConverter(dataPersister2);
            if (this.isGeneratedId && !dataPersister2.isValidGeneratedType()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Generated-id field '");
                sb.append(this.field.getName());
                sb.append("' in ");
                sb.append(this.field.getDeclaringClass().getSimpleName());
                sb.append(" can't be type ");
                sb.append(this.dataPersister.getSqlType());
                sb.append(".  Must be one of: ");
                DataType[] values = DataType.values();
                for (DataType dataType : values) {
                    DataPersister dataPersister3 = dataType.getDataPersister();
                    if (dataPersister3 != null && dataPersister3.isValidGeneratedType()) {
                        sb.append(dataType);
                        sb.append(' ');
                    }
                }
                throw new IllegalArgumentException(sb.toString());
            } else if (this.fieldConfig.isThrowIfNull() && !dataPersister2.isPrimitive()) {
                throw new SQLException("Field " + this.field.getName() + " must be a primitive if set with throwIfNull");
            } else if (!this.isId || dataPersister2.isAppropriateId()) {
                this.dataTypeConfigObj = dataPersister2.makeConfigObject(this);
                String defaultValue2 = this.fieldConfig.getDefaultValue();
                if (defaultValue2 == null) {
                    parseDefaultString = null;
                } else if (!this.isGeneratedId) {
                    parseDefaultString = this.fieldConverter.parseDefaultString(this, defaultValue2);
                } else {
                    throw new SQLException("Field '" + this.field.getName() + "' cannot be a generatedId and have a default value '" + defaultValue2 + "'");
                }
                this.defaultValue = parseDefaultString;
            } else {
                throw new SQLException("Field '" + this.field.getName() + "' is of data type " + dataPersister2 + " which cannot be the ID field");
            }
        } else if (!this.fieldConfig.isForeign() && !this.fieldConfig.isForeignCollection()) {
            throw new SQLException("Data persister for field " + this + " is null but the field is not a foreign or foreignCollection");
        }
    }

    public static FieldType createFieldType(ConnectionSource connectionSource2, String str, Field field2, Class<?> cls) {
        DatabaseFieldConfig fromField = DatabaseFieldConfig.fromField(connectionSource2.getDatabaseType(), str, field2);
        if (fromField == null) {
            return null;
        }
        return new FieldType(connectionSource2, str, field2, fromField, cls);
    }

    private FieldType findForeignFieldType(Class<?> cls, Class<?> cls2, BaseDaoImpl<?, ?> baseDaoImpl) {
        String foreignCollectionForeignFieldName = this.fieldConfig.getForeignCollectionForeignFieldName();
        FieldType[] fieldTypes = baseDaoImpl.getTableInfo().getFieldTypes();
        for (FieldType fieldType : fieldTypes) {
            if (fieldType.getType() == cls2 && (foreignCollectionForeignFieldName == null || fieldType.getField().getName().equals(foreignCollectionForeignFieldName))) {
                if (fieldType.fieldConfig.isForeign() || fieldType.fieldConfig.isForeignAutoRefresh()) {
                    return fieldType;
                } else {
                    throw new SQLException("Foreign collection object " + cls + " for field '" + this.field.getName() + "' contains a field of class " + cls2 + " but it's not foreign");
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Foreign collection class ");
        sb.append(cls.getName());
        sb.append(" for field '");
        sb.append(this.field.getName());
        sb.append("' column-name does not contain a foreign field");
        if (foreignCollectionForeignFieldName != null) {
            sb.append(" named '");
            sb.append(foreignCollectionForeignFieldName);
            sb.append('\'');
        }
        sb.append(" of class ");
        sb.append(cls2.getName());
        throw new SQLException(sb.toString());
    }

    private boolean isFieldValueDefault(Object obj) {
        if (obj == null) {
            return true;
        }
        return obj.equals(getJavaDefaultValueDefault());
    }

    /* JADX INFO: finally extract failed */
    public void assignField(Object obj, Object obj2, boolean z, ObjectCache objectCache) {
        if (!(this.foreignIdField == null || obj2 == null)) {
            Object extractJavaFieldValue = extractJavaFieldValue(obj);
            if (extractJavaFieldValue == null || !extractJavaFieldValue.equals(obj2)) {
                ObjectCache objectCache2 = this.foreignDao.getObjectCache();
                Object obj3 = objectCache2 == null ? null : objectCache2.get(getType(), obj2);
                if (obj3 != null) {
                    obj2 = obj3;
                } else if (!z) {
                    LevelCounters levelCounters = threadLevelCounters.get();
                    if (levelCounters.autoRefreshLevel == 0) {
                        levelCounters.autoRefreshLevelMax = this.fieldConfig.getMaxForeignAutoRefreshLevel();
                    }
                    if (levelCounters.autoRefreshLevel >= levelCounters.autoRefreshLevelMax) {
                        Object createObject = this.foreignTableInfo.createObject();
                        this.foreignIdField.assignField(createObject, obj2, false, objectCache);
                        obj2 = createObject;
                    } else {
                        if (this.mappedQueryForId == null) {
                            this.mappedQueryForId = MappedQueryForId.build(this.connectionSource.getDatabaseType(), this.foreignDao.getTableInfo(), this.foreignIdField);
                        }
                        levelCounters.autoRefreshLevel++;
                        try {
                            DatabaseConnection readOnlyConnection = this.connectionSource.getReadOnlyConnection();
                            try {
                                obj2 = this.mappedQueryForId.execute(readOnlyConnection, obj2, objectCache);
                                this.connectionSource.releaseConnection(readOnlyConnection);
                            } catch (Throwable th) {
                                this.connectionSource.releaseConnection(readOnlyConnection);
                                throw th;
                            }
                        } finally {
                            levelCounters.autoRefreshLevel--;
                            if (levelCounters.autoRefreshLevel <= 0) {
                                threadLevelCounters.remove();
                            }
                        }
                    }
                }
            } else {
                return;
            }
        }
        Method method = this.fieldSetMethod;
        if (method == null) {
            try {
                this.field.set(obj, obj2);
            } catch (IllegalArgumentException e) {
                throw SqlExceptionUtil.create("Could not assign object '" + obj2 + "' to field " + this, e);
            } catch (IllegalAccessException e2) {
                throw SqlExceptionUtil.create("Could not assign object '" + obj2 + "' to field " + this, e2);
            }
        } else {
            try {
                method.invoke(obj, obj2);
            } catch (Exception e3) {
                throw SqlExceptionUtil.create("Could not call " + this.fieldSetMethod + " on object with '" + obj2 + "' for " + this, e3);
            }
        }
    }

    public Object assignIdValue(Object obj, Number number, ObjectCache objectCache) {
        Object convertIdNumber = this.dataPersister.convertIdNumber(number);
        if (convertIdNumber != null) {
            assignField(obj, convertIdNumber, false, objectCache);
            return convertIdNumber;
        }
        throw new SQLException("Invalid class " + this.dataPersister + " for sequence-id " + this);
    }

    public <FT, FID> BaseForeignCollection<FT, FID> buildForeignCollection(Object obj, FID fid) {
        if (this.foreignFieldType == null) {
            return null;
        }
        BaseDaoImpl<?, ?> baseDaoImpl = this.foreignDao;
        if (!this.fieldConfig.isForeignCollectionEager()) {
            return new LazyForeignCollection(baseDaoImpl, obj, fid, this.foreignFieldType, this.fieldConfig.getForeignCollectionOrderColumnName(), this.fieldConfig.isForeignCollectionOrderAscending());
        }
        LevelCounters levelCounters = threadLevelCounters.get();
        if (levelCounters.foreignCollectionLevel == 0) {
            levelCounters.foreignCollectionLevelMax = this.fieldConfig.getForeignCollectionMaxEagerLevel();
        }
        int i = levelCounters.foreignCollectionLevel;
        if (i >= levelCounters.foreignCollectionLevelMax) {
            return new LazyForeignCollection(baseDaoImpl, obj, fid, this.foreignFieldType, this.fieldConfig.getForeignCollectionOrderColumnName(), this.fieldConfig.isForeignCollectionOrderAscending());
        }
        levelCounters.foreignCollectionLevel = i + 1;
        try {
            return new EagerForeignCollection(baseDaoImpl, obj, fid, this.foreignFieldType, this.fieldConfig.getForeignCollectionOrderColumnName(), this.fieldConfig.isForeignCollectionOrderAscending());
        } finally {
            levelCounters.foreignCollectionLevel--;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.j256.ormlite.stmt.mapped.MappedQueryForId<java.lang.Object, java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v20 */
    public void configDaoInformation(ConnectionSource connectionSource2, Class<?> cls) {
        FieldType fieldType;
        BaseDaoImpl<?, ?> baseDaoImpl;
        MappedQueryForId mappedQueryForId2;
        TableInfo<?, ?> tableInfo;
        AbstractC2116Dao dao;
        FieldType fieldType2;
        AbstractC2116Dao dao2;
        Class<?> type = this.field.getType();
        DatabaseType databaseType = connectionSource2.getDatabaseType();
        String foreignColumnName = this.fieldConfig.getForeignColumnName();
        FieldType fieldType3 = null;
        if (this.fieldConfig.isForeignAutoRefresh() || foreignColumnName != null) {
            DatabaseTableConfig<?> foreignTableConfig = this.fieldConfig.getForeignTableConfig();
            if (foreignTableConfig == null) {
                dao = DaoManager.createDao(connectionSource2, type);
            } else {
                foreignTableConfig.extractFieldTypes(connectionSource2);
                dao = DaoManager.createDao(connectionSource2, foreignTableConfig);
            }
            baseDaoImpl = (BaseDaoImpl) dao;
            TableInfo<?, ?> tableInfo2 = baseDaoImpl.getTableInfo();
            if (foreignColumnName == null) {
                fieldType2 = tableInfo2.getIdField();
                if (fieldType2 == null) {
                    throw new IllegalArgumentException("Foreign field " + type + " does not have id field");
                }
            } else {
                FieldType fieldTypeByColumnName = tableInfo2.getFieldTypeByColumnName(foreignColumnName);
                if (fieldTypeByColumnName != null) {
                    fieldType2 = fieldTypeByColumnName;
                } else {
                    throw new IllegalArgumentException("Foreign field " + type + " does not have field named '" + foreignColumnName + "'");
                }
            }
            MappedQueryForId build = MappedQueryForId.build(databaseType, tableInfo2, fieldType2);
            tableInfo = tableInfo2;
            fieldType = null;
            fieldType3 = fieldType2;
            mappedQueryForId2 = build;
        } else if (this.fieldConfig.isForeign()) {
            DataPersister dataPersister2 = this.dataPersister;
            if (dataPersister2 == null || !dataPersister2.isPrimitive()) {
                DatabaseTableConfig<?> foreignTableConfig2 = this.fieldConfig.getForeignTableConfig();
                if (foreignTableConfig2 != null) {
                    foreignTableConfig2.extractFieldTypes(connectionSource2);
                    dao2 = DaoManager.createDao(connectionSource2, foreignTableConfig2);
                } else {
                    dao2 = DaoManager.createDao(connectionSource2, type);
                }
                baseDaoImpl = (BaseDaoImpl) dao2;
                TableInfo<?, ?> tableInfo3 = baseDaoImpl.getTableInfo();
                FieldType idField = tableInfo3.getIdField();
                if (idField == null) {
                    throw new IllegalArgumentException("Foreign field " + type + " does not have id field");
                } else if (!isForeignAutoCreate() || idField.isGeneratedId()) {
                    tableInfo = tableInfo3;
                    fieldType = null;
                    mappedQueryForId2 = 0;
                    fieldType3 = idField;
                } else {
                    throw new IllegalArgumentException("Field " + this.field.getName() + ", if foreignAutoCreate = true then class " + type.getSimpleName() + " must have id field with generatedId = true");
                }
            } else {
                throw new IllegalArgumentException("Field " + this + " is a primitive class " + type + " but marked as foreign");
            }
        } else {
            if (!this.fieldConfig.isForeignCollection()) {
                baseDaoImpl = null;
                fieldType = null;
                tableInfo = null;
            } else if (type == Collection.class || ForeignCollection.class.isAssignableFrom(type)) {
                Type genericType = this.field.getGenericType();
                if (genericType instanceof ParameterizedType) {
                    Type[] actualTypeArguments = ((ParameterizedType) genericType).getActualTypeArguments();
                    if (actualTypeArguments.length == 0) {
                        throw new SQLException("Field class for '" + this.field.getName() + "' must be a parameterized Collection with at least 1 type.");
                    } else if (actualTypeArguments[0] instanceof Class) {
                        Class<?> cls2 = (Class) actualTypeArguments[0];
                        DatabaseTableConfig<?> foreignTableConfig3 = this.fieldConfig.getForeignTableConfig();
                        baseDaoImpl = (BaseDaoImpl) (foreignTableConfig3 == null ? DaoManager.createDao(connectionSource2, cls2) : DaoManager.createDao(connectionSource2, foreignTableConfig3));
                        fieldType = findForeignFieldType(cls2, cls, baseDaoImpl);
                        tableInfo = null;
                    } else {
                        throw new SQLException("Field class for '" + this.field.getName() + "' must be a parameterized Collection whose generic argument is an entity class not: " + actualTypeArguments[0]);
                    }
                } else {
                    throw new SQLException("Field class for '" + this.field.getName() + "' must be a parameterized Collection.");
                }
            } else {
                throw new SQLException("Field class for '" + this.field.getName() + "' must be of class " + ForeignCollection.class.getSimpleName() + " or Collection.");
            }
            mappedQueryForId2 = tableInfo;
        }
        this.mappedQueryForId = mappedQueryForId2;
        this.foreignTableInfo = tableInfo;
        this.foreignFieldType = fieldType;
        this.foreignDao = baseDaoImpl;
        this.foreignIdField = fieldType3;
        FieldType fieldType4 = this.foreignIdField;
        if (fieldType4 != null) {
            assignDataType(databaseType, fieldType4.getDataPersister());
        }
    }

    public Object convertJavaFieldToSqlArgValue(Object obj) {
        if (obj == null) {
            return null;
        }
        return this.fieldConverter.javaToSqlArg(this, obj);
    }

    public Object convertStringToJavaField(String str, int i) {
        if (str == null) {
            return null;
        }
        return this.fieldConverter.resultStringToJava(this, str, i);
    }

    public <T> int createWithForeignDao(T t) {
        return this.foreignDao.create(t);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0027 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != FieldType.class) {
            return false;
        }
        FieldType fieldType = (FieldType) obj;
        if (!this.field.equals(fieldType.field)) {
            return false;
        }
        Class<?> cls = this.parentClass;
        Class<?> cls2 = fieldType.parentClass;
        if (cls == null) {
            return cls2 == null;
        }
        if (!cls.equals(cls2)) {
            return false;
        }
    }

    public Object extractJavaFieldToSqlArgValue(Object obj) {
        return convertJavaFieldToSqlArgValue(extractJavaFieldValue(obj));
    }

    public Object extractJavaFieldValue(Object obj) {
        Object extractRawJavaFieldValue = extractRawJavaFieldValue(obj);
        FieldType fieldType = this.foreignIdField;
        return (fieldType == null || extractRawJavaFieldValue == null) ? extractRawJavaFieldValue : fieldType.extractRawJavaFieldValue(extractRawJavaFieldValue);
    }

    public <FV> FV extractRawJavaFieldValue(Object obj) {
        Method method = this.fieldGetMethod;
        if (method == null) {
            try {
                return (FV) this.field.get(obj);
            } catch (Exception e) {
                throw SqlExceptionUtil.create("Could not get field value for " + this, e);
            }
        } else {
            try {
                return (FV) method.invoke(obj, new Object[0]);
            } catch (Exception e2) {
                throw SqlExceptionUtil.create("Could not call " + this.fieldGetMethod + " for " + this, e2);
            }
        }
    }

    public Object generateId() {
        return this.dataPersister.generateId();
    }

    public String getColumnDefinition() {
        return this.fieldConfig.getColumnDefinition();
    }

    public String getColumnName() {
        return this.columnName;
    }

    public DataPersister getDataPersister() {
        return this.dataPersister;
    }

    public Object getDataTypeConfigObj() {
        return this.dataTypeConfigObj;
    }

    public Object getDefaultValue() {
        return this.defaultValue;
    }

    public Field getField() {
        return this.field;
    }

    public String getFieldName() {
        return this.field.getName();
    }

    public <FV> FV getFieldValueIfNotDefault(Object obj) {
        FV fv = (FV) extractJavaFieldValue(obj);
        if (isFieldValueDefault(fv)) {
            return null;
        }
        return fv;
    }

    public FieldType getForeignIdField() {
        return this.foreignIdField;
    }

    public String getFormat() {
        return this.fieldConfig.getFormat();
    }

    public String getGeneratedIdSequence() {
        return this.generatedIdSequence;
    }

    public String getIndexName() {
        return this.fieldConfig.getIndexName(this.tableName);
    }

    public Object getJavaDefaultValueDefault() {
        if (this.field.getType() == Boolean.TYPE) {
            return Boolean.valueOf(DEFAULT_VALUE_BOOLEAN);
        }
        if (this.field.getType() == Byte.TYPE || this.field.getType() == Byte.class) {
            return Byte.valueOf(DEFAULT_VALUE_BYTE);
        }
        if (this.field.getType() == Character.TYPE || this.field.getType() == Character.class) {
            return Character.valueOf(DEFAULT_VALUE_CHAR);
        }
        if (this.field.getType() == Short.TYPE || this.field.getType() == Short.class) {
            return Short.valueOf(DEFAULT_VALUE_SHORT);
        }
        if (this.field.getType() == Integer.TYPE || this.field.getType() == Integer.class) {
            return Integer.valueOf(DEFAULT_VALUE_INT);
        }
        if (this.field.getType() == Long.TYPE || this.field.getType() == Long.class) {
            return Long.valueOf(DEFAULT_VALUE_LONG);
        }
        if (this.field.getType() == Float.TYPE || this.field.getType() == Float.class) {
            return Float.valueOf(DEFAULT_VALUE_FLOAT);
        }
        if (this.field.getType() == Double.TYPE || this.field.getType() == Double.class) {
            return Double.valueOf(DEFAULT_VALUE_DOUBLE);
        }
        return null;
    }

    public SqlType getSqlType() {
        return this.fieldConverter.getSqlType();
    }

    public String getTableName() {
        return this.tableName;
    }

    public Class<?> getType() {
        return this.field.getType();
    }

    public String getUniqueIndexName() {
        return this.fieldConfig.getUniqueIndexName(this.tableName);
    }

    public Enum<?> getUnknownEnumVal() {
        return this.fieldConfig.getUnknownEnumValue();
    }

    public int getWidth() {
        return this.fieldConfig.getWidth();
    }

    public int hashCode() {
        return this.field.hashCode();
    }

    public boolean isAllowGeneratedIdInsert() {
        return this.fieldConfig.isAllowGeneratedIdInsert();
    }

    public boolean isArgumentHolderRequired() {
        return this.dataPersister.isArgumentHolderRequired();
    }

    public boolean isCanBeNull() {
        return this.fieldConfig.isCanBeNull();
    }

    public boolean isComparable() {
        if (this.fieldConfig.isForeignCollection()) {
            return false;
        }
        DataPersister dataPersister2 = this.dataPersister;
        if (dataPersister2 != null) {
            return dataPersister2.isComparable();
        }
        throw new SQLException("Internal error.  Data-persister is not configured for field.  Please post _full_ exception with associated data objects to mailing list: " + this);
    }

    public boolean isEscapedDefaultValue() {
        return this.dataPersister.isEscapedDefaultValue();
    }

    public boolean isEscapedValue() {
        return this.dataPersister.isEscapedValue();
    }

    public boolean isForeign() {
        return this.fieldConfig.isForeign();
    }

    public boolean isForeignAutoCreate() {
        return this.fieldConfig.isForeignAutoCreate();
    }

    public boolean isForeignCollection() {
        return this.fieldConfig.isForeignCollection();
    }

    public boolean isGeneratedId() {
        return this.isGeneratedId;
    }

    public boolean isGeneratedIdSequence() {
        return this.generatedIdSequence != null;
    }

    public boolean isId() {
        return this.isId;
    }

    public boolean isObjectsFieldValueDefault(Object obj) {
        return isFieldValueDefault(extractJavaFieldValue(obj));
    }

    public boolean isReadOnly() {
        return this.fieldConfig.isReadOnly();
    }

    public boolean isSelfGeneratedId() {
        return this.dataPersister.isSelfGeneratedId();
    }

    public boolean isUnique() {
        return this.fieldConfig.isUnique();
    }

    public boolean isUniqueCombo() {
        return this.fieldConfig.isUniqueCombo();
    }

    public boolean isVersion() {
        return this.fieldConfig.isVersion();
    }

    public Object moveToNextValue(Object obj) {
        DataPersister dataPersister2 = this.dataPersister;
        if (dataPersister2 == null) {
            return null;
        }
        return dataPersister2.moveToNextValue(obj);
    }

    public <T> T resultToJava(DatabaseResults databaseResults, Map<String, Integer> map) {
        Integer num = map.get(this.columnName);
        if (num == null) {
            num = Integer.valueOf(databaseResults.findColumn(this.columnName));
            map.put(this.columnName, num);
        }
        T t = (T) this.fieldConverter.resultToJava(this, databaseResults, num.intValue());
        if (this.fieldConfig.isForeign()) {
            if (databaseResults.wasNull(num.intValue())) {
                return null;
            }
        } else if (this.dataPersister.isPrimitive()) {
            if (this.fieldConfig.isThrowIfNull() && databaseResults.wasNull(num.intValue())) {
                throw new SQLException("Results value for primitive field '" + this.field.getName() + "' was an invalid null value");
            }
        } else if (this.fieldConverter.isStreamType() || !databaseResults.wasNull(num.intValue())) {
            return t;
        } else {
            return null;
        }
        return t;
    }

    public String toString() {
        return FieldType.class.getSimpleName() + ":name=" + this.field.getName() + ",class=" + this.field.getDeclaringClass().getSimpleName();
    }
}
