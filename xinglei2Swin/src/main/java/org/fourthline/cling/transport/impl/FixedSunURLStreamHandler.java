package org.fourthline.cling.transport.impl;

import java.io.IOException;
import java.io.OutputStream;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.net.URLStreamHandlerFactory;
import java.util.logging.Logger;
import org.eclipse.jetty.http.HttpMethods;
import sun.net.www.protocol.http.Handler;
import sun.net.www.protocol.http.HttpURLConnection;

public class FixedSunURLStreamHandler implements URLStreamHandlerFactory {
    private static final Logger log = Logger.getLogger(FixedSunURLStreamHandler.class.getName());

    static class UpnpURLConnection extends HttpURLConnection {
        private static final String[] methods = new String[]{HttpMethods.GET, HttpMethods.POST, "HEAD", HttpMethods.OPTIONS, HttpMethods.PUT, HttpMethods.DELETE, "SUBSCRIBE", "UNSUBSCRIBE", "NOTIFY"};

        protected UpnpURLConnection(URL url, Handler handler) throws IOException {
            super(url, handler);
        }

        public UpnpURLConnection(URL url, String str, int i) throws IOException {
            super(url, str, i);
        }

        public synchronized OutputStream getOutputStream() throws IOException {
            OutputStream outputStream;
            String str = this.method;
            if (!(this.method.equals(HttpMethods.PUT) || this.method.equals(HttpMethods.POST))) {
                if (!this.method.equals("NOTIFY")) {
                    this.method = HttpMethods.GET;
                    outputStream = super.getOutputStream();
                    this.method = str;
                }
            }
            this.method = HttpMethods.PUT;
            outputStream = super.getOutputStream();
            this.method = str;
            return outputStream;
        }

        public void setRequestMethod(String str) throws ProtocolException {
            if (this.connected) {
                throw new ProtocolException("Cannot reset method once connected");
            }
            for (String equals : methods) {
                if (equals.equals(str)) {
                    this.method = str;
                    return;
                }
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid UPnP HTTP method: ");
            stringBuilder.append(str);
            throw new ProtocolException(stringBuilder.toString());
        }
    }

    public URLStreamHandler createURLStreamHandler(String str) {
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Creating new URLStreamHandler for protocol: ");
        stringBuilder.append(str);
        logger.fine(stringBuilder.toString());
        return "http".equals(str) != null ? new Handler() {
            protected URLConnection openConnection(URL url) throws IOException {
                return openConnection(url, null);
            }

            protected URLConnection openConnection(URL url, Proxy proxy) throws IOException {
                return new UpnpURLConnection(url, this);
            }
        } : null;
    }
}
