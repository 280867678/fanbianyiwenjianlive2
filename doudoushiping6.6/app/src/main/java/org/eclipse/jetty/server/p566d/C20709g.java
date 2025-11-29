package org.eclipse.jetty.server.p566d;

import com.xiaomi.mipush.sdk.C16737c;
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
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import javax.naming.InitialContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.sql.DataSource;
import org.eclipse.jetty.server.AbstractC20666aa;
import org.eclipse.jetty.server.AbstractC20789k;
import org.eclipse.jetty.server.C20810w;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.server.p566d.C20712h;
import org.eclipse.jetty.util.p574c.AbstractC20904e;

/* renamed from: org.eclipse.jetty.server.d.g */
/* loaded from: classes.dex */
public class C20709g extends AbstractC20698b {

    /* renamed from: e */
    static final AbstractC20904e f64391e = C20716i.f64448a;

    /* renamed from: A */
    protected String f64392A;

    /* renamed from: B */
    protected String f64393B;

    /* renamed from: C */
    protected String f64394C;

    /* renamed from: D */
    protected String f64395D;

    /* renamed from: E */
    protected String f64396E;

    /* renamed from: F */
    protected String f64397F;

    /* renamed from: G */
    protected String f64398G;

    /* renamed from: H */
    protected C20711a f64399H;

    /* renamed from: I */
    private String f64400I;

    /* renamed from: g */
    protected C20810w f64402g;

    /* renamed from: h */
    protected Driver f64403h;

    /* renamed from: i */
    protected String f64404i;

    /* renamed from: j */
    protected String f64405j;

    /* renamed from: k */
    protected DataSource f64406k;

    /* renamed from: l */
    protected String f64407l;

    /* renamed from: p */
    protected Timer f64411p;

    /* renamed from: q */
    protected TimerTask f64412q;

    /* renamed from: r */
    protected long f64413r;

    /* renamed from: t */
    protected String f64415t;

    /* renamed from: u */
    protected String f64416u;

    /* renamed from: v */
    protected String f64417v;

    /* renamed from: w */
    protected String f64418w;

    /* renamed from: x */
    protected String f64419x;

    /* renamed from: y */
    protected String f64420y;

    /* renamed from: z */
    protected String f64421z;

    /* renamed from: f */
    protected final HashSet<String> f64401f = new HashSet<>();

    /* renamed from: m */
    protected String f64408m = "JettySessionIds";

    /* renamed from: n */
    protected String f64409n = "JettySessions";

    /* renamed from: o */
    protected String f64410o = "rowId";

    /* renamed from: s */
    protected long f64414s = 600000;

    /* renamed from: org.eclipse.jetty.server.d.g$a */
    /* loaded from: classes.dex */
    public class C20711a {

        /* renamed from: a */
        String f64423a;

        /* renamed from: b */
        boolean f64424b;

        /* renamed from: c */
        boolean f64425c;

        public C20711a(DatabaseMetaData databaseMetaData) throws SQLException {
            this.f64423a = databaseMetaData.getDatabaseProductName().toLowerCase(Locale.ENGLISH);
            C20709g.f64391e.mo3394c("Using database {}", this.f64423a);
            this.f64424b = databaseMetaData.storesLowerCaseIdentifiers();
            this.f64425c = databaseMetaData.storesUpperCaseIdentifiers();
        }

        /* renamed from: a */
        public String m4759a(String str) {
            if (this.f64424b) {
                return str.toLowerCase(Locale.ENGLISH);
            }
            return this.f64425c ? str.toUpperCase(Locale.ENGLISH) : str;
        }

        /* renamed from: a */
        public String m4760a() {
            return this.f64423a;
        }

        /* renamed from: b */
        public String m4756b() {
            if (C20709g.this.f64415t != null) {
                return C20709g.this.f64415t;
            }
            return this.f64423a.startsWith("postgres") ? "bytea" : "blob";
        }

        /* renamed from: c */
        public String m4755c() {
            if (C20709g.this.f64416u != null) {
                return C20709g.this.f64416u;
            }
            return this.f64423a.startsWith("oracle") ? "number(20)" : "bigint";
        }

