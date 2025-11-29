package com.slzhibo.library.utils.litepal.tablemanager;

import android.database.sqlite.SQLiteDatabase;
import com.slzhibo.library.utils.litepal.LitePalBase;
import com.slzhibo.library.utils.litepal.parser.LitePalAttr;
import com.slzhibo.library.utils.litepal.tablemanager.model.AssociationsModel;
import com.slzhibo.library.utils.litepal.tablemanager.model.TableModel;
import java.util.ArrayList;
import java.util.Collection;

public abstract class Generator extends LitePalBase {
    public static final String TAG = "Generator";
    private Collection<AssociationsModel> mAllRelationModels;
    private Collection<TableModel> mTableModels;

    protected abstract void addOrUpdateAssociation(SQLiteDatabase sQLiteDatabase, boolean z);

    protected abstract void createOrUpgradeTable(SQLiteDatabase sQLiteDatabase, boolean z);

    protected Collection<TableModel> getAllTableModels() {
        if (this.mTableModels == null) {
            this.mTableModels = new ArrayList();
        }
        if (!canUseCache()) {
            this.mTableModels.clear();
            for (String tableModel : LitePalAttr.getInstance().getClassNames()) {
                this.mTableModels.add(getTableModel(tableModel));
            }
        }
        return this.mTableModels;
    }

    protected Collection<AssociationsModel> getAllAssociations() {
        Collection collection = this.mAllRelationModels;
        if (collection == null || collection.isEmpty()) {
            this.mAllRelationModels = getAssociations(LitePalAttr.getInstance().getClassNames());
        }
        return this.mAllRelationModels;
    }

    protected void execute(java.util.List<java.lang.String> r4, android.database.sqlite.SQLiteDatabase r5) {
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
        r0 = "";
        if (r4 == 0) goto L_0x003f;
    L_0x0004:
        r1 = r4.isEmpty();	 Catch:{ SQLException -> 0x0028 }
        if (r1 != 0) goto L_0x003f;	 Catch:{ SQLException -> 0x0028 }
    L_0x000a:
        r4 = r4.iterator();	 Catch:{ SQLException -> 0x0028 }
    L_0x000e:
        r1 = r4.hasNext();	 Catch:{ SQLException -> 0x0028 }
        if (r1 == 0) goto L_0x003f;	 Catch:{ SQLException -> 0x0028 }
    L_0x0014:
        r1 = r4.next();	 Catch:{ SQLException -> 0x0028 }
        r1 = (java.lang.String) r1;	 Catch:{ SQLException -> 0x0028 }
        r2 = android.text.TextUtils.isEmpty(r1);	 Catch:{ SQLException -> 0x0028 }
        if (r2 != 0) goto L_0x000e;	 Catch:{ SQLException -> 0x0028 }
    L_0x0020:
        r0 = com.slzhibo.library.utils.litepal.util.BaseUtility.changeCase(r1);	 Catch:{ SQLException -> 0x0028 }
        r5.execSQL(r0);	 Catch:{ SQLException -> 0x0028 }
        goto L_0x000e;
    L_0x0028:
        r4 = new com.slzhibo.library.utils.litepal.exceptions.DatabaseGenerateException;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r1 = "An exception that indicates there was an error with SQL parsing or execution. ";
        r5.append(r1);
        r5.append(r0);
        r5 = r5.toString();
        r4.<init>(r5);
        throw r4;
    L_0x003f:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.litepal.tablemanager.Generator.execute(java.util.List, android.database.sqlite.SQLiteDatabase):void");
    }

    private static void addAssociation(SQLiteDatabase sQLiteDatabase, boolean z) {
        new Creator().addOrUpdateAssociation(sQLiteDatabase, z);
    }

    private static void updateAssociations(SQLiteDatabase sQLiteDatabase) {
        new Upgrader().addOrUpdateAssociation(sQLiteDatabase, false);
    }

    private static void upgradeTables(SQLiteDatabase sQLiteDatabase) {
        new Upgrader().createOrUpgradeTable(sQLiteDatabase, false);
    }

    private static void create(SQLiteDatabase sQLiteDatabase, boolean z) {
        new Creator().createOrUpgradeTable(sQLiteDatabase, z);
    }

    private static void drop(SQLiteDatabase sQLiteDatabase) {
        new Dropper().createOrUpgradeTable(sQLiteDatabase, false);
    }

    private boolean canUseCache() {
        Collection collection = this.mTableModels;
        boolean z = false;
        if (collection == null) {
            return false;
        }
        if (collection.size() == LitePalAttr.getInstance().getClassNames().size()) {
            z = true;
        }
        return z;
    }

    static void create(SQLiteDatabase sQLiteDatabase) {
        create(sQLiteDatabase, true);
        addAssociation(sQLiteDatabase, true);
    }

    static void upgrade(SQLiteDatabase sQLiteDatabase) {
        drop(sQLiteDatabase);
        create(sQLiteDatabase, false);
        updateAssociations(sQLiteDatabase);
        upgradeTables(sQLiteDatabase);
        addAssociation(sQLiteDatabase, false);
    }
}
