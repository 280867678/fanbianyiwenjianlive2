package org.bouncycastle.jce.provider;

import java.math.BigInteger;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertSelector;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.X509CRL;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1String;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.x500.RDN;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x500.style.BCStyle;
import org.bouncycastle.asn1.x509.BasicConstraints;
import org.bouncycastle.asn1.x509.CRLDistPoint;
import org.bouncycastle.asn1.x509.DistributionPoint;
import org.bouncycastle.asn1.x509.DistributionPointName;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.GeneralSubtree;
import org.bouncycastle.asn1.x509.IssuingDistributionPoint;
import org.bouncycastle.asn1.x509.NameConstraints;
import org.bouncycastle.asn1.x509.PolicyInformation;
import org.bouncycastle.jcajce.PKIXCRLStore;
import org.bouncycastle.jcajce.PKIXCertRevocationChecker;
import org.bouncycastle.jcajce.PKIXCertRevocationCheckerParameters;
import org.bouncycastle.jcajce.PKIXCertStoreSelector;
import org.bouncycastle.jcajce.PKIXExtendedBuilderParameters;
import org.bouncycastle.jcajce.PKIXExtendedParameters;
import org.bouncycastle.jcajce.PKIXExtendedParameters.Builder;
import org.bouncycastle.jcajce.provider.symmetric.util.ClassUtil;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.exception.ExtCertPathValidatorException;
import org.bouncycastle.util.Arrays;

class RFC3280CertPathUtilities {
    public static final String ANY_POLICY = "2.5.29.32.0";
    public static final String AUTHORITY_KEY_IDENTIFIER = Extension.authorityKeyIdentifier.getId();
    public static final String BASIC_CONSTRAINTS = Extension.basicConstraints.getId();
    public static final String CERTIFICATE_POLICIES = Extension.certificatePolicies.getId();
    public static final String CRL_DISTRIBUTION_POINTS = Extension.cRLDistributionPoints.getId();
    public static final String CRL_NUMBER = Extension.cRLNumber.getId();
    protected static final int CRL_SIGN = 6;
    public static final String DELTA_CRL_INDICATOR = Extension.deltaCRLIndicator.getId();
    public static final String FRESHEST_CRL = Extension.freshestCRL.getId();
    public static final String INHIBIT_ANY_POLICY = Extension.inhibitAnyPolicy.getId();
    public static final String ISSUING_DISTRIBUTION_POINT = Extension.issuingDistributionPoint.getId();
    protected static final int KEY_CERT_SIGN = 5;
    public static final String KEY_USAGE = Extension.keyUsage.getId();
    public static final String NAME_CONSTRAINTS = Extension.nameConstraints.getId();
    public static final String POLICY_CONSTRAINTS = Extension.policyConstraints.getId();
    public static final String POLICY_MAPPINGS = Extension.policyMappings.getId();
    public static final String SUBJECT_ALTERNATIVE_NAME = Extension.subjectAlternativeName.getId();
    protected static final String[] crlReasons = new String[]{"unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", "unknown", "removeFromCRL", "privilegeWithdrawn", "aACompromise"};
    private static final Class revChkClass = ClassUtil.loadClass(RFC3280CertPathUtilities.class, "java.security.cert.PKIXRevocationChecker");

    RFC3280CertPathUtilities() {
    }

