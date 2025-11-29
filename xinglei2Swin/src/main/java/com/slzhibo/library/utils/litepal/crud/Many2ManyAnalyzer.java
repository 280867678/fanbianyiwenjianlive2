package com.slzhibo.library.utils.litepal.crud;

import com.slzhibo.library.utils.litepal.crud.model.AssociationsInfo;
import com.slzhibo.library.utils.litepal.util.BaseUtility;
import com.slzhibo.library.utils.litepal.util.DBUtility;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;

public class Many2ManyAnalyzer extends AssociationsAnalyzer {
    void analyze(LitePalSupport litePalSupport, AssociationsInfo associationsInfo) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        Collection<LitePalSupport> associatedModels = getAssociatedModels(litePalSupport, associationsInfo);
        declareAssociations(litePalSupport, associationsInfo);
        if (associatedModels != null) {
            for (LitePalSupport litePalSupport2 : associatedModels) {
                Collection checkAssociatedModelCollection = checkAssociatedModelCollection(getReverseAssociatedModels(litePalSupport2, associationsInfo), associationsInfo.getAssociateSelfFromOtherModel());
                addNewModelForAssociatedModel(checkAssociatedModelCollection, litePalSupport);
                setReverseAssociatedModels(litePalSupport2, associationsInfo, checkAssociatedModelCollection);
                dealAssociatedModel(litePalSupport, litePalSupport2);
            }
        }
    }

    private void declareAssociations(LitePalSupport litePalSupport, AssociationsInfo associationsInfo) {
        litePalSupport.addEmptyModelForJoinTable(getAssociatedTableName(associationsInfo));
    }

    private void addNewModelForAssociatedModel(Collection<LitePalSupport> collection, LitePalSupport litePalSupport) {
        if (!collection.contains(litePalSupport)) {
            collection.add(litePalSupport);
        }
    }

    private void dealAssociatedModel(LitePalSupport litePalSupport, LitePalSupport litePalSupport2) {
        if (litePalSupport2.isSaved()) {
            litePalSupport.addAssociatedModelForJoinTable(litePalSupport2.getTableName(), litePalSupport2.getBaseObjId());
        }
    }

    private String getAssociatedTableName(AssociationsInfo associationsInfo) {
        return BaseUtility.changeCase(DBUtility.getTableNameByClassName(associationsInfo.getAssociatedClassName()));
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @java.lang.Deprecated
    private boolean isDataExists(com.slzhibo.library.utils.litepal.crud.LitePalSupport r11, com.slzhibo.library.utils.litepal.crud.LitePalSupport r12) {
        /*
        r10 = this;
        r0 = com.slzhibo.library.utils.litepal.tablemanager.Connector.getDatabase();
        r8 = 1;
        r9 = 0;
        r1 = r10.getJoinTableName(r11, r12);	 Catch:{ Exception -> 0x0028 }
        r2 = 0;
        r3 = r10.getSelection(r11, r12);	 Catch:{ Exception -> 0x0028 }
        r4 = r10.getSelectionArgs(r11, r12);	 Catch:{ Exception -> 0x0028 }
        r5 = 0;
        r6 = 0;
        r7 = 0;
        r9 = r0.query(r1, r2, r3, r4, r5, r6, r7);	 Catch:{ Exception -> 0x0028 }
        r11 = r9.getCount();	 Catch:{ Exception -> 0x0028 }
        if (r11 <= 0) goto L_0x0021;
    L_0x0020:
        goto L_0x0022;
    L_0x0021:
        r8 = 0;
    L_0x0022:
        r9.close();
        return r8;
    L_0x0026:
        r11 = move-exception;
        goto L_0x0030;
    L_0x0028:
        r11 = move-exception;
        r11.printStackTrace();	 Catch:{ all -> 0x0026 }
        r9.close();
        return r8;
    L_0x0030:
        r9.close();
        throw r11;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.litepal.crud.Many2ManyAnalyzer.isDataExists(com.slzhibo.library.utils.litepal.crud.LitePalSupport, com.slzhibo.library.utils.litepal.crud.LitePalSupport):boolean");
    }

    private String getSelection(LitePalSupport litePalSupport, LitePalSupport litePalSupport2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getForeignKeyColumnName(litePalSupport.getTableName()));
        stringBuilder.append(" = ? and ");
        stringBuilder.append(getForeignKeyColumnName(litePalSupport2.getTableName()));
        stringBuilder.append(" = ?");
        return stringBuilder.toString();
    }

    private String[] getSelectionArgs(LitePalSupport litePalSupport, LitePalSupport litePalSupport2) {
        return new String[]{String.valueOf(litePalSupport.getBaseObjId()), String.valueOf(litePalSupport2.getBaseObjId())};
    }

    private String getJoinTableName(LitePalSupport litePalSupport, LitePalSupport litePalSupport2) {
        return getIntermediateTableName(litePalSupport, litePalSupport2.getTableName());
    }
}
