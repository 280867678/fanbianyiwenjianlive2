package com.slzhibo.library.utils.litepal;

import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.slzhibo.library.utils.litepal.annotation.Column;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import com.slzhibo.library.utils.litepal.crud.model.AssociationsInfo;
import com.slzhibo.library.utils.litepal.exceptions.DatabaseGenerateException;
import com.slzhibo.library.utils.litepal.parser.LitePalAttr;
import com.slzhibo.library.utils.litepal.tablemanager.model.AssociationsModel;
import com.slzhibo.library.utils.litepal.tablemanager.model.ColumnModel;
import com.slzhibo.library.utils.litepal.tablemanager.model.GenericModel;
import com.slzhibo.library.utils.litepal.tablemanager.model.TableModel;
import com.slzhibo.library.utils.litepal.tablemanager.typechange.BlobOrm;
import com.slzhibo.library.utils.litepal.tablemanager.typechange.BooleanOrm;
import com.slzhibo.library.utils.litepal.tablemanager.typechange.DateOrm;
import com.slzhibo.library.utils.litepal.tablemanager.typechange.DecimalOrm;
import com.slzhibo.library.utils.litepal.tablemanager.typechange.NumericOrm;
import com.slzhibo.library.utils.litepal.tablemanager.typechange.OrmChange;
import com.slzhibo.library.utils.litepal.tablemanager.typechange.TextOrm;
import com.slzhibo.library.utils.litepal.util.BaseUtility;
import com.slzhibo.library.utils.litepal.util.DBUtility;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public abstract class LitePalBase {
    private static final int GET_ASSOCIATIONS_ACTION = 1;
    private static final int GET_ASSOCIATION_INFO_ACTION = 2;
    public static final String TAG = "LitePalBase";
    private Map<String, List<Field>> classFieldsMap = new HashMap();
    private Map<String, List<Field>> classGenericFieldsMap = new HashMap();
    private Collection<AssociationsInfo> mAssociationInfos;
    private Collection<AssociationsModel> mAssociationModels;
    private Collection<GenericModel> mGenericModels;
    private OrmChange[] typeChangeRules = new OrmChange[]{new NumericOrm(), new TextOrm(), new BooleanOrm(), new DecimalOrm(), new DateOrm(), new BlobOrm()};

    protected TableModel getTableModel(String str) {
        String tableNameByClassName = DBUtility.getTableNameByClassName(str);
        TableModel tableModel = new TableModel();
        tableModel.setTableName(tableNameByClassName);
        tableModel.setClassName(str);
        for (Field convertFieldToColumnModel : getSupportedFields(str)) {
            tableModel.addColumnModel(convertFieldToColumnModel(convertFieldToColumnModel));
        }
        return tableModel;
    }

    protected Collection<AssociationsModel> getAssociations(List<String> list) {
        if (this.mAssociationModels == null) {
            this.mAssociationModels = new HashSet();
        }
        if (this.mGenericModels == null) {
            this.mGenericModels = new HashSet();
        }
        this.mAssociationModels.clear();
        this.mGenericModels.clear();
        for (String analyzeClassFields : list) {
            analyzeClassFields(analyzeClassFields, 1);
        }
        return this.mAssociationModels;
    }

    protected Collection<GenericModel> getGenericModels() {
        return this.mGenericModels;
    }

    protected Collection<AssociationsInfo> getAssociationInfo(String str) {
        if (this.mAssociationInfos == null) {
            this.mAssociationInfos = new HashSet();
        }
        this.mAssociationInfos.clear();
        analyzeClassFields(str, 2);
        return this.mAssociationInfos;
    }

    protected java.util.List<java.lang.reflect.Field> getSupportedFields(java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r3.classFieldsMap;
        r0 = r0.get(r4);
        r0 = (java.util.List) r0;
        if (r0 != 0) goto L_0x0033;
    L_0x000a:
        r0 = new java.util.ArrayList;
        r0.<init>();
        r1 = java.lang.Class.forName(r4);	 Catch:{ ClassNotFoundException -> 0x001c }
        r3.recursiveSupportedFields(r1, r0);
        r1 = r3.classFieldsMap;
        r1.put(r4, r0);
        return r0;
    L_0x001c:
        r0 = new com.slzhibo.library.utils.litepal.exceptions.DatabaseGenerateException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "can not find a class named ";
        r1.append(r2);
        r1.append(r4);
        r4 = r1.toString();
        r0.<init>(r4);
        throw r0;
    L_0x0033:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.litepal.LitePalBase.getSupportedFields(java.lang.String):java.util.List<java.lang.reflect.Field>");
    }

    protected java.util.List<java.lang.reflect.Field> getSupportedGenericFields(java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r3.classGenericFieldsMap;
        r0 = r0.get(r4);
        r0 = (java.util.List) r0;
        if (r0 != 0) goto L_0x0033;
    L_0x000a:
        r0 = new java.util.ArrayList;
        r0.<init>();
        r1 = java.lang.Class.forName(r4);	 Catch:{ ClassNotFoundException -> 0x001c }
        r3.recursiveSupportedGenericFields(r1, r0);
        r1 = r3.classGenericFieldsMap;
        r1.put(r4, r0);
        return r0;
    L_0x001c:
        r0 = new com.slzhibo.library.utils.litepal.exceptions.DatabaseGenerateException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "can not find a class named ";
        r1.append(r2);
        r1.append(r4);
        r4 = r1.toString();
        r0.<init>(r4);
        throw r0;
    L_0x0033:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.litepal.LitePalBase.getSupportedGenericFields(java.lang.String):java.util.List<java.lang.reflect.Field>");
    }

    protected boolean isCollection(Class<?> cls) {
        if (!isList(cls)) {
            if (isSet(cls) == null) {
                return null;
            }
        }
        return true;
    }

    protected boolean isList(Class<?> cls) {
        return List.class.isAssignableFrom(cls);
    }

    protected boolean isSet(Class<?> cls) {
        return Set.class.isAssignableFrom(cls);
    }

    protected boolean isIdColumn(String str) {
        if (!TransferTable.COLUMN_ID.equalsIgnoreCase(str)) {
            if ("id".equalsIgnoreCase(str) == null) {
                return null;
            }
        }
        return true;
    }

    protected String getForeignKeyColumnName(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(TransferTable.COLUMN_ID);
        return BaseUtility.changeCase(stringBuilder.toString());
    }

    protected String getColumnType(String str) {
        for (OrmChange object2Relation : this.typeChangeRules) {
            String object2Relation2 = object2Relation.object2Relation(str);
            if (object2Relation2 != null) {
                return object2Relation2;
            }
        }
        return null;
    }

    protected Class<?> getGenericTypeClass(Field field) {
        field = field.getGenericType();
        return (field == null || !(field instanceof ParameterizedType)) ? null : (Class) ((ParameterizedType) field).getActualTypeArguments()[0];
    }

    private void recursiveSupportedFields(Class<?> cls, List<Field> list) {
        if (cls == LitePalSupport.class) {
            return;
        }
        if (cls != Object.class) {
            Field[] declaredFields = cls.getDeclaredFields();
            if (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    Column column = (Column) field.getAnnotation(Column.class);
                    if (column == null || !column.ignore()) {
                        if (!Modifier.isStatic(field.getModifiers()) && BaseUtility.isFieldTypeSupported(field.getType().getName())) {
                            list.add(field);
                        }
                    }
                }
            }
            recursiveSupportedFields(cls.getSuperclass(), list);
        }
    }

    private void recursiveSupportedGenericFields(Class<?> cls, List<Field> list) {
        if (cls == LitePalSupport.class) {
            return;
        }
        if (cls != Object.class) {
            Field[] declaredFields = cls.getDeclaredFields();
            if (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    Column column = (Column) field.getAnnotation(Column.class);
                    if (column == null || !column.ignore()) {
                        if (!Modifier.isStatic(field.getModifiers()) && isCollection(field.getType())) {
                            String genericTypeName = getGenericTypeName(field);
                            if (BaseUtility.isGenericTypeSupported(genericTypeName) || cls.getName().equalsIgnoreCase(genericTypeName)) {
                                list.add(field);
                            }
                        }
                    }
                }
            }
            recursiveSupportedGenericFields(cls.getSuperclass(), list);
        }
    }

    private void analyzeClassFields(String str, int i) {
        try {
            for (Field field : Class.forName(str).getDeclaredFields()) {
                if (isNonPrimitive(field)) {
                    Column column = (Column) field.getAnnotation(Column.class);
                    if (column == null || !column.ignore()) {
                        oneToAnyConditions(str, field, i);
                        manyToAnyConditions(str, field, i);
                    }
                }
            }
        } catch (int i2) {
            i2.printStackTrace();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(DatabaseGenerateException.CLASS_NOT_FOUND);
            stringBuilder.append(str);
            throw new DatabaseGenerateException(stringBuilder.toString());
        }
    }

    private boolean isNonPrimitive(Field field) {
        return field.getType().isPrimitive() ^ 1;
    }

    private boolean isPrivate(Field field) {
        return Modifier.isPrivate(field.getModifiers());
    }

    private void oneToAnyConditions(String str, Field field, int i) throws ClassNotFoundException {
        LitePalBase litePalBase = this;
        String str2 = str;
        int i2 = i;
        Class type = field.getType();
        if (LitePalAttr.getInstance().getClassNames().contains(type.getName())) {
            Object obj = null;
            for (Field field2 : Class.forName(type.getName()).getDeclaredFields()) {
                if (!Modifier.isStatic(field2.getModifiers())) {
                    Class type2 = field2.getType();
                    if (str2.equals(type2.getName())) {
                        if (i2 == 1) {
                            addIntoAssociationModelCollection(str2, type.getName(), type.getName(), 1);
                        } else if (i2 == 2) {
                            addIntoAssociationInfoCollection(str, type.getName(), type.getName(), field, field2, 1);
                        }
                    } else if (isCollection(type2) && str2.equals(getGenericTypeName(field2))) {
                        if (i2 == 1) {
                            addIntoAssociationModelCollection(str2, type.getName(), str2, 2);
                        } else if (i2 == 2) {
                            addIntoAssociationInfoCollection(str, type.getName(), str, field, field2, 2);
                        }
                    }
                    obj = 1;
                }
            }
            if (obj != null) {
                return;
            }
            if (i2 == 1) {
                addIntoAssociationModelCollection(str2, type.getName(), type.getName(), 1);
            } else if (i2 == 2) {
                addIntoAssociationInfoCollection(str, type.getName(), type.getName(), field, null, 1);
            }
        }
    }

    private void manyToAnyConditions(String str, Field field, int i) throws ClassNotFoundException {
        if (isCollection(field.getType())) {
            String genericTypeName = getGenericTypeName(field);
            if (LitePalAttr.getInstance().getClassNames().contains(genericTypeName)) {
                Object obj = null;
                for (Field field2 : Class.forName(genericTypeName).getDeclaredFields()) {
                    if (!Modifier.isStatic(field2.getModifiers())) {
                        Class type = field2.getType();
                        if (str.equals(type.getName())) {
                            if (i == 1) {
                                addIntoAssociationModelCollection(str, genericTypeName, genericTypeName, 2);
                            } else if (i == 2) {
                                addIntoAssociationInfoCollection(str, genericTypeName, genericTypeName, field, field2, 2);
                            }
                        } else if (isCollection(type) && str.equals(getGenericTypeName(field2))) {
                            if (i == 1) {
                                if (str.equalsIgnoreCase(genericTypeName)) {
                                    GenericModel genericModel = new GenericModel();
                                    genericModel.setTableName(DBUtility.getGenericTableName(str, field.getName()));
                                    genericModel.setValueColumnName(DBUtility.getM2MSelfRefColumnName(field));
                                    genericModel.setValueColumnType("integer");
                                    genericModel.setValueIdColumnName(DBUtility.getGenericValueIdColumnName(str));
                                    this.mGenericModels.add(genericModel);
                                } else {
                                    addIntoAssociationModelCollection(str, genericTypeName, null, 3);
                                }
                            } else if (i == 2 && !str.equalsIgnoreCase(genericTypeName)) {
                                addIntoAssociationInfoCollection(str, genericTypeName, null, field, field2, 3);
                            }
                        }
                        obj = 1;
                    }
                }
                if (obj != null) {
                    return;
                }
                if (i == 1) {
                    addIntoAssociationModelCollection(str, genericTypeName, genericTypeName, 2);
                } else if (i == 2) {
                    addIntoAssociationInfoCollection(str, genericTypeName, genericTypeName, field, null, 2);
                }
            } else if (BaseUtility.isGenericTypeSupported(genericTypeName) && i == 1) {
                i = new GenericModel();
                i.setTableName(DBUtility.getGenericTableName(str, field.getName()));
                i.setValueColumnName(DBUtility.convertToValidColumnName(field.getName()));
                i.setValueColumnType(getColumnType(genericTypeName));
                i.setValueIdColumnName(DBUtility.getGenericValueIdColumnName(str));
                this.mGenericModels.add(i);
            }
        }
    }

    private void addIntoAssociationModelCollection(String str, String str2, String str3, int i) {
        AssociationsModel associationsModel = new AssociationsModel();
        associationsModel.setTableName(DBUtility.getTableNameByClassName(str));
        associationsModel.setAssociatedTableName(DBUtility.getTableNameByClassName(str2));
        associationsModel.setTableHoldsForeignKey(DBUtility.getTableNameByClassName(str3));
        associationsModel.setAssociationType(i);
        this.mAssociationModels.add(associationsModel);
    }

    private void addIntoAssociationInfoCollection(String str, String str2, String str3, Field field, Field field2, int i) {
        AssociationsInfo associationsInfo = new AssociationsInfo();
        associationsInfo.setSelfClassName(str);
        associationsInfo.setAssociatedClassName(str2);
        associationsInfo.setClassHoldsForeignKey(str3);
        associationsInfo.setAssociateOtherModelFromSelf(field);
        associationsInfo.setAssociateSelfFromOtherModel(field2);
        associationsInfo.setAssociationType(i);
        this.mAssociationInfos.add(associationsInfo);
    }

    protected String getGenericTypeName(Field field) {
        field = getGenericTypeClass(field);
        return field != null ? field.getName() : null;
    }

    private ColumnModel convertFieldToColumnModel(Field field) {
        boolean nullable;
        boolean unique;
        String defaultValue;
        String columnType = getColumnType(field.getType().getName());
        Column column = (Column) field.getAnnotation(Column.class);
        if (column != null) {
            nullable = column.nullable();
            unique = column.unique();
            defaultValue = column.defaultValue();
        } else {
            nullable = true;
            unique = false;
            defaultValue = "";
        }
        ColumnModel columnModel = new ColumnModel();
        columnModel.setColumnName(DBUtility.convertToValidColumnName(field.getName()));
        columnModel.setColumnType(columnType);
        columnModel.setNullable(nullable);
        columnModel.setUnique(unique);
        columnModel.setDefaultValue(defaultValue);
        return columnModel;
    }
}
