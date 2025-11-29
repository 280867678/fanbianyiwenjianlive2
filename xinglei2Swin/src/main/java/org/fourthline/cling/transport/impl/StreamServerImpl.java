package org.fourthline.cling.transport.impl;

import com.slzhibo.library.utils.ConstantUtils;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.logging.Logger;
import org.fourthline.cling.model.message.Connection;
import org.fourthline.cling.transport.Router;
import org.fourthline.cling.transport.spi.InitializationException;
import org.fourthline.cling.transport.spi.StreamServer;

public class StreamServerImpl implements StreamServer<StreamServerConfigurationImpl> {
    private static Logger log = Logger.getLogger(StreamServer.class.getName());
    protected final StreamServerConfigurationImpl configuration;
    protected HttpServer server;

    protected class HttpServerConnection implements Connection {
        protected HttpExchange exchange;

        public HttpServerConnection(HttpExchange httpExchange) {
            this.exchange = httpExchange;
        }

        public boolean isOpen() {
            return StreamServerImpl.this.isConnectionOpen(this.exchange);
        }

        public InetAddress getRemoteAddress() {
            return this.exchange.getRemoteAddress() != null ? this.exchange.getRemoteAddress().getAddress() : null;
        }

        public InetAddress getLocalAddress() {
            return this.exchange.getLocalAddress() != null ? this.exchange.getLocalAddress().getAddress() : null;
        }
    }

    protected class RequestHttpHandler implements HttpHandler {
        private final Router router;

        public RequestHttpHandler(Router router) {
            this.router = router;
        }

        public void handle(final HttpExchange httpExchange) throws IOException {
            Logger access$000 = StreamServerImpl.log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Received HTTP exchange: ");
            stringBuilder.append(httpExchange.getRequestMethod());
            stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            stringBuilder.append(httpExchange.getRequestURI());
            access$000.fine(stringBuilder.toString());
            Router router = this.router;
            router.received(new HttpExchangeUpnpStream(router.getProtocolFactory(), httpExchange) {
                protected Connection createConnection() {
                    return new HttpServerConnection(httpExchange);
                }
            });
        }
    }

    public StreamServerImpl(StreamServerConfigurationImpl streamServerConfigurationImpl) {
        this.configuration = streamServerConfigurationImpl;
    }

    public synchronized void init(InetAddress inetAddress, Router router) throws InitializationException {
        try {
            this.server = HttpServer.create(new InetSocketAddress(inetAddress, this.configuration.getListenPort()), this.configuration.getTcpConnectionBacklog());
            this.server.createContext("/", new RequestHttpHandler(router));
            inetAddress = log;
            router = new StringBuilder();
            router.append("Created server (for receiving TCP streams) on: ");
            router.append(this.server.getAddress());
            inetAddress.info(router.toString());
        } catch (InetAddress inetAddress2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Could not initialize ");
            stringBuilder.append(getClass().getSimpleName());
            stringBuilder.append(": ");
            stringBuilder.append(inetAddress2.toString());
            throw new InitializationException(stringBuilder.toString(), inetAddress2);
        }
    }

    public synchronized int getPort() {
        return this.server.getAddress().getPort();
    }

    public StreamServerConfigurationImpl getConfiguration() {
        return this.configuration;
    }

    public synchronized void run() {
        log.fine("Starting StreamServer...");
        this.server.start();
    }

    public synchronized void stop() {
        log.fine("Stopping StreamServer...");
        if (this.server != null) {
            this.server.stop(1);
        }
    }

    protected boolean isConnectionOpen(HttpExchange httpExchange) {
        log.warning("Can't check client connection, socket access impossible on JDK webserver!");
        return true;
    }
}
