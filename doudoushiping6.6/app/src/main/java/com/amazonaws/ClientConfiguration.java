package com.amazonaws;

import com.amazonaws.retry.PredefinedRetryPolicies;
import com.amazonaws.retry.RetryPolicy;
import com.amazonaws.util.VersionInfoUtils;
import java.net.InetAddress;
import javax.net.ssl.TrustManager;

/* loaded from: classes2.dex */
public class ClientConfiguration {

    /* renamed from: a */
    public static final int f5883a = 15000;

    /* renamed from: b */
    public static final int f5884b = 15000;

    /* renamed from: c */
    public static final int f5885c = 10;

    /* renamed from: d */
    public static final String f5886d = VersionInfoUtils.m61841c();

    /* renamed from: e */
    public static final RetryPolicy f5887e = PredefinedRetryPolicies.f7784c;

    /* renamed from: f */
    public static final boolean f5888f = true;

    /* renamed from: A */
    private boolean f5889A;

    /* renamed from: B */
    private boolean f5890B;

    /* renamed from: g */
    private String f5891g;

    /* renamed from: h */
    private int f5892h;

    /* renamed from: i */
    private RetryPolicy f5893i;

    /* renamed from: j */
    private InetAddress f5894j;

    /* renamed from: k */
    private Protocol f5895k;

    /* renamed from: l */
    private String f5896l;

    /* renamed from: m */
    private int f5897m;

    /* renamed from: n */
    private String f5898n;

    /* renamed from: o */
    private String f5899o;
    @Deprecated

    /* renamed from: p */
    private String f5900p;
    @Deprecated

    /* renamed from: q */
    private String f5901q;

    /* renamed from: r */
    private boolean f5902r;

    /* renamed from: s */
    private int f5903s;

    /* renamed from: t */
    private int f5904t;

    /* renamed from: u */
    private int f5905u;

    /* renamed from: v */
    private int f5906v;

    /* renamed from: w */
    private int f5907w;

    /* renamed from: x */
    private boolean f5908x;

    /* renamed from: y */
    private String f5909y;

    /* renamed from: z */
    private TrustManager f5910z;

    public ClientConfiguration() {
        this.f5891g = f5886d;
        this.f5892h = -1;
        this.f5893i = f5887e;
        this.f5895k = Protocol.HTTPS;
        this.f5896l = null;
        this.f5897m = -1;
        this.f5898n = null;
        this.f5899o = null;
        this.f5900p = null;
        this.f5901q = null;
        this.f5903s = 10;
        this.f5904t = 15000;
        this.f5905u = 15000;
        this.f5906v = 0;
        this.f5907w = 0;
        this.f5908x = true;
        this.f5910z = null;
        this.f5889A = false;
        this.f5890B = false;
    }

    public ClientConfiguration(ClientConfiguration clientConfiguration) {
        this.f5891g = f5886d;
        this.f5892h = -1;
        this.f5893i = f5887e;
        this.f5895k = Protocol.HTTPS;
        this.f5896l = null;
        this.f5897m = -1;
        this.f5898n = null;
        this.f5899o = null;
        this.f5900p = null;
        this.f5901q = null;
        this.f5903s = 10;
        this.f5904t = 15000;
        this.f5905u = 15000;
        this.f5906v = 0;
        this.f5907w = 0;
        this.f5908x = true;
        this.f5910z = null;
        this.f5889A = false;
        this.f5890B = false;
        this.f5905u = clientConfiguration.f5905u;
        this.f5903s = clientConfiguration.f5903s;
        this.f5892h = clientConfiguration.f5892h;
        this.f5893i = clientConfiguration.f5893i;
        this.f5894j = clientConfiguration.f5894j;
        this.f5895k = clientConfiguration.f5895k;
        this.f5900p = clientConfiguration.f5900p;
        this.f5896l = clientConfiguration.f5896l;
        this.f5899o = clientConfiguration.f5899o;
        this.f5897m = clientConfiguration.f5897m;
        this.f5898n = clientConfiguration.f5898n;
        this.f5901q = clientConfiguration.f5901q;
        this.f5902r = clientConfiguration.f5902r;
        this.f5904t = clientConfiguration.f5904t;
        this.f5891g = clientConfiguration.f5891g;
        this.f5908x = clientConfiguration.f5908x;
        this.f5907w = clientConfiguration.f5907w;
        this.f5906v = clientConfiguration.f5906v;
        this.f5909y = clientConfiguration.f5909y;
        this.f5910z = clientConfiguration.f5910z;
        this.f5889A = clientConfiguration.f5889A;
        this.f5890B = clientConfiguration.f5890B;
    }

