package org.bouncycastle.jce.provider;

import java.security.InvalidAlgorithmParameterException;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathParameters;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.CertPathValidatorSpi;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.PKIXCertPathValidatorResult;
import java.security.cert.PKIXParameters;
import java.security.cert.PKIXRevocationChecker;
import java.security.cert.PolicyNode;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.TBSCertificate;
import org.bouncycastle.jcajce.PKIXCertRevocationChecker;
import org.bouncycastle.jcajce.PKIXExtendedBuilderParameters;
import org.bouncycastle.jcajce.PKIXExtendedParameters;
import org.bouncycastle.jcajce.PKIXExtendedParameters.Builder;
import org.bouncycastle.jcajce.interfaces.BCX509Certificate;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.exception.ExtCertPathValidatorException;
import org.bouncycastle.x509.ExtendedPKIXParameters;

public class PKIXCertPathValidatorSpi_8 extends CertPathValidatorSpi {
    private final JcaJceHelper helper;
    private final boolean isForCRLCheck;

    public PKIXCertPathValidatorSpi_8() {
        this(false);
    }

    public PKIXCertPathValidatorSpi_8(boolean z) {
        this.helper = new BCJcaJceHelper();
        this.isForCRLCheck = z;
    }

    static void checkCertificate(X509Certificate x509Certificate) throws AnnotatedException {
        String str = "unable to process TBSCertificate";
        if (x509Certificate instanceof BCX509Certificate) {
            Throwable th = null;
            try {
                if (((BCX509Certificate) x509Certificate).getTBSCertificateNative() != null) {
                    return;
                }
            } catch (Throwable e) {
                th = e;
            }
            throw new AnnotatedException(str, th);
        }
        try {
            TBSCertificate.getInstance(x509Certificate.getTBSCertificate());
        } catch (Throwable e2) {
            throw new AnnotatedException(str, e2);
        } catch (IllegalArgumentException e3) {
            throw new AnnotatedException(e3.getMessage());
        }
    }

    public PKIXCertPathChecker engineGetRevocationChecker() {
        return new ProvRevocationChecker(this.helper);
    }

