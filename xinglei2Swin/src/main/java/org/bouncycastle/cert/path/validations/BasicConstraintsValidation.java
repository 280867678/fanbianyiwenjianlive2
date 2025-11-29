package org.bouncycastle.cert.path.validations;

import java.math.BigInteger;
import org.bouncycastle.asn1.x509.BasicConstraints;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.path.CertPathValidation;
import org.bouncycastle.cert.path.CertPathValidationContext;
import org.bouncycastle.cert.path.CertPathValidationException;
import org.bouncycastle.util.Memoable;

public class BasicConstraintsValidation implements CertPathValidation {
    private BasicConstraints bc;
    private boolean isMandatory;
    private BigInteger maxPathLength;
    private int pathLengthRemaining;

    public BasicConstraintsValidation() {
        this(true);
    }

    public BasicConstraintsValidation(boolean z) {
        this.isMandatory = z;
    }

    public Memoable copy() {
        Memoable basicConstraintsValidation = new BasicConstraintsValidation(this.isMandatory);
        basicConstraintsValidation.bc = this.bc;
        basicConstraintsValidation.pathLengthRemaining = this.pathLengthRemaining;
        return basicConstraintsValidation;
    }

    public void reset(Memoable memoable) {
        BasicConstraintsValidation basicConstraintsValidation = (BasicConstraintsValidation) memoable;
        this.isMandatory = basicConstraintsValidation.isMandatory;
        this.bc = basicConstraintsValidation.bc;
        this.pathLengthRemaining = basicConstraintsValidation.pathLengthRemaining;
    }

    public void validate(CertPathValidationContext certPathValidationContext, X509CertificateHolder x509CertificateHolder) throws CertPathValidationException {
        int intValue;
        if (this.maxPathLength != null) {
            if (this.pathLengthRemaining < 0) {
                throw new CertPathValidationException("BasicConstraints path length exceeded");
            }
        }
        certPathValidationContext.addHandledExtension(Extension.basicConstraints);
        BasicConstraints fromExtensions = BasicConstraints.fromExtensions(x509CertificateHolder.getExtensions());
        if (fromExtensions != null) {
            if (this.bc == null) {
                this.bc = fromExtensions;
                if (fromExtensions.isCA()) {
                    this.maxPathLength = fromExtensions.getPathLenConstraint();
                    BigInteger bigInteger = this.maxPathLength;
                    if (bigInteger != null) {
                        intValue = bigInteger.intValue();
                    }
                }
            } else if (fromExtensions.isCA()) {
                BigInteger pathLenConstraint = fromExtensions.getPathLenConstraint();
                if (pathLenConstraint != null) {
                    int intValue2 = pathLenConstraint.intValue();
                    if (intValue2 < this.pathLengthRemaining) {
                        this.pathLengthRemaining = intValue2;
                        this.bc = fromExtensions;
                    }
                }
            }
            if (!this.isMandatory) {
                return;
            }
            if (this.bc != null) {
                throw new CertPathValidationException("BasicConstraints not present in path");
            }
        }
        if (this.bc != null) {
            intValue = this.pathLengthRemaining - 1;
        }
        if (!this.isMandatory) {
            if (this.bc != null) {
                throw new CertPathValidationException("BasicConstraints not present in path");
            }
        }
        return;
        this.pathLengthRemaining = intValue;
        if (!this.isMandatory) {
            return;
        }
        if (this.bc != null) {
            throw new CertPathValidationException("BasicConstraints not present in path");
        }
    }
}