    /* renamed from: a */
    public Protocol m66399a() {
        return this.f5895k;
    }

    /* renamed from: a */
    public void m66396a(Protocol protocol) {
        this.f5895k = protocol;
    }

    /* renamed from: b */
    public ClientConfiguration m66386b(Protocol protocol) {
        m66396a(protocol);
        return this;
    }

    /* renamed from: b */
    public int m66389b() {
        return this.f5903s;
    }

    /* renamed from: a */
    public void m66398a(int i) {
        this.f5903s = i;
    }

    /* renamed from: b */
    public ClientConfiguration m66388b(int i) {
        m66398a(i);
        return this;
    }

    /* renamed from: c */
    public String m66380c() {
        return this.f5891g;
    }

    /* renamed from: a */
    public void m66393a(String str) {
        this.f5891g = str;
    }

    /* renamed from: b */
    public ClientConfiguration m66384b(String str) {
        m66393a(str);
        return this;
    }

    /* renamed from: d */
    public InetAddress m66376d() {
        return this.f5894j;
    }

    /* renamed from: a */
    public void m66392a(InetAddress inetAddress) {
        this.f5894j = inetAddress;
    }

    /* renamed from: b */
    public ClientConfiguration m66383b(InetAddress inetAddress) {
        m66392a(inetAddress);
        return this;
    }

    /* renamed from: e */
    public String m66372e() {
        return this.f5896l;
    }

    /* renamed from: c */
    public void m66378c(String str) {
        this.f5896l = str;
    }

    /* renamed from: d */
    public ClientConfiguration m66374d(String str) {
        m66378c(str);
        return this;
    }

    /* renamed from: f */
    public int m66368f() {
        return this.f5897m;
    }

    /* renamed from: c */
    public void m66379c(int i) {
        this.f5897m = i;
    }

    /* renamed from: d */
    public ClientConfiguration m66375d(int i) {
        m66379c(i);
        return this;
    }

    /* renamed from: g */
    public String m66364g() {
        return this.f5898n;
    }

    /* renamed from: e */
    public void m66370e(String str) {
        this.f5898n = str;
    }

    /* renamed from: f */
    public ClientConfiguration m66366f(String str) {
        m66370e(str);
        return this;
    }

    /* renamed from: h */
    public String m66360h() {
        return this.f5899o;
    }

    /* renamed from: g */
    public void m66362g(String str) {
        this.f5899o = str;
    }

    /* renamed from: h */
    public ClientConfiguration m66358h(String str) {
        m66362g(str);
        return this;
    }

    @Deprecated
    /* renamed from: i */
    public String m66357i() {
        return this.f5900p;
    }

    @Deprecated
    /* renamed from: i */
    public void m66355i(String str) {
        this.f5900p = str;
    }

    @Deprecated
    /* renamed from: j */
    public ClientConfiguration m66352j(String str) {
        m66355i(str);
        return this;
    }

    /* renamed from: j */
    public String m66354j() {
        return this.f5901q;
    }

    @Deprecated
    /* renamed from: k */
    public void m66350k(String str) {
        this.f5901q = str;
    }

