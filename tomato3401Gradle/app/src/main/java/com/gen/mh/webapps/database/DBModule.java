package com.gen.mh.webapps.database;

import com.gen.mh.webapps.database.Table;

/* loaded from: classes2.dex */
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

    protected void finalize() throws Throwable {
        table().removeCache(this.ID);
        super.finalize();
    }
}
