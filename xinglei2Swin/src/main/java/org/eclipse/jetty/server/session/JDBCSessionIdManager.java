package org.eclipse.jetty.server.session;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import javax.naming.InitialContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.sql.DataSource;
import org.eclipse.jetty.server.Handler;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.server.SessionManager;
import org.eclipse.jetty.server.handler.ContextHandler;
import org.eclipse.jetty.server.session.JDBCSessionManager.Session;
import org.eclipse.jetty.util.log.Logger;

public class JDBCSessionIdManager extends AbstractSessionIdManager {
    static final Logger LOG = SessionHandler.LOG;
    protected String _blobType;
    protected String _connectionUrl;
    protected String _createSessionIdTable;
    protected String _createSessionTable;
    protected DataSource _datasource;
    protected DatabaseAdaptor _dbAdaptor;
    protected String _deleteId;
    protected String _deleteOldExpiredSessions;
    protected String _deleteSession;
    protected Driver _driver;
    protected String _driverClassName;
    protected String _insertId;
    protected String _insertSession;
    protected String _jndiName;
    protected long _lastScavengeTime;
    protected String _longType;
    protected String _queryId;
    protected long _scavengeIntervalMs = 600000;
    protected String _selectBoundedExpiredSessions;
    private String _selectExpiredSessions;
    protected Server _server;
    protected String _sessionIdTable = "JettySessionIds";
    protected final HashSet<String> _sessionIds = new HashSet();
    protected String _sessionTable = "JettySessions";
    protected String _sessionTableRowId = "rowId";
    protected TimerTask _task;
    protected Timer _timer;
    protected String _updateSession;
    protected String _updateSessionAccessTime;
    protected String _updateSessionNode;

    public class DatabaseAdaptor {
        String _dbName;
        boolean _isLower;
        boolean _isUpper;

        public DatabaseAdaptor(DatabaseMetaData databaseMetaData) throws SQLException {
            this._dbName = databaseMetaData.getDatabaseProductName().toLowerCase(Locale.ENGLISH);
            JDBCSessionIdManager.LOG.debug("Using database {}", new Object[]{this._dbName});
            this._isLower = databaseMetaData.storesLowerCaseIdentifiers();
            this._isUpper = databaseMetaData.storesUpperCaseIdentifiers();
        }

        public String convertIdentifier(String str) {
            if (this._isLower) {
                return str.toLowerCase(Locale.ENGLISH);
            }
            if (this._isUpper) {
                str = str.toUpperCase(Locale.ENGLISH);
            }
            return str;
        }

        public String getDBName() {
            return this._dbName;
        }

        public String getBlobType() {
            String str = JDBCSessionIdManager.this._blobType;
            if (str != null) {
                return str;
            }
            return this._dbName.startsWith("postgres") ? "bytea" : "blob";
        }

        public String getLongType() {
            String str = JDBCSessionIdManager.this._longType;
            if (str != null) {
                return str;
            }
            return this._dbName.startsWith("oracle") ? "number(20)" : "bigint";
        }

        public InputStream getBlobInputStream(ResultSet resultSet, String str) throws SQLException {
            if (this._dbName.startsWith("postgres")) {
                return new ByteArrayInputStream(resultSet.getBytes(str));
            }
            return resultSet.getBlob(str).getBinaryStream();
        }

        public String getRowIdColumnName() {
            String str = this._dbName;
            return (str == null || !str.startsWith("oracle")) ? "rowId" : "srowId";
        }

        public boolean isEmptyStringNull() {
            return this._dbName.startsWith("oracle");
        }

