package org.bouncycastle.jce.provider;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathParameters;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import org.bouncycastle.jcajce.PKIXCertStore;
import org.bouncycastle.jcajce.PKIXExtendedBuilderParameters;
import org.bouncycastle.jcajce.PKIXExtendedParameters;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.x509.ExtendedPKIXBuilderParameters;
import org.bouncycastle.x509.ExtendedPKIXParameters;

/* loaded from: classes3.dex */
public class PKIXCertPathBuilderSpi_8 extends CertPathBuilderSpi {
    private Exception certPathException;
    private final JcaJceHelper helper;
    private final boolean isForCRLCheck;

    public PKIXCertPathBuilderSpi_8() {
        this(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PKIXCertPathBuilderSpi_8(boolean z) {
        this.helper = new BCJcaJceHelper();
        this.isForCRLCheck = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.security.cert.CertPathBuilderResult build(java.security.cert.X509Certificate r6, org.bouncycastle.jcajce.PKIXExtendedBuilderParameters r7, java.util.List r8) {
        /*
            r5 = this;
            boolean r0 = r8.contains(r6)
            r1 = 0
            if (r0 == 0) goto L_0x0008
            return r1
        L_0x0008:
            java.util.Set r0 = r7.getExcludedCerts()
            boolean r0 = r0.contains(r6)
            if (r0 == 0) goto L_0x0013
            return r1
        L_0x0013:
            int r0 = r7.getMaxPathLength()
            r2 = -1
            if (r0 == r2) goto L_0x0027
            int r0 = r8.size()
            int r0 = r0 + (-1)
            int r2 = r7.getMaxPathLength()
            if (r0 <= r2) goto L_0x0027
            return r1
        L_0x0027:
            r8.add(r6)
            org.bouncycastle.jcajce.provider.asymmetric.x509.CertificateFactory r0 = new org.bouncycastle.jcajce.provider.asymmetric.x509.CertificateFactory     // Catch: Exception -> 0x00ee
            r0.<init>()     // Catch: Exception -> 0x00ee
            org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8 r2 = new org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8     // Catch: Exception -> 0x00ee
            boolean r3 = r5.isForCRLCheck     // Catch: Exception -> 0x00ee
            r2.<init>(r3)     // Catch: Exception -> 0x00ee
            org.bouncycastle.jcajce.PKIXExtendedParameters r3 = r7.getBaseParameters()     // Catch: AnnotatedException -> 0x00f6
            java.util.Set r3 = r3.getTrustAnchors()     // Catch: AnnotatedException -> 0x00f6
            org.bouncycastle.jcajce.PKIXExtendedParameters r4 = r7.getBaseParameters()     // Catch: AnnotatedException -> 0x00f6
            java.lang.String r4 = r4.getSigProvider()     // Catch: AnnotatedException -> 0x00f6
            boolean r3 = org.bouncycastle.jce.provider.CertPathValidatorUtilities.isIssuerTrustAnchor(r6, r3, r4)     // Catch: AnnotatedException -> 0x00f6
            if (r3 == 0) goto L_0x007a
            java.security.cert.CertPath r0 = r0.engineGenerateCertPath(r8)     // Catch: Exception -> 0x0071
            java.security.cert.CertPathValidatorResult r7 = r2.engineValidate(r0, r7)     // Catch: Exception -> 0x0068
            java.security.cert.PKIXCertPathValidatorResult r7 = (java.security.cert.PKIXCertPathValidatorResult) r7     // Catch: Exception -> 0x0068
            java.security.cert.PKIXCertPathBuilderResult r2 = new java.security.cert.PKIXCertPathBuilderResult     // Catch: AnnotatedException -> 0x00f6
            java.security.cert.TrustAnchor r3 = r7.getTrustAnchor()     // Catch: AnnotatedException -> 0x00f6
            java.security.cert.PolicyNode r4 = r7.getPolicyTree()     // Catch: AnnotatedException -> 0x00f6
            java.security.PublicKey r7 = r7.getPublicKey()     // Catch: AnnotatedException -> 0x00f6
            r2.<init>(r0, r3, r4, r7)     // Catch: AnnotatedException -> 0x00f6
            return r2
        L_0x0068:
            r7 = move-exception
            org.bouncycastle.jce.provider.AnnotatedException r0 = new org.bouncycastle.jce.provider.AnnotatedException     // Catch: AnnotatedException -> 0x00f6
            java.lang.String r2 = "Certification path could not be validated."
            r0.<init>(r2, r7)     // Catch: AnnotatedException -> 0x00f6
            throw r0     // Catch: AnnotatedException -> 0x00f6
        L_0x0071:
            r7 = move-exception
            org.bouncycastle.jce.provider.AnnotatedException r0 = new org.bouncycastle.jce.provider.AnnotatedException     // Catch: AnnotatedException -> 0x00f6
            java.lang.String r2 = "Certification path could not be constructed from certificate list."
            r0.<init>(r2, r7)     // Catch: AnnotatedException -> 0x00f6
            throw r0     // Catch: AnnotatedException -> 0x00f6
        L_0x007a:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: AnnotatedException -> 0x00f6
            r0.<init>()     // Catch: AnnotatedException -> 0x00f6
            org.bouncycastle.jcajce.PKIXExtendedParameters r2 = r7.getBaseParameters()     // Catch: AnnotatedException -> 0x00f6
            java.util.List r2 = r2.getCertificateStores()     // Catch: AnnotatedException -> 0x00f6
            r0.addAll(r2)     // Catch: AnnotatedException -> 0x00f6
            org.bouncycastle.asn1.ASN1ObjectIdentifier r2 = org.bouncycastle.asn1.x509.Extension.issuerAlternativeName     // Catch: CertificateParsingException -> 0x00e5, AnnotatedException -> 0x00f6
            java.lang.String r2 = r2.getId()     // Catch: CertificateParsingException -> 0x00e5, AnnotatedException -> 0x00f6
            byte[] r2 = r6.getExtensionValue(r2)     // Catch: CertificateParsingException -> 0x00e5, AnnotatedException -> 0x00f6
            org.bouncycastle.jcajce.PKIXExtendedParameters r3 = r7.getBaseParameters()     // Catch: CertificateParsingException -> 0x00e5, AnnotatedException -> 0x00f6
            java.util.Map r3 = r3.getNamedCertificateStoreMap()     // Catch: CertificateParsingException -> 0x00e5, AnnotatedException -> 0x00f6
            java.util.List r2 = org.bouncycastle.jce.provider.CertPathValidatorUtilities.getAdditionalStoresFromAltNames(r2, r3)     // Catch: CertificateParsingException -> 0x00e5, AnnotatedException -> 0x00f6
            r0.addAll(r2)     // Catch: CertificateParsingException -> 0x00e5, AnnotatedException -> 0x00f6
            java.util.HashSet r2 = new java.util.HashSet     // Catch: AnnotatedException -> 0x00f6
            r2.<init>()     // Catch: AnnotatedException -> 0x00f6
            org.bouncycastle.jcajce.PKIXExtendedParameters r3 = r7.getBaseParameters()     // Catch: AnnotatedException -> 0x00dc
            java.util.List r3 = r3.getCertStores()     // Catch: AnnotatedException -> 0x00dc
            java.util.Collection r0 = org.bouncycastle.jce.provider.CertPathValidatorUtilities.findIssuerCerts(r6, r3, r0)     // Catch: AnnotatedException -> 0x00dc
            r2.addAll(r0)     // Catch: AnnotatedException -> 0x00dc
            boolean r0 = r2.isEmpty()     // Catch: AnnotatedException -> 0x00f6
            if (r0 != 0) goto L_0x00d4
            java.util.Iterator r0 = r2.iterator()     // Catch: AnnotatedException -> 0x00f6
        L_0x00c1:
            boolean r2 = r0.hasNext()     // Catch: AnnotatedException -> 0x00f6
            if (r2 == 0) goto L_0x00f9
            if (r1 != 0) goto L_0x00f9
            java.lang.Object r2 = r0.next()     // Catch: AnnotatedException -> 0x00f6
            java.security.cert.X509Certificate r2 = (java.security.cert.X509Certificate) r2     // Catch: AnnotatedException -> 0x00f6
            java.security.cert.CertPathBuilderResult r1 = r5.build(r2, r7, r8)     // Catch: AnnotatedException -> 0x00f6
            goto L_0x00c1
        L_0x00d4:
            org.bouncycastle.jce.provider.AnnotatedException r7 = new org.bouncycastle.jce.provider.AnnotatedException     // Catch: AnnotatedException -> 0x00f6
            java.lang.String r0 = "No issuer certificate for certificate in certification path found."
            r7.<init>(r0)     // Catch: AnnotatedException -> 0x00f6
            throw r7     // Catch: AnnotatedException -> 0x00f6
        L_0x00dc:
            r7 = move-exception
            org.bouncycastle.jce.provider.AnnotatedException r0 = new org.bouncycastle.jce.provider.AnnotatedException     // Catch: AnnotatedException -> 0x00f6
            java.lang.String r2 = "Cannot find issuer certificate for certificate in certification path."
            r0.<init>(r2, r7)     // Catch: AnnotatedException -> 0x00f6
            throw r0     // Catch: AnnotatedException -> 0x00f6
        L_0x00e5:
            r7 = move-exception
            org.bouncycastle.jce.provider.AnnotatedException r0 = new org.bouncycastle.jce.provider.AnnotatedException     // Catch: AnnotatedException -> 0x00f6
            java.lang.String r2 = "No additional X.509 stores can be added from certificate locations."
            r0.<init>(r2, r7)     // Catch: AnnotatedException -> 0x00f6
            throw r0     // Catch: AnnotatedException -> 0x00f6
        L_0x00ee:
            java.lang.RuntimeException r7 = new java.lang.RuntimeException     // Catch: AnnotatedException -> 0x00f6
            java.lang.String r0 = "Exception creating support classes."
            r7.<init>(r0)     // Catch: AnnotatedException -> 0x00f6
            throw r7     // Catch: AnnotatedException -> 0x00f6
        L_0x00f6:
            r7 = move-exception
            r5.certPathException = r7
        L_0x00f9:
            if (r1 != 0) goto L_0x00fe
            r8.remove(r6)
        L_0x00fe:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi_8.build(java.security.cert.X509Certificate, org.bouncycastle.jcajce.PKIXExtendedBuilderParameters, java.util.List):java.security.cert.CertPathBuilderResult");
    }

    @Override // java.security.cert.CertPathBuilderSpi
    public CertPathBuilderResult engineBuild(CertPathParameters certPathParameters) throws CertPathBuilderException, InvalidAlgorithmParameterException {
        PKIXExtendedBuilderParameters pKIXExtendedBuilderParameters;
        Exception exc;
        PKIXExtendedBuilderParameters.Builder builder;
        if (certPathParameters instanceof PKIXBuilderParameters) {
            PKIXBuilderParameters pKIXBuilderParameters = (PKIXBuilderParameters) certPathParameters;
            PKIXExtendedParameters.Builder builder2 = new PKIXExtendedParameters.Builder(pKIXBuilderParameters);
            if (certPathParameters instanceof ExtendedPKIXParameters) {
                ExtendedPKIXBuilderParameters extendedPKIXBuilderParameters = (ExtendedPKIXBuilderParameters) certPathParameters;
                for (PKIXCertStore pKIXCertStore : extendedPKIXBuilderParameters.getAdditionalStores()) {
                    builder2.addCertificateStore(pKIXCertStore);
                }
                PKIXExtendedBuilderParameters.Builder builder3 = new PKIXExtendedBuilderParameters.Builder(builder2.build());
                builder3.addExcludedCerts(extendedPKIXBuilderParameters.getExcludedCerts());
                builder3.setMaxPathLength(extendedPKIXBuilderParameters.getMaxPathLength());
                builder = builder3;
            } else {
                builder = new PKIXExtendedBuilderParameters.Builder(pKIXBuilderParameters);
            }
            pKIXExtendedBuilderParameters = builder.build();
        } else if (certPathParameters instanceof PKIXExtendedBuilderParameters) {
            pKIXExtendedBuilderParameters = (PKIXExtendedBuilderParameters) certPathParameters;
        } else {
            throw new InvalidAlgorithmParameterException("Parameters must be an instance of " + PKIXBuilderParameters.class.getName() + " or " + PKIXExtendedBuilderParameters.class.getName() + ".");
        }
        ArrayList arrayList = new ArrayList();
        CertPathBuilderResult certPathBuilderResult = null;
        Iterator it2 = CertPathValidatorUtilities.findTargets(pKIXExtendedBuilderParameters).iterator();
        while (it2.hasNext() && certPathBuilderResult == null) {
            certPathBuilderResult = build((X509Certificate) it2.next(), pKIXExtendedBuilderParameters, arrayList);
        }
        if (certPathBuilderResult != null || (exc = this.certPathException) == null) {
            if (!(certPathBuilderResult == null && this.certPathException == null)) {
                return certPathBuilderResult;
            }
            throw new CertPathBuilderException("Unable to find certificate chain.");
        } else if (exc instanceof AnnotatedException) {
            throw new CertPathBuilderException(exc.getMessage(), this.certPathException.getCause());
        } else {
            throw new CertPathBuilderException("Possible certificate chain could not be validated.", exc);
        }
    }

    @Override // java.security.cert.CertPathBuilderSpi
    public PKIXCertPathChecker engineGetRevocationChecker() {
        return new ProvRevocationChecker(this.helper);
    }
}
