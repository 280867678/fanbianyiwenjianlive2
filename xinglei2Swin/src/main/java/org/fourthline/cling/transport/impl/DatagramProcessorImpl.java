package org.fourthline.cling.transport.impl;

import com.slzhibo.library.utils.ConstantUtils;
import java.io.ByteArrayInputStream;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.eclipse.jetty.http.HttpVersions;
import org.fourthline.cling.model.UnsupportedDataException;
import org.fourthline.cling.model.message.IncomingDatagramMessage;
import org.fourthline.cling.model.message.OutgoingDatagramMessage;
import org.fourthline.cling.model.message.UpnpHeaders;
import org.fourthline.cling.model.message.UpnpOperation;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.UpnpRequest.Method;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.transport.spi.DatagramProcessor;
import org.seamless.http.Headers;

public class DatagramProcessorImpl implements DatagramProcessor {
    private static Logger log = Logger.getLogger(DatagramProcessor.class.getName());

    public IncomingDatagramMessage read(InetAddress inetAddress, DatagramPacket datagramPacket) throws UnsupportedDataException {
        try {
            if (log.isLoggable(Level.FINER)) {
                log.finer("===================================== DATAGRAM BEGIN ============================================");
                log.finer(new String(datagramPacket.getData(), "UTF-8"));
                log.finer("-===================================== DATAGRAM END =============================================");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(datagramPacket.getData());
            String[] split = Headers.readLine(byteArrayInputStream).split(ConstantUtils.PLACEHOLDER_STR_ONE);
            if (split[0].startsWith("HTTP/1.")) {
                return readResponseMessage(inetAddress, datagramPacket, byteArrayInputStream, Integer.valueOf(split[1]).intValue(), split[2], split[0]);
            }
            return readRequestMessage(inetAddress, datagramPacket, byteArrayInputStream, split[0], split[2]);
        } catch (InetAddress inetAddress2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Could not parse headers: ");
            stringBuilder.append(inetAddress2);
            throw new UnsupportedDataException(stringBuilder.toString(), inetAddress2, datagramPacket.getData());
        }
    }

    public DatagramPacket write(OutgoingDatagramMessage outgoingDatagramMessage) throws UnsupportedDataException {
        StringBuilder stringBuilder;
        CharSequence stringBuilder2 = new StringBuilder();
        UpnpOperation operation = outgoingDatagramMessage.getOperation();
        String str = "HTTP/1.";
        String str2 = "\r\n";
        if (operation instanceof UpnpRequest) {
            stringBuilder2.append(((UpnpRequest) operation).getHttpMethodName());
            stringBuilder2.append(" * ");
            stringBuilder2.append(str);
            stringBuilder2.append(operation.getHttpMinorVersion());
            stringBuilder2.append(str2);
        } else if (operation instanceof UpnpResponse) {
            UpnpResponse upnpResponse = (UpnpResponse) operation;
            stringBuilder2.append(str);
            stringBuilder2.append(operation.getHttpMinorVersion());
            String str3 = ConstantUtils.PLACEHOLDER_STR_ONE;
            stringBuilder2.append(str3);
            stringBuilder2.append(upnpResponse.getStatusCode());
            stringBuilder2.append(str3);
            stringBuilder2.append(upnpResponse.getStatusMessage());
            stringBuilder2.append(str2);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Message operation is not request or response, don't know how to process: ");
            stringBuilder.append(outgoingDatagramMessage);
            throw new UnsupportedDataException(stringBuilder.toString());
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(stringBuilder2);
        stringBuilder.append(outgoingDatagramMessage.getHeaders().toString());
        stringBuilder.append(str2);
        if (log.isLoggable(Level.FINER)) {
            Logger logger = log;
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Writing message data for: ");
            stringBuilder3.append(outgoingDatagramMessage);
            logger.finer(stringBuilder3.toString());
            String str4 = "---------------------------------------------------------------------------------";
            log.finer(str4);
            log.finer(stringBuilder.toString().substring(0, stringBuilder.length() - 2));
            log.finer(str4);
        }
        try {
            byte[] bytes = stringBuilder.toString().getBytes("US-ASCII");
            Logger logger2 = log;
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("Writing new datagram packet with ");
            stringBuilder4.append(bytes.length);
            stringBuilder4.append(" bytes for: ");
            stringBuilder4.append(outgoingDatagramMessage);
            logger2.fine(stringBuilder4.toString());
            return new DatagramPacket(bytes, bytes.length, outgoingDatagramMessage.getDestinationAddress(), outgoingDatagramMessage.getDestinationPort());
        } catch (OutgoingDatagramMessage outgoingDatagramMessage2) {
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Can't convert message content to US-ASCII: ");
            stringBuilder3.append(outgoingDatagramMessage2.getMessage());
            throw new UnsupportedDataException(stringBuilder3.toString(), outgoingDatagramMessage2, stringBuilder);
        }
    }

    protected IncomingDatagramMessage readRequestMessage(InetAddress inetAddress, DatagramPacket datagramPacket, ByteArrayInputStream byteArrayInputStream, String str, String str2) throws Exception {
        UpnpHeaders upnpHeaders = new UpnpHeaders(byteArrayInputStream);
        byteArrayInputStream = new UpnpRequest(Method.getByHttpName(str));
        byteArrayInputStream.setHttpMinorVersion(str2.toUpperCase(Locale.ROOT).equals(HttpVersions.HTTP_1_1));
        str = new IncomingDatagramMessage(byteArrayInputStream, datagramPacket.getAddress(), datagramPacket.getPort(), inetAddress);
        str.setHeaders(upnpHeaders);
        return str;
    }

    protected IncomingDatagramMessage readResponseMessage(InetAddress inetAddress, DatagramPacket datagramPacket, ByteArrayInputStream byteArrayInputStream, int i, String str, String str2) throws Exception {
        UpnpHeaders upnpHeaders = new UpnpHeaders(byteArrayInputStream);
        byteArrayInputStream = new UpnpResponse(i, str);
        byteArrayInputStream.setHttpMinorVersion(str2.toUpperCase(Locale.ROOT).equals(HttpVersions.HTTP_1_1));
        i = new IncomingDatagramMessage(byteArrayInputStream, datagramPacket.getAddress(), datagramPacket.getPort(), inetAddress);
        i.setHeaders(upnpHeaders);
        return i;
    }
}