        public PreparedStatement getLoadStatement(Connection connection, String str, String str2, String str3) throws SQLException {
            String str4 = "select * from ";
            if ((str2 == null || "".equals(str2)) && isEmptyStringNull()) {
                str2 = new StringBuilder();
                str2.append(str4);
                str2.append(JDBCSessionIdManager.this._sessionTable);
                str2.append(" where sessionId = ? and contextPath is null and virtualHost = ?");
                connection = connection.prepareStatement(str2.toString());
                connection.setString(1, str);
                connection.setString(2, str3);
                return connection;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str4);
            stringBuilder.append(JDBCSessionIdManager.this._sessionTable);
            stringBuilder.append(" where sessionId = ? and contextPath = ? and virtualHost = ?");
            connection = connection.prepareStatement(stringBuilder.toString());
            connection.setString(1, str);
            connection.setString(2, str2);
            connection.setString(3, str3);
            return connection;
        }
    }

    public JDBCSessionIdManager(Server server) {
        this._server = server;
    }

    public JDBCSessionIdManager(Server server, Random random) {
        super(random);
        this._server = server;
    }

    public void setDriverInfo(String str, String str2) {
        this._driverClassName = str;
        this._connectionUrl = str2;
    }

    public void setDriverInfo(Driver driver, String str) {
        this._driver = driver;
        this._connectionUrl = str;
    }

    public void setDatasource(DataSource dataSource) {
        this._datasource = dataSource;
    }

    public DataSource getDataSource() {
        return this._datasource;
    }

    public String getDriverClassName() {
        return this._driverClassName;
    }

    public String getConnectionUrl() {
        return this._connectionUrl;
    }

    public void setDatasourceName(String str) {
        this._jndiName = str;
    }

    public String getDatasourceName() {
        return this._jndiName;
    }

    public void setBlobType(String str) {
        this._blobType = str;
    }

    public String getBlobType() {
        return this._blobType;
    }

    public String getLongType() {
        return this._longType;
    }

    public void setLongType(String str) {
        this._longType = str;
    }

    public void setScavengeInterval(long j) {
        if (j <= 0) {
            j = 60;
        }
        long j2 = this._scavengeIntervalMs;
        j *= 1000;
        this._scavengeIntervalMs = j;
        long j3 = this._scavengeIntervalMs / 10;
        if (System.currentTimeMillis() % 2 == 0) {
            this._scavengeIntervalMs += j3;
        }
        if (LOG.isDebugEnabled()) {
            Logger logger = LOG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Scavenging every ");
            stringBuilder.append(this._scavengeIntervalMs);
            stringBuilder.append(" ms");
            logger.debug(stringBuilder.toString(), new Object[0]);
        }
        if (this._timer == null) {
            return;
        }
        if (j != j2 || this._task == null) {
            synchronized (this) {
                if (this._task != null) {
                    this._task.cancel();
                }
                this._task = new TimerTask() {
                    public void run() {
                        JDBCSessionIdManager.this.scavenge();
                    }
                };
                this._timer.schedule(this._task, this._scavengeIntervalMs, this._scavengeIntervalMs);
            }
        }
    }

    public long getScavengeInterval() {
        return this._scavengeIntervalMs / 1000;
    }

    public void addSession(HttpSession httpSession) {
        if (httpSession != null) {
            synchronized (this._sessionIds) {
                httpSession = ((Session) httpSession).getClusterId();
                try {
                    insert(httpSession);
                    this._sessionIds.add(httpSession);
                } catch (Throwable e) {
                    Logger logger = LOG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Problem storing session id=");
                    stringBuilder.append(httpSession);
                    logger.warn(stringBuilder.toString(), e);
                }
            }
        }
    }

    public void removeSession(HttpSession httpSession) {
        if (httpSession != null) {
            removeSession(((Session) httpSession).getClusterId());
        }
    }

    public void removeSession(String str) {
        if (str != null) {
            synchronized (this._sessionIds) {
                if (LOG.isDebugEnabled()) {
                    Logger logger = LOG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Removing session id=");
                    stringBuilder.append(str);
                    logger.debug(stringBuilder.toString(), new Object[0]);
                }
                try {
                    this._sessionIds.remove(str);
                    delete(str);
                } catch (Throwable e) {
                    Logger logger2 = LOG;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Problem removing session id=");
                    stringBuilder2.append(str);
                    logger2.warn(stringBuilder2.toString(), e);
                }
            }
        }
    }