        /* renamed from: a */
        public InputStream m4757a(ResultSet resultSet, String str) throws SQLException {
            if (this.f64423a.startsWith("postgres")) {
                return new ByteArrayInputStream(resultSet.getBytes(str));
            }
            return resultSet.getBlob(str).getBinaryStream();
        }

        /* renamed from: d */
        public String m4754d() {
            String str = this.f64423a;
            return (str == null || !str.startsWith("oracle")) ? "rowId" : "srowId";
        }

        /* renamed from: e */
        public boolean m4753e() {
            return this.f64423a.startsWith("oracle");
        }

        /* renamed from: a */
        public PreparedStatement m4758a(Connection connection, String str, String str2, String str3) throws SQLException {
            if ((str2 == null || "".equals(str2)) && m4753e()) {
                PreparedStatement prepareStatement = connection.prepareStatement("select * from " + C20709g.this.f64409n + " where sessionId = ? and contextPath is null and virtualHost = ?");
                prepareStatement.setString(1, str);
                prepareStatement.setString(2, str3);
                return prepareStatement;
            }
            PreparedStatement prepareStatement2 = connection.prepareStatement("select * from " + C20709g.this.f64409n + " where sessionId = ? and contextPath = ? and virtualHost = ?");
            prepareStatement2.setString(1, str);
            prepareStatement2.setString(2, str2);
            prepareStatement2.setString(3, str3);
            return prepareStatement2;
        }
    }

    public C20709g(C20810w wVar) {
        this.f64402g = wVar;
    }

    public C20709g(C20810w wVar, Random random) {
        super(random);
        this.f64402g = wVar;
    }

    /* renamed from: a */
    public void m4785a(String str, String str2) {
        this.f64404i = str;
        this.f64405j = str2;
    }

    /* renamed from: a */
    public void m4783a(Driver driver, String str) {
        this.f64403h = driver;
        this.f64405j = str;
    }

    /* renamed from: a */
    public void m4782a(DataSource dataSource) {
        this.f64406k = dataSource;
    }

    /* renamed from: e */
    public DataSource m4779e() {
        return this.f64406k;
    }

    /* renamed from: f */
    public String m4777f() {
        return this.f64404i;
    }

    /* renamed from: g */
    public String m4775g() {
        return this.f64405j;
    }

    /* renamed from: e */
    public void m4778e(String str) {
        this.f64407l = str;
    }

    /* renamed from: h */
    public String m4773h() {
        return this.f64407l;
    }

    /* renamed from: f */
    public void m4776f(String str) {
        this.f64415t = str;
    }

    /* renamed from: i */
    public String m4771i() {
        return this.f64415t;
    }

    /* renamed from: j */
    public String m4769j() {
        return this.f64416u;
    }

    /* renamed from: g */
    public void m4774g(String str) {
        this.f64416u = str;
    }

