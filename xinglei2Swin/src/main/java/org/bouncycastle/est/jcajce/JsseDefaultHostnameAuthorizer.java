package org.bouncycastle.est.jcajce;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSession;
import org.bouncycastle.asn1.x500.AttributeTypeAndValue;
import org.bouncycastle.asn1.x500.RDN;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x500.style.BCStyle;
import org.bouncycastle.est.ESTException;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.Hex;

public class JsseDefaultHostnameAuthorizer implements JsseHostnameAuthorizer {
    private static Logger LOG = Logger.getLogger(JsseDefaultHostnameAuthorizer.class.getName());
    private final Set<String> knownSuffixes;

    public JsseDefaultHostnameAuthorizer(Set<String> set) {
        this.knownSuffixes = set;
    }

    public static boolean isValidNameMatch(String str, String str2, Set<String> set) throws IOException {
        Object obj = "*";
        if (!str2.contains(obj)) {
            return str.equalsIgnoreCase(str2);
        }
        int indexOf = str2.indexOf(42);
        boolean z = false;
        if (indexOf == str2.lastIndexOf(obj) && !str2.contains("..")) {
            if (str2.charAt(str2.length() - 1) != '*') {
                int indexOf2 = str2.indexOf(46, indexOf);
                if (set != null) {
                    if (set.contains(Strings.toLowerCase(str2.substring(indexOf2)))) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Wildcard `");
                        stringBuilder.append(str2);
                        stringBuilder.append("` matches known public suffix.");
                        throw new IOException(stringBuilder.toString());
                    }
                }
                String toLowerCase = Strings.toLowerCase(str2.substring(indexOf + 1));
                str = Strings.toLowerCase(str);
                if (str.equals(toLowerCase) || toLowerCase.length() > str.length()) {
                    return false;
                }
                if (indexOf <= 0) {
                    return str.substring(0, str.length() - toLowerCase.length()).indexOf(46) > 0 ? false : str.endsWith(toLowerCase);
                } else {
                    if (str.startsWith(str2.substring(0, indexOf)) && str.endsWith(toLowerCase) && str.substring(indexOf, str.length() - toLowerCase.length()).indexOf(46) < 0) {
                        z = true;
                    }
                    return z;
                }
            }
        }
        return false;
    }

    public boolean verified(String str, SSLSession sSLSession) throws IOException {
        try {
            return verify(str, (X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(sSLSession.getPeerCertificates()[0].getEncoded())));
        } catch (Throwable e) {
            if (e instanceof ESTException) {
                throw ((ESTException) e);
            }
            throw new ESTException(e.getMessage(), e);
        }
    }

    public boolean verify(String str, X509Certificate x509Certificate) throws IOException {
        try {
            Collection<List> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            int intValue;
            if (subjectAlternativeNames != null) {
                for (List list : subjectAlternativeNames) {
                    intValue = ((Number) list.get(0)).intValue();
                    if (intValue != 2) {
                        if (intValue != 7) {
                            if (LOG.isLoggable(Level.INFO)) {
                                String toHexString = list.get(1) instanceof byte[] ? Hex.toHexString((byte[]) list.get(1)) : list.get(1).toString();
                                Logger logger = LOG;
                                Level level = Level.INFO;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("ignoring type ");
                                stringBuilder.append(intValue);
                                stringBuilder.append(" value = ");
                                stringBuilder.append(toHexString);
                                logger.log(level, stringBuilder.toString());
                            }
                        } else if (InetAddress.getByName(str).equals(InetAddress.getByName(list.get(1).toString()))) {
                            return true;
                        }
                    } else if (isValidNameMatch(str, list.get(1).toString(), this.knownSuffixes)) {
                        return true;
                    }
                }
                return false;
            } else if (x509Certificate.getSubjectX500Principal() == null) {
                return false;
            } else {
                RDN[] rDNs = X500Name.getInstance(x509Certificate.getSubjectX500Principal().getEncoded()).getRDNs();
                for (int length = rDNs.length - 1; length >= 0; length--) {
                    AttributeTypeAndValue[] typesAndValues = rDNs[length].getTypesAndValues();
                    for (intValue = 0; intValue != typesAndValues.length; intValue++) {
                        AttributeTypeAndValue attributeTypeAndValue = typesAndValues[intValue];
                        if (attributeTypeAndValue.getType().equals(BCStyle.CN)) {
                            return isValidNameMatch(str, attributeTypeAndValue.getValue().toString(), this.knownSuffixes);
                        }
                    }
                }
                return false;
            }
        } catch (Throwable e) {
            throw new ESTException(e.getMessage(), e);
        }
    }
}
