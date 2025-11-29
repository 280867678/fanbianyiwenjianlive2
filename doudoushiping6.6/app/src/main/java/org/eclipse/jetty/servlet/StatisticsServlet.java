package org.eclipse.jetty.servlet;

import java.io.IOException;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.net.InetAddress;
import java.net.UnknownHostException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.XMLConstants;
import org.eclipse.jetty.server.AbstractC20741h;
import org.eclipse.jetty.server.AbstractC20789k;
import org.eclipse.jetty.server.C20810w;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.server.handler.C20783u;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* loaded from: classes.dex */
public class StatisticsServlet extends HttpServlet {

    /* renamed from: a */
    private static final AbstractC20904e f64847a = C20902d.m3444a(StatisticsServlet.class);
    private AbstractC20741h[] _connectors;
    private MemoryMXBean _memoryBean;
    boolean _restrictToLocalhost = true;
    private C20783u _statsHandler;

    @Override // javax.servlet.GenericServlet
    public void init() throws ServletException {
        C20810w X_ = ((C20751d.C20757f) getServletContext()).m4416s().mo4259X_();
        AbstractC20789k b = X_.mo4257b((Class<AbstractC20789k>) C20783u.class);
        if (b != null) {
            this._statsHandler = (C20783u) b;
            this._memoryBean = ManagementFactory.getMemoryMXBean();
            this._connectors = X_.m4005f();
            if (getInitParameter("restrictToLocalhost") != null) {
                this._restrictToLocalhost = "true".equals(getInitParameter("restrictToLocalhost"));
                return;
            }
            return;
        }
        f64847a.mo3414a("Statistics Handler not installed!", new Object[0]);
    }

    @Override // javax.servlet.http.HttpServlet
    public void doPost(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        doGet(httpServletRequest, httpServletResponse);
    }

    @Override // javax.servlet.http.HttpServlet
    protected void doGet(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        if (this._statsHandler == null) {
            f64847a.mo3414a("Statistics Handler not installed!", new Object[0]);
            httpServletResponse.mo3954c(503);
        } else if (!this._restrictToLocalhost || m3906a(httpServletRequest.mo4124m())) {
            String c = httpServletRequest.mo4140c(XMLConstants.XML_NS_PREFIX);
            if (c == null) {
                c = httpServletRequest.mo4140c("XML");
            }
            if (c == null || !"true".equalsIgnoreCase(c)) {
                m3904b(httpServletResponse);
            } else {
                m3905a(httpServletResponse);
            }
        } else {
            httpServletResponse.mo3954c(503);
        }
    }

    /* renamed from: a */
    private boolean m3906a(String str) {
        try {
            return InetAddress.getByName(str).isLoopbackAddress();
        } catch (UnknownHostException e) {
            AbstractC20904e eVar = f64847a;
            eVar.mo3415a("Warning: attempt to access statistics servlet from " + str, e);
            return false;
        }
    }

