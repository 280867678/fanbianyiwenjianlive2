package org.seamless.util.dbunit;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sql.DataSource;
import org.dbunit.database.DatabaseConfig;
import org.dbunit.database.DatabaseConnection;
import org.dbunit.database.IDatabaseConnection;
import org.dbunit.dataset.IDataSet;
import org.dbunit.dataset.ReplacementDataSet;
import org.dbunit.dataset.xml.FlatXmlDataSet;
import org.dbunit.operation.DatabaseOperation;

/* loaded from: classes.dex */
public abstract class DBUnitOperations extends ArrayList<AbstractC21481c> {

    /* renamed from: a */
    private static final Logger f66353a = Logger.getLogger(DBUnitOperations.class.getName());

    protected abstract void disableReferentialIntegrity(IDatabaseConnection iDatabaseConnection);

    /* JADX INFO: Access modifiers changed from: protected */
    public void editConfig(DatabaseConfig databaseConfig) {
    }

    protected abstract void enableReferentialIntegrity(IDatabaseConnection iDatabaseConnection);

    public abstract DataSource getDataSource();

    /* renamed from: org.seamless.util.dbunit.DBUnitOperations$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC21481c {

        /* renamed from: b */
        ReplacementDataSet f66355b;

        /* renamed from: c */
        DatabaseOperation f66356c;

        /* renamed from: a */
        protected abstract InputStream mo1294a(String str);

        public AbstractC21481c(String str) {
            this(str, null, DatabaseOperation.CLEAN_INSERT);
        }

        public AbstractC21481c(String str, String str2) {
            this(str, str2, DatabaseOperation.CLEAN_INSERT);
        }

        public AbstractC21481c(String str, String str2, DatabaseOperation databaseOperation) {
            ReplacementDataSet replacementDataSet;
            try {
                if (str2 != null) {
                    replacementDataSet = new ReplacementDataSet(new FlatXmlDataSet(mo1294a(str), mo1294a(str2)));
                } else {
                    replacementDataSet = new ReplacementDataSet(new FlatXmlDataSet(mo1294a(str)));
                }
                this.f66355b = replacementDataSet;
                this.f66355b.addReplacementObject("[NULL]", (Object) null);
                this.f66356c = databaseOperation;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        /* renamed from: a */
        public IDataSet m1295a() {
            return this.f66355b;
        }

        /* renamed from: b */
        public DatabaseOperation m1292b() {
            return this.f66356c;
        }

        /* renamed from: a */
        public void m1293a(IDatabaseConnection iDatabaseConnection) {
            try {
                this.f66356c.execute(iDatabaseConnection, this.f66355b);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* renamed from: org.seamless.util.dbunit.DBUnitOperations$a */
    /* loaded from: classes.dex */
    public static class C21479a extends AbstractC21481c {
        public C21479a(String str) {
            super(str);
        }

        public C21479a(String str, String str2) {
            super(str, str2);
        }

        public C21479a(String str, String str2, DatabaseOperation databaseOperation) {
            super(str, str2, databaseOperation);
        }

        @Override // org.seamless.util.dbunit.DBUnitOperations.AbstractC21481c
        /* renamed from: a */
        protected InputStream mo1294a(String str) {
            return Thread.currentThread().getContextClassLoader().getResourceAsStream(str);
        }
    }

    /* renamed from: org.seamless.util.dbunit.DBUnitOperations$b */
    /* loaded from: classes.dex */
    public class C21480b extends AbstractC21481c {
        public C21480b(String str) {
            super(str);
        }

        public C21480b(String str, String str2) {
            super(str, str2);
        }

        public C21480b(String str, String str2, DatabaseOperation databaseOperation) {
            super(str, str2, databaseOperation);
        }

        @Override // org.seamless.util.dbunit.DBUnitOperations.AbstractC21481c
        /* renamed from: a */
        protected InputStream mo1294a(String str) {
            try {
                return new FileInputStream(str);
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void execute() {
        Throwable th;
        IDatabaseConnection iDatabaseConnection;
        Logger logger = f66353a;
        logger.info("Executing DBUnit operations: " + size());
        try {
            iDatabaseConnection = getConnection();
            try {
                disableReferentialIntegrity(iDatabaseConnection);
                Iterator<AbstractC21481c> it2 = iterator();
                while (it2.hasNext()) {
                    it2.next().m1293a(iDatabaseConnection);
                }
                enableReferentialIntegrity(iDatabaseConnection);
                if (iDatabaseConnection != null) {
                    try {
                        iDatabaseConnection.close();
                    } catch (Exception e) {
                        Logger logger2 = f66353a;
                        Level level = Level.WARNING;
                        logger2.log(level, "Failed to close connection after DBUnit operation: " + e, (Throwable) e);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (iDatabaseConnection != null) {
                    try {
                        iDatabaseConnection.close();
                    } catch (Exception e2) {
                        Logger logger3 = f66353a;
                        Level level2 = Level.WARNING;
                        logger3.log(level2, "Failed to close connection after DBUnit operation: " + e2, (Throwable) e2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            iDatabaseConnection = null;
        }
    }

    protected IDatabaseConnection getConnection() {
        try {
            DatabaseConnection databaseConnection = new DatabaseConnection(getDataSource().getConnection());
            editConfig(databaseConnection.getConfig());
            return databaseConnection;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