    @Deprecated
    /* renamed from: l */
    public ClientConfiguration m66348l(String str) {
        m66350k(str);
        return this;
    }

    /* renamed from: k */
    public RetryPolicy m66351k() {
        return this.f5893i;
    }

    /* renamed from: a */
    public void m66395a(RetryPolicy retryPolicy) {
        this.f5893i = retryPolicy;
    }

    /* renamed from: b */
    public ClientConfiguration m66385b(RetryPolicy retryPolicy) {
        m66395a(retryPolicy);
        return this;
    }

    /* renamed from: l */
    public int m66349l() {
        return this.f5892h;
    }

    /* renamed from: e */
    public void m66371e(int i) {
        if (i >= 0) {
            this.f5892h = i;
            return;
        }
        throw new IllegalArgumentException("maxErrorRetry shoud be non-negative");
    }

    /* renamed from: f */
    public ClientConfiguration m66367f(int i) {
        m66371e(i);
        return this;
    }

    /* renamed from: m */
    public int m66347m() {
        return this.f5904t;
    }

    /* renamed from: g */
    public void m66363g(int i) {
        this.f5904t = i;
    }

    /* renamed from: h */
    public ClientConfiguration m66359h(int i) {
        m66363g(i);
        return this;
    }

    /* renamed from: n */
    public int m66345n() {
        return this.f5905u;
    }

    /* renamed from: i */
    public void m66356i(int i) {
        this.f5905u = i;
    }

    /* renamed from: j */
    public ClientConfiguration m66353j(int i) {
        m66356i(i);
        return this;
    }

    /* renamed from: o */
    public boolean m66343o() {
        return this.f5908x;
    }

    /* renamed from: a */
    public void m66390a(boolean z) {
        this.f5908x = z;
    }

    /* renamed from: b */
    public ClientConfiguration m66381b(boolean z) {
        m66390a(z);
        return this;
    }

    /* renamed from: p */
    public int[] m66342p() {
        return new int[]{this.f5906v, this.f5907w};
    }

    /* renamed from: a */
    public void m66397a(int i, int i2) {
        this.f5906v = i;
        this.f5907w = i2;
    }

    /* renamed from: b */
    public ClientConfiguration m66387b(int i, int i2) {
        m66397a(i, i2);
        return this;
    }

    /* renamed from: q */
    public String m66341q() {
        return this.f5909y;
    }

    /* renamed from: m */
    public void m66346m(String str) {
        this.f5909y = str;
    }

    /* renamed from: n */
    public ClientConfiguration m66344n(String str) {
        m66346m(str);
        return this;
    }

    /* renamed from: r */
    public boolean m66340r() {
        return this.f5902r;
    }

    /* renamed from: a */
    public void m66394a(Boolean bool) {
        this.f5902r = bool.booleanValue();
    }

    /* renamed from: c */
    public ClientConfiguration m66377c(boolean z) {
        m66394a(Boolean.valueOf(z));
        return this;
    }

    /* renamed from: s */
    public TrustManager m66339s() {
        return this.f5910z;
    }

    /* renamed from: a */
    public void m66391a(TrustManager trustManager) {
        this.f5910z = trustManager;
    }

    /* renamed from: b */
    public ClientConfiguration m66382b(TrustManager trustManager) {
        m66391a(trustManager);
        return this;
    }

    /* renamed from: t */
    public boolean m66338t() {
        return this.f5889A;
    }

    /* renamed from: d */
    public void m66373d(boolean z) {
        this.f5889A = z;
    }

    /* renamed from: e */
    public ClientConfiguration m66369e(boolean z) {
        this.f5889A = z;
        return this;
    }

    /* renamed from: u */
    public boolean m66337u() {
        return this.f5890B;
    }

    /* renamed from: f */
    public void m66365f(boolean z) {
        this.f5890B = z;
    }

    /* renamed from: g */
    public ClientConfiguration m66361g(boolean z) {
        m66365f(z);
        return this;
    }
}