    public String getClusterId(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return lastIndexOf > 0 ? str.substring(0, lastIndexOf) : str;
    }

    public String getNodeId(String str, HttpServletRequest httpServletRequest) {
        if (this._workerName == null) {
            return str;
        }
        httpServletRequest = new StringBuilder();
        httpServletRequest.append(str);
        httpServletRequest.append('.');
        httpServletRequest.append(this._workerName);
        return httpServletRequest.toString();
    }

    public boolean idInUse(String str) {
        if (str == null) {
            return false;
        }
        str = getClusterId(str);
        synchronized (this._sessionIds) {
            boolean contains = this._sessionIds.contains(str);
        }
        if (contains) {
            return true;
        }
        try {
            str = exists(str);
            return str;
        } catch (Throwable e) {
            Logger logger = LOG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Problem checking inUse for id=");
            stringBuilder.append(str);
            logger.warn(stringBuilder.toString(), e);
            return false;
        }
    }

    public void invalidateAll(String str) {
        removeSession(str);
        synchronized (this._sessionIds) {
            Handler[] childHandlersByClass = this._server.getChildHandlersByClass(ContextHandler.class);
            int i = 0;
            while (childHandlersByClass != null && i < childHandlersByClass.length) {
                SessionHandler sessionHandler = (SessionHandler) ((ContextHandler) childHandlersByClass[i]).getChildHandlerByClass(SessionHandler.class);
                if (sessionHandler != null) {
                    SessionManager sessionManager = sessionHandler.getSessionManager();
                    if (sessionManager != null && (sessionManager instanceof JDBCSessionManager)) {
                        ((JDBCSessionManager) sessionManager).invalidateSession(str);
                    }
                }
                i++;
            }
        }
    }

    public void doStart() throws Exception {
        initializeDatabase();
        prepareTables();
        cleanExpiredSessions();
        super.doStart();
        if (LOG.isDebugEnabled()) {
            Logger logger = LOG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Scavenging interval = ");
            stringBuilder.append(getScavengeInterval());
            stringBuilder.append(" sec");
            logger.debug(stringBuilder.toString(), new Object[0]);
        }
        this._timer = new Timer("JDBCSessionScavenger", true);
        setScavengeInterval(getScavengeInterval());
    }

    public void doStop() throws Exception {
        synchronized (this) {
            if (this._task != null) {
                this._task.cancel();
            }
            if (this._timer != null) {
                this._timer.cancel();
            }
            this._timer = null;
        }
        this._sessionIds.clear();
        super.doStop();
    }

    protected Connection getConnection() throws SQLException {
        DataSource dataSource = this._datasource;
        if (dataSource != null) {
            return dataSource.getConnection();
        }
        return DriverManager.getConnection(this._connectionUrl);
    }

