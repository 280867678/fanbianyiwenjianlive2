package org.bouncycastle.jce.provider;

import java.security.cert.CRL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.bouncycastle.jcajce.PKIXCRLStore;
import org.bouncycastle.util.Iterable;
import org.bouncycastle.util.Selector;
import org.bouncycastle.util.Store;

class CrlCache$LocalCRLStore<T extends CRL> implements PKIXCRLStore, Iterable<CRL> {
    private Collection<CRL> _local;

    public CrlCache$LocalCRLStore(Store<CRL> store) {
        this._local = new ArrayList(store.getMatches(null));
    }

    public Collection getMatches(Selector selector) {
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
