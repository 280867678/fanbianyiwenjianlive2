package com.slzhibo.library.utils.litepal.tablemanager.typechange;

import com.microsoft.appcenter.ingestion.models.properties.BooleanTypedProperty;

public class BooleanOrm extends OrmChange {
    @Override // com.slzhibo.library.utils.litepal.tablemanager.typechange.OrmChange
    public String object2Relation(String str) {
        if (str == null) {
            return null;
        }
        if (str.equals(BooleanTypedProperty.TYPE) || str.equals("java.lang.Boolean")) {
            return "integer";
        }
        return null;
    }
}
