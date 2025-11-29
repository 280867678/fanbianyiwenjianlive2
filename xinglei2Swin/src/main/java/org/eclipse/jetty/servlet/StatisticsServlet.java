package org.eclipse.jetty.servlet;

import java.io.IOException;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.net.InetAddress;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.http.MimeTypes;
import org.eclipse.jetty.server.Connector;
import org.eclipse.jetty.server.Handler;
import org.eclipse.jetty.server.handler.AbstractHandlerContainer;
import org.eclipse.jetty.server.handler.ContextHandler.Context;
import org.eclipse.jetty.server.handler.StatisticsHandler;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class StatisticsServlet extends HttpServlet {
    private static final Logger LOG = Log.getLogger(StatisticsServlet.class);
    private Connector[] _connectors;
    private MemoryMXBean _memoryBean;
    boolean _restrictToLocalhost = true;
    private StatisticsHandler _statsHandler;

    public void init() throws ServletException {
        AbstractHandlerContainer server = ((Context) getServletContext()).getContextHandler().getServer();
        Handler childHandlerByClass = server.getChildHandlerByClass(StatisticsHandler.class);
        if (childHandlerByClass != null) {
            this._statsHandler = (StatisticsHandler) childHandlerByClass;
            this._memoryBean = ManagementFactory.getMemoryMXBean();
            this._connectors = server.getConnectors();
            String str = "restrictToLocalhost";
            if (getInitParameter(str) != null) {
                this._restrictToLocalhost = "true".equals(getInitParameter(str));
            }
            return;
        }
        LOG.warn("Statistics Handler not installed!", new Object[0]);
    }

    public void doPost(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        doGet(httpServletRequest, httpServletResponse);
    }

    protected void doGet(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        if (this._statsHandler == null) {
            LOG.warn("Statistics Handler not installed!", new Object[0]);
            httpServletResponse.sendError(503);
        } else if (!this._restrictToLocalhost || isLoopbackAddress(httpServletRequest.getRemoteAddr())) {
            String parameter = httpServletRequest.getParameter("xml");
            if (parameter == null) {
                parameter = httpServletRequest.getParameter("XML");
            }
            if (parameter == null || "true".equalsIgnoreCase(parameter) == null) {
                sendTextResponse(httpServletResponse);
            } else {
                sendXmlResponse(httpServletResponse);
            }
        } else {
            httpServletResponse.sendError(503);
        }
    }

    private boolean isLoopbackAddress(String str) {
        try {
            str = InetAddress.getByName(str).isLoopbackAddress();
            return str;
        } catch (Throwable e) {
            Logger logger = LOG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Warning: attempt to access statistics servlet from ");
            stringBuilder.append(str);
            logger.warn(stringBuilder.toString(), e);
            return null;
        }
    }

    private void sendXmlResponse(HttpServletResponse httpServletResponse) throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("<statistics>\n");
        stringBuilder.append("  <requests>\n");
        String str = "    <statsOnMs>";
        stringBuilder.append(str);
        stringBuilder.append(this._statsHandler.getStatsOnMs());
        String str2 = "</statsOnMs>\n";
        stringBuilder.append(str2);
        String str3 = "    <requests>";
        stringBuilder.append(str3);
        stringBuilder.append(this._statsHandler.getRequests());
        String str4 = "</requests>\n";
        stringBuilder.append(str4);
        stringBuilder.append("    <requestsActive>");
        stringBuilder.append(this._statsHandler.getRequestsActive());
        stringBuilder.append("</requestsActive>\n");
        stringBuilder.append("    <requestsActiveMax>");
        stringBuilder.append(this._statsHandler.getRequestsActiveMax());
        stringBuilder.append("</requestsActiveMax>\n");
        stringBuilder.append("    <requestsTimeTotal>");
        stringBuilder.append(this._statsHandler.getRequestTimeTotal());
        stringBuilder.append("</requestsTimeTotal>\n");
        stringBuilder.append("    <requestsTimeMean>");
        stringBuilder.append(this._statsHandler.getRequestTimeMean());
        stringBuilder.append("</requestsTimeMean>\n");
        stringBuilder.append("    <requestsTimeMax>");
        stringBuilder.append(this._statsHandler.getRequestTimeMax());
        stringBuilder.append("</requestsTimeMax>\n");
        stringBuilder.append("    <requestsTimeStdDev>");
        stringBuilder.append(this._statsHandler.getRequestTimeStdDev());
        stringBuilder.append("</requestsTimeStdDev>\n");
        stringBuilder.append("    <dispatched>");
        stringBuilder.append(this._statsHandler.getDispatched());
        stringBuilder.append("</dispatched>\n");
        stringBuilder.append("    <dispatchedActive>");
        stringBuilder.append(this._statsHandler.getDispatchedActive());
        stringBuilder.append("</dispatchedActive>\n");
        stringBuilder.append("    <dispatchedActiveMax>");
        stringBuilder.append(this._statsHandler.getDispatchedActiveMax());
        stringBuilder.append("</dispatchedActiveMax>\n");
        stringBuilder.append("    <dispatchedTimeTotal>");
        stringBuilder.append(this._statsHandler.getDispatchedTimeTotal());
        stringBuilder.append("</dispatchedTimeTotal>\n");
        stringBuilder.append("    <dispatchedTimeMean>");
        stringBuilder.append(this._statsHandler.getDispatchedTimeMean());
        stringBuilder.append("</dispatchedTimeMean>\n");
        stringBuilder.append("    <dispatchedTimeMax>");
        stringBuilder.append(this._statsHandler.getDispatchedTimeMax());
        stringBuilder.append("</dispatchedTimeMax>\n");
        stringBuilder.append("    <dispatchedTimeStdDev");
        stringBuilder.append(this._statsHandler.getDispatchedTimeStdDev());
        stringBuilder.append("</dispatchedTimeStdDev>\n");
        stringBuilder.append("    <requestsSuspended>");
        stringBuilder.append(this._statsHandler.getSuspends());
        stringBuilder.append("</requestsSuspended>\n");
        stringBuilder.append("    <requestsExpired>");
        stringBuilder.append(this._statsHandler.getExpires());
        stringBuilder.append("</requestsExpired>\n");
        stringBuilder.append("    <requestsResumed>");
        stringBuilder.append(this._statsHandler.getResumes());
        stringBuilder.append("</requestsResumed>\n");
        stringBuilder.append("  </requests>\n");
        stringBuilder.append("  <responses>\n");
        stringBuilder.append("    <responses1xx>");
        stringBuilder.append(this._statsHandler.getResponses1xx());
        stringBuilder.append("</responses1xx>\n");
        stringBuilder.append("    <responses2xx>");
        stringBuilder.append(this._statsHandler.getResponses2xx());
        stringBuilder.append("</responses2xx>\n");
        stringBuilder.append("    <responses3xx>");
        stringBuilder.append(this._statsHandler.getResponses3xx());
        stringBuilder.append("</responses3xx>\n");
        stringBuilder.append("    <responses4xx>");
        stringBuilder.append(this._statsHandler.getResponses4xx());
        stringBuilder.append("</responses4xx>\n");
        stringBuilder.append("    <responses5xx>");
        stringBuilder.append(this._statsHandler.getResponses5xx());
        stringBuilder.append("</responses5xx>\n");
        stringBuilder.append("    <responsesBytesTotal>");
        stringBuilder.append(this._statsHandler.getResponsesBytesTotal());
        stringBuilder.append("</responsesBytesTotal>\n");
        stringBuilder.append("  </responses>\n");
        stringBuilder.append("  <connections>\n");
        for (Connector connector : this._connectors) {
            stringBuilder.append("    <connector>\n");
            stringBuilder.append("      <name>");
            stringBuilder.append(connector.getName());
            stringBuilder.append("</name>\n");
            stringBuilder.append("      <statsOn>");
            stringBuilder.append(connector.getStatsOn());
            stringBuilder.append("</statsOn>\n");
            if (connector.getStatsOn()) {
                stringBuilder.append(str);
                stringBuilder.append(connector.getStatsOnMs());
                stringBuilder.append(str2);
                stringBuilder.append("    <connections>");
                stringBuilder.append(connector.getConnections());
                stringBuilder.append("</connections>\n");
                stringBuilder.append("    <connectionsOpen>");
                stringBuilder.append(connector.getConnectionsOpen());
                stringBuilder.append("</connectionsOpen>\n");
                stringBuilder.append("    <connectionsOpenMax>");
                stringBuilder.append(connector.getConnectionsOpenMax());
                stringBuilder.append("</connectionsOpenMax>\n");
                stringBuilder.append("    <connectionsDurationTotal>");
                stringBuilder.append(connector.getConnectionsDurationTotal());
                stringBuilder.append("</connectionsDurationTotal>\n");
                stringBuilder.append("    <connectionsDurationMean>");
                stringBuilder.append(connector.getConnectionsDurationMean());
                stringBuilder.append("</connectionsDurationMean>\n");
                stringBuilder.append("    <connectionsDurationMax>");
                stringBuilder.append(connector.getConnectionsDurationMax());
                stringBuilder.append("</connectionsDurationMax>\n");
                stringBuilder.append("    <connectionsDurationStdDev>");
                stringBuilder.append(connector.getConnectionsDurationStdDev());
                stringBuilder.append("</connectionsDurationStdDev>\n");
                stringBuilder.append(str3);
                stringBuilder.append(connector.getRequests());
                stringBuilder.append(str4);
                stringBuilder.append("    <connectionsRequestsMean>");
                stringBuilder.append(connector.getConnectionsRequestsMean());
                stringBuilder.append("</connectionsRequestsMean>\n");
                stringBuilder.append("    <connectionsRequestsMax>");
                stringBuilder.append(connector.getConnectionsRequestsMax());
                stringBuilder.append("</connectionsRequestsMax>\n");
                stringBuilder.append("    <connectionsRequestsStdDev>");
                stringBuilder.append(connector.getConnectionsRequestsStdDev());
                stringBuilder.append("</connectionsRequestsStdDev>\n");
            }
            stringBuilder.append("    </connector>\n");
        }
        stringBuilder.append("  </connections>\n");
        stringBuilder.append("  <memory>\n");
        stringBuilder.append("    <heapMemoryUsage>");
        stringBuilder.append(this._memoryBean.getHeapMemoryUsage().getUsed());
        stringBuilder.append("</heapMemoryUsage>\n");
        stringBuilder.append("    <nonHeapMemoryUsage>");
        stringBuilder.append(this._memoryBean.getNonHeapMemoryUsage().getUsed());
        stringBuilder.append("</nonHeapMemoryUsage>\n");
        stringBuilder.append("  </memory>\n");
        stringBuilder.append("</statistics>\n");
        httpServletResponse.setContentType(MimeTypes.TEXT_XML);
        httpServletResponse.getWriter().write(stringBuilder.toString());
    }

    private void sendTextResponse(HttpServletResponse httpServletResponse) throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this._statsHandler.toStatsHTML());
        stringBuilder.append("<h2>Connections:</h2>\n");
        Connector[] connectorArr = this._connectors;
        int length = connectorArr.length;
        int i = 0;
        while (true) {
            String str = "<br />\n";
            if (i < length) {
                Connector connector = connectorArr[i];
                stringBuilder.append("<h3>");
                stringBuilder.append(connector.getName());
                stringBuilder.append("</h3>");
                if (connector.getStatsOn()) {
                    stringBuilder.append("Statistics gathering started ");
                    stringBuilder.append(connector.getStatsOnMs());
                    stringBuilder.append("ms ago");
                    stringBuilder.append(str);
                    stringBuilder.append("Total connections: ");
                    stringBuilder.append(connector.getConnections());
                    stringBuilder.append(str);
                    stringBuilder.append("Current connections open: ");
                    stringBuilder.append(connector.getConnectionsOpen());
                    stringBuilder.append(str);
                    stringBuilder.append("Max concurrent connections open: ");
                    stringBuilder.append(connector.getConnectionsOpenMax());
                    stringBuilder.append(str);
                    stringBuilder.append("Total connections duration: ");
                    stringBuilder.append(connector.getConnectionsDurationTotal());
                    stringBuilder.append(str);
                    stringBuilder.append("Mean connection duration: ");
                    stringBuilder.append(connector.getConnectionsDurationMean());
                    stringBuilder.append(str);
                    stringBuilder.append("Max connection duration: ");
                    stringBuilder.append(connector.getConnectionsDurationMax());
                    stringBuilder.append(str);
                    stringBuilder.append("Connection duration standard deviation: ");
                    stringBuilder.append(connector.getConnectionsDurationStdDev());
                    stringBuilder.append(str);
                    stringBuilder.append("Total requests: ");
                    stringBuilder.append(connector.getRequests());
                    stringBuilder.append(str);
                    stringBuilder.append("Mean requests per connection: ");
                    stringBuilder.append(connector.getConnectionsRequestsMean());
                    stringBuilder.append(str);
                    stringBuilder.append("Max requests per connection: ");
                    stringBuilder.append(connector.getConnectionsRequestsMax());
                    stringBuilder.append(str);
                    stringBuilder.append("Requests per connection standard deviation: ");
                    stringBuilder.append(connector.getConnectionsRequestsStdDev());
                    stringBuilder.append(str);
                } else {
                    stringBuilder.append("Statistics gathering off.\n");
                }
                i++;
            } else {
                stringBuilder.append("<h2>Memory:</h2>\n");
                stringBuilder.append("Heap memory usage: ");
                stringBuilder.append(this._memoryBean.getHeapMemoryUsage().getUsed());
                String str2 = " bytes";
                stringBuilder.append(str2);
                stringBuilder.append(str);
                stringBuilder.append("Non-heap memory usage: ");
                stringBuilder.append(this._memoryBean.getNonHeapMemoryUsage().getUsed());
                stringBuilder.append(str2);
                stringBuilder.append(str);
                httpServletResponse.setContentType("text/html");
                httpServletResponse.getWriter().write(stringBuilder.toString());
                return;
            }
        }
    }
}
