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
import org.bouncycastle.jcajce.PKIXExtendedBuilderParameters;
import org.bouncycastle.jcajce.PKIXExtendedParameters;
import org.bouncycastle.jcajce.interfaces.BCX509Certificate;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.exception.ExtCertPathValidatorException;
import org.bouncycastle.x509.ExtendedPKIXParameters;

/* loaded from: classes3.dex */
public class PKIXCertPathValidatorSpi extends CertPathValidatorSpi {
    private final JcaJceHelper helper;
    private final boolean isForCRLCheck;

    public PKIXCertPathValidatorSpi() {
        this(false);
    }

    public PKIXCertPathValidatorSpi(boolean z) {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [org.bouncycastle.jcajce.PKIXExtendedParameters, int] */
    /* JADX WARN: Type inference failed for: r0v19, types: [org.bouncycastle.jcajce.PKIXExtendedParameters, int] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v23, types: [int] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v7, types: [org.bouncycastle.asn1.x509.AlgorithmIdentifier] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [org.bouncycastle.jcajce.util.JcaJceHelper] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r2v35, types: [org.bouncycastle.jce.provider.PKIXPolicyNode, int] */
    /* JADX WARN: Type inference failed for: r4v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v4, types: [int] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List[], org.bouncycastle.jce.provider.PKIXNameConstraintValidator] */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, java.util.List[]] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.List] */
    /* JADX WARN: Unknown variable types count: 10 */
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
        ?? r6;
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
                CertPathValidatorUtilities.getValidityDate(pKIXExtendedParameters, new Date());
                Set initialPolicies = pKIXExtendedParameters.getInitialPolicies();
                try {
                    TrustAnchor findTrustAnchor = CertPathValidatorUtilities.findTrustAnchor((X509Certificate) certificates.get(certificates.size() - 1), pKIXExtendedParameters.getTrustAnchors(), pKIXExtendedParameters.getSigProvider());
                    if (findTrustAnchor != null) {
                        checkCertificate(findTrustAnchor.getTrustedCert());
                        PKIXExtendedParameters build = new PKIXExtendedParameters.Builder(pKIXExtendedParameters).setTrustAnchor(findTrustAnchor).build();
                        int i3 = size + 1;
                        ArrayList[] arrayListArr = new ArrayList[i3];
                        for (int i4 = 0; i4 < arrayListArr.length; i4++) {
                            arrayListArr[i4] = new ArrayList();
                        }
                        HashSet hashSet3 = new HashSet();
                        hashSet3.add(RFC3280CertPathUtilities.ANY_POLICY);
                        arrayListArr[0].add(new PKIXPolicyNode(new ArrayList(), 0, hashSet3, null, new HashSet(), RFC3280CertPathUtilities.ANY_POLICY, false));
                        PKIXNameConstraintValidator pKIXNameConstraintValidator = new PKIXNameConstraintValidator();
                        HashSet hashSet4 = new HashSet();
                        int i5 = build.isExplicitPolicyRequired() ? 0 : i3;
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
                                    List<PKIXCertPathChecker> certPathCheckers = build.getCertPathCheckers();
                                    for (PKIXCertPathChecker pKIXCertPathChecker : certPathCheckers) {
                                        pKIXCertPathChecker.init(false);
                                    }
                                    ProvCrlRevocationChecker provCrlRevocationChecker = build.isRevocationEnabled() ? new ProvCrlRevocationChecker(this.helper) : null;
                                    ?? size2 = certificates.size() - 1;
                                    int i6 = size;
                                    PKIXPolicyNode pKIXPolicyNode = size2;
                                    X509Certificate x509Certificate = null;
                                    int i7 = i5;
                                    int i8 = size2;
                                    ArrayList[] arrayListArr2 = arrayListArr;
                                    ?? r10 = certPathCheckers;
                                    ?? r12 = certificates;
                                    int i9 = size;
                                    while (i8 >= 0) {
                                        int i10 = i9 - i8;
                                        X509Certificate x509Certificate2 = (X509Certificate) r12.get(i8);
                                        boolean z = i8 == r12.size() + (-1);
                                        try {
                                            checkCertificate(x509Certificate2);
                                            boolean z2 = i7 == 1 ? 1 : 0;
                                            boolean z3 = i7 == 1 ? 1 : 0;
                                            boolean z4 = i7 == 1 ? 1 : 0;
                                            ?? r0 = z2;
                                            RFC3280CertPathUtilities.processCertA(certPath, r0, 1, provCrlRevocationChecker, i8, publicKey, z, x500Name, trustedCert);
                                            boolean z5 = this.isForCRLCheck;
                                            RFC3280CertPathUtilities.processCertBC(certPath, i8, pKIXNameConstraintValidator, z5);
                                            ?? r82 = this.isForCRLCheck;
                                            ?? processCertE = RFC3280CertPathUtilities.processCertE(certPath, i8, RFC3280CertPathUtilities.processCertD(certPath, i8, hashSet4, pKIXPolicyNode, r82, z5 ? 1 : 0, r82));
                                            RFC3280CertPathUtilities.processCertF(certPath, i8, processCertE, r0);
                                            int i11 = i7;
                                            if (i10 != x509Certificate2) {
                                                if (x509Certificate2 == null || x509Certificate2.getVersion() != 1) {
                                                    RFC3280CertPathUtilities.prepareNextCertA(certPath, i8);
                                                    r6 = r82;
                                                    pKIXPolicyNode = RFC3280CertPathUtilities.prepareCertB(certPath, i8, r6, processCertE, i2);
                                                    RFC3280CertPathUtilities.prepareNextCertG(certPath, i8, r6);
                                                    int prepareNextCertH1 = RFC3280CertPathUtilities.prepareNextCertH1(certPath, i8, r0);
                                                    i11 = RFC3280CertPathUtilities.prepareNextCertH2(certPath, i8, i2);
                                                    i8 = RFC3280CertPathUtilities.prepareNextCertH3(certPath, i8, processCertE);
                                                    r0 = RFC3280CertPathUtilities.prepareNextCertI1(certPath, i8, prepareNextCertH1);
                                                    i2 = RFC3280CertPathUtilities.prepareNextCertI2(certPath, i8, i11);
                                                    RFC3280CertPathUtilities.prepareNextCertJ(certPath, i8, i8);
                                                    RFC3280CertPathUtilities.prepareNextCertK(certPath, i8);
                                                    i6 = RFC3280CertPathUtilities.prepareNextCertM(certPath, i8, RFC3280CertPathUtilities.prepareNextCertL(certPath, i8, i6));
                                                    RFC3280CertPathUtilities.prepareNextCertN(certPath, i8);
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
                                                    r8 = hashSet2;
                                                    RFC3280CertPathUtilities.prepareNextCertO(certPath, i8, hashSet2, r8);
                                                    x500Name = PrincipalUtils.getSubjectPrincipal(x509Certificate2);
                                                    try {
                                                        List<? extends Certificate> certificates2 = certPath.getCertificates();
                                                        r12 = this.helper;
                                                        publicKey = CertPathValidatorUtilities.getNextWorkingKey(certificates2, i8, r12);
                                                        r10 = CertPathValidatorUtilities.getAlgorithmIdentifier(publicKey);
                                                        r10.getAlgorithm();
                                                        r10.getParameters();
                                                        trustedCert = x509Certificate2;
                                                        findTrustAnchor = findTrustAnchor;
                                                        r12 = r12;
                                                        pKIXNameConstraintValidator = r6;
                                                        provCrlRevocationChecker = provCrlRevocationChecker;
                                                        X509Certificate x509Certificate3 = x509Certificate2;
                                                        x509Certificate = x509Certificate3;
                                                        i7 = i11;
                                                        i8--;
                                                        arrayListArr2 = r8;
                                                        r10 = r10;
                                                        i9 = x509Certificate3;
                                                    } catch (CertPathValidatorException e2) {
                                                        throw new CertPathValidatorException("Next working key could not be retrieved.", e2, certPath, i8);
                                                    }
                                                } else {
                                                    if (i10 == 1) {
                                                        ?? equals = x509Certificate2.equals(findTrustAnchor.getTrustedCert());
                                                        i11 = equals;
                                                        if (equals == 0) {
                                                        }
                                                    }
                                                    throw new CertPathValidatorException("Version 1 certificates can't be used as CA ones.", null, certPath, i8);
                                                }
                                            }
                                            r8 = r10;
                                            r6 = r8;
                                            pKIXPolicyNode = processCertE;
                                            i2 = i2;
                                            i6 = i6;
                                            findTrustAnchor = findTrustAnchor;
                                            r12 = r12;
                                            pKIXNameConstraintValidator = r6;
                                            provCrlRevocationChecker = provCrlRevocationChecker;
                                            X509Certificate x509Certificate32 = x509Certificate2;
                                            x509Certificate = x509Certificate32;
                                            i7 = i11;
                                            i8--;
                                            arrayListArr2 = r8;
                                            r10 = r10;
                                            i9 = x509Certificate32;
                                        } catch (AnnotatedException e3) {
                                            throw new CertPathValidatorException(e3.getMessage(), e3.getUnderlyingException(), certPath, i8);
                                        }
                                    }
                                    int i12 = i7 == 1 ? 1 : 0;
                                    int i13 = i7 == 1 ? 1 : 0;
                                    int i14 = i7 == 1 ? 1 : 0;
                                    int i15 = i8 + 1;
                                    ?? wrapupCertB = RFC3280CertPathUtilities.wrapupCertB(certPath, i15, RFC3280CertPathUtilities.wrapupCertA(i12, x509Certificate));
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
                                    RFC3280CertPathUtilities.wrapupCertF(certPath, i15, r10, hashSet);
                                    PKIXPolicyNode wrapupCertG = RFC3280CertPathUtilities.wrapupCertG(certPath, wrapupCertB, initialPolicies, i15, arrayListArr2, pKIXPolicyNode, hashSet4);
                                    if (wrapupCertB > 0 || wrapupCertG != null) {
                                        return new PKIXCertPathValidatorResult(findTrustAnchor, wrapupCertG, x509Certificate.getPublicKey());
                                    }
                                    throw new CertPathValidatorException("Path processing failed on policy.", null, certPath, i15);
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
