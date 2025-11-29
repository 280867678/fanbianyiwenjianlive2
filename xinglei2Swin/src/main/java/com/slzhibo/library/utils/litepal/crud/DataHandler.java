package com.slzhibo.library.utils.litepal.crud;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.SparseArray;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.amazonaws.services.s3.internal.crypto.JceEncryptionConstants;
import com.slzhibo.library.utils.litepal.LitePalBase;
import com.slzhibo.library.utils.litepal.Operator;
import com.slzhibo.library.utils.litepal.annotation.Encrypt;
import com.slzhibo.library.utils.litepal.crud.model.AssociationsInfo;
import com.slzhibo.library.utils.litepal.exceptions.LitePalSupportException;
import com.slzhibo.library.utils.litepal.tablemanager.model.GenericModel;
import com.slzhibo.library.utils.litepal.util.BaseUtility;
import com.slzhibo.library.utils.litepal.util.DBUtility;
import com.slzhibo.library.utils.litepal.util.cipher.CipherUtil;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

abstract class DataHandler extends LitePalBase {
    public static final String TAG = "DataHandler";
    private List<AssociationsInfo> fkInCurrentModel;
    private List<AssociationsInfo> fkInOtherModel;
    SQLiteDatabase mDatabase;
    private LitePalSupport tempEmptyModel;

    class QueryInfoCache {
        Field field;
        String getMethodName;

        QueryInfoCache() {
        }
    }

    protected boolean shouldGetOrSet(LitePalSupport litePalSupport, Field field) {
        return (litePalSupport == null || field == null) ? false : true;
    }

    DataHandler() {
    }

    protected <T> List<T> query(Class<T> cls, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5, List<AssociationsInfo> list) {
        LitePalBase litePalBase = this;
        List<AssociationsInfo> list2 = list;
        List<T> arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            List supportedFields = getSupportedFields(cls.getName());
            List supportedGenericFields = getSupportedGenericFields(cls.getName());
            String[] convertSelectClauseToValidNames = DBUtility.convertSelectClauseToValidNames(getCustomizedColumns(strArr, supportedGenericFields, list2));
            cursor = litePalBase.mDatabase.query(getTableName(cls), convertSelectClauseToValidNames, str, strArr2, str2, str3, str4, str5);
            if (cursor.moveToFirst()) {
                SparseArray sparseArray = new SparseArray();
                Map hashMap = new HashMap();
                do {
                    String createInstanceFromClass = createInstanceFromClass(cls);
                    giveBaseObjIdValue((LitePalSupport) createInstanceFromClass, cursor.getLong(cursor.getColumnIndexOrThrow("id")));
                    setValueToModel(createInstanceFromClass, supportedFields, list, cursor, sparseArray);
                    setGenericValueToModel((LitePalSupport) createInstanceFromClass, supportedGenericFields, hashMap);
                    if (list2 != null) {
                        setAssociatedModel((LitePalSupport) createInstanceFromClass);
                    }
                    arrayList.add(createInstanceFromClass);
                } while (cursor.moveToNext());
                sparseArray.clear();
                hashMap.clear();
            }
            if (cursor != null) {
                cursor.close();
            }
            return arrayList;
        } catch (Throwable e) {
            throw new LitePalSupportException(e.getMessage(), e);
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    protected <T> T mathQuery(String str, String[] strArr, String[] strArr2, Class<T> cls) {
        BaseUtility.checkConditionsCorrect(strArr2);
        T t = null;
        try {
            str = this.mDatabase.query(str, strArr, getWhereClause(strArr2), getWhereArgs(strArr2), null, null, null);
            try {
                if (str.moveToFirst() != null) {
                    t = str.getClass().getMethod(genGetColumnMethod((Class) cls), new Class[]{Integer.TYPE}).invoke(str, new Object[]{Integer.valueOf(0)});
                }
                if (str != null) {
                    str.close();
                }
                return t;
            } catch (Exception e) {
                strArr = e;
                t = str;
                try {
                    throw new LitePalSupportException(strArr.getMessage(), strArr);
                } catch (Throwable th) {
                    strArr = th;
                    str = t;
                    if (str != null) {
                        str.close();
                    }
                    throw strArr;
                }
            } catch (Throwable th2) {
                strArr = th2;
                if (str != null) {
                    str.close();
                }
                throw strArr;
            }
        } catch (Exception e2) {
            strArr = e2;
            throw new LitePalSupportException(strArr.getMessage(), strArr);
        }
    }

    protected void giveBaseObjIdValue(LitePalSupport litePalSupport, long j) throws SecurityException, NoSuchFieldException, IllegalArgumentException, IllegalAccessException {
        if (j > 0) {
            DynamicExecutor.set(litePalSupport, "baseObjId", Long.valueOf(j), LitePalSupport.class);
        }
    }

    protected void putFieldsValue(LitePalSupport litePalSupport, List<Field> list, ContentValues contentValues) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        for (Field field : list) {
            if (!isIdColumn(field.getName())) {
                putFieldsValueDependsOnSaveOrUpdate(litePalSupport, field, contentValues);
            }
        }
    }

