package org.bouncycastle.est.jcajce;

import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Map.Entry;
import java.util.Set;
import org.bouncycastle.est.ESTClient;
import org.bouncycastle.est.ESTClientSourceProvider;
import org.bouncycastle.est.ESTException;
import org.bouncycastle.est.ESTRequest;
import org.bouncycastle.est.ESTRequestBuilder;
import org.bouncycastle.est.ESTResponse;
import org.bouncycastle.est.Source;
import org.bouncycastle.util.Properties;
import org.eclipse.jetty.http.HttpTokens;

class DefaultESTClient implements ESTClient {
    private static byte[] CRLF = new byte[]{HttpTokens.CARRIAGE_RETURN, (byte) 10};
    private static final Charset utf8 = Charset.forName("UTF-8");
    private final ESTClientSourceProvider sslSocketProvider;

    private class PrintingOutputStream extends OutputStream {
        private final OutputStream tgt;

        public PrintingOutputStream(OutputStream outputStream) {
            this.tgt = outputStream;
        }

        public void write(int i) throws IOException {
            System.out.print(String.valueOf((char) i));
            this.tgt.write(i);
        }
    }

    public DefaultESTClient(ESTClientSourceProvider eSTClientSourceProvider) {
        this.sslSocketProvider = eSTClientSourceProvider;
    }

    private static void writeLine(OutputStream outputStream, String str) throws IOException {
        outputStream.write(str.getBytes());
        outputStream.write(CRLF);
    }

    public ESTResponse doRequest(ESTRequest eSTRequest) throws IOException {
        int i = 15;
        while (true) {
            ESTResponse performRequest = performRequest(eSTRequest);
            ESTRequest redirectURL = redirectURL(performRequest);
            if (redirectURL == null) {
                break;
            }
            i--;
            if (i <= 0) {
                break;
            }
            eSTRequest = redirectURL;
        }
        if (i != 0) {
            return performRequest;
        }
        throw new ESTException("Too many redirects..");
    }

