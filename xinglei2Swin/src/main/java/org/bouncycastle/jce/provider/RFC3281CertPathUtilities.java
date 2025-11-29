package org.bouncycastle.jce.provider;

import java.security.InvalidAlgorithmParameterException;
import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilder;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathValidator;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.CertSelector;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x509.CRLDistPoint;
import org.bouncycastle.asn1.x509.DistributionPoint;
import org.bouncycastle.asn1.x509.DistributionPointName;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.TargetInformation;
import org.bouncycastle.asn1.x509.X509Extensions;
import org.bouncycastle.jcajce.PKIXCRLStore;
import org.bouncycastle.jcajce.PKIXCertRevocationCheckerParameters;
import org.bouncycastle.jcajce.PKIXCertStoreSelector;
import org.bouncycastle.jcajce.PKIXExtendedBuilderParameters;
import org.bouncycastle.jcajce.PKIXExtendedParameters;
import org.bouncycastle.jcajce.PKIXExtendedParameters.Builder;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.exception.ExtCertPathValidatorException;
import org.bouncycastle.x509.PKIXAttrCertChecker;
import org.bouncycastle.x509.X509AttributeCertificate;
import org.bouncycastle.x509.X509CertStoreSelector;

class RFC3281CertPathUtilities {
    private static final String AUTHORITY_INFO_ACCESS = Extension.authorityInfoAccess.getId();
    private static final String CRL_DISTRIBUTION_POINTS = Extension.cRLDistributionPoints.getId();
    private static final String NO_REV_AVAIL = Extension.noRevAvail.getId();
    private static final String TARGET_INFORMATION = Extension.targetInformation.getId();

    RFC3281CertPathUtilities() {
    }

    protected static void additionalChecks(X509AttributeCertificate x509AttributeCertificate, Set set, Set set2) throws CertPathValidatorException {
        Iterator it = set.iterator();
        while (true) {
            String str = ".";
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            if (x509AttributeCertificate.getAttributes(str2) != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Attribute certificate contains prohibited attribute: ");
                stringBuilder.append(str2);
                stringBuilder.append(str);
                throw new CertPathValidatorException(stringBuilder.toString());
            }
        }
        for (String str3 : set2) {
            if (x509AttributeCertificate.getAttributes(str3) == null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("Attribute certificate does not contain necessary attribute: ");
                stringBuilder.append(str3);
                stringBuilder.append(str);
                throw new CertPathValidatorException(stringBuilder.toString());
            }
        }
    }