    /* renamed from: b */
    public void m4780b(long j) {
        if (j <= 0) {
            j = 60;
        }
        long j2 = this.f64414s;
        long j3 = j * 1000;
        this.f64414s = j3;
        long j4 = this.f64414s / 10;
        if (System.currentTimeMillis() % 2 == 0) {
            this.f64414s += j4;
        }
        if (f64391e.mo3403b()) {
            f64391e.mo3394c("Scavenging every " + this.f64414s + " ms", new Object[0]);
        }
        if (this.f64411p == null) {
            return;
        }
        if (j3 != j2 || this.f64412q == null) {
            synchronized (this) {
                if (this.f64412q != null) {
                    this.f64412q.cancel();
                }
                this.f64412q = new TimerTask() { // from class: org.eclipse.jetty.server.d.g.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        C20709g.this.m4763n();
                    }
                };
                this.f64411p.schedule(this.f64412q, this.f64414s, this.f64414s);
            }
        }
    }

    /* renamed from: k */
    public long m4767k() {
        return this.f64414s / 1000;
    }

    @Override // org.eclipse.jetty.server.AbstractC20814z
    /* renamed from: a */
    public void mo3939a(HttpSession httpSession) {
        if (httpSession != null) {
            synchronized (this.f64401f) {
                String r = ((C20712h.C20715b) httpSession).m4906r();
                try {
                    m4770i(r);
                    this.f64401f.add(r);
                } catch (Exception e) {
                    AbstractC20904e eVar = f64391e;
                    eVar.mo3415a("Problem storing session id=" + r, e);
                }
            }
        }
    }

    @Override // org.eclipse.jetty.server.AbstractC20814z
    /* renamed from: b */
    public void mo3937b(HttpSession httpSession) {
        if (httpSession != null) {
            m4772h(((C20712h.C20715b) httpSession).m4906r());
        }
    }

    /* renamed from: h */
    public void m4772h(String str) {
        if (str != null) {
            synchronized (this.f64401f) {
                if (f64391e.mo3403b()) {
                    AbstractC20904e eVar = f64391e;
                    eVar.mo3394c("Removing session id=" + str, new Object[0]);
                }
                try {
                    this.f64401f.remove(str);
                    m4768j(str);
                } catch (Exception e) {
                    AbstractC20904e eVar2 = f64391e;
                    eVar2.mo3415a("Problem removing session id=" + str, e);
                }
            }
        }
    }

    @Override // org.eclipse.jetty.server.AbstractC20814z
    /* renamed from: c */
    public String mo3936c(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return lastIndexOf > 0 ? str.substring(0, lastIndexOf) : str;
    }

    @Override // org.eclipse.jetty.server.AbstractC20814z
    /* renamed from: a */
    public String mo3941a(String str, HttpServletRequest httpServletRequest) {
        if (this.f64335c == null) {
            return str;
        }
        return str + '.' + this.f64335c;
    }

    @Override // org.eclipse.jetty.server.AbstractC20814z
    /* renamed from: a */
    public boolean mo3942a(String str) {
        boolean contains;
        if (str == null) {
            return false;
        }
        String c = mo3936c(str);
        synchronized (this.f64401f) {
            contains = this.f64401f.contains(c);
        }
        if (contains) {
            return true;
        }
        try {
            return m4766k(c);
        } catch (Exception e) {
            AbstractC20904e eVar = f64391e;
            eVar.mo3415a("Problem checking inUse for id=" + c, e);
            return false;
        }
    }

    @Override // org.eclipse.jetty.server.AbstractC20814z
    /* renamed from: b */
    public void mo3938b(String str) {
        AbstractC20666aa a;
        m4772h(str);
        synchronized (this.f64401f) {
            AbstractC20789k[] a2 = this.f64402g.mo4258a(C20751d.class);
            for (int i = 0; a2 != null && i < a2.length; i++) {
                C20716i iVar = (C20716i) ((C20751d) a2[i]).mo4257b((Class<AbstractC20789k>) C20716i.class);
                if (!(iVar == null || (a = iVar.m4701a()) == null || !(a instanceof C20712h))) {
                    ((C20712h) a).m4728g(str);
                }
            }
        }
    }

    @Override // org.eclipse.jetty.server.p566d.AbstractC20698b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        m4761p();
        m4764m();
        m4762o();
        super.doStart();
        if (f64391e.mo3403b()) {
            AbstractC20904e eVar = f64391e;
            eVar.mo3394c("Scavenging interval = " + m4767k() + " sec", new Object[0]);
        }
        this.f64411p = new Timer("JDBCSessionScavenger", true);
        m4780b(m4767k());
    }

    @Override // org.eclipse.jetty.server.p566d.AbstractC20698b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        synchronized (this) {
            if (this.f64412q != null) {
                this.f64412q.cancel();
            }
            if (this.f64411p != null) {
                this.f64411p.cancel();
            }
            this.f64411p = null;
        }
        this.f64401f.clear();
        super.doStop();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public Connection m4765l() throws SQLException {
        DataSource dataSource = this.f64406k;
        if (dataSource != null) {
            return dataSource.getConnection();
        }
        return DriverManager.getConnection(this.f64405j);
    }

    /* renamed from: m */
    private void m4764m() throws SQLException {
        Connection connection;
        Throwable th;
        this.f64417v = "create table " + this.f64408m + " (id varchar(120), primary key(id))";
        this.f64419x = "select * from " + this.f64409n + " where expiryTime >= ? and expiryTime <= ?";
        this.f64400I = "select * from " + this.f64409n + " where expiryTime >0 and expiryTime <= ?";
        this.f64420y = "delete from " + this.f64409n + " where expiryTime >0 and expiryTime <= ?";
        this.f64421z = "insert into " + this.f64408m + " (id)  values (?)";
        this.f64392A = "delete from " + this.f64408m + " where id = ?";
        this.f64393B = "select * from " + this.f64408m + " where id = ?";
        try {
            connection = m4765l();
            try {
                connection.setAutoCommit(true);
                DatabaseMetaData metaData = connection.getMetaData();
                this.f64399H = new C20711a(metaData);
                this.f64410o = this.f64399H.m4754d();
                if (!metaData.getTables(null, null, this.f64399H.m4759a(this.f64408m), null).next()) {
                    connection.createStatement().executeUpdate(this.f64417v);
                }
                String a = this.f64399H.m4759a(this.f64409n);
                if (!metaData.getTables(null, null, a, null).next()) {
                    String b = this.f64399H.m4756b();
                    String c = this.f64399H.m4755c();
                    this.f64418w = "create table " + this.f64409n + " (" + this.f64410o + " varchar(120), sessionId varchar(120),  contextPath varchar(60), virtualHost varchar(60), lastNode varchar(60), accessTime " + c + ",  lastAccessTime " + c + ", createTime " + c + ", cookieTime " + c + ",  lastSavedTime " + c + ", expiryTime " + c + ", map " + b + ", primary key(" + this.f64410o + "))";
                    connection.createStatement().executeUpdate(this.f64418w);
                }
                String str = "idx_" + this.f64409n + "_expiry";
                String str2 = "idx_" + this.f64409n + "_session";
                ResultSet indexInfo = metaData.getIndexInfo(null, null, a, false, false);
                boolean z = false;
                boolean z2 = false;
                while (indexInfo.next()) {
                    String string = indexInfo.getString("INDEX_NAME");
                    if (str.equalsIgnoreCase(string)) {
                        z = true;
                    } else if (str2.equalsIgnoreCase(string)) {
                        z2 = true;
                    }
                }
                if (!z || !z2) {
                    Statement createStatement = connection.createStatement();
                    if (!z) {
                        createStatement.executeUpdate("create index " + str + " on " + this.f64409n + " (expiryTime)");
                    }
                    if (!z2) {
                        createStatement.executeUpdate("create index " + str2 + " on " + this.f64409n + " (sessionId, contextPath)");
                    }
                }
                this.f64394C = "insert into " + this.f64409n + " (" + this.f64410o + ", sessionId, contextPath, virtualHost, lastNode, accessTime, lastAccessTime, createTime, cookieTime, lastSavedTime, expiryTime, map)  values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                StringBuilder sb = new StringBuilder();
                sb.append("delete from ");
                sb.append(this.f64409n);
                sb.append(" where ");
                sb.append(this.f64410o);
                sb.append(" = ?");
                this.f64395D = sb.toString();
                this.f64396E = "update " + this.f64409n + " set lastNode = ?, accessTime = ?, lastAccessTime = ?, lastSavedTime = ?, expiryTime = ?, map = ? where " + this.f64410o + " = ?";
                this.f64397F = "update " + this.f64409n + " set lastNode = ? where " + this.f64410o + " = ?";
                this.f64398G = "update " + this.f64409n + " set lastNode = ?, accessTime = ?, lastAccessTime = ?, lastSavedTime = ?, expiryTime = ? where " + this.f64410o + " = ?";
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
        }
    }

    /* renamed from: i */
    private void m4770i(String str) throws SQLException {
        Throwable th;
        Connection connection;
        try {
            connection = m4765l();
            try {
                connection.setAutoCommit(true);
                PreparedStatement prepareStatement = connection.prepareStatement(this.f64393B);
                prepareStatement.setString(1, str);
                if (!prepareStatement.executeQuery().next()) {
                    PreparedStatement prepareStatement2 = connection.prepareStatement(this.f64421z);
                    prepareStatement2.setString(1, str);
                    prepareStatement2.executeUpdate();
                }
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
        }
    }

    /* renamed from: j */
    private void m4768j(String str) throws SQLException {
        Throwable th;
        Connection connection;
        try {
            connection = m4765l();
            try {
                connection.setAutoCommit(true);
                PreparedStatement prepareStatement = connection.prepareStatement(this.f64392A);
                prepareStatement.setString(1, str);
                prepareStatement.executeUpdate();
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
        }
    }

    /* renamed from: k */
    private boolean m4766k(String str) throws SQLException {
        Throwable th;
        Connection connection;
        try {
            connection = m4765l();
        } catch (Throwable th2) {
            th = th2;
            connection = null;
        }
        try {
            connection.setAutoCommit(true);
            PreparedStatement prepareStatement = connection.prepareStatement(this.f64393B);
            prepareStatement.setString(1, str);
            boolean next = prepareStatement.executeQuery().next();
            if (connection != null) {
                connection.close();
            }
            return next;
        } catch (Throwable th3) {
            th = th3;
            if (connection != null) {
                connection.close();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m4763n() {
        AbstractC20666aa a;
        ArrayList arrayList = new ArrayList();
        Connection connection = null;
        try {
            try {
                try {
                    if (f64391e.mo3403b()) {
                        AbstractC20904e eVar = f64391e;
                        eVar.mo3394c("Scavenge sweep started at " + System.currentTimeMillis(), new Object[0]);
                    }
                    if (this.f64413r > 0) {
                        connection = m4765l();
                        connection.setAutoCommit(true);
                        PreparedStatement prepareStatement = connection.prepareStatement(this.f64419x);
                        long j = this.f64413r - this.f64414s;
                        long j2 = this.f64413r;
                        if (f64391e.mo3403b()) {
                            AbstractC20904e eVar2 = f64391e;
                            eVar2.mo3394c(" Searching for sessions expired between " + j + " and " + j2, new Object[0]);
                        }
                        prepareStatement.setLong(1, j);
                        prepareStatement.setLong(2, j2);
                        ResultSet executeQuery = prepareStatement.executeQuery();
                        while (executeQuery.next()) {
                            String string = executeQuery.getString("sessionId");
                            arrayList.add(string);
                            if (f64391e.mo3403b()) {
                                AbstractC20904e eVar3 = f64391e;
                                eVar3.mo3394c(" Found expired sessionId=" + string, new Object[0]);
                            }
                        }
                        AbstractC20789k[] a2 = this.f64402g.mo4258a(C20751d.class);
                        for (int i = 0; a2 != null && i < a2.length; i++) {
                            C20716i iVar = (C20716i) ((C20751d) a2[i]).mo4257b((Class<AbstractC20789k>) C20716i.class);
                            if (!(iVar == null || (a = iVar.m4701a()) == null || !(a instanceof C20712h))) {
                                ((C20712h) a).m4745a(arrayList);
                            }
                        }
                        long j3 = this.f64413r;
                        long j4 = this.f64414s;
                        Long.signum(j4);
                        long j5 = j3 - (j4 * 2);
                        if (j5 > 0) {
                            if (f64391e.mo3403b()) {
                                AbstractC20904e eVar4 = f64391e;
                                eVar4.mo3394c("Deleting old expired sessions expired before " + j5, new Object[0]);
                            }
                            PreparedStatement prepareStatement2 = connection.prepareStatement(this.f64420y);
                            prepareStatement2.setLong(1, j5);
                            int executeUpdate = prepareStatement2.executeUpdate();
                            if (f64391e.mo3403b()) {
                                AbstractC20904e eVar5 = f64391e;
                                eVar5.mo3394c("Deleted " + executeUpdate + " rows of old sessions expired before " + j5, new Object[0]);
                            }
                        }
                    }
                    this.f64413r = System.currentTimeMillis();
                    if (f64391e.mo3403b()) {
                        AbstractC20904e eVar6 = f64391e;
                        eVar6.mo3394c("Scavenge sweep ended at " + this.f64413r, new Object[0]);
                    }
                    if (connection != null) {
                        connection.close();
                    }
                } catch (SQLException e) {
                    f64391e.mo3407a(e);
                }
            } catch (Exception e2) {
                if (isRunning()) {
                    f64391e.mo3415a("Problem selecting expired sessions", e2);
                } else {
                    f64391e.mo3390d(e2);
                }
                this.f64413r = System.currentTimeMillis();
                if (f64391e.mo3403b()) {
                    AbstractC20904e eVar7 = f64391e;
                    eVar7.mo3394c("Scavenge sweep ended at " + this.f64413r, new Object[0]);
                }
                if (connection != null) {
                    connection.close();
                }
            }
        } catch (Throwable th) {
            this.f64413r = System.currentTimeMillis();
            if (f64391e.mo3403b()) {
                AbstractC20904e eVar8 = f64391e;
                eVar8.mo3394c("Scavenge sweep ended at " + this.f64413r, new Object[0]);
            }
            if (0 != 0) {
                try {
                    connection.close();
                } catch (SQLException e3) {
                    f64391e.mo3407a(e3);
                }
            }
            throw th;
        }
    }

    /* renamed from: o */
    private void m4762o() throws Exception {
        ArrayList arrayList = new ArrayList();
        Connection connection = null;
        try {
            try {
                connection = m4765l();
                connection.setTransactionIsolation(8);
                connection.setAutoCommit(false);
                PreparedStatement prepareStatement = connection.prepareStatement(this.f64400I);
                long currentTimeMillis = System.currentTimeMillis();
                if (f64391e.mo3403b()) {
                    f64391e.mo3394c("Searching for sessions expired before {}", Long.valueOf(currentTimeMillis));
                }
                prepareStatement.setLong(1, currentTimeMillis);
                ResultSet executeQuery = prepareStatement.executeQuery();
                while (executeQuery.next()) {
                    String string = executeQuery.getString("sessionId");
                    arrayList.add(string);
                    if (f64391e.mo3403b()) {
                        f64391e.mo3394c("Found expired sessionId={}", string);
                    }
                }
                if (!arrayList.isEmpty()) {
                    Statement createStatement = connection.createStatement();
                    createStatement.executeUpdate(m4784a("delete from " + this.f64409n + " where sessionId in ", arrayList));
                    Statement createStatement2 = connection.createStatement();
                    createStatement2.executeUpdate(m4784a("delete from " + this.f64408m + " where id in ", arrayList));
                }
                connection.commit();
                synchronized (this.f64401f) {
                    this.f64401f.removeAll(arrayList);
                }
                if (connection != null) {
                    try {
                        connection.close();
                    } catch (SQLException e) {
                        f64391e.mo3407a(e);
                    }
                }
            } catch (Exception e2) {
                if (connection != null) {
                    connection.rollback();
                }
                throw e2;
            }
        } catch (Throwable th) {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e3) {
                    f64391e.mo3407a(e3);
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    private String m4784a(String str, Collection<String> collection) throws Exception {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append("(");
        Iterator<String> it2 = collection.iterator();
        while (it2.hasNext()) {
            stringBuffer.append("'" + it2.next() + "'");
            if (it2.hasNext()) {
                stringBuffer.append(C16737c.f52602r);
            }
        }
        stringBuffer.append(")");
        if (f64391e.mo3403b()) {
            f64391e.mo3394c("Cleaning expired sessions with: {}", stringBuffer);
        }
        return stringBuffer.toString();
    }

    /* renamed from: p */
    private void m4761p() throws Exception {
        if (this.f64406k == null) {
            if (this.f64407l != null) {
                this.f64406k = (DataSource) new InitialContext().lookup(this.f64407l);
                return;
            }
            Driver driver = this.f64403h;
            if (driver == null || this.f64405j == null) {
                String str = this.f64404i;
                if (str == null || this.f64405j == null) {
                    throw new IllegalStateException("No database configured for sessions");
                }
                Class.forName(str);
                return;
            }
            DriverManager.registerDriver(driver);
        }
    }
}
