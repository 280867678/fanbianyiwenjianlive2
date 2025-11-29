package org.bouncycastle.jce.provider;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathParameters;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.PKIXParameters;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.jcajce.PKIXCertStore;
import org.bouncycastle.jcajce.PKIXExtendedBuilderParameters;
import org.bouncycastle.jcajce.PKIXExtendedBuilderParameters.Builder;
import org.bouncycastle.jcajce.PKIXExtendedParameters;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.x509.ExtendedPKIXBuilderParameters;
import org.bouncycastle.x509.ExtendedPKIXParameters;

public class PKIXCertPathBuilderSpi_8 extends CertPathBuilderSpi {
    private Exception certPathException;
    private final JcaJceHelper helper;
    private final boolean isForCRLCheck;

    public PKIXCertPathBuilderSpi_8() {
        this(false);
    }

    PKIXCertPathBuilderSpi_8(boolean z) {
        this.helper = new BCJcaJceHelper();
        this.isForCRLCheck = z;
    }

    protected java.security.cert.CertPathBuilderResult build(java.security.cert.X509Certificate r6, org.bouncycastle.jcajce.PKIXExtendedBuilderParameters r7, java.util.List r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = r8.contains(r6);
        r1 = 0;
        if (r0 == 0) goto L_0x0008;
    L_0x0007:
        return r1;
    L_0x0008:
        r0 = r7.getExcludedCerts();
        r0 = r0.contains(r6);
        if (r0 == 0) goto L_0x0013;
    L_0x0012:
        return r1;
    L_0x0013:
        r0 = r7.getMaxPathLength();
        r2 = -1;
        if (r0 == r2) goto L_0x0027;
    L_0x001a:
        r0 = r8.size();
        r0 = r0 + -1;
        r2 = r7.getMaxPathLength();
        if (r0 <= r2) goto L_0x0027;
    L_0x0026:
        return r1;
    L_0x0027:
        r8.add(r6);
        r0 = new org.bouncycastle.jcajce.provider.asymmetric.x509.CertificateFactory;	 Catch:{ Exception -> 0x00ee }
        r0.<init>();	 Catch:{ Exception -> 0x00ee }
        r2 = new org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8;	 Catch:{ Exception -> 0x00ee }
        r3 = r5.isForCRLCheck;	 Catch:{ Exception -> 0x00ee }
        r2.<init>(r3);	 Catch:{ Exception -> 0x00ee }
        r3 = r7.getBaseParameters();	 Catch:{ AnnotatedException -> 0x00f6 }
        r3 = r3.getTrustAnchors();	 Catch:{ AnnotatedException -> 0x00f6 }
        r4 = r7.getBaseParameters();	 Catch:{ AnnotatedException -> 0x00f6 }
        r4 = r4.getSigProvider();	 Catch:{ AnnotatedException -> 0x00f6 }
        r3 = org.bouncycastle.jce.provider.CertPathValidatorUtilities.isIssuerTrustAnchor(r6, r3, r4);	 Catch:{ AnnotatedException -> 0x00f6 }
        if (r3 == 0) goto L_0x007a;
    L_0x004c:
        r0 = r0.engineGenerateCertPath(r8);	 Catch:{ Exception -> 0x0071 }
        r7 = r2.engineValidate(r0, r7);	 Catch:{ Exception -> 0x0068 }
        r7 = (java.security.cert.PKIXCertPathValidatorResult) r7;	 Catch:{ Exception -> 0x0068 }
        r2 = new java.security.cert.PKIXCertPathBuilderResult;	 Catch:{ AnnotatedException -> 0x00f6 }
        r3 = r7.getTrustAnchor();	 Catch:{ AnnotatedException -> 0x00f6 }
        r4 = r7.getPolicyTree();	 Catch:{ AnnotatedException -> 0x00f6 }
        r7 = r7.getPublicKey();	 Catch:{ AnnotatedException -> 0x00f6 }
        r2.<init>(r0, r3, r4, r7);	 Catch:{ AnnotatedException -> 0x00f6 }
        return r2;	 Catch:{ AnnotatedException -> 0x00f6 }
    L_0x0068:
        r7 = move-exception;	 Catch:{ AnnotatedException -> 0x00f6 }
        r0 = new org.bouncycastle.jce.provider.AnnotatedException;	 Catch:{ AnnotatedException -> 0x00f6 }
        r2 = "Certification path could not be validated.";	 Catch:{ AnnotatedException -> 0x00f6 }
        r0.<init>(r2, r7);	 Catch:{ AnnotatedException -> 0x00f6 }
        throw r0;	 Catch:{ AnnotatedException -> 0x00f6 }
    L_0x0071:
        r7 = move-exception;	 Catch:{ AnnotatedException -> 0x00f6 }
        r0 = new org.bouncycastle.jce.provider.AnnotatedException;	 Catch:{ AnnotatedException -> 0x00f6 }
        r2 = "Certification path could not be constructed from certificate list.";	 Catch:{ AnnotatedException -> 0x00f6 }
        r0.<init>(r2, r7);	 Catch:{ AnnotatedException -> 0x00f6 }
        throw r0;	 Catch:{ AnnotatedException -> 0x00f6 }
    L_0x007a:
        r0 = new java.util.ArrayList;	 Catch:{ AnnotatedException -> 0x00f6 }
        r0.<init>();	 Catch:{ AnnotatedException -> 0x00f6 }
        r2 = r7.getBaseParameters();	 Catch:{ AnnotatedException -> 0x00f6 }
        r2 = r2.getCertificateStores();	 Catch:{ AnnotatedException -> 0x00f6 }
        r0.addAll(r2);	 Catch:{ AnnotatedException -> 0x00f6 }
        r2 = org.bouncycastle.asn1.x509.Extension.issuerAlternativeName;	 Catch:{ CertificateParsingException -> 0x00e5 }
        r2 = r2.getId();	 Catch:{ CertificateParsingException -> 0x00e5 }
        r2 = r6.getExtensionValue(r2);	 Catch:{ CertificateParsingException -> 0x00e5 }
        r3 = r7.getBaseParameters();	 Catch:{ CertificateParsingException -> 0x00e5 }
        r3 = r3.getNamedCertificateStoreMap();	 Catch:{ CertificateParsingException -> 0x00e5 }
        r2 = org.bouncycastle.jce.provider.CertPathValidatorUtilities.getAdditionalStoresFromAltNames(r2, r3);	 Catch:{ CertificateParsingException -> 0x00e5 }
        r0.addAll(r2);	 Catch:{ CertificateParsingException -> 0x00e5 }
        r2 = new java.util.HashSet;	 Catch:{ AnnotatedException -> 0x00f6 }
        r2.<init>();	 Catch:{ AnnotatedException -> 0x00f6 }
        r3 = r7.getBaseParameters();	 Catch:{ AnnotatedException -> 0x00dc }
        r3 = r3.getCertStores();	 Catch:{ AnnotatedException -> 0x00dc }
        r0 = org.bouncycastle.jce.provider.CertPathValidatorUtilities.findIssuerCerts(r6, r3, r0);	 Catch:{ AnnotatedException -> 0x00dc }
        r2.addAll(r0);	 Catch:{ AnnotatedException -> 0x00dc }
        r0 = r2.isEmpty();	 Catch:{ AnnotatedException -> 0x00f6 }
        if (r0 != 0) goto L_0x00d4;	 Catch:{ AnnotatedException -> 0x00f6 }
    L_0x00bd:
        r0 = r2.iterator();	 Catch:{ AnnotatedException -> 0x00f6 }
    L_0x00c1:
        r2 = r0.hasNext();	 Catch:{ AnnotatedException -> 0x00f6 }
        if (r2 == 0) goto L_0x00f9;	 Catch:{ AnnotatedException -> 0x00f6 }
    L_0x00c7:
        if (r1 != 0) goto L_0x00f9;	 Catch:{ AnnotatedException -> 0x00f6 }
    L_0x00c9:
        r2 = r0.next();	 Catch:{ AnnotatedException -> 0x00f6 }
        r2 = (java.security.cert.X509Certificate) r2;	 Catch:{ AnnotatedException -> 0x00f6 }
        r1 = r5.build(r2, r7, r8);	 Catch:{ AnnotatedException -> 0x00f6 }
        goto L_0x00c1;	 Catch:{ AnnotatedException -> 0x00f6 }
    L_0x00d4:
        r7 = new org.bouncycastle.jce.provider.AnnotatedException;	 Catch:{ AnnotatedException -> 0x00f6 }
        r0 = "No issuer certificate for certificate in certification path found.";	 Catch:{ AnnotatedException -> 0x00f6 }
        r7.<init>(r0);	 Catch:{ AnnotatedException -> 0x00f6 }
        throw r7;	 Catch:{ AnnotatedException -> 0x00f6 }
    L_0x00dc:
        r7 = move-exception;	 Catch:{ AnnotatedException -> 0x00f6 }
        r0 = new org.bouncycastle.jce.provider.AnnotatedException;	 Catch:{ AnnotatedException -> 0x00f6 }
        r2 = "Cannot find issuer certificate for certificate in certification path.";	 Catch:{ AnnotatedException -> 0x00f6 }
        r0.<init>(r2, r7);	 Catch:{ AnnotatedException -> 0x00f6 }
        throw r0;	 Catch:{ AnnotatedException -> 0x00f6 }
    L_0x00e5:
        r7 = move-exception;	 Catch:{ AnnotatedException -> 0x00f6 }
        r0 = new org.bouncycastle.jce.provider.AnnotatedException;	 Catch:{ AnnotatedException -> 0x00f6 }
        r2 = "No additional X.509 stores can be added from certificate locations.";	 Catch:{ AnnotatedException -> 0x00f6 }
        r0.<init>(r2, r7);	 Catch:{ AnnotatedException -> 0x00f6 }
        throw r0;	 Catch:{ AnnotatedException -> 0x00f6 }
    L_0x00ee:
        r7 = new java.lang.RuntimeException;	 Catch:{ AnnotatedException -> 0x00f6 }
        r0 = "Exception creating support classes.";	 Catch:{ AnnotatedException -> 0x00f6 }
        r7.<init>(r0);	 Catch:{ AnnotatedException -> 0x00f6 }
        throw r7;	 Catch:{ AnnotatedException -> 0x00f6 }
    L_0x00f6:
        r7 = move-exception;
        r5.certPathException = r7;
    L_0x00f9:
        if (r1 != 0) goto L_0x00fe;
    L_0x00fb:
        r8.remove(r6);
    L_0x00fe:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi_8.build(java.security.cert.X509Certificate, org.bouncycastle.jcajce.PKIXExtendedBuilderParameters, java.util.List):java.security.cert.CertPathBuilderResult");
    }