    private static void checkCRL(DistributionPoint distributionPoint, X509AttributeCertificate x509AttributeCertificate, PKIXExtendedParameters pKIXExtendedParameters, Date date, Date date2, X509Certificate x509Certificate, CertStatus certStatus, ReasonsMask reasonsMask, List list, JcaJceHelper jcaJceHelper) throws AnnotatedException, RecoverableCertPathValidatorException {
        Iterator it;
        Date date3;
        JcaJceHelper jcaJceHelper2;
        DistributionPoint distributionPoint2 = distributionPoint;
        X509AttributeCertificate x509AttributeCertificate2 = x509AttributeCertificate;
        PKIXExtendedParameters pKIXExtendedParameters2 = pKIXExtendedParameters;
        Date date4 = date2;
        CertStatus certStatus2 = certStatus;
        ReasonsMask reasonsMask2 = reasonsMask;
        if (x509AttributeCertificate2.getExtensionValue(X509Extensions.NoRevAvail.getId()) == null) {
            if (date2.getTime() <= date.getTime()) {
                Iterator it2 = CertPathValidatorUtilities.getCompleteCRLs(new PKIXCertRevocationCheckerParameters(pKIXExtendedParameters, date2, null, -1, x509Certificate, null), distributionPoint2, x509AttributeCertificate2, pKIXExtendedParameters2, date4).iterator();
                AnnotatedException annotatedException = null;
                Object obj = null;
                while (it2.hasNext() && certStatus.getCertStatus() == 11 && !reasonsMask.isAllReasons()) {
                    try {
                        X509CRL x509crl = (X509CRL) it2.next();
                        ReasonsMask processCRLD = RFC3280CertPathUtilities.processCRLD(x509crl, distributionPoint2);
                        if (processCRLD.hasNewReasons(reasonsMask2)) {
                            ReasonsMask reasonsMask3 = processCRLD;
                            X509CRL x509crl2 = x509crl;
                            it = it2;
                            try {
                                X509CRL processCRLH;
                                PublicKey processCRLG = RFC3280CertPathUtilities.processCRLG(x509crl2, RFC3280CertPathUtilities.processCRLF(x509crl, x509AttributeCertificate, null, null, pKIXExtendedParameters, list, jcaJceHelper));
                                if (pKIXExtendedParameters.isUseDeltasEnabled()) {
                                    try {
                                        processCRLH = RFC3280CertPathUtilities.processCRLH(CertPathValidatorUtilities.getDeltaCRLs(date, x509crl2, pKIXExtendedParameters.getCertStores(), pKIXExtendedParameters.getCRLStores(), jcaJceHelper), processCRLG);
                                    } catch (AnnotatedException e) {
                                        annotatedException = e;
                                        it2 = it;
                                    }
                                } else {
                                    date3 = date;
                                    jcaJceHelper2 = jcaJceHelper;
                                    processCRLH = null;
                                }
                                if (pKIXExtendedParameters.getValidityModel() != 1) {
                                    try {
                                        if (x509AttributeCertificate.getNotAfter().getTime() < x509crl2.getThisUpdate().getTime()) {
                                            throw new AnnotatedException("No valid CRL for current time found.");
                                        }
                                    } catch (AnnotatedException e2) {
                                        annotatedException = e2;
                                        it2 = it;
                                    }
                                }
                                RFC3280CertPathUtilities.processCRLB1(distributionPoint2, x509AttributeCertificate2, x509crl2);
                                RFC3280CertPathUtilities.processCRLB2(distributionPoint2, x509AttributeCertificate2, x509crl2);
                                RFC3280CertPathUtilities.processCRLC(processCRLH, x509crl2, pKIXExtendedParameters2);
                                RFC3280CertPathUtilities.processCRLI(date4, processCRLH, x509AttributeCertificate2, certStatus2, pKIXExtendedParameters2);
                                RFC3280CertPathUtilities.processCRLJ(date4, x509crl2, x509AttributeCertificate2, certStatus2);
                                if (certStatus.getCertStatus() == 8) {
                                    certStatus2.setCertStatus(11);
                                }
                                reasonsMask2.addReasons(reasonsMask3);
                                it2 = it;
                                obj = 1;
                            } catch (AnnotatedException e3) {
                                annotatedException = e3;
                                date3 = date;
                                jcaJceHelper2 = jcaJceHelper;
                                it2 = it;
                            }
                        }
                    } catch (AnnotatedException e4) {
                        annotatedException = e4;
                        date3 = date;
                        jcaJceHelper2 = jcaJceHelper;
                        it = it2;
                        it2 = it;
                    }
                }
                if (obj == null) {
                    throw annotatedException;
                }
                return;
            }
            throw new AnnotatedException("Validation time is in future.");
        }
    }