    protected void putContentValuesForSave(LitePalSupport litePalSupport, Field field, ContentValues contentValues) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        litePalSupport = DynamicExecutor.getField(litePalSupport, field.getName(), litePalSupport.getClass());
        if (litePalSupport != null) {
            if ("java.util.Date".equals(field.getType().getName())) {
                litePalSupport = Long.valueOf(((Date) litePalSupport).getTime());
            }
            Encrypt encrypt = (Encrypt) field.getAnnotation(Encrypt.class);
            if (encrypt != null) {
                if ("java.lang.String".equals(field.getType().getName())) {
                    litePalSupport = encryptValue(encrypt.algorithm(), litePalSupport);
                }
            }
            Object[] objArr = new Object[]{BaseUtility.changeCase(DBUtility.convertToValidColumnName(field.getName())), litePalSupport};
            String str = "put";
            DynamicExecutor.send(contentValues, str, objArr, contentValues.getClass(), getParameterTypes(field, litePalSupport, objArr));
        }
    }

    protected void putContentValuesForUpdate(LitePalSupport litePalSupport, Field field, ContentValues contentValues) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        litePalSupport = getFieldValue(litePalSupport, field);
        if ("java.util.Date".equals(field.getType().getName()) && litePalSupport != null) {
            litePalSupport = Long.valueOf(((Date) litePalSupport).getTime());
        }
        Encrypt encrypt = (Encrypt) field.getAnnotation(Encrypt.class);
        if (encrypt != null) {
            if ("java.lang.String".equals(field.getType().getName())) {
                litePalSupport = encryptValue(encrypt.algorithm(), litePalSupport);
            }
        }
        Object[] objArr = new Object[]{BaseUtility.changeCase(DBUtility.convertToValidColumnName(field.getName())), litePalSupport};
        String str = "put";
        DynamicExecutor.send(contentValues, str, objArr, contentValues.getClass(), getParameterTypes(field, litePalSupport, objArr));
    }

    protected Object encryptValue(String str, Object obj) {
        if (str == null || obj == null) {
            return obj;
        }
        if (JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM.equalsIgnoreCase(str)) {
            return CipherUtil.aesEncrypt((String) obj);
        }
        return "MD5".equalsIgnoreCase(str) != null ? CipherUtil.md5Encrypt((String) obj) : obj;
    }

    protected Object getFieldValue(LitePalSupport litePalSupport, Field field) throws SecurityException, NoSuchMethodException, IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        return shouldGetOrSet(litePalSupport, field) ? DynamicExecutor.getField(litePalSupport, field.getName(), litePalSupport.getClass()) : null;
    }

    protected void setFieldValue(LitePalSupport litePalSupport, Field field, Object obj) throws SecurityException, NoSuchMethodException, IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        if (shouldGetOrSet(litePalSupport, field)) {
            DynamicExecutor.setField(litePalSupport, field.getName(), obj, litePalSupport.getClass());
        }
    }

    protected void analyzeAssociatedModels(LitePalSupport litePalSupport, Collection<AssociationsInfo> collection) {
        try {
            for (AssociationsInfo associationsInfo : collection) {
                if (associationsInfo.getAssociationType() == 2) {
                    new Many2OneAnalyzer().analyze(litePalSupport, associationsInfo);
                } else if (associationsInfo.getAssociationType() == 1) {
                    new One2OneAnalyzer().analyze(litePalSupport, associationsInfo);
                } else if (associationsInfo.getAssociationType() == 3) {
                    new Many2ManyAnalyzer().analyze(litePalSupport, associationsInfo);
                }
            }
        } catch (LitePalSupport litePalSupport2) {
            throw new LitePalSupportException(litePalSupport2.getMessage(), litePalSupport2);
        }
    }

    protected LitePalSupport getAssociatedModel(LitePalSupport litePalSupport, AssociationsInfo associationsInfo) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        return (LitePalSupport) getFieldValue(litePalSupport, associationsInfo.getAssociateOtherModelFromSelf());
    }

    protected Collection<LitePalSupport> getAssociatedModels(LitePalSupport litePalSupport, AssociationsInfo associationsInfo) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        return (Collection) getFieldValue(litePalSupport, associationsInfo.getAssociateOtherModelFromSelf());
    }

    protected com.slzhibo.library.utils.litepal.crud.LitePalSupport getEmptyModel(com.slzhibo.library.utils.litepal.crud.LitePalSupport r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        r0 = r3.tempEmptyModel;
        if (r0 == 0) goto L_0x0005;
    L_0x0004:
        return r0;
    L_0x0005:
        r0 = 0;
        r0 = r4.getClassName();	 Catch:{ ClassNotFoundException -> 0x003c, InstantiationException -> 0x0024, Exception -> 0x0019 }
        r4 = java.lang.Class.forName(r0);	 Catch:{ ClassNotFoundException -> 0x003c, InstantiationException -> 0x0024, Exception -> 0x0019 }
        r4 = r4.newInstance();	 Catch:{ ClassNotFoundException -> 0x003c, InstantiationException -> 0x0024, Exception -> 0x0019 }
        r4 = (com.slzhibo.library.utils.litepal.crud.LitePalSupport) r4;	 Catch:{ ClassNotFoundException -> 0x003c, InstantiationException -> 0x0024, Exception -> 0x0019 }
        r3.tempEmptyModel = r4;	 Catch:{ ClassNotFoundException -> 0x003c, InstantiationException -> 0x0024, Exception -> 0x0019 }
        r4 = r3.tempEmptyModel;	 Catch:{ ClassNotFoundException -> 0x003c, InstantiationException -> 0x0024, Exception -> 0x0019 }
        return r4;
    L_0x0019:
        r4 = move-exception;
        r0 = new com.slzhibo.library.utils.litepal.exceptions.LitePalSupportException;
        r1 = r4.getMessage();
        r0.<init>(r1, r4);
        throw r0;
    L_0x0024:
        r4 = move-exception;
        r1 = new com.slzhibo.library.utils.litepal.exceptions.LitePalSupportException;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r2.append(r0);
        r0 = " needs a default constructor.";
        r2.append(r0);
        r0 = r2.toString();
        r1.<init>(r0, r4);
        throw r1;
    L_0x003c:
        r4 = new com.slzhibo.library.utils.litepal.exceptions.DatabaseGenerateException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "can not find a class named ";
        r1.append(r2);
        r1.append(r0);
        r0 = r1.toString();
        r4.<init>(r0);
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.litepal.crud.DataHandler.getEmptyModel(com.slzhibo.library.utils.litepal.crud.LitePalSupport):com.slzhibo.library.utils.litepal.crud.LitePalSupport");
    }

    protected String getWhereClause(String... strArr) {
        if (isAffectAllLines(strArr) || strArr == null || strArr.length <= 0) {
            return null;
        }
        return strArr[0];
    }

    protected String[] getWhereArgs(String... strArr) {
        if (isAffectAllLines(strArr) || strArr == null || strArr.length <= 1) {
            return null;
        }
        Object obj = new String[(strArr.length - 1)];
        System.arraycopy(strArr, 1, obj, 0, strArr.length - 1);
        return obj;
    }

    protected boolean isAffectAllLines(Object... objArr) {
        return (objArr == null || objArr.length != null) ? null : 1;
    }

    protected String getWhereOfIdsWithOr(Collection<Long> collection) {
        StringBuilder stringBuilder = new StringBuilder();
        Object obj = null;
        for (Long longValue : collection) {
            long longValue2 = longValue.longValue();
            if (obj != null) {
                stringBuilder.append(" or ");
            }
            obj = 1;
            stringBuilder.append("id = ");
            stringBuilder.append(longValue2);
        }
        return BaseUtility.changeCase(stringBuilder.toString());
    }

    protected String getWhereOfIdsWithOr(long... jArr) {
        StringBuilder stringBuilder = new StringBuilder();
        int length = jArr.length;
        int i = 0;
        Object obj = null;
        while (i < length) {
            long j = jArr[i];
            if (obj != null) {
                stringBuilder.append(" or ");
            }
            stringBuilder.append("id = ");
            stringBuilder.append(j);
            i++;
            obj = 1;
        }
        return BaseUtility.changeCase(stringBuilder.toString());
    }

    protected String getIntermediateTableName(LitePalSupport litePalSupport, String str) {
        return BaseUtility.changeCase(DBUtility.getIntermediateTableName(litePalSupport.getTableName(), str));
    }

    protected String getTableName(Class<?> cls) {
        return BaseUtility.changeCase(DBUtility.getTableNameByClassName(cls.getName()));
    }

    protected Object createInstanceFromClass(Class<?> cls) {
        try {
            Constructor findBestSuitConstructor = findBestSuitConstructor(cls);
            return findBestSuitConstructor.newInstance(getConstructorParams(cls, findBestSuitConstructor));
        } catch (Class<?> cls2) {
            throw new LitePalSupportException(cls2.getMessage(), cls2);
        }
    }

    protected Constructor<?> findBestSuitConstructor(Class<?> cls) {
        Constructor[] declaredConstructors = cls.getDeclaredConstructors();
        SparseArray sparseArray = new SparseArray();
        int i = Integer.MAX_VALUE;
        for (Constructor constructor : declaredConstructors) {
            int length = constructor.getParameterTypes().length;
            int i2 = length;
            for (Class<?> cls2 : constructor.getParameterTypes()) {
                if (cls2 != cls) {
                    if (cls2.getName().startsWith("com.android") && cls2.getName().endsWith("InstantReloadException")) {
                    }
                }
                i2 += 10000;
            }
            if (sparseArray.get(i2) == null) {
                sparseArray.put(i2, constructor);
            }
            if (i2 < i) {
                i = i2;
            }
        }
        Constructor constructor2 = (Constructor) sparseArray.get(i);
        if (constructor2 != null) {
            constructor2.setAccessible(true);
        }
        return constructor2;
    }

    protected Object[] getConstructorParams(Class<?> cls, Constructor<?> constructor) {
        constructor = constructor.getParameterTypes();
        Object[] objArr = new Object[constructor.length];
        for (int i = 0; i < constructor.length; i++) {
            objArr[i] = getInitParamValue(cls, constructor[i]);
        }
        return objArr;
    }

    protected void setValueToModel(Object obj, List<Field> list, List<AssociationsInfo> list2, Cursor cursor, SparseArray<QueryInfoCache> sparseArray) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        int size = sparseArray.size();
        QueryInfoCache queryInfoCache;
        if (size > 0) {
            for (list = null; list < size; list++) {
                int keyAt = sparseArray.keyAt(list);
                queryInfoCache = (QueryInfoCache) sparseArray.get(keyAt);
                setToModelByReflection(obj, queryInfoCache.field, keyAt, queryInfoCache.getMethodName, cursor);
            }
        } else {
            for (Field field : list) {
                String genGetColumnMethod = genGetColumnMethod(field);
                int columnIndex = cursor.getColumnIndex(BaseUtility.changeCase(isIdColumn(field.getName()) ? "id" : DBUtility.convertToValidColumnName(field.getName())));
                if (columnIndex != -1) {
                    setToModelByReflection(obj, field, columnIndex, genGetColumnMethod, cursor);
                    queryInfoCache = new QueryInfoCache();
                    queryInfoCache.getMethodName = genGetColumnMethod;
                    queryInfoCache.field = field;
                    sparseArray.put(columnIndex, queryInfoCache);
                }
            }
        }
        if (list2 != null) {
            for (AssociationsInfo associationsInfo : list2) {
                sparseArray = cursor.getColumnIndex(getForeignKeyColumnName(DBUtility.getTableNameByClassName(associationsInfo.getAssociatedClassName())));
                if (sparseArray != -1) {
                    try {
                        LitePalSupport litePalSupport = (LitePalSupport) Operator.find(Class.forName(associationsInfo.getAssociatedClassName()), cursor.getLong(sparseArray));
                        if (litePalSupport != null) {
                            setFieldValue((LitePalSupport) obj, associationsInfo.getAssociateOtherModelFromSelf(), litePalSupport);
                        }
                    } catch (List<AssociationsInfo> list22) {
                        list22.printStackTrace();
                    }
                }
            }
        }
    }

    protected void setGenericValueToModel(LitePalSupport litePalSupport, List<Field> list, Map<Field, GenericModel> map) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        Throwable th;
        LitePalBase litePalBase = this;
        Map<Field, GenericModel> map2 = map;
        for (Field field : list) {
            String genericTableName;
            String genericValueIdColumnName;
            String str;
            String str2;
            Cursor cursor = null;
            GenericModel genericModel = (GenericModel) map2.get(field);
            String str3;
            if (genericModel == null) {
                String m2MSelfRefColumnName;
                if (litePalSupport.getClassName().equals(getGenericTypeName(field))) {
                    m2MSelfRefColumnName = DBUtility.getM2MSelfRefColumnName(field);
                    str3 = "getLong";
                } else {
                    m2MSelfRefColumnName = DBUtility.convertToValidColumnName(field.getName());
                    str3 = genGetColumnMethod(field);
                }
                genericTableName = DBUtility.getGenericTableName(litePalSupport.getClassName(), field.getName());
                genericValueIdColumnName = DBUtility.getGenericValueIdColumnName(litePalSupport.getClassName());
                GenericModel genericModel2 = new GenericModel();
                genericModel2.setTableName(genericTableName);
                genericModel2.setValueColumnName(m2MSelfRefColumnName);
                genericModel2.setValueIdColumnName(genericValueIdColumnName);
                genericModel2.setGetMethodName(str3);
                map2.put(field, genericModel2);
                str = m2MSelfRefColumnName;
                str2 = str3;
            } else {
                genericTableName = genericModel.getTableName();
                str3 = genericModel.getValueColumnName();
                genericValueIdColumnName = genericModel.getValueIdColumnName();
                str2 = genericModel.getGetMethodName();
                str = str3;
            }
            String str4 = genericTableName;
            try {
                SQLiteDatabase sQLiteDatabase = litePalBase.mDatabase;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(genericValueIdColumnName);
                stringBuilder.append(" = ?");
                Cursor query = sQLiteDatabase.query(str4, null, stringBuilder.toString(), new String[]{String.valueOf(litePalSupport.getBaseObjId())}, null, null, null);
                try {
                    if (query.moveToFirst()) {
                        do {
                            int columnIndex = query.getColumnIndex(BaseUtility.changeCase(str));
                            if (columnIndex != -1) {
                                setToModelByReflection(litePalSupport, field, columnIndex, str2, query);
                            }
                        } while (query.moveToNext());
                    }
                    if (query != null) {
                        query.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = query;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return;
        if (cursor != null) {
            cursor.close();
        }
        throw th;
    }

    protected List<AssociationsInfo> getForeignKeyAssociations(String str, boolean z) {
        if (!z) {
            return null;
        }
        analyzeAssociations(str);
        return this.fkInCurrentModel;
    }

    protected Class<?>[] getParameterTypes(Field field, Object obj, Object[] objArr) {
        if (isCharType(field)) {
            objArr[1] = String.valueOf(obj);
            return new Class[]{String.class, String.class};
        }
        Field field2;
        if (field.getType().isPrimitive() != null) {
            field2 = new Class[]{String.class, getObjectType(field.getType())};
        } else {
            if ("java.util.Date".equals(field.getType().getName()) != null) {
                return new Class[]{String.class, Long.class};
            }
            field2 = new Class[]{String.class, field.getType()};
        }
        return field2;
    }

    private Class<?> getObjectType(Class<?> cls) {
        if (cls != null && cls.isPrimitive()) {
            cls = cls.getName();
            if ("int".equals(cls)) {
                return Integer.class;
            }
            if ("short".equals(cls)) {
                return Short.class;
            }
            if ("long".equals(cls)) {
                return Long.class;
            }
            if ("float".equals(cls)) {
                return Float.class;
            }
            if ("double".equals(cls)) {
                return Double.class;
            }
            if ("boolean".equals(cls)) {
                return Boolean.class;
            }
            if ("char".equals(cls) != null) {
                return Character.class;
            }
        }
        return null;
    }

    private Object getInitParamValue(Class<?> cls, Class<?> cls2) {
        String name = cls2.getName();
        boolean equals = "boolean".equals(name);
        Integer valueOf = Integer.valueOf(0);
        if (!equals) {
            if (!"java.lang.Boolean".equals(name)) {
                if (!"float".equals(name)) {
                    if (!"java.lang.Float".equals(name)) {
                        if (!"double".equals(name)) {
                            if (!"java.lang.Double".equals(name)) {
                                if (!"int".equals(name)) {
                                    if (!"java.lang.Integer".equals(name)) {
                                        if (!"long".equals(name)) {
                                            if (!"java.lang.Long".equals(name)) {
                                                if (!"short".equals(name)) {
                                                    if (!"java.lang.Short".equals(name)) {
                                                        if (!"char".equals(name)) {
                                                            if (!"java.lang.Character".equals(name)) {
                                                                if (!"[B".equals(name)) {
                                                                    if (!"[Ljava.lang.Byte;".equals(name)) {
                                                                        if ("java.lang.String".equals(name)) {
                                                                            return "";
                                                                        }
                                                                        if (cls == cls2) {
                                                                            return null;
                                                                        }
                                                                        return createInstanceFromClass(cls2);
                                                                    }
                                                                }
                                                                return new byte[0];
                                                            }
                                                        }
                                                        return Character.valueOf(' ');
                                                    }
                                                }
                                                return valueOf;
                                            }
                                        }
                                        return Long.valueOf(null);
                                    }
                                }
                                return valueOf;
                            }
                        }
                        return Double.valueOf(null);
                    }
                }
                return Float.valueOf(null);
            }
        }
        return Boolean.valueOf(false);
    }

    private boolean isCharType(Field field) {
        field = field.getType().getName();
        if (!field.equals("char")) {
            if (field.endsWith("Character") == null) {
                return null;
            }
        }
        return true;
    }

    private boolean isPrimitiveBooleanType(Field field) {
        return "boolean".equals(field.getType().getName());
    }

    private void putFieldsValueDependsOnSaveOrUpdate(LitePalSupport litePalSupport, Field field, ContentValues contentValues) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        if (isUpdating()) {
            if (!isFieldWithDefaultValue(litePalSupport, field)) {
                putContentValuesForUpdate(litePalSupport, field, contentValues);
            }
        } else if (isSaving()) {
            putContentValuesForSave(litePalSupport, field, contentValues);
        }
    }

    private boolean isUpdating() {
        return UpdateHandler.class.getName().equals(getClass().getName());
    }

    private boolean isSaving() {
        return SaveHandler.class.getName().equals(getClass().getName());
    }

    private boolean isFieldWithDefaultValue(LitePalSupport litePalSupport, Field field) throws IllegalAccessException, SecurityException, IllegalArgumentException, NoSuchMethodException, InvocationTargetException {
        LitePalSupport emptyModel = getEmptyModel(litePalSupport);
        litePalSupport = getFieldValue(litePalSupport, field);
        Object fieldValue = getFieldValue(emptyModel, field);
        if (litePalSupport != null && fieldValue != null) {
            return litePalSupport.toString().equals(fieldValue.toString());
        }
        return litePalSupport == fieldValue ? true : null;
    }

    private String makeGetterMethodName(Field field) {
        String name = field.getName();
        if (isPrimitiveBooleanType(field) != null) {
            if (name.matches("^is[A-Z]{1}.*$") != null) {
                name = name.substring(2);
            }
            field = "is";
        } else {
            field = "get";
        }
        if (name.matches("^[a-z]{1}[A-Z]{1}.*")) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(field);
            stringBuilder.append(name);
            return stringBuilder.toString();
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(field);
        stringBuilder.append(BaseUtility.capitalize(name));
        return stringBuilder.toString();
    }

    private String makeSetterMethodName(Field field) {
        String str = "set";
        StringBuilder stringBuilder;
        if (isPrimitiveBooleanType(field) && field.getName().matches("^is[A-Z]{1}.*$")) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(field.getName().substring(2));
            return stringBuilder.toString();
        } else if (field.getName().matches("^[a-z]{1}[A-Z]{1}.*")) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(field.getName());
            return stringBuilder.toString();
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(BaseUtility.capitalize(field.getName()));
            return stringBuilder.toString();
        }
    }

    private String genGetColumnMethod(Field field) {
        Class genericTypeClass;
        if (isCollection(field.getType())) {
            genericTypeClass = getGenericTypeClass(field);
        } else {
            genericTypeClass = field.getType();
        }
        return genGetColumnMethod(genericTypeClass);
    }

    private String genGetColumnMethod(Class<?> cls) {
        if (cls.isPrimitive()) {
            cls = BaseUtility.capitalize(cls.getName());
        } else {
            cls = cls.getSimpleName();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("get");
        stringBuilder.append(cls);
        cls = stringBuilder.toString();
        String str = "getInt";
        if (!"getBoolean".equals(cls)) {
            if (!"getChar".equals(cls)) {
                if (!"getCharacter".equals(cls)) {
                    if ("getDate".equals(cls)) {
                        return "getLong";
                    }
                    if (!"getInteger".equals(cls)) {
                        return "getbyte[]".equalsIgnoreCase(cls) ? "getBlob" : cls;
                    }
                }
            }
            return "getString";
        }
        return str;
    }

    private String[] getCustomizedColumns(String[] strArr, List<Field> list, List<AssociationsInfo> list2) {
        if (strArr == null || strArr.length <= 0) {
            return null;
        }
        List arrayList = new ArrayList(Arrays.asList(strArr));
        strArr = new ArrayList();
        List arrayList2 = new ArrayList();
        Collection arrayList3 = new ArrayList();
        Collection arrayList4 = new ArrayList();
        for (Field name : list) {
            strArr.add(name.getName());
        }
        int i = 0;
        Object obj = null;
        while (true) {
            String str = "id";
            if (i >= arrayList.size()) {
                break;
            }
            String str2 = (String) arrayList.get(i);
            if (BaseUtility.containsIgnoreCases(strArr, str2)) {
                arrayList2.add(Integer.valueOf(i));
            } else if (isIdColumn(str2)) {
                if (TransferTable.COLUMN_ID.equalsIgnoreCase(str2)) {
                    arrayList.set(i, BaseUtility.changeCase(str));
                }
                obj = 1;
            }
            i++;
        }
        for (strArr = arrayList2.size() - 1; strArr >= null; strArr--) {
            arrayList3.add((String) arrayList.remove(((Integer) arrayList2.get(strArr)).intValue()));
        }
        for (Field field : list) {
            if (BaseUtility.containsIgnoreCases(arrayList3, field.getName())) {
                arrayList4.add(field);
            }
        }
        list.clear();
        list.addAll(arrayList4);
        if (list2 != null && list2.size() > null) {
            for (int i2 = 0; i2 < list2.size(); i2++) {
                arrayList.add(getForeignKeyColumnName(DBUtility.getTableNameByClassName(((AssociationsInfo) list2.get(i2)).getAssociatedClassName())));
            }
        }
        if (obj == null) {
            arrayList.add(BaseUtility.changeCase(str));
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    private void analyzeAssociations(String str) {
        Collection<AssociationsInfo> associationInfo = getAssociationInfo(str);
        List list = this.fkInCurrentModel;
        if (list == null) {
            this.fkInCurrentModel = new ArrayList();
        } else {
            list.clear();
        }
        list = this.fkInOtherModel;
        if (list == null) {
            this.fkInOtherModel = new ArrayList();
        } else {
            list.clear();
        }
        for (AssociationsInfo associationsInfo : associationInfo) {
            if (associationsInfo.getAssociationType() != 2) {
                if (associationsInfo.getAssociationType() != 1) {
                    if (associationsInfo.getAssociationType() == 3) {
                        this.fkInOtherModel.add(associationsInfo);
                    }
                }
            }
            if (associationsInfo.getClassHoldsForeignKey().equals(str)) {
                this.fkInCurrentModel.add(associationsInfo);
            } else {
                this.fkInOtherModel.add(associationsInfo);
            }
        }
    }

    private void setAssociatedModel(LitePalSupport litePalSupport) {
        Throwable e;
        LitePalSupport litePalSupport2 = litePalSupport;
        List<AssociationsInfo> list = this.fkInOtherModel;
        Cursor findBySQL;
        Cursor cursor;
        if (list != null) {
            for (AssociationsInfo associationsInfo : list) {
                String associatedClassName = associationsInfo.getAssociatedClassName();
                Object obj = associationsInfo.getAssociationType() == 3 ? 1 : null;
                try {
                    List supportedFields = getSupportedFields(associatedClassName);
                    List supportedGenericFields = getSupportedGenericFields(associatedClassName);
                    String tableName;
                    if (obj != null) {
                        tableName = litePalSupport.getTableName();
                        String tableNameByClassName = DBUtility.getTableNameByClassName(associatedClassName);
                        String intermediateTableName = DBUtility.getIntermediateTableName(tableName, tableNameByClassName);
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("select * from ");
                        stringBuilder.append(tableNameByClassName);
                        stringBuilder.append(" a inner join ");
                        stringBuilder.append(intermediateTableName);
                        stringBuilder.append(" b on a.id = b.");
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(tableNameByClassName);
                        stringBuilder2.append(TransferTable.COLUMN_ID);
                        stringBuilder.append(stringBuilder2.toString());
                        stringBuilder.append(" where b.");
                        stringBuilder.append(tableName);
                        stringBuilder.append("_id = ?");
                        findBySQL = Operator.findBySQL(BaseUtility.changeCase(stringBuilder.toString()), String.valueOf(litePalSupport.getBaseObjId()));
                    } else {
                        String foreignKeyColumnName = getForeignKeyColumnName(DBUtility.getTableNameByClassName(associationsInfo.getSelfClassName()));
                        tableName = DBUtility.getTableNameByClassName(associatedClassName);
                        SQLiteDatabase sQLiteDatabase = r7.mDatabase;
                        String changeCase = BaseUtility.changeCase(tableName);
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append(foreignKeyColumnName);
                        stringBuilder3.append("=?");
                        findBySQL = sQLiteDatabase.query(changeCase, null, stringBuilder3.toString(), new String[]{String.valueOf(litePalSupport.getBaseObjId())}, null, null, null, null);
                    }
                    Cursor cursor2 = findBySQL;
                    if (cursor2 != null) {
                        try {
                            if (cursor2.moveToFirst()) {
                                HashMap hashMap;
                                SparseArray sparseArray = new SparseArray();
                                HashMap hashMap2 = new HashMap();
                                while (true) {
                                    LitePalSupport litePalSupport3 = (LitePalSupport) createInstanceFromClass(Class.forName(associatedClassName));
                                    giveBaseObjIdValue(litePalSupport3, cursor2.getLong(cursor2.getColumnIndexOrThrow("id")));
                                    LitePalSupport litePalSupport4 = litePalSupport3;
                                    hashMap = hashMap2;
                                    cursor = cursor2;
                                    try {
                                        setValueToModel(litePalSupport3, supportedFields, null, cursor2, sparseArray);
                                        setGenericValueToModel(litePalSupport4, supportedGenericFields, hashMap);
                                        if (associationsInfo.getAssociationType() != 2) {
                                            if (obj == null) {
                                                if (associationsInfo.getAssociationType() == 1) {
                                                    setFieldValue(litePalSupport2, associationsInfo.getAssociateOtherModelFromSelf(), litePalSupport4);
                                                }
                                                if (!cursor.moveToNext()) {
                                                    break;
                                                }
                                                hashMap2 = hashMap;
                                                cursor2 = cursor;
                                            }
                                        }
                                        Field associateOtherModelFromSelf = associationsInfo.getAssociateOtherModelFromSelf();
                                        Collection collection = (Collection) getFieldValue(litePalSupport2, associateOtherModelFromSelf);
                                        if (collection == null) {
                                            if (isList(associateOtherModelFromSelf.getType())) {
                                                collection = new ArrayList();
                                            } else {
                                                collection = new HashSet();
                                            }
                                            DynamicExecutor.setField(litePalSupport2, associateOtherModelFromSelf.getName(), collection, litePalSupport.getClass());
                                        }
                                        collection.add(litePalSupport4);
                                        if (!cursor.moveToNext()) {
                                            break;
                                        }
                                        hashMap2 = hashMap;
                                        cursor2 = cursor;
                                    } catch (Exception e2) {
                                        e = e2;
                                    } catch (Throwable th) {
                                        e = th;
                                    }
                                }
                                sparseArray.clear();
                                hashMap.clear();
                                if (cursor != null) {
                                    cursor.close();
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            cursor = cursor2;
                        } catch (Throwable th2) {
                            e = th2;
                            cursor = cursor2;
                        }
                    }
                    cursor = cursor2;
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (Exception e4) {
                    e = e4;
                    findBySQL = null;
                } catch (Throwable th3) {
                    e = th3;
                    Cursor cursor3 = null;
                }
            }
            return;
        }
        return;
        cursor3 = cursor;
        if (cursor3 != null) {
            cursor3.close();
        }
        throw e;
        findBySQL = cursor;
        try {
            throw new LitePalSupportException(e.getMessage(), e);
        } catch (Throwable th4) {
            e = th4;
            cursor3 = findBySQL;
            if (cursor3 != null) {
                cursor3.close();
            }
            throw e;
        }
        throw new LitePalSupportException(e.getMessage(), e);
    }

    private void setToModelByReflection(Object obj, Field field, int i, String str, Cursor cursor) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        String genericTypeName;
        Encrypt encrypt;
        Encrypt encrypt2;
        i = cursor.getClass().getMethod(str, new Class[]{Integer.TYPE}).invoke(cursor, new Object[]{Integer.valueOf(i)});
        if (field.getType() != Boolean.TYPE) {
            if (field.getType() != Boolean.class) {
                if (field.getType() != Character.TYPE) {
                    if (field.getType() != Character.class) {
                        if (field.getType() == Date.class) {
                            i = ((Long) i).longValue();
                            i = i <= 0 ? 0 : new Date(i);
                        }
                        cursor = "java.lang.String";
                        if (isCollection(field.getType()) != null) {
                            str = (Collection) DynamicExecutor.getField(obj, field.getName(), obj.getClass());
                            if (str == null) {
                                if (isList(field.getType()) != null) {
                                    str = new ArrayList();
                                } else {
                                    str = new HashSet();
                                }
                                DynamicExecutor.setField(obj, field.getName(), str, obj.getClass());
                            }
                            genericTypeName = getGenericTypeName(field);
                            if (cursor.equals(genericTypeName) != null) {
                                encrypt = (Encrypt) field.getAnnotation(Encrypt.class);
                                if (encrypt != null) {
                                    i = decryptValue(encrypt.algorithm(), i);
                                }
                            } else if (!(obj.getClass().getName().equals(genericTypeName) == null || ((i instanceof Long) == null && (i instanceof Integer) == null))) {
                                i = Operator.find(obj.getClass(), ((Long) i).longValue());
                            }
                            str.add(i);
                            return;
                        }
                        encrypt2 = (Encrypt) field.getAnnotation(Encrypt.class);
                        if (!(encrypt2 == null || cursor.equals(field.getType().getName()) == null)) {
                            i = decryptValue(encrypt2.algorithm(), i);
                        }
                        DynamicExecutor.setField(obj, field.getName(), i, obj.getClass());
                    }
                }
                i = Character.valueOf(((String) i).charAt(0));
                cursor = "java.lang.String";
                if (isCollection(field.getType()) != null) {
                    encrypt2 = (Encrypt) field.getAnnotation(Encrypt.class);
                    i = decryptValue(encrypt2.algorithm(), i);
                    DynamicExecutor.setField(obj, field.getName(), i, obj.getClass());
                }
                str = (Collection) DynamicExecutor.getField(obj, field.getName(), obj.getClass());
                if (str == null) {
                    if (isList(field.getType()) != null) {
                        str = new HashSet();
                    } else {
                        str = new ArrayList();
                    }
                    DynamicExecutor.setField(obj, field.getName(), str, obj.getClass());
                }
                genericTypeName = getGenericTypeName(field);
                if (cursor.equals(genericTypeName) != null) {
                    i = Operator.find(obj.getClass(), ((Long) i).longValue());
                } else {
                    encrypt = (Encrypt) field.getAnnotation(Encrypt.class);
                    if (encrypt != null) {
                        i = decryptValue(encrypt.algorithm(), i);
                    }
                }
                str.add(i);
                return;
            }
        }
        if ("0".equals(String.valueOf(i)) != null) {
            i = Boolean.valueOf(false);
        } else {
            if ("1".equals(String.valueOf(i)) != null) {
                i = Boolean.valueOf(true);
            }
        }
        cursor = "java.lang.String";
        if (isCollection(field.getType()) != null) {
            str = (Collection) DynamicExecutor.getField(obj, field.getName(), obj.getClass());
            if (str == null) {
                if (isList(field.getType()) != null) {
                    str = new ArrayList();
                } else {
                    str = new HashSet();
                }
                DynamicExecutor.setField(obj, field.getName(), str, obj.getClass());
            }
            genericTypeName = getGenericTypeName(field);
            if (cursor.equals(genericTypeName) != null) {
                encrypt = (Encrypt) field.getAnnotation(Encrypt.class);
                if (encrypt != null) {
                    i = decryptValue(encrypt.algorithm(), i);
                }
            } else {
                i = Operator.find(obj.getClass(), ((Long) i).longValue());
            }
            str.add(i);
            return;
        }
        encrypt2 = (Encrypt) field.getAnnotation(Encrypt.class);
        i = decryptValue(encrypt2.algorithm(), i);
        DynamicExecutor.setField(obj, field.getName(), i, obj.getClass());
    }

    protected Object decryptValue(String str, Object obj) {
        return (str == null || obj == null || JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM.equalsIgnoreCase(str) == null) ? obj : CipherUtil.aesDecrypt((String) obj);
    }
}