    public CertPathBuilderResult engineBuild(CertPathParameters certPathParameters) throws CertPathBuilderException, InvalidAlgorithmParameterException {
        PKIXExtendedBuilderParameters build;
        if (certPathParameters instanceof PKIXBuilderParameters) {
            Builder builder;
            PKIXBuilderParameters pKIXBuilderParameters = (PKIXBuilderParameters) certPathParameters;
            PKIXExtendedParameters.Builder builder2 = new PKIXExtendedParameters.Builder((PKIXParameters) pKIXBuilderParameters);
            if (certPathParameters instanceof ExtendedPKIXParameters) {
                ExtendedPKIXBuilderParameters extendedPKIXBuilderParameters = (ExtendedPKIXBuilderParameters) certPathParameters;
                for (PKIXCertStore addCertificateStore : extendedPKIXBuilderParameters.getAdditionalStores()) {
                    builder2.addCertificateStore(addCertificateStore);
                }
                Builder builder3 = new Builder(builder2.build());
                builder3.addExcludedCerts(extendedPKIXBuilderParameters.getExcludedCerts());
                builder3.setMaxPathLength(extendedPKIXBuilderParameters.getMaxPathLength());
                builder = builder3;
            } else {
                builder = new Builder(pKIXBuilderParameters);
            }
            build = builder.build();
        } else if (certPathParameters instanceof PKIXExtendedBuilderParameters) {
            build = (PKIXExtendedBuilderParameters) certPathParameters;
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Parameters must be an instance of ");
            stringBuilder.append(PKIXBuilderParameters.class.getName());
            stringBuilder.append(" or ");
            stringBuilder.append(PKIXExtendedBuilderParameters.class.getName());
            stringBuilder.append(".");
            throw new InvalidAlgorithmParameterException(stringBuilder.toString());
        }
        List arrayList = new ArrayList();
        CertPathBuilderResult certPathBuilderResult = null;
        Iterator it = CertPathValidatorUtilities.findTargets(build).iterator();
        while (it.hasNext() && certPathBuilderResult == null) {
            certPathBuilderResult = build((X509Certificate) it.next(), build, arrayList);
        }
        if (certPathBuilderResult == null) {
            Throwable th = this.certPathException;
            if (th != null) {
                if (th instanceof AnnotatedException) {
                    throw new CertPathBuilderException(th.getMessage(), this.certPathException.getCause());
                }
                throw new CertPathBuilderException("Possible certificate chain could not be validated.", th);
            }
        }
        if (certPathBuilderResult == null) {
            if (this.certPathException == null) {
                throw new CertPathBuilderException("Unable to find certificate chain.");
            }
        }
        return certPathBuilderResult;
    }

    public PKIXCertPathChecker engineGetRevocationChecker() {
        return new ProvRevocationChecker(this.helper);
    }
}
