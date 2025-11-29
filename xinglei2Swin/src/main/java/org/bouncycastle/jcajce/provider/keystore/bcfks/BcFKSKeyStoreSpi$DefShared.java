package org.bouncycastle.jcajce.provider.keystore.bcfks;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Key;
import java.security.KeyStore.LoadStoreParameter;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.util.Date;
import java.util.Enumeration;
import org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.SharedKeyStoreSpi;
import org.bouncycastle.jcajce.util.DefaultJcaJceHelper;

public class BcFKSKeyStoreSpi$DefShared extends SharedKeyStoreSpi {
    public BcFKSKeyStoreSpi$DefShared() {
        super(new DefaultJcaJceHelper());
    }

    public /* bridge */ /* synthetic */ Enumeration engineAliases() {
        return super.engineAliases();
    }

    public /* bridge */ /* synthetic */ boolean engineContainsAlias(String str) {
        return super.engineContainsAlias(str);
    }

    public /* bridge */ /* synthetic */ void engineDeleteEntry(String str) throws KeyStoreException {
        super.engineDeleteEntry(str);
    }

    public /* bridge */ /* synthetic */ Certificate engineGetCertificate(String str) {
        return super.engineGetCertificate(str);
    }

    public /* bridge */ /* synthetic */ String engineGetCertificateAlias(Certificate certificate) {
        return super.engineGetCertificateAlias(certificate);
    }

    public /* bridge */ /* synthetic */ Certificate[] engineGetCertificateChain(String str) {
        return super.engineGetCertificateChain(str);
    }

    public /* bridge */ /* synthetic */ Date engineGetCreationDate(String str) {
        return super.engineGetCreationDate(str);
    }

    public /* bridge */ /* synthetic */ Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
        return super.engineGetKey(str, cArr);
    }

    public /* bridge */ /* synthetic */ boolean engineIsCertificateEntry(String str) {
        return super.engineIsCertificateEntry(str);
    }

    public /* bridge */ /* synthetic */ boolean engineIsKeyEntry(String str) {
        return super.engineIsKeyEntry(str);
    }

    public /* bridge */ /* synthetic */ void engineLoad(InputStream inputStream, char[] cArr) throws IOException, NoSuchAlgorithmException, CertificateException {
        super.engineLoad(inputStream, cArr);
    }

    public /* bridge */ /* synthetic */ void engineLoad(LoadStoreParameter loadStoreParameter) throws CertificateException, NoSuchAlgorithmException, IOException {
        super.engineLoad(loadStoreParameter);
    }

    public /* bridge */ /* synthetic */ void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
        super.engineSetCertificateEntry(str, certificate);
    }

    public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
        super.engineSetKeyEntry(str, key, cArr, certificateArr);
    }

    public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
        super.engineSetKeyEntry(str, bArr, certificateArr);
    }

    public /* bridge */ /* synthetic */ int engineSize() {
        return super.engineSize();
    }

    public /* bridge */ /* synthetic */ void engineStore(OutputStream outputStream, char[] cArr) throws IOException, NoSuchAlgorithmException, CertificateException {
        super.engineStore(outputStream, cArr);
    }

    public /* bridge */ /* synthetic */ void engineStore(LoadStoreParameter loadStoreParameter) throws CertificateException, NoSuchAlgorithmException, IOException {
        super.engineStore(loadStoreParameter);
    }
}