    public CertPathValidatorResult engineValidate(CertPath certPath, CertPathParameters certPathParameters) throws CertPathValidatorException, InvalidAlgorithmParameterException {
        PKIXExtendedParameters build;
        int i;
        Exception e;
        PKIXCertPathValidatorSpi_8 pKIXCertPathValidatorSpi_8 = this;
        CertPath certPath2 = certPath;
        CertPathParameters certPathParameters2 = certPathParameters;
        if (certPathParameters2 instanceof PKIXParameters) {
            Builder builder = new Builder((PKIXParameters) certPathParameters2);
            if (certPathParameters2 instanceof ExtendedPKIXParameters) {
                ExtendedPKIXParameters extendedPKIXParameters = (ExtendedPKIXParameters) certPathParameters2;
                builder.setUseDeltasEnabled(extendedPKIXParameters.isUseDeltasEnabled());
                builder.setValidityModel(extendedPKIXParameters.getValidityModel());
            }
            build = builder.build();
        } else if (certPathParameters2 instanceof PKIXExtendedBuilderParameters) {
            build = ((PKIXExtendedBuilderParameters) certPathParameters2).getBaseParameters();
        } else if (certPathParameters2 instanceof PKIXExtendedParameters) {
            build = (PKIXExtendedParameters) certPathParameters2;
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Parameters must be a ");
            stringBuilder.append(PKIXParameters.class.getName());
            stringBuilder.append(" instance.");
            throw new InvalidAlgorithmParameterException(stringBuilder.toString());
        }
        if (build.getTrustAnchors() != null) {
            List certificates = certPath.getCertificates();
            int size = certificates.size();
            int i2 = -1;
            if (certificates.isEmpty()) {
                throw new CertPathValidatorException("Certification path is empty.", null, certPath2, -1);
            }
            Date validityDate = CertPathValidatorUtilities.getValidityDate(build, new Date());
            Set initialPolicies = build.getInitialPolicies();
            List list;
            try {
                TrustAnchor findTrustAnchor = CertPathValidatorUtilities.findTrustAnchor((X509Certificate) certificates.get(certificates.size() - 1), build.getTrustAnchors(), build.getSigProvider());
                if (findTrustAnchor != null) {
                    X500Name subjectPrincipal;
                    PublicKey publicKey;
                    checkCertificate(findTrustAnchor.getTrustedCert());
                    build = new Builder(build).setTrustAnchor(findTrustAnchor).build();
                    List arrayList = new ArrayList();
                    WrappedRevocationChecker wrappedRevocationChecker = null;
                    for (PKIXCertPathChecker pKIXCertPathChecker : build.getCertPathCheckers()) {
                        pKIXCertPathChecker.init(false);
                        if (!(pKIXCertPathChecker instanceof PKIXRevocationChecker)) {
                            arrayList.add(pKIXCertPathChecker);
                        } else if (wrappedRevocationChecker == null) {
                            wrappedRevocationChecker = pKIXCertPathChecker instanceof PKIXCertRevocationChecker ? (PKIXCertRevocationChecker) pKIXCertPathChecker : new WrappedRevocationChecker(pKIXCertPathChecker);
                        } else {
                            throw new CertPathValidatorException("only one PKIXRevocationChecker allowed");
                        }
                    }
                    PKIXCertRevocationChecker provRevocationChecker = (build.isRevocationEnabled() && wrappedRevocationChecker == null) ? new ProvRevocationChecker(pKIXCertPathValidatorSpi_8.helper) : wrappedRevocationChecker;
                    int i3 = size + 1;
                    List[] listArr = new ArrayList[i3];
                    for (i = 0; i < listArr.length; i++) {
                        listArr[i] = new ArrayList();
                    }
                    Set hashSet = new HashSet();
                    hashSet.add(RFC3280CertPathUtilities.ANY_POLICY);
                    PKIXPolicyNode pKIXPolicyNode = new PKIXPolicyNode(new ArrayList(), 0, hashSet, null, new HashSet(), RFC3280CertPathUtilities.ANY_POLICY, false);
                    listArr[0].add(pKIXPolicyNode);
                    PKIXNameConstraintValidator pKIXNameConstraintValidator = new PKIXNameConstraintValidator();
                    HashSet hashSet2 = new HashSet();
                    int i4 = build.isExplicitPolicyRequired() ? 0 : i3;
                    int i5 = build.isAnyPolicyInhibited() ? 0 : i3;
                    if (build.isPolicyMappingInhibited()) {
                        i3 = 0;
                    }
                    X509Certificate trustedCert = findTrustAnchor.getTrustedCert();
                    if (trustedCert != null) {
                        try {
                            subjectPrincipal = PrincipalUtils.getSubjectPrincipal(trustedCert);
                            publicKey = trustedCert.getPublicKey();
                        } catch (Throwable e2) {
                            throw new ExtCertPathValidatorException("Subject of trust anchor could not be (re)encoded.", e2, certPath2, -1);
                        }
                    }
                    subjectPrincipal = PrincipalUtils.getCA(findTrustAnchor);
                    publicKey = findTrustAnchor.getCAPublicKey();
                    try {
                        X509Certificate x509Certificate;
                        PKIXExtendedParameters pKIXExtendedParameters;
                        TrustAnchor trustAnchor;
                        int i6;
                        List list2;
                        i2 = CertPathValidatorUtilities.getAlgorithmIdentifier(publicKey);
                        i2.getAlgorithm();
                        i2.getParameters();
                        if (build.getTargetConstraints() != null) {
                            if (!build.getTargetConstraints().match((X509Certificate) certificates.get(0))) {
                                throw new ExtCertPathValidatorException("Target certificate in certification path does not match targetConstraints.", null, certPath2, 0);
                            }
                        }
                        int i7 = i3;
                        int i8 = size;
                        X509Certificate x509Certificate2 = null;
                        int i9 = i5;
                        int size2 = certificates.size() - 1;
                        i2 = i4;
                        PKIXPolicyNode pKIXPolicyNode2 = pKIXPolicyNode;
                        while (size2 >= 0) {
                            i3 = size - size2;
                            x509Certificate = (X509Certificate) certificates.get(size2);
                            boolean z = size2 == certificates.size() + -1;
                            try {
                                int i10;
                                int i11;
                                checkCertificate(x509Certificate);
                                list = certificates;
                                int i12 = i2;
                                PKIXExtendedParameters pKIXExtendedParameters2 = build;
                                pKIXExtendedParameters = build;
                                PKIXNameConstraintValidator pKIXNameConstraintValidator2 = pKIXNameConstraintValidator;
                                int i13 = size2;
                                List[] listArr2 = listArr;
                                Date date = validityDate;
                                int i14 = i3;
                                List list3 = arrayList;
                                boolean z2 = z;
                                trustAnchor = findTrustAnchor;
                                RFC3280CertPathUtilities.processCertA(certPath, pKIXExtendedParameters2, validityDate, provRevocationChecker, i13, publicKey, z2, subjectPrincipal, trustedCert);
                                i6 = i13;
                                RFC3280CertPathUtilities.processCertBC(certPath2, i6, pKIXNameConstraintValidator2, pKIXCertPathValidatorSpi_8.isForCRLCheck);
                                PKIXPolicyNode processCertE = RFC3280CertPathUtilities.processCertE(certPath2, i6, RFC3280CertPathUtilities.processCertD(certPath, i6, hashSet2, pKIXPolicyNode2, listArr2, i9, pKIXCertPathValidatorSpi_8.isForCRLCheck));
                                RFC3280CertPathUtilities.processCertF(certPath2, i6, processCertE, i12);
                                if (i14 != size) {
                                    Set hashSet3;
                                    if (x509Certificate != null) {
                                        if (x509Certificate.getVersion() == 1) {
                                            if (i14 == 1 && x509Certificate.equals(trustAnchor.getTrustedCert())) {
                                                i10 = i9;
                                                i2 = i7;
                                                i11 = i8;
                                                listArr = listArr2;
                                                list2 = list3;
                                            } else {
                                                throw new CertPathValidatorException("Version 1 certificates can't be used as CA ones.", null, certPath2, i6);
                                            }
                                        }
                                    }
                                    RFC3280CertPathUtilities.prepareNextCertA(certPath2, i6);
                                    i2 = i7;
                                    listArr = listArr2;
                                    processCertE = RFC3280CertPathUtilities.prepareCertB(certPath2, i6, listArr, processCertE, i2);
                                    RFC3280CertPathUtilities.prepareNextCertG(certPath2, i6, pKIXNameConstraintValidator2);
                                    size2 = RFC3280CertPathUtilities.prepareNextCertH1(certPath2, i6, i12);
                                    i2 = RFC3280CertPathUtilities.prepareNextCertH2(certPath2, i6, i2);
                                    i10 = RFC3280CertPathUtilities.prepareNextCertH3(certPath2, i6, i9);
                                    size2 = RFC3280CertPathUtilities.prepareNextCertI1(certPath2, i6, size2);
                                    i2 = RFC3280CertPathUtilities.prepareNextCertI2(certPath2, i6, i2);
                                    i10 = RFC3280CertPathUtilities.prepareNextCertJ(certPath2, i6, i10);
                                    RFC3280CertPathUtilities.prepareNextCertK(certPath2, i6);
                                    i11 = RFC3280CertPathUtilities.prepareNextCertM(certPath2, i6, RFC3280CertPathUtilities.prepareNextCertL(certPath2, i6, i8));
                                    RFC3280CertPathUtilities.prepareNextCertN(certPath2, i6);
                                    if (x509Certificate.getCriticalExtensionOIDs() != null) {
                                        hashSet3 = new HashSet(x509Certificate.getCriticalExtensionOIDs());
                                        hashSet3.remove(RFC3280CertPathUtilities.KEY_USAGE);
                                        hashSet3.remove(RFC3280CertPathUtilities.CERTIFICATE_POLICIES);
                                        hashSet3.remove(RFC3280CertPathUtilities.POLICY_MAPPINGS);
                                        hashSet3.remove(RFC3280CertPathUtilities.INHIBIT_ANY_POLICY);
                                        hashSet3.remove(RFC3280CertPathUtilities.ISSUING_DISTRIBUTION_POINT);
                                        hashSet3.remove(RFC3280CertPathUtilities.DELTA_CRL_INDICATOR);
                                        hashSet3.remove(RFC3280CertPathUtilities.POLICY_CONSTRAINTS);
                                        hashSet3.remove(RFC3280CertPathUtilities.BASIC_CONSTRAINTS);
                                        hashSet3.remove(RFC3280CertPathUtilities.SUBJECT_ALTERNATIVE_NAME);
                                        hashSet3.remove(RFC3280CertPathUtilities.NAME_CONSTRAINTS);
                                    } else {
                                        hashSet3 = new HashSet();
                                    }
                                    list2 = list3;
                                    RFC3280CertPathUtilities.prepareNextCertO(certPath2, i6, hashSet3, list2);
                                    subjectPrincipal = PrincipalUtils.getSubjectPrincipal(x509Certificate);
                                    try {
                                        publicKey = CertPathValidatorUtilities.getNextWorkingKey(certPath.getCertificates(), i6, pKIXCertPathValidatorSpi_8.helper);
                                        AlgorithmIdentifier algorithmIdentifier = CertPathValidatorUtilities.getAlgorithmIdentifier(publicKey);
                                        algorithmIdentifier.getAlgorithm();
                                        algorithmIdentifier.getParameters();
                                        pKIXPolicyNode2 = processCertE;
                                        i7 = i2;
                                        i2 = size2;
                                        i8 = i11;
                                        trustedCert = x509Certificate;
                                        size2 = i6 - 1;
                                        pKIXNameConstraintValidator = pKIXNameConstraintValidator2;
                                        i9 = i10;
                                        arrayList = list2;
                                        x509Certificate2 = x509Certificate;
                                        findTrustAnchor = trustAnchor;
                                        certificates = list;
                                        build = pKIXExtendedParameters;
                                        validityDate = date;
                                    } catch (Throwable e22) {
                                        throw new CertPathValidatorException("Next working key could not be retrieved.", e22, certPath2, i6);
                                    }
                                }
                                i10 = i9;
                                i2 = i7;
                                i11 = i8;
                                listArr = listArr2;
                                list2 = list3;
                                pKIXPolicyNode2 = processCertE;
                                i7 = i2;
                                i8 = i11;
                                i2 = i12;
                                size2 = i6 - 1;
                                pKIXNameConstraintValidator = pKIXNameConstraintValidator2;
                                i9 = i10;
                                arrayList = list2;
                                x509Certificate2 = x509Certificate;
                                findTrustAnchor = trustAnchor;
                                certificates = list;
                                build = pKIXExtendedParameters;
                                validityDate = date;
                            } catch (Exception e3) {
                                Exception exception = e3;
                                throw new CertPathValidatorException(exception.getMessage(), exception.getUnderlyingException(), certPath2, size2);
                            }
                        }
                        pKIXExtendedParameters = build;
                        list2 = arrayList;
                        trustAnchor = findTrustAnchor;
                        i6 = size2;
                        size2 = i6 + 1;
                        int wrapupCertB = RFC3280CertPathUtilities.wrapupCertB(certPath2, size2, RFC3280CertPathUtilities.wrapupCertA(i2, x509Certificate2));
                        if (x509Certificate2.getCriticalExtensionOIDs() != null) {
                            hashSet = new HashSet(x509Certificate2.getCriticalExtensionOIDs());
                            hashSet.remove(RFC3280CertPathUtilities.KEY_USAGE);
                            hashSet.remove(RFC3280CertPathUtilities.CERTIFICATE_POLICIES);
                            hashSet.remove(RFC3280CertPathUtilities.POLICY_MAPPINGS);
                            hashSet.remove(RFC3280CertPathUtilities.INHIBIT_ANY_POLICY);
                            hashSet.remove(RFC3280CertPathUtilities.ISSUING_DISTRIBUTION_POINT);
                            hashSet.remove(RFC3280CertPathUtilities.DELTA_CRL_INDICATOR);
                            hashSet.remove(RFC3280CertPathUtilities.POLICY_CONSTRAINTS);
                            hashSet.remove(RFC3280CertPathUtilities.BASIC_CONSTRAINTS);
                            hashSet.remove(RFC3280CertPathUtilities.SUBJECT_ALTERNATIVE_NAME);
                            hashSet.remove(RFC3280CertPathUtilities.NAME_CONSTRAINTS);
                            hashSet.remove(RFC3280CertPathUtilities.CRL_DISTRIBUTION_POINTS);
                            hashSet.remove(Extension.extendedKeyUsage.getId());
                        } else {
                            hashSet = new HashSet();
                        }
                        RFC3280CertPathUtilities.wrapupCertF(certPath2, size2, list2, hashSet);
                        x509Certificate = x509Certificate2;
                        PolicyNode wrapupCertG = RFC3280CertPathUtilities.wrapupCertG(certPath, pKIXExtendedParameters, initialPolicies, size2, listArr, pKIXPolicyNode2, hashSet2);
                        if (wrapupCertB <= 0) {
                            if (wrapupCertG == null) {
                                throw new CertPathValidatorException("Path processing failed on policy.", null, certPath2, i6);
                            }
                        }
                        return new PKIXCertPathValidatorResult(trustAnchor, wrapupCertG, x509Certificate.getPublicKey());
                    } catch (Throwable e222) {
                        throw new ExtCertPathValidatorException("Algorithm identifier of public key of trust anchor could not be read.", e222, certPath2, i2);
                    }
                }
                list = certificates;
                i = 1;
                try {
                    throw new CertPathValidatorException("Trust anchor for certification path not found.", null, certPath2, -1);
                } catch (AnnotatedException e4) {
                    e3 = e4;
                    throw new CertPathValidatorException(e3.getMessage(), e3.getUnderlyingException(), certPath2, list.size() - i);
                }
            } catch (AnnotatedException e5) {
                e3 = e5;
                list = certificates;
                i = 1;
                throw new CertPathValidatorException(e3.getMessage(), e3.getUnderlyingException(), certPath2, list.size() - i);
            }
        }
        throw new InvalidAlgorithmParameterException("trustAnchors is null, this is not allowed for certification path validation.");
    }
}
