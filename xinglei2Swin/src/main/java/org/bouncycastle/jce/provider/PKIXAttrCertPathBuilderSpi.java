package org.bouncycastle.jce.provider;

import java.security.InvalidAlgorithmParameterException;
import java.security.Principal;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathParameters;
import java.security.cert.CertSelector;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.jcajce.PKIXCertStoreSelector;
import org.bouncycastle.jcajce.PKIXExtendedBuilderParameters;
import org.bouncycastle.jcajce.PKIXExtendedBuilderParameters.Builder;
import org.bouncycastle.jcajce.PKIXExtendedParameters;
import org.bouncycastle.jce.exception.ExtCertPathBuilderException;
import org.bouncycastle.util.Store;
import org.bouncycastle.x509.ExtendedPKIXBuilderParameters;
import org.bouncycastle.x509.ExtendedPKIXParameters;
import org.bouncycastle.x509.X509AttributeCertStoreSelector;
import org.bouncycastle.x509.X509AttributeCertificate;
import org.bouncycastle.x509.X509CertStoreSelector;

public class PKIXAttrCertPathBuilderSpi extends CertPathBuilderSpi {
    private Exception certPathException;

    private java.security.cert.CertPathBuilderResult build(org.bouncycastle.x509.X509AttributeCertificate r7, java.security.cert.X509Certificate r8, org.bouncycastle.jcajce.PKIXExtendedBuilderParameters r9, java.util.List r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = "BC";
        r1 = r10.contains(r8);
        r2 = 0;
        if (r1 == 0) goto L_0x000a;
    L_0x0009:
        return r2;
    L_0x000a:
        r1 = r9.getExcludedCerts();
        r1 = r1.contains(r8);
        if (r1 == 0) goto L_0x0015;
    L_0x0014:
        return r2;
    L_0x0015:
        r1 = r9.getMaxPathLength();
        r3 = -1;
        if (r1 == r3) goto L_0x0029;
    L_0x001c:
        r1 = r10.size();
        r1 = r1 + -1;
        r3 = r9.getMaxPathLength();
        if (r1 <= r3) goto L_0x0029;
    L_0x0028:
        return r2;
    L_0x0029:
        r10.add(r8);
        r1 = "X.509";	 Catch:{ Exception -> 0x00ff }
        r1 = java.security.cert.CertificateFactory.getInstance(r1, r0);	 Catch:{ Exception -> 0x00ff }
        r3 = "RFC3281";	 Catch:{ Exception -> 0x00ff }
        r0 = java.security.cert.CertPathValidator.getInstance(r3, r0);	 Catch:{ Exception -> 0x00ff }
        r3 = r9.getBaseParameters();	 Catch:{ AnnotatedException -> 0x00ef }
        r4 = r3.getTrustAnchors();	 Catch:{ AnnotatedException -> 0x00ef }
        r5 = r3.getSigProvider();	 Catch:{ AnnotatedException -> 0x00ef }
        r4 = org.bouncycastle.jce.provider.CertPathValidatorUtilities.isIssuerTrustAnchor(r8, r4, r5);	 Catch:{ AnnotatedException -> 0x00ef }
        if (r4 == 0) goto L_0x0078;
    L_0x004a:
        r7 = r1.generateCertPath(r10);	 Catch:{ Exception -> 0x006f }
        r9 = r0.validate(r7, r9);	 Catch:{ Exception -> 0x0066 }
        r9 = (java.security.cert.PKIXCertPathValidatorResult) r9;	 Catch:{ Exception -> 0x0066 }
        r0 = new java.security.cert.PKIXCertPathBuilderResult;	 Catch:{ AnnotatedException -> 0x00ef }
        r1 = r9.getTrustAnchor();	 Catch:{ AnnotatedException -> 0x00ef }
        r3 = r9.getPolicyTree();	 Catch:{ AnnotatedException -> 0x00ef }
        r9 = r9.getPublicKey();	 Catch:{ AnnotatedException -> 0x00ef }
        r0.<init>(r7, r1, r3, r9);	 Catch:{ AnnotatedException -> 0x00ef }
        return r0;	 Catch:{ AnnotatedException -> 0x00ef }
    L_0x0066:
        r7 = move-exception;	 Catch:{ AnnotatedException -> 0x00ef }
        r9 = new org.bouncycastle.jce.provider.AnnotatedException;	 Catch:{ AnnotatedException -> 0x00ef }
        r0 = "Certification path could not be validated.";	 Catch:{ AnnotatedException -> 0x00ef }
        r9.<init>(r0, r7);	 Catch:{ AnnotatedException -> 0x00ef }
        throw r9;	 Catch:{ AnnotatedException -> 0x00ef }
    L_0x006f:
        r7 = move-exception;	 Catch:{ AnnotatedException -> 0x00ef }
        r9 = new org.bouncycastle.jce.provider.AnnotatedException;	 Catch:{ AnnotatedException -> 0x00ef }
        r0 = "Certification path could not be constructed from certificate list.";	 Catch:{ AnnotatedException -> 0x00ef }
        r9.<init>(r0, r7);	 Catch:{ AnnotatedException -> 0x00ef }
        throw r9;	 Catch:{ AnnotatedException -> 0x00ef }
    L_0x0078:
        r0 = new java.util.ArrayList;	 Catch:{ AnnotatedException -> 0x00ef }
        r0.<init>();	 Catch:{ AnnotatedException -> 0x00ef }
        r1 = r3.getCertificateStores();	 Catch:{ AnnotatedException -> 0x00ef }
        r0.addAll(r1);	 Catch:{ AnnotatedException -> 0x00ef }
        r1 = org.bouncycastle.asn1.x509.Extension.issuerAlternativeName;	 Catch:{ CertificateParsingException -> 0x00e6 }
        r1 = r1.getId();	 Catch:{ CertificateParsingException -> 0x00e6 }
        r1 = r8.getExtensionValue(r1);	 Catch:{ CertificateParsingException -> 0x00e6 }
        r4 = r3.getNamedCertificateStoreMap();	 Catch:{ CertificateParsingException -> 0x00e6 }
        r1 = org.bouncycastle.jce.provider.CertPathValidatorUtilities.getAdditionalStoresFromAltNames(r1, r4);	 Catch:{ CertificateParsingException -> 0x00e6 }
        r0.addAll(r1);	 Catch:{ CertificateParsingException -> 0x00e6 }
        r1 = new java.util.HashSet;	 Catch:{ AnnotatedException -> 0x00ef }
        r1.<init>();	 Catch:{ AnnotatedException -> 0x00ef }
        r3 = r3.getCertStores();	 Catch:{ AnnotatedException -> 0x00dd }
        r0 = org.bouncycastle.jce.provider.CertPathValidatorUtilities.findIssuerCerts(r8, r3, r0);	 Catch:{ AnnotatedException -> 0x00dd }
        r1.addAll(r0);	 Catch:{ AnnotatedException -> 0x00dd }
        r0 = r1.isEmpty();	 Catch:{ AnnotatedException -> 0x00ef }
        if (r0 != 0) goto L_0x00d5;	 Catch:{ AnnotatedException -> 0x00ef }
    L_0x00af:
        r0 = r1.iterator();	 Catch:{ AnnotatedException -> 0x00ef }
    L_0x00b3:
        r1 = r0.hasNext();	 Catch:{ AnnotatedException -> 0x00ef }
        if (r1 == 0) goto L_0x00f9;	 Catch:{ AnnotatedException -> 0x00ef }
    L_0x00b9:
        if (r2 != 0) goto L_0x00f9;	 Catch:{ AnnotatedException -> 0x00ef }
    L_0x00bb:
        r1 = r0.next();	 Catch:{ AnnotatedException -> 0x00ef }
        r1 = (java.security.cert.X509Certificate) r1;	 Catch:{ AnnotatedException -> 0x00ef }
        r3 = r1.getIssuerX500Principal();	 Catch:{ AnnotatedException -> 0x00ef }
        r4 = r1.getSubjectX500Principal();	 Catch:{ AnnotatedException -> 0x00ef }
        r3 = r3.equals(r4);	 Catch:{ AnnotatedException -> 0x00ef }
        if (r3 == 0) goto L_0x00d0;	 Catch:{ AnnotatedException -> 0x00ef }
    L_0x00cf:
        goto L_0x00b3;	 Catch:{ AnnotatedException -> 0x00ef }
    L_0x00d0:
        r2 = r6.build(r7, r1, r9, r10);	 Catch:{ AnnotatedException -> 0x00ef }
        goto L_0x00b3;	 Catch:{ AnnotatedException -> 0x00ef }
    L_0x00d5:
        r7 = new org.bouncycastle.jce.provider.AnnotatedException;	 Catch:{ AnnotatedException -> 0x00ef }
        r9 = "No issuer certificate for certificate in certification path found.";	 Catch:{ AnnotatedException -> 0x00ef }
        r7.<init>(r9);	 Catch:{ AnnotatedException -> 0x00ef }
        throw r7;	 Catch:{ AnnotatedException -> 0x00ef }
    L_0x00dd:
        r7 = move-exception;	 Catch:{ AnnotatedException -> 0x00ef }
        r9 = new org.bouncycastle.jce.provider.AnnotatedException;	 Catch:{ AnnotatedException -> 0x00ef }
        r0 = "Cannot find issuer certificate for certificate in certification path.";	 Catch:{ AnnotatedException -> 0x00ef }
        r9.<init>(r0, r7);	 Catch:{ AnnotatedException -> 0x00ef }
        throw r9;	 Catch:{ AnnotatedException -> 0x00ef }
    L_0x00e6:
        r7 = move-exception;	 Catch:{ AnnotatedException -> 0x00ef }
        r9 = new org.bouncycastle.jce.provider.AnnotatedException;	 Catch:{ AnnotatedException -> 0x00ef }
        r0 = "No additional X.509 stores can be added from certificate locations.";	 Catch:{ AnnotatedException -> 0x00ef }
        r9.<init>(r0, r7);	 Catch:{ AnnotatedException -> 0x00ef }
        throw r9;	 Catch:{ AnnotatedException -> 0x00ef }
    L_0x00ef:
        r7 = move-exception;
        r9 = new org.bouncycastle.jce.provider.AnnotatedException;
        r0 = "No valid certification path could be build.";
        r9.<init>(r0, r7);
        r6.certPathException = r9;
    L_0x00f9:
        if (r2 != 0) goto L_0x00fe;
    L_0x00fb:
        r10.remove(r8);
    L_0x00fe:
        return r2;
    L_0x00ff:
        r7 = new java.lang.RuntimeException;
        r8 = "Exception creating support classes.";
        r7.<init>(r8);
        goto L_0x0108;
    L_0x0107:
        throw r7;
    L_0x0108:
        goto L_0x0107;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.PKIXAttrCertPathBuilderSpi.build(org.bouncycastle.x509.X509AttributeCertificate, java.security.cert.X509Certificate, org.bouncycastle.jcajce.PKIXExtendedBuilderParameters, java.util.List):java.security.cert.CertPathBuilderResult");
    }

