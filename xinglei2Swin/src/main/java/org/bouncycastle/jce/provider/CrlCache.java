package org.bouncycastle.jce.provider;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URI;
import java.security.cert.CRLException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509CRL;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Hashtable;
import java.util.Map;
import java.util.WeakHashMap;
import javax.naming.NamingException;
import javax.naming.directory.InitialDirContext;
import org.bouncycastle.jcajce.PKIXCRLStore;
import org.bouncycastle.util.CollectionStore;

class CrlCache {
    private static final int DEFAULT_TIMEOUT = 15000;
    private static Map<URI, WeakReference<PKIXCRLStore>> cache = Collections.synchronizedMap(new WeakHashMap());

    CrlCache() {
    }

    static synchronized PKIXCRLStore getCrl(CertificateFactory certificateFactory, Date date, URI uri) throws IOException, CRLException {
        synchronized (CrlCache.class) {
            WeakReference weakReference = (WeakReference) cache.get(uri);
            PKIXCRLStore pKIXCRLStore = weakReference != null ? (PKIXCRLStore) weakReference.get() : null;
            if (pKIXCRLStore != null) {
                Object obj = null;
                for (X509CRL nextUpdate : pKIXCRLStore.getMatches(null)) {
                    Date nextUpdate2 = nextUpdate.getNextUpdate();
                    if (nextUpdate2 != null && nextUpdate2.before(date)) {
                        obj = 1;
                        break;
                    }
                }
                if (obj == null) {
                    return pKIXCRLStore;
                }
            }
            PKIXCRLStore crlCache$LocalCRLStore = new CrlCache$LocalCRLStore(new CollectionStore(uri.getScheme().equals("ldap") ? getCrlsFromLDAP(certificateFactory, uri) : getCrls(certificateFactory, uri)));
            cache.put(uri, new WeakReference(crlCache$LocalCRLStore));
            return crlCache$LocalCRLStore;
        }
    }

    private static Collection getCrls(CertificateFactory certificateFactory, URI uri) throws IOException, CRLException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) uri.toURL().openConnection();
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(15000);
        InputStream inputStream = httpURLConnection.getInputStream();
        Collection generateCRLs = certificateFactory.generateCRLs(inputStream);
        inputStream.close();
        return generateCRLs;
    }

    private static Collection getCrlsFromLDAP(CertificateFactory certificateFactory, URI uri) throws IOException, CRLException {
        Object hashtable = new Hashtable();
        hashtable.put("java.naming.factory.initial", "com.sun.jndi.ldap.LdapCtxFactory");
        hashtable.put("java.naming.provider.url", uri.toString());
        try {
            byte[] bArr = (byte[]) new InitialDirContext(hashtable).getAttributes("").get("certificateRevocationList;binary").get();
            if (bArr != null && bArr.length != 0) {
                return certificateFactory.generateCRLs(new ByteArrayInputStream(bArr));
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("no CRL returned from: ");
            stringBuilder.append(uri);
            throw new CRLException(stringBuilder.toString());
        } catch (NamingException e) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("issue connecting to: ");
            stringBuilder2.append(uri.toString());
            throw new CRLException(stringBuilder2.toString(), e);
        }
    }
}
