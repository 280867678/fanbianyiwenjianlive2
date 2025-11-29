package co.tinode.tinodesdk.model;

import java.util.Arrays;

/* loaded from: classes3.dex */
public class Credential {
    public String meth;
    public Object params;
    public String resp;
    public String val;

    public static Credential[] append(Credential[] credentialArr, Credential credential) {
        Credential[] credentialArr2 = credentialArr == null ? new Credential[1] : (Credential[]) Arrays.copyOf(credentialArr, credentialArr.length + 1);
        credentialArr2[credentialArr2.length - 1] = credential;
        return credentialArr2;
    }

    public Credential() {
    }

    public Credential(String str, String str2) {
        this.meth = str;
        this.val = str2;
    }

    public Credential(String str, String str2, String str3, Object obj) {
        this(str, str2);
        this.resp = str3;
        this.params = obj;
    }
}
