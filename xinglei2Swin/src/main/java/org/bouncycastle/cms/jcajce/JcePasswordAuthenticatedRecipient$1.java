package org.bouncycastle.cms.jcajce;

import java.io.OutputStream;
import java.security.Key;
import javax.crypto.Mac;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.jcajce.io.MacOutputStream;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.MacCalculator;
import org.bouncycastle.operator.jcajce.JceGenericKey;

class JcePasswordAuthenticatedRecipient$1 implements MacCalculator {
    final /* synthetic */ JcePasswordAuthenticatedRecipient this$0;
    final /* synthetic */ AlgorithmIdentifier val$contentMacAlgorithm;
    final /* synthetic */ Mac val$dataMac;
    final /* synthetic */ Key val$secretKey;

    JcePasswordAuthenticatedRecipient$1(JcePasswordAuthenticatedRecipient jcePasswordAuthenticatedRecipient, AlgorithmIdentifier algorithmIdentifier, Key key, Mac mac) {
        this.this$0 = jcePasswordAuthenticatedRecipient;
        this.val$contentMacAlgorithm = algorithmIdentifier;
        this.val$secretKey = key;
        this.val$dataMac = mac;
    }

    public AlgorithmIdentifier getAlgorithmIdentifier() {
        return this.val$contentMacAlgorithm;
    }

    public GenericKey getKey() {
        return new JceGenericKey(this.val$contentMacAlgorithm, this.val$secretKey);
    }

    public byte[] getMac() {
        return this.val$dataMac.doFinal();
    }

    public OutputStream getOutputStream() {
        return new MacOutputStream(this.val$dataMac);
    }
}
