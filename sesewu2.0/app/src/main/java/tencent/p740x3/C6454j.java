package tencent.p740x3;

import android.content.Context;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.util.Objects;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import tencent.p583s1.outline;
import tencent.p676v1.C5708a;
import tencent.p740x3.C6400e7;
import tencent.p740x3.C6441i;

/* renamed from: tencent.x3.j */
/* loaded from: classes.dex */
public final class C6454j {

    /* renamed from: a */
    public C6470k f24327a = null;

    /* renamed from: b */
    public byte[] f24328b = null;

    /* renamed from: d */
    public C6413f7<C6441i> f24330d = null;

    /* renamed from: c */
    public final C6400e7<byte[]> f24329c = new C6400e7<>(new C6338a2());

    /* renamed from: tencent.x3.j$a */
    /* loaded from: classes.dex */
    public class C6455a implements AbstractC6418g2<C6441i> {
        public C6455a(C6454j jVar) {
        }

        @Override // tencent.p740x3.AbstractC6418g2
        /* renamed from: a */
        public final AbstractC6380d2<C6441i> mo1469a(int i) {
            return new C6441i.C6442a();
        }
    }

    /* renamed from: e */
    public static File m1587e() {
        File file;
        StringBuilder sb = new StringBuilder();
        Context context = C6431h0.f24264a;
        if (C5708a.m2881n(21)) {
            file = context.getNoBackupFilesDir();
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(context.getFilesDir().getPath());
            file = new File(outline.m3653M(sb2, File.separator, "no_backup"));
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(file.getPath());
        String str = File.separator;
        sb.append(new File(outline.m3653M(sb3, str, ".flurryNoBackup")).getPath());
        sb.append(str);
        sb.append("installationNum");
        return new File(sb.toString());
    }

    /* renamed from: a */
    public final void m1591a() {
        if (this.f24330d == null) {
            this.f24330d = new C6413f7<>(m1587e(), "installationNum", 1, new C6455a(this));
            byte[] c = m1589c(m1588d());
            if (c != null) {
                C6462j2.m1584b(m1587e());
                m1590b(c, C6400e7.EnumC6401a.CRYPTO_ALGO_PADDING_7);
            }
        }
    }

    /* renamed from: b */
    public final boolean m1590b(byte[] bArr, C6400e7.EnumC6401a aVar) {
        C6441i iVar;
        try {
            C6462j2.m1584b(m1587e());
            byte[] bArr2 = new byte[16];
            new SecureRandom().nextBytes(bArr2);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
            C6400e7<byte[]> e7Var = this.f24329c;
            Key d = m1588d();
            Objects.requireNonNull(e7Var);
            byte[] bArr3 = null;
            if (!(bArr == null || d == null)) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                e7Var.f24218a.mo1468a(byteArrayOutputStream, bArr);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    Cipher cipher = Cipher.getInstance(aVar.f24223d);
                    cipher.init(1, d, ivParameterSpec);
                    bArr3 = cipher.doFinal(byteArray);
                } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
                    e.getMessage();
                }
            }
            if (bArr3 != null) {
                iVar = new C6441i(bArr3, bArr2, true, aVar.ordinal());
            } else {
                iVar = new C6441i(bArr, new byte[0], false, aVar.ordinal());
            }
            this.f24330d.m1603b(iVar);
            return true;
        } catch (IOException e2) {
            e2.getMessage();
            Log.getStackTraceString(e2);
            return false;
        }
    }

    /* renamed from: c */
    public final byte[] m1589c(Key key) {
        C6400e7.EnumC6401a aVar;
        GeneralSecurityException e;
        byte[] b;
        try {
            C6441i a = this.f24330d.m1604a();
            if (a == null) {
                return null;
            }
            if (!a.f24303a) {
                return a.f24305c;
            }
            byte[] bArr = a.f24304b;
            byte[] bArr2 = a.f24305c;
            int i = a.f24306d;
            C6400e7.EnumC6401a[] values = C6400e7.EnumC6401a.values();
            int i2 = 0;
            while (true) {
                if (i2 >= 3) {
                    aVar = C6400e7.EnumC6401a.NONE;
                    break;
                }
                aVar = values[i2];
                if (aVar.ordinal() == i) {
                    break;
                }
                i2++;
            }
            if (bArr == null || bArr2 == null) {
                return null;
            }
            C6400e7<byte[]> e7Var = this.f24329c;
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
            Objects.requireNonNull(e7Var);
            if (key != null) {
                try {
                    Cipher cipher = Cipher.getInstance(aVar.f24223d);
                    cipher.init(2, key, ivParameterSpec);
                    b = e7Var.f24218a.mo1467b(new ByteArrayInputStream(cipher.doFinal(bArr2)));
                } catch (InvalidAlgorithmParameterException e2) {
                    e = e2;
                    e.getMessage();
                    b = null;
                    return b;
                } catch (InvalidKeyException e3) {
                    e = e3;
                    e.getMessage();
                    b = null;
                    return b;
                } catch (NoSuchAlgorithmException e4) {
                    e = e4;
                    e.getMessage();
                    b = null;
                    return b;
                } catch (BadPaddingException e5) {
                    e = e5;
                    e.getMessage();
                    b = null;
                    return b;
                } catch (IllegalBlockSizeException e6) {
                    e = e6;
                    e.getMessage();
                    b = null;
                    return b;
                } catch (NoSuchPaddingException e7) {
                    e = e7;
                    e.getMessage();
                    b = null;
                    return b;
                }
                return b;
            }
            b = null;
            return b;
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: d */
    public final Key m1588d() {
        if (this.f24327a == null) {
            this.f24327a = new C6470k();
        }
        KeyStore keyStore = this.f24327a.f24369a;
        if (keyStore != null) {
            try {
            } catch (KeyStoreException | NoSuchAlgorithmException | UnrecoverableKeyException unused) {
                return null;
            }
        }
        return keyStore.getKey("fl.install.id.sec.key", null);
    }
}
