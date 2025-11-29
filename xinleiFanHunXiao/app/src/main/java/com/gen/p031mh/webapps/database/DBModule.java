package com.gen.p031mh.webapps.database;

import com.gen.p031mh.webapps.database.Table;

/* renamed from: com.gen.mh.webapps.database.DBModule */
/* loaded from: classes6.dex */
public class DBModule {
    @DatabaseProperty(primary = true)

    /* renamed from: ID */
    int f1112ID = -1;

    public int getID() {
        return this.f1112ID;
    }

    public <T extends DBModule> Table<T> table() throws Table.SQLTaleNoSetupException {
        return Table.from(getClass());
    }

    public void save() {
        try {
            table().save(this);
        } catch (Table.SQLTaleNoSetupException e) {
            e.printStackTrace();
        }
    }

    public void remove() {
        try {
            table().remove(this);
        } catch (Table.SQLTaleNoSetupException e) {
            e.printStackTrace();
        }
    }

    protected void finalize() throws Throwable {
        table().removeCache(this.f1112ID);
        super.finalize();
    }
}
