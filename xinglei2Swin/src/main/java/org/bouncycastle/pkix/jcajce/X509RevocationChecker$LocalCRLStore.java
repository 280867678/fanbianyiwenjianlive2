package org.bouncycastle.pkix.jcajce;

import java.security.cert.CRL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.bouncycastle.jcajce.PKIXCRLStore;
import org.bouncycastle.util.Iterable;
import org.bouncycastle.util.Selector;
import org.bouncycastle.util.Store;

class X509RevocationChecker$LocalCRLStore implements PKIXCRLStore<CRL>, Iterable<CRL> {
    private Collection<CRL> _local;
    final /* synthetic */ X509RevocationChecker this$0;

    public X509RevocationChecker$LocalCRLStore(X509RevocationChecker x509RevocationChecker, Store<CRL> store) {
        this.this$0 = x509RevocationChecker;
        this._local = new ArrayList(store.getMatches(null));
    }

    public Collection<CRL> getMatches(Selector<CRL> selector) {
        if (selector == null) {
            return new ArrayList(this._local);
        }
        Collection arrayList = new ArrayList();
        for (CRL crl : this._local) {
            if (selector.match(crl)) {
                arrayList.add(crl);
            }
        }
        return arrayList;
    }

    public Iterator<CRL> iterator() {
        return getMatches(null).iterator();
    }
}
