package com.gen.p060mh.webapps.database;

import com.gen.p060mh.webapps.database.Table;

/* renamed from: com.gen.mh.webapps.database.DBModule */
public class DBModule {
    @DatabaseProperty(primary = true)

    /* renamed from: ID */
    int f1366ID = -1;

    public int getID() {
        return this.f1366ID;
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

    /* access modifiers changed from: protected */
    public void finalize() throws Throwable {
        table().removeCache(this.f1366ID);
        super.finalize();
    }
}
