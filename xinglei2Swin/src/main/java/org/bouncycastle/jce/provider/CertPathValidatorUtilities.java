package org.bouncycastle.jce.provider;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.cert.CRLSelector;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertStore;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.PolicyQualifierInfo;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAPublicKeySpec;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Enumerated;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1OutputStream;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x500.style.RFC4519Style;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.DistributionPoint;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.PolicyInformation;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.jcajce.PKIXCRLStoreSelector.Builder;
import org.bouncycastle.jcajce.PKIXCertRevocationCheckerParameters;
import org.bouncycastle.jcajce.PKIXCertStore;
import org.bouncycastle.jcajce.PKIXCertStoreSelector;
import org.bouncycastle.jcajce.PKIXExtendedBuilderParameters;
import org.bouncycastle.jcajce.PKIXExtendedParameters;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.exception.ExtCertPathBuilderException;
import org.bouncycastle.jce.exception.ExtCertPathValidatorException;
import org.bouncycastle.util.Store;
import org.bouncycastle.x509.X509AttributeCertificate;

class CertPathValidatorUtilities {
    protected static final String ANY_POLICY = "2.5.29.32.0";
    protected static final String AUTHORITY_KEY_IDENTIFIER = Extension.authorityKeyIdentifier.getId();
    protected static final String BASIC_CONSTRAINTS = Extension.basicConstraints.getId();
    protected static final String CERTIFICATE_POLICIES = Extension.certificatePolicies.getId();
    protected static final String CRL_DISTRIBUTION_POINTS = Extension.cRLDistributionPoints.getId();
    protected static final String CRL_NUMBER = Extension.cRLNumber.getId();
    protected static final int CRL_SIGN = 6;
    protected static final String DELTA_CRL_INDICATOR = Extension.deltaCRLIndicator.getId();
    protected static final String FRESHEST_CRL = Extension.freshestCRL.getId();
    protected static final String INHIBIT_ANY_POLICY = Extension.inhibitAnyPolicy.getId();
    protected static final String ISSUING_DISTRIBUTION_POINT = Extension.issuingDistributionPoint.getId();
    protected static final int KEY_CERT_SIGN = 5;
    protected static final String KEY_USAGE = Extension.keyUsage.getId();
    protected static final String NAME_CONSTRAINTS = Extension.nameConstraints.getId();
    protected static final String POLICY_CONSTRAINTS = Extension.policyConstraints.getId();
    protected static final String POLICY_MAPPINGS = Extension.policyMappings.getId();
    protected static final String SUBJECT_ALTERNATIVE_NAME = Extension.subjectAlternativeName.getId();
    protected static final String[] crlReasons = new String[]{"unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", "unknown", "removeFromCRL", "privilegeWithdrawn", "aACompromise"};

    CertPathValidatorUtilities() {
    }

    static void checkCRLsNotEmpty(PKIXCertRevocationCheckerParameters pKIXCertRevocationCheckerParameters, Set set, Object obj) throws RecoverableCertPathValidatorException {
        if (set.isEmpty()) {
            String str = "\"";
            String str2 = "No CRLs found for issuer \"";
            StringBuilder stringBuilder;
            if (obj instanceof X509AttributeCertificate) {
                X509AttributeCertificate x509AttributeCertificate = (X509AttributeCertificate) obj;
                stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(x509AttributeCertificate.getIssuer().getPrincipals()[0]);
                stringBuilder.append(str);
                throw new RecoverableCertPathValidatorException(stringBuilder.toString(), null, pKIXCertRevocationCheckerParameters.getCertPath(), pKIXCertRevocationCheckerParameters.getIndex());
            }
            X509Certificate x509Certificate = (X509Certificate) obj;
            stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(RFC4519Style.INSTANCE.toString(PrincipalUtils.getIssuerPrincipal(x509Certificate)));
            stringBuilder.append(str);
            throw new RecoverableCertPathValidatorException(stringBuilder.toString(), null, pKIXCertRevocationCheckerParameters.getCertPath(), pKIXCertRevocationCheckerParameters.getIndex());
        }
    }

    protected static void findCertificates(LinkedHashSet linkedHashSet, PKIXCertStoreSelector pKIXCertStoreSelector, List list) throws AnnotatedException {
        for (Object next : list) {
            if (next instanceof Store) {
                try {
                    linkedHashSet.addAll(((Store) next).getMatches(pKIXCertStoreSelector));
                } catch (Throwable e) {
                    throw new AnnotatedException("Problem while picking certificates from X.509 store.", e);
                }
            }
            try {
                linkedHashSet.addAll(PKIXCertStoreSelector.getCertificates(pKIXCertStoreSelector, (CertStore) next));
            } catch (Throwable e2) {
                throw new AnnotatedException("Problem while picking certificates from certificate store.", e2);
            }
        }
    }