    protected static Collection findCertificates(X509AttributeCertStoreSelector x509AttributeCertStoreSelector, List list) throws AnnotatedException {
        Collection hashSet = new HashSet();
        for (Object next : list) {
            if (next instanceof Store) {
                try {
                    hashSet.addAll(((Store) next).getMatches(x509AttributeCertStoreSelector));
                } catch (Throwable e) {
                    throw new AnnotatedException("Problem while picking certificates from X.509 store.", e);
                }
            }
        }
        return hashSet;
    }

    public CertPathBuilderResult engineBuild(CertPathParameters certPathParameters) throws CertPathBuilderException, InvalidAlgorithmParameterException {
        PKIXExtendedBuilderParameters build;
        Throwable e;
        boolean z = certPathParameters instanceof PKIXBuilderParameters;
        if (!(z || (certPathParameters instanceof ExtendedPKIXBuilderParameters))) {
            if (!(certPathParameters instanceof PKIXExtendedBuilderParameters)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Parameters must be an instance of ");
                stringBuilder.append(PKIXBuilderParameters.class.getName());
                stringBuilder.append(" or ");
                stringBuilder.append(PKIXExtendedBuilderParameters.class.getName());
                stringBuilder.append(".");
                throw new InvalidAlgorithmParameterException(stringBuilder.toString());
            }
        }
        List arrayList = new ArrayList();
        if (z) {
            Builder builder = new Builder((PKIXBuilderParameters) certPathParameters);
            if (certPathParameters instanceof ExtendedPKIXParameters) {
                ExtendedPKIXBuilderParameters extendedPKIXBuilderParameters = (ExtendedPKIXBuilderParameters) certPathParameters;
                builder.addExcludedCerts(extendedPKIXBuilderParameters.getExcludedCerts());
                builder.setMaxPathLength(extendedPKIXBuilderParameters.getMaxPathLength());
                arrayList = extendedPKIXBuilderParameters.getStores();
            }
            build = builder.build();
        } else {
            build = (PKIXExtendedBuilderParameters) certPathParameters;
        }
        List arrayList2 = new ArrayList();
        PKIXExtendedParameters baseParameters = build.getBaseParameters();
        PKIXCertStoreSelector targetConstraints = baseParameters.getTargetConstraints();
        if (targetConstraints instanceof X509AttributeCertStoreSelector) {
            try {
                Collection findCertificates = findCertificates((X509AttributeCertStoreSelector) targetConstraints, arrayList);
                if (findCertificates.isEmpty()) {
                    throw new CertPathBuilderException("No attribute certificate found matching targetConstraints.");
                }
                CertPathBuilderResult certPathBuilderResult = null;
                Iterator it = findCertificates.iterator();
                while (it.hasNext() && certPathBuilderResult == null) {
                    X509AttributeCertificate x509AttributeCertificate = (X509AttributeCertificate) it.next();
                    CertSelector x509CertStoreSelector = new X509CertStoreSelector();
                    Principal[] principals = x509AttributeCertificate.getIssuer().getPrincipals();
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    int i = 0;
                    while (i < principals.length) {
                        try {
                            if (principals[i] instanceof X500Principal) {
                                x509CertStoreSelector.setSubject(((X500Principal) principals[i]).getEncoded());
                            }
                            PKIXCertStoreSelector build2 = new PKIXCertStoreSelector.Builder(x509CertStoreSelector).build();
                            CertPathValidatorUtilities.findCertificates(linkedHashSet, build2, baseParameters.getCertStores());
                            CertPathValidatorUtilities.findCertificates(linkedHashSet, build2, baseParameters.getCertificateStores());
                            i++;
                        } catch (Throwable e2) {
                            throw new ExtCertPathBuilderException("Public key certificate for attribute certificate cannot be searched.", e2);
                        } catch (Throwable e22) {
                            throw new ExtCertPathBuilderException("cannot encode X500Principal.", e22);
                        }
                    }
                    if (linkedHashSet.isEmpty()) {
                        throw new CertPathBuilderException("Public key certificate for attribute certificate cannot be found.");
                    }
                    Iterator it2 = linkedHashSet.iterator();
                    while (it2.hasNext() && r3 == null) {
                        certPathBuilderResult = build(x509AttributeCertificate, (X509Certificate) it2.next(), build, arrayList2);
                    }
                }
                if (certPathBuilderResult == null) {
                    e22 = this.certPathException;
                    if (e22 != null) {
                        throw new ExtCertPathBuilderException("Possible certificate chain could not be validated.", e22);
                    }
                }
                if (certPathBuilderResult == null) {
                    if (this.certPathException == null) {
                        throw new CertPathBuilderException("Unable to find certificate chain.");
                    }
                }
                return certPathBuilderResult;
            } catch (Throwable e222) {
                throw new ExtCertPathBuilderException("Error finding target attribute certificate.", e222);
            }
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("TargetConstraints must be an instance of ");
        stringBuilder.append(X509AttributeCertStoreSelector.class.getName());
        stringBuilder.append(" for ");
        stringBuilder.append(PKIXAttrCertPathBuilderSpi.class.getName());
        stringBuilder.append(" class.");
        throw new CertPathBuilderException(stringBuilder.toString());
    }
}
