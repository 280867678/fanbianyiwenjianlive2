package com.slzhibo.library.utils.litepal.crud;

import android.database.sqlite.SQLiteDatabase;
import com.slzhibo.library.utils.litepal.Operator;
import com.slzhibo.library.utils.litepal.crud.async.AsyncExecutor;
import com.slzhibo.library.utils.litepal.crud.async.SaveExecutor;
import com.slzhibo.library.utils.litepal.crud.async.UpdateOrDeleteExecutor;
import com.slzhibo.library.utils.litepal.exceptions.LitePalSupportException;
import com.slzhibo.library.utils.litepal.tablemanager.Connector;
import com.slzhibo.library.utils.litepal.util.BaseUtility;
import com.slzhibo.library.utils.litepal.util.DBUtility;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class LitePalSupport {
    protected static final String AES = "AES";
    protected static final String MD5 = "MD5";
    Map<String, List<Long>> associatedModelsMapForJoinTable;
    private Map<String, Set<Long>> associatedModelsMapWithFK;
    private Map<String, Long> associatedModelsMapWithoutFK;
    long baseObjId;
    private List<String> fieldsToSetToDefault;
    private List<String> listToClearAssociatedFK;
    private List<String> listToClearSelfFK;

    public int delete() {
        int onDelete;
        synchronized (LitePalSupport.class) {
            SQLiteDatabase database = Connector.getDatabase();
            database.beginTransaction();
            try {
                onDelete = new DeleteHandler(database).onDelete(this);
                this.baseObjId = 0;
                database.setTransactionSuccessful();
            } finally {
                database.endTransaction();
            }
        }
        return onDelete;
    }

    public UpdateOrDeleteExecutor deleteAsync() {
        final AsyncExecutor updateOrDeleteExecutor = new UpdateOrDeleteExecutor();
        updateOrDeleteExecutor.submit(new Runnable() {
            public void run() {
                synchronized (LitePalSupport.class) {
                    final int delete = LitePalSupport.this.delete();
                    if (updateOrDeleteExecutor.getListener() != null) {
                        Operator.getHandler().post(new Runnable() {
                            public void run() {
                                updateOrDeleteExecutor.getListener().onFinish(delete);
                            }
                        });
                    }
                }
            }
        });
        return updateOrDeleteExecutor;
    }

    public int update(long j) {
        synchronized (LitePalSupport.class) {
            try {
                j = new UpdateHandler(Connector.getDatabase()).onUpdate(this, j);
                getFieldsToSetToDefault().clear();
            } catch (long j2) {
                throw new LitePalSupportException(j2.getMessage(), j2);
            }
        }
        return j2;
    }

    public UpdateOrDeleteExecutor updateAsync(final long j) {
        final AsyncExecutor updateOrDeleteExecutor = new UpdateOrDeleteExecutor();
        updateOrDeleteExecutor.submit(new Runnable() {
            public void run() {
                synchronized (LitePalSupport.class) {
                    final int update = LitePalSupport.this.update(j);
                    if (updateOrDeleteExecutor.getListener() != null) {
                        Operator.getHandler().post(new Runnable() {
                            public void run() {
                                updateOrDeleteExecutor.getListener().onFinish(update);
                            }
                        });
                    }
                }
            }
        });
        return updateOrDeleteExecutor;
    }

    public int updateAll(String... strArr) {
        synchronized (LitePalSupport.class) {
            try {
                strArr = new UpdateHandler(Connector.getDatabase()).onUpdateAll(this, strArr);
                getFieldsToSetToDefault().clear();
            } catch (String[] strArr2) {
                throw new LitePalSupportException(strArr2.getMessage(), strArr2);
            }
        }
        return strArr2;
    }

    public UpdateOrDeleteExecutor updateAllAsync(final String... strArr) {
        final AsyncExecutor updateOrDeleteExecutor = new UpdateOrDeleteExecutor();
        updateOrDeleteExecutor.submit(new Runnable() {
            public void run() {
                synchronized (LitePalSupport.class) {
                    final int updateAll = LitePalSupport.this.updateAll(strArr);
                    if (updateOrDeleteExecutor.getListener() != null) {
                        Operator.getHandler().post(new Runnable() {
                            public void run() {
                                updateOrDeleteExecutor.getListener().onFinish(updateAll);
                            }
                        });
                    }
                }
            }
        });
        return updateOrDeleteExecutor;
    }

    public boolean save() {
        try {
            saveThrows();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public SaveExecutor saveAsync() {
        final AsyncExecutor saveExecutor = new SaveExecutor();
        saveExecutor.submit(new Runnable() {
            public void run() {
                synchronized (LitePalSupport.class) {
                    final boolean save = LitePalSupport.this.save();
                    if (saveExecutor.getListener() != null) {
                        Operator.getHandler().post(new Runnable() {
                            public void run() {
                                saveExecutor.getListener().onFinish(save);
                            }
                        });
                    }
                }
            }
        });
        return saveExecutor;
    }

    public void saveThrows() {
        synchronized (LitePalSupport.class) {
            SQLiteDatabase database = Connector.getDatabase();
            database.beginTransaction();
            try {
                new SaveHandler(database).onSave(this);
                clearAssociatedData();
                database.setTransactionSuccessful();
                database.endTransaction();
            } catch (Throwable e) {
                throw new LitePalSupportException(e.getMessage(), e);
            } catch (Throwable th) {
                database.endTransaction();
            }
        }
    }

    @Deprecated
    public boolean saveIfNotExist(String... strArr) {
        return Operator.isExist(getClass(), strArr) == null ? save() : null;
    }

    public boolean saveOrUpdate(java.lang.String... r5) {
        /* JADX: method processing error */
/*
Error: java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:410)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.fixIterableType(LoopRegionVisitor.java:308)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.checkIterableForEach(LoopRegionVisitor.java:249)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.processLoopRegion(LoopRegionVisitor.java:68)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.enterRegion(LoopRegionVisitor.java:52)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:56)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:58)
	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:18)
	at jadx.core.dex.visitors.regions.LoopRegionVisitor.visit(LoopRegionVisitor.java:46)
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
        r4 = this;
        r0 = com.slzhibo.library.utils.litepal.crud.LitePalSupport.class;
        monitor-enter(r0);
        if (r5 != 0) goto L_0x000b;
    L_0x0005:
        r5 = r4.save();	 Catch:{ all -> 0x0065 }
        monitor-exit(r0);	 Catch:{ all -> 0x0065 }
        return r5;	 Catch:{ all -> 0x0065 }
    L_0x000b:
        r5 = com.slzhibo.library.utils.litepal.Operator.where(r5);	 Catch:{ all -> 0x0065 }
        r1 = r4.getClass();	 Catch:{ all -> 0x0065 }
        r5 = r5.find(r1);	 Catch:{ all -> 0x0065 }
        r1 = r5.isEmpty();	 Catch:{ all -> 0x0065 }
        if (r1 == 0) goto L_0x0023;	 Catch:{ all -> 0x0065 }
    L_0x001d:
        r5 = r4.save();	 Catch:{ all -> 0x0065 }
        monitor-exit(r0);	 Catch:{ all -> 0x0065 }
        return r5;	 Catch:{ all -> 0x0065 }
    L_0x0023:
        r1 = com.slzhibo.library.utils.litepal.tablemanager.Connector.getDatabase();	 Catch:{ all -> 0x0065 }
        r1.beginTransaction();	 Catch:{ all -> 0x0065 }
        r5 = r5.iterator();	 Catch:{ Exception -> 0x0057 }
    L_0x002e:
        r2 = r5.hasNext();	 Catch:{ Exception -> 0x0057 }
        if (r2 == 0) goto L_0x004c;	 Catch:{ Exception -> 0x0057 }
    L_0x0034:
        r2 = r5.next();	 Catch:{ Exception -> 0x0057 }
        r2 = (com.slzhibo.library.utils.litepal.crud.LitePalSupport) r2;	 Catch:{ Exception -> 0x0057 }
        r2 = r2.getBaseObjId();	 Catch:{ Exception -> 0x0057 }
        r4.baseObjId = r2;	 Catch:{ Exception -> 0x0057 }
        r2 = new com.slzhibo.library.utils.litepal.crud.SaveHandler;	 Catch:{ Exception -> 0x0057 }
        r2.<init>(r1);	 Catch:{ Exception -> 0x0057 }
        r2.onSave(r4);	 Catch:{ Exception -> 0x0057 }
        r4.clearAssociatedData();	 Catch:{ Exception -> 0x0057 }
        goto L_0x002e;	 Catch:{ Exception -> 0x0057 }
    L_0x004c:
        r1.setTransactionSuccessful();	 Catch:{ Exception -> 0x0057 }
        r5 = 1;
        r1.endTransaction();	 Catch:{ all -> 0x0065 }
        monitor-exit(r0);	 Catch:{ all -> 0x0065 }
        return r5;
    L_0x0055:
        r5 = move-exception;
        goto L_0x0061;
    L_0x0057:
        r5 = move-exception;
        r5.printStackTrace();	 Catch:{ all -> 0x0055 }
        r5 = 0;
        r1.endTransaction();	 Catch:{ all -> 0x0065 }
        monitor-exit(r0);	 Catch:{ all -> 0x0065 }
        return r5;	 Catch:{ all -> 0x0065 }
    L_0x0061:
        r1.endTransaction();	 Catch:{ all -> 0x0065 }
        throw r5;	 Catch:{ all -> 0x0065 }
    L_0x0065:
        r5 = move-exception;	 Catch:{ all -> 0x0065 }
        monitor-exit(r0);	 Catch:{ all -> 0x0065 }
        goto L_0x0069;
    L_0x0068:
        throw r5;
    L_0x0069:
        goto L_0x0068;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.litepal.crud.LitePalSupport.saveOrUpdate(java.lang.String[]):boolean");
    }

    public SaveExecutor saveOrUpdateAsync(final String... strArr) {
        final AsyncExecutor saveExecutor = new SaveExecutor();
        saveExecutor.submit(new Runnable() {
            public void run() {
                synchronized (LitePalSupport.class) {
                    final boolean saveOrUpdate = LitePalSupport.this.saveOrUpdate(strArr);
                    if (saveExecutor.getListener() != null) {
                        Operator.getHandler().post(new Runnable() {
                            public void run() {
                                saveExecutor.getListener().onFinish(saveOrUpdate);
                            }
                        });
                    }
                }
            }
        });
        return saveExecutor;
    }

    public boolean isSaved() {
        return this.baseObjId > 0;
    }

    public void clearSavedState() {
        this.baseObjId = 0;
    }

    public void setToDefault(String str) {
        getFieldsToSetToDefault().add(str);
    }

    public void assignBaseObjId(int i) {
        this.baseObjId = (long) i;
    }

    protected LitePalSupport() {
    }

    protected long getBaseObjId() {
        return this.baseObjId;
    }

    protected String getClassName() {
        return getClass().getName();
    }

    protected String getTableName() {
        return BaseUtility.changeCase(DBUtility.getTableNameByClassName(getClassName()));
    }

    List<String> getFieldsToSetToDefault() {
        if (this.fieldsToSetToDefault == null) {
            this.fieldsToSetToDefault = new ArrayList();
        }
        return this.fieldsToSetToDefault;
    }

    void addAssociatedModelWithFK(String str, long j) {
        Set set = (Set) getAssociatedModelsMapWithFK().get(str);
        if (set == null) {
            set = new HashSet();
            set.add(Long.valueOf(j));
            this.associatedModelsMapWithFK.put(str, set);
            return;
        }
        set.add(Long.valueOf(j));
    }

    Map<String, Set<Long>> getAssociatedModelsMapWithFK() {
        if (this.associatedModelsMapWithFK == null) {
            this.associatedModelsMapWithFK = new HashMap();
        }
        return this.associatedModelsMapWithFK;
    }

    void addAssociatedModelForJoinTable(String str, long j) {
        List list = (List) getAssociatedModelsMapForJoinTable().get(str);
        if (list == null) {
            list = new ArrayList();
            list.add(Long.valueOf(j));
            this.associatedModelsMapForJoinTable.put(str, list);
            return;
        }
        list.add(Long.valueOf(j));
    }

    void addEmptyModelForJoinTable(String str) {
        if (((List) getAssociatedModelsMapForJoinTable().get(str)) == null) {
            this.associatedModelsMapForJoinTable.put(str, new ArrayList());
        }
    }

    Map<String, List<Long>> getAssociatedModelsMapForJoinTable() {
        if (this.associatedModelsMapForJoinTable == null) {
            this.associatedModelsMapForJoinTable = new HashMap();
        }
        return this.associatedModelsMapForJoinTable;
    }

    void addAssociatedModelWithoutFK(String str, long j) {
        getAssociatedModelsMapWithoutFK().put(str, Long.valueOf(j));
    }

    Map<String, Long> getAssociatedModelsMapWithoutFK() {
        if (this.associatedModelsMapWithoutFK == null) {
            this.associatedModelsMapWithoutFK = new HashMap();
        }
        return this.associatedModelsMapWithoutFK;
    }

    void addFKNameToClearSelf(String str) {
        List listToClearSelfFK = getListToClearSelfFK();
        if (!listToClearSelfFK.contains(str)) {
            listToClearSelfFK.add(str);
        }
    }

    List<String> getListToClearSelfFK() {
        if (this.listToClearSelfFK == null) {
            this.listToClearSelfFK = new ArrayList();
        }
        return this.listToClearSelfFK;
    }

    void addAssociatedTableNameToClearFK(String str) {
        List listToClearAssociatedFK = getListToClearAssociatedFK();
        if (!listToClearAssociatedFK.contains(str)) {
            listToClearAssociatedFK.add(str);
        }
    }

    List<String> getListToClearAssociatedFK() {
        if (this.listToClearAssociatedFK == null) {
            this.listToClearAssociatedFK = new ArrayList();
        }
        return this.listToClearAssociatedFK;
    }

    void clearAssociatedData() {
        clearIdOfModelWithFK();
        clearIdOfModelWithoutFK();
        clearIdOfModelForJoinTable();
        clearFKNameList();
    }

    private void clearIdOfModelWithFK() {
        for (String str : getAssociatedModelsMapWithFK().keySet()) {
            ((Set) this.associatedModelsMapWithFK.get(str)).clear();
        }
        this.associatedModelsMapWithFK.clear();
    }

    private void clearIdOfModelWithoutFK() {
        getAssociatedModelsMapWithoutFK().clear();
    }

    private void clearIdOfModelForJoinTable() {
        for (String str : getAssociatedModelsMapForJoinTable().keySet()) {
            ((List) this.associatedModelsMapForJoinTable.get(str)).clear();
        }
        this.associatedModelsMapForJoinTable.clear();
    }

    private void clearFKNameList() {
        getListToClearSelfFK().clear();
        getListToClearAssociatedFK().clear();
    }
}
