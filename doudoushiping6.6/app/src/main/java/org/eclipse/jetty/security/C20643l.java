package org.eclipse.jetty.security;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Properties;
import org.eclipse.jetty.server.AbstractC20671ac;
import org.eclipse.jetty.util.C20958m;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p576e.AbstractC20925e;
import org.eclipse.jetty.util.security.Credential;

/* renamed from: org.eclipse.jetty.security.l */
/* loaded from: classes.dex */
public class C20643l extends MappedLoginService {

    /* renamed from: d */
    private static final AbstractC20904e f64105d = C20902d.m3444a(C20643l.class);

    /* renamed from: e */
    private String f64106e;

    /* renamed from: f */
    private String f64107f;

    /* renamed from: g */
    private String f64108g;

    /* renamed from: h */
    private String f64109h;

    /* renamed from: i */
    private String f64110i;

    /* renamed from: j */
    private String f64111j;

    /* renamed from: k */
    private String f64112k;

    /* renamed from: l */
    private String f64113l;

    /* renamed from: m */
    private int f64114m;

    /* renamed from: n */
    private long f64115n;

    /* renamed from: o */
    private Connection f64116o;

    /* renamed from: p */
    private String f64117p;

    /* renamed from: q */
    private String f64118q;

    @Override // org.eclipse.jetty.security.MappedLoginService
    /* renamed from: d */
    protected void mo5234d() {
    }

    public C20643l() throws IOException {
    }

    public C20643l(String str) throws IOException {
        m5347e(str);
    }

    public C20643l(String str, String str2) throws IOException {
        m5347e(str);
        m5238a(str2);
    }

    public C20643l(String str, AbstractC20642k kVar, String str2) throws IOException {
        m5347e(str);
        mo5173a(kVar);
        m5238a(str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.security.MappedLoginService, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        String str;
        String str2;
        Properties properties = new Properties();
        properties.load(AbstractC20925e.m3345c(this.f64106e).mo3322f());
        this.f64107f = properties.getProperty("jdbcdriver");
        this.f64108g = properties.getProperty("url");
        this.f64109h = properties.getProperty("username");
        this.f64110i = properties.getProperty("password");
        String property = properties.getProperty("usertable");
        this.f64111j = properties.getProperty("usertablekey");
        String property2 = properties.getProperty("usertableuserfield");
        this.f64112k = properties.getProperty("usertablepasswordfield");
        String property3 = properties.getProperty("roletable");
        String property4 = properties.getProperty("roletablekey");
        this.f64113l = properties.getProperty("roletablerolefield");
        String property5 = properties.getProperty("userroletable");
        String property6 = properties.getProperty("userroletableuserkey");
        String property7 = properties.getProperty("userroletablerolekey");
        this.f64114m = new Integer(properties.getProperty("cachetime")).intValue();
        String str3 = this.f64107f;
        if (str3 == null || str3.equals("") || (str = this.f64108g) == null || str.equals("") || (str2 = this.f64109h) == null || str2.equals("") || this.f64110i == null || this.f64114m < 0) {
            f64105d.mo3414a("UserRealm " + mo5169e() + " has not been properly configured", new Object[0]);
        }
        this.f64114m *= 1000;
        this.f64115n = 0L;
        this.f64117p = "select " + this.f64111j + C16737c.f52602r + this.f64112k + " from " + property + " where " + property2 + " = ?";
        this.f64118q = "select r." + this.f64113l + " from " + property3 + " r, " + property5 + " u where u." + property6 + " = ? and r." + property4 + " = u." + property7;
        C20958m.m3064a(getClass(), this.f64107f).newInstance();
        super.doStart();
    }

    /* renamed from: a */
    public String m5239a() {
        return this.f64106e;
    }

    /* renamed from: a */
    public void m5238a(String str) {
        if (!isRunning()) {
            this.f64106e = str;
            return;
        }
        throw new IllegalStateException("Running");
    }

    /* renamed from: b */
    public void m5237b() {
        try {
            Class.forName(this.f64107f);
            this.f64116o = DriverManager.getConnection(this.f64108g, this.f64109h, this.f64110i);
        } catch (ClassNotFoundException e) {
            AbstractC20904e eVar = f64105d;
            eVar.mo3415a("UserRealm " + mo5169e() + " could not connect to database; will try later", e);
        } catch (SQLException e2) {
            AbstractC20904e eVar2 = f64105d;
            eVar2.mo3415a("UserRealm " + mo5169e() + " could not connect to database; will try later", e2);
        }
    }

    @Override // org.eclipse.jetty.security.MappedLoginService, org.eclipse.jetty.security.AbstractC20644m
    /* renamed from: a */
    public AbstractC20671ac mo5174a(String str, Object obj) {
        long currentTimeMillis = System.currentTimeMillis();
        int i = this.f64114m;
        if (currentTimeMillis - this.f64115n > i || i == 0) {
            this.f64024c.clear();
            this.f64115n = currentTimeMillis;
            m5236c();
        }
        return super.mo5174a(str, obj);
    }

    @Override // org.eclipse.jetty.security.MappedLoginService
    /* renamed from: c */
    protected AbstractC20671ac mo5235c(String str) {
        try {
            if (this.f64116o == null) {
                m5237b();
            }
            if (this.f64116o != null) {
                PreparedStatement prepareStatement = this.f64116o.prepareStatement(this.f64117p);
                prepareStatement.setObject(1, str);
                ResultSet executeQuery = prepareStatement.executeQuery();
                if (!executeQuery.next()) {
                    return null;
                }
                int i = executeQuery.getInt(this.f64111j);
                String string = executeQuery.getString(this.f64112k);
                prepareStatement.close();
                PreparedStatement prepareStatement2 = this.f64116o.prepareStatement(this.f64118q);
                prepareStatement2.setInt(1, i);
                ResultSet executeQuery2 = prepareStatement2.executeQuery();
                ArrayList arrayList = new ArrayList();
                while (executeQuery2.next()) {
                    arrayList.add(executeQuery2.getString(this.f64113l));
                }
                prepareStatement2.close();
                return m5348b(str, Credential.getCredential(string), (String[]) arrayList.toArray(new String[arrayList.size()]));
            }
            throw new SQLException("Can't connect to database");
        } catch (SQLException e) {
            AbstractC20904e eVar = f64105d;
            eVar.mo3415a("UserRealm " + mo5169e() + " could not load user information from database", e);
            m5236c();
            return null;
        }
    }

    /* renamed from: c */
    private void m5236c() {
        if (this.f64116o != null) {
            if (f64105d.mo3403b()) {
                f64105d.mo3394c("Closing db connection for JDBCUserRealm", new Object[0]);
            }
            try {
                this.f64116o.close();
            } catch (Exception e) {
                f64105d.mo3390d(e);
            }
        }
        this.f64116o = null;
    }
}
