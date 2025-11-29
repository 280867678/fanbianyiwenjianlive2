package com.gen.mh.webapps.database;

import com.gen.mh.webapps.database.Table;

public class DBModule {
    @DatabaseProperty(primary = true)
    int ID = -1;

    public int getID() {
        return this.ID;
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
        table().removeCache(this.ID);
        super.finalize();
    }
}