    static java.util.Collection findIssuerCerts(java.security.cert.X509Certificate r2, java.util.List<java.security.cert.CertStore> r3, java.util.List<org.bouncycastle.jcajce.PKIXCertStore> r4) throws org.bouncycastle.jce.provider.AnnotatedException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.security.cert.X509CertSelector;
        r0.<init>();
        r1 = org.bouncycastle.jce.provider.PrincipalUtils.getIssuerPrincipal(r2);	 Catch:{ Exception -> 0x0054 }
        r1 = r1.getEncoded();	 Catch:{ Exception -> 0x0054 }
        r0.setSubject(r1);	 Catch:{ Exception -> 0x0054 }
        r1 = AUTHORITY_KEY_IDENTIFIER;	 Catch:{ Exception -> 0x0036 }
        r2 = r2.getExtensionValue(r1);	 Catch:{ Exception -> 0x0036 }
        if (r2 == 0) goto L_0x0036;	 Catch:{ Exception -> 0x0036 }
    L_0x0018:
        r2 = org.bouncycastle.asn1.ASN1OctetString.getInstance(r2);	 Catch:{ Exception -> 0x0036 }
        r2 = r2.getOctets();	 Catch:{ Exception -> 0x0036 }
        r2 = org.bouncycastle.asn1.x509.AuthorityKeyIdentifier.getInstance(r2);	 Catch:{ Exception -> 0x0036 }
        r2 = r2.getKeyIdentifier();	 Catch:{ Exception -> 0x0036 }
        if (r2 == 0) goto L_0x0036;	 Catch:{ Exception -> 0x0036 }
    L_0x002a:
        r1 = new org.bouncycastle.asn1.DEROctetString;	 Catch:{ Exception -> 0x0036 }
        r1.<init>(r2);	 Catch:{ Exception -> 0x0036 }
        r2 = r1.getEncoded();	 Catch:{ Exception -> 0x0036 }
        r0.setSubjectKeyIdentifier(r2);	 Catch:{ Exception -> 0x0036 }
    L_0x0036:
        r2 = new org.bouncycastle.jcajce.PKIXCertStoreSelector$Builder;
        r2.<init>(r0);
        r2 = r2.build();
        r0 = new java.util.LinkedHashSet;
        r0.<init>();
        findCertificates(r0, r2, r3);	 Catch:{ AnnotatedException -> 0x004b }
        findCertificates(r0, r2, r4);	 Catch:{ AnnotatedException -> 0x004b }
        return r0;
    L_0x004b:
        r2 = move-exception;
        r3 = new org.bouncycastle.jce.provider.AnnotatedException;
        r4 = "Issuer certificate cannot be searched.";
        r3.<init>(r4, r2);
        throw r3;
    L_0x0054:
        r2 = move-exception;
        r3 = new org.bouncycastle.jce.provider.AnnotatedException;
        r4 = "Subject criteria for certificate selector to find issuer certificate could not be set.";
        r3.<init>(r4, r2);
        throw r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.CertPathValidatorUtilities.findIssuerCerts(java.security.cert.X509Certificate, java.util.List, java.util.List):java.util.Collection");
    }

    static Collection findTargets(PKIXExtendedBuilderParameters pKIXExtendedBuilderParameters) throws CertPathBuilderException {
        PKIXExtendedParameters baseParameters = pKIXExtendedBuilderParameters.getBaseParameters();
        PKIXCertStoreSelector targetConstraints = baseParameters.getTargetConstraints();
        Collection linkedHashSet = new LinkedHashSet();
        try {
            findCertificates(linkedHashSet, targetConstraints, baseParameters.getCertificateStores());
            findCertificates(linkedHashSet, targetConstraints, baseParameters.getCertStores());
            if (!linkedHashSet.isEmpty()) {
                return linkedHashSet;
            }
            Certificate certificate = targetConstraints.getCertificate();
            if (certificate != null) {
                return Collections.singleton(certificate);
            }
            throw new CertPathBuilderException("No certificate found matching targetConstraints.");
        } catch (Throwable e) {
            throw new ExtCertPathBuilderException("Error finding target certificate.", e);
        }
    }

    protected static TrustAnchor findTrustAnchor(X509Certificate x509Certificate, Set set) throws AnnotatedException {
        return findTrustAnchor(x509Certificate, set, null);
    }

    protected static java.security.cert.TrustAnchor findTrustAnchor(java.security.cert.X509Certificate r8, java.util.Set r9, java.lang.String r10) throws org.bouncycastle.jce.provider.AnnotatedException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.security.cert.X509CertSelector;
        r0.<init>();
        r1 = r8.getIssuerX500Principal();
        r0.setSubject(r1);
        r9 = r9.iterator();
        r2 = 0;
        r3 = r2;
        r4 = r3;
        r5 = r4;
        r6 = r5;
    L_0x0015:
        r7 = r9.hasNext();
        if (r7 == 0) goto L_0x007a;
    L_0x001b:
        if (r3 != 0) goto L_0x007a;
    L_0x001d:
        r3 = r9.next();
        r3 = (java.security.cert.TrustAnchor) r3;
        r7 = r3.getTrustedCert();
        if (r7 == 0) goto L_0x003c;
    L_0x0029:
        r7 = r3.getTrustedCert();
        r7 = r0.match(r7);
        if (r7 == 0) goto L_0x006f;
    L_0x0033:
        r6 = r3.getTrustedCert();
        r6 = r6.getPublicKey();
        goto L_0x0070;
    L_0x003c:
        r7 = r3.getCA();
        if (r7 == 0) goto L_0x006f;
    L_0x0042:
        r7 = r3.getCAName();
        if (r7 == 0) goto L_0x006f;
    L_0x0048:
        r7 = r3.getCAPublicKey();
        if (r7 == 0) goto L_0x006f;
    L_0x004e:
        if (r5 != 0) goto L_0x0058;
    L_0x0050:
        r5 = r1.getEncoded();
        r5 = org.bouncycastle.asn1.x500.X500Name.getInstance(r5);
    L_0x0058:
        r7 = r3.getCA();	 Catch:{ IllegalArgumentException -> 0x006f }
        r7 = r7.getEncoded();	 Catch:{ IllegalArgumentException -> 0x006f }
        r7 = org.bouncycastle.asn1.x500.X500Name.getInstance(r7);	 Catch:{ IllegalArgumentException -> 0x006f }
        r7 = r5.equals(r7);	 Catch:{ IllegalArgumentException -> 0x006f }
        if (r7 == 0) goto L_0x006f;	 Catch:{ IllegalArgumentException -> 0x006f }
    L_0x006a:
        r6 = r3.getCAPublicKey();	 Catch:{ IllegalArgumentException -> 0x006f }
        goto L_0x0070;
    L_0x006f:
        r3 = r2;
    L_0x0070:
        if (r6 == 0) goto L_0x0015;
    L_0x0072:
        verifyX509Certificate(r8, r6, r10);	 Catch:{ Exception -> 0x0076 }
        goto L_0x0015;
    L_0x0076:
        r4 = move-exception;
        r3 = r2;
        r6 = r3;
        goto L_0x0015;
    L_0x007a:
        if (r3 != 0) goto L_0x0087;
    L_0x007c:
        if (r4 != 0) goto L_0x007f;
    L_0x007e:
        goto L_0x0087;
    L_0x007f:
        r8 = new org.bouncycastle.jce.provider.AnnotatedException;
        r9 = "TrustAnchor found but certificate validation failed.";
        r8.<init>(r9, r4);
        throw r8;
    L_0x0087:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.CertPathValidatorUtilities.findTrustAnchor(java.security.cert.X509Certificate, java.util.Set, java.lang.String):java.security.cert.TrustAnchor");
    }

    static List<PKIXCertStore> getAdditionalStoresFromAltNames(byte[] bArr, Map<GeneralName, PKIXCertStore> map) throws CertificateParsingException {
        if (bArr == null) {
            return Collections.EMPTY_LIST;
        }
        GeneralName[] names = GeneralNames.getInstance(ASN1OctetString.getInstance(bArr).getOctets()).getNames();
        List<PKIXCertStore> arrayList = new ArrayList();
        for (int i = 0; i != names.length; i++) {
            PKIXCertStore pKIXCertStore = (PKIXCertStore) map.get(names[i]);
            if (pKIXCertStore != null) {
                arrayList.add(pKIXCertStore);
            }
        }
        return arrayList;
    }

    static java.util.List<org.bouncycastle.jcajce.PKIXCRLStore> getAdditionalStoresFromCRLDistributionPoint(org.bouncycastle.asn1.x509.CRLDistPoint r7, java.util.Map<org.bouncycastle.asn1.x509.GeneralName, org.bouncycastle.jcajce.PKIXCRLStore> r8, java.util.Date r9, org.bouncycastle.jcajce.util.JcaJceHelper r10) throws org.bouncycastle.jce.provider.AnnotatedException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r7 != 0) goto L_0x0005;
    L_0x0002:
        r7 = java.util.Collections.EMPTY_LIST;
        return r7;
    L_0x0005:
        r7 = r7.getDistributionPoints();	 Catch:{ Exception -> 0x00bf }
        r0 = new java.util.ArrayList;
        r0.<init>();
        r1 = 0;
        r2 = 0;
    L_0x0010:
        r3 = r7.length;
        if (r2 >= r3) goto L_0x0044;
    L_0x0013:
        r3 = r7[r2];
        r3 = r3.getDistributionPoint();
        if (r3 == 0) goto L_0x0041;
    L_0x001b:
        r4 = r3.getType();
        if (r4 != 0) goto L_0x0041;
    L_0x0021:
        r3 = r3.getName();
        r3 = org.bouncycastle.asn1.x509.GeneralNames.getInstance(r3);
        r3 = r3.getNames();
        r4 = 0;
    L_0x002e:
        r5 = r3.length;
        if (r4 >= r5) goto L_0x0041;
    L_0x0031:
        r5 = r3[r4];
        r5 = r8.get(r5);
        r5 = (org.bouncycastle.jcajce.PKIXCRLStore) r5;
        if (r5 == 0) goto L_0x003e;
    L_0x003b:
        r0.add(r5);
    L_0x003e:
        r4 = r4 + 1;
        goto L_0x002e;
    L_0x0041:
        r2 = r2 + 1;
        goto L_0x0010;
    L_0x0044:
        r8 = r0.isEmpty();
        if (r8 == 0) goto L_0x00be;
    L_0x004a:
        r8 = "org.bouncycastle.x509.enableCRLDP";
        r8 = org.bouncycastle.util.Properties.isOverrideSet(r8);
        if (r8 == 0) goto L_0x00be;
    L_0x0052:
        r8 = "X.509";	 Catch:{ Exception -> 0x00a2 }
        r8 = r10.createCertificateFactory(r8);	 Catch:{ Exception -> 0x00a2 }
        r10 = 0;
    L_0x0059:
        r2 = r7.length;
        if (r10 >= r2) goto L_0x00be;
    L_0x005c:
        r2 = r7[r10];
        r2 = r2.getDistributionPoint();
        if (r2 == 0) goto L_0x009f;
    L_0x0064:
        r3 = r2.getType();
        if (r3 != 0) goto L_0x009f;
    L_0x006a:
        r2 = r2.getName();
        r2 = org.bouncycastle.asn1.x509.GeneralNames.getInstance(r2);
        r2 = r2.getNames();
        r3 = 0;
    L_0x0077:
        r4 = r2.length;
        if (r3 >= r4) goto L_0x009f;
    L_0x007a:
        r4 = r2[r10];
        r5 = r4.getTagNo();
        r6 = 6;
        if (r5 != r6) goto L_0x009c;
    L_0x0083:
        r5 = new java.net.URI;	 Catch:{ Exception -> 0x009c }
        r4 = r4.getName();	 Catch:{ Exception -> 0x009c }
        r4 = (org.bouncycastle.asn1.ASN1String) r4;	 Catch:{ Exception -> 0x009c }
        r4 = r4.getString();	 Catch:{ Exception -> 0x009c }
        r5.<init>(r4);	 Catch:{ Exception -> 0x009c }
        r4 = org.bouncycastle.jce.provider.CrlCache.getCrl(r8, r9, r5);	 Catch:{ Exception -> 0x009c }
        if (r4 == 0) goto L_0x009f;	 Catch:{ Exception -> 0x009c }
    L_0x0098:
        r0.add(r4);	 Catch:{ Exception -> 0x009c }
        goto L_0x009f;
    L_0x009c:
        r3 = r3 + 1;
        goto L_0x0077;
    L_0x009f:
        r10 = r10 + 1;
        goto L_0x0059;
    L_0x00a2:
        r7 = move-exception;
        r8 = new org.bouncycastle.jce.provider.AnnotatedException;
        r9 = new java.lang.StringBuilder;
        r9.<init>();
        r10 = "cannot create certificate factory: ";
        r9.append(r10);
        r10 = r7.getMessage();
        r9.append(r10);
        r9 = r9.toString();
        r8.<init>(r9, r7);
        throw r8;
    L_0x00be:
        return r0;
    L_0x00bf:
        r7 = move-exception;
        r8 = new org.bouncycastle.jce.provider.AnnotatedException;
        r9 = "Distribution points could not be read.";
        r8.<init>(r9, r7);
        goto L_0x00c9;
    L_0x00c8:
        throw r8;
    L_0x00c9:
        goto L_0x00c8;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.CertPathValidatorUtilities.getAdditionalStoresFromCRLDistributionPoint(org.bouncycastle.asn1.x509.CRLDistPoint, java.util.Map, java.util.Date, org.bouncycastle.jcajce.util.JcaJceHelper):java.util.List<org.bouncycastle.jcajce.PKIXCRLStore>");
    }

    protected static AlgorithmIdentifier getAlgorithmIdentifier(PublicKey publicKey) throws CertPathValidatorException {
        try {
            return SubjectPublicKeyInfo.getInstance(publicKey.getEncoded()).getAlgorithm();
        } catch (Throwable e) {
            throw new ExtCertPathValidatorException("Subject public key cannot be decoded.", e);
        }
    }

    protected static void getCRLIssuersFromDistributionPoint(DistributionPoint distributionPoint, Collection collection, X509CRLSelector x509CRLSelector) throws AnnotatedException {
        List<X500Name> arrayList = new ArrayList();
        if (distributionPoint.getCRLIssuer() != null) {
            GeneralName[] names = distributionPoint.getCRLIssuer().getNames();
            for (int i = 0; i < names.length; i++) {
                if (names[i].getTagNo() == 4) {
                    try {
                        arrayList.add(X500Name.getInstance(names[i].getName().toASN1Primitive().getEncoded()));
                    } catch (Throwable e) {
                        throw new AnnotatedException("CRL issuer information from distribution point cannot be decoded.", e);
                    }
                }
            }
        } else if (distributionPoint.getDistributionPoint() != null) {
            for (Object add : collection) {
                arrayList.add(add);
            }
        } else {
            throw new AnnotatedException("CRL issuer is omitted from distribution point but no distributionPoint field present.");
        }
        for (X500Name encoded : arrayList) {
            try {
                x509CRLSelector.addIssuerName(encoded.getEncoded());
            } catch (Throwable e2) {
                throw new AnnotatedException("Cannot decode CRL issuer information.", e2);
            }
        }
    }

    protected static void getCertStatus(Date date, X509CRL x509crl, Object obj, CertStatus certStatus) throws AnnotatedException {
        try {
            X509CRLEntry revokedCertificate;
            if (X509CRLObject.isIndirectCRL(x509crl)) {
                revokedCertificate = x509crl.getRevokedCertificate(getSerialNumber(obj));
                if (revokedCertificate != null) {
                    X500Principal certificateIssuer = revokedCertificate.getCertificateIssuer();
                    if (!PrincipalUtils.getEncodedIssuerPrincipal(obj).equals(certificateIssuer == null ? PrincipalUtils.getIssuerPrincipal(x509crl) : PrincipalUtils.getX500Name(certificateIssuer))) {
                        return;
                    }
                }
                return;
            } else if (PrincipalUtils.getEncodedIssuerPrincipal(obj).equals(PrincipalUtils.getIssuerPrincipal(x509crl))) {
                revokedCertificate = x509crl.getRevokedCertificate(getSerialNumber(obj));
                if (revokedCertificate == null) {
                    return;
                }
            } else {
                return;
            }
            ASN1Enumerated aSN1Enumerated = null;
            if (revokedCertificate.hasExtensions()) {
                if (revokedCertificate.hasUnsupportedCriticalExtension()) {
                    throw new AnnotatedException("CRL entry has unsupported critical extensions.");
                }
                try {
                    aSN1Enumerated = ASN1Enumerated.getInstance(getExtensionValue(revokedCertificate, Extension.reasonCode.getId()));
                } catch (Throwable e) {
                    throw new AnnotatedException("Reason code CRL entry extension could not be decoded.", e);
                }
            }
            int intValueExact = aSN1Enumerated == null ? 0 : aSN1Enumerated.intValueExact();
            if (date.getTime() >= revokedCertificate.getRevocationDate().getTime() || intValueExact == 0 || intValueExact == 1 || intValueExact == 2 || intValueExact == 10) {
                certStatus.setCertStatus(intValueExact);
                certStatus.setRevocationDate(revokedCertificate.getRevocationDate());
            }
        } catch (Throwable e2) {
            throw new AnnotatedException("Failed check for indirect CRL.", e2);
        }
    }

    protected static Set getCompleteCRLs(PKIXCertRevocationCheckerParameters pKIXCertRevocationCheckerParameters, DistributionPoint distributionPoint, Object obj, PKIXExtendedParameters pKIXExtendedParameters, Date date) throws AnnotatedException, RecoverableCertPathValidatorException {
        CRLSelector x509CRLSelector = new X509CRLSelector();
        try {
            Collection hashSet = new HashSet();
            hashSet.add(PrincipalUtils.getEncodedIssuerPrincipal(obj));
            getCRLIssuersFromDistributionPoint(distributionPoint, hashSet, x509CRLSelector);
            if (obj instanceof X509Certificate) {
                x509CRLSelector.setCertificateChecking((X509Certificate) obj);
            }
            Set findCRLs = PKIXCRLUtil.findCRLs(new Builder(x509CRLSelector).setCompleteCRLEnabled(true).build(), date, pKIXExtendedParameters.getCertStores(), pKIXExtendedParameters.getCRLStores());
            checkCRLsNotEmpty(pKIXCertRevocationCheckerParameters, findCRLs, obj);
            return findCRLs;
        } catch (Throwable e) {
            throw new AnnotatedException("Could not get issuer information from distribution point.", e);
        }
    }

    protected static java.util.Set getDeltaCRLs(java.util.Date r7, java.security.cert.X509CRL r8, java.util.List<java.security.cert.CertStore> r9, java.util.List<org.bouncycastle.jcajce.PKIXCRLStore> r10, org.bouncycastle.jcajce.util.JcaJceHelper r11) throws org.bouncycastle.jce.provider.AnnotatedException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new java.security.cert.X509CRLSelector;
        r0.<init>();
        r1 = org.bouncycastle.jce.provider.PrincipalUtils.getIssuerPrincipal(r8);	 Catch:{ IOException -> 0x010f }
        r1 = r1.getEncoded();	 Catch:{ IOException -> 0x010f }
        r0.addIssuerName(r1);	 Catch:{ IOException -> 0x010f }
        r1 = CRL_NUMBER;	 Catch:{ Exception -> 0x0106 }
        r1 = getExtensionValue(r8, r1);	 Catch:{ Exception -> 0x0106 }
        r2 = 0;	 Catch:{ Exception -> 0x0106 }
        if (r1 == 0) goto L_0x0022;	 Catch:{ Exception -> 0x0106 }
    L_0x0019:
        r1 = org.bouncycastle.asn1.ASN1Integer.getInstance(r1);	 Catch:{ Exception -> 0x0106 }
        r1 = r1.getPositiveValue();	 Catch:{ Exception -> 0x0106 }
        goto L_0x0023;
    L_0x0022:
        r1 = r2;
    L_0x0023:
        r3 = ISSUING_DISTRIBUTION_POINT;	 Catch:{ Exception -> 0x00fd }
        r8 = r8.getExtensionValue(r3);	 Catch:{ Exception -> 0x00fd }
        if (r1 != 0) goto L_0x002c;
    L_0x002b:
        goto L_0x0036;
    L_0x002c:
        r2 = 1;
        r2 = java.math.BigInteger.valueOf(r2);
        r2 = r1.add(r2);
    L_0x0036:
        r0.setMinCRLNumber(r2);
        r2 = new org.bouncycastle.jcajce.PKIXCRLStoreSelector$Builder;
        r2.<init>(r0);
        r2.setIssuingDistributionPoint(r8);
        r0 = 1;
        r2.setIssuingDistributionPointEnabled(r0);
        r2.setMaxBaseCRLNumber(r1);
        r0 = r2.build();
        r9 = org.bouncycastle.jce.provider.PKIXCRLUtil.findCRLs(r0, r7, r9, r10);
        r10 = r9.isEmpty();
        if (r10 == 0) goto L_0x00dd;
    L_0x0056:
        r10 = "org.bouncycastle.x509.enableCRLDP";
        r10 = org.bouncycastle.util.Properties.isOverrideSet(r10);
        if (r10 == 0) goto L_0x00dd;
    L_0x005e:
        r10 = "X.509";	 Catch:{ Exception -> 0x00c1 }
        r10 = r11.createCertificateFactory(r10);	 Catch:{ Exception -> 0x00c1 }
        r8 = org.bouncycastle.asn1.x509.CRLDistPoint.getInstance(r8);
        r8 = r8.getDistributionPoints();
        r11 = 0;
        r1 = r9;
        r9 = 0;
    L_0x006f:
        r2 = r8.length;
        if (r9 >= r2) goto L_0x00bf;
    L_0x0072:
        r2 = r8[r9];
        r2 = r2.getDistributionPoint();
        if (r2 == 0) goto L_0x00bc;
    L_0x007a:
        r3 = r2.getType();
        if (r3 != 0) goto L_0x00bc;
    L_0x0080:
        r2 = r2.getName();
        r2 = org.bouncycastle.asn1.x509.GeneralNames.getInstance(r2);
        r2 = r2.getNames();
        r3 = 0;
    L_0x008d:
        r4 = r2.length;
        if (r3 >= r4) goto L_0x00bc;
    L_0x0090:
        r4 = r2[r9];
        r5 = r4.getTagNo();
        r6 = 6;
        if (r5 != r6) goto L_0x00b9;
    L_0x0099:
        r5 = new java.net.URI;	 Catch:{ Exception -> 0x00b9 }
        r4 = r4.getName();	 Catch:{ Exception -> 0x00b9 }
        r4 = (org.bouncycastle.asn1.ASN1String) r4;	 Catch:{ Exception -> 0x00b9 }
        r4 = r4.getString();	 Catch:{ Exception -> 0x00b9 }
        r5.<init>(r4);	 Catch:{ Exception -> 0x00b9 }
        r4 = org.bouncycastle.jce.provider.CrlCache.getCrl(r10, r7, r5);	 Catch:{ Exception -> 0x00b9 }
        if (r4 == 0) goto L_0x00bc;	 Catch:{ Exception -> 0x00b9 }
    L_0x00ae:
        r5 = java.util.Collections.EMPTY_LIST;	 Catch:{ Exception -> 0x00b9 }
        r4 = java.util.Collections.singletonList(r4);	 Catch:{ Exception -> 0x00b9 }
        r1 = org.bouncycastle.jce.provider.PKIXCRLUtil.findCRLs(r0, r7, r5, r4);	 Catch:{ Exception -> 0x00b9 }
        goto L_0x00bc;
    L_0x00b9:
        r3 = r3 + 1;
        goto L_0x008d;
    L_0x00bc:
        r9 = r9 + 1;
        goto L_0x006f;
    L_0x00bf:
        r9 = r1;
        goto L_0x00dd;
    L_0x00c1:
        r7 = move-exception;
        r8 = new org.bouncycastle.jce.provider.AnnotatedException;
        r9 = new java.lang.StringBuilder;
        r9.<init>();
        r10 = "cannot create certificate factory: ";
        r9.append(r10);
        r10 = r7.getMessage();
        r9.append(r10);
        r9 = r9.toString();
        r8.<init>(r9, r7);
        throw r8;
    L_0x00dd:
        r7 = new java.util.HashSet;
        r7.<init>();
        r8 = r9.iterator();
    L_0x00e6:
        r9 = r8.hasNext();
        if (r9 == 0) goto L_0x00fc;
    L_0x00ec:
        r9 = r8.next();
        r9 = (java.security.cert.X509CRL) r9;
        r10 = isDeltaCRL(r9);
        if (r10 == 0) goto L_0x00e6;
    L_0x00f8:
        r7.add(r9);
        goto L_0x00e6;
    L_0x00fc:
        return r7;
    L_0x00fd:
        r7 = move-exception;
        r8 = new org.bouncycastle.jce.provider.AnnotatedException;
        r9 = "Issuing distribution point extension value could not be read.";
        r8.<init>(r9, r7);
        throw r8;
    L_0x0106:
        r7 = move-exception;
        r8 = new org.bouncycastle.jce.provider.AnnotatedException;
        r9 = "CRL number extension could not be extracted from CRL.";
        r8.<init>(r9, r7);
        throw r8;
    L_0x010f:
        r7 = move-exception;
        r8 = new org.bouncycastle.jce.provider.AnnotatedException;
        r9 = "Cannot extract issuer from CRL.";
        r8.<init>(r9, r7);
        goto L_0x0119;
    L_0x0118:
        throw r8;
    L_0x0119:
        goto L_0x0118;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.CertPathValidatorUtilities.getDeltaCRLs(java.util.Date, java.security.cert.X509CRL, java.util.List, java.util.List, org.bouncycastle.jcajce.util.JcaJceHelper):java.util.Set");
    }

    protected static ASN1Primitive getExtensionValue(X509Extension x509Extension, String str) throws AnnotatedException {
        byte[] extensionValue = x509Extension.getExtensionValue(str);
        return extensionValue == null ? null : getObject(str, extensionValue);
    }

    protected static PublicKey getNextWorkingKey(List list, int i, JcaJceHelper jcaJceHelper) throws CertPathValidatorException {
        PublicKey publicKey = ((Certificate) list.get(i)).getPublicKey();
        if (!(publicKey instanceof DSAPublicKey)) {
            return publicKey;
        }
        DSAPublicKey dSAPublicKey = (DSAPublicKey) publicKey;
        if (dSAPublicKey.getParams() != null) {
            return dSAPublicKey;
        }
        while (true) {
            i++;
            String str = "DSA parameters cannot be inherited from previous certificate.";
            if (i < list.size()) {
                PublicKey publicKey2 = ((X509Certificate) list.get(i)).getPublicKey();
                if (publicKey2 instanceof DSAPublicKey) {
                    DSAPublicKey dSAPublicKey2 = (DSAPublicKey) publicKey2;
                    if (dSAPublicKey2.getParams() != null) {
                        DSAParams params = dSAPublicKey2.getParams();
                        try {
                            return jcaJceHelper.createKeyFactory("DSA").generatePublic(new DSAPublicKeySpec(dSAPublicKey.getY(), params.getP(), params.getQ(), params.getG()));
                        } catch (Exception e) {
                            throw new RuntimeException(e.getMessage());
                        }
                    }
                } else {
                    throw new CertPathValidatorException(str);
                }
            }
            throw new CertPathValidatorException(str);
        }
    }

    private static ASN1Primitive getObject(String str, byte[] bArr) throws AnnotatedException {
        try {
            str = ASN1Primitive.fromByteArray(ASN1OctetString.getInstance(bArr).getOctets());
            return str;
        } catch (Throwable e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("exception processing extension ");
            stringBuilder.append(str);
            throw new AnnotatedException(stringBuilder.toString(), e);
        }
    }

    protected static final Set getQualifierSet(ASN1Sequence aSN1Sequence) throws CertPathValidatorException {
        Set hashSet = new HashSet();
        if (aSN1Sequence == null) {
            return hashSet;
        }
        OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ASN1OutputStream create = ASN1OutputStream.create(byteArrayOutputStream);
        Enumeration objects = aSN1Sequence.getObjects();
        while (objects.hasMoreElements()) {
            try {
                create.writeObject((ASN1Encodable) objects.nextElement());
                hashSet.add(new PolicyQualifierInfo(byteArrayOutputStream.toByteArray()));
                byteArrayOutputStream.reset();
            } catch (Throwable e) {
                throw new ExtCertPathValidatorException("Policy qualifier info cannot be decoded.", e);
            }
        }
        return hashSet;
    }

    private static BigInteger getSerialNumber(Object obj) {
        return ((X509Certificate) obj).getSerialNumber();
    }

    protected static java.util.Date getValidCertDateFromValidityModel(java.util.Date r2, int r3, java.security.cert.CertPath r4, int r5) throws org.bouncycastle.jce.provider.AnnotatedException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "Date of cert gen extension could not be read.";
        r1 = 1;
        if (r1 != r3) goto L_0x0054;
    L_0x0005:
        if (r5 > 0) goto L_0x0008;
    L_0x0007:
        goto L_0x0054;
    L_0x0008:
        r2 = r4.getCertificates();
        r5 = r5 - r1;
        r2 = r2.get(r5);
        r2 = (java.security.cert.X509Certificate) r2;
        if (r5 != 0) goto L_0x0050;
    L_0x0015:
        r3 = 0;
        r4 = r4.getCertificates();	 Catch:{ IOException -> 0x004a, IllegalArgumentException -> 0x0044 }
        r4 = r4.get(r5);	 Catch:{ IOException -> 0x004a, IllegalArgumentException -> 0x0044 }
        r4 = (java.security.cert.X509Certificate) r4;	 Catch:{ IOException -> 0x004a, IllegalArgumentException -> 0x0044 }
        r5 = org.bouncycastle.asn1.isismtt.ISISMTTObjectIdentifiers.id_isismtt_at_dateOfCertGen;	 Catch:{ IOException -> 0x004a, IllegalArgumentException -> 0x0044 }
        r5 = r5.getId();	 Catch:{ IOException -> 0x004a, IllegalArgumentException -> 0x0044 }
        r4 = r4.getExtensionValue(r5);	 Catch:{ IOException -> 0x004a, IllegalArgumentException -> 0x0044 }
        if (r4 == 0) goto L_0x0034;	 Catch:{ IOException -> 0x004a, IllegalArgumentException -> 0x0044 }
    L_0x002c:
        r3 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r4);	 Catch:{ IOException -> 0x004a, IllegalArgumentException -> 0x0044 }
        r3 = org.bouncycastle.asn1.ASN1GeneralizedTime.getInstance(r3);	 Catch:{ IOException -> 0x004a, IllegalArgumentException -> 0x0044 }
    L_0x0034:
        if (r3 == 0) goto L_0x0050;
    L_0x0036:
        r2 = r3.getDate();	 Catch:{ ParseException -> 0x003b }
        return r2;
    L_0x003b:
        r2 = move-exception;
        r3 = new org.bouncycastle.jce.provider.AnnotatedException;
        r4 = "Date from date of cert gen extension could not be parsed.";
        r3.<init>(r4, r2);
        throw r3;
    L_0x0044:
        r2 = new org.bouncycastle.jce.provider.AnnotatedException;
        r2.<init>(r0);
        throw r2;
    L_0x004a:
        r2 = new org.bouncycastle.jce.provider.AnnotatedException;
        r2.<init>(r0);
        throw r2;
    L_0x0050:
        r2 = r2.getNotBefore();
    L_0x0054:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.CertPathValidatorUtilities.getValidCertDateFromValidityModel(java.util.Date, int, java.security.cert.CertPath, int):java.util.Date");
    }

    protected static Date getValidityDate(PKIXExtendedParameters pKIXExtendedParameters, Date date) {
        Date validityDate = pKIXExtendedParameters.getValidityDate();
        return validityDate == null ? date : validityDate;
    }

    protected static boolean isAnyPolicy(Set set) {
        if (!(set == null || set.contains("2.5.29.32.0"))) {
            if (!set.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private static boolean isDeltaCRL(X509CRL x509crl) {
        Set criticalExtensionOIDs = x509crl.getCriticalExtensionOIDs();
        return criticalExtensionOIDs == null ? false : criticalExtensionOIDs.contains(RFC3280CertPathUtilities.DELTA_CRL_INDICATOR);
    }

    static boolean isIssuerTrustAnchor(java.security.cert.X509Certificate r1, java.util.Set r2, java.lang.String r3) throws org.bouncycastle.jce.provider.AnnotatedException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        r1 = findTrustAnchor(r1, r2, r3);	 Catch:{ Exception -> 0x0008 }
        if (r1 == 0) goto L_0x0008;
    L_0x0007:
        r0 = 1;
    L_0x0008:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.CertPathValidatorUtilities.isIssuerTrustAnchor(java.security.cert.X509Certificate, java.util.Set, java.lang.String):boolean");
    }

    protected static boolean isSelfIssued(X509Certificate x509Certificate) {
        return x509Certificate.getSubjectDN().equals(x509Certificate.getIssuerDN());
    }

    protected static void prepareNextCertB1(int i, List[] listArr, String str, Map map, X509Certificate x509Certificate) throws AnnotatedException, CertPathValidatorException {
        Object obj;
        for (PKIXPolicyNode pKIXPolicyNode : listArr[i]) {
            if (pKIXPolicyNode.getValidPolicy().equals(str)) {
                obj = 1;
                pKIXPolicyNode.expectedPolicies = (Set) map.get(str);
                break;
            }
        }
        obj = null;
        if (obj == null) {
            for (PKIXPolicyNode pKIXPolicyNode2 : listArr[i]) {
                String str2 = "2.5.29.32.0";
                if (str2.equals(pKIXPolicyNode2.getValidPolicy())) {
                    Set set = null;
                    try {
                        Enumeration objects = ASN1Sequence.getInstance(getExtensionValue(x509Certificate, CERTIFICATE_POLICIES)).getObjects();
                        while (objects.hasMoreElements()) {
                            try {
                                PolicyInformation instance = PolicyInformation.getInstance(objects.nextElement());
                                if (str2.equals(instance.getPolicyIdentifier().getId())) {
                                    try {
                                        set = getQualifierSet(instance.getPolicyQualifiers());
                                        break;
                                    } catch (Throwable e) {
                                        throw new ExtCertPathValidatorException("Policy qualifier info set could not be built.", e);
                                    }
                                }
                            } catch (Throwable e2) {
                                throw new AnnotatedException("Policy information cannot be decoded.", e2);
                            }
                        }
                        Set set2 = set;
                        boolean contains = x509Certificate.getCriticalExtensionOIDs() != null ? x509Certificate.getCriticalExtensionOIDs().contains(CERTIFICATE_POLICIES) : false;
                        PKIXPolicyNode pKIXPolicyNode3 = (PKIXPolicyNode) pKIXPolicyNode2.getParent();
                        if (str2.equals(pKIXPolicyNode3.getValidPolicy())) {
                            PKIXPolicyNode pKIXPolicyNode4 = new PKIXPolicyNode(new ArrayList(), i, (Set) map.get(str), pKIXPolicyNode3, set2, str, contains);
                            pKIXPolicyNode3.addChild(pKIXPolicyNode4);
                            listArr[i].add(pKIXPolicyNode4);
                            return;
                        }
                        return;
                    } catch (Throwable e22) {
                        throw new AnnotatedException("Certificate policies cannot be decoded.", e22);
                    }
                }
            }
        }
    }

    protected static PKIXPolicyNode prepareNextCertB2(int i, List[] listArr, String str, PKIXPolicyNode pKIXPolicyNode) {
        Iterator it = listArr[i].iterator();
        while (it.hasNext()) {
            PKIXPolicyNode pKIXPolicyNode2 = (PKIXPolicyNode) it.next();
            if (pKIXPolicyNode2.getValidPolicy().equals(str)) {
                ((PKIXPolicyNode) pKIXPolicyNode2.getParent()).removeChild(pKIXPolicyNode2);
                it.remove();
                for (int i2 = i - 1; i2 >= 0; i2--) {
                    List list = listArr[i2];
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        PKIXPolicyNode pKIXPolicyNode3 = (PKIXPolicyNode) list.get(i3);
                        if (!pKIXPolicyNode3.hasChildren()) {
                            pKIXPolicyNode = removePolicyNode(pKIXPolicyNode, listArr, pKIXPolicyNode3);
                            if (pKIXPolicyNode == null) {
                                break;
                            }
                        }
                    }
                }
            }
        }
        return pKIXPolicyNode;
    }

    protected static boolean processCertD1i(int i, List[] listArr, ASN1ObjectIdentifier aSN1ObjectIdentifier, Set set) {
        List list = listArr[i - 1];
        for (int i2 = 0; i2 < list.size(); i2++) {
            PKIXPolicyNode pKIXPolicyNode = (PKIXPolicyNode) list.get(i2);
            if (pKIXPolicyNode.getExpectedPolicies().contains(aSN1ObjectIdentifier.getId())) {
                Set hashSet = new HashSet();
                hashSet.add(aSN1ObjectIdentifier.getId());
                PKIXPolicyNode pKIXPolicyNode2 = new PKIXPolicyNode(new ArrayList(), i, hashSet, pKIXPolicyNode, set, aSN1ObjectIdentifier.getId(), false);
                pKIXPolicyNode.addChild(pKIXPolicyNode2);
                listArr[i].add(pKIXPolicyNode2);
                return true;
            }
        }
        return false;
    }

    protected static void processCertD1ii(int i, List[] listArr, ASN1ObjectIdentifier aSN1ObjectIdentifier, Set set) {
        List list = listArr[i - 1];
        for (int i2 = 0; i2 < list.size(); i2++) {
            PKIXPolicyNode pKIXPolicyNode = (PKIXPolicyNode) list.get(i2);
            if ("2.5.29.32.0".equals(pKIXPolicyNode.getValidPolicy())) {
                Set hashSet = new HashSet();
                hashSet.add(aSN1ObjectIdentifier.getId());
                PKIXPolicyNode pKIXPolicyNode2 = new PKIXPolicyNode(new ArrayList(), i, hashSet, pKIXPolicyNode, set, aSN1ObjectIdentifier.getId(), false);
                pKIXPolicyNode.addChild(pKIXPolicyNode2);
                listArr[i].add(pKIXPolicyNode2);
                return;
            }
        }
    }

    protected static PKIXPolicyNode removePolicyNode(PKIXPolicyNode pKIXPolicyNode, List[] listArr, PKIXPolicyNode pKIXPolicyNode2) {
        PKIXPolicyNode pKIXPolicyNode3 = (PKIXPolicyNode) pKIXPolicyNode2.getParent();
        if (pKIXPolicyNode == null) {
            return null;
        }
        if (pKIXPolicyNode3 == null) {
            for (int i = 0; i < listArr.length; i++) {
                listArr[i] = new ArrayList();
            }
            return null;
        }
        pKIXPolicyNode3.removeChild(pKIXPolicyNode2);
        removePolicyNodeRecurse(listArr, pKIXPolicyNode2);
        return pKIXPolicyNode;
    }

    private static void removePolicyNodeRecurse(List[] listArr, PKIXPolicyNode pKIXPolicyNode) {
        listArr[pKIXPolicyNode.getDepth()].remove(pKIXPolicyNode);
        if (pKIXPolicyNode.hasChildren()) {
            Iterator children = pKIXPolicyNode.getChildren();
            while (children.hasNext()) {
                removePolicyNodeRecurse(listArr, (PKIXPolicyNode) children.next());
            }
        }
    }

    protected static void verifyX509Certificate(X509Certificate x509Certificate, PublicKey publicKey, String str) throws GeneralSecurityException {
        if (str == null) {
            x509Certificate.verify(publicKey);
        } else {
            x509Certificate.verify(publicKey, str);
        }
    }
}