    /* renamed from: a */
    private void m3905a(HttpServletResponse httpServletResponse) throws IOException {
        AbstractC20741h[] hVarArr;
        StringBuilder sb = new StringBuilder();
        sb.append("<statistics>\n");
        sb.append("  <requests>\n");
        sb.append("    <statsOnMs>");
        sb.append(this._statsHandler.m4303D());
        sb.append("</statsOnMs>\n");
        sb.append("    <requests>");
        sb.append(this._statsHandler.m4296b());
        sb.append("</requests>\n");
        sb.append("    <requestsActive>");
        sb.append(this._statsHandler.m4294c());
        sb.append("</requestsActive>\n");
        sb.append("    <requestsActiveMax>");
        sb.append(this._statsHandler.m4292d());
        sb.append("</requestsActiveMax>\n");
        sb.append("    <requestsTimeTotal>");
        sb.append(this._statsHandler.m4289f());
        sb.append("</requestsTimeTotal>\n");
        sb.append("    <requestsTimeMean>");
        sb.append(this._statsHandler.m4288g());
        sb.append("</requestsTimeMean>\n");
        sb.append("    <requestsTimeMax>");
        sb.append(this._statsHandler.m4290e());
        sb.append("</requestsTimeMax>\n");
        sb.append("    <requestsTimeStdDev>");
        sb.append(this._statsHandler.m4287h());
        sb.append("</requestsTimeStdDev>\n");
        sb.append("    <dispatched>");
        sb.append(this._statsHandler.m4286i());
        sb.append("</dispatched>\n");
        sb.append("    <dispatchedActive>");
        sb.append(this._statsHandler.m4285j());
        sb.append("</dispatchedActive>\n");
        sb.append("    <dispatchedActiveMax>");
        sb.append(this._statsHandler.m4284k());
        sb.append("</dispatchedActiveMax>\n");
        sb.append("    <dispatchedTimeTotal>");
        sb.append(this._statsHandler.m4282n());
        sb.append("</dispatchedTimeTotal>\n");
        sb.append("    <dispatchedTimeMean>");
        sb.append(this._statsHandler.m4281o());
        sb.append("</dispatchedTimeMean>\n");
        sb.append("    <dispatchedTimeMax>");
        sb.append(this._statsHandler.m4283l());
        sb.append("</dispatchedTimeMax>\n");
        sb.append("    <dispatchedTimeStdDev");
        sb.append(this._statsHandler.m4280s());
        sb.append("</dispatchedTimeStdDev>\n");
        sb.append("    <requestsSuspended>");
        sb.append(this._statsHandler.m4279t());
        sb.append("</requestsSuspended>\n");
        sb.append("    <requestsExpired>");
        sb.append(this._statsHandler.m4275x());
        sb.append("</requestsExpired>\n");
        sb.append("    <requestsResumed>");
        sb.append(this._statsHandler.m4276w());
        sb.append("</requestsResumed>\n");
        sb.append("  </requests>\n");
        sb.append("  <responses>\n");
        sb.append("    <responses1xx>");
        sb.append(this._statsHandler.m4274y());
        sb.append("</responses1xx>\n");
        sb.append("    <responses2xx>");
        sb.append(this._statsHandler.m4273z());
        sb.append("</responses2xx>\n");
        sb.append("    <responses3xx>");
        sb.append(this._statsHandler.m4306A());
        sb.append("</responses3xx>\n");
        sb.append("    <responses4xx>");
        sb.append(this._statsHandler.m4305B());
        sb.append("</responses4xx>\n");
        sb.append("    <responses5xx>");
        sb.append(this._statsHandler.m4304C());
        sb.append("</responses5xx>\n");
        sb.append("    <responsesBytesTotal>");
        sb.append(this._statsHandler.m4302E());
        sb.append("</responsesBytesTotal>\n");
        sb.append("  </responses>\n");
        sb.append("  <connections>\n");
        for (AbstractC20741h hVar : this._connectors) {
            sb.append("    <connector>\n");
            sb.append("      <name>");
            sb.append(hVar.mo4632K());
            sb.append("</name>\n");
            sb.append("      <statsOn>");
            sb.append(hVar.mo4619X());
            sb.append("</statsOn>\n");
            if (hVar.mo4619X()) {
                sb.append("    <statsOnMs>");
                sb.append(hVar.mo4618Y());
                sb.append("</statsOnMs>\n");
                sb.append("    <connections>");
                sb.append(hVar.mo4629N());
                sb.append("</connections>\n");
                sb.append("    <connectionsOpen>");
                sb.append(hVar.mo4628O());
                sb.append("</connectionsOpen>\n");
                sb.append("    <connectionsOpenMax>");
                sb.append(hVar.mo4627P());
                sb.append("</connectionsOpenMax>\n");
                sb.append("    <connectionsDurationTotal>");
                sb.append(hVar.mo4630M());
                sb.append("</connectionsDurationTotal>\n");
                sb.append("    <connectionsDurationMean>");
                sb.append(hVar.mo4626Q());
                sb.append("</connectionsDurationMean>\n");
                sb.append("    <connectionsDurationMax>");
                sb.append(hVar.mo4625R());
                sb.append("</connectionsDurationMax>\n");
                sb.append("    <connectionsDurationStdDev>");
                sb.append(hVar.mo4624S());
                sb.append("</connectionsDurationStdDev>\n");
                sb.append("    <requests>");
                sb.append(hVar.mo4631L());
                sb.append("</requests>\n");
                sb.append("    <connectionsRequestsMean>");
                sb.append(hVar.mo4623T());
                sb.append("</connectionsRequestsMean>\n");
                sb.append("    <connectionsRequestsMax>");
                sb.append(hVar.mo4622U());
                sb.append("</connectionsRequestsMax>\n");
                sb.append("    <connectionsRequestsStdDev>");
                sb.append(hVar.mo4621V());
                sb.append("</connectionsRequestsStdDev>\n");
            }
            sb.append("    </connector>\n");
        }
        sb.append("  </connections>\n");
        sb.append("  <memory>\n");
        sb.append("    <heapMemoryUsage>");
        sb.append(this._memoryBean.getHeapMemoryUsage().getUsed());
        sb.append("</heapMemoryUsage>\n");
        sb.append("    <nonHeapMemoryUsage>");
        sb.append(this._memoryBean.getNonHeapMemoryUsage().getUsed());
        sb.append("</nonHeapMemoryUsage>\n");
        sb.append("  </memory>\n");
        sb.append("</statistics>\n");
        httpServletResponse.mo4046b("text/xml");
        httpServletResponse.mo4044d().write(sb.toString());
    }

