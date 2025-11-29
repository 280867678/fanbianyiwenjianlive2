package com.gen.mh.webapps.database;

import com.gen.mh.webapps.database.Table;

/* loaded from: classes.dex */
public class DBModule {
    @DatabaseProperty(primary = true)
    int ID = -1;

    protected void finalize() throws Throwable {
        table().removeCache(this.ID);
        super.finalize();
    }

    public int getID() {
        return this.ID;
    }

    public void remove() {
        try {
            table().remove(this);
        } catch (Table.SQLTaleNoSetupException e) {
            e.printStackTrace();
        }
    }

    public void save() {
        try {
            table().save(this);
        } catch (Table.SQLTaleNoSetupException e) {
            e.printStackTrace();
        }
    }

    public <T extends DBModule> Table<T> table() throws Table.SQLTaleNoSetupException {
        return Table.from(getClass());
    }
}