    private static void checkCRL(PKIXCertRevocationCheckerParameters pKIXCertRevocationCheckerParameters, DistributionPoint distributionPoint, PKIXExtendedParameters pKIXExtendedParameters, Date date, Date date2, X509Certificate x509Certificate, X509Certificate x509Certificate2, PublicKey publicKey, CertStatus certStatus, ReasonsMask reasonsMask, List list, JcaJceHelper jcaJceHelper) throws AnnotatedException, RecoverableCertPathValidatorException {
        Iterator it;
        DistributionPoint distributionPoint2 = distributionPoint;
        PKIXExtendedParameters pKIXExtendedParameters2 = pKIXExtendedParameters;
        Date date3 = date2;
        X509Certificate x509Certificate3 = x509Certificate;
        CertStatus certStatus2 = certStatus;
        ReasonsMask reasonsMask2 = reasonsMask;
        if (date2.getTime() <= date.getTime()) {
            Iterator it2 = CertPathValidatorUtilities.getCompleteCRLs(pKIXCertRevocationCheckerParameters, distributionPoint2, x509Certificate3, pKIXExtendedParameters2, date3).iterator();
            AnnotatedException annotatedException = null;
            Object obj = null;
            while (it2.hasNext() && certStatus.getCertStatus() == 11 && !reasonsMask.isAllReasons()) {
                JcaJceHelper jcaJceHelper2;
                try {
                    X509CRL x509crl = (X509CRL) it2.next();
                    ReasonsMask processCRLD = processCRLD(x509crl, distributionPoint2);
                    if (processCRLD.hasNewReasons(reasonsMask2)) {
                        ReasonsMask reasonsMask3 = processCRLD;
                        X509CRL x509crl2 = x509crl;
                        it = it2;
                        try {
                            X509CRL processCRLH;
                            PublicKey processCRLG = processCRLG(x509crl2, processCRLF(x509crl, x509Certificate, x509Certificate2, publicKey, pKIXExtendedParameters, list, jcaJceHelper));
                            if (pKIXExtendedParameters.isUseDeltasEnabled()) {
                                try {
                                    processCRLH = processCRLH(CertPathValidatorUtilities.getDeltaCRLs(date3, x509crl2, pKIXExtendedParameters.getCertStores(), pKIXExtendedParameters.getCRLStores(), jcaJceHelper), processCRLG);
                                } catch (AnnotatedException e) {
                                    annotatedException = e;
                                    it2 = it;
                                }
                            } else {
                                jcaJceHelper2 = jcaJceHelper;
                                processCRLH = null;
                            }
                            if (pKIXExtendedParameters.getValidityModel() != 1) {
                                try {
                                    if (x509Certificate.getNotAfter().getTime() < x509crl2.getThisUpdate().getTime()) {
                                        throw new AnnotatedException("No valid CRL for current time found.");
                                    }
                                } catch (AnnotatedException e2) {
                                    annotatedException = e2;
                                    it2 = it;
                                }
                            }
                            processCRLB1(distributionPoint2, x509Certificate3, x509crl2);
                            processCRLB2(distributionPoint2, x509Certificate3, x509crl2);
                            processCRLC(processCRLH, x509crl2, pKIXExtendedParameters2);
                            processCRLI(date3, processCRLH, x509Certificate3, certStatus2, pKIXExtendedParameters2);
                            processCRLJ(date3, x509crl2, x509Certificate3, certStatus2);
                            if (certStatus.getCertStatus() == 8) {
                                certStatus2.setCertStatus(11);
                            }
                            reasonsMask2.addReasons(reasonsMask3);
                            Collection criticalExtensionOIDs = x509crl2.getCriticalExtensionOIDs();
                            if (criticalExtensionOIDs != null) {
                                Set hashSet = new HashSet(criticalExtensionOIDs);
                                hashSet.remove(Extension.issuingDistributionPoint.getId());
                                hashSet.remove(Extension.deltaCRLIndicator.getId());
                                if (!hashSet.isEmpty()) {
                                    throw new AnnotatedException("CRL contains unsupported critical extensions.");
                                }
                            }
                            if (processCRLH != null) {
                                Collection criticalExtensionOIDs2 = processCRLH.getCriticalExtensionOIDs();
                                if (criticalExtensionOIDs2 != null) {
                                    Set hashSet2 = new HashSet(criticalExtensionOIDs2);
                                    hashSet2.remove(Extension.issuingDistributionPoint.getId());
                                    hashSet2.remove(Extension.deltaCRLIndicator.getId());
                                    if (!hashSet2.isEmpty()) {
                                        throw new AnnotatedException("Delta CRL contains unsupported critical extension.");
                                    }
                                }
                            }
                            it2 = it;
                            obj = 1;
                        } catch (AnnotatedException e3) {
                            annotatedException = e3;
                            jcaJceHelper2 = jcaJceHelper;
                            it2 = it;
                        }
                    }
                } catch (AnnotatedException e4) {
                    annotatedException = e4;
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

    protected static void checkCRLs(PKIXCertRevocationCheckerParameters pKIXCertRevocationCheckerParameters, PKIXExtendedParameters pKIXExtendedParameters, Date date, Date date2, X509Certificate x509Certificate, X509Certificate x509Certificate2, PublicKey publicKey, List list, JcaJceHelper jcaJceHelper) throws AnnotatedException, RecoverableCertPathValidatorException {
        Throwable th;
        try {
            CRLDistPoint instance = CRLDistPoint.getInstance(CertPathValidatorUtilities.getExtensionValue(x509Certificate, CRL_DISTRIBUTION_POINTS));
            Builder builder = new Builder(pKIXExtendedParameters);
            try {
                Object obj;
                CertStatus certStatus;
                int i;
                CertStatus certStatus2;
                SimpleDateFormat simpleDateFormat;
                StringBuilder stringBuilder;
                String stringBuilder2;
                for (PKIXCRLStore addCRLStore : CertPathValidatorUtilities.getAdditionalStoresFromCRLDistributionPoint(instance, pKIXExtendedParameters.getNamedCRLStoreMap(), date2, jcaJceHelper)) {
                    builder.addCRLStore(addCRLStore);
                }
                CertStatus certStatus3 = new CertStatus();
                ReasonsMask reasonsMask = new ReasonsMask();
                PKIXExtendedParameters build = builder.build();
                int i2 = 11;
                if (instance != null) {
                    try {
                        DistributionPoint[] distributionPoints = instance.getDistributionPoints();
                        if (distributionPoints != null) {
                            th = null;
                            int i3 = 0;
                            obj = null;
                            while (i3 < distributionPoints.length && certStatus3.getCertStatus() == r8 && !reasonsMask.isAllReasons()) {
                                int i4;
                                DistributionPoint[] distributionPointArr;
                                try {
                                    i4 = i3;
                                    distributionPointArr = distributionPoints;
                                    certStatus = certStatus3;
                                    try {
                                        checkCRL(pKIXCertRevocationCheckerParameters, distributionPoints[i3], build, date, date2, x509Certificate, x509Certificate2, publicKey, certStatus3, reasonsMask, list, jcaJceHelper);
                                        obj = 1;
                                    } catch (AnnotatedException e) {
                                        th = e;
                                    }
                                } catch (AnnotatedException e2) {
                                    th = e2;
                                    i4 = i3;
                                    distributionPointArr = distributionPoints;
                                    certStatus = certStatus3;
                                }
                                i3 = i4 + 1;
                                X509Certificate x509Certificate3 = x509Certificate;
                                JcaJceHelper jcaJceHelper2 = jcaJceHelper;
                                distributionPoints = distributionPointArr;
                                certStatus3 = certStatus;
                                i2 = 11;
                            }
                            certStatus = certStatus3;
                            i = 11;
                            if (certStatus.getCertStatus() == i && !reasonsMask.isAllReasons()) {
                                checkCRL(pKIXCertRevocationCheckerParameters, new DistributionPoint(new DistributionPointName(0, new GeneralNames(new GeneralName(4, PrincipalUtils.getIssuerPrincipal(x509Certificate)))), null, null), (PKIXExtendedParameters) pKIXExtendedParameters.clone(), date, date2, x509Certificate, x509Certificate2, publicKey, certStatus, reasonsMask, list, jcaJceHelper);
                                obj = 1;
                            }
                            if (obj != null) {
                                if (th instanceof AnnotatedException) {
                                    throw new AnnotatedException("No valid CRL found.", th);
                                }
                                throw th;
                            } else if (certStatus.getCertStatus() != i) {
                                if (reasonsMask.isAllReasons() && certStatus.getCertStatus() == i) {
                                    certStatus2 = certStatus;
                                    certStatus2.setCertStatus(12);
                                } else {
                                    certStatus2 = certStatus;
                                }
                                if (certStatus2.getCertStatus() != 12) {
                                    throw new AnnotatedException("Certificate status could not be determined.");
                                }
                            } else {
                                certStatus2 = certStatus;
                                simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z");
                                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("Certificate revocation after ");
                                stringBuilder.append(simpleDateFormat.format(certStatus2.getRevocationDate()));
                                stringBuilder2 = stringBuilder.toString();
                                stringBuilder = new StringBuilder();
                                stringBuilder.append(stringBuilder2);
                                stringBuilder.append(", reason: ");
                                stringBuilder.append(crlReasons[certStatus2.getCertStatus()]);
                                throw new AnnotatedException(stringBuilder.toString());
                            }
                        }
                    } catch (Throwable th2) {
                        throw new AnnotatedException("Distribution points could not be read.", th2);
                    }
                }
                certStatus = certStatus3;
                i = 11;
                th2 = null;
                obj = null;
                try {
                    checkCRL(pKIXCertRevocationCheckerParameters, new DistributionPoint(new DistributionPointName(0, new GeneralNames(new GeneralName(4, PrincipalUtils.getIssuerPrincipal(x509Certificate)))), null, null), (PKIXExtendedParameters) pKIXExtendedParameters.clone(), date, date2, x509Certificate, x509Certificate2, publicKey, certStatus, reasonsMask, list, jcaJceHelper);
                    obj = 1;
                } catch (Throwable th22) {
                    throw new AnnotatedException("Issuer from certificate for CRL could not be reencoded.", th22);
                } catch (AnnotatedException e3) {
                    th22 = e3;
                }
                if (obj != null) {
                    if (certStatus.getCertStatus() != i) {
                        certStatus2 = certStatus;
                        simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z");
                        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Certificate revocation after ");
                        stringBuilder.append(simpleDateFormat.format(certStatus2.getRevocationDate()));
                        stringBuilder2 = stringBuilder.toString();
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(stringBuilder2);
                        stringBuilder.append(", reason: ");
                        stringBuilder.append(crlReasons[certStatus2.getCertStatus()]);
                        throw new AnnotatedException(stringBuilder.toString());
                    }
                    if (reasonsMask.isAllReasons()) {
                    }
                    certStatus2 = certStatus;
                    if (certStatus2.getCertStatus() != 12) {
                        throw new AnnotatedException("Certificate status could not be determined.");
                    }
                } else if (th22 instanceof AnnotatedException) {
                    throw new AnnotatedException("No valid CRL found.", th22);
                } else {
                    throw th22;
                }
            } catch (Throwable th222) {
                throw new AnnotatedException("No additional CRL locations could be decoded from CRL distribution point extension.", th222);
            }
        } catch (Throwable th2222) {
            throw new AnnotatedException("CRL distribution point extension could not be read.", th2222);
        }
    }

    protected static PKIXPolicyNode prepareCertB(CertPath certPath, int i, List[] listArr, PKIXPolicyNode pKIXPolicyNode, int i2) throws CertPathValidatorException {
        CertPath certPath2 = certPath;
        int i3 = i;
        List[] listArr2 = listArr;
        List certificates = certPath.getCertificates();
        X509Certificate x509Certificate = (X509Certificate) certificates.get(i3);
        int size = certificates.size() - i3;
        try {
            ASN1Sequence instance = ASN1Sequence.getInstance(CertPathValidatorUtilities.getExtensionValue(x509Certificate, POLICY_MAPPINGS));
            if (instance == null) {
                return pKIXPolicyNode;
            }
            String id;
            Set hashSet;
            Map hashMap = new HashMap();
            Set<String> hashSet2 = new HashSet();
            for (int i4 = 0; i4 < instance.size(); i4++) {
                ASN1Sequence aSN1Sequence = (ASN1Sequence) instance.getObjectAt(i4);
                String id2 = ((ASN1ObjectIdentifier) aSN1Sequence.getObjectAt(0)).getId();
                id = ((ASN1ObjectIdentifier) aSN1Sequence.getObjectAt(1)).getId();
                if (hashMap.containsKey(id2)) {
                    ((Set) hashMap.get(id2)).add(id);
                } else {
                    hashSet = new HashSet();
                    hashSet.add(id);
                    hashMap.put(id2, hashSet);
                    hashSet2.add(id2);
                }
            }
            PKIXPolicyNode pKIXPolicyNode2 = pKIXPolicyNode;
            for (String str : hashSet2) {
                Iterator it;
                PKIXPolicyNode pKIXPolicyNode3;
                PKIXPolicyNode pKIXPolicyNode4;
                if (i2 > 0) {
                    Object obj;
                    for (PKIXPolicyNode pKIXPolicyNode32 : listArr2[size]) {
                        if (pKIXPolicyNode32.getValidPolicy().equals(str)) {
                            pKIXPolicyNode32.expectedPolicies = (Set) hashMap.get(str);
                            obj = 1;
                            break;
                        }
                    }
                    obj = null;
                    if (obj == null) {
                        for (PKIXPolicyNode pKIXPolicyNode322 : listArr2[size]) {
                            String validPolicy = pKIXPolicyNode322.getValidPolicy();
                            id = ANY_POLICY;
                            if (id.equals(validPolicy)) {
                                Set set = null;
                                try {
                                    Enumeration objects = ((ASN1Sequence) CertPathValidatorUtilities.getExtensionValue(x509Certificate, CERTIFICATE_POLICIES)).getObjects();
                                    while (objects.hasMoreElements()) {
                                        try {
                                            PolicyInformation instance2 = PolicyInformation.getInstance(objects.nextElement());
                                            if (id.equals(instance2.getPolicyIdentifier().getId())) {
                                                try {
                                                    set = CertPathValidatorUtilities.getQualifierSet(instance2.getPolicyQualifiers());
                                                    break;
                                                } catch (Throwable e) {
                                                    throw new ExtCertPathValidatorException("Policy qualifier info set could not be decoded.", e, certPath2, i3);
                                                }
                                            }
                                        } catch (Throwable e2) {
                                            throw new CertPathValidatorException("Policy information could not be decoded.", e2, certPath2, i3);
                                        }
                                    }
                                    hashSet = set;
                                    boolean contains = x509Certificate.getCriticalExtensionOIDs() != null ? x509Certificate.getCriticalExtensionOIDs().contains(CERTIFICATE_POLICIES) : false;
                                    pKIXPolicyNode4 = (PKIXPolicyNode) pKIXPolicyNode322.getParent();
                                    if (id.equals(pKIXPolicyNode4.getValidPolicy())) {
                                        PKIXPolicyNode pKIXPolicyNode5 = r5;
                                        pKIXPolicyNode = pKIXPolicyNode4;
                                        PKIXPolicyNode pKIXPolicyNode6 = new PKIXPolicyNode(new ArrayList(), size, (Set) hashMap.get(str), pKIXPolicyNode4, hashSet, str, contains);
                                        pKIXPolicyNode.addChild(pKIXPolicyNode5);
                                        listArr2[size].add(pKIXPolicyNode5);
                                    }
                                } catch (Throwable e22) {
                                    throw new ExtCertPathValidatorException("Certificate policies extension could not be decoded.", e22, certPath2, i3);
                                }
                            }
                        }
                        continue;
                    } else {
                        continue;
                    }
                } else if (i2 <= 0) {
                    it = listArr2[size].iterator();
                    while (it.hasNext()) {
                        pKIXPolicyNode322 = (PKIXPolicyNode) it.next();
                        if (pKIXPolicyNode322.getValidPolicy().equals(str)) {
                            ((PKIXPolicyNode) pKIXPolicyNode322.getParent()).removeChild(pKIXPolicyNode322);
                            it.remove();
                            for (int i5 = size - 1; i5 >= 0; i5--) {
                                List list = listArr2[i5];
                                pKIXPolicyNode4 = pKIXPolicyNode2;
                                for (int i6 = 0; i6 < list.size(); i6++) {
                                    PKIXPolicyNode pKIXPolicyNode7 = (PKIXPolicyNode) list.get(i6);
                                    if (!pKIXPolicyNode7.hasChildren()) {
                                        pKIXPolicyNode4 = CertPathValidatorUtilities.removePolicyNode(pKIXPolicyNode4, listArr2, pKIXPolicyNode7);
                                        if (pKIXPolicyNode4 == null) {
                                            break;
                                        }
                                    }
                                }
                                pKIXPolicyNode2 = pKIXPolicyNode4;
                            }
                        }
                    }
                }
            }
            return pKIXPolicyNode2;
        } catch (Throwable e222) {
            throw new ExtCertPathValidatorException("Policy mappings extension could not be decoded.", e222, certPath2, i3);
        }
    }

    protected static void prepareNextCertA(CertPath certPath, int i) throws CertPathValidatorException {
        try {
            ASN1Sequence instance = ASN1Sequence.getInstance(CertPathValidatorUtilities.getExtensionValue((X509Certificate) certPath.getCertificates().get(i), POLICY_MAPPINGS));
            if (instance != null) {
                int i2 = 0;
                while (i2 < instance.size()) {
                    try {
                        ASN1Sequence instance2 = ASN1Sequence.getInstance(instance.getObjectAt(i2));
                        ASN1ObjectIdentifier instance3 = ASN1ObjectIdentifier.getInstance(instance2.getObjectAt(0));
                        ASN1ObjectIdentifier instance4 = ASN1ObjectIdentifier.getInstance(instance2.getObjectAt(1));
                        String id = instance3.getId();
                        String str = ANY_POLICY;
                        if (str.equals(id)) {
                            throw new CertPathValidatorException("IssuerDomainPolicy is anyPolicy", null, certPath, i);
                        } else if (str.equals(instance4.getId())) {
                            throw new CertPathValidatorException("SubjectDomainPolicy is anyPolicy", null, certPath, i);
                        } else {
                            i2++;
                        }
                    } catch (Throwable e) {
                        throw new ExtCertPathValidatorException("Policy mappings extension contents could not be decoded.", e, certPath, i);
                    }
                }
            }
        } catch (Throwable e2) {
            throw new ExtCertPathValidatorException("Policy mappings extension could not be decoded.", e2, certPath, i);
        }
    }

    protected static void prepareNextCertG(CertPath certPath, int i, PKIXNameConstraintValidator pKIXNameConstraintValidator) throws CertPathValidatorException {
        try {
            ASN1Sequence instance = ASN1Sequence.getInstance(CertPathValidatorUtilities.getExtensionValue((X509Certificate) certPath.getCertificates().get(i), NAME_CONSTRAINTS));
            NameConstraints instance2 = instance != null ? NameConstraints.getInstance(instance) : null;
            if (instance2 != null) {
                GeneralSubtree[] permittedSubtrees = instance2.getPermittedSubtrees();
                if (permittedSubtrees != null) {
                    try {
                        pKIXNameConstraintValidator.intersectPermittedSubtree(permittedSubtrees);
                    } catch (Throwable e) {
                        throw new ExtCertPathValidatorException("Permitted subtrees cannot be build from name constraints extension.", e, certPath, i);
                    }
                }
                GeneralSubtree[] excludedSubtrees = instance2.getExcludedSubtrees();
                if (excludedSubtrees != null) {
                    int i2 = 0;
                    while (i2 != excludedSubtrees.length) {
                        try {
                            pKIXNameConstraintValidator.addExcludedSubtree(excludedSubtrees[i2]);
                            i2++;
                        } catch (Throwable e2) {
                            throw new ExtCertPathValidatorException("Excluded subtrees cannot be build from name constraints extension.", e2, certPath, i);
                        }
                    }
                }
            }
        } catch (Throwable e22) {
            throw new ExtCertPathValidatorException("Name constraints extension could not be decoded.", e22, certPath, i);
        }
    }

    protected static int prepareNextCertH1(CertPath certPath, int i, int i2) {
        return (CertPathValidatorUtilities.isSelfIssued((X509Certificate) certPath.getCertificates().get(i)) || i2 == 0) ? i2 : i2 - 1;
    }

    protected static int prepareNextCertH2(CertPath certPath, int i, int i2) {
        return (CertPathValidatorUtilities.isSelfIssued((X509Certificate) certPath.getCertificates().get(i)) || i2 == 0) ? i2 : i2 - 1;
    }

    protected static int prepareNextCertH3(CertPath certPath, int i, int i2) {
        return (CertPathValidatorUtilities.isSelfIssued((X509Certificate) certPath.getCertificates().get(i)) || i2 == 0) ? i2 : i2 - 1;
    }

    protected static int prepareNextCertI1(CertPath certPath, int i, int i2) throws CertPathValidatorException {
        try {
            ASN1Sequence instance = ASN1Sequence.getInstance(CertPathValidatorUtilities.getExtensionValue((X509Certificate) certPath.getCertificates().get(i), POLICY_CONSTRAINTS));
            if (instance != null) {
                Enumeration objects = instance.getObjects();
                while (objects.hasMoreElements()) {
                    try {
                        ASN1TaggedObject instance2 = ASN1TaggedObject.getInstance(objects.nextElement());
                        if (instance2.getTagNo() == 0) {
                            int intValueExact = ASN1Integer.getInstance(instance2, false).intValueExact();
                            if (intValueExact < i2) {
                                return intValueExact;
                            }
                        }
                    } catch (Throwable e) {
                        throw new ExtCertPathValidatorException("Policy constraints extension contents cannot be decoded.", e, certPath, i);
                    }
                }
            }
            return i2;
        } catch (Throwable e2) {
            throw new ExtCertPathValidatorException("Policy constraints extension cannot be decoded.", e2, certPath, i);
        }
    }

    protected static int prepareNextCertI2(CertPath certPath, int i, int i2) throws CertPathValidatorException {
        try {
            ASN1Sequence instance = ASN1Sequence.getInstance(CertPathValidatorUtilities.getExtensionValue((X509Certificate) certPath.getCertificates().get(i), POLICY_CONSTRAINTS));
            if (instance != null) {
                Enumeration objects = instance.getObjects();
                while (objects.hasMoreElements()) {
                    try {
                        ASN1TaggedObject instance2 = ASN1TaggedObject.getInstance(objects.nextElement());
                        if (instance2.getTagNo() == 1) {
                            int intValueExact = ASN1Integer.getInstance(instance2, false).intValueExact();
                            if (intValueExact < i2) {
                                return intValueExact;
                            }
                        }
                    } catch (Throwable e) {
                        throw new ExtCertPathValidatorException("Policy constraints extension contents cannot be decoded.", e, certPath, i);
                    }
                }
            }
            return i2;
        } catch (Throwable e2) {
            throw new ExtCertPathValidatorException("Policy constraints extension cannot be decoded.", e2, certPath, i);
        }
    }

    protected static int prepareNextCertJ(CertPath certPath, int i, int i2) throws CertPathValidatorException {
        try {
            certPath = ASN1Integer.getInstance(CertPathValidatorUtilities.getExtensionValue((X509Certificate) certPath.getCertificates().get(i), INHIBIT_ANY_POLICY));
            if (certPath != null) {
                int intValueExact = certPath.intValueExact();
                if (intValueExact < i2) {
                    return intValueExact;
                }
            }
            return i2;
        } catch (Throwable e) {
            throw new ExtCertPathValidatorException("Inhibit any-policy extension cannot be decoded.", e, certPath, i);
        }
    }

    protected static void prepareNextCertK(CertPath certPath, int i) throws CertPathValidatorException {
        try {
            BasicConstraints instance = BasicConstraints.getInstance(CertPathValidatorUtilities.getExtensionValue((X509Certificate) certPath.getCertificates().get(i), BASIC_CONSTRAINTS));
            if (instance == null) {
                throw new CertPathValidatorException("Intermediate certificate lacks BasicConstraints", null, certPath, i);
            } else if (!instance.isCA()) {
                throw new CertPathValidatorException("Not a CA certificate", null, certPath, i);
            }
        } catch (Throwable e) {
            throw new ExtCertPathValidatorException("Basic constraints extension cannot be decoded.", e, certPath, i);
        }
    }

    protected static int prepareNextCertL(CertPath certPath, int i, int i2) throws CertPathValidatorException {
        if (CertPathValidatorUtilities.isSelfIssued((X509Certificate) certPath.getCertificates().get(i))) {
            return i2;
        }
        if (i2 > 0) {
            return i2 - 1;
        }
        throw new ExtCertPathValidatorException("Max path length not greater than zero", null, certPath, i);
    }

    protected static int prepareNextCertM(CertPath certPath, int i, int i2) throws CertPathValidatorException {
        try {
            certPath = BasicConstraints.getInstance(CertPathValidatorUtilities.getExtensionValue((X509Certificate) certPath.getCertificates().get(i), BASIC_CONSTRAINTS));
            if (certPath != null) {
                BigInteger pathLenConstraint = certPath.getPathLenConstraint();
                if (pathLenConstraint != null) {
                    int intValue = pathLenConstraint.intValue();
                    if (intValue < i2) {
                        return intValue;
                    }
                }
            }
            return i2;
        } catch (Throwable e) {
            throw new ExtCertPathValidatorException("Basic constraints extension cannot be decoded.", e, certPath, i);
        }
    }

    protected static void prepareNextCertN(CertPath certPath, int i) throws CertPathValidatorException {
        boolean[] keyUsage = ((X509Certificate) certPath.getCertificates().get(i)).getKeyUsage();
        if (keyUsage == null) {
            return;
        }
        if (keyUsage.length <= 5 || !keyUsage[5]) {
            throw new ExtCertPathValidatorException("Issuer certificate keyusage extension is critical and does not permit key signing.", null, certPath, i);
        }
    }

    protected static void prepareNextCertO(CertPath certPath, int i, Set set, List list) throws CertPathValidatorException {
        X509Certificate x509Certificate = (X509Certificate) certPath.getCertificates().get(i);
        for (PKIXCertPathChecker check : list) {
            try {
                check.check(x509Certificate, set);
            } catch (CertPathValidatorException e) {
                throw new CertPathValidatorException(e.getMessage(), e.getCause(), certPath, i);
            }
        }
        if (!set.isEmpty()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Certificate has unsupported critical extension: ");
            stringBuilder.append(set);
            throw new ExtCertPathValidatorException(stringBuilder.toString(), null, certPath, i);
        }
    }

    protected static void processCRLB1(DistributionPoint distributionPoint, Object obj, X509CRL x509crl) throws AnnotatedException {
        ASN1Primitive extensionValue = CertPathValidatorUtilities.getExtensionValue(x509crl, ISSUING_DISTRIBUTION_POINT);
        Object obj2 = (extensionValue == null || !IssuingDistributionPoint.getInstance(extensionValue).isIndirectCRL()) ? null : 1;
        try {
            byte[] encoded = PrincipalUtils.getIssuerPrincipal(x509crl).getEncoded();
            if (distributionPoint.getCRLIssuer() != null) {
                GeneralName[] names = distributionPoint.getCRLIssuer().getNames();
                obj = null;
                for (int i = 0; i < names.length; i++) {
                    if (names[i].getTagNo() == 4) {
                        try {
                            if (Arrays.areEqual(names[i].getName().toASN1Primitive().getEncoded(), encoded)) {
                                obj = 1;
                            }
                        } catch (Throwable e) {
                            throw new AnnotatedException("CRL issuer information from distribution point cannot be decoded.", e);
                        }
                    }
                }
                if (obj != null) {
                    if (obj2 == null) {
                        throw new AnnotatedException("Distribution point contains cRLIssuer field but CRL is not indirect.");
                    }
                }
                if (obj == null) {
                    throw new AnnotatedException("CRL issuer of CRL does not match CRL issuer of distribution point.");
                }
            } else {
                obj = PrincipalUtils.getIssuerPrincipal(x509crl).equals(PrincipalUtils.getEncodedIssuerPrincipal(obj)) ? 1 : null;
            }
            if (obj == null) {
                throw new AnnotatedException("Cannot find matching CRL issuer for certificate.");
            }
        } catch (Throwable e2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Exception encoding CRL issuer: ");
            stringBuilder.append(e2.getMessage());
            throw new AnnotatedException(stringBuilder.toString(), e2);
        }
    }

    protected static void processCRLB2(DistributionPoint distributionPoint, Object obj, X509CRL x509crl) throws AnnotatedException {
        try {
            IssuingDistributionPoint instance = IssuingDistributionPoint.getInstance(CertPathValidatorUtilities.getExtensionValue(x509crl, ISSUING_DISTRIBUTION_POINT));
            if (instance != null) {
                if (instance.getDistributionPoint() != null) {
                    GeneralName[] names;
                    DistributionPointName distributionPoint2 = IssuingDistributionPoint.getInstance(instance).getDistributionPoint();
                    List arrayList = new ArrayList();
                    int i = 0;
                    if (distributionPoint2.getType() == 0) {
                        names = GeneralNames.getInstance(distributionPoint2.getName()).getNames();
                        for (Object add : names) {
                            arrayList.add(add);
                        }
                    }
                    if (distributionPoint2.getType() == 1) {
                        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
                        try {
                            Enumeration objects = ASN1Sequence.getInstance(PrincipalUtils.getIssuerPrincipal(x509crl)).getObjects();
                            while (objects.hasMoreElements()) {
                                aSN1EncodableVector.add((ASN1Encodable) objects.nextElement());
                            }
                            aSN1EncodableVector.add(distributionPoint2.getName());
                            arrayList.add(new GeneralName(X500Name.getInstance(new DERSequence(aSN1EncodableVector))));
                        } catch (Throwable e) {
                            throw new AnnotatedException("Could not read CRL issuer.", e);
                        }
                    }
                    String str = "No match for certificate CRL issuing distribution point name to cRLIssuer CRL distribution point.";
                    GeneralName[] names2;
                    if (distributionPoint.getDistributionPoint() != null) {
                        int i2;
                        DistributionPointName distributionPoint3 = distributionPoint.getDistributionPoint();
                        names = null;
                        if (distributionPoint3.getType() == 0) {
                            names = GeneralNames.getInstance(distributionPoint3.getName()).getNames();
                        }
                        if (distributionPoint3.getType() == 1) {
                            if (distributionPoint.getCRLIssuer() != null) {
                                names2 = distributionPoint.getCRLIssuer().getNames();
                            } else {
                                names2 = new GeneralName[1];
                                try {
                                    names2[0] = new GeneralName(PrincipalUtils.getEncodedIssuerPrincipal(obj));
                                } catch (Throwable e2) {
                                    throw new AnnotatedException("Could not read certificate issuer.", e2);
                                }
                            }
                            names = names2;
                            for (i2 = 0; i2 < names.length; i2++) {
                                Enumeration objects2 = ASN1Sequence.getInstance(names[i2].getName().toASN1Primitive()).getObjects();
                                ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector();
                                while (objects2.hasMoreElements()) {
                                    aSN1EncodableVector2.add((ASN1Encodable) objects2.nextElement());
                                }
                                aSN1EncodableVector2.add(distributionPoint3.getName());
                                names[i2] = new GeneralName(X500Name.getInstance(new DERSequence(aSN1EncodableVector2)));
                            }
                        }
                        if (names != null) {
                            for (Object contains : names) {
                                if (arrayList.contains(contains)) {
                                    i = 1;
                                    break;
                                }
                            }
                        }
                        if (i == 0) {
                            throw new AnnotatedException(str);
                        }
                    } else if (distributionPoint.getCRLIssuer() != null) {
                        names2 = distributionPoint.getCRLIssuer().getNames();
                        for (Object contains2 : names2) {
                            if (arrayList.contains(contains2)) {
                                i = 1;
                                break;
                            }
                        }
                        if (i == 0) {
                            throw new AnnotatedException(str);
                        }
                    } else {
                        throw new AnnotatedException("Either the cRLIssuer or the distributionPoint field must be contained in DistributionPoint.");
                    }
                }
                try {
                    BasicConstraints instance2 = BasicConstraints.getInstance(CertPathValidatorUtilities.getExtensionValue((X509Extension) obj, BASIC_CONSTRAINTS));
                    if (obj instanceof X509Certificate) {
                        if (instance.onlyContainsUserCerts() && instance2 != null) {
                            if (instance2.isCA()) {
                                throw new AnnotatedException("CA Cert CRL only contains user certificates.");
                            }
                        }
                        if (instance.onlyContainsCACerts()) {
                            if (instance2 == null || !instance2.isCA()) {
                                throw new AnnotatedException("End CRL only contains CA certificates.");
                            }
                        }
                    }
                    if (instance.onlyContainsAttributeCerts()) {
                        throw new AnnotatedException("onlyContainsAttributeCerts boolean is asserted.");
                    }
                } catch (Throwable e22) {
                    throw new AnnotatedException("Basic constraints extension could not be decoded.", e22);
                }
            }
        } catch (Throwable e222) {
            throw new AnnotatedException("Issuing distribution point extension could not be decoded.", e222);
        }
    }

    protected static void processCRLC(X509CRL x509crl, X509CRL x509crl2, PKIXExtendedParameters pKIXExtendedParameters) throws AnnotatedException {
        if (x509crl != null) {
            if (x509crl.hasUnsupportedCriticalExtension()) {
                throw new AnnotatedException("delta CRL has unsupported critical extensions");
            }
            try {
                ASN1Object instance = IssuingDistributionPoint.getInstance(CertPathValidatorUtilities.getExtensionValue(x509crl2, ISSUING_DISTRIBUTION_POINT));
                if (pKIXExtendedParameters.isUseDeltasEnabled()) {
                    if (PrincipalUtils.getIssuerPrincipal(x509crl).equals(PrincipalUtils.getIssuerPrincipal(x509crl2))) {
                        try {
                            ASN1Primitive extensionValue;
                            ASN1Primitive extensionValue2;
                            IssuingDistributionPoint instance2 = IssuingDistributionPoint.getInstance(CertPathValidatorUtilities.getExtensionValue(x509crl, ISSUING_DISTRIBUTION_POINT));
                            Object obj = 1;
                            if (instance == null) {
                                if (instance2 == null) {
                                    if (obj != null) {
                                        try {
                                            extensionValue = CertPathValidatorUtilities.getExtensionValue(x509crl2, AUTHORITY_KEY_IDENTIFIER);
                                            try {
                                                extensionValue2 = CertPathValidatorUtilities.getExtensionValue(x509crl, AUTHORITY_KEY_IDENTIFIER);
                                                if (extensionValue != null) {
                                                    throw new AnnotatedException("CRL authority key identifier is null.");
                                                } else if (extensionValue2 != null) {
                                                    throw new AnnotatedException("Delta CRL authority key identifier is null.");
                                                } else if (extensionValue.equals(extensionValue2)) {
                                                    throw new AnnotatedException("Delta CRL authority key identifier does not match complete CRL authority key identifier.");
                                                }
                                            } catch (Throwable e) {
                                                throw new AnnotatedException("Authority key identifier extension could not be extracted from delta CRL.", e);
                                            }
                                        } catch (Throwable e2) {
                                            throw new AnnotatedException("Authority key identifier extension could not be extracted from complete CRL.", e2);
                                        }
                                    }
                                    throw new AnnotatedException("Issuing distribution point extension from delta CRL and complete CRL does not match.");
                                }
                            } else if (instance.equals(instance2)) {
                                if (obj != null) {
                                    throw new AnnotatedException("Issuing distribution point extension from delta CRL and complete CRL does not match.");
                                }
                                extensionValue = CertPathValidatorUtilities.getExtensionValue(x509crl2, AUTHORITY_KEY_IDENTIFIER);
                                extensionValue2 = CertPathValidatorUtilities.getExtensionValue(x509crl, AUTHORITY_KEY_IDENTIFIER);
                                if (extensionValue != null) {
                                    throw new AnnotatedException("CRL authority key identifier is null.");
                                } else if (extensionValue2 != null) {
                                    throw new AnnotatedException("Delta CRL authority key identifier is null.");
                                } else if (extensionValue.equals(extensionValue2)) {
                                    throw new AnnotatedException("Delta CRL authority key identifier does not match complete CRL authority key identifier.");
                                }
                            }
                            obj = null;
                            if (obj != null) {
                                extensionValue = CertPathValidatorUtilities.getExtensionValue(x509crl2, AUTHORITY_KEY_IDENTIFIER);
                                extensionValue2 = CertPathValidatorUtilities.getExtensionValue(x509crl, AUTHORITY_KEY_IDENTIFIER);
                                if (extensionValue != null) {
                                    throw new AnnotatedException("CRL authority key identifier is null.");
                                } else if (extensionValue2 != null) {
                                    throw new AnnotatedException("Delta CRL authority key identifier is null.");
                                } else if (extensionValue.equals(extensionValue2)) {
                                    throw new AnnotatedException("Delta CRL authority key identifier does not match complete CRL authority key identifier.");
                                }
                            } else {
                                throw new AnnotatedException("Issuing distribution point extension from delta CRL and complete CRL does not match.");
                            }
                        } catch (Throwable e22) {
                            throw new AnnotatedException("Issuing distribution point extension from delta CRL could not be decoded.", e22);
                        }
                    }
                    throw new AnnotatedException("Complete CRL issuer does not match delta CRL issuer.");
                }
            } catch (Throwable e222) {
                throw new AnnotatedException("Issuing distribution point extension could not be decoded.", e222);
            }
        }
    }

    protected static ReasonsMask processCRLD(X509CRL x509crl, DistributionPoint distributionPoint) throws AnnotatedException {
        try {
            IssuingDistributionPoint instance = IssuingDistributionPoint.getInstance(CertPathValidatorUtilities.getExtensionValue(x509crl, ISSUING_DISTRIBUTION_POINT));
            if (instance != null && instance.getOnlySomeReasons() != null && distributionPoint.getReasons() != null) {
                return new ReasonsMask(distributionPoint.getReasons()).intersect(new ReasonsMask(instance.getOnlySomeReasons()));
            }
            if ((instance == null || instance.getOnlySomeReasons() == null) && distributionPoint.getReasons() == null) {
                return ReasonsMask.allReasons;
            }
            return (distributionPoint.getReasons() == null ? ReasonsMask.allReasons : new ReasonsMask(distributionPoint.getReasons())).intersect(instance == null ? ReasonsMask.allReasons : new ReasonsMask(instance.getOnlySomeReasons()));
        } catch (Throwable e) {
            throw new AnnotatedException("Issuing distribution point extension could not be decoded.", e);
        }
    }

    protected static Set processCRLF(X509CRL x509crl, Object obj, X509Certificate x509Certificate, PublicKey publicKey, PKIXExtendedParameters pKIXExtendedParameters, List list, JcaJceHelper jcaJceHelper) throws AnnotatedException {
        CertSelector x509CertSelector = new X509CertSelector();
        try {
            x509CertSelector.setSubject(PrincipalUtils.getIssuerPrincipal(x509crl).getEncoded());
            PKIXCertStoreSelector build = new PKIXCertStoreSelector.Builder(x509CertSelector).build();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            try {
                int i;
                CertPathValidatorUtilities.findCertificates(linkedHashSet, build, pKIXExtendedParameters.getCertificateStores());
                CertPathValidatorUtilities.findCertificates(linkedHashSet, build, pKIXExtendedParameters.getCertStores());
                linkedHashSet.add(x509Certificate);
                Iterator it = linkedHashSet.iterator();
                List arrayList = new ArrayList();
                List arrayList2 = new ArrayList();
                while (true) {
                    i = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    X509Certificate x509Certificate2 = (X509Certificate) it.next();
                    if (x509Certificate2.equals(x509Certificate)) {
                        arrayList.add(x509Certificate2);
                        arrayList2.add(publicKey);
                    } else {
                        try {
                            CertPathBuilderSpi pKIXCertPathBuilderSpi_8 = revChkClass != null ? new PKIXCertPathBuilderSpi_8(true) : new PKIXCertPathBuilderSpi(true);
                            CertSelector x509CertSelector2 = new X509CertSelector();
                            x509CertSelector2.setCertificate(x509Certificate2);
                            Builder targetConstraints = new Builder(pKIXExtendedParameters).setTargetConstraints(new PKIXCertStoreSelector.Builder(x509CertSelector2).build());
                            if (list.contains(x509Certificate2)) {
                                targetConstraints.setRevocationEnabled(false);
                            } else {
                                targetConstraints.setRevocationEnabled(true);
                            }
                            List certificates = pKIXCertPathBuilderSpi_8.engineBuild(new PKIXExtendedBuilderParameters.Builder(targetConstraints.build()).build()).getCertPath().getCertificates();
                            arrayList.add(x509Certificate2);
                            arrayList2.add(CertPathValidatorUtilities.getNextWorkingKey(certificates, 0, jcaJceHelper));
                        } catch (Throwable e) {
                            throw new AnnotatedException("CertPath for CRL signer failed to validate.", e);
                        } catch (Throwable e2) {
                            throw new AnnotatedException("Public key of issuer certificate of CRL could not be retrieved.", e2);
                        } catch (Exception e3) {
                            throw new AnnotatedException(e3.getMessage());
                        }
                    }
                }
                Set hashSet = new HashSet();
                AnnotatedException annotatedException = null;
                while (i < arrayList.size()) {
                    boolean[] keyUsage = ((X509Certificate) arrayList.get(i)).getKeyUsage();
                    if (keyUsage == null || (keyUsage.length > 6 && keyUsage[6])) {
                        hashSet.add(arrayList2.get(i));
                    } else {
                        annotatedException = new AnnotatedException("Issuer certificate key usage extension does not permit CRL signing.");
                    }
                    i++;
                }
                if (hashSet.isEmpty()) {
                    if (annotatedException == null) {
                        throw new AnnotatedException("Cannot find a valid issuer certificate.");
                    }
                }
                if (hashSet.isEmpty()) {
                    if (annotatedException != null) {
                        throw annotatedException;
                    }
                }
                return hashSet;
            } catch (Throwable e22) {
                throw new AnnotatedException("Issuer certificate for CRL cannot be searched.", e22);
            }
        } catch (Throwable e222) {
            throw new AnnotatedException("Subject criteria for certificate selector to find issuer certificate for CRL could not be set.", e222);
        }
    }

    protected static PublicKey processCRLG(X509CRL x509crl, Set set) throws AnnotatedException {
        Throwable th = null;
        for (PublicKey publicKey : set) {
            try {
                x509crl.verify(publicKey);
                return publicKey;
            } catch (Exception e) {
                th = e;
            }
        }
        throw new AnnotatedException("Cannot verify CRL.", th);
    }

    protected static X509CRL processCRLH(Set set, PublicKey publicKey) throws AnnotatedException {
        Throwable th = null;
        for (X509CRL x509crl : set) {
            try {
                x509crl.verify(publicKey);
                return x509crl;
            } catch (Exception e) {
                th = e;
            }
        }
        if (th == null) {
            return null;
        }
        throw new AnnotatedException("Cannot verify delta CRL.", th);
    }

    protected static void processCRLI(Date date, X509CRL x509crl, Object obj, CertStatus certStatus, PKIXExtendedParameters pKIXExtendedParameters) throws AnnotatedException {
        if (pKIXExtendedParameters.isUseDeltasEnabled() && x509crl != null) {
            CertPathValidatorUtilities.getCertStatus(date, x509crl, obj, certStatus);
        }
    }

    protected static void processCRLJ(Date date, X509CRL x509crl, Object obj, CertStatus certStatus) throws AnnotatedException {
        if (certStatus.getCertStatus() == 11) {
            CertPathValidatorUtilities.getCertStatus(date, x509crl, obj, certStatus);
        }
    }

    protected static void processCertA(CertPath certPath, PKIXExtendedParameters pKIXExtendedParameters, Date date, PKIXCertRevocationChecker pKIXCertRevocationChecker, int i, PublicKey publicKey, boolean z, X500Name x500Name, X509Certificate x509Certificate) throws CertPathValidatorException {
        Throwable th;
        StringBuilder stringBuilder;
        CertPath certPath2 = certPath;
        PKIXCertRevocationChecker pKIXCertRevocationChecker2 = pKIXCertRevocationChecker;
        int i2 = i;
        X500Name x500Name2 = x500Name;
        String str = "Could not validate certificate: ";
        X509Certificate x509Certificate2 = (X509Certificate) certPath.getCertificates().get(i2);
        if (z) {
            PublicKey publicKey2 = publicKey;
        } else {
            try {
                CertPathValidatorUtilities.verifyX509Certificate(x509Certificate2, publicKey, pKIXExtendedParameters.getSigProvider());
            } catch (Throwable e) {
                throw new ExtCertPathValidatorException("Could not validate certificate signature.", e, certPath, i2);
            }
        }
        try {
            Date date2 = date;
            date2 = CertPathValidatorUtilities.getValidCertDateFromValidityModel(date, pKIXExtendedParameters.getValidityModel(), certPath, i2);
            try {
                x509Certificate2.checkValidity(date2);
                if (pKIXCertRevocationChecker2 != null) {
                    pKIXCertRevocationChecker2.initialize(new PKIXCertRevocationCheckerParameters(pKIXExtendedParameters, date2, certPath, i, x509Certificate, publicKey));
                    pKIXCertRevocationChecker2.check(x509Certificate2);
                }
                X500Name issuerPrincipal = PrincipalUtils.getIssuerPrincipal(x509Certificate2);
                if (!issuerPrincipal.equals(x500Name2)) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("IssuerName(");
                    stringBuilder2.append(issuerPrincipal);
                    stringBuilder2.append(") does not match SubjectName(");
                    stringBuilder2.append(x500Name2);
                    stringBuilder2.append(") of signing certificate.");
                    throw new ExtCertPathValidatorException(stringBuilder2.toString(), null, certPath, i2);
                }
            } catch (Throwable e2) {
                th = e2;
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(th.getMessage());
                throw new ExtCertPathValidatorException(stringBuilder.toString(), th, certPath, i2);
            } catch (Throwable e22) {
                th = e22;
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(th.getMessage());
                throw new ExtCertPathValidatorException(stringBuilder.toString(), th, certPath, i2);
            }
        } catch (Throwable e222) {
            throw new ExtCertPathValidatorException("Could not validate time of certificate.", e222, certPath, i2);
        }
    }

    protected static void processCertBC(CertPath certPath, int i, PKIXNameConstraintValidator pKIXNameConstraintValidator, boolean z) throws CertPathValidatorException {
        List certificates = certPath.getCertificates();
        X509Certificate x509Certificate = (X509Certificate) certificates.get(i);
        int size = certificates.size();
        int i2 = size - i;
        if (!CertPathValidatorUtilities.isSelfIssued(x509Certificate) || (i2 >= size && !z)) {
            try {
                ASN1Sequence instance = ASN1Sequence.getInstance(PrincipalUtils.getSubjectPrincipal(x509Certificate));
                try {
                    pKIXNameConstraintValidator.checkPermittedDN(instance);
                    pKIXNameConstraintValidator.checkExcludedDN(instance);
                    try {
                        GeneralNames instance2 = GeneralNames.getInstance(CertPathValidatorUtilities.getExtensionValue(x509Certificate, SUBJECT_ALTERNATIVE_NAME));
                        RDN[] rDNs = X500Name.getInstance(instance).getRDNs(BCStyle.EmailAddress);
                        int i3 = 0;
                        i2 = 0;
                        while (i2 != rDNs.length) {
                            GeneralName generalName = new GeneralName(1, ((ASN1String) rDNs[i2].getFirst().getValue()).getString());
                            try {
                                pKIXNameConstraintValidator.checkPermitted(generalName);
                                pKIXNameConstraintValidator.checkExcluded(generalName);
                                i2++;
                            } catch (Throwable e) {
                                throw new CertPathValidatorException("Subtree check for certificate subject alternative email failed.", e, certPath, i);
                            }
                        }
                        if (instance2 != null) {
                            try {
                                GeneralName[] names = instance2.getNames();
                                while (i3 < names.length) {
                                    try {
                                        pKIXNameConstraintValidator.checkPermitted(names[i3]);
                                        pKIXNameConstraintValidator.checkExcluded(names[i3]);
                                        i3++;
                                    } catch (Throwable e2) {
                                        throw new CertPathValidatorException("Subtree check for certificate subject alternative name failed.", e2, certPath, i);
                                    }
                                }
                            } catch (Throwable e22) {
                                throw new CertPathValidatorException("Subject alternative name contents could not be decoded.", e22, certPath, i);
                            }
                        }
                    } catch (Throwable e222) {
                        throw new CertPathValidatorException("Subject alternative name extension could not be decoded.", e222, certPath, i);
                    }
                } catch (Throwable e2222) {
                    throw new CertPathValidatorException("Subtree check for certificate subject failed.", e2222, certPath, i);
                }
            } catch (Throwable e22222) {
                throw new CertPathValidatorException("Exception extracting subject name when checking subtrees.", e22222, certPath, i);
            }
        }
    }

    protected static PKIXPolicyNode processCertD(CertPath certPath, int i, Set set, PKIXPolicyNode pKIXPolicyNode, List[] listArr, int i2, boolean z) throws CertPathValidatorException {
        CertPath certPath2 = certPath;
        int i3 = i;
        Set set2 = set;
        List[] listArr2 = listArr;
        List certificates = certPath.getCertificates();
        X509Certificate x509Certificate = (X509Certificate) certificates.get(i3);
        int size = certificates.size();
        int i4 = size - i3;
        try {
            ASN1Sequence instance = ASN1Sequence.getInstance(CertPathValidatorUtilities.getExtensionValue(x509Certificate, CERTIFICATE_POLICIES));
            if (instance == null || pKIXPolicyNode == null) {
                return null;
            }
            String str;
            Set qualifierSet;
            Object obj;
            Enumeration objects;
            PolicyInformation instance2;
            Set qualifierSet2;
            List list;
            PKIXPolicyNode pKIXPolicyNode2;
            String str2;
            String str3;
            Iterator children;
            PKIXPolicyNode pKIXPolicyNode3;
            PKIXPolicyNode pKIXPolicyNode4;
            PKIXPolicyNode pKIXPolicyNode5;
            int i5;
            PKIXPolicyNode pKIXPolicyNode6;
            int i6;
            boolean contains;
            int i7;
            Enumeration objects2 = instance.getObjects();
            Collection hashSet = new HashSet();
            while (true) {
                boolean hasMoreElements = objects2.hasMoreElements();
                str = ANY_POLICY;
                if (!hasMoreElements) {
                    break;
                }
                PolicyInformation instance3 = PolicyInformation.getInstance(objects2.nextElement());
                ASN1ObjectIdentifier policyIdentifier = instance3.getPolicyIdentifier();
                hashSet.add(policyIdentifier.getId());
                if (!str.equals(policyIdentifier.getId())) {
                    try {
                        qualifierSet = CertPathValidatorUtilities.getQualifierSet(instance3.getPolicyQualifiers());
                        if (!CertPathValidatorUtilities.processCertD1i(i4, listArr2, policyIdentifier, qualifierSet)) {
                            CertPathValidatorUtilities.processCertD1ii(i4, listArr2, policyIdentifier, qualifierSet);
                        }
                    } catch (Throwable e) {
                        throw new ExtCertPathValidatorException("Policy qualifier info set could not be build.", e, certPath2, i3);
                    }
                }
            }
            if (!set.isEmpty()) {
                if (!set2.contains(str)) {
                    Collection hashSet2 = new HashSet();
                    for (Object obj2 : set) {
                        if (hashSet.contains(obj2)) {
                            hashSet2.add(obj2);
                        }
                    }
                    set.clear();
                    set2.addAll(hashSet2);
                    if (i2 > 0 || ((i4 < size || z) && CertPathValidatorUtilities.isSelfIssued(x509Certificate))) {
                        objects = instance.getObjects();
                        while (objects.hasMoreElements()) {
                            instance2 = PolicyInformation.getInstance(objects.nextElement());
                            if (str.equals(instance2.getPolicyIdentifier().getId())) {
                                qualifierSet2 = CertPathValidatorUtilities.getQualifierSet(instance2.getPolicyQualifiers());
                                list = listArr2[i4 - 1];
                                for (size = 0; size < list.size(); size++) {
                                    pKIXPolicyNode2 = (PKIXPolicyNode) list.get(size);
                                    for (Object next : pKIXPolicyNode2.getExpectedPolicies()) {
                                        if (next instanceof String) {
                                            str2 = (String) next;
                                        } else if (next instanceof ASN1ObjectIdentifier) {
                                            str2 = ((ASN1ObjectIdentifier) next).getId();
                                        }
                                        str3 = str2;
                                        children = pKIXPolicyNode2.getChildren();
                                        obj2 = null;
                                        while (children.hasNext()) {
                                            if (str3.equals(((PKIXPolicyNode) children.next()).getValidPolicy())) {
                                                obj2 = 1;
                                            }
                                        }
                                        if (obj2 == null) {
                                            qualifierSet = new HashSet();
                                            qualifierSet.add(str3);
                                            pKIXPolicyNode3 = pKIXPolicyNode4;
                                            pKIXPolicyNode4 = new PKIXPolicyNode(new ArrayList(), i4, qualifierSet, pKIXPolicyNode2, qualifierSet2, str3, false);
                                            pKIXPolicyNode2.addChild(pKIXPolicyNode3);
                                            listArr2[i4].add(pKIXPolicyNode3);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    pKIXPolicyNode5 = pKIXPolicyNode;
                    for (i5 = i4 - 1; i5 >= 0; i5--) {
                        list = listArr2[i5];
                        pKIXPolicyNode6 = pKIXPolicyNode5;
                        for (i6 = 0; i6 < list.size(); i6++) {
                            pKIXPolicyNode4 = (PKIXPolicyNode) list.get(i6);
                            if (pKIXPolicyNode4.hasChildren()) {
                                pKIXPolicyNode6 = CertPathValidatorUtilities.removePolicyNode(pKIXPolicyNode6, listArr2, pKIXPolicyNode4);
                                if (pKIXPolicyNode6 != null) {
                                    break;
                                }
                            }
                        }
                        pKIXPolicyNode5 = pKIXPolicyNode6;
                    }
                    set2 = x509Certificate.getCriticalExtensionOIDs();
                    if (set2 != null) {
                        contains = set2.contains(CERTIFICATE_POLICIES);
                        list = listArr2[i4];
                        for (i7 = 0; i7 < list.size(); i7++) {
                            ((PKIXPolicyNode) list.get(i7)).setCritical(contains);
                        }
                    }
                    return pKIXPolicyNode5;
                }
            }
            set.clear();
            set2.addAll(hashSet);
            objects = instance.getObjects();
            while (objects.hasMoreElements()) {
                instance2 = PolicyInformation.getInstance(objects.nextElement());
                if (str.equals(instance2.getPolicyIdentifier().getId())) {
                    qualifierSet2 = CertPathValidatorUtilities.getQualifierSet(instance2.getPolicyQualifiers());
                    list = listArr2[i4 - 1];
                    for (size = 0; size < list.size(); size++) {
                        pKIXPolicyNode2 = (PKIXPolicyNode) list.get(size);
                        for (Object next2 : pKIXPolicyNode2.getExpectedPolicies()) {
                            if (next2 instanceof String) {
                                str2 = (String) next2;
                            } else if (next2 instanceof ASN1ObjectIdentifier) {
                                str2 = ((ASN1ObjectIdentifier) next2).getId();
                            }
                            str3 = str2;
                            children = pKIXPolicyNode2.getChildren();
                            obj2 = null;
                            while (children.hasNext()) {
                                if (str3.equals(((PKIXPolicyNode) children.next()).getValidPolicy())) {
                                    obj2 = 1;
                                }
                            }
                            if (obj2 == null) {
                                qualifierSet = new HashSet();
                                qualifierSet.add(str3);
                                pKIXPolicyNode3 = pKIXPolicyNode4;
                                pKIXPolicyNode4 = new PKIXPolicyNode(new ArrayList(), i4, qualifierSet, pKIXPolicyNode2, qualifierSet2, str3, false);
                                pKIXPolicyNode2.addChild(pKIXPolicyNode3);
                                listArr2[i4].add(pKIXPolicyNode3);
                            }
                        }
                    }
                    pKIXPolicyNode5 = pKIXPolicyNode;
                    for (i5 = i4 - 1; i5 >= 0; i5--) {
                        list = listArr2[i5];
                        pKIXPolicyNode6 = pKIXPolicyNode5;
                        for (i6 = 0; i6 < list.size(); i6++) {
                            pKIXPolicyNode4 = (PKIXPolicyNode) list.get(i6);
                            if (pKIXPolicyNode4.hasChildren()) {
                                pKIXPolicyNode6 = CertPathValidatorUtilities.removePolicyNode(pKIXPolicyNode6, listArr2, pKIXPolicyNode4);
                                if (pKIXPolicyNode6 != null) {
                                    break;
                                }
                            }
                        }
                        pKIXPolicyNode5 = pKIXPolicyNode6;
                    }
                    set2 = x509Certificate.getCriticalExtensionOIDs();
                    if (set2 != null) {
                        contains = set2.contains(CERTIFICATE_POLICIES);
                        list = listArr2[i4];
                        for (i7 = 0; i7 < list.size(); i7++) {
                            ((PKIXPolicyNode) list.get(i7)).setCritical(contains);
                        }
                    }
                    return pKIXPolicyNode5;
                }
            }
            pKIXPolicyNode5 = pKIXPolicyNode;
            for (i5 = i4 - 1; i5 >= 0; i5--) {
                list = listArr2[i5];
                pKIXPolicyNode6 = pKIXPolicyNode5;
                for (i6 = 0; i6 < list.size(); i6++) {
                    pKIXPolicyNode4 = (PKIXPolicyNode) list.get(i6);
                    if (pKIXPolicyNode4.hasChildren()) {
                        pKIXPolicyNode6 = CertPathValidatorUtilities.removePolicyNode(pKIXPolicyNode6, listArr2, pKIXPolicyNode4);
                        if (pKIXPolicyNode6 != null) {
                            break;
                        }
                    }
                }
                pKIXPolicyNode5 = pKIXPolicyNode6;
            }
            set2 = x509Certificate.getCriticalExtensionOIDs();
            if (set2 != null) {
                contains = set2.contains(CERTIFICATE_POLICIES);
                list = listArr2[i4];
                for (i7 = 0; i7 < list.size(); i7++) {
                    ((PKIXPolicyNode) list.get(i7)).setCritical(contains);
                }
            }
            return pKIXPolicyNode5;
        } catch (Throwable e2) {
            throw new ExtCertPathValidatorException("Could not read certificate policies extension from certificate.", e2, certPath2, i3);
        }
    }

    protected static PKIXPolicyNode processCertE(CertPath certPath, int i, PKIXPolicyNode pKIXPolicyNode) throws CertPathValidatorException {
        try {
            certPath = ASN1Sequence.getInstance(CertPathValidatorUtilities.getExtensionValue((X509Certificate) certPath.getCertificates().get(i), CERTIFICATE_POLICIES));
            return certPath == null ? null : pKIXPolicyNode;
        } catch (Throwable e) {
            throw new ExtCertPathValidatorException("Could not read certificate policies extension from certificate.", e, certPath, i);
        }
    }

    protected static void processCertF(CertPath certPath, int i, PKIXPolicyNode pKIXPolicyNode, int i2) throws CertPathValidatorException {
        if (i2 > 0) {
            return;
        }
        if (pKIXPolicyNode == null) {
            throw new ExtCertPathValidatorException("No valid policy tree found when one expected.", null, certPath, i);
        }
    }

    protected static int wrapupCertA(int i, X509Certificate x509Certificate) {
        return (CertPathValidatorUtilities.isSelfIssued(x509Certificate) || i == 0) ? i : i - 1;
    }

    protected static int wrapupCertB(CertPath certPath, int i, int i2) throws CertPathValidatorException {
        try {
            ASN1Sequence instance = ASN1Sequence.getInstance(CertPathValidatorUtilities.getExtensionValue((X509Certificate) certPath.getCertificates().get(i), POLICY_CONSTRAINTS));
            if (instance != null) {
                Enumeration objects = instance.getObjects();
                while (objects.hasMoreElements()) {
                    ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) objects.nextElement();
                    if (aSN1TaggedObject.getTagNo() == 0) {
                        try {
                            if (ASN1Integer.getInstance(aSN1TaggedObject, false).intValueExact() == 0) {
                                return 0;
                            }
                        } catch (Throwable e) {
                            throw new ExtCertPathValidatorException("Policy constraints requireExplicitPolicy field could not be decoded.", e, certPath, i);
                        }
                    }
                }
            }
            return i2;
        } catch (Throwable e2) {
            throw new ExtCertPathValidatorException("Policy constraints could not be decoded.", e2, certPath, i);
        }
    }

    protected static void wrapupCertF(CertPath certPath, int i, List list, Set set) throws CertPathValidatorException {
        X509Certificate x509Certificate = (X509Certificate) certPath.getCertificates().get(i);
        for (PKIXCertPathChecker check : list) {
            try {
                check.check(x509Certificate, set);
            } catch (Throwable e) {
                throw new ExtCertPathValidatorException(e.getMessage(), e, certPath, i);
            } catch (Throwable e2) {
                throw new CertPathValidatorException("Additional certificate path checker failed.", e2, certPath, i);
            }
        }
        if (!set.isEmpty()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Certificate has unsupported critical extension: ");
            stringBuilder.append(set);
            throw new ExtCertPathValidatorException(stringBuilder.toString(), null, certPath, i);
        }
    }

    protected static PKIXPolicyNode wrapupCertG(CertPath certPath, PKIXExtendedParameters pKIXExtendedParameters, Set set, int i, List[] listArr, PKIXPolicyNode pKIXPolicyNode, Set set2) throws CertPathValidatorException {
        int size = certPath.getCertificates().size();
        String str = "Explicit policy requested but none available.";
        if (pKIXPolicyNode != null) {
            boolean isAnyPolicy = CertPathValidatorUtilities.isAnyPolicy(set);
            String str2 = ANY_POLICY;
            Set<PKIXPolicyNode> hashSet;
            int i2;
            PKIXPolicyNode pKIXPolicyNode2;
            Iterator children;
            List list;
            PKIXPolicyNode pKIXPolicyNode3;
            if (!isAnyPolicy) {
                hashSet = new HashSet();
                for (List list2 : listArr) {
                    for (int i3 = 0; i3 < list2.size(); i3++) {
                        pKIXPolicyNode2 = (PKIXPolicyNode) list2.get(i3);
                        if (str2.equals(pKIXPolicyNode2.getValidPolicy())) {
                            children = pKIXPolicyNode2.getChildren();
                            while (children.hasNext()) {
                                PKIXPolicyNode pKIXPolicyNode4 = (PKIXPolicyNode) children.next();
                                if (!str2.equals(pKIXPolicyNode4.getValidPolicy())) {
                                    hashSet.add(pKIXPolicyNode4);
                                }
                            }
                        }
                    }
                }
                for (PKIXPolicyNode pKIXPolicyNode5 : hashSet) {
                    if (!set.contains(pKIXPolicyNode5.getValidPolicy())) {
                        pKIXPolicyNode = CertPathValidatorUtilities.removePolicyNode(pKIXPolicyNode, listArr, pKIXPolicyNode5);
                    }
                }
                if (pKIXPolicyNode != null) {
                    for (size--; size >= 0; size--) {
                        list = listArr[size];
                        for (i2 = 0; i2 < list.size(); i2++) {
                            pKIXPolicyNode3 = (PKIXPolicyNode) list.get(i2);
                            if (!pKIXPolicyNode3.hasChildren()) {
                                pKIXPolicyNode = CertPathValidatorUtilities.removePolicyNode(pKIXPolicyNode, listArr, pKIXPolicyNode3);
                            }
                        }
                    }
                }
            } else if (pKIXExtendedParameters.isExplicitPolicyRequired()) {
                if (set2.isEmpty()) {
                    throw new ExtCertPathValidatorException(str, null, certPath, i);
                }
                hashSet = new HashSet();
                for (List list3 : listArr) {
                    for (i = 0; i < list3.size(); i++) {
                        pKIXPolicyNode2 = (PKIXPolicyNode) list3.get(i);
                        if (str2.equals(pKIXPolicyNode2.getValidPolicy())) {
                            children = pKIXPolicyNode2.getChildren();
                            while (children.hasNext()) {
                                hashSet.add(children.next());
                            }
                        }
                    }
                }
                for (PKIXPolicyNode pKIXPolicyNode52 : hashSet) {
                    set2.contains(pKIXPolicyNode52.getValidPolicy());
                }
                if (pKIXPolicyNode != null) {
                    for (size--; size >= 0; size--) {
                        list = listArr[size];
                        for (i2 = 0; i2 < list.size(); i2++) {
                            pKIXPolicyNode3 = (PKIXPolicyNode) list.get(i2);
                            if (!pKIXPolicyNode3.hasChildren()) {
                                pKIXPolicyNode = CertPathValidatorUtilities.removePolicyNode(pKIXPolicyNode, listArr, pKIXPolicyNode3);
                            }
                        }
                    }
                }
            }
            return pKIXPolicyNode;
        } else if (!pKIXExtendedParameters.isExplicitPolicyRequired()) {
            return null;
        } else {
            throw new ExtCertPathValidatorException(str, null, certPath, i);
        }
    }
}