    /* renamed from: b */
    private void m3904b(HttpServletResponse httpServletResponse) throws IOException {
        AbstractC20741h[] hVarArr;
        StringBuilder sb = new StringBuilder();
        sb.append(this._statsHandler.m4301F());
        sb.append("<h2>Connections:</h2>\n");
        for (AbstractC20741h hVar : this._connectors) {
            sb.append("<h3>");
            sb.append(hVar.mo4632K());
            sb.append("</h3>");
            if (hVar.mo4619X()) {
                sb.append("Statistics gathering started ");
                sb.append(hVar.mo4618Y());
                sb.append("ms ago");
                sb.append("<br />\n");
                sb.append("Total connections: ");
                sb.append(hVar.mo4629N());
                sb.append("<br />\n");
                sb.append("Current connections open: ");
                sb.append(hVar.mo4628O());
                sb.append("<br />\n");
                sb.append("Max concurrent connections open: ");
                sb.append(hVar.mo4627P());
                sb.append("<br />\n");
                sb.append("Total connections duration: ");
                sb.append(hVar.mo4630M());
                sb.append("<br />\n");
                sb.append("Mean connection duration: ");
                sb.append(hVar.mo4626Q());
                sb.append("<br />\n");
                sb.append("Max connection duration: ");
                sb.append(hVar.mo4625R());
                sb.append("<br />\n");
                sb.append("Connection duration standard deviation: ");
                sb.append(hVar.mo4624S());
                sb.append("<br />\n");
                sb.append("Total requests: ");
                sb.append(hVar.mo4631L());
                sb.append("<br />\n");
                sb.append("Mean requests per connection: ");
                sb.append(hVar.mo4623T());
                sb.append("<br />\n");
                sb.append("Max requests per connection: ");
                sb.append(hVar.mo4622U());
                sb.append("<br />\n");
                sb.append("Requests per connection standard deviation: ");
                sb.append(hVar.mo4621V());
                sb.append("<br />\n");
            } else {
                sb.append("Statistics gathering off.\n");
            }
        }
        sb.append("<h2>Memory:</h2>\n");
        sb.append("Heap memory usage: ");
        sb.append(this._memoryBean.getHeapMemoryUsage().getUsed());
        sb.append(" bytes");
        sb.append("<br />\n");
        sb.append("Non-heap memory usage: ");
        sb.append(this._memoryBean.getNonHeapMemoryUsage().getUsed());
        sb.append(" bytes");
        sb.append("<br />\n");
        httpServletResponse.mo4046b("text/html");
        httpServletResponse.mo4044d().write(sb.toString());
    }
}