    public ESTResponse performRequest(ESTRequest eSTRequest) throws IOException {
        String str = "Connection";
        Source source = null;
        try {
            OutputStream outputStream;
            StringBuilder stringBuilder;
            String stringBuilder2;
            ESTRequestBuilder eSTRequestBuilder;
            URL url;
            StringBuilder stringBuilder3;
            String[] strArr;
            int i;
            StringBuilder stringBuilder4;
            ESTResponse hijack;
            source = this.sslSocketProvider.makeSource(eSTRequest.getURL().getHost(), eSTRequest.getURL().getPort());
            if (eSTRequest.getListener() != null) {
                eSTRequest = eSTRequest.getListener().onConnection(source, eSTRequest);
            }
            Set asKeySet = Properties.asKeySet("org.bouncycastle.debug.est");
            if (!asKeySet.contains("output")) {
                if (!asKeySet.contains("all")) {
                    outputStream = source.getOutputStream();
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(eSTRequest.getURL().getPath());
                    stringBuilder.append(eSTRequest.getURL().getQuery() == null ? eSTRequest.getURL().getQuery() : "");
                    stringBuilder2 = stringBuilder.toString();
                    eSTRequestBuilder = new ESTRequestBuilder(eSTRequest);
                    if (!eSTRequest.getHeaders().containsKey(str)) {
                        eSTRequestBuilder.addHeader(str, "close");
                    }
                    url = eSTRequest.getURL();
                    eSTRequestBuilder.setHeader("Host", url.getPort() <= -1 ? String.format("%s:%d", new Object[]{url.getHost(), Integer.valueOf(url.getPort())}) : url.getHost());
                    eSTRequest = eSTRequestBuilder.build();
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(eSTRequest.getMethod());
                    stringBuilder3.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                    stringBuilder3.append(stringBuilder2);
                    stringBuilder3.append(" HTTP/1.1");
                    writeLine(outputStream, stringBuilder3.toString());
                    for (Entry entry : eSTRequest.getHeaders().entrySet()) {
                        strArr = (String[]) entry.getValue();
                        for (i = 0; i != strArr.length; i++) {
                            stringBuilder4 = new StringBuilder();
                            stringBuilder4.append((String) entry.getKey());
                            stringBuilder4.append(": ");
                            stringBuilder4.append(strArr[i]);
                            writeLine(outputStream, stringBuilder4.toString());
                        }
                    }
                    outputStream.write(CRLF);
                    outputStream.flush();
                    eSTRequest.writeData(outputStream);
                    outputStream.flush();
                    if (eSTRequest.getHijacker() != null) {
                        return new ESTResponse(eSTRequest, source);
                    }
                    hijack = eSTRequest.getHijacker().hijack(eSTRequest, source);
                    if (source != null && hijack == null) {
                        source.close();
                    }
                    return hijack;
                }
            }
            outputStream = new PrintingOutputStream(source.getOutputStream());
            stringBuilder = new StringBuilder();
            stringBuilder.append(eSTRequest.getURL().getPath());
            if (eSTRequest.getURL().getQuery() == null) {
            }
            stringBuilder.append(eSTRequest.getURL().getQuery() == null ? eSTRequest.getURL().getQuery() : "");
            stringBuilder2 = stringBuilder.toString();
            eSTRequestBuilder = new ESTRequestBuilder(eSTRequest);
            if (eSTRequest.getHeaders().containsKey(str)) {
                eSTRequestBuilder.addHeader(str, "close");
            }
            url = eSTRequest.getURL();
            if (url.getPort() <= -1) {
            }
            eSTRequestBuilder.setHeader("Host", url.getPort() <= -1 ? String.format("%s:%d", new Object[]{url.getHost(), Integer.valueOf(url.getPort())}) : url.getHost());
            eSTRequest = eSTRequestBuilder.build();
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(eSTRequest.getMethod());
            stringBuilder3.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            stringBuilder3.append(stringBuilder2);
            stringBuilder3.append(" HTTP/1.1");
            writeLine(outputStream, stringBuilder3.toString());
            for (Entry entry2 : eSTRequest.getHeaders().entrySet()) {
                strArr = (String[]) entry2.getValue();
                for (i = 0; i != strArr.length; i++) {
                    stringBuilder4 = new StringBuilder();
                    stringBuilder4.append((String) entry2.getKey());
                    stringBuilder4.append(": ");
                    stringBuilder4.append(strArr[i]);
                    writeLine(outputStream, stringBuilder4.toString());
                }
            }
            outputStream.write(CRLF);
            outputStream.flush();
            eSTRequest.writeData(outputStream);
            outputStream.flush();
            if (eSTRequest.getHijacker() != null) {
                return new ESTResponse(eSTRequest, source);
            }
            hijack = eSTRequest.getHijacker().hijack(eSTRequest, source);
            source.close();
            return hijack;
        } catch (Throwable th) {
            if (source != null) {
                source.close();
            }
        }
    }

    protected ESTRequest redirectURL(ESTResponse eSTResponse) throws IOException {
        ESTRequest eSTRequest;
        if (eSTResponse.getStatusCode() < 300 || eSTResponse.getStatusCode() > 399) {
            eSTRequest = null;
        } else {
            StringBuilder stringBuilder;
            switch (eSTResponse.getStatusCode()) {
                case 301:
                case 302:
                case 303:
                case 306:
                case 307:
                    String header = eSTResponse.getHeader("Location");
                    if (!"".equals(header)) {
                        ESTRequestBuilder withURL;
                        ESTRequestBuilder eSTRequestBuilder = new ESTRequestBuilder(eSTResponse.getOriginalRequest());
                        if (header.startsWith("http")) {
                            withURL = eSTRequestBuilder.withURL(new URL(header));
                        } else {
                            URL url = eSTResponse.getOriginalRequest().getURL();
                            withURL = eSTRequestBuilder.withURL(new URL(url.getProtocol(), url.getHost(), url.getPort(), header));
                        }
                        eSTRequest = withURL.build();
                        break;
                    }
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Redirect status type: ");
                    stringBuilder.append(eSTResponse.getStatusCode());
                    stringBuilder.append(" but no location header");
                    throw new ESTException(stringBuilder.toString());
                default:
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Client does not handle http status code: ");
                    stringBuilder.append(eSTResponse.getStatusCode());
                    throw new ESTException(stringBuilder.toString());
            }
        }
        if (eSTRequest != null) {
            eSTResponse.close();
        }
        return eSTRequest;
    }
}