    private void prepareTables() throws SQLException {
        Connection connection;
        Throwable th;
        String str = ", ";
        String str2 = "idx_";
        String str3 = "update ";
        String str4 = " = ?";
        StringBuilder stringBuilder = new StringBuilder();
        String str5 = "create table ";
        stringBuilder.append(str5);
        stringBuilder.append(this._sessionIdTable);
        stringBuilder.append(" (id varchar(120), primary key(id))");
        this._createSessionIdTable = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        String str6 = "select * from ";
        stringBuilder.append(str6);
        stringBuilder.append(this._sessionTable);
        stringBuilder.append(" where expiryTime >= ? and expiryTime <= ?");
        this._selectBoundedExpiredSessions = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(str6);
        stringBuilder.append(this._sessionTable);
        String str7 = " where expiryTime >0 and expiryTime <= ?";
        stringBuilder.append(str7);
        this._selectExpiredSessions = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        String str8 = "delete from ";
        stringBuilder.append(str8);
        stringBuilder.append(this._sessionTable);
        stringBuilder.append(str7);
        this._deleteOldExpiredSessions = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        str7 = "insert into ";
        stringBuilder.append(str7);
        stringBuilder.append(this._sessionIdTable);
        stringBuilder.append(" (id)  values (?)");
        this._insertId = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(str8);
        stringBuilder.append(this._sessionIdTable);
        String str9 = " where id = ?";
        stringBuilder.append(str9);
        this._deleteId = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(str6);
        stringBuilder.append(this._sessionIdTable);
        stringBuilder.append(str9);
        this._queryId = stringBuilder.toString();
        try {
            connection = getConnection();
            try {
                connection.setAutoCommit(true);
                DatabaseMetaData metaData = connection.getMetaData();
                r1._dbAdaptor = new DatabaseAdaptor(metaData);
                r1._sessionTableRowId = r1._dbAdaptor.getRowIdColumnName();
                if (!metaData.getTables(null, null, r1._dbAdaptor.convertIdentifier(r1._sessionIdTable), null).next()) {
                    connection.createStatement().executeUpdate(r1._createSessionIdTable);
                }
                String convertIdentifier = r1._dbAdaptor.convertIdentifier(r1._sessionTable);
                String str10 = " (";
                if (!metaData.getTables(null, null, convertIdentifier, null).next()) {
                    String blobType = r1._dbAdaptor.getBlobType();
                    String longType = r1._dbAdaptor.getLongType();
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str5);
                    stringBuilder2.append(r1._sessionTable);
                    stringBuilder2.append(str10);
                    stringBuilder2.append(r1._sessionTableRowId);
                    stringBuilder2.append(" varchar(120), sessionId varchar(120), ");
                    stringBuilder2.append(" contextPath varchar(60), virtualHost varchar(60), lastNode varchar(60), accessTime ");
                    stringBuilder2.append(longType);
                    stringBuilder2.append(str);
                    stringBuilder2.append(" lastAccessTime ");
                    stringBuilder2.append(longType);
                    stringBuilder2.append(", createTime ");
                    stringBuilder2.append(longType);
                    stringBuilder2.append(", cookieTime ");
                    stringBuilder2.append(longType);
                    stringBuilder2.append(str);
                    stringBuilder2.append(" lastSavedTime ");
                    stringBuilder2.append(longType);
                    stringBuilder2.append(", expiryTime ");
                    stringBuilder2.append(longType);
                    stringBuilder2.append(", map ");
                    stringBuilder2.append(blobType);
                    stringBuilder2.append(", primary key(");
                    stringBuilder2.append(r1._sessionTableRowId);
                    stringBuilder2.append("))");
                    r1._createSessionTable = stringBuilder2.toString();
                    connection.createStatement().executeUpdate(r1._createSessionTable);
                }
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str2);
                stringBuilder3.append(r1._sessionTable);
                stringBuilder3.append("_expiry");
                str = stringBuilder3.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(r1._sessionTable);
                stringBuilder.append("_session");
                str2 = stringBuilder.toString();
                str5 = str10;
                ResultSet indexInfo = metaData.getIndexInfo(null, null, convertIdentifier, false, false);
                Object obj = null;
                Object obj2 = null;
                while (indexInfo.next()) {
                    String string = indexInfo.getString("INDEX_NAME");
                    if (str.equalsIgnoreCase(string)) {
                        obj = 1;
                    } else if (str2.equalsIgnoreCase(string)) {
                        obj2 = 1;
                    }
                }
                if (obj == null || obj2 == null) {
                    Statement createStatement = connection.createStatement();
                    str9 = "create index ";
                    if (obj == null) {
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append(str9);
                        stringBuilder4.append(str);
                        stringBuilder4.append(" on ");
                        stringBuilder4.append(r1._sessionTable);
                        stringBuilder4.append(" (expiryTime)");
                        createStatement.executeUpdate(stringBuilder4.toString());
                    }
                    if (obj2 == null) {
                        stringBuilder3 = new StringBuilder();
                        stringBuilder3.append(str9);
                        stringBuilder3.append(str2);
                        stringBuilder3.append(" on ");
                        stringBuilder3.append(r1._sessionTable);
                        stringBuilder3.append(" (sessionId, contextPath)");
                        createStatement.executeUpdate(stringBuilder3.toString());
                    }
                }
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str7);
                stringBuilder3.append(r1._sessionTable);
                stringBuilder3.append(str5);
                stringBuilder3.append(r1._sessionTableRowId);
                stringBuilder3.append(", sessionId, contextPath, virtualHost, lastNode, accessTime, lastAccessTime, createTime, cookieTime, lastSavedTime, expiryTime, map) ");
                stringBuilder3.append(" values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                r1._insertSession = stringBuilder3.toString();
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str8);
                stringBuilder3.append(r1._sessionTable);
                stringBuilder3.append(" where ");
                stringBuilder3.append(r1._sessionTableRowId);
                stringBuilder3.append(str4);
                r1._deleteSession = stringBuilder3.toString();
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str3);
                stringBuilder3.append(r1._sessionTable);
                stringBuilder3.append(" set lastNode = ?, accessTime = ?, lastAccessTime = ?, lastSavedTime = ?, expiryTime = ?, map = ? where ");
                stringBuilder3.append(r1._sessionTableRowId);
                stringBuilder3.append(str4);
                r1._updateSession = stringBuilder3.toString();
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str3);
                stringBuilder3.append(r1._sessionTable);
                stringBuilder3.append(" set lastNode = ? where ");
                stringBuilder3.append(r1._sessionTableRowId);
                stringBuilder3.append(str4);
                r1._updateSessionNode = stringBuilder3.toString();
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str3);
                stringBuilder3.append(r1._sessionTable);
                stringBuilder3.append(" set lastNode = ?, accessTime = ?, lastAccessTime = ?, lastSavedTime = ?, expiryTime = ? where ");
                stringBuilder3.append(r1._sessionTableRowId);
                stringBuilder3.append(str4);
                r1._updateSessionAccessTime = stringBuilder3.toString();
                if (connection != null) {
                    connection.close();
                }
            } catch (Throwable th2) {
                th = th2;
                if (connection != null) {
                    connection.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            connection = null;
            if (connection != null) {
                connection.close();
            }
            throw th;
        }
    }

    private void insert(String str) throws SQLException {
        Connection connection;
        try {
            connection = getConnection();
            try {
                connection.setAutoCommit(true);
                PreparedStatement prepareStatement = connection.prepareStatement(this._queryId);
                prepareStatement.setString(1, str);
                if (!prepareStatement.executeQuery().next()) {
                    prepareStatement = connection.prepareStatement(this._insertId);
                    prepareStatement.setString(1, str);
                    prepareStatement.executeUpdate();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (Throwable th) {
                str = th;
                if (connection != null) {
                    connection.close();
                }
                throw str;
            }
        } catch (Throwable th2) {
            str = th2;
            connection = null;
            if (connection != null) {
                connection.close();
            }
            throw str;
        }
    }

    private void delete(String str) throws SQLException {
        Connection connection;
        try {
            connection = getConnection();
            try {
                connection.setAutoCommit(true);
                PreparedStatement prepareStatement = connection.prepareStatement(this._deleteId);
                prepareStatement.setString(1, str);
                prepareStatement.executeUpdate();
                if (connection != null) {
                    connection.close();
                }
            } catch (Throwable th) {
                str = th;
                if (connection != null) {
                    connection.close();
                }
                throw str;
            }
        } catch (Throwable th2) {
            str = th2;
            connection = null;
            if (connection != null) {
                connection.close();
            }
            throw str;
        }
    }

    private boolean exists(String str) throws SQLException {
        Connection connection;
        try {
            connection = getConnection();
            try {
                connection.setAutoCommit(true);
                PreparedStatement prepareStatement = connection.prepareStatement(this._queryId);
                prepareStatement.setString(1, str);
                str = prepareStatement.executeQuery().next();
                if (connection != null) {
                    connection.close();
                }
                return str;
            } catch (Throwable th) {
                str = th;
                if (connection != null) {
                    connection.close();
                }
                throw str;
            }
        } catch (Throwable th2) {
            str = th2;
            connection = null;
            if (connection != null) {
                connection.close();
            }
            throw str;
        }
    }

    private void scavenge() {
        String str = "Scavenge sweep ended at ";
        List arrayList = new ArrayList();
        Connection connection = null;
        Logger logger;
        StringBuilder stringBuilder;
        Logger logger2;
        StringBuilder stringBuilder2;
        try {
            if (LOG.isDebugEnabled()) {
                logger = LOG;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Scavenge sweep started at ");
                stringBuilder.append(System.currentTimeMillis());
                logger.debug(stringBuilder.toString(), new Object[0]);
            }
            if (this._lastScavengeTime > 0) {
                connection = getConnection();
                connection.setAutoCommit(true);
                PreparedStatement prepareStatement = connection.prepareStatement(this._selectBoundedExpiredSessions);
                long j = this._lastScavengeTime - this._scavengeIntervalMs;
                long j2 = this._lastScavengeTime;
                if (LOG.isDebugEnabled()) {
                    Logger logger3 = LOG;
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(" Searching for sessions expired between ");
                    stringBuilder3.append(j);
                    stringBuilder3.append(" and ");
                    stringBuilder3.append(j2);
                    logger3.debug(stringBuilder3.toString(), new Object[0]);
                }
                prepareStatement.setLong(1, j);
                prepareStatement.setLong(2, j2);
                ResultSet executeQuery = prepareStatement.executeQuery();
                while (executeQuery.next()) {
                    String string = executeQuery.getString("sessionId");
                    arrayList.add(string);
                    if (LOG.isDebugEnabled()) {
                        Logger logger4 = LOG;
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append(" Found expired sessionId=");
                        stringBuilder4.append(string);
                        logger4.debug(stringBuilder4.toString(), new Object[0]);
                    }
                }
                Handler[] childHandlersByClass = this._server.getChildHandlersByClass(ContextHandler.class);
                int i = 0;
                while (childHandlersByClass != null && i < childHandlersByClass.length) {
                    SessionHandler sessionHandler = (SessionHandler) ((ContextHandler) childHandlersByClass[i]).getChildHandlerByClass(SessionHandler.class);
                    if (sessionHandler != null) {
                        SessionManager sessionManager = sessionHandler.getSessionManager();
                        if (sessionManager != null && (sessionManager instanceof JDBCSessionManager)) {
                            ((JDBCSessionManager) sessionManager).expire(arrayList);
                        }
                    }
                    i++;
                }
                j = this._lastScavengeTime;
                long j3 = this._scavengeIntervalMs;
                Long.signum(j3);
                j -= j3 * 2;
                if (j > 0) {
                    if (LOG.isDebugEnabled()) {
                        logger2 = LOG;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Deleting old expired sessions expired before ");
                        stringBuilder.append(j);
                        logger2.debug(stringBuilder.toString(), new Object[0]);
                    }
                    PreparedStatement prepareStatement2 = connection.prepareStatement(this._deleteOldExpiredSessions);
                    prepareStatement2.setLong(1, j);
                    int executeUpdate = prepareStatement2.executeUpdate();
                    if (LOG.isDebugEnabled()) {
                        logger = LOG;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Deleted ");
                        stringBuilder.append(executeUpdate);
                        stringBuilder.append(" rows of old sessions expired before ");
                        stringBuilder.append(j);
                        logger.debug(stringBuilder.toString(), new Object[0]);
                    }
                }
            }
            this._lastScavengeTime = System.currentTimeMillis();
            if (LOG.isDebugEnabled()) {
                logger2 = LOG;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str);
                stringBuilder2.append(this._lastScavengeTime);
                logger2.debug(stringBuilder2.toString(), new Object[0]);
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (Throwable e) {
                    LOG.warn(e);
                }
            }
        } catch (Throwable e2) {
            if (isRunning()) {
                LOG.warn("Problem selecting expired sessions", e2);
            } else {
                LOG.ignore(e2);
            }
            this._lastScavengeTime = System.currentTimeMillis();
            if (LOG.isDebugEnabled()) {
                logger2 = LOG;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str);
                stringBuilder2.append(this._lastScavengeTime);
                logger2.debug(stringBuilder2.toString(), new Object[0]);
            }
            if (connection != null) {
                connection.close();
            }
        } catch (Throwable th) {
            this._lastScavengeTime = System.currentTimeMillis();
            if (LOG.isDebugEnabled()) {
                logger = LOG;
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(this._lastScavengeTime);
                logger.debug(stringBuilder.toString(), new Object[0]);
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (Throwable e3) {
                    LOG.warn(e3);
                }
            }
        }
    }

    private void cleanExpiredSessions() throws Exception {
        Collection arrayList = new ArrayList();
        Connection connection = null;
        try {
            connection = getConnection();
            connection.setTransactionIsolation(8);
            connection.setAutoCommit(false);
            PreparedStatement prepareStatement = connection.prepareStatement(this._selectExpiredSessions);
            long currentTimeMillis = System.currentTimeMillis();
            if (LOG.isDebugEnabled()) {
                LOG.debug("Searching for sessions expired before {}", new Object[]{Long.valueOf(currentTimeMillis)});
            }
            prepareStatement.setLong(1, currentTimeMillis);
            ResultSet executeQuery = prepareStatement.executeQuery();
            while (executeQuery.next()) {
                arrayList.add(executeQuery.getString("sessionId"));
                if (LOG.isDebugEnabled()) {
                    LOG.debug("Found expired sessionId={}", new Object[]{r4});
                }
            }
            if (!arrayList.isEmpty()) {
                Statement createStatement = connection.createStatement();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("delete from ");
                stringBuilder.append(this._sessionTable);
                stringBuilder.append(" where sessionId in ");
                createStatement.executeUpdate(createCleanExpiredSessionsSql(stringBuilder.toString(), arrayList));
                createStatement = connection.createStatement();
                stringBuilder = new StringBuilder();
                stringBuilder.append("delete from ");
                stringBuilder.append(this._sessionIdTable);
                stringBuilder.append(" where id in ");
                createStatement.executeUpdate(createCleanExpiredSessionsSql(stringBuilder.toString(), arrayList));
            }
            connection.commit();
            synchronized (this._sessionIds) {
                this._sessionIds.removeAll(arrayList);
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (Throwable e) {
                    LOG.warn(e);
                }
            }
        } catch (Exception e2) {
            if (connection != null) {
                try {
                    connection.rollback();
                } catch (Throwable th) {
                    if (connection != null) {
                        try {
                            connection.close();
                        } catch (Throwable e3) {
                            LOG.warn(e3);
                        }
                    }
                }
            }
            throw e2;
        }
    }

    private String createCleanExpiredSessionsSql(String str, Collection<String> collection) throws Exception {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append("(");
        str = collection.iterator();
        while (str.hasNext() != null) {
            collection = new StringBuilder();
            String str2 = "'";
            collection.append(str2);
            collection.append((String) str.next());
            collection.append(str2);
            stringBuffer.append(collection.toString());
            if (str.hasNext() != null) {
                stringBuffer.append(",");
            }
        }
        stringBuffer.append(")");
        if (LOG.isDebugEnabled() != null) {
            LOG.debug("Cleaning expired sessions with: {}", new Object[]{stringBuffer});
        }
        return stringBuffer.toString();
    }

    private void initializeDatabase() throws Exception {
        if (this._datasource == null) {
            if (this._jndiName != null) {
                this._datasource = (DataSource) new InitialContext().lookup(this._jndiName);
            } else {
                Driver driver = this._driver;
                if (driver == null || this._connectionUrl == null) {
                    String str = this._driverClassName;
                    if (str == null || this._connectionUrl == null) {
                        throw new IllegalStateException("No database configured for sessions");
                    }
                    Class.forName(str);
                } else {
                    DriverManager.registerDriver(driver);
                }
            }
        }
    }
}
