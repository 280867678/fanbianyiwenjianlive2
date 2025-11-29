package org.bouncycastle.jce.provider;

import java.security.InvalidAlgorithmParameterException;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathParameters;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.CertPathValidatorSpi;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.PKIXCertPathValidatorResult;
import java.security.cert.PKIXParameters;
import java.security.cert.PKIXRevocationChecker;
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
import org.bouncycastle.jcajce.interfaces.BCX509Certificate;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.exception.ExtCertPathValidatorException;
import org.bouncycastle.x509.ExtendedPKIXParameters;

/* loaded from: classes3.dex */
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
        if (x509Certificate instanceof BCX509Certificate) {
            RuntimeException e = null;
            try {
                if (((BCX509Certificate) x509Certificate).getTBSCertificateNative() != null) {
                    return;
                }
            } catch (RuntimeException e2) {
                e = e2;
            }
            throw new AnnotatedException("unable to process TBSCertificate", e);
        }
        try {
            TBSCertificate.getInstance(x509Certificate.getTBSCertificate());
        } catch (IllegalArgumentException e3) {
            throw new AnnotatedException(e3.getMessage());
        } catch (CertificateEncodingException e4) {
            throw new AnnotatedException("unable to process TBSCertificate", e4);
        }
    }

    @Override // java.security.cert.CertPathValidatorSpi
    public PKIXCertPathChecker engineGetRevocationChecker() {
        return new ProvRevocationChecker(this.helper);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [org.bouncycastle.jcajce.PKIXExtendedParameters, int] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v7, types: [org.bouncycastle.asn1.x509.AlgorithmIdentifier] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.util.Date] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [org.bouncycastle.jcajce.util.JcaJceHelper] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.security.cert.X509Certificate, org.bouncycastle.jce.provider.PKIXPolicyNode, java.security.cert.PolicyNode] */
    /* JADX WARN: Type inference failed for: r37v0, types: [java.security.cert.CertPathParameters, int] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23, types: [org.bouncycastle.jce.provider.PKIXNameConstraintValidator] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r5v8, types: [int] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [int] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Unknown variable types count: 7 */
    @Override // java.security.cert.CertPathValidatorSpi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CertPathValidatorResult engineValidate(CertPath certPath, CertPathParameters certPathParameters) throws CertPathValidatorException, InvalidAlgorithmParameterException {
        PKIXExtendedParameters pKIXExtendedParameters;
        List<? extends Certificate> list;
        int i;
        AnnotatedException e;
        PublicKey publicKey;
        X500Name x500Name;
        HashSet hashSet;
        int i2;
        ?? r8;
        ?? r4;
        int i3;
        HashSet hashSet2;
        if (certPathParameters instanceof PKIXParameters) {
            PKIXExtendedParameters.Builder builder = new PKIXExtendedParameters.Builder((PKIXParameters) certPathParameters);
            if (certPathParameters instanceof ExtendedPKIXParameters) {
                ExtendedPKIXParameters extendedPKIXParameters = (ExtendedPKIXParameters) certPathParameters;
                builder.setUseDeltasEnabled(extendedPKIXParameters.isUseDeltasEnabled());
                builder.setValidityModel(extendedPKIXParameters.getValidityModel());
            }
            pKIXExtendedParameters = builder.build();
        } else if (certPathParameters instanceof PKIXExtendedBuilderParameters) {
            pKIXExtendedParameters = ((PKIXExtendedBuilderParameters) certPathParameters).getBaseParameters();
        } else if (certPathParameters instanceof PKIXExtendedParameters) {
            pKIXExtendedParameters = (PKIXExtendedParameters) certPathParameters;
        } else {
            throw new InvalidAlgorithmParameterException("Parameters must be a " + PKIXParameters.class.getName() + " instance.");
        }
        if (pKIXExtendedParameters.getTrustAnchors() != null) {
            List<? extends Certificate> certificates = certPath.getCertificates();
            int size = certificates.size();
            if (!certificates.isEmpty()) {
                Date validityDate = CertPathValidatorUtilities.getValidityDate(pKIXExtendedParameters, new Date());
                Set initialPolicies = pKIXExtendedParameters.getInitialPolicies();
                try {
                    TrustAnchor findTrustAnchor = CertPathValidatorUtilities.findTrustAnchor((X509Certificate) certificates.get(certificates.size() - 1), pKIXExtendedParameters.getTrustAnchors(), pKIXExtendedParameters.getSigProvider());
                    if (findTrustAnchor != null) {
                        checkCertificate(findTrustAnchor.getTrustedCert());
                        PKIXExtendedParameters build = new PKIXExtendedParameters.Builder(pKIXExtendedParameters).setTrustAnchor(findTrustAnchor).build();
                        ArrayList arrayList = new ArrayList();
                        PKIXCertRevocationChecker pKIXCertRevocationChecker = null;
                        for (PKIXCertPathChecker pKIXCertPathChecker : build.getCertPathCheckers()) {
                            pKIXCertPathChecker.init(false);
                            if (!(pKIXCertPathChecker instanceof PKIXRevocationChecker)) {
                                arrayList.add(pKIXCertPathChecker);
                            } else if (pKIXCertRevocationChecker == null) {
                                pKIXCertRevocationChecker = pKIXCertPathChecker instanceof PKIXCertRevocationChecker ? (PKIXCertRevocationChecker) pKIXCertPathChecker : new WrappedRevocationChecker(pKIXCertPathChecker);
                            } else {
                                throw new CertPathValidatorException("only one PKIXRevocationChecker allowed");
                            }
                        }
                        PKIXCertRevocationChecker provRevocationChecker = (!build.isRevocationEnabled() || pKIXCertRevocationChecker != null) ? pKIXCertRevocationChecker : new ProvRevocationChecker(this.helper);
                        ArrayList[] arrayListArr = new ArrayList[size + 1];
                        for (int i4 = 0; i4 < arrayListArr.length; i4++) {
                            arrayListArr[i4] = new ArrayList();
                        }
                        HashSet hashSet3 = new HashSet();
                        hashSet3.add(RFC3280CertPathUtilities.ANY_POLICY);
                        arrayListArr[0].add(new PKIXPolicyNode(new ArrayList(), 0, hashSet3, null, new HashSet(), RFC3280CertPathUtilities.ANY_POLICY, false));
                        PKIXNameConstraintValidator pKIXNameConstraintValidator = new PKIXNameConstraintValidator();
                        HashSet hashSet4 = new HashSet();
                        if (build.isExplicitPolicyRequired()) {
                        }
                        if (build.isAnyPolicyInhibited()) {
                        }
                        if (build.isPolicyMappingInhibited()) {
                        }
                        X509Certificate trustedCert = findTrustAnchor.getTrustedCert();
                        try {
                            if (trustedCert != null) {
                                x500Name = PrincipalUtils.getSubjectPrincipal(trustedCert);
                                publicKey = trustedCert.getPublicKey();
                            } else {
                                x500Name = PrincipalUtils.getCA(findTrustAnchor);
                                publicKey = findTrustAnchor.getCAPublicKey();
                            }
                            try {
                                AlgorithmIdentifier algorithmIdentifier = CertPathValidatorUtilities.getAlgorithmIdentifier(publicKey);
                                algorithmIdentifier.getAlgorithm();
                                algorithmIdentifier.getParameters();
                                if (build.getTargetConstraints() == null || build.getTargetConstraints().match((Certificate) ((X509Certificate) certificates.get(0)))) {
                                    int size2 = certificates.size();
                                    ?? r5 = size2 - 1;
                                    int i5 = size;
                                    X509Certificate x509Certificate = null;
                                    PKIXPolicyNode pKIXPolicyNode = r5;
                                    int i6 = r5;
                                    ArrayList arrayList2 = arrayList;
                                    ?? r12 = certificates;
                                    ?? r15 = validityDate;
                                    while (i6 >= 0) {
                                        int i7 = size - i6;
                                        X509Certificate x509Certificate2 = (X509Certificate) r12.get(i6);
                                        boolean z = i6 == r12.size() + (-1);
                                        try {
                                            checkCertificate(x509Certificate2);
                                            RFC3280CertPathUtilities.processCertA(certPath, build, r15, provRevocationChecker, i6, publicKey, z, x500Name, trustedCert);
                                            RFC3280CertPathUtilities.processCertBC(certPath, i6, pKIXNameConstraintValidator, this.isForCRLCheck);
                                            PKIXPolicyNode processCertE = RFC3280CertPathUtilities.processCertE(certPath, i6, RFC3280CertPathUtilities.processCertD(certPath, i6, hashSet4, pKIXPolicyNode, arrayListArr, certPathParameters, this.isForCRLCheck));
                                            RFC3280CertPathUtilities.processCertF(certPath, i6, processCertE, size2);
                                            if (processCertE != size) {
                                                if (x509Certificate2 != null) {
                                                    size2 = x509Certificate2.getVersion();
                                                    r4 = 1;
                                                    r4 = 1;
                                                    if (size2 == 1) {
                                                        if (processCertE != 1 || !x509Certificate2.equals(findTrustAnchor.getTrustedCert())) {
                                                            throw new CertPathValidatorException("Version 1 certificates can't be used as CA ones.", null, certPath, i6);
                                                        }
                                                        i3 = i2;
                                                        arrayListArr = arrayListArr;
                                                        r8 = i5;
                                                    }
                                                } else {
                                                    r4 = 1;
                                                }
                                                RFC3280CertPathUtilities.prepareNextCertA(certPath, i6);
                                                arrayListArr = arrayListArr;
                                                pKIXPolicyNode = RFC3280CertPathUtilities.prepareCertB(certPath, i6, arrayListArr, processCertE, i2);
                                                RFC3280CertPathUtilities.prepareNextCertG(certPath, i6, r4);
                                                i6 = RFC3280CertPathUtilities.prepareNextCertH1(certPath, i6, size2);
                                                RFC3280CertPathUtilities.prepareNextCertH2(certPath, i6, i2);
                                                int prepareNextCertH3 = RFC3280CertPathUtilities.prepareNextCertH3(certPath, i6, certPathParameters);
                                                size2 = RFC3280CertPathUtilities.prepareNextCertI1(certPath, i6, i6);
                                                i2 = RFC3280CertPathUtilities.prepareNextCertI2(certPath, i6, size2);
                                                RFC3280CertPathUtilities.prepareNextCertJ(certPath, i6, prepareNextCertH3);
                                                RFC3280CertPathUtilities.prepareNextCertK(certPath, i6);
                                                r8 = RFC3280CertPathUtilities.prepareNextCertL(certPath, i6, i5);
                                                i5 = RFC3280CertPathUtilities.prepareNextCertM(certPath, i6, r8);
                                                RFC3280CertPathUtilities.prepareNextCertN(certPath, i6);
                                                Set<String> criticalExtensionOIDs = x509Certificate2.getCriticalExtensionOIDs();
                                                if (criticalExtensionOIDs != null) {
                                                    hashSet2 = new HashSet(criticalExtensionOIDs);
                                                    hashSet2.remove(RFC3280CertPathUtilities.KEY_USAGE);
                                                    hashSet2.remove(RFC3280CertPathUtilities.CERTIFICATE_POLICIES);
                                                    hashSet2.remove(RFC3280CertPathUtilities.POLICY_MAPPINGS);
                                                    hashSet2.remove(RFC3280CertPathUtilities.INHIBIT_ANY_POLICY);
                                                    hashSet2.remove(RFC3280CertPathUtilities.ISSUING_DISTRIBUTION_POINT);
                                                    hashSet2.remove(RFC3280CertPathUtilities.DELTA_CRL_INDICATOR);
                                                    hashSet2.remove(RFC3280CertPathUtilities.POLICY_CONSTRAINTS);
                                                    hashSet2.remove(RFC3280CertPathUtilities.BASIC_CONSTRAINTS);
                                                    hashSet2.remove(RFC3280CertPathUtilities.SUBJECT_ALTERNATIVE_NAME);
                                                    hashSet2.remove(RFC3280CertPathUtilities.NAME_CONSTRAINTS);
                                                } else {
                                                    hashSet2 = new HashSet();
                                                }
                                                RFC3280CertPathUtilities.prepareNextCertO(certPath, i6, hashSet2, r8);
                                                x500Name = PrincipalUtils.getSubjectPrincipal(x509Certificate2);
                                                try {
                                                    List<? extends Certificate> certificates2 = certPath.getCertificates();
                                                    r15 = this.helper;
                                                    publicKey = CertPathValidatorUtilities.getNextWorkingKey(certificates2, i6, r15);
                                                    r12 = CertPathValidatorUtilities.getAlgorithmIdentifier(publicKey);
                                                    r12.getAlgorithm();
                                                    r12.getParameters();
                                                    trustedCert = x509Certificate2;
                                                    pKIXNameConstraintValidator = r4;
                                                    x509Certificate = x509Certificate2;
                                                    findTrustAnchor = findTrustAnchor;
                                                    r12 = r12;
                                                    build = build;
                                                    r15 = r15;
                                                    i6--;
                                                    arrayList2 = r8;
                                                } catch (CertPathValidatorException e2) {
                                                    throw new CertPathValidatorException("Next working key could not be retrieved.", e2, certPath, i6);
                                                }
                                            } else {
                                                i3 = i2;
                                                arrayListArr = arrayListArr;
                                                r4 = 1;
                                                r8 = i5;
                                            }
                                            pKIXPolicyNode = processCertE;
                                            size2 = i3;
                                            pKIXNameConstraintValidator = r4;
                                            x509Certificate = x509Certificate2;
                                            findTrustAnchor = findTrustAnchor;
                                            r12 = r12;
                                            build = build;
                                            r15 = r15;
                                            i6--;
                                            arrayList2 = r8;
                                        } catch (AnnotatedException e3) {
                                            throw new CertPathValidatorException(e3.getMessage(), e3.getUnderlyingException(), certPath, i6);
                                        }
                                    }
                                    int i8 = i6 + 1;
                                    ?? wrapupCertB = RFC3280CertPathUtilities.wrapupCertB(certPath, i8, RFC3280CertPathUtilities.wrapupCertA(size2, x509Certificate));
                                    Set<String> criticalExtensionOIDs2 = x509Certificate.getCriticalExtensionOIDs();
                                    if (criticalExtensionOIDs2 != null) {
                                        hashSet = new HashSet(criticalExtensionOIDs2);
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
                                    RFC3280CertPathUtilities.wrapupCertF(certPath, i8, arrayList2, hashSet);
                                    ?? wrapupCertG = RFC3280CertPathUtilities.wrapupCertG(certPath, wrapupCertB, initialPolicies, i8, arrayListArr, pKIXPolicyNode, hashSet4);
                                    if (wrapupCertB > 0 || wrapupCertG != 0) {
                                        return new PKIXCertPathValidatorResult(findTrustAnchor, wrapupCertG, wrapupCertG.getPublicKey());
                                    }
                                    throw new CertPathValidatorException("Path processing failed on policy.", null, certPath, i8);
                                }
                                throw new ExtCertPathValidatorException("Target certificate in certification path does not match targetConstraints.", null, certPath, 0);
                            } catch (CertPathValidatorException e4) {
                                throw new ExtCertPathValidatorException("Algorithm identifier of public key of trust anchor could not be read.", e4, certPath, -1);
                            }
                        } catch (RuntimeException e5) {
                            throw new ExtCertPathValidatorException("Subject of trust anchor could not be (re)encoded.", e5, certPath, -1);
                        }
                    } else {
                        list = certificates;
                        i = 1;
                        try {
                            throw new CertPathValidatorException("Trust anchor for certification path not found.", null, certPath, -1);
                        } catch (AnnotatedException e6) {
                            e = e6;
                            throw new CertPathValidatorException(e.getMessage(), e.getUnderlyingException(), certPath, list.size() - i);
                        }
                    }
                } catch (AnnotatedException e7) {
                    e = e7;
                    list = certificates;
                    i = 1;
                }
            } else {
                throw new CertPathValidatorException("Certification path is empty.", null, certPath, -1);
            }
        } else {
            throw new InvalidAlgorithmParameterException("trustAnchors is null, this is not allowed for certification path validation.");
        }
    }
}