    protected static void checkCRLs(X509AttributeCertificate x509AttributeCertificate, PKIXExtendedParameters pKIXExtendedParameters, Date date, Date date2, X509Certificate x509Certificate, List list, JcaJceHelper jcaJceHelper) throws CertPathValidatorException {
        Object obj;
        String str;
        Throwable e;
        X509AttributeCertificate x509AttributeCertificate2 = x509AttributeCertificate;
        if (!pKIXExtendedParameters.isRevocationEnabled()) {
            return;
        }
        PKIXExtendedParameters build;
        CertStatus certStatus;
        ReasonsMask reasonsMask;
        if (x509AttributeCertificate2.getExtensionValue(NO_REV_AVAIL) == null) {
            try {
                CRLDistPoint instance = CRLDistPoint.getInstance(CertPathValidatorUtilities.getExtensionValue(x509AttributeCertificate2, CRL_DISTRIBUTION_POINTS));
                List arrayList = new ArrayList();
                try {
                    arrayList.addAll(CertPathValidatorUtilities.getAdditionalStoresFromCRLDistributionPoint(instance, pKIXExtendedParameters.getNamedCRLStoreMap(), date2, jcaJceHelper));
                    Builder builder = new Builder(pKIXExtendedParameters);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        builder.addCRLStore((PKIXCRLStore) arrayList);
                    }
                    build = builder.build();
                    certStatus = new CertStatus();
                    reasonsMask = new ReasonsMask();
                    String str2 = "No valid CRL for distribution point found.";
                    int i = 11;
                    if (instance != null) {
                        try {
                            DistributionPoint[] distributionPoints = instance.getDistributionPoints();
                            int i2 = 0;
                            obj = null;
                            while (i2 < distributionPoints.length && certStatus.getCertStatus() == r7 && !reasonsMask.isAllReasons()) {
                                try {
                                    int i3 = i2;
                                    str = str2;
                                    try {
                                        checkCRL(distributionPoints[i2], x509AttributeCertificate, (PKIXExtendedParameters) build.clone(), date, date2, x509Certificate, certStatus, reasonsMask, list, jcaJceHelper);
                                        i2 = i3 + 1;
                                        str2 = str;
                                        i = 11;
                                        obj = 1;
                                        Date date3 = date2;
                                    } catch (AnnotatedException e2) {
                                        e = e2;
                                    }
                                } catch (AnnotatedException e3) {
                                    e = e3;
                                    str = str2;
                                }
                            }
                            str = str2;
                            e = null;
                        } catch (Throwable e4) {
                            throw new ExtCertPathValidatorException("Distribution points could not be read.", e4);
                        }
                    }
                    str = str2;
                    e4 = null;
                    obj = null;
                    if (certStatus.getCertStatus() == 11 && !reasonsMask.isAllReasons()) {
                        try {
                            checkCRL(new DistributionPoint(new DistributionPointName(0, new GeneralNames(new GeneralName(4, PrincipalUtils.getEncodedIssuerPrincipal(x509AttributeCertificate)))), null, null), x509AttributeCertificate, (PKIXExtendedParameters) build.clone(), date, date2, x509Certificate, certStatus, reasonsMask, list, jcaJceHelper);
                            obj = 1;
                        } catch (Throwable e42) {
                            throw new AnnotatedException("Issuer from certificate for CRL could not be reencoded.", e42);
                        } catch (Throwable e422) {
                            e422 = new AnnotatedException(str, e422);
                        }
                    }
                    if (obj != null) {
                        throw new ExtCertPathValidatorException("No valid CRL found.", e422);
                    } else if (certStatus.getCertStatus() != 11) {
                        if (!reasonsMask.isAllReasons() && certStatus.getCertStatus() == 11) {
                            certStatus.setCertStatus(12);
                        }
                        if (certStatus.getCertStatus() != 12) {
                            throw new CertPathValidatorException("Attribute certificate status could not be determined.");
                        }
                    } else {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Attribute certificate revocation after ");
                        stringBuilder.append(certStatus.getRevocationDate());
                        String stringBuilder2 = stringBuilder.toString();
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append(stringBuilder2);
                        stringBuilder3.append(", reason: ");
                        stringBuilder3.append(RFC3280CertPathUtilities.crlReasons[certStatus.getCertStatus()]);
                        throw new CertPathValidatorException(stringBuilder3.toString());
                    }
                } catch (Throwable e4222) {
                    throw new CertPathValidatorException("No additional CRL locations could be decoded from CRL distribution point extension.", e4222);
                }
            } catch (Throwable e42222) {
                throw new CertPathValidatorException("CRL distribution point extension could not be read.", e42222);
            }
        } else if (x509AttributeCertificate2.getExtensionValue(CRL_DISTRIBUTION_POINTS) != null || x509AttributeCertificate2.getExtensionValue(AUTHORITY_INFO_ACCESS) != null) {
            throw new CertPathValidatorException("No rev avail extension is set, but also an AC revocation pointer.");
        } else {
            return;
        }
        e42222 = new AnnotatedException(str, e42222);
        checkCRL(new DistributionPoint(new DistributionPointName(0, new GeneralNames(new GeneralName(4, PrincipalUtils.getEncodedIssuerPrincipal(x509AttributeCertificate)))), null, null), x509AttributeCertificate, (PKIXExtendedParameters) build.clone(), date, date2, x509Certificate, certStatus, reasonsMask, list, jcaJceHelper);
        obj = 1;
        if (obj != null) {
            throw new ExtCertPathValidatorException("No valid CRL found.", e42222);
        } else if (certStatus.getCertStatus() != 11) {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("Attribute certificate revocation after ");
            stringBuilder4.append(certStatus.getRevocationDate());
            String stringBuilder22 = stringBuilder4.toString();
            StringBuilder stringBuilder32 = new StringBuilder();
            stringBuilder32.append(stringBuilder22);
            stringBuilder32.append(", reason: ");
            stringBuilder32.append(RFC3280CertPathUtilities.crlReasons[certStatus.getCertStatus()]);
            throw new CertPathValidatorException(stringBuilder32.toString());
        } else {
            certStatus.setCertStatus(12);
            if (certStatus.getCertStatus() != 12) {
                throw new CertPathValidatorException("Attribute certificate status could not be determined.");
            }
        }
    }

    protected static CertPath processAttrCert1(X509AttributeCertificate x509AttributeCertificate, PKIXExtendedParameters pKIXExtendedParameters) throws CertPathValidatorException {
        CertSelector x509CertSelector;
        String str = "Support class could not be created.";
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str2 = "Unable to encode X500 principal.";
        String str3 = "Public key certificate for attribute certificate cannot be searched.";
        int i = 0;
        if (x509AttributeCertificate.getHolder().getIssuer() != null) {
            x509CertSelector = new X509CertSelector();
            x509CertSelector.setSerialNumber(x509AttributeCertificate.getHolder().getSerialNumber());
            Principal[] issuer = x509AttributeCertificate.getHolder().getIssuer();
            int i2 = 0;
            while (i2 < issuer.length) {
                try {
                    if (issuer[i2] instanceof X500Principal) {
                        x509CertSelector.setIssuer(((X500Principal) issuer[i2]).getEncoded());
                    }
                    CertPathValidatorUtilities.findCertificates(linkedHashSet, new PKIXCertStoreSelector.Builder(x509CertSelector).build(), pKIXExtendedParameters.getCertStores());
                    i2++;
                } catch (Throwable e) {
                    throw new ExtCertPathValidatorException(str3, e);
                } catch (Throwable e2) {
                    throw new ExtCertPathValidatorException(str2, e2);
                }
            }
            if (linkedHashSet.isEmpty()) {
                throw new CertPathValidatorException("Public key certificate specified in base certificate ID for attribute certificate cannot be found.");
            }
        }
        if (x509AttributeCertificate.getHolder().getEntityNames() != null) {
            x509CertSelector = new X509CertStoreSelector();
            Principal[] entityNames = x509AttributeCertificate.getHolder().getEntityNames();
            while (i < entityNames.length) {
                try {
                    if (entityNames[i] instanceof X500Principal) {
                        x509CertSelector.setIssuer(((X500Principal) entityNames[i]).getEncoded());
                    }
                    CertPathValidatorUtilities.findCertificates(linkedHashSet, new PKIXCertStoreSelector.Builder(x509CertSelector).build(), pKIXExtendedParameters.getCertStores());
                    i++;
                } catch (Throwable e22) {
                    throw new ExtCertPathValidatorException(str3, e22);
                } catch (Throwable e222) {
                    throw new ExtCertPathValidatorException(str2, e222);
                }
            }
            if (linkedHashSet.isEmpty()) {
                throw new CertPathValidatorException("Public key certificate specified in entity name for attribute certificate cannot be found.");
            }
        }
        Builder builder = new Builder(pKIXExtendedParameters);
        Iterator it = linkedHashSet.iterator();
        ExtCertPathValidatorException extCertPathValidatorException = null;
        CertPathBuilderResult certPathBuilderResult = null;
        while (it.hasNext()) {
            CertSelector x509CertStoreSelector = new X509CertStoreSelector();
            x509CertStoreSelector.setCertificate((X509Certificate) it.next());
            builder.setTargetConstraints(new PKIXCertStoreSelector.Builder(x509CertStoreSelector).build());
            try {
                try {
                    certPathBuilderResult = CertPathBuilder.getInstance("PKIX", BouncyCastleProvider.PROVIDER_NAME).build(new PKIXExtendedBuilderParameters.Builder(builder.build()).build());
                } catch (Throwable e3) {
                    extCertPathValidatorException = new ExtCertPathValidatorException("Certification path for public key certificate of attribute certificate could not be build.", e3);
                } catch (InvalidAlgorithmParameterException e4) {
                    throw new RuntimeException(e4.getMessage());
                }
            } catch (Throwable e2222) {
                throw new ExtCertPathValidatorException(str, e2222);
            } catch (Throwable e22222) {
                throw new ExtCertPathValidatorException(str, e22222);
            }
        }
        if (extCertPathValidatorException == null) {
            return certPathBuilderResult.getCertPath();
        }
        throw extCertPathValidatorException;
    }

    protected static CertPathValidatorResult processAttrCert2(CertPath certPath, PKIXExtendedParameters pKIXExtendedParameters) throws CertPathValidatorException {
        String str = "Support class could not be created.";
        try {
            str = CertPathValidator.getInstance("PKIX", BouncyCastleProvider.PROVIDER_NAME);
            try {
                return str.validate(certPath, pKIXExtendedParameters);
            } catch (Throwable e) {
                throw new ExtCertPathValidatorException("Certification path for issuer certificate of attribute certificate could not be validated.", e);
            } catch (InvalidAlgorithmParameterException e2) {
                throw new RuntimeException(e2.getMessage());
            }
        } catch (Throwable e3) {
            throw new ExtCertPathValidatorException(str, e3);
        } catch (Throwable e32) {
            throw new ExtCertPathValidatorException(str, e32);
        }
    }

    protected static void processAttrCert3(X509Certificate x509Certificate, PKIXExtendedParameters pKIXExtendedParameters) throws CertPathValidatorException {
        boolean[] keyUsage = x509Certificate.getKeyUsage();
        if (keyUsage != null && (keyUsage.length <= 0 || !keyUsage[0])) {
            if (keyUsage.length <= 1 || !keyUsage[1]) {
                throw new CertPathValidatorException("Attribute certificate issuer public key cannot be used to validate digital signatures.");
            }
        }
        if (x509Certificate.getBasicConstraints() != -1) {
            throw new CertPathValidatorException("Attribute certificate issuer is also a public key certificate issuer.");
        }
    }

    protected static void processAttrCert4(X509Certificate x509Certificate, Set set) throws CertPathValidatorException {
        Object obj = null;
        for (TrustAnchor trustAnchor : set) {
            if (x509Certificate.getSubjectX500Principal().getName("RFC2253").equals(trustAnchor.getCAName()) || x509Certificate.equals(trustAnchor.getTrustedCert())) {
                obj = 1;
            }
        }
        if (obj == null) {
            throw new CertPathValidatorException("Attribute certificate issuer is not directly trusted.");
        }
    }

    protected static void processAttrCert5(X509AttributeCertificate x509AttributeCertificate, Date date) throws CertPathValidatorException {
        String str = "Attribute certificate is not valid.";
        try {
            x509AttributeCertificate.checkValidity(date);
        } catch (Throwable e) {
            throw new ExtCertPathValidatorException(str, e);
        } catch (Throwable e2) {
            throw new ExtCertPathValidatorException(str, e2);
        }
    }

    protected static void processAttrCert7(X509AttributeCertificate x509AttributeCertificate, CertPath certPath, CertPath certPath2, PKIXExtendedParameters pKIXExtendedParameters, Set set) throws CertPathValidatorException {
        String str = "Target information extension could not be read.";
        Object criticalExtensionOIDs = x509AttributeCertificate.getCriticalExtensionOIDs();
        if (criticalExtensionOIDs.contains(TARGET_INFORMATION)) {
            try {
                TargetInformation.getInstance(CertPathValidatorUtilities.getExtensionValue(x509AttributeCertificate, TARGET_INFORMATION));
            } catch (Throwable e) {
                throw new ExtCertPathValidatorException(str, e);
            } catch (Throwable e2) {
                throw new ExtCertPathValidatorException(str, e2);
            }
        }
        criticalExtensionOIDs.remove(TARGET_INFORMATION);
        for (PKIXAttrCertChecker check : set) {
            check.check(x509AttributeCertificate, certPath, certPath2, criticalExtensionOIDs);
        }
        if (!criticalExtensionOIDs.isEmpty()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Attribute certificate contains unsupported critical extensions: ");
            stringBuilder.append(criticalExtensionOIDs);
            throw new CertPathValidatorException(stringBuilder.toString());
        }
    }
}
